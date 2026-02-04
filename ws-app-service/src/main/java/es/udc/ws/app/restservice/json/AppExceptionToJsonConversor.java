package es.udc.ws.app.restservice.json;

import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import es.udc.ws.app.cursos.model.cursoservicio.exceptions.*;
import es.udc.ws.util.exceptions.InstanceNotFoundException;

public class AppExceptionToJsonConversor {

    public static ObjectNode toAlreadyCanceledException(AlreadyCanceledException exception){

        ObjectNode exceptionObject = JsonNodeFactory.instance.objectNode();

        exceptionObject.put("errorType", "AlreadyCanceled");
        exceptionObject.put("inscripcionId", (exception.getInscriptionId() != null) ? exception.getInscriptionId() : null);
        exceptionObject.put("curso_id", exception.getCursoId() != null ? exception.getCursoId() : null);

        if(exception.getEmail() != null){

            exceptionObject.put("email", exception.getEmail());

        }else{

            exceptionObject.set("email", null);

        }

        return exceptionObject;

    }

    public static ObjectNode toCancelacionRefusedException(CancelacionRefusedException exception){

        ObjectNode exceptionObject = JsonNodeFactory.instance.objectNode();

        exceptionObject.put("errorType", "CancelacionRefused");
        exceptionObject.put("inscripcionId", (exception.getInscriptionId() != null) ? exception.getInscriptionId() : null);
        exceptionObject.put("curso_id", exception.getCursoId() != null ? exception.getCursoId() : null);

        if(exception.getEmail() != null){

            exceptionObject.put("email", exception.getEmail());

        }else{

            exceptionObject.set("email", null);

        }

        return exceptionObject;

    }

    public static ObjectNode toCursoLlenoException(CursoLlenoException exception){

        ObjectNode exceptionObject = JsonNodeFactory.instance.objectNode();

        exceptionObject.put("errorType", "CursoLleno");
        exceptionObject.put("curso_id", (exception.getCursoId() != null) ? exception.getCursoId() : null);

        return exceptionObject;

    }

    public static ObjectNode toCursoYaComenzadoException(CursoYaComenzadoException exception){

        ObjectNode exceptionObject = JsonNodeFactory.instance.objectNode();

        exceptionObject.put("errorType", "CursoYaComenzado");
        exceptionObject.put("curso_id", (exception.getCursoId() != null) ? exception.getCursoId() : null);

        if(exception.getFechaInicio() != null){

            exceptionObject.put("fechaInicio", exception.getFechaInicio().toString());

        }else{

            exceptionObject.set("fechaInicio", null);

        }

        return exceptionObject;

    }

    public static ObjectNode toMenosDe7DiasException(MenosDe7DiasException exception){

        ObjectNode exceptionObject = JsonNodeFactory.instance.objectNode();

        exceptionObject.put("errorType", "MenosDe7DiasExcepcion");
        exceptionObject.put("inscripcionId", (exception.getInscriptionId() != null) ? exception.getInscriptionId() : null);
        exceptionObject.put("curso_id", (exception.getCursoId() != null) ? exception.getCursoId() : null);

        if(exception.getEmail() != null && exception.getFecha_inicio() != null && exception.getFecha_actual() != null){

            exceptionObject.put("email", exception.getEmail());
            exceptionObject.put("fecha_inicio", exception.getFecha_inicio().toString());
            exceptionObject.put("fecha_actual", exception.getFecha_actual().toString());

        }else {

            exceptionObject.set("email", null);
            exceptionObject.set("fecha_inicio", null);
            exceptionObject.set("fecha_actual", null);

        }

        return exceptionObject;

    }

    public static ObjectNode toInstanceNotFoundException(InstanceNotFoundException ex) {

        ObjectNode exceptionObject = JsonNodeFactory.instance.objectNode();

        exceptionObject.put("errorType", "InstanceNotFound");
        exceptionObject.put("instanceId", ex.getInstanceId().toString());
        exceptionObject.put("instanceType", ex.getInstanceType());

        return exceptionObject;

    }


}
