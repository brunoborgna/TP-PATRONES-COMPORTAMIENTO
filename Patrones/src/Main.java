import chainOfResponsibility.Asistente;
import chainOfResponsibility.Coordinador;
import chainOfResponsibility.Handler;
import chainOfResponsibility.Profesor;
import chainOfResponsibility.Complejidad;

import comand.Action;
import comand.Cursado;
import comand.Command;
import comand.InscribirseCursado;
import comand.AbandonarCursado;
import comand.SolicitarCertificado;

import iterator.Curso;
import iterator.AlumnoIterator; // interfaz que agregamos

import Mediator.ChatMediator;
import Mediator.ChatRoom;

import Memento.Examen;
import Memento.HistorialRTA;
import Memento.Memento;

import Observer.Obs;

import State.Inscripcion;
import State.EnEspera;
import State.Inscrito;
import State.Cancelado;

import strategy.PromedioSimple;
import strategy.PromedioPonderado;
import strategy.ExamenExtra;

import templateMethod.ReporteAcademico;
import templateMethod.ReporteAlumno;
import templateMethod.ReporteCurso;

import visitor.AplicarBeca;
import visitor.Visitor;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1) chain of responsibility
        // problema: derivar solicitudes de tutoria segun complejidad
        System.out.println("1) chain of responsibility");
        Handler asistente = new Asistente();
        Handler profesor  = new Profesor();
        Handler coordinador = new Coordinador();
        asistente.setNext(profesor);
        profesor.setNext(coordinador);

        atenderSolicitud(asistente, "consulta rapida de sintaxis",   Complejidad.BASICO);
        atenderSolicitud(asistente, "dudas sobre tema practico",     Complejidad.INTERMEDIO);
        atenderSolicitud(asistente, "disenio y arquitectura avanzada", Complejidad.EXPERTO);
        System.out.println();

        // 2) command
        // problema: encapsular acciones del alumno como comandos (inscribirse, abandonar, solicitar certificado)
        System.out.println("2) command");
        Cursado cursado = new Cursado();
        Action invoker = new Action();

        Command cmdInscribir = new InscribirseCursado(cursado);
        Command cmdAbandonar = new AbandonarCursado(cursado);
        Command cmdCertificado = new SolicitarCertificado(cursado);

        invoker.setCommand(cmdInscribir);
        System.out.println("alumno: quiero inscribirme al curso");
        invoker.accionarMetodo();

        invoker.setCommand(cmdCertificado);
        System.out.println("alumno: necesito el certificado de cursado");
        invoker.accionarMetodo();

        invoker.setCommand(cmdAbandonar);
        System.out.println("alumno: finalmente voy a abandonar el cursado");
        invoker.accionarMetodo();
        System.out.println();

        // 3) iterator
        // problema: recorrer la lista de alumnos de un curso sin exponer su estructura interna
        System.out.println("3) iterator");
        Curso curso = new Curso();
        curso.agregarAlumnos(new iterator.Alumno("Ana"));
        curso.agregarAlumnos(new iterator.Alumno("Bruno"));
        curso.agregarAlumnos(new iterator.Alumno("Carla"));

        AlumnoIterator it = curso.iterator();
        while (it.hasNext()) {
            iterator.Alumno a = it.next();
            System.out.println("alumno en curso: " + a.getNombreAlumno());
        }
        System.out.println();

        // 4) mediator
        // problema: comunicacion entre usuarios sin acoplarlos directamente
        System.out.println("4) mediator");
        ChatMediator chat = new ChatRoom();

        Mediator.Usuario alumnoChat = new Mediator.Alumno(chat, "Lucia");
        Mediator.Usuario profeChat  = new Mediator.Profesor(chat, "Prof. Gomez");
        Mediator.Usuario alumno2Chat = new Mediator.Alumno(chat, "Diego");

        chat.agregarU(alumnoChat);
        chat.agregarU(profeChat);
        chat.agregarU(alumno2Chat);

        alumnoChat.enviar("hola profe, cuando es el parcial?");
        profeChat.enviar("el parcial es el viernes a las 10:00");
        System.out.println();

        // 5) memento
        // problema: guardar y restaurar el progreso de un examen en linea
        System.out.println("5) memento");
        Examen examen = new Examen();
        HistorialRTA historial = new HistorialRTA();

        examen.responder("p1: respuesta a\n");
        historial.guardar(examen.save());

        examen.responder("p2: respuesta b\n");
        historial.guardar(examen.save());

        examen.responder("p3: respuesta c (me arrepiento)\n");
        System.out.println("estado actual del examen:");
        System.out.println(examen.getRespuesta());

        // deshacer ultimo
        Memento previo = historial.deshacer();
        if (previo != null) examen.restore(previo);
        System.out.println("luego de deshacer un paso:");
        System.out.println(examen.getRespuesta());
        System.out.println();

        // 6) observer
        // problema: notificar cambios de horarios o avisos a los alumnos suscriptos
        System.out.println("6) observer");
        Observer.Curso cursoObs = new Observer.Curso();
        Obs alumnoObs1 = new Observer.Alumno("Mati");
        Obs alumnoObs2 = new Observer.Alumno("Agus");
        cursoObs.addObs(alumnoObs1);
        cursoObs.addObs(alumnoObs2);

        System.out.println("se cambia el horario del curso a las 18");
        cursoObs.setHorario(18); // notifica a todos
        System.out.println("se da de baja a 'Agus' de las notificaciones");
        cursoObs.removeObs(alumnoObs2);
        System.out.println("se cambia el horario del curso a las 20");
        cursoObs.setHorario(20); // notifica solo a Mati
        System.out.println();

        // 7) state
        // problema: gestionar estados de inscripcion (inscrito, en espera, cancelado)
        System.out.println("7) state");
        Inscripcion insc = new Inscripcion(new EnEspera());
        System.out.println("inscripcion: estado inicial -> " + insc.getEstado().getNombreEstado());
        System.out.println("inscripcion: pasando a inscrito");
        insc.cambiarEstado(new Inscrito());
        System.out.println("inscripcion: pasando a cancelado");
        insc.cambiarEstado(new Cancelado());
        System.out.println("estado final -> " + insc.getEstado().getNombreEstado());
        System.out.println();

        // 8) strategy
        // problema: calcular la nota final con distintas estrategias
        System.out.println("8) strategy");
        List<Integer> notas = Arrays.asList(7, 8, 9);
        strategy.Alumno alumnoNotas = new strategy.Alumno("Sofia", notas);

        System.out.println("estrategia: promedio simple");
        alumnoNotas.setEstrategia(new PromedioSimple());
        alumnoNotas.mostrarNotaFinal();

        System.out.println("estrategia: promedio ponderado");
        alumnoNotas.setEstrategia(new PromedioPonderado());
        alumnoNotas.mostrarNotaFinal();

        System.out.println("estrategia: examen extra (10)");
        alumnoNotas.setEstrategia(new ExamenExtra(10));
        alumnoNotas.mostrarNotaFinal();
        System.out.println();

        // 9) template method
        // problema: generar reportes con pasos comunes y contenido personalizable
        System.out.println("9) template method");
        ReporteAcademico repCurso = new ReporteCurso();
        ReporteAcademico repAlumno = new ReporteAlumno();

        System.out.println("reporte de curso:");
        repCurso.generarReporte();
        System.out.println("reporte de alumno:");
        repAlumno.generarReporte();
        System.out.println();

        // 10) visitor
        // problema: aplicar descuentos o becas a distintos tipos de alumnos sin tocar sus clases
        System.out.println("10) visitor");
        visitor.Alumno alumnoRegular = new visitor.AlumnoRegular("Nico", 10000);
        visitor.Alumno alumnoBecado  = new visitor.AlumnoBecado("Lu", 8000);

        Visitor aplicarBeca = new AplicarBeca();
        System.out.println("aplicando becas/beneficios...");
        alumnoRegular.aceptar(aplicarBeca);
        alumnoBecado.aceptar(aplicarBeca);

        System.out.println("fin de la demo");
    }

    private static void atenderSolicitud(Handler inicioCadena, String texto, Complejidad nivel) {
        inicioCadena.handle(texto, nivel);
    }
}
