package modelo;

import java.time.LocalDate;
import java.time.LocalTime;

public class AvisoGeneral extends Publicacion {
	private String titulo;
	private String cuerpo;
	public AvisoGeneral(int idPublicacion, LocalDate fecha, LocalTime hora, Usuario creador, String titulo, String cuerpo) {
		super(idPublicacion, fecha, hora, creador);
		this.titulo = titulo;
		this.cuerpo = cuerpo;
	}
	

	@Override
	public boolean contieneTexto(String buscar) {
		boolean existe = false;
		if(titulo.indexOf(buscar) != -1 || cuerpo.indexOf(buscar) != -1) existe = true; 
		return existe;
	}

	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getCuerpo() {
		return cuerpo;
	}
	public void setCuerpo(String cuerpo) {
		this.cuerpo = cuerpo;
	}
	@Override
	public String toString() {
		return "Aviso general ["+super.toString() +", titulo=" + titulo + ", cuerpo=" + cuerpo + "]\n";
	}
}
