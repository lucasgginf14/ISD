namespace java es.udc.ws.app.thrift

struct ThriftCursoDto {
    1: i64 cursoId
    2: string nombreCurso
    3: string localidad
    4: string fechaComienzo
    5: i32 PlazasTotales
    6: i32 PlazasDisponibles
    7: double precio
}

exception ThriftInputValidationException {
    1: string message
}

exception ThriftInstanceNotFoundException {
    1: string instanceId
    2: string instanceType
}

service ThriftCursoService {

    ThriftCursoDto addCurso(1: ThriftCursoDto cursoDto) throws (1: ThriftInputValidationException e)

    list<ThriftCursoDto> findCursos(1: string localidad 2: string fecha) throws (1: ThriftInputValidationException e)

}
