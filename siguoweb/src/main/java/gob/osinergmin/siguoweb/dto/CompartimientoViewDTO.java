package gob.osinergmin.siguoweb.dto;

import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.util.UtilComunes;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CompartimientoViewDTO {

	private Long idItem;  
    private Long idCompartimiento;
    private BigInteger numero;
    private String exclusivo;
    private String srv;             
    private BigDecimal capacidad;
    private String estado;
    private Long posicion;
    private Long idAlmacenamiento;    
    
    private List<ProductoCompartimientoViewDTO> listaProductos = new ArrayList<ProductoCompartimientoViewDTO>();
    private UnidadMedidaViewDTO unidadMedida = new UnidadMedidaViewDTO();
           
    private String productos;
    private String unProducto;
    private Date fechaCreacion;
    private Date fechaActualizacion;
    private String usuarioActualizacion;
    private String usuarioCreacion;
    private Long numTrazabilidad;
    //private String descripcionCapacidad;        
    private Long idCompartimientoSifonHacia;
    private String componenteAlmacenamientoSifon;
    private String formattedDate;
	private Integer index;   
	private Integer indexAlmacenamiento;
	private Date fechaProxPruebHermeticidad;
	
	private MaestroColumnaDTO IdTipoEstado;
	public CompartimientoViewDTO(){    	
    }
	
	//private Integer numCompartimiento;	

	public Integer getNumCompartimiento() {
		return index + 1;
	}

	public void setNumCompartimiento(Integer numCompartimiento) {
		//this.numCompartimiento = numCompartimiento;
		//do nothing
	}
	
	public Integer getIndexAlmacenamiento() {
		return indexAlmacenamiento;
	}

	public void setIndexAlmacenamiento(Integer indexAlmacenamiento) {
		this.indexAlmacenamiento = indexAlmacenamiento;
	}
	
	public String getSrv() {
		return srv;
	}

	public void setSrv(String srv) {
		this.srv = srv;
	}
	
	public String getDescripcionCapacidad() {
		String capacidad = "";
		if(unidadMedida==null || unidadMedida.getIdUnidadMedida()==null){
			return capacidad;
		}
		if (this.capacidad != null) {
			capacidad = UtilComunes.formatCapacidad(this.capacidad) + " " + unidadMedida.getNombreLargo();
		}else{
			capacidad = "0" + " " + unidadMedida.getNombreLargo();
		}
		return capacidad;
	}

	public void setDescripcionCapacidad(String descripcionCapacidad) {
		//this.descripcionCapacidad = descripcionCapacidad;
	}
	
	public UnidadMedidaViewDTO getUnidadMedida() {
		return unidadMedida;
	}

	public void setUnidadMedida(UnidadMedidaViewDTO unidadMedida) {
		this.unidadMedida = unidadMedida;
	}
	
	public String getProductos() {
	    String productos = "";
		for(ProductoCompartimientoViewDTO prods : listaProductos){
			productos += prods.getProducto().getNombreCorto() + ", ";
		}
		if(productos.length()>0){
			productos = productos.substring(0, productos.length()-2);
		}
	   return productos;
	}

	public void setProductos(String productos) {
		//do nothing
	    this.productos = productos;
	}

	public List<ProductoCompartimientoViewDTO> getListaProductos() {
		return listaProductos;
	}

	public void setListaProductos(List<ProductoCompartimientoViewDTO> listaProductos) {
		this.listaProductos = listaProductos;
	}
	
	public Long getIdCompartimiento() {
		return idCompartimiento;
	}

	public void setIdCompartimiento(Long idCompartimiento) {
		this.idCompartimiento = idCompartimiento;
	}

	public BigInteger getNumero() {
		return numero;
	}

	public void setNumero(BigInteger numero) {
		this.numero = numero;
	}

	public String getExclusivo() {
		return exclusivo;
	}

	public void setExclusivo(String exclusivo) {
		this.exclusivo = exclusivo;
	}

	public BigDecimal getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(BigDecimal capacidad) {
		this.capacidad = capacidad;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Long getPosicion() {
		return posicion;
	}

	public void setPosicion(Long posicion) {
		this.posicion = posicion;
	}

	public Long getIdAlmacenamiento() {
		return idAlmacenamiento;
	}

	public void setIdAlmacenamiento(Long idAlmacenamiento) {
		this.idAlmacenamiento = idAlmacenamiento;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public Date getFechaCreacion() {
	    return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
	    this.fechaCreacion = fechaCreacion;
	}

	public String getUnProducto() {
	    return unProducto;
	}

	public void setUnProducto(String unProducto) {
	    this.unProducto = unProducto;
	}

	public Date getFechaActualizacion() {
	    return fechaActualizacion;
	}

	public void setFechaActualizacion(Date fechaActualizacion) {
	    this.fechaActualizacion = fechaActualizacion;
	}

	public String getUsuarioActualizacion() {
	    return usuarioActualizacion;
	}

	public void setUsuarioActualizacion(String usuarioActualizacion) {
	    this.usuarioActualizacion = usuarioActualizacion;
	}

	public String getUsuarioCreacion() {
	    return usuarioCreacion;
	}

	public void setUsuarioCreacion(String usuarioCreacion) {
	    this.usuarioCreacion = usuarioCreacion;
	}

	public Long getNumTrazabilidad() {
	    return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
	    this.numTrazabilidad = numTrazabilidad;
	}

	public Date getFechaProxPruebHermeticidad() {
		return fechaProxPruebHermeticidad;
	}

	public void setFechaProxPruebHermeticidad(Date fechaProxPruebHermeticidad) {
		this.fechaProxPruebHermeticidad = fechaProxPruebHermeticidad;
	}

	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}

	public Long getIdCompartimientoSifonHacia() {
		return idCompartimientoSifonHacia;
	}

	public void setIdCompartimientoSifonHacia(Long idCompartimientoSifonHacia) {
		this.idCompartimientoSifonHacia = idCompartimientoSifonHacia;
	}

	public String getFormattedDate() {
		return formattedDate;
	}

	public void setFormattedDate(String formattedDate) {
		this.formattedDate = formattedDate;
	}

	public MaestroColumnaDTO getIdTipoEstado() {
		return IdTipoEstado;
	}

	public void setIdTipoEstado(MaestroColumnaDTO idTipoEstado) {
		IdTipoEstado = idTipoEstado;
	}

	public String getComponenteAlmacenamientoSifon() {
		return componenteAlmacenamientoSifon;
	}

	public void setComponenteAlmacenamientoSifon(String componenteAlmacenamientoSifon) {
		this.componenteAlmacenamientoSifon = componenteAlmacenamientoSifon;
	}

	public AlmacenamientoDTO getIdUnidMediCompartimiento() {
		// TODO Auto-generated method stub
		return null;
	}






	
//    private Long idAlmacenamiento;
//    private Integer capacidad;
//    private String exclusivo;
//    private String srv;
//    private Date fechaRegistro;
//    private Integer indice;
//
//    private String nombreUnidadMedidad;
//    private String productos;
//    private String unProducto;
//    private Date fechaCreacion;
//    private String usuarioCreacion;
//
//    private String descripcionCapacidad;
//    private Long numTrazabilidad;
    
//    public String getDescripcionCapacidad() {
//	String capacidadCompartimiento = "";
//	if(capacidad != null){
//	    capacidadCompartimiento = capacidad.toString() +" "+ nombreUnidadMedidad;
//	}
//        return capacidadCompartimiento;
//    }
//
//    public void setDescripcionCapacidad(String descripcionCapacidad) {
//        this.descripcionCapacidad = descripcionCapacidad;
//    }
//
//    public String getUnProducto() {
//        return unProducto;
//    }
//
//    public void setUnProducto(String unProducto) {
//        this.unProducto = unProducto;
//    }
//
//    public Long getIdCompartimiento() {
//	return idCompartimiento;
//    }
//
//    public void setIdCompartimiento(Long idCompartimiento) {
//	this.idCompartimiento = idCompartimiento;
//    }
//
//    public Long getIdAlmacenamiento() {
//	return idAlmacenamiento;
//    }
//
//    public void setIdAlmacenamiento(Long idAlmacenamiento) {
//	this.idAlmacenamiento = idAlmacenamiento;
//    }
//
//    public Integer getCapacidad() {
//	return capacidad;
//    }
//
//    public void setCapacidad(Integer capacidad) {
//	this.capacidad = capacidad;
//    }
//
//    public String getNombreUnidadMedidad() {
//	return nombreUnidadMedidad;
//    }
//
//    public void setNombreUnidadMedidad(String nombreUnidadMedidad) {
//	this.nombreUnidadMedidad = nombreUnidadMedidad;
//    }
//
//    public String getProductos() {
//	return productos;
//    }
//
//    public void setProductos(String productos) {
//	this.productos = productos;
//    }
//
//    public String getExclusivo() {
//        return exclusivo;
//    }
//
//    public void setExclusivo(String exclusivo) {
//        this.exclusivo = exclusivo;
//    }
//
//    public String getSrv() {
//        return srv;
//    }
//
//    public void setSrv(String srv) {
//        this.srv = srv;
//    }
//
//    public Date getFechaRegistro() {
//        return fechaRegistro;
//    }
//
//    public void setFechaRegistro(Date fechaRegistro) {
//        this.fechaRegistro = fechaRegistro;
//    }
//
//    public Integer getIndice() {
//        return indice;
//    }
//
//    public void setIndice(Integer indice) {
//        this.indice = indice;
//    }
//    
//    public Date getFechaCreacion() {
//        return fechaCreacion;
//    }
//
//    public void setFechaCreacion(Date fechaCreacion) {
//        this.fechaCreacion = fechaCreacion;
//    }
//
//    public String getUsuarioCreacion() {
//        return usuarioCreacion;
//    }
//
//    public void setUsuarioCreacion(String usuarioCreacion) {
//        this.usuarioCreacion = usuarioCreacion;
//    }
//
//    public Long getNumTrazabilidad() {
//        return numTrazabilidad;
//    }
//
//    public void setNumTrazabilidad(Long numTrazabilidad) {
//        this.numTrazabilidad = numTrazabilidad;
//    }
    
    
    
}
