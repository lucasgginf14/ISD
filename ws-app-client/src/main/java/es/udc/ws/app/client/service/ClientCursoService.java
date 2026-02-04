package es.udc.ws.app.client.service;

import es.udc.ws.app.client.service.dto.ClientCursoDto;
import es.udc.ws.app.client.service.dto.ClientInscripcionDto;
import es.udc.ws.app.client.service.exceptions.*;
import es.udc.ws.util.exceptions.InputValidationException;
import es.udc.ws.util.exceptions.InstanceNotFoundException;
import java.util.List;

public interface ClientCursoService {

    public Long addCurso(ClientCursoDto cursoDto) throws InputValidationException;

    public List<ClientCursoDto> searchCursos(String localidad) throws InputValidationException, InstanceNotFoundException;

    public ClientCursoDto buscarxId(Long id) throws InstanceNotFoundException, InputValidationException;

    public Long inscribirse(String email, Long cursoId, String tarjeta4digitos) throws InstanceNotFoundException, InputValidationException, ClientCursoYaComenzadoException, ClientCursoLlenoException;

    public List<ClientInscripcionDto> getInscripciones(String email) throws InputValidationException, InstanceNotFoundException;

    public void cancelarInscripcion(Long inscripcionId, String email) throws InstanceNotFoundException, InputValidationException, ClientMenosDe7DiasException, ClientCancelacionRefusedException, ClientAlreadyCanceledException;

}
