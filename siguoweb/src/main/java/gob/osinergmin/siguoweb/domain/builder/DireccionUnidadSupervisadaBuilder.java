/**
* Resumen		
* Objeto			: DireccionUnidadSupervisadaBuilder.java
* Descripción		: Clase Builder DireccionUnidadSupervisadaBuilder
* Fecha de Creación	: 01/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 09
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 

package gob.osinergmin.siguoweb.domain.builder;
import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.DireccionUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.siguoweb.domain.MdiCoordenada;
import gob.osinergmin.siguoweb.domain.MdiDirccionUnidadSuprvisada;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUbigeo;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import java.util.ArrayList;
import java.util.List;

public class DireccionUnidadSupervisadaBuilder {
	
	public static List<DireccionUnidadSupervisadaDTO> toListDireccionUnidadSupervisadaDtO(List<MdiDirccionUnidadSuprvisada> lista) {
		List<DireccionUnidadSupervisadaDTO> retorno=new ArrayList<DireccionUnidadSupervisadaDTO>();
		if (lista != null) {
            for (MdiDirccionUnidadSuprvisada registro : lista) {
                retorno.add(toDireccionUnidadSupervisadaDto(registro));
            }
        }
		return retorno;
	}
	
	public static DireccionUnidadSupervisadaDTO toDireccionUnidadSupervisadaDto(MdiDirccionUnidadSuprvisada registro) {
		DireccionUnidadSupervisadaDTO registroDTO=new DireccionUnidadSupervisadaDTO();
		MaestroColumnaDTO tipoDireccionDTO = new MaestroColumnaDTO();
		MaestroColumnaDTO tipoViaDTO = new MaestroColumnaDTO();
		List<CoordenadaDTO> tipoCoordenadaList = new ArrayList<CoordenadaDTO>();
		UbigeoDTO departamento = new UbigeoDTO();
		UbigeoDTO provincia = new UbigeoDTO();
		UbigeoDTO distrito = new UbigeoDTO();
		if(registro!=null){
			if(registro.getIdUnidadSupervisada()!=null && registro.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
				registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada().getIdUnidadSupervisada());
			}
			registroDTO.setIdDirccionUnidadSuprvisada(registro.getIdDirccionUnidadSuprvisada());
			if(registro.getIdTipoDireccion()!=null && registro.getIdTipoDireccion().getIdMaestroColumna()!=null){
				tipoDireccionDTO.setIdMaestroColumna(registro.getIdTipoDireccion().getIdMaestroColumna());
				tipoDireccionDTO.setDescripcion(registro.getIdTipoDireccion().getDescripcion());
				tipoDireccionDTO.setCodigo(registro.getIdTipoDireccion().getCodigo());
				registroDTO.setIdTipoDireccion(tipoDireccionDTO);
			}
			if(registro.getMdiUbigeo()!=null){
				if(registro.getMdiUbigeo().getMdiUbigeoPK()!=null && registro.getMdiUbigeo().getMdiUbigeoPK().getIdDepartamento()!=null){
					departamento.setIdDepartamento(registro.getMdiUbigeo().getMdiUbigeoPK().getIdDepartamento());
					registroDTO.setDepartamento(departamento);
				}
				if(registro.getMdiUbigeo().getMdiUbigeoPK()!=null && registro.getMdiUbigeo().getMdiUbigeoPK().getIdProvincia()!=null){
					provincia.setIdProvincia(registro.getMdiUbigeo().getMdiUbigeoPK().getIdProvincia());
					registroDTO.setProvincia(provincia);
				}
				if(registro.getMdiUbigeo().getMdiUbigeoPK()!=null && registro.getMdiUbigeo().getMdiUbigeoPK().getIdDistrito()!=null){
					distrito.setIdDistrito(registro.getMdiUbigeo().getMdiUbigeoPK().getIdDistrito());
					registroDTO.setDistrito(distrito);
				}
			}
			if(registro.getIdTipoVia()!=null && registro.getIdTipoVia().getIdMaestroColumna()!=null){
				tipoViaDTO.setIdMaestroColumna(registro.getIdTipoVia().getIdMaestroColumna());
				tipoViaDTO.setDescripcion(registro.getIdTipoVia().getDescripcion());
				tipoViaDTO.setCodigo(registro.getIdTipoVia().getCodigo());
				registroDTO.setIdTipoVia(tipoViaDTO);
			}
			registroDTO.setDescripcionVia(registro.getDescripcionVia());
			registroDTO.setNumeroVia(registro.getNumeroVia());
			registroDTO.setInterior(registro.getInterior());
			registroDTO.setManzana(registro.getManzana());
			registroDTO.setLote(registro.getLote());
			registroDTO.setKilometro(registro.getKilometro());
			registroDTO.setBlockChallet(registro.getBlockChallet());
			registroDTO.setEtapa(registro.getEtapa());
			registroDTO.setEstado(registro.getEstado());
			registroDTO.setNumeroDepartamento(registro.getNumeroDepartamento());
			registroDTO.setUrbanizacion(registro.getUrbanizacion());
			registroDTO.setDireccionCompleta(registro.getDireccionCompleta());
			registroDTO.setReferencia(registro.getReferencia());
			registroDTO.setTelefono1(registro.getTelefono1());
			registroDTO.setTelefono2(registro.getTelefono2());
			registroDTO.setTelefono3(registro.getTelefono3());
			registroDTO.setFax(registro.getFax());
			registroDTO.setCorreoElectronico(registro.getCorreoElectronico());		
			if(registro.getMdiCoordenadaList()!=null){				
				tipoCoordenadaList=CoordenadaBuilder.toListCoordenadaDTO(registro.getMdiCoordenadaList());
				registroDTO.setListaCoordenadas(tipoCoordenadaList);				
			}
		}		
        return registroDTO;
    }
	
	
	public static MdiDirccionUnidadSuprvisada getMdiDirccionUnidadSuprvisada(DireccionUnidadSupervisadaDTO registro){
		MdiDirccionUnidadSuprvisada registroMDI=new MdiDirccionUnidadSuprvisada();
		MdiUnidadSupervisada mdiUnidadSupervisada=new MdiUnidadSupervisada();
		MdiMaestroColumna mdiTipoDireccion=new MdiMaestroColumna();
		MdiMaestroColumna mdiTipoVia=new MdiMaestroColumna();
		List<MdiCoordenada> coordenadaList=new ArrayList<MdiCoordenada>();
		if(registro!=null){
			if(registro.getIdUnidadSupervisada()!=null){
				mdiUnidadSupervisada.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
				registroMDI.setIdUnidadSupervisada(mdiUnidadSupervisada);
			}
			registroMDI.setIdDirccionUnidadSuprvisada(registro.getIdDirccionUnidadSuprvisada());
			if(registro.getIdTipoDireccion()!=null && registro.getIdTipoDireccion().getIdMaestroColumna()!=null){
				mdiTipoDireccion.setIdMaestroColumna(registro.getIdTipoDireccion().getIdMaestroColumna());
				mdiTipoDireccion.setDescripcion(registro.getIdTipoDireccion().getDescripcion());
				registroMDI.setIdTipoDireccion(mdiTipoDireccion);
			}
			if(registro.getDepartamento()!=null && registro.getDepartamento().getIdDepartamento()!=null &&
					registro.getDistrito()!=null && registro.getDistrito().getIdDistrito()!=null && 
					registro.getProvincia()!=null && registro.getProvincia().getIdProvincia()!=null){
				
				MdiUbigeo mdiUbigeo=new MdiUbigeo(registro.getDepartamento().getIdDepartamento(), registro.getProvincia().getIdProvincia(), registro.getDistrito().getIdDistrito());
				registroMDI.setMdiUbigeo(mdiUbigeo);
			}			
			if(registro.getIdTipoVia()!=null && registro.getIdTipoVia().getIdMaestroColumna()!=null){
				mdiTipoVia.setIdMaestroColumna(registro.getIdTipoVia().getIdMaestroColumna());
				mdiTipoVia.setDescripcion(registro.getIdTipoVia().getDescripcion());
				registroMDI.setIdTipoVia(mdiTipoVia);
			}
			registroMDI.setDescripcionVia(registro.getDescripcionVia());
			registroMDI.setNumeroVia(registro.getNumeroVia());
			registroMDI.setInterior(registro.getInterior());
			registroMDI.setManzana(registro.getManzana());
			registroMDI.setLote(registro.getLote());
			registroMDI.setKilometro(registro.getKilometro());
			registroMDI.setBlockChallet(registro.getBlockChallet());
			registroMDI.setEtapa(registro.getEtapa());
			registroMDI.setEstado(registro.getEstado());
			registroMDI.setNumeroDepartamento(registro.getNumeroDepartamento());
			registroMDI.setUrbanizacion(registro.getUrbanizacion());
			registroMDI.setDireccionCompleta(registro.getDireccionCompleta());
			registroMDI.setReferencia(registro.getReferencia());
			registroMDI.setTelefono1(registro.getTelefono1());
			registroMDI.setTelefono2(registro.getTelefono2());
			registroMDI.setTelefono3(registro.getTelefono3());
			registroMDI.setFax(registro.getFax());
			registroMDI.setCorreoElectronico(registro.getCorreoElectronico());		
			if(registro.getListaCoordenadas()!=null){		
				for (CoordenadaDTO coordenadaDTO : registro.getListaCoordenadas()) {		
					coordenadaList.add(CoordenadaBuilder.getMdiCoordenada(coordenadaDTO));
				}
				registroMDI.setMdiCoordenadaList(coordenadaList);				
			}
		}
		return registroMDI;
	}

//	
//	public static List<DireccionUnidadSupervisadaDTO> toListDireccionUnidadSupervisadaDTO(List<MdiDirccionUnidadSuprvisada> listaMdiDirccionUnidadSuprvisada){
//		List<DireccionUnidadSupervisadaDTO> listaDireccionUnidadSupervisadaDTO  = new ArrayList<DireccionUnidadSupervisadaDTO>();
//		MaestroColumnaDTO tipoDireccionDTO = new MaestroColumnaDTO();
//		MaestroColumnaDTO tipoViaDTO = new MaestroColumnaDTO();
//		
//		//UbigeoDTO departamento = new UbigeoDTO();
//		//UbigeoDTO provincia = new UbigeoDTO();
//		//UbigeoDTO distrito = new UbigeoDTO();
//		
//		UbigeoDTO ubigeoDTO = new UbigeoDTO();
//		
//		if(listaMdiDirccionUnidadSuprvisada!=null){
//			for (MdiDirccionUnidadSuprvisada mdiDireccionUnidad : listaMdiDirccionUnidadSuprvisada) {
//				
//				DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO = new DireccionUnidadSupervisadaDTO();
//				
//				if(mdiDireccionUnidad.getIdTipoDireccion()!=null && mdiDireccionUnidad.getIdTipoDireccion().getIdMaestroColumna() != null){
//					tipoDireccionDTO.setIdMaestroColumna(mdiDireccionUnidad.getIdTipoDireccion().getIdMaestroColumna());
//					tipoDireccionDTO.setDescripcion(mdiDireccionUnidad.getIdTipoDireccion().getDescripcion());
//					direccionUnidadSupervisadaDTO.setIdTipoDireccion(tipoDireccionDTO);
//				}
//				
//				if(mdiDireccionUnidad.getMdiUbigeo()!=null){
//					 direccionUnidadSupervisadaDTO.setDistrito(UbigeoBuilder.getUbigeoDTO(mdiDireccionUnidad.getMdiUbigeo()));
//				 }
//				 if(mdiDireccionUnidad.getProvincia()!=null) {
//					 direccionUnidadSupervisadaDTO.setProvincia(UbigeoBuilder.getUbigeoDTO(mdiDireccionUnidad.getProvincia()));
//				 }
//				 if(mdiDireccionUnidad.getDepartamento()!=null){
//					 direccionUnidadSupervisadaDTO.setDepartamento(UbigeoBuilder.getUbigeoDTO(mdiDireccionUnidad.getDepartamento()));
//				 }
//				
//				if(mdiDireccionUnidad.getMdiUbigeo()!=null && mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdDepartamento() != null
//					&& mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdProvincia() != null && mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdDistrito() != null){
//					
//					ubigeoDTO.setIdDepartamento(mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdDepartamento());
//					ubigeoDTO.setIdProvincia(mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdProvincia());
//					ubigeoDTO.setIdDistrito(mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdDistrito());					
//					
//					ubigeoDTO.setNombre(mdiDireccionUnidad.getMdiUbigeo().getNombre());
//					
//					direccionUnidadSupervisadaDTO.setDepartamento(ubigeoDTO);
//					direccionUnidadSupervisadaDTO.setProvincia(ubigeoDTO);
//					direccionUnidadSupervisadaDTO.setDistrito(ubigeoDTO);
//				}
//				
//				/*if(mdiDireccionUnidad.getIdProvincia()!=null && mdiDireccionUnidad.getIdProvincia().getMdiUbigeoPK().getIdProvincia() != null){
//					provincia.setIdProvincia(mdiDireccionUnidad.getIdProvincia().getMdiUbigeoPK().getIdProvincia());
//					provincia.setNombre(mdiDireccionUnidad.getIdProvincia().getNombre());
//					direccionUnidadSupervisadaDTO.setProvincia(provincia);
//				}
//				
//				if(mdiDireccionUnidad.getIdDistrito()!=null && mdiDireccionUnidad.getIdDistrito().getMdiUbigeoPK().getIdDistrito() != null){
//					distrito.setIdDistrito(mdiDireccionUnidad.getIdDistrito().getMdiUbigeoPK().getIdDistrito());
//					distrito.setNombre(mdiDireccionUnidad.getIdDistrito().getNombre());
//					direccionUnidadSupervisadaDTO.setDistrito(distrito);
//				}*/
//				
//				if(mdiDireccionUnidad.getIdTipoVia()!=null && mdiDireccionUnidad.getIdTipoVia().getIdMaestroColumna() != null){
//					tipoViaDTO.setIdMaestroColumna(mdiDireccionUnidad.getIdTipoVia().getIdMaestroColumna());
//					tipoViaDTO.setDescripcion(mdiDireccionUnidad.getIdTipoVia().getDescripcion());
//					direccionUnidadSupervisadaDTO.setIdTipoVia(tipoViaDTO);
//				}
//				
//				
//				
//				
//				direccionUnidadSupervisadaDTO.setDescripcionVia(mdiDireccionUnidad.getDescripcionVia());
//				direccionUnidadSupervisadaDTO.setNumeroVia(mdiDireccionUnidad.getNumeroVia());
//				direccionUnidadSupervisadaDTO.setInterior(mdiDireccionUnidad.getInterior());
//				direccionUnidadSupervisadaDTO.setManzana(mdiDireccionUnidad.getManzana());
//				direccionUnidadSupervisadaDTO.setLote(mdiDireccionUnidad.getLote());
//				direccionUnidadSupervisadaDTO.setKilometro(mdiDireccionUnidad.getKilometro());
//				direccionUnidadSupervisadaDTO.setBlockChallet(mdiDireccionUnidad.getBlockChallet());
//				direccionUnidadSupervisadaDTO.setEtapa(mdiDireccionUnidad.getEtapa());
//				direccionUnidadSupervisadaDTO.setNumeroDepartamento(mdiDireccionUnidad.getNumeroDepartamento());
//				direccionUnidadSupervisadaDTO.setUrbanizacion(mdiDireccionUnidad.getUrbanizacion());
//				direccionUnidadSupervisadaDTO.setDireccionCompleta(mdiDireccionUnidad.getDireccionCompleta());
//				direccionUnidadSupervisadaDTO.setReferencia(mdiDireccionUnidad.getReferencia());
//				direccionUnidadSupervisadaDTO.setTelefono1(mdiDireccionUnidad.getTelefono1());
//				direccionUnidadSupervisadaDTO.setTelefono2(mdiDireccionUnidad.getTelefono2());
//				direccionUnidadSupervisadaDTO.setTelefono3(mdiDireccionUnidad.getTelefono3());
//				direccionUnidadSupervisadaDTO.setFax(mdiDireccionUnidad.getFax());
//				direccionUnidadSupervisadaDTO.setCorreoElectronico(mdiDireccionUnidad.getCorreoElectronico());
//				
//				listaDireccionUnidadSupervisadaDTO.add(direccionUnidadSupervisadaDTO);
//			}
//		}
//		return listaDireccionUnidadSupervisadaDTO;
//	}
//	
//	public static DireccionUnidadSupervisadaDTO toDireccionUnidadSupervisadaDTO(MdiDirccionUnidadSuprvisada mdiDireccionUnidad){
//		DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO = new DireccionUnidadSupervisadaDTO();
//		
//		MaestroColumnaDTO tipoDireccionDTO = new MaestroColumnaDTO();
//		MaestroColumnaDTO tipoViaDTO = new MaestroColumnaDTO();
//		//UbigeoDTO departamento = null;
//		//UbigeoDTO provincia = null;
//		//UbigeoDTO distrito = null;
//		
//		UbigeoDTO ubigeoDTO = new UbigeoDTO();
//		
//		if(mdiDireccionUnidad.getIdTipoDireccion()!=null && mdiDireccionUnidad.getIdTipoDireccion().getIdMaestroColumna() != null){
//			tipoDireccionDTO.setIdMaestroColumna(mdiDireccionUnidad.getIdTipoDireccion().getIdMaestroColumna());
//			tipoDireccionDTO.setDescripcion(mdiDireccionUnidad.getIdTipoDireccion().getDescripcion());
//			direccionUnidadSupervisadaDTO.setIdTipoDireccion(tipoDireccionDTO);
//		}
//		
//		
//		if(mdiDireccionUnidad.getMdiUbigeo()!=null && mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdDepartamento() != null
//				&& mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdProvincia() != null && mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdDistrito() != null){
//				
//				ubigeoDTO.setIdDepartamento(mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdDepartamento());
//				ubigeoDTO.setIdProvincia(mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdProvincia());
//				ubigeoDTO.setIdDistrito(mdiDireccionUnidad.getMdiUbigeo().getMdiUbigeoPK().getIdDistrito());					
//				
//				ubigeoDTO.setNombre(mdiDireccionUnidad.getMdiUbigeo().getNombre());
//				
//				direccionUnidadSupervisadaDTO.setDepartamento(ubigeoDTO);
//				direccionUnidadSupervisadaDTO.setProvincia(ubigeoDTO);
//				direccionUnidadSupervisadaDTO.setDistrito(ubigeoDTO);
//			}
//		
//		/*if(mdiDireccionUnidad.getIdDepartamento().getMdiUbigeoPK() != null && mdiDireccionUnidad.getIdDepartamento().getMdiUbigeoPK().getIdDepartamento() != null){
//			departamento.setIdDepartamento(mdiDireccionUnidad.getIdDepartamento().getMdiUbigeoPK().getIdDepartamento());
//			departamento.setNombre(mdiDireccionUnidad.getIdDepartamento().getNombre());
//			direccionUnidadSupervisadaDTO.setDepartamento(departamento);
//		}
//		
//		if(mdiDireccionUnidad.getIdProvincia().getMdiUbigeoPK() != null && mdiDireccionUnidad.getIdProvincia().getMdiUbigeoPK().getIdProvincia() != null){
//			provincia.setIdProvincia(mdiDireccionUnidad.getIdProvincia().getMdiUbigeoPK().getIdProvincia());
//			provincia.setNombre(mdiDireccionUnidad.getIdProvincia().getNombre());
//			direccionUnidadSupervisadaDTO.setProvincia(provincia);
//		}
//		
//		if(mdiDireccionUnidad.getIdDistrito().getMdiUbigeoPK() != null && mdiDireccionUnidad.getIdDistrito().getMdiUbigeoPK().getIdDistrito() != null){
//			distrito.setIdDistrito(mdiDireccionUnidad.getIdDistrito().getMdiUbigeoPK().getIdDistrito());
//			distrito.setNombre(mdiDireccionUnidad.getIdDistrito().getNombre());
//			direccionUnidadSupervisadaDTO.setDistrito(distrito);
//		}*/
//		
//		if(mdiDireccionUnidad.getIdTipoVia()!=null){
//			tipoViaDTO.setIdMaestroColumna(mdiDireccionUnidad.getIdTipoVia().getIdMaestroColumna());
//			tipoViaDTO.setDescripcion(mdiDireccionUnidad.getIdTipoVia().getDescripcion());
//			direccionUnidadSupervisadaDTO.setIdTipoVia(tipoViaDTO);
//		}
//		
//		direccionUnidadSupervisadaDTO.setDescripcionVia(mdiDireccionUnidad.getDescripcionVia());
//		direccionUnidadSupervisadaDTO.setNumeroVia(mdiDireccionUnidad.getNumeroVia());
//		direccionUnidadSupervisadaDTO.setInterior(mdiDireccionUnidad.getInterior());
//		direccionUnidadSupervisadaDTO.setManzana(mdiDireccionUnidad.getManzana());
//		direccionUnidadSupervisadaDTO.setLote(mdiDireccionUnidad.getLote());
//		direccionUnidadSupervisadaDTO.setKilometro(mdiDireccionUnidad.getKilometro());
//		direccionUnidadSupervisadaDTO.setBlockChallet(mdiDireccionUnidad.getBlockChallet());
//		direccionUnidadSupervisadaDTO.setEtapa(mdiDireccionUnidad.getEtapa());
//		direccionUnidadSupervisadaDTO.setNumeroDepartamento(mdiDireccionUnidad.getNumeroDepartamento());
//		direccionUnidadSupervisadaDTO.setUrbanizacion(mdiDireccionUnidad.getUrbanizacion());
//		direccionUnidadSupervisadaDTO.setDireccionCompleta(mdiDireccionUnidad.getDireccionCompleta());
//		direccionUnidadSupervisadaDTO.setReferencia(mdiDireccionUnidad.getReferencia());
//		direccionUnidadSupervisadaDTO.setTelefono1(mdiDireccionUnidad.getTelefono1());
//		direccionUnidadSupervisadaDTO.setTelefono2(mdiDireccionUnidad.getTelefono2());
//		direccionUnidadSupervisadaDTO.setTelefono3(mdiDireccionUnidad.getTelefono3());
//		direccionUnidadSupervisadaDTO.setFax(mdiDireccionUnidad.getFax());
//		direccionUnidadSupervisadaDTO.setCorreoElectronico(mdiDireccionUnidad.getCorreoElectronico());
//		return direccionUnidadSupervisadaDTO;
//	}
//	
//	public static MdiDirccionUnidadSuprvisada getMdiDireccionUnidadSuprvisada(DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO){
//		MdiDirccionUnidadSuprvisada mdiDirccionUnidadSuprvisada =  new MdiDirccionUnidadSuprvisada();
//		
//		MdiUbigeo mdiUbigeo = null;
//		
//		if(direccionUnidadSupervisadaDTO!=null){
//			MdiMaestroColumna tipoDireccion = new MdiMaestroColumna();
//			MdiMaestroColumna tipoVia = new MdiMaestroColumna();
//			MdiUnidadSupervisada unidadSupr = new MdiUnidadSupervisada();
//			
//			
//			unidadSupr.setIdUnidadSupervisada(direccionUnidadSupervisadaDTO.getIdUnidadSupervisada());
//			mdiDirccionUnidadSuprvisada.setIdUnidadSupervisada(unidadSupr);
//			
//			
//			tipoDireccion.setIdMaestroColumna(direccionUnidadSupervisadaDTO.getIdTipoDireccion().getIdMaestroColumna());
//			mdiDirccionUnidadSuprvisada.setIdTipoDireccion(tipoDireccion);
//			
//			tipoVia.setIdMaestroColumna(direccionUnidadSupervisadaDTO.getIdTipoVia().getIdMaestroColumna());
//			tipoVia.setDescripcion(direccionUnidadSupervisadaDTO.getIdTipoVia().getDescripcion());
//			mdiDirccionUnidadSuprvisada.setIdTipoVia(tipoVia);
//			
//			
//			if(direccionUnidadSupervisadaDTO.getDepartamento()!= null && direccionUnidadSupervisadaDTO.getDepartamento().getIdDepartamento() != null){
//				
//				String idDepartamento = direccionUnidadSupervisadaDTO.getDepartamento().getIdDepartamento();
//				String idProvincia = direccionUnidadSupervisadaDTO.getProvincia().getIdProvincia();
//				String idDistrito = direccionUnidadSupervisadaDTO.getDistrito().getIdDistrito();				
//
//				if(idDepartamento != null && idProvincia != null && idDistrito != null){
//					mdiUbigeo = new MdiUbigeo(idDepartamento,idProvincia,idDistrito);
//					//MdiUbigeoPK mdiUbigeoPK = new MdiUbigeoPK();
//					//mdiUbigeoPK.setIdDepartamento(idDepartamento);			
//					mdiUbigeo.setNombre(direccionUnidadSupervisadaDTO.getDepartamento().getNombre());
//					//departamento.setMdiUbigeoPK(mdiUbigeoPK);
//					mdiDirccionUnidadSuprvisada.setMdiUbigeo(mdiUbigeo); 					
//				}
//				
//				
//			}
//			
//			/*if(direccionUnidadSupervisadaDTO.getProvincia()!= null && direccionUnidadSupervisadaDTO.getProvincia().getIdProvincia() != null){
//				
//				String idDepartamento = direccionUnidadSupervisadaDTO.getDepartamento().getIdDepartamento();
//				String idProvincia = direccionUnidadSupervisadaDTO.getProvincia().getIdProvincia();
//				String idDistrito = direccionUnidadSupervisadaDTO.getProvincia().getIdDistrito();
//				
//				if(idDepartamento != null && idProvincia != null && idDistrito != null){
//				MdiUbigeo provincia = new MdiUbigeo(idDepartamento,idProvincia,"00"); 
//				//MdiUbigeoPK mdiUbigeoPK = new MdiUbigeoPK();
//				//mdiUbigeoPK.setIdProvincia(direccionUnidadSupervisadaDTO.getProvincia().getIdProvincia());			
//				provincia.setNombre(direccionUnidadSupervisadaDTO.getProvincia().getNombre());
//				//provincia.setMdiUbigeoPK(mdiUbigeoPK);
//				mdiDirccionUnidadSuprvisada.setIdProvincia(provincia);
//				}
//			}
//			
//			if(direccionUnidadSupervisadaDTO.getDistrito()!= null && direccionUnidadSupervisadaDTO.getProvincia().getIdDistrito() != null){
//				String idDepartamento = direccionUnidadSupervisadaDTO.getDepartamento().getIdDepartamento();
//				String idProvincia = direccionUnidadSupervisadaDTO.getProvincia().getIdProvincia();
//				String idDistrito = direccionUnidadSupervisadaDTO.getProvincia().getIdDistrito();
//				
//				if(idDepartamento != null && idProvincia != null && idDistrito != null){
//				MdiUbigeo distrito = new  MdiUbigeo(idDepartamento,idProvincia,idDistrito); 
//				//MdiUbigeoPK mdiUbigeoPK = new MdiUbigeoPK();
//				//mdiUbigeoPK.setIdDistrito(direccionUnidadSupervisadaDTO.getDistrito().getIdDistrito());			
//				distrito.setNombre(direccionUnidadSupervisadaDTO.getDistrito().getNombre());
//				//distrito.setMdiUbigeoPK(mdiUbigeoPK);
//				mdiDirccionUnidadSuprvisada.setIdDistrito(distrito);
//				}
//			}*/
//						
//			mdiDirccionUnidadSuprvisada.setDescripcionVia(direccionUnidadSupervisadaDTO.getDescripcionVia());
//			mdiDirccionUnidadSuprvisada.setNumeroVia(direccionUnidadSupervisadaDTO.getNumeroVia());
//			mdiDirccionUnidadSuprvisada.setInterior(direccionUnidadSupervisadaDTO.getInterior());
//			mdiDirccionUnidadSuprvisada.setManzana(direccionUnidadSupervisadaDTO.getManzana());
//			mdiDirccionUnidadSuprvisada.setLote(direccionUnidadSupervisadaDTO.getLote());
//			mdiDirccionUnidadSuprvisada.setKilometro(direccionUnidadSupervisadaDTO.getKilometro());
//			mdiDirccionUnidadSuprvisada.setBlockChallet(direccionUnidadSupervisadaDTO.getBlockChallet());
//			mdiDirccionUnidadSuprvisada.setEtapa(direccionUnidadSupervisadaDTO.getEtapa());
//			mdiDirccionUnidadSuprvisada.setNumeroDepartamento(direccionUnidadSupervisadaDTO.getNumeroDepartamento());
//			mdiDirccionUnidadSuprvisada.setUrbanizacion(direccionUnidadSupervisadaDTO.getUrbanizacion());
//			mdiDirccionUnidadSuprvisada.setDireccionCompleta(direccionUnidadSupervisadaDTO.getDireccionCompleta());
//			mdiDirccionUnidadSuprvisada.setReferencia(direccionUnidadSupervisadaDTO.getReferencia());
//			mdiDirccionUnidadSuprvisada.setTelefono1(direccionUnidadSupervisadaDTO.getTelefono1());
//			mdiDirccionUnidadSuprvisada.setTelefono2(direccionUnidadSupervisadaDTO.getTelefono2());
//			mdiDirccionUnidadSuprvisada.setTelefono3(direccionUnidadSupervisadaDTO.getTelefono3());
//			mdiDirccionUnidadSuprvisada.setFax(direccionUnidadSupervisadaDTO.getFax());
//			mdiDirccionUnidadSuprvisada.setCorreoElectronico(direccionUnidadSupervisadaDTO.getCorreoElectronico());
//		}
//		
//		return mdiDirccionUnidadSuprvisada;
//	}
}
