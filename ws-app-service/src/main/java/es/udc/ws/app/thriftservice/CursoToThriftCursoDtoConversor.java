package es.udc.ws.app.thriftservice;

import es.udc.ws.app.cursos.model.curso.Curso;
import es.udc.ws.app.thrift.ThriftCursoDto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CursoToThriftCursoDtoConversor {

    public static Curso toCurso(ThriftCursoDto curso){
        return new Curso(curso.getNombreCurso(), curso.getLocalidad(), LocalDateTime.parse(curso.getFechaComienzo()), curso.getPlazasTotales(), curso.getPrecio());
    }

    public static List<ThriftCursoDto> toThriftCursoDtos(List<Curso> cursos) {

        List<ThriftCursoDto> dtos = new ArrayList<>(cursos.size());

        for (Curso curso : cursos) {
            dtos.add(toThriftCursoDto(curso));
        }

        return dtos;

    }

    public static ThriftCursoDto toThriftCursoDto(Curso curso) {
        return new ThriftCursoDto(curso.getCurso_id(), curso.getNombre_curso(), curso.getLocalidad(), curso.getFecha_comienzo().toString(), curso.getMax_plazas(), curso.getPlazas_disponibles(), curso.getPrecio());
    }

}
