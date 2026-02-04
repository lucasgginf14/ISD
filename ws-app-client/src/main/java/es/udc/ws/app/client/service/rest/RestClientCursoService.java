package es.udc.ws.app.client.service.rest;

import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.ObjectMapper;
import es.udc.ws.app.client.service.ClientCursoService;
import es.udc.ws.app.client.service.dto.ClientCursoDto;
import es.udc.ws.app.client.service.dto.ClientInscripcionDto;
import es.udc.ws.app.client.service.exceptions.*;
import es.udc.ws.app.client.service.rest.json.JsonToClientCursoDtoConversor;
import es.udc.ws.app.client.service.rest.json.JsonToClientExceptionConversor;
import es.udc.ws.app.client.service.rest.json.JsonToClientInscripcionDtoConversor;
import es.udc.ws.util.configuration.ConfigurationParametersManager;
import es.udc.ws.util.exceptions.InputValidationException;
import es.udc.ws.util.exceptions.InstanceNotFoundException;
import es.udc.ws.util.json.ObjectMapperFactory;
import org.apache.hc.client5.http.fluent.Form;
import org.apache.hc.client5.http.fluent.Request;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpStatus;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.List;

public class RestClientCursoService implements ClientCursoService {

    private final static String ENDPOINT_ADDRESS_PARAMETER = "RestClientCursoService.endpointAddress";
    private String endpointAddress;

    
    @Override
    public Long addCurso(ClientCursoDto cursoDto) throws InputValidationException {

        try {

            ClassicHttpResponse response = (ClassicHttpResponse) Request.post(getEndpointAddress() + "cursos").
                    bodyStream(toInputStream(cursoDto), ContentType.create("application/json")).
                    execute().returnResponse();

            validateStatusCode(HttpStatus.SC_CREATED, response);

            return JsonToClientCursoDtoConversor.toClientCursoDtoFromInputStream(response.getEntity().getContent()).getCursoId();
        } catch (InputValidationException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<ClientCursoDto> searchCursos(String localidad) throws InputValidationException, InstanceNotFoundException {

        try {

            String url;

            url = getEndpointAddress() + "cursos?localidad=" + URLEncoder.encode(localidad, "UTF-8");

            ClassicHttpResponse response = (ClassicHttpResponse) Request.get(url).execute().returnResponse();

            validateStatusCode(HttpStatus.SC_OK, response);

            return JsonToClientCursoDtoConversor.toClientCursoDtoList(response.getEntity().getContent());

        } catch (InputValidationException | InstanceNotFoundException e) {
            throw e;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public ClientCursoDto buscarxId(Long id) throws InstanceNotFoundException, InputValidationException {

        try {

            ClassicHttpResponse response = (ClassicHttpResponse) Request.get(getEndpointAddress() + "cursos/" + id).execute().returnResponse();

            validateStatusCode(HttpStatus.SC_OK, response);

            return JsonToClientCursoDtoConversor.toClientCursoDtoFromInputStream(response.getEntity().getContent());

        } catch (InputValidationException | InstanceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);

        }

    }

    @Override
    public Long inscribirse(String email, Long cursoId, String tarjeta4digitos) throws InstanceNotFoundException, InputValidationException, ClientCursoYaComenzadoException, ClientCursoLlenoException {

        try {

            ClassicHttpResponse response = (ClassicHttpResponse) Request.post(getEndpointAddress() + "inscripciones").
                    bodyForm(
                            Form.form().
                                    add("email", email).
                                    add("tarjetaBancaria", tarjeta4digitos).
                                    add("cursoId", Long.toString(cursoId)).
                                    build()).
                    execute().returnResponse();

            validateStatusCode(HttpStatus.SC_CREATED, response);

            return JsonToClientInscripcionDtoConversor.toClientInscripcionDtoFromInputStream(response.getEntity().getContent()).getInscripcionId();

        } catch (InstanceNotFoundException | InputValidationException | ClientCursoLlenoException | ClientCursoYaComenzadoException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<ClientInscripcionDto> getInscripciones(String email) throws InputValidationException, InstanceNotFoundException {

        try {

            ClassicHttpResponse response = (ClassicHttpResponse) Request.get(getEndpointAddress() + "inscripciones?email=" + URLEncoder.encode(email, "UTF-8")).execute().returnResponse();

            validateStatusCode(HttpStatus.SC_OK, response);

            return JsonToClientInscripcionDtoConversor.toClientInscripcionDtoList(response.getEntity().getContent());

        } catch (InstanceNotFoundException | InputValidationException e) {
            throw e;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void cancelarInscripcion(Long inscripcionId, String email) throws InstanceNotFoundException, InputValidationException, ClientMenosDe7DiasException, ClientCancelacionRefusedException, ClientAlreadyCanceledException {

        try {

            ClassicHttpResponse response = (ClassicHttpResponse) Request.post(getEndpointAddress() + "inscripciones/" + inscripcionId + "/cancel").
                    bodyForm(
                            Form.form().
                                    add("email", email).
                                    add("inscripcionId", Long.toString(inscripcionId)).
                                    build()).
                    execute().returnResponse();

            validateStatusCode(HttpStatus.SC_NO_CONTENT, response);

        } catch (InstanceNotFoundException | InputValidationException | ClientMenosDe7DiasException | ClientCancelacionRefusedException | ClientAlreadyCanceledException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    private synchronized String getEndpointAddress(){
        if (endpointAddress == null){
            endpointAddress = ConfigurationParametersManager.getParameter(ENDPOINT_ADDRESS_PARAMETER);
        }
        return endpointAddress;
    }

    private InputStream toInputStream(ClientCursoDto cursoDto){

        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ObjectMapper objectMapper = ObjectMapperFactory.instance();
            objectMapper.writer(new DefaultPrettyPrinter()).writeValue(outputStream, JsonToClientCursoDtoConversor.toObjectNode(cursoDto));

            return new ByteArrayInputStream(outputStream.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void validateStatusCode(int successCode, ClassicHttpResponse response) throws Exception{

        try {

            int statusCode = response.getCode();

            if (statusCode == successCode) {
                return;
            }

            switch (statusCode) {
                case HttpStatus.SC_NOT_FOUND -> throw JsonToClientExceptionConversor.fromNotFoundErrorCode(response.getEntity().getContent());
                case HttpStatus.SC_BAD_REQUEST -> throw JsonToClientExceptionConversor.fromBadRequestErrorCode(response.getEntity().getContent());
                case HttpStatus.SC_FORBIDDEN -> throw JsonToClientExceptionConversor.fromForbiddenErrorCode(response.getEntity().getContent());
                default -> throw new RuntimeException("HTTP error; status code = " + statusCode);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
