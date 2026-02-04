package es.udc.ws.app.client.ui;

import es.udc.ws.app.client.service.ClientCursoService;
import es.udc.ws.app.client.service.ClientCursoServiceFactory;
import es.udc.ws.app.client.service.dto.ClientCursoDto;
import es.udc.ws.app.client.service.dto.ClientInscripcionDto;

import java.time.LocalDateTime;
import java.util.List;

public class AppServiceClient {

    public static void main(String[] args) {
        
        if(args.length == 0){
            printUsageAndExit();
        }

        ClientCursoService clientCursoService = ClientCursoServiceFactory.getService();

        if ("-addCourse".equalsIgnoreCase(args[0])){
            //                "   AppServiceClient -addCourse <city> <name> <startDate> <price> <maxPlaces>\n" +
            validateArgs(args, 6, new int[] {4});

            try {

                Long cursoId = clientCursoService.addCurso(new ClientCursoDto(args[2], args[1], Double.parseDouble(args[4]), LocalDateTime.parse(args[3]), Integer.parseInt(args[5])));

                System.out.println("Curso " + cursoId + " creado de forma exitosa");

            } catch (Exception exception) {
                exception.printStackTrace(System.err);
            }

        } else if ("-inscribe".equalsIgnoreCase(args[0])) {

            //"   AppServiceClient -inscribe <userEmail> <courseId> <creditCardNumber>\n" +

            validateArgs(args, 4, new int[] {2});

            Long inscripcionId;
            try {

                inscripcionId = clientCursoService.inscribirse(args[1], Long.valueOf(args[2]), args[3]);

                System.out.println("Inscripción " + inscripcionId + " creada sobre el curso " + Integer.valueOf(args[2]));

            } catch (Exception ex) {
                ex.printStackTrace(System.err);
            }

        } else if ("-cancel".equalsIgnoreCase(args[0])) {

            //                "   AppServiceClient -cancel <inscriptionId> <userEmail>\n" +

            validateArgs(args, 3, new int[] {1});

            try {

                clientCursoService.cancelarInscripcion(Long.valueOf(args[1]), args[2]);

                System.out.println("Inscripcion con id " + args[1] + " del usuario" + args[2] + " se ha eliminado correctamente!");

            } catch (Exception exception) {
                exception.printStackTrace(System.err);
            }

        } else if ("-findCourses".equalsIgnoreCase(args[0])) {
            //                "   AppServiceClient -findCourses <city>\n" +
            validateArgs(args, 2, new int[] {});

            try {

                List<ClientCursoDto> cursoDtos;

                cursoDtos = clientCursoService.searchCursos(args[1]);

                System.out.println("Encontrados " + cursoDtos.size() + " cursos en la localidad de '" + args[1] + "'");

                for (int i = 0; i < cursoDtos.size(); i++) {
                    ClientCursoDto cursoDto = cursoDtos.get(i);
                    System.out.println(cursoDto.toString());
                }

            } catch (Exception exception) {
                exception.printStackTrace(System.err);
            }

        } else if ("-findCourse".equalsIgnoreCase(args[0])) {
            //                 "   AppServiceClient -findCourse <courseId>\n" +
            validateArgs(args, 2, new int[] {1});

            try {

                ClientCursoDto cursoDto = clientCursoService.buscarxId(Long.valueOf(args[1]));

                System.out.println("Curso con id " + cursoDto.getCursoId() + " encontrado!");
                System.out.println(cursoDto.toString());

            } catch (Exception e) {
                e.printStackTrace(System.err);
            }

        } else if ("-findInscriptions".equalsIgnoreCase(args[0])) {

            //                "   AppServiceClient -findInscriptions <userEmail>\n");
            validateArgs(args, 2, new int[] {});

            try {

                List<ClientInscripcionDto> inscripcionDtos = clientCursoService.getInscripciones(args[1]);

                System.out.println("Encontradas " + inscripcionDtos.size() + " inscripciones para el usuario " + args[1]);

                for (int i = 0; i < inscripcionDtos.size(); i++) {
                    ClientInscripcionDto inscripcionDto = inscripcionDtos.get(i);
                    System.out.println(inscripcionDto.toString());
                }

            } catch (Exception exception) {
                exception.printStackTrace(System.err);
            }

        }
        
    }

    private static void validateArgs(String[] args, int expectedArgs, int[] numericArguments) {
        if(args.length != expectedArgs) {
            printUsageAndExit();
        }
        for(int i = 0 ; i< numericArguments.length ; i++) {
            int position = numericArguments[i];
            try {
                Double.parseDouble(args[position]);
            } catch(NumberFormatException n) {
                printUsageAndExit();
            }
        }
    }

    public static void printUsageAndExit() {
        printUsage();
        System.exit(-1);
    }

    public static void printUsage() {
        System.err.println("Usage:\n" +
                "   AppServiceClient -addCourse <city> <name> <startDate> <price> <maxPlaces>\n" +
                "   AppServiceClient -inscribe <userEmail> <courseId> <creditCardNumber>\n" +
                "   AppServiceClient -cancel <inscriptionId> <userEmail>\n" +
                "   AppServiceClient -findCourses <city>\n" +
                "   AppServiceClient -findCourse <courseId>\n" +
                "   AppServiceClient -findInscriptions <userEmail>\n");
    }

}
