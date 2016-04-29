package gob.osinergmin.siguoweb.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase de dominio.
 * @author Erick Ortiz
 * @version 1.0
 */
public class CoordenadaViewDTO {	
	private Long idCoordenada;
	private String banda;
	private String estado;	
	private MaestroColumnaViewDTO tipoCoordenada;	
	private List<PuntoViewDTO> listaPuntos;
	private Long idDireccionEmpSup;
	private Long idDireccionRegion;
	private Long idDireccionUniSup;
	private Integer indexDireccion;
	
	public CoordenadaViewDTO(){		
	}
	
	public Integer getIndexDireccion() {
		return indexDireccion;
	}

	public void setIndexDireccion(Integer indexDireccion) {
		this.indexDireccion = indexDireccion;
	}
	 
	public Long getIdCoordenada() {
		return idCoordenada;
	}

	public void setIdCoordenada(Long idCoordenada) {
		this.idCoordenada = idCoordenada;
	}

	public String getBanda() {
		return banda;
	}

	public void setBanda(String banda) {
		this.banda = banda;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public MaestroColumnaViewDTO getTipoCoordenada() {
		return tipoCoordenada;
	}

	public void setTipoCoordenada(MaestroColumnaViewDTO tipoCoordenada) {
		this.tipoCoordenada = tipoCoordenada;
	}

	public List<PuntoViewDTO> getListaPuntos() {
		return listaPuntos;
	}

	public void setListaPuntos(List<PuntoViewDTO> listaPuntos) {
		this.listaPuntos = listaPuntos;
	}

	public Long getIdDireccionEmpSup() {
		return idDireccionEmpSup;
	}

	public void setIdDireccionEmpSup(Long idDireccionEmpSup) {
		this.idDireccionEmpSup = idDireccionEmpSup;
	}

	public Long getIdDireccionRegion() {
		return idDireccionRegion;
	}

	public void setIdDireccionRegion(Long idDireccionRegion) {
		this.idDireccionRegion = idDireccionRegion;
	}

	public Long getIdDireccionUniSup() {
		return idDireccionUniSup;
	}

	public void setIdDireccionUniSup(Long idDireccionUniSup) {
		this.idDireccionUniSup = idDireccionUniSup;
	}

	/**
	 * agregar Punto a lista de Puntos.
	 * @param punto Punto a agregar a la lista.
	 */
	public void agregarPunto(PuntoViewDTO punto){
		if(this.listaPuntos == null){
			this.listaPuntos = new ArrayList<PuntoViewDTO>();
		}
		this.listaPuntos.add(punto);
	}
}

