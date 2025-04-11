package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoDTO;
import gob.osinergmin.mdicommon.domain.dto.CompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoXCompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.domain.PghCompartimientoTemp;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghCompartimientoHermTemp;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimiento;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimientoTemp;
import gob.osinergmin.siguoweb.dto.AlmacenamientoHerTempDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoTempDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoXCompartimientoTempDTO;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

/**
 * Convierte de PghCompartimiento a CompartimientoViewDTO y viceversa
 * @author eortiz
 *
 */
public class CompartimientoBuilder {
	
	private static final Logger LOG = LoggerFactory.getLogger(CompartimientoBuilder.class);
	
	/* OSINE_SFS-598 - RSIS 11 - Inicio */
	public static List<CompartimientoDTO> toListCompartimientoDto(List<PghCompartimiento> listaCompartimiento){
		CompartimientoDTO compartimientoDTO;
		List<CompartimientoDTO> retorno = new ArrayList<CompartimientoDTO>();
	    if(listaCompartimiento != null){
	    	for (PghCompartimiento compartimientoPgh : listaCompartimiento) {
	    		compartimientoDTO = toCompartimientoDto(compartimientoPgh);
                retorno.add(compartimientoDTO);
            }
	    }
	    return retorno;
	}
	
	public static CompartimientoDTO toCompartimientoDto(PghCompartimiento compartimientoPgh){
		CompartimientoDTO compartimientoDTO = null;
		if(compartimientoPgh!=null){
			compartimientoDTO = new CompartimientoDTO();
			compartimientoDTO.setNumero(compartimientoPgh.getNumero());
			compartimientoDTO.setIdCompartimiento(compartimientoPgh.getIdCompartimiento());
			compartimientoDTO.setExclusivo(compartimientoPgh.getExclusivo());
			compartimientoDTO.setSistemaRecVapores(compartimientoPgh.getSistemaRecVapores());
			compartimientoDTO.setCapacidad(compartimientoPgh.getCapacidad());
			compartimientoDTO.setEstado(compartimientoPgh.getEstado());
			compartimientoDTO.setFechaProxPruebHermeticidad(compartimientoPgh.getFechaProxPruebHermeticidad());
			compartimientoDTO.setIdCompartimientoSifonHacia(compartimientoPgh.getIdCompartimientoSifonHacia());
			if(compartimientoPgh.getFechaProxPruebHermeticidad() != null){
				String formattedDate = new SimpleDateFormat("dd/MM/yyyy").format(compartimientoPgh.getFechaProxPruebHermeticidad());
				compartimientoDTO.setFechaProxPruebHermeticidadDDMMYYYY(formattedDate);
			}
			
			if(compartimientoPgh.getIdUnidMediCompartimiento()!=null){
				UnidadMedidaDTO unidad = new UnidadMedidaDTO();
				unidad.setIdUnidadMedida(compartimientoPgh.getIdUnidMediCompartimiento().getIdUnidadMedida());
				unidad.setNombreCorto(compartimientoPgh.getIdUnidMediCompartimiento().getAbreviatura());
				unidad.setNombreLargo(compartimientoPgh.getIdUnidMediCompartimiento().getDescripcion());
				compartimientoDTO.setIdUnidMediCompartimiento(unidad);
			}
			
			if(compartimientoPgh.getIdAlmacenamiento()!=null){
				AlmacenamientoDTO almacenamiento = new AlmacenamientoDTO();
				almacenamiento.setIdAlmacenamiento(compartimientoPgh.getIdAlmacenamiento().getIdAlmacenamiento());
				almacenamiento.setCapacidad(compartimientoPgh.getIdAlmacenamiento().getCapacidad());
				compartimientoDTO.setIdAlmacenamiento(almacenamiento);
			}
			
			/*if(compartimientoPgh.getPghProductoXCompartimientoList()!=null){
				almacenamiento.setCantidadCompartimientos((long)almacenamientoPgh.getPghCompartimientoList().size());
			}*/
			// REQF-002 - BITMINDS - Inicio
			if (compartimientoPgh.getIdTipoEstado() != null) {
				MaestroColumnaDTO maestroColumnaDTO =  new MaestroColumnaDTO();
				maestroColumnaDTO.setIdMaestroColumna(compartimientoPgh.getIdTipoEstado().getIdMaestroColumna());
				maestroColumnaDTO.setDescripcion(compartimientoPgh.getIdTipoEstado().getDescripcion());
				compartimientoDTO.setIdTipoEstado(maestroColumnaDTO);
			}
			// REQF-002 - BITMINDS - Fin
			if(compartimientoPgh.getPghProductoXCompartimientoList()!=null){
				//List<ProductoXCompartimientoDTO> listaProductoXCompartimientoDTO = new ArrayList<ProductoXCompartimientoDTO>();
				compartimientoDTO.setProductoXCompartimientoList(new ArrayList<ProductoXCompartimientoDTO>());
				ProductoXCompartimientoDTO productoXCompartimientoDTO = null;
				ProductoDTO productoDTO = null;
				CompartimientoDTO compartimiento = null;
				
				for(PghProductoXCompartimiento pc  : compartimientoPgh.getPghProductoXCompartimientoList()){
					
					productoXCompartimientoDTO = new ProductoXCompartimientoDTO();
					productoXCompartimientoDTO.setIdProductoXCompartimiento(pc.getIdProductoXCompartimiento());
					productoXCompartimientoDTO.setEstado(pc.getEstado());
					// REQF-002 - BITMINDS - Inicio
					productoXCompartimientoDTO.setIdTipoEstado(pc.getIdTipoEstado());
					// REQF-002 - BITMINDS - Fin

					if(pc.getIdCompartimiento()!=null){
						compartimiento = new CompartimientoDTO();
						compartimiento.setIdCompartimiento(pc.getIdCompartimiento().getIdCompartimiento());
					}
					productoXCompartimientoDTO.setCompartimiento(compartimiento);
					
					if(pc.getIdProducto()!=null){
						productoDTO = new ProductoDTO();
						productoDTO.setIdProducto(pc.getIdProducto().getIdProducto());
						productoDTO.setCodigo(pc.getIdProducto().getCodigo());
						productoDTO.setNombreCorto(pc.getIdProducto().getNombreCorto());
						productoDTO.setNombreLargo(pc.getIdProducto().getNombreLargo());
						productoXCompartimientoDTO.setProducto(productoDTO);
					}
					productoXCompartimientoDTO.setProducto(productoDTO);
					
					compartimientoDTO.getProductoXCompartimientoList().add(productoXCompartimientoDTO);
				}
			}
		}
		return compartimientoDTO;
	}
	
	public static List<CompartimientoTempDTO> toListCompartimientoDtoTemp(List<PghCompartimientoHermTemp> listaCompartimiento){
		CompartimientoTempDTO compartimientoDTO;
		List<CompartimientoTempDTO> retorno = new ArrayList<CompartimientoTempDTO>();
	    if(listaCompartimiento != null){
	    	for (PghCompartimientoHermTemp compartimientoPgh : listaCompartimiento) {
	    		compartimientoDTO = toCompartimientoDtoTemp(compartimientoPgh);
                retorno.add(compartimientoDTO);
            }
	    }
	    return retorno;
	}
	
	public static CompartimientoTempDTO toCompartimientoDtoTemp(PghCompartimientoHermTemp compartimientoPgh){
		CompartimientoTempDTO compartimientoDTO = null;
		if(compartimientoPgh!=null){
			compartimientoDTO = new CompartimientoTempDTO();
			compartimientoDTO.setNumero(compartimientoPgh.getNumero());
			compartimientoDTO.setIdItem(compartimientoPgh.getIdItem());
			compartimientoDTO.setIdCompartimiento(compartimientoPgh.getIdCompartimiento());
			compartimientoDTO.setExclusivo(compartimientoPgh.getExclusivo());
			compartimientoDTO.setSistemaRecVapores(compartimientoPgh.getSistemaRecVapores());
			compartimientoDTO.setCapacidad(compartimientoPgh.getCapacidad());
			compartimientoDTO.setEstado(compartimientoPgh.getEstado());
			compartimientoDTO.setIdAlmacenamientoItem(compartimientoPgh.getIdAlmacenamientoItem());

			compartimientoDTO.setFechaProxPruebHermeticidad(compartimientoPgh.getFechaProxPruebHermeticidad());
			compartimientoDTO.setIdCompartimientoSifonHacia(compartimientoPgh.getIdCompartimientoSifonHacia());
			if(compartimientoPgh.getFechaProxPruebHermeticidad() != null){
				String formattedDate = new SimpleDateFormat("dd/MM/yyyy").format(compartimientoPgh.getFechaProxPruebHermeticidad());
				compartimientoDTO.setFechaProxPruebHermeticidadDDMMYYYY(formattedDate);
			}
			
			if(compartimientoPgh.getIdUnidMediCompartimiento()!=null){
				UnidadMedidaDTO unidad = new UnidadMedidaDTO();
				unidad.setIdUnidadMedida(compartimientoPgh.getIdUnidMediCompartimiento().getIdUnidadMedida());
				unidad.setNombreCorto(compartimientoPgh.getIdUnidMediCompartimiento().getAbreviatura());
				unidad.setNombreLargo(compartimientoPgh.getIdUnidMediCompartimiento().getDescripcion());
				compartimientoDTO.setIdUnidMediCompartimiento(unidad);
			}
			
			if(compartimientoPgh.getIdAlmacenamiento()!=null){
				AlmacenamientoHerTempDTO almacenamiento = new AlmacenamientoHerTempDTO();
				almacenamiento.setIdAlmacenamiento(compartimientoPgh.getIdAlmacenamiento().getIdAlmacenamiento());
				almacenamiento.setCapacidad(compartimientoPgh.getIdAlmacenamiento().getCapacidad());
				almacenamiento.setIdItem(compartimientoPgh.getIdAlmacenamientoItem());
				if(almacenamiento.getCapacidad()== null) {
					almacenamiento.setCapacidad(compartimientoPgh.getCapacidad());
				}
				compartimientoDTO.setIdAlmacenamiento(almacenamiento);
			}
			
			/*if(compartimientoPgh.getPghProductoXCompartimientoList()!=null){
				almacenamiento.setCantidadCompartimientos((long)almacenamientoPgh.getPghCompartimientoList().size());
			}*/
			// REQF-002 - BITMINDS - Inicio
			if (compartimientoPgh.getIdTipoEstado() != null) {
				MdiMaestroColumna maestroColumnaDTO =  new MdiMaestroColumna();
				maestroColumnaDTO.setIdMaestroColumna(compartimientoPgh.getIdTipoEstado().getIdMaestroColumna());
				maestroColumnaDTO.setDescripcion(compartimientoPgh.getIdTipoEstado().getDescripcion());
				compartimientoDTO.setIdTipoEstado(maestroColumnaDTO);
			}
			// REQF-002 - BITMINDS - Fin
			if(compartimientoPgh.getPghProductoXCompartimientoList()!=null){
				List<ProductoXCompartimientoTempDTO> listaProductoXCompartimientoDTO = new ArrayList<ProductoXCompartimientoTempDTO>();
				compartimientoDTO.setProductoXCompartimientoList(listaProductoXCompartimientoDTO);
				ProductoXCompartimientoTempDTO productoXCompartimientoDTO = null;
				ProductoViewDTO productoDTO = null;
				CompartimientoTempDTO compartimiento = null;
				
				for(PghProductoXCompartimientoTemp pc  : compartimientoPgh.getPghProductoXCompartimientoList()){
					
					productoXCompartimientoDTO = new ProductoXCompartimientoTempDTO();
					productoXCompartimientoDTO.setIdProductoXCompartimiento(pc.getIdProductoXCompartimiento());
					productoXCompartimientoDTO.setEstado(pc.getEstado());
					// REQF-002 - BITMINDS - Inicio
					productoXCompartimientoDTO.setTipoEstado(compartimientoDTO.getIdTipoEstado().getIdMaestroColumna());
					// REQF-002 - BITMINDS - Fin

					if(pc.getIdCompartimiento()!=null){
						compartimiento = new CompartimientoTempDTO();
						compartimiento.setIdCompartimiento(pc.getIdCompartimiento().getIdCompartimiento());
					}
					productoXCompartimientoDTO.setCompartimiento(compartimiento);
					
					if(pc.getIdProducto()!=null){
						productoDTO = new ProductoViewDTO();
						productoDTO.setIdProducto(pc.getIdProducto().getIdProducto());
						productoDTO.setCodigo(pc.getIdProducto().getCodigo());
						productoDTO.setNombreCorto(pc.getIdProducto().getNombreCorto());
						productoDTO.setNombreLargo(pc.getIdProducto().getNombreLargo());
						productoXCompartimientoDTO.setProducto(productoDTO);
					}
					productoXCompartimientoDTO.setProducto(productoDTO);
					
					compartimientoDTO.getProductoXCompartimientoList().add(productoXCompartimientoDTO);
				}
			}
		}

		return compartimientoDTO;
	}
	
	
	public static PghCompartimiento getPghCompartimiento(CompartimientoDTO compartimientoDTO){
		PghCompartimiento compartimientoPgh = null;
		if(compartimientoDTO!=null){
			compartimientoPgh = new PghCompartimiento();
			compartimientoPgh.setNumero(compartimientoDTO.getNumero());
			compartimientoPgh.setIdCompartimiento(compartimientoDTO.getIdCompartimiento());
			compartimientoPgh.setExclusivo(compartimientoDTO.getExclusivo());
			compartimientoPgh.setSistemaRecVapores(compartimientoDTO.getSistemaRecVapores());
			compartimientoPgh.setCapacidad(compartimientoDTO.getCapacidad());
			compartimientoPgh.setEstado(compartimientoDTO.getEstado());
			compartimientoPgh.setFechaProxPruebHermeticidad(compartimientoDTO.getFechaProxPruebHermeticidad());
			compartimientoPgh.setIdCompartimientoSifonHacia(compartimientoDTO.getIdCompartimientoSifonHacia());
			if(compartimientoDTO.getIdUnidMediCompartimiento()!=null){
				MdiUnidadMedida unidad = new MdiUnidadMedida();
				unidad.setIdUnidadMedida(compartimientoDTO.getIdUnidMediCompartimiento().getIdUnidadMedida());
				unidad.setAbreviatura(compartimientoDTO.getIdUnidMediCompartimiento().getNombreCorto());
				unidad.setDescripcion(compartimientoDTO.getIdUnidMediCompartimiento().getNombreLargo());
				compartimientoPgh.setIdUnidMediCompartimiento(unidad);
			}
			
			if(compartimientoDTO.getIdAlmacenamiento()!=null){
				PghAlmacenamiento almacenamiento = new PghAlmacenamiento();
				almacenamiento.setIdAlmacenamiento(compartimientoDTO.getIdAlmacenamiento().getIdAlmacenamiento());
				almacenamiento.setCapacidad(compartimientoDTO.getIdAlmacenamiento().getCapacidad());
				compartimientoPgh.setIdAlmacenamiento(almacenamiento);
			}
			
		}
		return compartimientoPgh;
	}
	
	public static PghCompartimiento getPghCompartimientoTemp(CompartimientoTempDTO compartimientoDTO){
		PghCompartimiento compartimientoPgh = null;
		if(compartimientoDTO!=null){
			compartimientoPgh = new PghCompartimiento();
			compartimientoPgh.setNumero(compartimientoDTO.getNumero());
			compartimientoPgh.setIdCompartimiento(compartimientoDTO.getIdCompartimiento());
			compartimientoPgh.setExclusivo(compartimientoDTO.getExclusivo());
			compartimientoPgh.setSistemaRecVapores(compartimientoDTO.getSistemaRecVapores());
			compartimientoPgh.setCapacidad(compartimientoDTO.getCapacidad());
			compartimientoPgh.setEstado(compartimientoDTO.getEstado());
			compartimientoPgh.setFechaProxPruebHermeticidad(compartimientoDTO.getFechaProxPruebHermeticidad());
			compartimientoPgh.setIdCompartimientoSifonHacia(compartimientoDTO.getIdCompartimientoSifonHacia());
			if(compartimientoDTO.getIdUnidMediCompartimiento()!=null){
				MdiUnidadMedida unidad = new MdiUnidadMedida();
				unidad.setIdUnidadMedida(compartimientoDTO.getIdUnidMediCompartimiento().getIdUnidadMedida());
				unidad.setAbreviatura(compartimientoDTO.getIdUnidMediCompartimiento().getNombreCorto());
				unidad.setDescripcion(compartimientoDTO.getIdUnidMediCompartimiento().getNombreLargo());
				compartimientoPgh.setIdUnidMediCompartimiento(unidad);
			}
			
			if(compartimientoDTO.getIdAlmacenamiento()!=null){
				PghAlmacenamiento almacenamiento = new PghAlmacenamiento();
				almacenamiento.setIdAlmacenamiento(compartimientoDTO.getIdAlmacenamiento().getIdAlmacenamiento());
				almacenamiento.setCapacidad(compartimientoDTO.getIdAlmacenamiento().getCapacidad());
				compartimientoPgh.setIdAlmacenamiento(almacenamiento);
			}
			
		}
		return compartimientoPgh;
	}
	/* OSINE_SFS-598 - RSIS 11 - Fin */
	/**
	 * Convierte de PghCompartimiento a CompartimientoViewDTO
	 * @param pghComp PghCompartimiento a convertir
	 * @return CompartimientoViewDTO convertido
	 */
	public static CompartimientoViewDTO getCompartimientoBO(PghCompartimiento pghComp){		
		CompartimientoViewDTO compView = null;	
		if(pghComp!=null){
			compView = new CompartimientoViewDTO();
			compView.setIdCompartimiento(pghComp.getIdCompartimiento());
			compView.setNumero(pghComp.getNumero());
			compView.setExclusivo(pghComp.getExclusivo());
			compView.setSrv(pghComp.getSistemaRecVapores());
			compView.setCapacidad(pghComp.getCapacidad());
			compView.setEstado(pghComp.getEstado());
			compView.setPosicion(pghComp.getPosicion());
			if(pghComp.getIdAlmacenamiento()!=null){
				compView.setIdAlmacenamiento(pghComp.getIdAlmacenamiento().getIdAlmacenamiento());
			}
			compView.setFechaCreacion(pghComp.getFechaCreacion());
			compView.setFechaActualizacion(pghComp.getFechaActualizacion());
			compView.setUsuarioActualizacion(pghComp.getUsuarioActualizacion());
			compView.setUsuarioCreacion(pghComp.getUsuarioCreacion());
			compView.setFechaProxPruebHermeticidad(pghComp.getFechaProxPruebHermeticidad());
		}
		return compView;
	}
	
	/**
	 * Convierte lista de PghCompartimiento a lista de CompartimientoViewDTO 
	 * @param listaPghComp lista de PghCompartimiento a convertir
	 * @return lista de CompartimientoViewDTO convertida
	 */
	public static List<CompartimientoViewDTO> getListaCompartimientoBO(List<PghCompartimiento> listaPghComp){
		List<CompartimientoViewDTO> listaCompView = null;
		if(!CollectionUtils.isEmpty(listaPghComp)){
			listaCompView = new ArrayList<CompartimientoViewDTO>();
			CompartimientoViewDTO compView = null;
			int index = 0;
			for(PghCompartimiento pghCom : listaPghComp){
				compView = getCompartimientoBO(pghCom);
				compView.setIndex(index);
				listaCompView.add(compView);
				index++;				
			}
		}
		return listaCompView;
	}
	
	/**
	 * Convierte CompartimientoViewDTO a PghCompartimiento sin sus productos
	 * @param compView CompartimientoViewDTO a convertir
	 * @return PghCompartimiento convertido
	 */
	public static PghCompartimiento getPghCompartimiento(CompartimientoViewDTO compView){
		PghCompartimiento pgComp = null;
		if(compView!=null){
			pgComp = new PghCompartimiento();
			pgComp.setIdCompartimiento(compView.getIdCompartimiento());
			pgComp.setNumero(compView.getNumero());
			pgComp.setExclusivo(compView.getExclusivo());
			pgComp.setSistemaRecVapores(compView.getSrv());
			pgComp.setCapacidad(compView.getCapacidad());
			pgComp.setEstado(compView.getEstado());
			pgComp.setPosicion(compView.getPosicion());
			pgComp.setFechaProxPruebHermeticidad(compView.getFechaProxPruebHermeticidad());
			if(compView.getIdAlmacenamiento()!=null){
				PghAlmacenamiento pghAlm = new PghAlmacenamiento();
				pghAlm.setIdAlmacenamiento(compView.getIdAlmacenamiento());
				pgComp.setIdAlmacenamiento(pghAlm);
			}					
		}
		return pgComp;
	}
	
    public static PghCompartimientoTemp getPghCompartimientoTemp(PghCompartimiento domain) {
    	PghCompartimientoTemp result = new PghCompartimientoTemp();
    	BeanUtils.copyProperties(domain, result);
    	return result;
    }
    
    public static PghCompartimientoTemp refreshPghCompartimientoTemp(PghCompartimientoTemp target, PghCompartimiento domain) {
    	BeanUtils.copyProperties(domain, target, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
    	return target;
    }
    public static PghCompartimientoHermTemp refreshPghCompartimientoUpdateTemp(PghCompartimientoHermTemp pghCompartimientoHermTemp, PghCompartimiento domain) {
        // Convertir la lista de PghProductoXCompartimientoTemp a PghProductoXCompartimiento
        List<PghProductoXCompartimiento> tempList = new ArrayList<PghProductoXCompartimiento>();

        for (PghProductoXCompartimientoTemp producto : pghCompartimientoHermTemp.getPghProductoXCompartimientoList()) {
            PghProductoXCompartimiento temp = new PghProductoXCompartimiento();
            temp.setIdProductoXCompartimiento(producto.getIdProductoXCompartimiento());

            // Convertir BigDecimal a Integer si es necesario
            temp.setCapacidad(producto.getCapacidad() != null ? producto.getCapacidad().intValue() : null); 

            temp.setEstado(producto.getEstado());
            temp.setIdTipoEstado(producto.getIdTipoEstado());
            temp.setUsuarioCreacion(domain.getUsuarioCreacion());
            temp.setTerminalCreacion(domain.getTerminalCreacion());
            temp.setFechaCreacion(domain.getFechaCreacion());
            temp.setUsuarioActualizacion(domain.getUsuarioActualizacion());
            temp.setFechaActualizacion(domain.getFechaActualizacion());
            temp.setTerminalActualizacion(domain.getTerminalActualizacion());

            if (producto.getIdCompartimiento() == null) {
                PghCompartimiento compa = new PghCompartimiento();
                compa.setIdCompartimiento(pghCompartimientoHermTemp.getIdCompartimiento());
                temp.setIdCompartimiento(compa);
            }

            temp.setIdProducto(producto.getIdProducto());

            tempList.add(temp);
        }

        // Asignar la lista convertida al objeto domain

        pghCompartimientoHermTemp.setIdCompartimientoSifonHacia(domain.getIdCompartimientoSifonHacia());

        pghCompartimientoHermTemp.setUsuarioCreacion(domain.getUsuarioCreacion());
        pghCompartimientoHermTemp.setFechaCreacion(domain.getFechaCreacion());
        pghCompartimientoHermTemp.setTerminalCreacion(domain.getTerminalCreacion());
        pghCompartimientoHermTemp.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        pghCompartimientoHermTemp.setFechaActualizacion(domain.getFechaActualizacion());
        pghCompartimientoHermTemp.setTerminalActualizacion(domain.getTerminalActualizacion());


        return pghCompartimientoHermTemp;
    }

    
    public static PghProductoXCompartimientoTemp getPghProductoXCompartimientoTemp(PghProductoXCompartimiento domain) {
    	PghProductoXCompartimientoTemp result = new PghProductoXCompartimientoTemp();
    	BeanUtils.copyProperties(domain, result);
    	return result;
    }
    
    public static PghProductoXCompartimientoTemp refreshPghProductoXCompartimientoTemp(PghProductoXCompartimientoTemp target, PghProductoXCompartimiento domain) {
    	BeanUtils.copyProperties(domain, target, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
    	return target;
    }
    
    public static PghProductoXCompartimientoTemp refreshPghProductoXCompartimientoUptTemp(
    	    PghProductoXCompartimientoTemp target, PghProductoXCompartimiento domain) {

    	    // Copiar cada propiedad de domain a target
    	    if (domain.getIdProductoXCompartimiento() != null) {
    	        target.setIdProductoXCompartimiento(domain.getIdProductoXCompartimiento());
    	    }
    	    if (domain.getCapacidad() != null) {
    	        target.setCapacidad(new BigDecimal(domain.getCapacidad())); // Si es necesario convertir el tipo
    	    }
    	    if (domain.getEstado() != null) {
    	        target.setEstado(domain.getEstado());
    	    }
    	    if (domain.getIdTipoEstado() != null) {
    	        target.setIdTipoEstado(domain.getIdTipoEstado());
    	    }
    	    if (domain.getIdCompartimiento() != null) {
    	        target.setIdCompartimiento(domain.getIdCompartimiento());
    	    }
    	    if (domain.getIdProducto() != null) {
    	        target.setIdProducto(domain.getIdProducto());
    	    }

    	    if (domain.getUsuarioCreacion() != null) {
    	        target.setUsuarioCreacion(domain.getUsuarioCreacion());
    	    }
    	    if (domain.getFechaCreacion() != null) {
    	        target.setFechaCreacion(domain.getFechaCreacion());
    	    }
    	    if (domain.getTerminalCreacion() != null) {
    	        target.setTerminalCreacion(domain.getTerminalCreacion());
    	    }
    	    if (domain.getUsuarioActualizacion() != null) {
    	        target.setUsuarioActualizacion(domain.getUsuarioActualizacion());
    	    }
    	    if (domain.getFechaActualizacion() != null) {
    	        target.setFechaActualizacion(domain.getFechaActualizacion());
    	    }
    	    if (domain.getTerminalActualizacion() != null) {
    	        target.setTerminalActualizacion(domain.getTerminalActualizacion());
    	    }

    	    return target;
    	}

}
