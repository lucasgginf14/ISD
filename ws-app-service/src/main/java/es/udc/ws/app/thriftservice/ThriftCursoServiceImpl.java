package es.udc.ws.app.thriftservice;

import es.udc.ws.app.cursos.model.curso.Curso;
import es.udc.ws.app.cursos.model.cursoservicio.CursoServicioFactory;
import es.udc.ws.app.thrift.ThriftCursoDto;
import es.udc.ws.app.thrift.ThriftCursoService;
import es.udc.ws.app.thrift.ThriftInputValidationException;
import es.udc.ws.util.exceptions.InputValidationException;

import java.time.LocalDateTime;
import java.util.List;

public class ThriftCursoServiceImpl implements ThriftCursoService.Iface {

    @Override
    public ThriftCursoDto addCurso(ThriftCursoDto cursoDto) throws ThriftInputValidationException{

        Curso curso = CursoToThriftCursoDtoConversor.toCurso(cursoDto);

        try {

            Curso cursoAdded = CursoServicioFactory.getServicio().addCurso(curso);
            return CursoToThriftCursoDtoConversor.toThriftCursoDto(cursoAdded);

        } catch (InputValidationException e) {
            throw new ThriftInputValidationException(e.getMessage());
        }

    }

    @Override
    public List<ThriftCursoDto> findCursos(String localidad, String fehca) throws ThriftInputValidationException{

        try {

            List<Curso> cursos = CursoServicioFactory.getServicio().findCursoLista(localidad, LocalDateTime.parse(fehca));
            return CursoToThriftCursoDtoConversor.toThriftCursoDtos(cursos);

        } catch (InputValidationException e){

            throw new ThriftInputValidationException(e.getMessage());

        }

    }

}
