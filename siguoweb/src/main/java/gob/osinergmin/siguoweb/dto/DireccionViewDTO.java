package gob.osinergmin.siguoweb.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class DireccionViewDTO {

	private Long idDireccion;
	private String numeroVia;
	private String numeroDepartamento;
	private String manzana;
	private String lote;
	private String kilometro;
	private String interior;
	private String etapa;
	private String referencia;
	private String urbanizacion;
	private String blockChalet;
	 private String direccionCompleta;
	private String descripcionVia;
	private String estado;
	private MaestroColumnaViewDTO tipoDireccion = new MaestroColumnaViewDTO();
	private MaestroColumnaViewDTO tipoVia = new MaestroColumnaViewDTO();
	private UbigeoViewDTO departamento = new UbigeoViewDTO();
	private UbigeoViewDTO provincia = new UbigeoViewDTO();
	private UbigeoViewDTO distrito = new UbigeoViewDTO(); // relacion con ubigeo
	private List<CoordenadaViewDTO> listaCoordenadas;
	// adicionales
	private Integer index;
	private Date fechaCreacion;
	private String usuarioCreacion;

	public void setCoordenadaXY(String coordenadaX, String coordenadaY) {
		if (isTieneCoordenada()) {
			CoordenadaViewDTO coordenada = this.getListaCoordenadas().get(0);
			PuntoViewDTO puntoDTO = null;
			if (!CollectionUtils.isEmpty(coordenada.getListaPuntos())) {
				puntoDTO = coordenada.getListaPuntos().get(0);
			}
			puntoDTO.setCoordenadaX(coordenadaX);
			puntoDTO.setCoordenadaY(coordenadaY);
		} else {
			setListaCoordenadas(new ArrayList<CoordenadaViewDTO>());
			CoordenadaViewDTO coordenada = new CoordenadaViewDTO();
			coordenada.setEstado("SI");
			// coordenada.setIdCoordenada(1L);
			MaestroColumnaViewDTO tipo = new MaestroColumnaViewDTO();
			tipo.setDescripcion("GPS");
			coordenada.setTipoCoordenada(tipo);
			PuntoViewDTO punto = new PuntoViewDTO();
			// punto.setIdPunto(1L);
			punto.setCoordenadaX(coordenadaX);
			punto.setCoordenadaY(coordenadaY);
			coordenada.agregarPunto(punto);
		}
	}

	public UbigeoViewDTO getDepartamento() {
		return departamento;
	}

	public void setDepartamento(UbigeoViewDTO departamento) {
		this.departamento = departamento;
	}

	public UbigeoViewDTO getProvincia() {
		return provincia;
	}

	public void setProvincia(UbigeoViewDTO provincia) {
		this.provincia = provincia;
	}

	public Long getIdDireccion() {
		return idDireccion;
	}

	public void setIdDireccion(Long idDireccion) {
		this.idDireccion = idDireccion;
	}

	public String getNumeroVia() {
		return numeroVia;
	}

	public void setNumeroVia(String numeroVia) {
		this.numeroVia = numeroVia;
	}

	public String getNumeroDepartamento() {
		return numeroDepartamento;
	}

	public void setNumeroDepartamento(String numeroDepartamento) {
		this.numeroDepartamento = numeroDepartamento;
	}

	public String getManzana() {
		return manzana;
	}

	public void setManzana(String manzana) {
		this.manzana = manzana;
	}

	public String getLote() {
		return lote;
	}

	public void setLote(String lote) {
		this.lote = lote;
	}

	public String getKilometro() {
		return kilometro;
	}

	public void setKilometro(String kilometro) {
		this.kilometro = kilometro;
	}

	public String getInterior() {
		return interior;
	}

	public void setInterior(String interior) {
		this.interior = interior;
	}

	public String getEtapa() {
		return etapa;
	}

	public void setEtapa(String etapa) {
		this.etapa = etapa;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getUrbanizacion() {
		return urbanizacion;
	}

	public void setUrbanizacion(String urbanizacion) {
		this.urbanizacion = urbanizacion;
	}

	public String getDescripcionVia() {
		return descripcionVia;
	}

	public void setDescripcionVia(String descripcion) {
		this.descripcionVia = descripcion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getBlockChalet() {
		return blockChalet;
	}

	public void setBlockChalet(String blockChalet) {
		this.blockChalet = blockChalet;
	}

	public void setDireccionCompleta(String direccionCompleta) {
		 this.direccionCompleta = direccionCompleta;
	}

	public MaestroColumnaViewDTO getTipoDireccion() {
		return tipoDireccion;
	}

	public void setTipoDireccion(MaestroColumnaViewDTO tipoDireccion) {
		this.tipoDireccion = tipoDireccion;
	}

	public MaestroColumnaViewDTO getTipoVia() {
		return tipoVia;
	}

	public void setTipoVia(MaestroColumnaViewDTO tipoVia) {
		this.tipoVia = tipoVia;
	}

	// public UbigeoWSBO getUbigeo() {
	// return ubigeo;
	// }
	//
	// public void setUbigeo(UbigeoWSBO ubigeo) {
	// this.ubigeo = ubigeo;
	// }

	public List<CoordenadaViewDTO> getListaCoordenadas() {
		return listaCoordenadas;
	}

	public void setListaCoordenadas(List<CoordenadaViewDTO> listaCoordenadas) {
		this.listaCoordenadas = listaCoordenadas;
	}

	public UbigeoViewDTO getDistrito() {
		return distrito;
	}

	public void setDistrito(UbigeoViewDTO distrito) {
		this.distrito = distrito;
	}

	/**
	 * agregar Coordenada a lista de Coordenadas.
	 * 
	 * @param coordenada
	 *            Coordenada a agregar a la lista.
	 */
	public void agregarCoordenada(CoordenadaViewDTO coordenada) {
		if (this.listaCoordenadas == null) {
			this.listaCoordenadas = new ArrayList<CoordenadaViewDTO>();
		}
		this.listaCoordenadas.clear();
		this.listaCoordenadas.add(coordenada);
	}

	// adicionales

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer indice) {
		this.index = indice;
	}

	/**
	 * Devuelve true si se tiene coordenadas
	 * 
	 * @return
	 */
	public boolean isTieneCoordenada() {
		if (!CollectionUtils.isEmpty(listaCoordenadas)) {
			return true;
		}
		return false;
	}

	public String getCoordenadaTexto() {
		String cad = "";
		if (isTieneCoordenada()) {
			CoordenadaViewDTO coordenadaView = listaCoordenadas.get(0);
			PuntoViewDTO puntoView = null;
			if (!CollectionUtils.isEmpty(coordenadaView.getListaPuntos())) {
				puntoView = coordenadaView.getListaPuntos().get(0);
			}
			if (!puntoView.getCoordenadaX().isEmpty() && !puntoView.getCoordenadaX().isEmpty()) {
				cad = ((coordenadaView.getTipoCoordenada() != null) ? coordenadaView.getTipoCoordenada().getDescripcion() : "")  + ": " + 
					((coordenadaView.getBanda() != null) ? coordenadaView.getBanda() : "") + 
					((puntoView != null) ? puntoView.getCoordenadaX() + "," + puntoView.getCoordenadaY() : "");
			}
		} else {
			cad = "";
		}
		return cad;
	}

	public void setCoordenadaTexto(String coordenadaTexto) {
		// nothing
	}

	public String getDireccionCompleta() {
//		return this.direccionCompleta;
		if(direccionCompleta!=null){
			return this.direccionCompleta;
		}else{
			String direccionCompleta = "";
			if (tipoVia != null && tipoVia.getIdMaestroColumna() != null) {
				direccionCompleta = direccionCompleta + tipoVia.getDescripcion()
						+ " ";
			}
			if (descripcionVia != null) {
				direccionCompleta = direccionCompleta + descripcionVia + " ";
			}
			if (numeroVia != null) {
				direccionCompleta = direccionCompleta + numeroVia + " ";
			}
			if (numeroDepartamento != null) {
				direccionCompleta = direccionCompleta + numeroDepartamento + " ";
			}
			if (interior != null && interior.trim().length() > 0) {
				direccionCompleta = direccionCompleta + "INT " + interior + " ";
			}
			if (blockChalet != null && blockChalet.trim().length() > 0) {
				direccionCompleta = direccionCompleta + "BLOCK " + blockChalet
						+ " ";
			}
			if (manzana != null && manzana.trim().length() > 0) {
				direccionCompleta = direccionCompleta + "MZ " + manzana + " ";
			}
			if (lote != null && lote.trim().length() > 0) {
				direccionCompleta = direccionCompleta + "LT " + lote + " ";
			}
			if (kilometro != null) {
				direccionCompleta = direccionCompleta + "KM " + kilometro + " ";
			}
			if (etapa != null && etapa.trim().length() > 0) {
				direccionCompleta = direccionCompleta + "ETAPA " + etapa;
			}
			return direccionCompleta;
		}		
	}

	public Date getFechaCreacion() {
	    return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
	    this.fechaCreacion = fechaCreacion;
	}

	public String getUsuarioCreacion() {
	    return usuarioCreacion;
	}

	public void setUsuarioCreacion(String usuarioCreacion) {
	    this.usuarioCreacion = usuarioCreacion;
	}
	
	

}
