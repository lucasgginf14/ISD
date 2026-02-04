package es.udc.ws.app.client.service.rest.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import com.fasterxml.jackson.databind.node.ObjectNode;
import es.udc.ws.app.client.service.dto.ClientInscripcionDto;
import es.udc.ws.util.json.ObjectMapperFactory;
import es.udc.ws.util.json.exceptions.ParsingException;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JsonToClientInscripcionDtoConversor {

    public static ClientInscripcionDto toClientInscripcionDtoFromInputStream(InputStream jsonInscripcion) throws ParsingException {

        try {

            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(jsonInscripcion);
            if (rootNode.getNodeType() != JsonNodeType.OBJECT) {
                throw new ParsingException("Unrecognized JSON (object expected)");
            } else {
                ObjectNode inscripcionObject = (ObjectNode) rootNode;

                JsonNode inscripcionIdNode = inscripcionObject.get("inscripcionId");
                Long inscripcionId = (inscripcionIdNode != null) ? inscripcionIdNode.longValue() : null;

                Long cursoId = inscripcionObject.get("cursoId").longValue();
                String tarjeta4digitos = inscripcionObject.get("tarjeta4digitos").textValue().trim();
                String email = inscripcionObject.get("email").textValue().trim();
                LocalDateTime fechaInscripcion = LocalDateTime.parse(inscripcionObject.get("fechaInscripcion").textValue());

                JsonNode fechaCancelacionNode = inscripcionObject.get("fechaCancelacion");
                LocalDateTime fechaCancelacion = (fechaCancelacionNode.getNodeType() == JsonNodeType.NULL) ? null : LocalDateTime.parse(inscripcionObject.get("fechaCancelacion").textValue());

                    return new ClientInscripcionDto(fechaCancelacion, fechaInscripcion, email, tarjeta4digitos, cursoId, inscripcionId);
            }
        } catch (ParsingException ex) {
            throw ex;
        } catch (Exception e) {
            throw new ParsingException(e);
        }

    }

    public static ClientInscripcionDto toClientInscripcionDtoFromJsonNode(JsonNode inscripcionNode) throws ParsingException{

        if (inscripcionNode.getNodeType() != JsonNodeType.OBJECT) {
            throw new ParsingException("Unrecognized JSON (object expected)");
        } else {
            ObjectNode inscripcionObject = (ObjectNode) inscripcionNode;

            JsonNode inscripcionIdNode  = inscripcionObject.get("inscripcionId");
            Long inscripcionId = (inscripcionIdNode != null) ? inscripcionIdNode.longValue() : null;

            Long cursoId = inscripcionObject.get("cursoId").longValue();
            String email = inscripcionObject.get("email").textValue().trim();
            String tarjeta4digitos = inscripcionObject.get("tarjeta4digitos").textValue().trim();

            JsonNode fechaCancelacionNode = inscripcionObject.get("fechaCancelacion");
            LocalDateTime fechaCancelacion = (fechaCancelacionNode.getNodeType() == JsonNodeType.NULL) ? null : LocalDateTime.parse(inscripcionObject.get("fechaCancelacion").textValue().trim());
            LocalDateTime fechaInscripcion = LocalDateTime.parse(inscripcionObject.get("fechaInscripcion").textValue().trim());

            return new ClientInscripcionDto(fechaCancelacion, fechaInscripcion, email, tarjeta4digitos, cursoId, inscripcionId);

        }

    }

    public static List<ClientInscripcionDto> toClientInscripcionDtoList(InputStream jsonInscripcionList) throws ParsingException {

        try {

            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(jsonInscripcionList);
            if(rootNode.getNodeType() != JsonNodeType.ARRAY) {
                throw new ParsingException("Unrecognized JSON (array expected)");
            } else {
                ArrayNode inscripcionesArray = (ArrayNode) rootNode;
                List<ClientInscripcionDto> inscripcionDtos = new ArrayList<>(inscripcionesArray.size());
                for (JsonNode inscripcionNode : inscripcionesArray){
                    inscripcionDtos.add(toClientInscripcionDtoFromJsonNode(inscripcionNode));
                }

                return inscripcionDtos;
            }

        } catch (ParsingException ex) {
            throw ex;
        } catch (Exception e) {
            throw new ParsingException(e);
        }

    }

}
