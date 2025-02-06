 package gob.osinergmin.siguoweb.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoXCompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;

import java.math.BigInteger;

public class ProductoXCompartimientoTempDTO {
	
   private Long idItem;
   private Long idCompartimiento;
   private Long idProducto;
   private String estado;
   private Integer capacidad;
   private CompartimientoTempDTO compartimiento;
   private ProductoViewDTO producto;
   private BigInteger numeroProducto;
   private BigInteger numeroCompartimiento;
   private String estadoVigencia;
   private Long idProductoXCompartimiento;
   private Long tipoEstado;
   private MdiMaestroColumna idTipoEstado;

   public ProductoViewDTO getProducto() {
      return this.producto;
   }

   public void setProducto(ProductoViewDTO producto) {
      this.producto = producto;
   }

   public BigInteger getNumeroProducto() {
      return this.numeroProducto;
   }

   public void setNumeroProducto(BigInteger numeroProducto) {
      this.numeroProducto = numeroProducto;
   }

   public BigInteger getNumeroCompartimiento() {
      return this.numeroCompartimiento;
   }

   public void setNumeroCompartimiento(BigInteger numeroCompartimiento) {
      this.numeroCompartimiento = numeroCompartimiento;
   }

   public String getEstadoVigencia() {
      return this.estadoVigencia;
   }

   public void setEstadoVigencia(String estadoVigencia) {
      this.estadoVigencia = estadoVigencia;
   }

   public Long getIdProductoXCompartimiento() {
      return this.idProductoXCompartimiento;
   }

   public void setIdProductoXCompartimiento(Long idProductoXCompartimiento) {
      this.idProductoXCompartimiento = idProductoXCompartimiento;
   }

   public Long getIdCompartimiento() {
      return this.idCompartimiento;
   }

   public void setIdCompartimiento(Long idCompartimiento) {
      this.idCompartimiento = idCompartimiento;
   }

   public Long getIdProducto() {
      return this.idProducto;
   }

   public void setIdProducto(Long idProducto) {
      this.idProducto = idProducto;
   }

   public String getEstado() {
      return this.estado;
   }

   public void setEstado(String estado) {
      this.estado = estado;
   }

   public Integer getCapacidad() {
      return this.capacidad;
   }

   public void setCapacidad(Integer capacidad) {
      this.capacidad = capacidad;
   }

   public CompartimientoTempDTO getCompartimiento() {
      return this.compartimiento;
   }

   public void setCompartimiento(CompartimientoTempDTO compartimiento) {
      this.compartimiento = compartimiento;
   }

   
	public Long getTipoEstado() {
		return tipoEstado;
	}
	
	public void setTipoEstado(Long tipoEstado) {
		this.tipoEstado = tipoEstado;
   }

	public MdiMaestroColumna getIdTipoEstado() {
		return idTipoEstado;
	}
	
	public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
      this.idTipoEstado = idTipoEstado;
}

	public Long getIdItem() {
		return idItem;
	}
	
	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}
   
   
}