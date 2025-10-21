package modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Sistema {

	private List<Usuario> lstUsuarios;
	private List<Publicacion> lstPublicaciones;
	private List<Comentario> lstComentarios;
	public Sistema() {
		this.lstUsuarios = new ArrayList<Usuario>();
		this.lstPublicaciones = new ArrayList<Publicacion>();
		this.lstComentarios = new ArrayList<Comentario>();
	}
	
	public Usuario traerUsuario(String nombreUsuario) {
		Usuario o = null;
		int i = 0;
		while(o == null && i < lstUsuarios.size()) {
			if(lstUsuarios.get(i).getNombreUsuario().equalsIgnoreCase(nombreUsuario)) {
				o = lstUsuarios.get(i);
			}
			i++;
		}
		return o;
	}
	
	public boolean agregarUsuario(String nombreUsuario, LocalDate fechaAlta) throws Exception {
		if(traerUsuario(nombreUsuario) != null) throw new Exception("Error: El usuario ya esta registrado!");
		
		int id = 1;
		if(!lstUsuarios.isEmpty()) id= lstUsuarios.get(lstUsuarios.size()-1).getIdUsuario()+1;
		return lstUsuarios.add(new Usuario(id, nombreUsuario, fechaAlta));
	}
	
	public Publicacion traerPublicacion(String nombreUsuario, LocalDate fecha, LocalTime hora) {
		Publicacion o = null;
		Usuario usuario = traerUsuario(nombreUsuario);
		int i = 0;
		while(usuario != null && o == null && i < lstPublicaciones.size()) {
			if(lstPublicaciones.get(i).getCreador().equals(usuario)
					&& lstPublicaciones.get(i).getFecha().equals(fecha) 
					&& lstPublicaciones.get(i).getHora().equals(hora)) {
				o = lstPublicaciones.get(i);
			}
			i++;
		}
		return o;
	}
	
	public boolean agregarPosteo(LocalDate fecha, LocalTime hora, Usuario creador, String texto, boolean publico) throws Exception {
		if(traerPublicacion(creador.getNombreUsuario(),fecha,hora) != null) throw new Exception("Error: Ya existe una publicacion con el mismo autor, fecha y hora!");
		
		int id = 1;
		if(!lstPublicaciones.isEmpty()) id= lstPublicaciones.get(lstPublicaciones.size()-1).getIdPublicacion()+1;
		return lstPublicaciones.add(new Posteo(id, fecha, hora, creador, texto, publico));
	}
	
	public boolean agregarAvisoGeneral(LocalDate fecha, LocalTime hora, Usuario creador, String titulo, String cuerpo) throws Exception {
		if(traerPublicacion(creador.getNombreUsuario(),fecha,hora) != null) throw new Exception("Error: Ya existe una publicacion con el mismo autor, fecha y hora!");
		
		int id = 1;
		if(!lstPublicaciones.isEmpty()) id= lstPublicaciones.get(lstPublicaciones.size()-1).getIdPublicacion()+1;
		return lstPublicaciones.add(new AvisoGeneral(id, fecha, hora, creador, titulo, cuerpo));
	}
	
	public boolean agregarComentario(int identificacion, Publicacion publicacion, Usuario usuario, String texto)  {
		int id = 1;
		if(!lstComentarios.isEmpty()) id= lstComentarios.get(lstComentarios.size()-1).getIdComentario()+1;
		return lstComentarios.add(new Comentario(id, identificacion, publicacion, usuario, texto));
	}
	
	public List<Publicacion> traerPublicacionesPublicas(LocalDate fechaDesde, LocalDate fechaHasta){
		List<Publicacion> publicacionesPublicas = new ArrayList<Publicacion>();
		
		for(Publicacion p: lstPublicaciones) {
			if((p instanceof AvisoGeneral || (p instanceof Posteo && ((Posteo)p).isPublico()))  && 
					(p.getFecha().equals(fechaDesde) || p.getFecha().equals(fechaHasta)||
					(p.getFecha().isAfter(fechaDesde) && p.getFecha().isBefore(fechaHasta)))) {
				publicacionesPublicas.add(p);
			}
		}
		return publicacionesPublicas;
		
	}
	
	public List<Comentario> traerComentariosEnPosteosPorUsuario(Usuario usuario){
		List<Comentario> comentarios = new ArrayList<Comentario>();
		
		for(Comentario c: lstComentarios) {
			if(c.getPublicacion() instanceof Posteo && c.getUsuario().equals(usuario)) {
				comentarios.add(c);
			}
		}
		return comentarios;
	}
	
	
	public List<Publicacion> traerPublicacionesQueContenganTexto(String texto){
		List<Publicacion> publicacionesConTexto = new ArrayList<Publicacion>();
		
		for(Publicacion p: lstPublicaciones) {
			if(p.contieneTexto(texto)) {
				publicacionesConTexto.add(p);
			}
		}
		return publicacionesConTexto;
		
	}
	
	
	public List<Usuario> getLstUsuarios() {
		return lstUsuarios;
	}
	public void setLstUsuarios(List<Usuario> lstUsuarios) {
		this.lstUsuarios = lstUsuarios;
	}
	public List<Publicacion> getLstPublicaciones() {
		return lstPublicaciones;
	}
	public void setLstPublicaciones(List<Publicacion> lstPublicaciones) {
		this.lstPublicaciones = lstPublicaciones;
	}
	public List<Comentario> getLstComentarios() {
		return lstComentarios;
	}
	public void setLstComentarios(List<Comentario> lstComentarios) {
		this.lstComentarios = lstComentarios;
	}
	
}
