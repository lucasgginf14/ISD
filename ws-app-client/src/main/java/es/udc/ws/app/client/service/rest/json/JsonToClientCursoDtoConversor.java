package es.udc.ws.app.client.service.rest.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import com.fasterxml.jackson.databind.node.ObjectNode;
import es.udc.ws.app.client.service.dto.ClientCursoDto;
import es.udc.ws.util.json.ObjectMapperFactory;
import es.udc.ws.util.json.exceptions.ParsingException;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JsonToClientCursoDtoConversor {

    public  static ObjectNode toObjectNode(ClientCursoDto cursoDto) throws IOException {

        ObjectNode cursoObject = JsonNodeFactory.instance.objectNode();

        if (cursoDto.getCursoId() != null) {
            cursoObject.put("cursoId", cursoDto.getCursoId());
        }

        cursoObject.put("nombre", cursoDto.getNombre()).put("localidad", cursoDto.getLocalidad()).put("precio", cursoDto.getPrecio()).put("fechaInicio", cursoDto.getFechaInicio().toString()).put("plazasTotales", cursoDto.getPlazasTotales()).put("plazasReservadas", cursoDto.getPlazasReservadas());

        return cursoObject;

    }

    public  static ClientCursoDto toClientCursoDtoFromInputStream(InputStream jsonCurso) throws ParsingException {

        try {

            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(jsonCurso);
            if(rootNode.getNodeType() != JsonNodeType.OBJECT){
                throw new ParsingException("Unrecognized JSON (object expected)");
            } else {
                return toClientCursoDtoFromJsonNode(rootNode);
            }
        } catch (ParsingException ex) {
            throw ex;
        } catch (Exception e) {
            throw new ParsingException(e);
        }
    }

    public static ClientCursoDto toClientCursoDtoFromJsonNode(JsonNode cursoNode) throws ParsingException {

        if (cursoNode.getNodeType() != JsonNodeType.OBJECT) {
            throw new ParsingException("Unrecognized JSON (object expected)");
        } else {
            ObjectNode cursoObject = (ObjectNode) cursoNode;

            JsonNode cursoIdNode = cursoObject.get("cursoId");
            Long cursoId = (cursoIdNode != null) ? cursoIdNode.asLong() : null;

            String nombre = cursoObject.get("nombreCurso").textValue().trim();
            String localidad = cursoObject.get("localidad").textValue().trim();
            double precio = cursoObject.get("precio").doubleValue();
            LocalDateTime fechaInicio = LocalDateTime.parse(cursoObject.get("fechaComienzo").textValue());
            int plazasTotales = cursoObject.get("PlazasTotales").intValue();
            int plazasDisponibles = cursoObject.get("PlazasDisponibles").intValue();
            int plazasReservadas = plazasTotales - plazasDisponibles;

            return new ClientCursoDto(cursoId, nombre, localidad, precio, fechaInicio, plazasTotales, plazasReservadas);

        }

    }

    public static List<ClientCursoDto> toClientCursoDtoList(InputStream jsonCursoList) throws ParsingException {

        try {

            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(jsonCursoList);
            if (rootNode.getNodeType() != JsonNodeType.ARRAY){
                throw new ParsingException("Unrecognized JSON (array expected)");
            } else {
                ArrayNode cursosArray = (ArrayNode) rootNode;
                List<ClientCursoDto> cursosDtos = new ArrayList<>(cursosArray.size());
                for (JsonNode cursoNode : cursosArray){
                    cursosDtos.add(toClientCursoDtoFromJsonNode(cursoNode));
                }

                return cursosDtos;
            }

        } catch (ParsingException ex) {
            throw ex;
        } catch (Exception e) {
            throw new ParsingException(e);
        }

    }

}
