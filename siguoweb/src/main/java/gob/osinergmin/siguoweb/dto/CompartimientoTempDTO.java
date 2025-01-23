 package gob.osinergmin.siguoweb.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoXCompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;

public class CompartimientoTempDTO {
   private Long idItem;
   private Long idCompartimiento;
   private BigInteger numero;
   private String exclusivo;
   private String sistemaRecVapores;
   private BigDecimal capacidad;
   private String estado;
   private String tipoEstado;
   private MdiMaestroColumna idTipoEstado;
   private Long posicion;
   private AlmacenamientoHerTempDTO idAlmacenamiento;
   private Long idAlmacenamientoItem;

   private List<ProductoXCompartimientoTempDTO> productoXCompartimientoList;
   private UnidadMedidaDTO idUnidMediCompartimiento;
   private Date fechaProxPruebHermeticidad;
   private String fechaProxPruebHermeticidadDDMMYYYY;
   private Long idCompartimientoSifonHacia;
   private String componenteAlmacenamientoSifon;

   
   
	public Long getIdAlmacenamientoItem() {
		return idAlmacenamientoItem;
	}
	
	public void setIdAlmacenamientoItem(Long idAlmacenamientoItem) {
		this.idAlmacenamientoItem = idAlmacenamientoItem;
	}

   public UnidadMedidaDTO getIdUnidMediCompartimiento() {
      return this.idUnidMediCompartimiento;
   }

   public void setIdUnidMediCompartimiento(UnidadMedidaDTO idUnidMediCompartimiento) {
      this.idUnidMediCompartimiento = idUnidMediCompartimiento;
   }

   public Long getIdCompartimiento() {
      return this.idCompartimiento;
   }

   public void setIdCompartimiento(Long idCompartimiento) {
      this.idCompartimiento = idCompartimiento;
   }

   public BigInteger getNumero() {
      return this.numero;
   }

   public void setNumero(BigInteger numero) {
      this.numero = numero;
   }

   public String getExclusivo() {
      return this.exclusivo;
   }

   public void setExclusivo(String exclusivo) {
      this.exclusivo = exclusivo;
   }

   public String getSistemaRecVapores() {
      return this.sistemaRecVapores;
   }

   public void setSistemaRecVapores(String sistemaRecVapores) {
      this.sistemaRecVapores = sistemaRecVapores;
   }

   public BigDecimal getCapacidad() {
      return this.capacidad;
   }

   public void setCapacidad(BigDecimal capacidad) {
      this.capacidad = capacidad;
   }

   public String getEstado() {
      return this.estado;
   }

   public void setEstado(String estado) {
      this.estado = estado;
   }

   public Long getPosicion() {
      return this.posicion;
   }

   public void setPosicion(Long posicion) {
      this.posicion = posicion;
   }

   public AlmacenamientoHerTempDTO getIdAlmacenamiento() {
      return this.idAlmacenamiento;
   }

   public void setIdAlmacenamiento(AlmacenamientoHerTempDTO idAlmacenamiento) {
      this.idAlmacenamiento = idAlmacenamiento;
   }



	   public List<ProductoXCompartimientoTempDTO> getProductoXCompartimientoList() {
		return productoXCompartimientoList;
   }

	public void setProductoXCompartimientoList(List<ProductoXCompartimientoTempDTO> productoXCompartimientoList) {
      this.productoXCompartimientoList = productoXCompartimientoList;
   }

public String getTipoEstado() {
      return this.tipoEstado;
   }

   public void setTipoEstado(String tipoEstado) {
      this.tipoEstado = tipoEstado;
   }

   public MdiMaestroColumna getIdTipoEstado() {
      return this.idTipoEstado;
   }

   public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
      this.idTipoEstado = idTipoEstado;
   }

   public Date getFechaProxPruebHermeticidad() {
      return this.fechaProxPruebHermeticidad;
   }

   public void setFechaProxPruebHermeticidad(Date fechaProxPruebHermeticidad) {
      this.fechaProxPruebHermeticidad = fechaProxPruebHermeticidad;
   }

   public String getFechaProxPruebHermeticidadDDMMYYYY() {
      return this.fechaProxPruebHermeticidadDDMMYYYY;
   }

   public void setFechaProxPruebHermeticidadDDMMYYYY(String fechaProxPruebHermeticidadDDMMYYYY) {
      this.fechaProxPruebHermeticidadDDMMYYYY = fechaProxPruebHermeticidadDDMMYYYY;
   }

   public Long getIdCompartimientoSifonHacia() {
      return this.idCompartimientoSifonHacia;
   }

   public void setIdCompartimientoSifonHacia(Long idCompartimientoSifonHacia) {
      this.idCompartimientoSifonHacia = idCompartimientoSifonHacia;
   }

   public String getComponenteAlmacenamientoSifon() {
      return this.componenteAlmacenamientoSifon;
   }

   public void setComponenteAlmacenamientoSifon(String componenteAlmacenamientoSifon) {
      this.componenteAlmacenamientoSifon = componenteAlmacenamientoSifon;
   }

public Long getIdItem() {
	return idItem;
}

public void setIdItem(Long idItem) {
	this.idItem = idItem;
}
   
   
}