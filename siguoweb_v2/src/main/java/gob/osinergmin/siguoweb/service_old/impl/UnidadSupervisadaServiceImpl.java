/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service_old.impl;

import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.PuntoDTO;
//import gob.osinergmin.siguocommon.domain.dto.CertificadoConformidadDTO;
//import gob.osinergmin.siguocommon.domain.dto.CriterioDTO;
//import gob.osinergmin.siguocommon.domain.dto.DireccionEmpresaSupDTO;
//import gob.osinergmin.siguocommon.domain.dto.DireccionUnidadSupDTO;
//import gob.osinergmin.siguocommon.domain.dto.EmpresaSupervisadaDTO;
//import gob.osinergmin.siguocommon.domain.dto.ExpedienteDTO;
//import gob.osinergmin.siguocommon.domain.dto.MaestroColumnaDTO;
//import gob.osinergmin.siguocommon.domain.dto.PlacaDTO;
//import gob.osinergmin.siguocommon.domain.dto.PolizaDTO;
//import gob.osinergmin.siguocommon.domain.dto.ProductoDTO;
//import gob.osinergmin.siguocommon.domain.dto.RegistroHidrocarburoDTO;
//import gob.osinergmin.siguocommon.domain.dto.RepresentanteLegalDTO;
//import gob.osinergmin.siguocommon.domain.dto.SuspencionRegistroDTO;
//import gob.osinergmin.siguocommon.domain.dto.UnidadSupervisadaDTO;
//import gob.osinergmin.siguoweb.domain_old.dto.DireccionDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.DireccionEmpresaSupDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.DireccionUnidadSupDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.EmpresaSupervisadaDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.InformeTecnicoDTOview;
//import gob.osinergmin.siguoweb.domain_old.dto.ProductoInformeTecnicoDTOView;
//import gob.osinergmin.siguoweb.domain_old.dto.RepresentanteLegalDTOView;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PuntoViewDTO;
import gob.osinergmin.siguoweb.dto.UbigeoViewDTO;
import gob.osinergmin.siguoweb.service_old.UnidadSupervisadaService;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import org.hibernate.mapping.Array;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

/**
 * 
 * @author Erick Ortiz
 */

public class UnidadSupervisadaServiceImpl implements UnidadSupervisadaService {
	
//	@Override
//	public Map<String, Object> getUnidadSupervisada(Long idUnidadSupervisada) {
//		//TODO consumir web service obtener unidad supervisada por id.
//		Map<String, Object> result = null;
//		if (idUnidadSupervisada.equals(7L)) { // codigo actividada 2_1
//			result = detalleTransportePruebas(idUnidadSupervisada);
//		} else {
//			result = detalleLocalVentaPruebas(idUnidadSupervisada);
//		}
//		return result;
//	}	
//	
//	public List<UnidadSupervisadaDTO> buscarUnidadSupervisada(
//			CriterioDTO criterioDTO) {
//		return null;
//	}
//
//	public Map<String, Object> getDatosSunat(String codigoTipoDoc,
//			String numeroDoc, String nombreCompleto) {
//		Map<String, Object> resultado = null;
//		resultado = new HashMap<String, Object>();
//		List<EmpresaSupervisadaDTOView> listaEmpresasSupervisadas = new ArrayList<EmpresaSupervisadaDTOView>();
//		List<DireccionEmpresaSupDTOView> listaDireccionesEmpresaSupervisada = new ArrayList<DireccionEmpresaSupDTOView>();
//		List<RepresentanteLegalDTOView> listaRepresentantesLegalesEmpresaSupervisada = new ArrayList<RepresentanteLegalDTOView>();
//
//		codigoTipoDoc = codigoTipoDoc.trim();
//		numeroDoc = numeroDoc.trim();
//		nombreCompleto = nombreCompleto.trim();
//		StringTokenizer tokens = new StringTokenizer(nombreCompleto);
//
//		String descripcionTipoDoc = "OTRO";
//		Long tipoEmpresa = 52L;// 53L Juridica
//		if (codigoTipoDoc.equalsIgnoreCase("RUC")) {
//			descripcionTipoDoc = "REGISTRO UNICO DE CONTRIBUYENTES";
//		} else if (codigoTipoDoc.equalsIgnoreCase("DNI")) {
//			descripcionTipoDoc = "DOCUMENTO NACIONAL DE IDENTIDAD";
//		} else if (codigoTipoDoc.equalsIgnoreCase("CE")) {
//			descripcionTipoDoc = "CARNET DE EXTRANJERIA";
//		}
//
//		String codigoTipoEmpresa = "NAT";
//		String descripcionTipoEmpresa = "NATURAL";
//		if (numeroDoc.equalsIgnoreCase("20352465331")) {
//			codigoTipoEmpresa = "JUR";
//			descripcionTipoEmpresa = "JURIDICA";
//		}
//
//		// llenando empresa
//		EmpresaSupervisadaDTOView empresa = new EmpresaSupervisadaDTOView();
//		empresa.setCodigoTipoEmpresa(codigoTipoEmpresa);
//		empresa.setCodigoTipoIdentificacion(codigoTipoDoc);
//		empresa.setDescripcionTipoEmpresa(descripcionTipoEmpresa);
//		empresa.setDescripcionTipoIdentificacion(descripcionTipoDoc);
//		EmpresaSupervisadaDTO emp = new EmpresaSupervisadaDTO();
//		emp.setActivo("SI");
//		emp.setCiiuPrincipal("111");
//		emp.setNumeroIdentificacion(numeroDoc);
//		// emp.setRazonSocial("ZETA GAS");
//		// emp.setNombreComercial("ZETA GAS");
//		if (numeroDoc.equalsIgnoreCase("20352465331")) {
//			emp.setRazonSocial(nombreCompleto);
//			emp.setNombreComercial(nombreCompleto);
//		} else {
//			emp.setApellidoPaterno(tokens.nextToken());
//			emp.setApellidoMaterno(tokens.nextToken());
//			emp.setNombre(tokens.nextToken());
//		}
//		emp.setTipoEmpresa(tipoEmpresa);
//		emp.setTipoIdentificacion(21L);
//		emp.setTelefono("01 555 2478");
//		empresa.setEmpresa(emp);
//		// empresa.setCodigoTipoEmpresa("01");
//		// empresa.setCodigoTipoIdentificacion("02");
//		empresa.setIndex(0);
//		listaEmpresasSupervisadas.add(empresa);
//
//		// llenando direcciones
//		DireccionEmpresaSupDTOView direccion = new DireccionEmpresaSupDTOView();
//		DireccionEmpresaSupDTO direccionDTO = new DireccionEmpresaSupDTO();
//		direccionDTO.setActivo("SI");
//		direccionDTO.setBlockChalet("");
//		direccionDTO.setDescripcion("");
//		direccionDTO.setEtapa("");
//		direccionDTO.setIdDepartamento("15");
//		direccionDTO.setIdDireccionEmpresaSup(1L);
//		direccionDTO.setIdDistrito("01");
//		direccionDTO.setIdProvincia("01");
//		direccionDTO.setInterior("");
//		direccionDTO.setKilometro(new BigInteger("10"));
//		direccionDTO.setLote("2");
//		direccionDTO.setManzana("E");
//		direccionDTO.setNombreVia("MEXICO");
//		direccionDTO.setNumeroDepartamento("101");
//		direccionDTO.setNumeroVia("5447");
//		direccionDTO.setReferencia("");
//		direccionDTO.setTipoDireccion(5L);
//		direccionDTO.setTipoVia(68L);
//		direccionDTO.setUrbanizacion("LAS CASUARINAS");
//		direccion.setNombreDepartamento("LIMA");
//		direccion.setNombreProvincia("LIMA");
//		direccion.setNombreDistrito("LIMA");
//		direccion.setCodigoTipoVia("01");
//		direccion.setDescripcionTipoVia("AVENIDA");
//		direccion.setCodigoTipoDireccion("02");
//		direccion.setDescripcionTipoDireccion("LEGAL");
//		direccion.setDireccion(direccionDTO);
//
//		listaDireccionesEmpresaSupervisada.add(direccion);
//
//		// listado representantes
//		RepresentanteLegalDTOView representante = new RepresentanteLegalDTOView();
//		RepresentanteLegalDTO representanteDTO = new RepresentanteLegalDTO();
//		representanteDTO.setActivo("SI");
//		representanteDTO.setApellidoMaterno("GOMEZ");
//		representanteDTO.setApellidoPaterno("PERALTA");
//		representanteDTO.setCargo("REPRESENTANTE");
//		representanteDTO.setCorreo("jperaltag@gmail.com");
//		representanteDTO.setIdEmpresaSupervisada(1L);
//		representanteDTO.setIdRepresentanteLegal(2L);
//		representanteDTO.setNacionalidad("PERUANO");
//		representanteDTO.setNombre("JOSÉ");
//		representanteDTO.setNumeroIdentificacion("47451277");
//		representanteDTO.setTelefono("987 457 444");
//		representanteDTO.setTipoIdentificacion(20L);
//		representante.setRepresentante(representanteDTO);
//		representante.setCodigoTipoIdentificacion("DNI");
//		representante
//				.setDescripcionTipoIdentificacion("DOCUMENTO NACIONAL DE IDENTIDAD");
//		representante.setIndex(0);
//		representante.setNombreCompleto("nombre completo");
//		listaRepresentantesLegalesEmpresaSupervisada.add(representante);
//
//		resultado.put("listaEmpresasSupervisadas", listaEmpresasSupervisadas);
//		resultado.put("listaDireccionesEmpresaSupervisada",
//				listaDireccionesEmpresaSupervisada);
//		resultado.put("listaRepresentantesLegalesEmpresaSupervisada",
//				listaRepresentantesLegalesEmpresaSupervisada);
//		return resultado;
//	}
//
//	
//
//	// @Override
//	// public Map<String, Object> getUnidadSupervisadaOld(Long
//	// idUnidadSupervisada, Long actividad) {
//	// Map<String, Object> result = null;
//	// if(actividad.equals(3L)){ //codigo actividada 2_1
//	// result = detalleTransportePruebas(idUnidadSupervisada);
//	// }else{
//	// result = detalleLocalVentaPruebas(idUnidadSupervisada);
//	// }
//	// return result;
//	// }
//
//	public Map<String, Object> detalleLocalVentaPruebas(Long idUnidadSupervisada) {
//		Map<String, Object> resultado = null;
//		resultado = new HashMap<String, Object>();
//		List<EmpresaSupervisadaDTOView> listaEmpresasSupervisadas = new ArrayList<EmpresaSupervisadaDTOView>();
//		List<DireccionEmpresaSupDTOView> listaDireccionesEmpresaSupervisada = new ArrayList<DireccionEmpresaSupDTOView>();
//		List<RepresentanteLegalDTOView> listaRepresentantesLegalesEmpresaSupervisada = new ArrayList<RepresentanteLegalDTOView>();
//		List<DireccionUnidadSupDTOView> listaDireccionesUnidadSupervisada = new ArrayList<DireccionUnidadSupDTOView>();
//		List<PolizaViewDTO> listaPolizas = new ArrayList<PolizaViewDTO>();
//		List<ExpedienteDTO> listaExpedientes = new ArrayList<ExpedienteDTO>();
//		List<InformeTecnicoDTOview> listaInformesTecnicos = new ArrayList<InformeTecnicoDTOview>();
//		List<CertificadoConformidadDTO> listaCertificados = new ArrayList<CertificadoConformidadDTO>();
//		List<RegistroHidrocarburoDTO> listaRho = new ArrayList<RegistroHidrocarburoDTO>();
//		// llenando empresa
//		EmpresaSupervisadaDTOView empresa = new EmpresaSupervisadaDTOView();
//		if (idUnidadSupervisada == 6L) {
//			empresa.setCodigoTipoEmpresa("RUR");
//			empresa.setCodigoTipoIdentificacion("RUC");
//			empresa.setDescripcionTipoEmpresa("NATURAL");
//			empresa.setDescripcionTipoIdentificacion("REGISTRO UNICO DE CONTRIBUYENTES");
//			EmpresaSupervisadaDTO emp = new EmpresaSupervisadaDTO();
//			emp.setActivo("SI");
//			emp.setCiiuPrincipal("111");
//			emp.setNumeroIdentificacion("10074798018");//
//			emp.setRazonSocial("SANTIVAÑEZ CHUITON HUGO JESUS");//
//			emp.setNombreComercial("DISTRIBUIDORA DE GAS SANTA AURELIA");
//			emp.setTipoEmpresa(53L);
//			emp.setTipoIdentificacion(21L);
//			emp.setTelefono("");
//			empresa.setEmpresa(emp);
//			// empresa.setCodigoTipoEmpresa("01");
//			// empresa.setCodigoTipoIdentificacion("02");
//			empresa.setIndex(0);
//			listaEmpresasSupervisadas.add(empresa);
//		} else {
//			empresa = new EmpresaSupervisadaDTOView();
//			empresa.setCodigoTipoEmpresa("JUR");
//			empresa.setCodigoTipoIdentificacion("RUC");
//			empresa.setDescripcionTipoEmpresa("JURIDICA");
//			empresa.setDescripcionTipoIdentificacion("REGISTRO UNICO DE CONTRIBUYENTES");
//			EmpresaSupervisadaDTO emp = new EmpresaSupervisadaDTO();
//			emp.setActivo("SI");
//			emp.setCiiuPrincipal("111");
//			emp.setNumeroIdentificacion("20568471971");//
//			emp.setRazonSocial("DISTRIBUIDORA Y NEGOCIOS ARROYO VASQUEZ SAC");//
//			emp.setNombreComercial("DISTRIBUIDORA Y NEGOCIOS ARROYO VASQUEZ SAC");
//			emp.setTipoEmpresa(53L);
//			emp.setTipoIdentificacion(21L);
//			emp.setTelefono("01 362 2221");
//			empresa.setEmpresa(emp);
//			// empresa.setCodigoTipoEmpresa("01");
//			// empresa.setCodigoTipoIdentificacion("02");
//			empresa.setIndex(0);
//			listaEmpresasSupervisadas.add(empresa);
//		}
//
//		// llenando direcciones
//		if (idUnidadSupervisada == 6L) {
//			DireccionEmpresaSupDTOView direccion = new DireccionEmpresaSupDTOView();
//			DireccionEmpresaSupDTO direccionDTO = new DireccionEmpresaSupDTO();
//			direccionDTO.setIdDireccionEmpresaSup(new Long(11));
//			direccionDTO.setActivo("SI");
//			direccionDTO.setBlockChalet("");
//			direccionDTO.setDescripcion("");
//			direccionDTO.setEtapa("");
//			direccionDTO.setIdDepartamento("01");
//			direccionDTO.setIdDireccionEmpresaSup(1L);
//			direccionDTO.setIdDistrito("02");
//			direccionDTO.setIdProvincia("03");
//			direccionDTO.setInterior("");
//			// direccionDTO.setKilometro(new BigInteger("10"));
//			direccionDTO.setLote("24");
//			direccionDTO.setManzana("B2");
//			direccionDTO
//					.setNombreVia("LOS TOPACIOS SANTA AURELIA COOP. SANTA AURELIA");
//			direccionDTO.setNumeroDepartamento("");
//			direccionDTO.setNumeroVia("");
//			direccionDTO.setReferencia("");
//			direccionDTO.setTipoDireccion(5L);
//			direccionDTO.setTipoVia(6L);
//			direccionDTO.setUrbanizacion("SANTA AURELIA");
//			direccion.setIdDireccion(new Long(1));
//			direccion.setNombreDepartamento("LIMA");
//			direccion.setNombreProvincia("LIMA");
//			direccion.setNombreDistrito("SANTA ANITA");
//			direccion.setCodigoTipoVia("01");
//			direccion.setDescripcionTipoVia("JR.");
//			direccion.setCodigoTipoDireccion("02");
//			direccion.setDescripcionTipoDireccion("ESTABLECIMIENTO");
//			direccion.setDireccion(direccionDTO);
//
//			CoordenadaDTO coordenada = new CoordenadaDTO();
//			coordenada.setEstado("SI");
//			coordenada.setIdCoordenada(1L);
//			gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO tipo = new gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO();
//			tipo.setDescripcion("GPS");
//			coordenada.setTipoCoordenada(tipo);
//			PuntoDTO punto = new PuntoDTO();
//			punto.setIdPunto(1L);
//			// punto.setCoordenadaX("-77.03108355402946");
//			// punto.setCoordenadaY("-12.048584624181858");
//			punto.setCoordenadaX("-76.9103035");
//			punto.setCoordenadaY("-12.0263297");
//			coordenada.agregarPunto(punto);
//			direccion.setCoordenada(coordenada);
//			listaDireccionesEmpresaSupervisada.add(direccion);
//		} else {
//			DireccionEmpresaSupDTOView direccion = new DireccionEmpresaSupDTOView();
//			DireccionEmpresaSupDTO direccionDTO = new DireccionEmpresaSupDTO();
//			direccionDTO.setActivo("SI");
//			direccionDTO.setBlockChalet("");
//			direccionDTO.setDescripcion("");
//			direccionDTO.setEtapa("");
//			direccionDTO.setIdDepartamento("01");
//			direccionDTO.setIdDireccionEmpresaSup(1L);
//			direccionDTO.setIdDistrito("02");
//			direccionDTO.setIdProvincia("03");
//			direccionDTO.setInterior("");
//			direccionDTO.setKilometro(new BigInteger("10"));
//			direccionDTO.setLote("2");
//			direccionDTO.setManzana("E");
//			direccionDTO.setNombreVia("CÉSAR VALLEJO");
//			direccionDTO.setNumeroDepartamento("601");
//			direccionDTO.setNumeroVia("2162");
//			direccionDTO.setReferencia("");
//			direccionDTO.setTipoDireccion(5L);
//			direccionDTO.setTipoVia(68L);
//			direccionDTO.setUrbanizacion("LOS MOLLES");
//			direccion.setIdDireccion(new Long(1));
//			direccion.setNombreDepartamento("AMAZONAS");
//			direccion.setNombreProvincia("BONGARA");
//			direccion.setNombreDistrito("CHISQUILLA");
//			direccion.setCodigoTipoVia("01");
//			direccion.setDescripcionTipoVia("AVENIDA");
//			direccion.setCodigoTipoDireccion("02");
//			direccion.setDescripcionTipoDireccion("LEGAL");
//			direccion.setDireccion(direccionDTO);
//			listaDireccionesEmpresaSupervisada.add(direccion);
//		}
//
//		// listado representantes
//		if (idUnidadSupervisada == 6L) {
//			RepresentanteLegalDTOView representante = new RepresentanteLegalDTOView();
//			RepresentanteLegalDTO representanteDTO = new RepresentanteLegalDTO();
//			representanteDTO.setActivo("SI");
//			representanteDTO.setApellidoMaterno("CHUITON");
//			representanteDTO.setApellidoPaterno("SANTIVAÑEZ");
//			representanteDTO.setCargo("REPRESENTANTE");
//			representanteDTO.setCorreo("HSANTIAC@GMAIL.COM");
//			representanteDTO.setIdEmpresaSupervisada(1L);
//			representanteDTO.setIdRepresentanteLegal(2L);
//			representanteDTO.setNacionalidad("PERUANO");
//			representanteDTO.setNombre("HUGO JESUS");
//			representanteDTO.setNumeroIdentificacion("07479801");
//			representanteDTO.setTelefono("985 126 711");
//			representanteDTO.setTipoIdentificacion(20L);
//			representante.setRepresentante(representanteDTO);
//			representante.setCodigoTipoIdentificacion("DNI");
//			representante
//					.setDescripcionTipoIdentificacion("DOCUMENTO NACIONAL DE IDENTIDAD");
//			representante.setIndex(0);
//			representante.setNombreCompleto("nombre completo");
//			listaRepresentantesLegalesEmpresaSupervisada.add(representante);
//		} else {
//			RepresentanteLegalDTOView representante = new RepresentanteLegalDTOView();
//			RepresentanteLegalDTO representanteDTO = new RepresentanteLegalDTO();
//			representanteDTO.setActivo("SI");
//			representanteDTO.setApellidoMaterno("MARTINEZ");
//			representanteDTO.setApellidoPaterno("MEDINA");
//			representanteDTO.setCargo("REPRESENTANTE");
//			representanteDTO.setCorreo("rmedina@gmail.com");
//			representanteDTO.setIdEmpresaSupervisada(1L);
//			representanteDTO.setIdRepresentanteLegal(2L);
//			representanteDTO.setNacionalidad("PERUANO");
//			representanteDTO.setNombre("ROBERTO");
//			representanteDTO.setNumeroIdentificacion("701427825");
//			representanteDTO.setTelefono("985 126 711");
//			representanteDTO.setTipoIdentificacion(20L);
//			representante.setRepresentante(representanteDTO);
//			representante.setCodigoTipoIdentificacion("DNI");
//			representante
//					.setDescripcionTipoIdentificacion("DOCUMENTO NACIONAL DE IDENTIDAD");
//			representante.setIndex(0);
//			representante.setNombreCompleto("nombre completo");
//			listaRepresentantesLegalesEmpresaSupervisada.add(representante);
//		}
//
//		// lista direccion unidad supervisada
//		if (idUnidadSupervisada == 6L) {
//			DireccionUnidadSupDTOView direccionUS = new DireccionUnidadSupDTOView();
//			DireccionUnidadSupDTO direccionUSDTO = new DireccionUnidadSupDTO();
//			direccionUSDTO.setId(new Long(1));
//			direccionUSDTO.setActivo("SI");
//			direccionUSDTO.setBlockChalet("");
//			direccionUSDTO.setDescripcion("");
//			direccionUSDTO.setEtapa("");
//			direccionUSDTO.setIdDepartamento("01");
//			direccionUSDTO.setIdUnidadSupervisada(1L);
//			direccionUSDTO.setIdDistrito("02");
//			direccionUSDTO.setIdProvincia("03");
//			direccionUSDTO.setInterior("");
//			// direccionUSDTO.setKilometro(new BigInteger("50"));
//			direccionUSDTO.setLote("24");
//			direccionUSDTO.setManzana("B2");
//			direccionUSDTO
//					.setNombreVia("LOS TOPACIOS SANTA AURELIA COOP. SANTA AURELIA");
//			direccionUSDTO.setNumeroDepartamento("");
//			direccionUSDTO.setNumeroVia("");
//			direccionUSDTO.setReferencia("");
//			direccionUSDTO.setTipoDireccion(5L);
//			direccionUSDTO.setTipoVia(6L);
//			direccionUSDTO.setUrbanizacion("SANTA AURELIA");
//			direccionUS.setIdDireccion(new Long(1));
//			direccionUS.setNombreDepartamento("LIMA");
//			direccionUS.setNombreProvincia("LIMA");
//			direccionUS.setNombreDistrito("SANTA ANITA");
//			direccionUS.setCodigoTipoVia("01");
//			direccionUS.setDescripcionTipoVia("JR.");
//			if (idUnidadSupervisada.equals(new Long(1))) {
//				direccionUS.setCodigoTipoDireccion("01");
//				direccionUS.setDescripcionTipoDireccion("PECNOCTACION");
//			} else if (idUnidadSupervisada.equals(new Long(2))) {
//				direccionUS.setCodigoTipoDireccion("02");
//				direccionUS.setDescripcionTipoDireccion("ESTABLECIMIENTO");
//			}
//			CoordenadaDTO coordenada = new CoordenadaDTO();
//			coordenada.setEstado("SI");
//			coordenada.setIdCoordenada(1L);
//			gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO tipo = new gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO();
//			tipo.setDescripcion("GPS");
//			coordenada.setTipoCoordenada(tipo);
//			PuntoDTO punto = new PuntoDTO();
//			punto.setIdPunto(1L);
//			// punto.setCoordenadaX("-77.03108355402946");
//			// punto.setCoordenadaY("-12.048584624181858");
//			punto.setCoordenadaX("-76.9103035");
//			punto.setCoordenadaY("-12.0263297");
//			coordenada.agregarPunto(punto);
//			direccionUS.setCoordenada(coordenada);
//			direccionUS.setDireccion(direccionUSDTO);
//			listaDireccionesUnidadSupervisada.add(direccionUS);
//		} else {
//			DireccionUnidadSupDTOView direccionUS = new DireccionUnidadSupDTOView();
//			DireccionUnidadSupDTO direccionUSDTO = new DireccionUnidadSupDTO();
//			direccionUSDTO.setActivo("SI");
//			direccionUSDTO.setBlockChalet("");
//			direccionUSDTO.setDescripcion("");
//			direccionUSDTO.setEtapa("");
//			direccionUSDTO.setIdDepartamento("01");
//			direccionUSDTO.setIdUnidadSupervisada(1L);
//			direccionUSDTO.setIdDistrito("02");
//			direccionUSDTO.setIdProvincia("03");
//			direccionUSDTO.setInterior("");
//			direccionUSDTO.setKilometro(new BigInteger("50"));
//			direccionUSDTO.setLote("1");
//			direccionUSDTO.setManzana("B");
//			direccionUSDTO.setNombreVia("ANTONIO DE SUCRE");
//			direccionUSDTO.setNumeroDepartamento("");
//			direccionUSDTO.setNumeroVia("2018");
//			direccionUSDTO.setReferencia("");
//			direccionUSDTO.setTipoDireccion(5L);
//			direccionUSDTO.setTipoVia(6L);
//			direccionUSDTO.setUrbanizacion("VALLE JAUJA");
//			direccionUS.setNombreDepartamento("AMAZONAS");
//			direccionUS.setNombreProvincia("BONGARA");
//			direccionUS.setNombreDistrito("CHISQUILLA");
//			direccionUS.setCodigoTipoVia("01");
//			direccionUS.setDescripcionTipoVia("JIRON");
//			if (idUnidadSupervisada.equals(new Long(1))) {
//				direccionUS.setCodigoTipoDireccion("01");
//				direccionUS.setDescripcionTipoDireccion("PECNOCTACION");
//			} else if (idUnidadSupervisada.equals(new Long(2))) {
//				direccionUS.setCodigoTipoDireccion("02");
//				direccionUS.setDescripcionTipoDireccion("ESTABLECIMIENTO");
//			}
//			direccionUS.setDireccion(direccionUSDTO);
//			listaDireccionesUnidadSupervisada.add(direccionUS);
//		}
//		SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//		// llenando polizas
//		if (idUnidadSupervisada == 6L) {
//			try {
//				PolizaViewDTO poliza = new PolizaViewDTO();
//				poliza.setActivo("SI");
//				MaestroColumnaDTO aseguradora = new MaestroColumnaDTO();
//				aseguradora.setIdMaestroColumna(57L);
//				// aseguradora.setCodigo("57");
//				aseguradora.setDescripcion("LA POSITIVIA COMPAÑIA DE SEGUROS");
//				poliza.setAseguradora(aseguradora);
//				poliza.setFechaFin(formatoDeFecha.parse("12/08/2014"));
//				poliza.setFechaIncio(formatoDeFecha.parse("15/04/2014"));
//				poliza.setIdPoliza(1L);
//				poliza.setIdUnidadSupervisada(1L);
//				poliza.setIndex(0);
//				MaestroColumnaDTO moneda = new MaestroColumnaDTO();
//				moneda.setIdMaestroColumna(66L);
//				// moneda.setCodigo("66");
//				moneda.setDescripcion("NUEVOS SOLES");
//				poliza.setMoneda(moneda);
//				poliza.setTipoMoneda(moneda);
//				poliza.setMonto(new BigInteger("740000"));
//				poliza.setNroPoliza("230031962");
//				poliza.setObservaciones("NINGUNA");
//				MaestroColumnaDTO tipoPoliza = new MaestroColumnaDTO();
//				// tipoPoliza.setCodigo("63");
//				tipoPoliza.setIdMaestroColumna(63L);
//				tipoPoliza.setDescripcion("POLIZA CIVIL EXTRACONTRACTUAL");
//				// TODO poliza.setTipo(tipoPoliza);
//				poliza.setTipoPoliza(tipoPoliza);
//				poliza.setTipo(tipoPoliza);
//				poliza.setValorUit(new BigInteger("200"));
//				// poliza.setIndex(0);
//				listaPolizas.add(poliza);
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		} else {
//			PolizaViewDTO poliza = new PolizaViewDTO();
//			poliza.setActivo("SI");
//			MaestroColumnaDTO aseguradora = new MaestroColumnaDTO();
//			aseguradora.setIdMaestroColumna(57L);
//			// aseguradora.setCodigo("57");
//			aseguradora.setDescripcion("RIMAC SEGUROS");
//			poliza.setAseguradora(aseguradora);
//			poliza.setFechaFin(new Date());
//			poliza.setFechaIncio(new Date());
//			poliza.setIdPoliza(1L);
//			poliza.setIdUnidadSupervisada(1L);
//			poliza.setIndex(0);
//			MaestroColumnaDTO moneda = new MaestroColumnaDTO();
//			moneda.setIdMaestroColumna(66L);
//			// moneda.setCodigo("66");
//			moneda.setDescripcion("NUEVOS SOLES");
//			poliza.setMoneda(moneda);
//			poliza.setTipoMoneda(moneda);
//			poliza.setMonto(new BigInteger("1000"));
//			poliza.setNroPoliza("124555");
//			poliza.setObservaciones("NINGUNA");
//			MaestroColumnaDTO tipoPoliza = new MaestroColumnaDTO();
//			// tipoPoliza.setCodigo("63");
//			tipoPoliza.setIdMaestroColumna(63L);
//			tipoPoliza.setDescripcion("PÓLIZA INTEGRAL DE SEGUROS");
//			// TODO poliza.setTipo(tipoPoliza);
//			poliza.setTipoPoliza(tipoPoliza);
//			poliza.setTipo(tipoPoliza);
//			poliza.setValorUit(new BigInteger("2"));
//			// poliza.setIndex(0);
//			listaPolizas.add(poliza);
//		}
//
//		// llenando expedientes
//		SimpleDateFormat formatoDeFechaHora = new SimpleDateFormat(
//				"dd/MM/yyyy hh:mm");
//		if (idUnidadSupervisada == 6L) {
//			try {
//				ExpedienteDTO expediente = new ExpedienteDTO();
//				expediente.setActivo("SI");
//				expediente.setFechaIngreso(formatoDeFechaHora
//						.parse("22/04/2014 10:09"));
//				expediente.setIdExpediente(1L);
//				expediente.setIdUnidadSupervisada(2L);
//				expediente.setIndex(0);
//				expediente.setNumero("201400051924");
//				MaestroColumnaDTO proceso = new MaestroColumnaDTO();
//				proceso.setIdMaestroColumna(72L);
//				proceso.setDescripcion("GFHL-REGISTRO DE HIDROCARBUROS");
//				expediente.setProceso(proceso);
//				listaExpedientes.add(expediente);
//
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		} else {
//			ExpedienteDTO expediente = new ExpedienteDTO();
//			expediente.setActivo("SI");
//			expediente.setFechaIngreso(new Date());
//			expediente.setIdExpediente(1L);
//			expediente.setIdUnidadSupervisada(2L);
//			expediente.setIndex(0);
//			expediente.setNumero("15632565");
//			MaestroColumnaDTO proceso = new MaestroColumnaDTO();
//			proceso.setIdMaestroColumna(72L);
//			proceso.setDescripcion("PROCESO 1");
//			expediente.setProceso(proceso);
//			listaExpedientes.add(expediente);
//		}
//
//		// listaCertificados
//		try {
//			if (idUnidadSupervisada == 6L) {
//				CertificadoConformidadDTO certificado = new CertificadoConformidadDTO();
//				certificado.setActivo("SI");
//				certificado.setCapacidadTotal(new BigDecimal(300));
//				certificado.setCodigoCertificado("015-2014-LVST");
//				certificado.setDescripcion("");
//				certificado.setDniFirmante("09150558");
//				certificado.setFechaEmision(formatoDeFecha.parse("15/04/2014"));
//				certificado.setFechaVencimiento(formatoDeFecha
//						.parse("15/04/2017"));
//				certificado.setIdCertificadoConformidad(1L);
//				certificado.setIdPlanta(1L);
//				certificado.setIdUnidadSupervisada(1L);
//				certificado.setIndex(0);
//				certificado.setNombreFirmante("TATIANA MIRIAM ORTEGA PERALTA");
//				certificado.setNombreComercialPlanta("TU GAS S.A.");
//				certificado.setColorPlanta("PLOMO");
//				certificado.setSignoPlanta("TU GAS");
//				listaCertificados.add(certificado);
//			} else {
//				CertificadoConformidadDTO certificado = new CertificadoConformidadDTO();
//				certificado.setActivo("SI");
//				certificado.setCapacidadTotal(new BigDecimal(2000));
//				certificado.setCodigoCertificado("124546");
//				certificado.setDescripcion("");
//				certificado.setDniFirmante("10057171");
//				certificado.setFechaEmision(new Date());
//				certificado.setFechaVencimiento(new Date());
//				certificado.setIdCertificadoConformidad(1L);
//				certificado.setIdPlanta(1L);
//				certificado.setIdUnidadSupervisada(1L);
//				certificado.setIndex(0);
//				certificado.setNombreFirmante("RIVAS LOZANO JUAN MARTIN");
//				listaCertificados.add(certificado);
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		InformeTecnicoDTOview informe = new InformeTecnicoDTOview();
//		informe.setActivo("SI");
//		informe.setCapacidad(new BigInteger("1000"));
//		informe.setFechaInformeTecnico(new Date());
//		informe.setIdDetalleUnidadSupervisada(1L);
//		informe.setIdUnidadMedida(1L);
//		informe.setIdUnidadSupervisada(1L);
//		informe.setIndex(0);
//		informe.setNombreCortoUnidadMedida("KG");
//		informe.setNombreLargoUnidadMedida("KILOGRAMOS");
//		informe.setNumeroInformeTecnico("122544");
//		List<ProductoInformeTecnicoDTOView> listaProductosxActividad = new ArrayList<ProductoInformeTecnicoDTOView>();
//		ProductoInformeTecnicoDTOView producto = null;
//		producto = new ProductoInformeTecnicoDTOView();
//		producto.setIdProducto(new Long(1));
//		listaProductosxActividad.add(producto);
//		producto = new ProductoInformeTecnicoDTOView();
//		producto.setIdProducto(new Long(3));
//		listaProductosxActividad.add(producto);
//		informe.setProductosAsignados(listaProductosxActividad);
//		listaInformesTecnicos.add(informe);
//
//		// llenando rhos
//		if (idUnidadSupervisada == 6L) {
//			try {
//				RegistroHidrocarburoDTO rho = new RegistroHidrocarburoDTO();
//				rho.setActivo("SI");
//				// rho.setFechaAprobacion(new Date());
//				rho.setFechaEmision(formatoDeFecha.parse("24/04/2014"));
//				rho.setFechaFinSuspencion(new Date());
//				rho.setFechaInicioSuspencion(new Date());
//				MaestroColumnaDTO estado = new MaestroColumnaDTO();
//				estado.setIdMaestroColumna(1L);
//				estado.setDescripcion("CON REGISTRO VIGENTE");
//				rho.setEstado(estado);
//				rho.setIdRegistroHidrocarburo(2L);
//				rho.setIdUnidadSupervisada(3L);
//				rho.setNumeroRegistroHidrocarburo("109096-074-240414");
//				rho.setNumeroExpediente("201400051924");
//				rho.setIndex(0);
//
//				SuspencionRegistroDTO suspension = new SuspencionRegistroDTO();
//				suspension.setFechaInicioSuspension(new Date());
//				suspension.setComentarioInicioSuspension("inicio");
//				suspension.setFechaFinSuspension(new Date());
//				suspension.setComentarioFinSuspension("fin");
//				rho.getSuspenciones().add(suspension);
//				listaRho.add(rho);
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		} else {
//			RegistroHidrocarburoDTO rho = new RegistroHidrocarburoDTO();
//			rho.setActivo("SI");
//			rho.setFechaAprobacion(new Date());
//			rho.setFechaEmision(new Date());
//			rho.setFechaFinSuspencion(new Date());
//			rho.setFechaInicioSuspencion(new Date());
//			MaestroColumnaDTO estado = new MaestroColumnaDTO();
//			estado.setIdMaestroColumna(1L);
//			estado.setDescripcion("REGISTRO VIGENTE");
//			rho.setEstado(estado);
//			rho.setIdRegistroHidrocarburo(2L);
//			rho.setIdUnidadSupervisada(3L);
//			rho.setNumeroRegistroHidrocarburo("123545");
//			rho.setIndex(0);
//			SuspencionRegistroDTO suspension = new SuspencionRegistroDTO();
//			suspension.setFechaInicioSuspension(new Date());
//			suspension.setComentarioInicioSuspension("inicio");
//			suspension.setFechaFinSuspension(new Date());
//			suspension.setComentarioFinSuspension("fin");
//			rho.getSuspenciones().add(suspension);
//			listaRho.add(rho);
//
//			rho = new RegistroHidrocarburoDTO();
//			rho.setActivo("SI");
//			rho.setFechaAprobacion(new Date());
//			rho.setFechaEmision(new Date());
//			rho.setFechaFinSuspencion(new Date());
//			rho.setFechaInicioSuspencion(new Date());
//			estado = new MaestroColumnaDTO();
//			estado.setIdMaestroColumna(1L);
//			estado.setDescripcion("REGISTRO VIGENTE");
//			rho.setEstado(estado);
//			rho.setIdRegistroHidrocarburo(2L);
//			rho.setIdUnidadSupervisada(3L);
//			rho.setNumeroRegistroHidrocarburo("123545");
//			rho.setIndex(1);
//			listaRho.add(rho);
//		}
//
//		resultado.put("listaEmpresasSupervisadas", listaEmpresasSupervisadas);
//		resultado.put("listaDireccionesEmpresaSupervisada",
//				listaDireccionesEmpresaSupervisada);
//		resultado.put("listaRepresentantesLegalesEmpresaSupervisada",
//				listaRepresentantesLegalesEmpresaSupervisada);
//		resultado.put("listaDireccionesUnidadSupervisada",
//				listaDireccionesUnidadSupervisada);
//		resultado.put("listaExpedientes", listaExpedientes);
//		resultado.put("listaPolizas", listaPolizas);
//		resultado.put("listaCertificados", listaCertificados);
//		resultado.put("listaInformesTecnicos", listaInformesTecnicos);
//		resultado.put("listaRho", listaRho);
//
//		return resultado;
//
//	}
//
//	public Map<String, Object> detalleTransportePruebas(Long idUnidadSupervisada) {
//		SimpleDateFormat sdf = new SimpleDateFormat("dd/M/yyyy");
//		Map<String, Object> resultado = new HashMap<String, Object>();
//
//		// inicializando listas de resultado
//		List<EmpresaSupViewDTO> listaEmpresasSupervisadas = new ArrayList<EmpresaSupViewDTO>();
//		List<DireccionEmpSupViewDTO> listaDireccionesEmpresaSupervisada = new ArrayList<DireccionEmpSupViewDTO>();
//		List<EmpresaContactoViewDTO> listaRepresentantesLegalesEmpresaSupervisada = new ArrayList<EmpresaContactoViewDTO>();
//		List<DireccionUnidadSupDTOView> listaDireccionesUnidadSupervisada = new ArrayList<DireccionUnidadSupDTOView>();
//		List<PolizaViewDTO> listaPolizas = new ArrayList<PolizaViewDTO>();
//		List<ExpedienteDTO> listaExpedientes = new ArrayList<ExpedienteDTO>();
//		List<InformeTecnicoDTOview> listaInformesTecnicos = new ArrayList<InformeTecnicoDTOview>();
//		List<CertificadoConformidadDTO> listaCertificados = new ArrayList<CertificadoConformidadDTO>();
//		List<RegistroHidrocarburoDTO> listaRho = new ArrayList<RegistroHidrocarburoDTO>();
//		List<PlacaDTO> listaPlacas = new ArrayList<PlacaDTO>();
//
//		if (idUnidadSupervisada == 7L) {
//			// l5751
//			EmpresaSupViewDTO empresa = new EmpresaSupViewDTO();
//			//TODO revisar ya no tiene codigoTipoEmpresa 
//			//empresa.setCodigoTipoEmpresa("53");
////			emp.setTipoEmpresa(53L);
//			empresa.setOrigenInformacion(Constantes.TIPO_ORIGEN_MANUAL);
//			empresa.setNaturaleza(Constantes.CODIGO_CORTO_PERSONA_NATURAL);
//			empresa.setDescripcionTipoEmpresa("NATURAL");
//			MaestroColumnaViewDTO tipoDocumentoIdentidad = new MaestroColumnaViewDTO();
//			tipoDocumentoIdentidad.setCodigo("RUC");
//			tipoDocumentoIdentidad.setDescripcion("REGISTRO UNICO DE CONTRIBUYENTES");
//			tipoDocumentoIdentidad.setIdMaestroColumna(21L);
//			empresa.setTipoDocumentoIdentidad(tipoDocumentoIdentidad);
//			//empresa.setCodigoTipoIdentificacion("RUC");			
//			//empresa.setDescripcionTipoIdentificacion("REGISTRO UNICO DE CONTRIBUYENTES");
//			empresa.setEstado("1");
////			empresa.setCiiuPrincipal("60230");
//			empresa.setNroIdentificacion("20275751619");
//			empresa.setRazonSocial("A & M TRANSPORTES S.R.L.");
//			//emp.setActivo("SI");
//			//emp.setCiiuPrincipal("60230");
//			//emp.setNumeroIdentificacion("20275751619");//
//			//emp.setRazonSocial("A & M TRANSPORTES S.R.L.");//
//			// emp.setNombreComercial("");
//			//emp.setTipoIdentificacion(21L);
//			// emp.setTelefono("");			
//			// empresa.setCodigoTipoEmpresa("01");
//			// empresa.setCodigoTipoIdentificacion("02");
//			empresa.setIndex(0);
//			listaEmpresasSupervisadas.add(empresa);
//
//			// llenando data direcciones
//			DireccionEmpSupViewDTO direccion = new DireccionEmpSupViewDTO();
//			//DireccionEmpresaSupDTO direccionDTO = new DireccionEmpresaSupDTO();
//			direccion.setEstado("1");
//			direccion.setBlockChalet("");
//			direccion.setDescripcionVia("");
//			direccion.setEtapa("");
//			UbigeoViewDTO departamento = new UbigeoViewDTO();
//			departamento.setIdDepartamento("15");
//			departamento.setIdProvincia("00");
//			departamento.setIdDistrito("00");
//			departamento.setNombre("LIMA");
//			direccion.setDepartamento(departamento);
//			UbigeoViewDTO provincia = new UbigeoViewDTO();
//			provincia.setIdDepartamento("15");
//			provincia.setIdProvincia("01");
//			provincia.setIdDistrito("00");
//			provincia.setNombre("LIMA");
//			direccion.setProvincia(provincia);
//			UbigeoViewDTO distrito = new UbigeoViewDTO();
//			distrito.setIdDepartamento("15");
//			distrito.setIdProvincia("01");
//			distrito.setIdDistrito("19");
//			distrito.setNombre("LIMA");
//			direccion.setDistrito(distrito);
//			direccion.setIdDireccion(1L);
//			direccion.setInterior("");
//			direccion.setLote("9-10");
//			direccion.setManzana("A");
//			direccion.setDescripcionVia("LOS CEDROS");
//			direccion.setReferencia("2DA CALLE PASANDO PUENTE LURIN");
//			MaestroColumnaViewDTO tipoDireccion = new MaestroColumnaViewDTO();
//			tipoDireccion.setIdMaestroColumna(76L);
//			tipoDireccion.setCodigo("76");
//			tipoDireccion.setDescripcion("LEGAL");
//			direccion.setTipoDireccion(tipoDireccion);
//			MaestroColumnaViewDTO tipoVia = new MaestroColumnaViewDTO();
//			tipoVia.setIdMaestroColumna(69L);
//			tipoVia.setCodigo("01");
//			tipoVia.setDescripcion("CALLE");
//			direccion.setTipoVia(tipoVia);
//			direccion.setUrbanizacion("HUERTOS DE VILLENA");
//			//direccionDTO.setActivo("SI");
//			//direccionDTO.setBlockChalet("");
//			//direccionDTO.setDescripcion("");
//			//direccionDTO.setEtapa("");
//			//direccionDTO.setIdDepartamento("15");
//			//direccionDTO.setIdDireccionEmpresaSup(1L);
//			//direccionDTO.setIdDistrito("19");
//			//direccionDTO.setIdProvincia("01");
//			//direccionDTO.setInterior("");
//			// direccionDTO.setKilometro(null);
//			//direccionDTO.setLote("9-10");
//			//direccionDTO.setManzana("A");
//			//direccionDTO.setNombreVia("LOS CEDROS");
//			// direccionDTO.setNumeroDepartamento("601");
//			// direccionDTO.setNumeroVia("2162");
//			//direccionDTO.setReferencia("2DA CALLE PASANDO PUENTE LURIN");
//			//direccionDTO.setTipoDireccion(76L);
//			//direccionDTO.setTipoVia(69L);
//			//direccionDTO.setUrbanizacion("HUERTOS DE VILLENA");
//			//direccion.setNombreDepartamento("LIMA");
//			//direccion.setNombreProvincia("LIMA");
//			//direccion.setNombreDistrito("LURIN");
//			//direccion.setCodigoTipoVia("01");
//			//direccion.setDescripcionTipoVia("CALLE");
//			//direccion.setCodigoTipoDireccion("76");
//			//direccion.setDescripcionTipoDireccion("LEGAL");
//			//direccion.setDireccion(direccionDTO);
//
//			CoordenadaViewDTO coordenada = new CoordenadaViewDTO();
//			coordenada.setEstado("SI");
//			coordenada.setIdCoordenada(1L);
//			//gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO tipo = new gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO();
//			//tipo.setDescripcion("GPS");
//			MaestroColumnaViewDTO tipoCoordenada = new MaestroColumnaViewDTO();
//			tipoCoordenada.setDescripcion("GPS");
//			coordenada.setTipoCoordenada(tipoCoordenada);
//			PuntoViewDTO punto = new PuntoViewDTO();
//			punto.setIdPunto(1L);
//			// punto.setCoordenadaX("-77.03108355402946");
//			// punto.setCoordenadaY("-12.048584624181858");
//			punto.setCoordenadaX("-76.87160210000002");
//			punto.setCoordenadaY("-12.2445135");
//			coordenada.agregarPunto(punto);
//			direccion.agregarCoordenada(coordenada);
//
//			listaDireccionesEmpresaSupervisada.add(direccion);
//
//			// listado representantes
//			EmpresaContactoViewDTO representante = new EmpresaContactoViewDTO();
//			representante.setEstado("1");
//			representante.setApellidoPaterno("ANTICONA");
//			representante.setApellidoMaterno("FLORES");
//			representante.setNombre("CARLOS ALBERTO");
//			representante.setCargo("GERENTE");
//			representante.setCorreoElectronico("aflores@gmail.com");
//			representante.setIdEmpresaSupervisada(1L);
//			representante.setIdEmpresaContacto(1L);
//			representante.setNumeroDocIdentidad("17815094");
//			representante.setTelefonoContacto("987564654");
//			MaestroColumnaViewDTO tipoDocumentoIdentidadContacto = new MaestroColumnaViewDTO();
//			tipoDocumentoIdentidadContacto.setIdMaestroColumna(20L);
//			tipoDocumentoIdentidadContacto.setCodigo("DNI");
//			tipoDocumentoIdentidadContacto.setDescripcion("DOCUMENTO NACIONAL DE IDENTIDAD");
//			representante.setTipoDocumentoIdentidad(tipoDocumentoIdentidadContacto);
//			representante.setIndex(0);
//			//RepresentanteLegalDTO representanteDTO = null;
//			//representanteDTO = new RepresentanteLegalDTO();
//			//representanteDTO.setActivo("SI");
//			//representanteDTO.setApellidoPaterno("ANTICONA");
//			//representanteDTO.setApellidoMaterno("FLORES");
//			//representanteDTO.setNombre("CARLOS ALBERTO");
//			//representanteDTO.setCargo("GERENTE");
//			//representanteDTO.setCorreo("aflores@gmail.com");
//			//representanteDTO.setIdEmpresaSupervisada(1L);
//			//representanteDTO.setIdRepresentanteLegal(1L);
//			// representanteDTO.setNacionalidad("PERUANO");
//			//representanteDTO.setNumeroIdentificacion("17815094");
//			//representanteDTO.setTelefono("987564654");
//			//representanteDTO.setTipoIdentificacion(20L);
//			//representante.setRepresentante(representanteDTO);
//			//representante.setCodigoTipoIdentificacion("DNI");
//			//representante.setDescripcionTipoIdentificacion("DOCUMENTO NACIONAL DE IDENTIDAD");
//			//representante.setIndex(0);
//			// representante.setNombreCompleto("nombre completo");
//			listaRepresentantesLegalesEmpresaSupervisada.add(representante);
//
//			representante = new EmpresaContactoViewDTO();
//
//			//representanteDTO = new RepresentanteLegalDTO();
//			representante.setEstado("1");
//			representante.setApellidoPaterno("ANTICONA");
//			representante.setApellidoMaterno("MORALES");
//			representante.setNombre("CARLOS ARTURO");
//			representante.setCargo("GERENTE GENERAL");
//			representante.setCorreoElectronico("amrturo@gmail.com");
//			representante.setIdEmpresaSupervisada(1L);
//			representante.setIdEmpresaContacto(2L);
//			representante.setNumeroDocIdentidad("18010660");
//			representante.setTelefonoContacto("998754645");
//			tipoDocumentoIdentidadContacto = new MaestroColumnaViewDTO();
//			tipoDocumentoIdentidadContacto.setIdMaestroColumna(20L);
//			tipoDocumentoIdentidadContacto.setCodigo("DNI");
//			tipoDocumentoIdentidadContacto.setDescripcion("DOCUMENTO NACIONAL DE IDENTIDAD");
//			representante.setTipoDocumentoIdentidad(tipoDocumentoIdentidadContacto);
//			representante.setIndex(1);
//			//representanteDTO.setActivo("SI");
//			//representanteDTO.setApellidoPaterno("ANTICONA");
//			//representanteDTO.setApellidoMaterno("MORALES");
//			//representanteDTO.setNombre("CARLOS ARTURO");
//			//representanteDTO.setCargo("GERENTE GENERAL");
//			//representanteDTO.setCorreo("amrturo@gmail.com");
//			//representanteDTO.setIdEmpresaSupervisada(1L);
//			//representanteDTO.setIdRepresentanteLegal(2L);
//			// representanteDTO.setNacionalidad("PERUANO");
//			//representanteDTO.setNumeroIdentificacion("18010660");
//			//representanteDTO.setTelefono("998754645");
//			//representanteDTO.setTipoIdentificacion(20L);
//			//representante.setRepresentante(representanteDTO);
//			//representante.setCodigoTipoIdentificacion("DNI");
//			//representante.setDescripcionTipoIdentificacion("DOCUMENTO NACIONAL DE IDENTIDAD");
//			//representante.setIndex(1);
//			// representante.setNombreCompleto("nombre completo");
//			listaRepresentantesLegalesEmpresaSupervisada.add(representante);
//
//			// el 060 no tiene direcciones de unidad
//			Date fechaCreacionPlaca = null;
//			try {
//				fechaCreacionPlaca = sdf.parse("19/08/2013");
//			} catch (Exception ex) {
//
//			}
//
//			// llenando placas
//			PlacaDTO placa = null;
//			MaestroColumnaDTO tipoPlaca = null;
//			placa = new PlacaDTO();
//			placa.setIdPlaca(1L);
//			placa.setNroPlaca("T81-980");
//			placa.setActivo("SI");
//			placa.setIdTipoPlaca(1L);
//			placa.setIdUnidadSupervisada(1L);
//			tipoPlaca = new MaestroColumnaDTO();
//			tipoPlaca.setIdMaestroColumna(1L);
//			tipoPlaca.setDescripcion("PLACA CAMIÓN TANQUE / SEMI REMOLQUE");
//			placa.setTipoPlaca(tipoPlaca);
//			placa.setFechaCreacion(fechaCreacionPlaca);
//
//			listaPlacas.add(placa);
//
//			placa = new PlacaDTO();
//			placa.setIdPlaca(2L);
//			placa.setNroPlaca("SY-401");
//			placa.setActivo("SI");
//			placa.setIdTipoPlaca(2L);
//			placa.setIdUnidadSupervisada(2L);
//			tipoPlaca = new MaestroColumnaDTO();
//			tipoPlaca.setIdMaestroColumna(2L);
//			tipoPlaca.setDescripcion("NÚMERO CISTERNA");
//			placa.setTipoPlaca(tipoPlaca);
//			placa.setFechaCreacion(fechaCreacionPlaca);
//			listaPlacas.add(placa);
//
//			placa = new PlacaDTO();
//			placa.setIdPlaca(3L);
//			placa.setNroPlaca("D4P-761");
//			placa.setActivo("SI");
//			placa.setIdTipoPlaca(3L);
//			placa.setIdUnidadSupervisada(1L);
//			tipoPlaca = new MaestroColumnaDTO();
//			tipoPlaca.setIdMaestroColumna(3L);
//			tipoPlaca.setDescripcion("PLACA TRACTO");
//			placa.setTipoPlaca(tipoPlaca);
//			placa.setFechaCreacion(fechaCreacionPlaca);
//			listaPlacas.add(placa);
//
//			/*
//			 * 
//			 * Long idPlaca; Integer nro; String nroPlaca; //Date fechaCreacion;
//			 * String activo; Long idTipoPlaca; Long version; Long
//			 * idUnidadSupervisada; MaestroColumnaDTO tipoPlaca;
//			 */
//
//			// llenando polizas
//			PolizaViewDTO poliza = new PolizaViewDTO();
//			poliza.setActivo("SI");
//			MaestroColumnaDTO aseguradora = new MaestroColumnaDTO();
//			aseguradora.setIdMaestroColumna(57L);
//			// aseguradora.setCodigo("57");
//			aseguradora
//					.setDescripcion("PACIFICO PERUANO SUIZA CIA. DE SEGUROS Y REASEGUROS");
//			poliza.setAseguradora(aseguradora);
//			Date fechaInicio = null;
//			Date fechaFin = null;
//			try {
//				fechaInicio = sdf.parse("31/07/2013");
//				fechaFin = sdf.parse("24/02/2014");
//			} catch (Exception ex) {
//
//			}
//			poliza.setFechaFin(fechaFin);
//			poliza.setFechaIncio(fechaInicio);
//			poliza.setIdPoliza(1L);
//			poliza.setIdUnidadSupervisada(1L);
//			poliza.setIndex(0);
//			MaestroColumnaDTO moneda = new MaestroColumnaDTO();
//			moneda.setIdMaestroColumna(66L);
//			// moneda.setCodigo("66");
//			moneda.setDescripcion("NUEVOS SOLES");
//			poliza.setMoneda(moneda);
//			poliza.setTipoMoneda(moneda);
//			poliza.setMonto(new BigInteger("370000"));
//			poliza.setNroPoliza("230036695");
//			// poliza.setObservaciones("");
//			MaestroColumnaDTO tipoPoliza = new MaestroColumnaDTO();
//			// tipoPoliza.setCodigo("63");
//			tipoPoliza.setIdMaestroColumna(64L);
//			tipoPoliza.setDescripcion("POLIZA CIVIL EXTRACONTRACTUAL");
//			// TODO poliza.setTipo(tipoPoliza);
//			poliza.setTipoPoliza(tipoPoliza);
//			poliza.setTipo(tipoPoliza);
//			poliza.setValorUit(new BigInteger("100"));
//			// poliza.setIndex(0);
//			listaPolizas.add(poliza);
//
//			// llenando expedientes
//			Date fechaExpedientesAdd1 = null;
//			Date fechaExpedientesAdd2 = null;
//			Date fechaExpedientesAdd3 = null;
//			try {
//				fechaExpedientesAdd1 = sdf.parse("06/08/2013");
//				fechaExpedientesAdd2 = sdf.parse("19/03/2013");
//				fechaExpedientesAdd3 = sdf.parse("16/02/2012");
//			} catch (Exception ex) {
//
//			}
//
//			ExpedienteDTO expediente = null;
//			MaestroColumnaDTO proceso = null;
//
//			expediente = new ExpedienteDTO();
//			expediente.setIdExpediente(1L);
//			expediente.setActivo("SI");
//			expediente.setFechaIngreso(fechaExpedientesAdd1);
//			expediente.setIdUnidadSupervisada(2L);
//			expediente.setIndex(0);
//			expediente.setNumero("201200022786");
//			proceso = new MaestroColumnaDTO();
//			proceso.setIdMaestroColumna(72L);
//			proceso.setDescripcion("GFHL - REGISTRO DE HIDROCARBUROS");
//			expediente.setProceso(proceso);
//			listaExpedientes.add(expediente);
//
//			expediente = new ExpedienteDTO();
//			expediente.setIdExpediente(2L);
//			expediente.setActivo("SI");
//			expediente.setFechaIngreso(fechaExpedientesAdd2);
//			expediente.setIdUnidadSupervisada(2L);
//			expediente.setIndex(0);
//			expediente.setNumero("201300056129");
//			proceso = new MaestroColumnaDTO();
//			proceso.setIdMaestroColumna(72L);
//			proceso.setDescripcion("GFHL - REGISTRO DE HIDROCARBUROS");
//			expediente.setProceso(proceso);
//			listaExpedientes.add(expediente);
//
//			// expediente = new ExpedienteDTO();
//			// expediente.setActivo("SI");
//			// expediente.setFechaIngreso(fechaExpedientesAdd3);
//			// expediente.setIdExpediente(1L);
//			// expediente.setIdUnidadSupervisada(2L);
//			// expediente.setIndex(0);
//			// expediente.setNumero("201200022786");
//			// proceso = new MaestroColumnaDTO();
//			// proceso.setIdMaestroColumna(72L);
//			// proceso.setDescripcion("GFHL-Registro de Hidrocarburos");
//			// expediente.setProceso(proceso);
//			// listaExpedientes.add(expediente);
//
//			SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//			// listaCertificados
//			CertificadoConformidadDTO certificado = new CertificadoConformidadDTO();
//			try {
//				if (idUnidadSupervisada == 6L) {
//					certificado.setActivo("SI");
//					certificado.setCapacidadTotal(new BigDecimal(2000));
//					certificado.setCodigoCertificado("015-2014-LVST");
//					certificado.setDescripcion("");
//					certificado.setDniFirmante("09150558");
//					certificado.setFechaEmision(formatoDeFecha
//							.parse("15/04/2014"));
//					certificado.setFechaVencimiento(formatoDeFecha
//							.parse("15/04/2017"));
//					certificado.setIdCertificadoConformidad(1L);
//					certificado.setIdPlanta(1L);
//					certificado.setIdUnidadSupervisada(1L);
//					certificado.setIndex(0);
//					certificado
//							.setNombreFirmante("TATIANA MIRIAM ORTEGA PERALTA");
//					listaCertificados.add(certificado);
//				} else {
//					certificado.setActivo("SI");
//					certificado.setCapacidadTotal(new BigDecimal(2000));
//					certificado.setCodigoCertificado("124546");
//					certificado.setDescripcion("");
//					certificado.setDniFirmante("10057171");
//					certificado.setFechaEmision(new Date());
//					certificado.setFechaVencimiento(new Date());
//					certificado.setIdCertificadoConformidad(1L);
//					certificado.setIdPlanta(1L);
//					certificado.setIdUnidadSupervisada(1L);
//					certificado.setIndex(0);
//					certificado.setNombreFirmante("RIVAS LOZANO JUAN MARTIN");
//					listaCertificados.add(certificado);
//				}
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//
//			InformeTecnicoDTOview informe = new InformeTecnicoDTOview();
//			informe.setActivo("SI");
//			informe.setCapacidad(new BigInteger("7985"));
//			Date fechaInformeTecnico = null;
//			try {
//				fechaInformeTecnico = sdf.parse("16/08/2013");
//			} catch (Exception ex) {
//			}
//			informe.setFechaInformeTecnico(fechaInformeTecnico);
//			informe.setIdDetalleUnidadSupervisada(1L);
//			informe.setIdUnidadMedida(1L);
//			informe.setIdUnidadSupervisada(1L);
//			informe.setIndex(0);
//			informe.setNombreCortoUnidadMedida("GAL");
//			informe.setNombreLargoUnidadMedida("GALONES");
//			informe.setNumeroInformeTecnico("103344");
//			List<ProductoInformeTecnicoDTOView> listaProductosxActividad = new ArrayList<ProductoInformeTecnicoDTOView>();
//			ProductoInformeTecnicoDTOView producto = null;
//			producto = new ProductoInformeTecnicoDTOView();
//			producto.setIdProducto(new Long(1));
//			listaProductosxActividad.add(producto);
//			producto = new ProductoInformeTecnicoDTOView();
//			producto.setIdProducto(new Long(3));
//			listaProductosxActividad.add(producto);
//			informe.setProductosAsignados(listaProductosxActividad);
//			listaInformesTecnicos.add(informe);
//
//			// llenando rhos
//			RegistroHidrocarburoDTO rho = new RegistroHidrocarburoDTO();
//			rho.setActivo("SI");
//			Date fechaAprobacionRho = null;
//			Date fechaEmisionRho = null;
//			Date fechaFinSuspension = null;
//			Date fechaInicioSuspension = null;
//			try {
//				fechaAprobacionRho = sdf.parse("19/08/2013");
//				fechaEmisionRho = sdf.parse("19/08/2013");
//			} catch (Exception ex) {
//
//			}
//			rho.setFechaAprobacion(fechaAprobacionRho);
//			rho.setFechaEmision(fechaEmisionRho);
//			// rho.setFechaFinSuspencion(new Date());
//			// rho.setFechaInicioSuspencion(new Date());
//			MaestroColumnaDTO estado = new MaestroColumnaDTO();
//			estado.setIdMaestroColumna(1L);
//			estado.setDescripcion("REGISTRO VIGENTE");
//			rho.setNumeroExpediente("201200022786");
//			rho.setEstado(estado);
//			rho.setIdRegistroHidrocarburo(2L);
//			rho.setIdUnidadSupervisada(3L);
//			rho.setNumeroRegistroHidrocarburo("18996-060-190813");
//			rho.setIndex(0);
//
//			// SuspencionRegistroDTO suspension = new SuspencionRegistroDTO();
//			// suspension.setFechaInicioSuspension(new Date());
//			// suspension.setComentarioInicioSuspension("inicio");
//			// suspension.setFechaFinSuspension(new Date());
//			// suspension.setComentarioFinSuspension("fin");
//
//			// rho.getSuspenciones().add(suspension);
//
//			listaRho.add(rho);
//
//			// rho = new RegistroHidrocarburoDTO();
//			// rho.setActivo("SI");
//			// rho.setFechaAprobacion(new Date());
//			// rho.setFechaEmision(new Date());
//			// rho.setFechaFinSuspencion(new Date());
//			// rho.setFechaInicioSuspencion(new Date());
//			// estado = new MaestroColumnaDTO();
//			// estado.setIdMaestroColumna(1L);
//			// estado.setDescripcion("REGISTRO VIGENTE");
//			// rho.setEstado(estado);
//			// rho.setIdRegistroHidrocarburo(2L);
//			// rho.setIdUnidadSupervisada(3L);
//			// rho.setNumeroRegistroHidrocarburo("123545");
//			// rho.setIndex(1);
//			// listaRho.add(rho);
//		} else {
//			// otra actividadadadadadad EORTIZ
//			// l5751
//			EmpresaSupViewDTO empresa = new EmpresaSupViewDTO();
//			//TODO revisar
//			//empresa.setCodigoTipoEmpresa("JUR");
//			//empresa.setDescripcionTipoEmpresa("JURIDICA");
//			MaestroColumnaViewDTO tipoDocumentoIdentidad = new MaestroColumnaViewDTO();
//			tipoDocumentoIdentidad.setIdMaestroColumna(21L);
//			tipoDocumentoIdentidad.setCodigo("RUC");
//			tipoDocumentoIdentidad.setDescripcion("REGISTRO UNICO DE CONTRIBUYENTES");
//			empresa.setTipoDocumentoIdentidad(tipoDocumentoIdentidad);
//			empresa.setEstado("1");
////			empresa.setCiiuPrincipal("60230");
//			empresa.setNroIdentificacion("20275751619");
//			empresa.setRazonSocial("A & M TRANSPORTES S.R.L.");
//			empresa.setNombreComercial("-");
//			empresa.setTelefono("-");
//			empresa.setIndex(0);
//			//empresa.setCodigoTipoIdentificacion("RUC");			
//			//empresa.setDescripcionTipoIdentificacion("REGISTRO UNICO DE CONTRIBUYENTES");
//			//EmpresaSupervisadaDTO emp = new EmpresaSupervisadaDTO();
//			//emp.setActivo("SI");
//			//emp.setCiiuPrincipal("60230");
//			//emp.setNumeroIdentificacion("20275751619");//
//			//emp.setRazonSocial("A & M TRANSPORTES S.R.L.");//
//			//emp.setNombreComercial("-");
//			//emp.setTipoEmpresa(53L);
//			//emp.setTipoIdentificacion(21L);
//			//emp.setTelefono("-");
//			//empresa.setEmpresa(emp);
//			// empresa.setCodigoTipoEmpresa("01");
//			// empresa.setCodigoTipoIdentificacion("02");
//			//empresa.setIndex(0);
//			listaEmpresasSupervisadas.add(empresa);
//
//			// llenando data direcciones
//			DireccionEmpSupViewDTO direccion = new DireccionEmpSupViewDTO();
//			//DireccionEmpresaSupDTO direccionDTO = new DireccionEmpresaSupDTO();
//			direccion.setEstado("1");
//			direccion.setBlockChalet("");
//			direccion.setEtapa("");
//			
//			UbigeoViewDTO departamento = new UbigeoViewDTO();
//			departamento.setIdDepartamento("01");
//			departamento.setIdProvincia("03");
//			departamento.setIdDistrito("02");
//			departamento.setNombre("LIMA");
//			
//			direccion.setDepartamento(departamento);
//			
//			UbigeoViewDTO provincia = new UbigeoViewDTO();
//			provincia.setIdDepartamento("01");
//			provincia.setIdProvincia("03");
//			provincia.setIdDistrito("00");
//			provincia.setNombre("LIMA");
//			
//			direccion.setProvincia(provincia);
//			
//			UbigeoViewDTO distrito = new UbigeoViewDTO();
//			distrito.setIdDepartamento("01");
//			distrito.setIdProvincia("00");
//			distrito.setIdDistrito("00");
//			distrito.setNombre("LURIN");
//			
//			direccion.setDistrito(distrito);
//			
//			direccion.setIdDireccion(1L);
//			
//			direccion.setInterior("");
//			direccion.setLote("9-10");
//			direccion.setManzana("A");
//			direccion.setDescripcionVia("LOS CEDROS");
//			
//			direccion.setReferencia("2DA CALLE PASANDO PUENTE LURIN");
//			
//			MaestroColumnaViewDTO tipoDireccion = new MaestroColumnaViewDTO();
//			tipoDireccion.setIdMaestroColumna(5L);
//			tipoDireccion.setCodigo("02");
//			tipoDireccion.setDescripcion("LEGAL");			
//			direccion.setTipoDireccion(tipoDireccion);
//			
//			MaestroColumnaViewDTO tipoVia = new MaestroColumnaViewDTO();
//			tipoVia.setIdMaestroColumna(68L);
//			tipoVia.setCodigo("01");
//			tipoVia.setDescripcion("CALLE");
//			direccion.setTipoVia(tipoVia);
//			
//			direccion.setUrbanizacion("HUERTOS DE VILLENA");
//			
//			//direccionDTO.setActivo("SI");
//			//direccionDTO.setBlockChalet("");
//			//direccionDTO.setDescripcion("");
//			//direccionDTO.setEtapa("");
//			//direccionDTO.setIdDepartamento("01");
//			//direccionDTO.setIdDireccionEmpresaSup(1L);
//			//direccionDTO.setIdDistrito("02");
//			//direccionDTO.setIdProvincia("03");
//			//direccionDTO.setInterior("");
//			// direccionDTO.setKilometro(null);
//			//direccionDTO.setLote("9-10");
//			//direccionDTO.setManzana("A");
//			//direccionDTO.setNombreVia("LOS CEDROS");
//			// direccionDTO.setNumeroDepartamento("601");
//			// direccionDTO.setNumeroVia("2162");
//			//direccionDTO.setReferencia("2DA CALLE PASANDO PUENTE LURIN");
//			//direccionDTO.setTipoDireccion(5L);
//			//direccionDTO.setTipoVia(68L);
//			//direccionDTO.setUrbanizacion("HUERTOS DE VILLENA");
//			//direccion.setNombreDepartamento("LIMA");
//			//direccion.setNombreProvincia("LIMA");
//			//direccion.setNombreDistrito("LURIN");
//			//direccion.setCodigoTipoVia("01");
//			//direccion.setDescripcionTipoVia("CALLE");
//			//direccion.setCodigoTipoDireccion("02");
//			//direccion.setDescripcionTipoDireccion("LEGAL");
//			//direccion.setDireccion(direccionDTO);
//			listaDireccionesEmpresaSupervisada.add(direccion);
//
//			// listado representantes
//			EmpresaContactoViewDTO representante = new EmpresaContactoViewDTO();
//			representante.setEstado("1");
//			representante.setApellidoPaterno("ANTICONA");
//			representante.setApellidoMaterno("FLORES");
//			representante.setNombre("CARLOS ALBERTO");
//			representante.setCargo("GERENTE");
//			representante.setIdEmpresaSupervisada(1L);
//			representante.setIdEmpresaContacto(1L);
//			representante.setNumeroDocIdentidad("17815094");
//			
//			MaestroColumnaViewDTO tipoDocumentoIdentidadEmpCon = new MaestroColumnaViewDTO();
//			tipoDocumentoIdentidadEmpCon.setIdMaestroColumna(20L);
//			tipoDocumentoIdentidadEmpCon.setCodigo("DNI");
//			tipoDocumentoIdentidadEmpCon.setDescripcion("DOCUMENTO NACIONAL DE IDENTIDAD");			
//			representante.setTipoDocumentoIdentidad(tipoDocumentoIdentidadEmpCon);
//			
//			
//			
//			
//			
//			//RepresentanteLegalDTO representanteDTO = null;
//			//representanteDTO = new RepresentanteLegalDTO();
//			//representanteDTO.setActivo("SI");
//			//representanteDTO.setApellidoPaterno("ANTICONA");
//			//representanteDTO.setApellidoMaterno("FLORES");
//			//representanteDTO.setNombre("CARLOS ALBERTO");
//			//representanteDTO.setCargo("GERENTE");
//			// representanteDTO.setCorreo("rmedina@gmail.com");
//			//representanteDTO.setIdEmpresaSupervisada(1L);
//			//representanteDTO.setIdRepresentanteLegal(1L);
//			// representanteDTO.setNacionalidad("PERUANO");
//			//representanteDTO.setNumeroIdentificacion("17815094");
//			// representanteDTO.setTelefono("985 126 711");
//			//representanteDTO.setTipoIdentificacion(20L);
//			//representante.setRepresentante(representanteDTO);
//			//representante.setCodigoTipoIdentificacion("DNI");
//			//representante.setDescripcionTipoIdentificacion("DOCUMENTO NACIONAL DE IDENTIDAD");
//			representante.setIndex(0);
//			// representante.setNombreCompleto("nombre completo");
//			listaRepresentantesLegalesEmpresaSupervisada.add(representante);
//
//			representante = new EmpresaContactoViewDTO();
//			representante.setApellidoPaterno("ANTICONA");
//			representante.setApellidoMaterno("MORALES");
//			representante.setNombre("CARLOS ARTURO");
//			representante.setCargo("GERENTE GENERAL");
//			representante.setIdEmpresaSupervisada(1L);
//			representante.setIdEmpresaContacto(2L);
//			representante.setNumeroDocIdentidad("18010660");
//			
//			tipoDocumentoIdentidadEmpCon = new MaestroColumnaViewDTO();
//			tipoDocumentoIdentidadEmpCon.setIdMaestroColumna(20L);
//			tipoDocumentoIdentidadEmpCon.setCodigo("DNI");
//			tipoDocumentoIdentidadEmpCon.setDescripcion("DOCUMENTO NACIONAL DE IDENTIDAD");
//			representante.setTipoDocumentoIdentidad(tipoDocumentoIdentidadEmpCon);
//			representante.setIndex(1);
//			
//			//representanteDTO.setActivo("SI");
//			//representanteDTO.setApellidoPaterno("ANTICONA");
//			//representanteDTO.setApellidoMaterno("MORALES");
//			//representanteDTO.setNombre("CARLOS ARTURO");
//			//representanteDTO.setCargo("GERENTE GENERAL");
//			// representanteDTO.setCorreo("rmedina@gmail.com");
//			//representanteDTO.setIdEmpresaSupervisada(1L);
//			//representanteDTO.setIdRepresentanteLegal(2L);
//			// representanteDTO.setNacionalidad("PERUANO");
//			//representanteDTO.setNumeroIdentificacion("18010660");
//			// representanteDTO.setTelefono("985 126 711");
//			//representanteDTO.setTipoIdentificacion(20L);
//			//representante.setRepresentante(representanteDTO);
//			//representante.setCodigoTipoIdentificacion("DNI");
//			//representante.setDescripcionTipoIdentificacion("DOCUMENTO NACIONAL DE IDENTIDAD");
//			
//			// representante.setNombreCompleto("nombre completo");
//			listaRepresentantesLegalesEmpresaSupervisada.add(representante);
//
//			// el 060 no tiene direcciones de unidad
//			// lista direccion unidad supervisada
//			// DireccionUnidadSupDTOView direccionUS = new
//			// DireccionUnidadSupDTOView();
//
//			// llenando polizas
//			PolizaViewDTO poliza = new PolizaViewDTO();
//			poliza.setActivo("SI");
//			MaestroColumnaDTO aseguradora = new MaestroColumnaDTO();
//			aseguradora.setIdMaestroColumna(57L);
//			// aseguradora.setCodigo("57");
//			aseguradora.setDescripcion("RIMAC SEGUROS");
//			poliza.setAseguradora(aseguradora);
//			poliza.setFechaFin(new Date());
//			poliza.setFechaIncio(new Date());
//			poliza.setIdPoliza(1L);
//			poliza.setIdUnidadSupervisada(1L);
//			poliza.setIndex(0);
//			MaestroColumnaDTO moneda = new MaestroColumnaDTO();
//			moneda.setIdMaestroColumna(66L);
//			// moneda.setCodigo("66");
//			moneda.setDescripcion("NUEVOS SOLES");
//			poliza.setMoneda(moneda);
//			poliza.setTipoMoneda(moneda);
//			poliza.setMonto(new BigInteger("1000"));
//			poliza.setNroPoliza("124555");
//			poliza.setObservaciones("NINGUNA");
//			MaestroColumnaDTO tipoPoliza = new MaestroColumnaDTO();
//			// tipoPoliza.setCodigo("63");
//			tipoPoliza.setIdMaestroColumna(63L);
//			tipoPoliza.setDescripcion("PÓLIZA INTEGRAL DE SEGUROS");
//			// TODO poliza.setTipo(tipoPoliza);
//			poliza.setTipoPoliza(tipoPoliza);
//			poliza.setTipo(tipoPoliza);
//			poliza.setValorUit(new BigInteger("2"));
//			// poliza.setIndex(0);
//			listaPolizas.add(poliza);
//
//			// llenando expedientes
//			ExpedienteDTO expediente = new ExpedienteDTO();
//			expediente.setActivo("SI");
//			expediente.setFechaIngreso(new Date());
//			expediente.setIdExpediente(1L);
//			expediente.setIdUnidadSupervisada(2L);
//			expediente.setIndex(0);
//			expediente.setNumero("15632565");
//			MaestroColumnaDTO proceso = new MaestroColumnaDTO();
//			proceso.setIdMaestroColumna(72L);
//			proceso.setDescripcion("PROCESO 1");
//			expediente.setProceso(proceso);
//			listaExpedientes.add(expediente);
//
//			SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//			// listaCertificados
//			CertificadoConformidadDTO certificado = new CertificadoConformidadDTO();
//			try {
//				if (idUnidadSupervisada == 6L) {
//					certificado.setActivo("SI");
//					certificado.setCapacidadTotal(new BigDecimal(2000));
//					certificado.setCodigoCertificado("015-2014-LVST");
//					certificado.setDescripcion("");
//					certificado.setDniFirmante("09150558");
//					certificado.setFechaEmision(formatoDeFecha
//							.parse("15/04/2014"));
//					certificado.setFechaVencimiento(formatoDeFecha
//							.parse("15/04/2017"));
//					certificado.setIdCertificadoConformidad(1L);
//					certificado.setIdPlanta(1L);
//					certificado.setIdUnidadSupervisada(1L);
//					certificado.setIndex(0);
//					certificado
//							.setNombreFirmante("TATIANA MIRIAM ORTEGA PERALTA");
//					listaCertificados.add(certificado);
//				} else {
//					certificado.setActivo("SI");
//					certificado.setCapacidadTotal(new BigDecimal(2000));
//					certificado.setCodigoCertificado("124546");
//					certificado.setDescripcion("");
//					certificado.setDniFirmante("10057171");
//					certificado.setFechaEmision(new Date());
//					certificado.setFechaVencimiento(new Date());
//					certificado.setIdCertificadoConformidad(1L);
//					certificado.setIdPlanta(1L);
//					certificado.setIdUnidadSupervisada(1L);
//					certificado.setIndex(0);
//					certificado.setNombreFirmante("RIVAS LOZANO JUAN MARTIN");
//					listaCertificados.add(certificado);
//				}
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//
//			InformeTecnicoDTOview informe = new InformeTecnicoDTOview();
//			informe.setActivo("SI");
//			informe.setCapacidad(new BigInteger("1000"));
//			informe.setFechaInformeTecnico(new Date());
//			informe.setIdDetalleUnidadSupervisada(1L);
//			informe.setIdUnidadMedida(1L);
//			informe.setIdUnidadSupervisada(1L);
//			informe.setIndex(0);
//			informe.setNombreCortoUnidadMedida("KG");
//			informe.setNombreLargoUnidadMedida("KILOGRAMOS");
//			informe.setNumeroInformeTecnico("122544");
//			List<ProductoInformeTecnicoDTOView> listaProductosxActividad = new ArrayList<ProductoInformeTecnicoDTOView>();
//			ProductoInformeTecnicoDTOView producto = null;
//			producto = new ProductoInformeTecnicoDTOView();
//			producto.setIdProducto(new Long(1));
//			listaProductosxActividad.add(producto);
//			producto = new ProductoInformeTecnicoDTOView();
//			producto.setIdProducto(new Long(3));
//			listaProductosxActividad.add(producto);
//			informe.setProductosAsignados(listaProductosxActividad);
//			listaInformesTecnicos.add(informe);
//
//			// llenando rhos
//			RegistroHidrocarburoDTO rho = new RegistroHidrocarburoDTO();
//			rho.setActivo("SI");
//			rho.setFechaAprobacion(new Date());
//			rho.setFechaEmision(new Date());
//			rho.setFechaFinSuspencion(new Date());
//			rho.setFechaInicioSuspencion(new Date());
//			MaestroColumnaDTO estado = new MaestroColumnaDTO();
//			estado.setIdMaestroColumna(1L);
//			estado.setDescripcion("REGISTRO VIGENTE");
//			rho.setEstado(estado);
//			rho.setIdRegistroHidrocarburo(2L);
//			rho.setIdUnidadSupervisada(3L);
//			rho.setNumeroRegistroHidrocarburo("123545");
//			rho.setIndex(0);
//
//			SuspencionRegistroDTO suspension = new SuspencionRegistroDTO();
//			suspension.setFechaInicioSuspension(new Date());
//			suspension.setComentarioInicioSuspension("inicio");
//			suspension.setFechaFinSuspension(new Date());
//			suspension.setComentarioFinSuspension("fin");
//
//			rho.getSuspenciones().add(suspension);
//
//			listaRho.add(rho);
//
//			rho = new RegistroHidrocarburoDTO();
//			rho.setActivo("SI");
//			rho.setFechaAprobacion(new Date());
//			rho.setFechaEmision(new Date());
//			rho.setFechaFinSuspencion(new Date());
//			rho.setFechaInicioSuspencion(new Date());
//			estado = new MaestroColumnaDTO();
//			estado.setIdMaestroColumna(1L);
//			estado.setDescripcion("REGISTRO VIGENTE");
//			rho.setEstado(estado);
//			rho.setIdRegistroHidrocarburo(2L);
//			rho.setIdUnidadSupervisada(3L);
//			rho.setNumeroRegistroHidrocarburo("123545");
//			rho.setIndex(1);
//			listaRho.add(rho);
//
//		}
//
//		// llenado listas
//		resultado.put("listaEmpresasSupervisadas", listaEmpresasSupervisadas);
//		resultado.put("listaDireccionesEmpresaSupervisada",
//				listaDireccionesEmpresaSupervisada);
//		resultado.put("listaRepresentantesLegalesEmpresaSupervisada",
//				listaRepresentantesLegalesEmpresaSupervisada);
//		resultado.put("listaDireccionesUnidadSupervisada",
//				listaDireccionesUnidadSupervisada);
//		resultado.put("listaExpedientes", listaExpedientes);
//		resultado.put("listaPolizas", listaPolizas);
//		resultado.put("listaCertificados", listaCertificados);
//		resultado.put("listaInformesTecnicos", listaInformesTecnicos);
//		resultado.put("listaRho", listaRho);
//		resultado.put("listaPlacas", listaPlacas);
//
//		return resultado;
//	}

}
