package es.udc.ws.app.client.service.thrift;

import es.udc.ws.app.client.service.ClientCursoService;
import es.udc.ws.app.client.service.dto.ClientCursoDto;
import es.udc.ws.app.client.service.dto.ClientInscripcionDto;
import es.udc.ws.app.client.service.exceptions.*;
import es.udc.ws.app.thrift.ThriftCursoDto;
import es.udc.ws.app.thrift.ThriftCursoService;
import es.udc.ws.app.thrift.ThriftInputValidationException;
import es.udc.ws.util.configuration.ConfigurationParametersManager;
import es.udc.ws.util.exceptions.InputValidationException;
import es.udc.ws.util.exceptions.InstanceNotFoundException;
import org.apache.thrift.TProcessor;
import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocol;
import org.apache.thrift.protocol.TProtocolFactory;
import org.apache.thrift.transport.THttpClient;
import org.apache.thrift.transport.TTransport;
import org.apache.thrift.transport.TTransportException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThriftClientCursoService implements ClientCursoService {

    private final static String ENDPOINT_ADDRESS_PARAMETER = "ThriftClientCursoService.endpointAddress";

    private final static String endpointAddress = ConfigurationParametersManager.getParameter(ENDPOINT_ADDRESS_PARAMETER);

    @Override
    public Long addCurso(ClientCursoDto cursoDto) throws InputValidationException{

        ThriftCursoService.Client client = getClient();

        try (TTransport transport = client.getInputProtocol().getTransport()){

            transport.open();

            //return client.addCurso(ClientCursoDtoToThriftCursoDtoConversor.toThriftCursoDto(cursoDto)).getCursoId();

            ThriftCursoDto seme = ClientCursoDtoToThriftCursoDtoConversor.toThriftCursoDto(cursoDto);
            ThriftCursoDto tal = client.addCurso(seme);
            Long omg = tal.getCursoId();
            return omg;

        } catch (ThriftInputValidationException e) {
            throw new InputValidationException(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<ClientCursoDto> searchCursos(String localidad) throws InputValidationException {

        ThriftCursoService.Client client = getClient();

        try (TTransport transport = client.getInputProtocol().getTransport()) {

            transport.open();

            return ClientCursoDtoToThriftCursoDtoConversor.toClientCursoDtos(client.findCursos(localidad, LocalDateTime.now().withNano(0).toString()));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public ClientCursoDto buscarxId(Long id) throws InstanceNotFoundException, InputValidationException{
        return new ClientCursoDto();
    }

    @Override
    public Long inscribirse(String email, Long cursoId, String tarjeta4digitos) throws InstanceNotFoundException, InputValidationException, ClientCursoYaComenzadoException, ClientCursoLlenoException{
        return 0L;
    }

    @Override
    public List<ClientInscripcionDto> getInscripciones(String email) throws InputValidationException, InstanceNotFoundException{
        return new ArrayList<ClientInscripcionDto>();
    }

    @Override
    public void cancelarInscripcion(Long inscripcionId, String email) throws InstanceNotFoundException, InputValidationException, ClientMenosDe7DiasException, ClientCancelacionRefusedException, ClientAlreadyCanceledException{
        return;
    }

    private ThriftCursoService.Client getClient() {

        try {

            TTransport transport = new THttpClient(endpointAddress);
            TProtocol protocol = new TBinaryProtocol(transport);

            return new ThriftCursoService.Client(protocol);

        } catch (TTransportException e){
            throw new RuntimeException(e);
        }

    }

}
