package es.udc.ws.app.restservice.json;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import es.udc.ws.app.restservice.dto.RestInscripcionDto;

import java.util.List;

public class JsonToRestInscripcionDtoConversor {

    public static ObjectNode toObjectNode(RestInscripcionDto inscripcionDto){

        ObjectNode inscripcionNode = JsonNodeFactory.instance.objectNode();

        if(inscripcionDto.getInscripcionId() != null){
            inscripcionNode.put("inscripcionId", inscripcionDto.getInscripcionId());
        }
        inscripcionNode.put("cursoId", inscripcionDto.getCursoId()).put("email", inscripcionDto.getEmail()).put("fechaInscripcion", inscripcionDto.getFechaInscripcion()).put("fechaCancelacion", inscripcionDto.getFechaCancelacion()).put("tarjeta4digitos", inscripcionDto.getTarjeta4digitos());

        return inscripcionNode;

    }

    public static ArrayNode toArrayNode(List<RestInscripcionDto> inscripcionDtos){

        ArrayNode inscripcionsNode = JsonNodeFactory.instance.arrayNode();
        for (RestInscripcionDto inscripcionDto : inscripcionDtos){
            ObjectNode inscripcionObject = toObjectNode(inscripcionDto);
            inscripcionsNode.add(inscripcionObject);
        }

        return inscripcionsNode;

    }

}
