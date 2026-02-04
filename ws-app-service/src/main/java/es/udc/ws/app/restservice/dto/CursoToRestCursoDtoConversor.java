package es.udc.ws.app.restservice.dto;

import es.udc.ws.app.cursos.model.curso.Curso;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CursoToRestCursoDtoConversor {

    public static RestCursoDto toRestCursoDto(Curso curso){

        return new RestCursoDto(curso.getCurso_id(), curso.getPrecio(), curso.getPlazas_disponibles(), curso.getMax_plazas(), curso.getFecha_comienzo().toString(), curso.getLocalidad(), curso.getNombre_curso());

    }

    public static Curso toCurso(RestCursoDto cursoDto){

        LocalDateTime fecha = LocalDateTime.parse(cursoDto.getFechaComienzo());

        return new Curso(cursoDto.getNombreCurso(), cursoDto.getLocalidad(), fecha, cursoDto.getPlazasTotales(), cursoDto.getPrecio());
    }

    public static List<RestCursoDto> toRestCursoDtoList(List<Curso> cursos){

        List<RestCursoDto> cursoDtos = new ArrayList<>(cursos.size());
        for (Curso curso : cursos) {
            cursoDtos.add(toRestCursoDto(curso));
        }

        return cursoDtos;

    }

}
