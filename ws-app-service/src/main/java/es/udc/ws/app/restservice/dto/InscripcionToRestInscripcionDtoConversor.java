package es.udc.ws.app.restservice.dto;

import es.udc.ws.app.cursos.model.inscripcion.Inscripcion;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class InscripcionToRestInscripcionDtoConversor {

    public static RestInscripcionDto toRestInscripcionDto(Inscripcion inscripcion){

        String fechaCancel = null;
        String fechaInscripcion = inscripcion.getFechaInscripcion().toString();
        String ultimos4digitos = inscripcion.getTarjetaBancaria().substring(inscripcion.getTarjetaBancaria().length() - 4);

        if(inscripcion.getFechaCancelacion() != null){
            fechaCancel = inscripcion.getFechaCancelacion().toString();
        }

        return new RestInscripcionDto(inscripcion.getInscripcionId(), ultimos4digitos, fechaCancel, fechaInscripcion, inscripcion.getEmail(), inscripcion.getCursoId());

    }

    public static Inscripcion toInscripcion(RestInscripcionDto inscripcionDto){

        LocalDateTime fechaInscrip = LocalDateTime.parse(inscripcionDto.getFechaInscripcion());
        LocalDateTime fechaCancel = LocalDateTime.parse(inscripcionDto.getFechaCancelacion());

        return new Inscripcion(inscripcionDto.getInscripcionId(), inscripcionDto.getCursoId(), inscripcionDto.getTarjeta4digitos(), inscripcionDto.getEmail(), fechaInscrip, fechaCancel);

    }

    public static List<RestInscripcionDto> toRestInscripcionDtoList(List<Inscripcion> inscripcions){

        List<RestInscripcionDto> inscripcionDtos = new ArrayList<>(inscripcions.size());
        for (Inscripcion inscripcion : inscripcions) {
            inscripcionDtos.add(toRestInscripcionDto(inscripcion));
        }

        return inscripcionDtos;

    }

}
