package es.udc.ws.app.client.service.thrift;

import es.udc.ws.app.client.service.dto.ClientCursoDto;
import es.udc.ws.app.thrift.ThriftCursoDto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ClientCursoDtoToThriftCursoDtoConversor {

    public static ThriftCursoDto toThriftCursoDto(ClientCursoDto clientCursoDto) {

        Long cursoId = clientCursoDto.getCursoId();

        return new ThriftCursoDto((cursoId == null ? -1 : cursoId.longValue()), clientCursoDto.getNombre(), clientCursoDto.getLocalidad(), clientCursoDto.getFechaInicio().toString(), clientCursoDto.getPlazasTotales(), clientCursoDto.getPlazasTotales()-clientCursoDto.getPlazasReservadas(), clientCursoDto.getPrecio());

    }

    public static List<ClientCursoDto> toClientCursoDtos(List<ThriftCursoDto> cursos) {

        List<ClientCursoDto> clientCursoDtos = new ArrayList<>(cursos.size());

        for (ThriftCursoDto cursoDto : cursos) {
            clientCursoDtos.add(toClientCursoDto(cursoDto));
        }

        return clientCursoDtos;

    }

    private static ClientCursoDto toClientCursoDto(ThriftCursoDto cursoDto) {

        return new ClientCursoDto(cursoDto.getCursoId(), cursoDto.getNombreCurso(), cursoDto.getLocalidad(), cursoDto.getPrecio(), LocalDateTime.parse(cursoDto.getFechaComienzo()), cursoDto.getPlazasTotales(), cursoDto.getPlazasTotales()-cursoDto.getPlazasDisponibles());

    }

}
