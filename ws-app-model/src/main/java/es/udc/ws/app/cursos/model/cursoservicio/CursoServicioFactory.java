package es.udc.ws.app.cursos.model.cursoservicio;

import es.udc.ws.util.configuration.ConfigurationParametersManager;

public class CursoServicioFactory {

    private final static String CLASS_NAME_PARAMETER = "CursoServicioFactory.className";
    private static CursoServicio servicio = null;

    private CursoServicioFactory(){
    }

    //esto lanza warnings ao compilar creo
    @SuppressWarnings("rawtypes")
    private static CursoServicio getInstance(){
        try{
            String servicioClassName = ConfigurationParametersManager.getParameter(CLASS_NAME_PARAMETER);
            Class servicioClass = Class.forName(servicioClassName);
            return (CursoServicio) servicioClass.getDeclaredConstructor().newInstance();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    public synchronized static CursoServicio getServicio(){

        if (servicio == null){
            servicio = getInstance();
        }
        return servicio;

    }

}
