package es.udc.ws.app.thriftservice;

import es.udc.ws.app.thrift.ThriftCursoService;
import es.udc.ws.util.servlet.ThriftHttpServletTemplate;
import org.apache.thrift.TProcessor;
import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocolFactory;

public class ThriftCursoServiceServlet extends ThriftHttpServletTemplate {

    public ThriftCursoServiceServlet(){
        super(createProcessor(), createProtocolFatory());
    }

    private static TProcessor createProcessor(){

        return new ThriftCursoService.Processor<ThriftCursoService.Iface>(new ThriftCursoServiceImpl());

    }

    private static TProtocolFactory createProtocolFatory(){
        return new TBinaryProtocol.Factory();
    }

}
