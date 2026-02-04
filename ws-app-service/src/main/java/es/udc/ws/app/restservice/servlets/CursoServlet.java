package es.udc.ws.app.restservice.servlets;

import es.udc.ws.app.cursos.model.curso.Curso;
import es.udc.ws.app.cursos.model.cursoservicio.CursoServicioFactory;
import es.udc.ws.app.restservice.dto.CursoToRestCursoDtoConversor;
import es.udc.ws.app.restservice.dto.RestCursoDto;
import es.udc.ws.app.restservice.json.JsonToRestCursoDtoConversor;
import es.udc.ws.util.exceptions.InputValidationException;
import es.udc.ws.util.exceptions.InstanceNotFoundException;
import es.udc.ws.util.servlet.RestHttpServletTemplate;
import es.udc.ws.util.servlet.ServletUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CursoServlet extends RestHttpServletTemplate {

    @Override
    protected void processPost(HttpServletRequest request, HttpServletResponse response) throws IOException, InputValidationException {

        ServletUtils.checkEmptyPath(request);

        RestCursoDto cursoDto = JsonToRestCursoDtoConversor.toRestCursoDto(request.getInputStream());
        Curso curso = CursoToRestCursoDtoConversor.toCurso(cursoDto);

        curso = CursoServicioFactory.getServicio().addCurso(curso);

        cursoDto = CursoToRestCursoDtoConversor.toRestCursoDto(curso);
        String cursoURL = ServletUtils.normalizePath(request.getRequestURL().toString()) + "/" + curso.getCurso_id();
        Map<String, String> headers = new HashMap<>(1);
        headers.put("Location", cursoURL);
        ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_CREATED, JsonToRestCursoDtoConversor.toObjectNode(cursoDto), headers);
    }

    @Override
    protected void processGet(HttpServletRequest request, HttpServletResponse response) throws IOException, InstanceNotFoundException, InputValidationException {

        String last = request.getPathInfo();

        if (last == null || last.equals("/")){

            ///buscar por localidad y/o fecha

            String isFechaNull = request.getParameter("fecha");
            String localidad = request.getParameter("localidad");
            List<Curso> cursos;

            if (isFechaNull != null){
                LocalDateTime fecha = LocalDateTime.parse(isFechaNull);
                cursos = CursoServicioFactory.getServicio().findCursoLista(localidad, fecha);
            } else {
                cursos = CursoServicioFactory.getServicio().findCursoLista(localidad, LocalDateTime.now());
            }

            List <RestCursoDto> cursoDtos = CursoToRestCursoDtoConversor.toRestCursoDtoList(cursos);
            ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_OK, JsonToRestCursoDtoConversor.toArrayNode(cursoDtos), null);

        }else{

            String[] choose = last.split("/");

            if(!(choose.length == 2 || choose.length == 3)){
                throw new InputValidationException("Invalid Path");
            }

            ///buscar por id

            Long idCurso = ServletUtils.getIdFromPath(request, "cursos");
            Curso curso = CursoServicioFactory.getServicio().findCurso(idCurso);
            RestCursoDto cursoDto = CursoToRestCursoDtoConversor.toRestCursoDto(curso);
            ServletUtils.writeServiceResponse(response, HttpServletResponse.SC_OK, JsonToRestCursoDtoConversor.toObjectNode(cursoDto), null);

        }
    }
}

