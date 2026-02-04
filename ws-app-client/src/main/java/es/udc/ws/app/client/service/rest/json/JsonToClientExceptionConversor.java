package es.udc.ws.app.client.service.rest.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import es.udc.ws.app.client.service.exceptions.*;
import es.udc.ws.util.exceptions.InputValidationException;
import es.udc.ws.util.exceptions.InstanceNotFoundException;
import es.udc.ws.util.json.ObjectMapperFactory;
import es.udc.ws.util.json.exceptions.ParsingException;

import java.io.InputStream;
import java.time.LocalDateTime;

public class JsonToClientExceptionConversor {

    public static Exception fromBadRequestErrorCode(InputStream ex) throws ParsingException {

        try {
            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(ex);
            if(rootNode.getNodeType() != JsonNodeType.OBJECT){
                throw new ParsingException("Unrecognized JSON (object expected)");
            } else {
                String errorType = rootNode.get("errorType").textValue();
                if (errorType.equals("InputValidation")) {
                    return toInputValidationException(rootNode);
                } else {
                    throw new ParsingException("Unrecognized error type: " + errorType);
                }
            }
        } catch (ParsingException e) {
            throw e;
        } catch (Exception e) {
            throw new ParsingException(e);
        }

    }

    private static InputValidationException toInputValidationException(JsonNode rootNode) {
        String msg = rootNode.get("message").textValue();
        return new InputValidationException(msg);
    }

    public static Exception fromNotFoundErrorCode (InputStream ex) throws ParsingException {

        try {
            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(ex);
            if (rootNode.getNodeType() != JsonNodeType.OBJECT){
                throw new ParsingException("Unrecognized JSON (object expected)");
            } else {
                String errorType = rootNode.get("errorType").textValue();
                if(errorType.equals("InstanceNotFound")) {
                    return toInstanceNotFoundException(rootNode);
                } else {
                    throw new ParsingException("Unrecognized error type: " + errorType);
                }
            }
        } catch (ParsingException e) {
            throw e;
        } catch (Exception e) {
            throw new ParsingException(e);
        }
    }

    private static InstanceNotFoundException toInstanceNotFoundException(JsonNode rootNode) {
        String instanceId = rootNode.get("instanceId").textValue();
        String instanceType = rootNode.get("instanceType").textValue();
        return new InstanceNotFoundException(instanceId, instanceType);
    }

    public static Exception fromForbiddenErrorCode(InputStream ex) throws ParsingException {

        try {
            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(ex);
            if (rootNode.getNodeType() != JsonNodeType.OBJECT) {
                throw new ParsingException("Unrecognized JSON (object expected)");
            } else {
                String errorType = rootNode.get("errorType").textValue();
                if(errorType.equals("AlreadyCanceled")){
                    return toAlreadyCanceledException(rootNode);
                } else if (errorType.equals("CancelacionRefused")) {
                    return toCancelacionRefusedException(rootNode);
                } else if (errorType.equals("CursoLleno")) {
                    return toCursoLlenoException(rootNode);
                } else if (errorType.equals("CursoYaComenzado")) {
                    return toCursoYaComenzado(rootNode);
                } else if (errorType.equals("MenosDe7DiasExcepcion")) {
                    return toMenosDe7Dias(rootNode);
                } else {
                    throw new ParsingException("Unrecognized error type: " + errorType);
                }
            }
        } catch (ParsingException e) {
            throw e;
        } catch (Exception e) {
            throw new ParsingException(e);
        }
    }

    private static ClientAlreadyCanceledException toAlreadyCanceledException(JsonNode rootNode){
        Long inscripcionId = rootNode.get("inscripcionId").longValue();
        Long cursoId = rootNode.get("curso_id").longValue();
        String email = rootNode.get("email").textValue();
        return new ClientAlreadyCanceledException(inscripcionId, email, cursoId);
    }

    private static ClientCancelacionRefusedException toCancelacionRefusedException(JsonNode rootNode){
        Long inscripcionId = rootNode.get("inscripcionId").longValue();
        Long cursoId = rootNode.get("curso_id").longValue();
        String email = rootNode.get("email").textValue();
        return new ClientCancelacionRefusedException(inscripcionId, email, cursoId);
    }

    private static ClientCursoLlenoException toCursoLlenoException(JsonNode rootNode) {
        Long cursoId = rootNode.get("curso_id").longValue();
        return new ClientCursoLlenoException(cursoId);
    }

    private static ClientCursoYaComenzadoException toCursoYaComenzado(JsonNode rootNode){
        Long cursoId = rootNode.get("curso_id").longValue();
        LocalDateTime fechaInicio = LocalDateTime.parse(rootNode.get("fechaInicio").textValue());
        return new ClientCursoYaComenzadoException(cursoId, fechaInicio);
    }

    private static ClientMenosDe7DiasException toMenosDe7Dias(JsonNode rootNode) {
        Long inscripcionId = rootNode.get("inscripcionId").longValue();
        Long cursoId = rootNode.get("curso_id").longValue();
        String email = rootNode.get("email").textValue();
        LocalDateTime fechaInicio = LocalDateTime.parse(rootNode.get("fecha_inicio").textValue());
        LocalDateTime fechaActual = LocalDateTime.parse(rootNode.get("fecha_actual").textValue());
        return new ClientMenosDe7DiasException(inscripcionId, email, cursoId, fechaInicio, fechaActual);
    }

}
