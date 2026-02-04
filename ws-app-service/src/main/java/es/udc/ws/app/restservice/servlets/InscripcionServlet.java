package es.udc.ws.app.restservice.servlets;

import es.udc.ws.app.cursos.model.cursoservicio.CursoServicioFactory;
import es.udc.ws.app.cursos.model.cursoservicio.exceptions.*;
import es.udc.ws.app.cursos.model.inscripcion.Inscripcion;
import es.udc.ws.app.restservice.dto.InscripcionToRestInscripcionDtoConversor;
import es.udc.ws.app.restservice.dto.RestInscripcionDto;
import es.udc.ws.app.restservice.json.AppExceptionToJsonConversor;
import es.udc.ws.app.restservice.json.JsonToRestInscripcionDtoConversor;
import es.udc.ws.util.exceptions.InputValidationException;
import es.udc.ws.util.exceptions.InstanceNotFoundException;
import es.udc.ws.util.servlet.RestHttpServletTemplate;
import es.udc.ws.util.servlet.ServletUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


public class InscripcionServlet extends RestHttpServletTemplate {

    @Override
    protected void processGet(HttpServletRequest request, HttpServletResponse response) throws IOException, InputValidationException{

        ServletUtils.checkEmptyPath(request);
        String email = request.getParameter("email");
        List<Inscripcion> inscripcions = CursoServicioFactory.getServicio().getInscripciones(email);
        List<RestInscripcionDto> restInscripcionDtos = InscripcionToRestInscripcionDtoConversor.toRestInscripcionDtoList(inscripcions);
        ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_OK, JsonToRestInscripcionDtoConversor.toArrayNode(restInscripcionDtos), null);

    }

    @Override
    protected void processPost(HttpServletRequest request, HttpServletResponse response) throws InstanceNotFoundException, InputValidationException, IOException {

        String last = request.getPathInfo();

        if (last == null || last.equals("/")){

            ///inscribirse

            String email = ServletUtils.getMandatoryParameter(request, "email");
            String tarjetaBancaria = ServletUtils.getMandatoryParameter(request, "tarjetaBancaria");
            Long cursoId = ServletUtils.getMandatoryParameterAsLong(request, "cursoId");
            Inscripcion inscripcion;

            try{
                inscripcion = CursoServicioFactory.getServicio().inscribirse(email, tarjetaBancaria, cursoId);
            } catch (CursoYaComenzadoException ex){
                ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_FORBIDDEN, AppExceptionToJsonConversor.toCursoYaComenzadoException(ex), null);
                return;
            } catch (CursoLlenoException ex){
                ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_FORBIDDEN, AppExceptionToJsonConversor.toCursoLlenoException(ex), null);
                return;
            } catch (InstanceNotFoundException ex) {
                ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_NOT_FOUND, AppExceptionToJsonConversor.toInstanceNotFoundException(ex), null);
                return;
            }

            RestInscripcionDto inscripcionDto = InscripcionToRestInscripcionDtoConversor.toRestInscripcionDto(inscripcion);
            String inscripcionURL = ServletUtils.normalizePath(request.getRequestURL().toString()) + "/" + inscripcion.getInscripcionId();
            Map<String, String> headers = new HashMap<>(1);
            headers.put("Location", inscripcionURL);
            ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_CREATED, JsonToRestInscripcionDtoConversor.toObjectNode(inscripcionDto), headers);

        }else{

             String[] choose = last.split("/");

            if(!((choose.length == 3 || choose.length == 4) && Objects.equals(choose[2], "cancel"))){
                throw new InputValidationException("Invalid Path");
            }

            ///cancelarInscripcion

            String email = ServletUtils.getMandatoryParameter(request, "email");
            Long inscripcionId = ServletUtils.getMandatoryParameterAsLong(request, "inscripcionId");

            try {
                CursoServicioFactory.getServicio().cancelarInscripcion(inscripcionId, email);
            } catch (CancelacionRefusedException ex) {
                ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_FORBIDDEN, AppExceptionToJsonConversor.toCancelacionRefusedException(ex), null);
                return;
            } catch (MenosDe7DiasException ex) {
                ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_FORBIDDEN, AppExceptionToJsonConversor.toMenosDe7DiasException(ex), null);
                return;
            } catch (AlreadyCanceledException ex) {
                ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_FORBIDDEN, AppExceptionToJsonConversor.toAlreadyCanceledException(ex), null);
                return;
            }

            ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_NO_CONTENT, null, null);

        }
    }

}
