package test;

import java.time.LocalDate;
import java.time.LocalTime;

import modelo.Sistema;

//Parcial 2023
//Realizado 18-10-2025
//Tiempo utilizado: 1:15 minutos de 2 horas
//Dificultades: Error bobos de informacion. Cosas mal tipeadas
//Nota estimada: 7-10

public class Test {

	public static void main(String[] args) {
		Sistema s = new Sistema();
		
		try {
			System.out.println("Test 1");
			s.agregarUsuario("usuarioCreador1", LocalDate.of(2023, 9, 1));
			s.agregarUsuario("usuarioCreador2", LocalDate.of(2023, 9, 2));
			s.agregarUsuario("usuarioCreador3", LocalDate.of(2023, 9, 3));
			s.agregarUsuario("usuarioCreador4", LocalDate.of(2023, 9, 4));
			s.agregarUsuario("usuarioCreador5", LocalDate.of(2023, 9, 5));
			s.agregarUsuario("usuarioLector1", LocalDate.of(2023, 9, 6));
			s.agregarUsuario("usuarioLector2", LocalDate.of(2023, 9, 7));
			s.agregarUsuario("usuarioLector3", LocalDate.of(2023, 9, 8));
			System.out.println(s.getLstUsuarios());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		try {
			System.out.println("Test 2");
			s.agregarPosteo(LocalDate.of(2023, 10, 1),LocalTime.of(10, 0), s.traerUsuario("usuarioCreador1"),
					"Que di es el segundo parcial de OO1",true);
			s.agregarPosteo(LocalDate.of(2023, 10, 5),LocalTime.of(11, 0), s.traerUsuario("usuarioCreador2"),
					"Comenten de que pais me estan leyendo",true);
			s.agregarPosteo(LocalDate.of(2023, 10, 10),LocalTime.of(12, 0), s.traerUsuario("usuarioCreador3"),
					"Hoy nos reunimos en mi casa",false);
			s.agregarAvisoGeneral(LocalDate.of(2023, 10, 15),LocalTime.of(13, 0), s.traerUsuario("usuarioCreador4"),
					"Alerta para vecinos de Lanus","Anuncian fuertes lluvias para las 18hs");
			s.agregarAvisoGeneral(LocalDate.of(2023, 10, 20),LocalTime.of(14, 0), s.traerUsuario("usuarioCreador5"),
					"Informacion inportante","La facultad permanecera abierta hasta las 20hs");
			System.out.println(s.getLstPublicaciones());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		

		System.out.println("Test 3");
		s.agregarComentario(111, s.traerPublicacion(
				s.traerUsuario("usuarioCreador2").getNombreUsuario(),
				LocalDate.of(2023, 10, 5),
				LocalTime.of(11, 0)), 
				s.traerUsuario("usuarioLector2"), 
				"Uruguay");
		s.agregarComentario(222, s.traerPublicacion(
				s.traerUsuario("usuarioCreador2").getNombreUsuario(),
				LocalDate.of(2023, 10, 5),
				LocalTime.of(11, 0)), 
				s.traerUsuario("usuarioLector3"), 
				"Chile");
		s.agregarComentario(333, s.traerPublicacion(
				s.traerUsuario("usuarioCreador1").getNombreUsuario(),
				LocalDate.of(2023, 10, 1),
				LocalTime.of(10, 0)), 
				s.traerUsuario("usuarioLector1"), 
				"No recuerdo");
		s.agregarComentario(444, s.traerPublicacion(
				s.traerUsuario("usuarioCreador1").getNombreUsuario(),
				LocalDate.of(2023, 10, 1),
				LocalTime.of(10, 0)), 
				s.traerUsuario("usuarioLector2"), 
				"Es el martes 17/10/2023");
		System.out.println(s.getLstComentarios());
		
		System.out.println("Test 4");
		System.out.println(s.traerPublicacionesPublicas(LocalDate.of(2023, 10, 5), LocalDate.of(2023, 10, 17)));
		
		System.out.println("Test 5");
		System.out.println(s.traerPublicacionesQueContenganTexto("de"));
		
		System.out.println("Test 6");
		System.out.println(s.traerComentariosEnPosteosPorUsuario(s.traerUsuario("usuarioLector2")));
		
		
		try {
			System.out.println("Test 7");
			s.agregarUsuario("usuarioCreador1", LocalDate.of(2023, 9, 1));
			System.out.println(s.getLstUsuarios());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		try {
			System.out.println("Test 8");
			s.agregarPosteo(LocalDate.of(2023, 10, 1),LocalTime.of(10, 0), s.traerUsuario("usuarioCreador1"),
					"Que di es el segundo parcial de OO1",true);
			System.out.println(s.getLstPublicaciones());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
