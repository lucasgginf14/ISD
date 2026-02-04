package es.udc.ws.app.restservice.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import com.fasterxml.jackson.databind.node.ObjectNode;
import es.udc.ws.app.restservice.dto.RestCursoDto;
import es.udc.ws.util.json.ObjectMapperFactory;
import es.udc.ws.util.json.exceptions.ParsingException;

import java.io.InputStream;
import java.util.List;

public class JsonToRestCursoDtoConversor {

    public static ObjectNode toObjectNode(RestCursoDto cursoDto){

        ObjectNode cursoNode = JsonNodeFactory.instance.objectNode();

        cursoNode.put("cursoId", cursoDto.getCursoId()).put("nombreCurso", cursoDto.getNombreCurso()).put("localidad", cursoDto.getLocalidad()).put("fechaComienzo", cursoDto.getFechaComienzo()).put("PlazasTotales", cursoDto.getPlazasTotales()).put("PlazasDisponibles", cursoDto.getPlazasDisponibles()).put("precio", cursoDto.getPrecio());

        return cursoNode;
    }

    public static ArrayNode toArrayNode(List<RestCursoDto> cursoDtos){

        ArrayNode cursosNode = JsonNodeFactory.instance.arrayNode();
        for (RestCursoDto cursoDto : cursoDtos) {
            ObjectNode cursoObject = toObjectNode(cursoDto);
            cursosNode.add(cursoObject);
        }

        return cursosNode;

    }

    public static RestCursoDto toRestCursoDto(InputStream jsonCurso) throws ParsingException {

        try{
            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            JsonNode rootNode = objectMapper.readTree(jsonCurso);

            if (rootNode.getNodeType() != JsonNodeType.OBJECT) {
                throw new ParsingException("Unrecognized JSON (object expected)");
            } else {
                ObjectNode cursoObject = (ObjectNode) rootNode;

                JsonNode cursoIdNode = cursoObject.get("cursoId");
                Long cursoId = (cursoIdNode != null) ? cursoIdNode.longValue() : null;

                String nombre = cursoObject.get("nombre").textValue().trim();
                String localidad = cursoObject.get("localidad").textValue().trim();
                String fechaComienzo = cursoObject.get("fechaInicio").textValue().trim();
                int plazasTotales = cursoObject.get("plazasTotales").intValue();
                int plazasDisponibles = cursoObject.get("plazasReservadas").intValue();
                double precio = cursoObject.get("precio").doubleValue();

                return new RestCursoDto(cursoId, precio, plazasDisponibles, plazasTotales, fechaComienzo, localidad, nombre);

            }
        }catch (ParsingException e){
            throw e;
        }catch (Exception e){
            throw new ParsingException(e);
        }

    }

}
