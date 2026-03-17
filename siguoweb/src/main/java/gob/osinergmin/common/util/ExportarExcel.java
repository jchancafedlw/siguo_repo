package gob.osinergmin.common.util;

import gob.osinergmin.mdicommon.domain.dto.ExportarExcelDTO;
import gob.osinergmin.siguoweb.dto.ExportarExcelTanquesClDTO;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaAccesorioTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.ExportarIMLInspectoresDTO;
import gob.osinergmin.siguoweb.dto.ExportarInspeccionTanqueGnlDTO;
import gob.osinergmin.siguoweb.dto.ExportarPHEquiposDTO;
import gob.osinergmin.siguoweb.dto.ExportarPHInspectoresDTO;
import gob.osinergmin.siguoweb.dto.ExportarProgramaIMLDTO;
import gob.osinergmin.siguoweb.dto.ExportarPruebaGlpDTO;
import gob.osinergmin.siguoweb.dto.ExportarPruebaHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGncDTO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import org.apache.poi.hssf.util.CellReference;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;
import org.jfree.util.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

public class ExportarExcel {

    private static final Logger LOG = LoggerFactory.getLogger(ExportarExcel.class);

    private static final String AGENTE_SHEET = "AGENTE";
    private static final String TANQUE_CL_SHEET = "TANQUES CL";
    private static final String CILINDRO_GLP_SHEET = "CILINDROS GLP";
//    private static final String TANQUE_GLP_SHEET = "TANQUES GLP";
    private static final String CILINDRO_CL_SHEET = "CILINDROS CL";
    private static final String CILINDRO_GNV_SHEET = "CILINDROS GNV";
    private static final String CILINDRO_GNC_SHEET = "CILINDROS GNC";
    private static final String REPRUEBAS_CILINDRO_GNV_SHEET = "REPRUEBAS CILINDROS GNV";
    private static final String REPRUEBAS_CILINDRO_GNC_SHEET = "REPRUEBAS CILINDROS GNC";
    private static final String PRUEBAS_HERMETICIDAD_SHEET = "PH - PRUEBAS HERMETICIDAD";
    private static final String PH_INSPECTORES_SHEET = "PH - INSPECTORES";
    private static final String PH_EQUIPOS_SHEET = "PH - EQUIPOS";
    private static final String INSP_MANT_LIMPIEZA_SHEET = "INSP - MANNTO - LIMPIEZA";
    private static final String INSP_MANT_LIMPIEZA_INSPECTOR_SHEET = "I - M - L - INSPECTORES";
    private static final String PRUEBA_TANQUE_GLP_SHEET = "PRUEBA TANQUE GLP";
    private static final String INSPECCIONES_TANQUES_GNL_SHEET = "INSPEC. TANQUES GNL";
    private static final String FICHA_TECNICA_TANQUE_GLP_SHEET = "FICHA TÉCNICA DE TANQUES DE GLP";
    private static final String FICHA_TECNICA_ACCESORIO_TANQUE_GLP_SHEET = "ACCESORIOS";

    private static final String HEADING_CODIGO_OSINERGMIN = "C\u00d3DIGO OSINERGMIN";
    private static final String HEADING_REGISTRO_HIDRO = "REGISTRO DE HIDROCARBURO";
    private static final String HEADING_AGENTE_ACTIVIDAD = "AGENTE Y/0 ACTIVIDAD";
    private static final String HEADING_TANQUE_NRO = "TANQUE NRO";
    private static final String HEADING_NRO_SERIE = "NRO SERIE";
    private static final String HEADING_RUC = "R.U.C.";
    private static final String HEADING_RAZON_SOCIAL = "RAZ\u00d3N SOCIAL";
    private static final String HEADING_DIRECCION_OPERATIVA = "DIRECCI\u00d3N OPERATIVA";
    private static final String HEADING_DEPARTAMENTO = "DEPARTAMENTO";
    private static final String HEADING_PROVINCIA = "PROVINCIA";
    private static final String HEADING_DISTRITO = "DISTRITO";
    private static final String HEADING_ESTADO_RH= "ESTADO DE RH";
    private static final String HEADING_EMPRESA_BANDERA_RUC = "EMPRESA BANDERA - RUC";
    private static final String HEADING_EMPRESA_BANDERA_RAZON_SOCIAL = "EMPRESA BANDERA - RAZON SOCIAL";
    private static final String HEADING_REPRESENT_LEGAL = "REPRESENTANTE LEGAL";
    private static final String HEADING_DOC_REPRESENT_LEGAL = "DOCUMENTO DE REPRESENTANTE LEGAL";
    private static final String HEADING_TELF_REPRESENT_LEGAL = "TELEFONO DE REPRESENTANTE LEGAL";
    private static final String HEADING_MES_FAB = "MES DE FABRICACI\u00d3N";
    private static final String HEADING_ANIO_FAB = "A\u00d1O DE FABRICACI\u00d3N";
    private static final String HEADING_NOMBRE_FAB = "NOMBRE DEL FABRICANTE";
    private static final String HEADING_TIPO_INSTALACION = "TIPO DE INSTALACI\u00d3N";
    private static final String HEADING_CAPACIDAD_TOTAL = "CAPACIDAD TOTAL";
    private static final String HEADING_CANT_COMPARTIMIENTOS = "CANTIDAD COMPARTIMIENTOS";
    private static final String HEADING_PRODUCTO = "PRODUCTO";
    private static final String HEADING_MATERIAL = "MATERIAL";
    private static final String HEADING_FECHA_ULTIMA_PRUEB_HERMETICIDAD = "FECHA DE ULTIMA PRUEBA DE HERMETICIDAD";
    private static final String HEADING_FECHA_PROX_PRUEB_HERMETICIDAD = "FECHA DE PROXIMA PRUEBA DE HERMETICIDAD";
    private static final String HEADING_ESTADO = "ESTADO";
    private static final String HEADING_RACK_NRO = "RACK NRO";
    private static final String HEADING_TIPO_CILINDRO = "TIPO DE CILINDRO";
    private static final String HEADING_CANT_CILINDRO = "CANTIDAD DE CILINDROS";
    private static final String HEADING_FECHA_INSTALACION = "FECHA DE INSTALACION";
    private static final String HEADING_CAPACIDAD = "CAPACIDAD";
    private static final String HEADING_TIPO_TANQUE = "TIPO DE TANQUE";
    private static final String HEADING_TIPO_ACERO = "TIPO DE ACERO";
    private static final String HEADING_NORMA_DISENIO = "NORMA DE DISE\u00d1O/FABRICACI\u00d3N";
    private static final String HEADING_PORC_RADIOGRAFIADO = "% DE RADIOGRAFIADO";
    private static final String HEADING_PRESION_PRUEB_HIDROST = "PRESION DE PRUEBA HIDROST\u00c1TICA (PSI)";
    private static final String HEADING_MAX_PRESION_TRABAJO_ADMISIBLE = "MAX. PRESI\u00d3N DE TRABAJO ADMISIBLE (PSI)";
    private static final String HEADING_FECHA_CERTIFICACION = "FECHA DE CERTIFICACI\u00d3N";
    private static final String HEADING_CERTIFICADOR = "CERTIFICADO POR:";
    private static final String HEADING_NOMBRE_CERTIFICADOR = "NOMBRE CERTIFICADOR";
    private static final String HEADING_NRO_CERTIFICADO = "NRO DE CERTIFICADO";
    private static final String HEADING_NRO_CILINDRO = "NRO DE CILINDRO";
    private static final String HEADING_CAPACIDAD_CILINDRO = "CAPACIDAD DEL CILINDRO";
    private static final String HEADING_NRO_MODULO = "NRO MODULO";
    private static final String HEADING_MES_CERT_FAB = "MES DE CERTIFICACI\u00d3N DE FABRICACI\u00d3N";
    private static final String HEADING_ANIO_CERT_FAB = "A\u00d1O DE CERTIFICACI\u00d3N DE FABRICACI\u00d3N";
    private static final String HEADING_PAIS_FAB = "PAIS O PROCEDENCIA DE FABRICACI\u00d3N";
    private static final String HEADING_CAPACIDAD_CILINDRO_LTS = "CAPACIDAD DEL CILINDRO (LTS)";
    private static final String HEADING_EMPRESA_CERTIF = "EMPRESA CERTIFICADORA";
    private static final String HEADING_EMPRESA_CERTIF_REPRUEBA = "EMPRESA CERTIFICADORA DE LA REPRUEBA";
    private static final String HEADING_FECHA_REPRUEBA = "FECHA DE REPRUEBA";
    private static final String HEADING_PRESION_REPRUEBA = "PRESION DE REPRUEBA";
    private static final String HEADING_RESULTADO_REPRUEBA = "RESULTADO DE REPRUEBA";
    private static final String HEADING_FECHA_ULT_REPRUEBA = "FECHA DE ULTIMA REPRUEBA";
    private static final String HEADING_FECHA_PROX_REPRUEBA = "FECHA DE PROX. REPRUEBA";
    private static final String HEADING_NRO_REPRUEBA = "NRO DE REPRUEBA";
    private static final String HEADING_CENTRO_REVISION_CILINDROS = "CENTRO DE REVISI\u00d3N PERIODICA DE CILINDROS";
    private static final String HEADING_FECHA_CERTIFICADO = "FECHA DE EMISI\u00d3N DE CERTFICADO"; 
    private static final String HEADING_INSPECTOR = "INSPECTOR";
    private static final String HEADING_NRO_COMPARTIMIENTOS = "NRO DE COMPARTIMIENTOS";
    private static final String HEADING_CAPACIDAD_COMPARTIMIENTO = "CAPACIDAD DE COMPARTIMIENTO";
    private static final String HEADING_FECHA_ULT_INSP_INTERNA = "FECHA ULTIMA INSPECCI\u00d3N INTERNA";
    private static final String HEADING_INSPECCION_INTERNA = "INSPECCI\u00d3N INTERNA REALIZADA";
    private static final String HEADING_FECHA_ULT_INSP_EXTERNA = "FECHA ULTIMA INSPECCION EXTERNA";
    private static final String HEADING_INSPECCION_EXTERNA = "INSPECCI\u00d3N EXTERNA REALIZADA";
    private static final String HEADING_FECHA_REGISTRO = "FECHA DE REGISTRO";
    private static final String HEADING_FECHA_SOLICITUD = "FECHA SOLICITUD";
    private static final String HEADING_FECHA_PROGRAMADA = "FECHA PROGRAMADA";
    private static final String HEADING_FECHA_INICIO = "FECHA INICIO";
    private static final String HEADING_HORA_INICIO = "HORA INICIO";
    private static final String HEADING_FECHA_FIN = "FECHA FIN";
    private static final String HEADING_HORA_FIN = "HORA FIN";
    private static final String HEADING_FIN_REGISTRO = "FIN DE REGISTRO DE RESULTADOS";
    private static final String HEADING_NRO_COMPARTIMIENTO = "NRO COMPARTIMIENTO";


    private static final String HEADING_RESULTADO = "RESULTADO";
    private static final String HEADING_RESULTADO_COMPARTIMIENTO = "RESULTADO DE COMPARTIMIENTO";
    private static final String HEADING_RESULTADO_TUBERIA = "RESULTADO DE TUBER\u00cdA";
    private static final String HEADING_NUMERO_CERTIFICADO = "N\u00daMERO DE CERTIFICADO";
    private static final String HEADING_NUMERO_INFORME = "N\u00daMERO DE INFORME";
    private static final String HEADING_SUSPENDE_SCOP = "SUSPENDE SCOP";
    private static final String HEADING_CANTIDAD_REPROGRAMACIONES = "CANTIDAD DE REPROGRAMACIONES";
    private static final String HEADING_ORGANISMO_INSPECCION = "ORGANISMO DE INSPECCI\u00d3N";
    private static final String HEADING_NUMERO_SOLICITUD = "N\u00daMERO DE SOLICITUD";
    private static final String HEADING_NRO_IDENT_INSPECTOR = "N\u00daMERO DE INDENTIDAD INSPECTOR";
    private static final String HEADING_NOMBRE_INSPECTOR = "NOMBRE DE INSPECTOR";
    private static final String HEADING_TIPO_EQUIPO = "TIPO DE EQUIPO";
    private static final String HEADING_EQUIPO = "EQUIPO";
    private static final String HEADING_COMPONENTE_USO_STE = "COMPONENTE DE USO EN STE";
    private static final String HEADING_TIPO_ACCION = "TIPO DE ACCI\u00d3N";
    private static final String HEADING_NRO_ACCION = "N\u00daMERO DE ACCI\u00d3N";
    private static final String HEADING_REALIZADO_POR = "REALIZADO POR";
    private static final String HEADING_FECHA_EMISION_CERTIFICADO = "FECHA EMISI\u00d3N DE CERTIFICADO";
    private static final String HEADING_ESTADO_SOLICITUD = "ESTADO SOLICITUD";

    private static final String HEADING_TANQUE_GNL = "TANQUE DE GNL";
    private static final String HEADING_TIPO_INSPECCION = "TIPO DE INSPECCI\u00d3N";
    private static final String HEADING_REALIZADO_A = "REALIZADO A";
    private static final String HEADING_FECHA_INSPECCION = "FECHA DE INSPECCI\u00d3N";
    private static final String HEADING_FECHA_MAX_PROX_CONTROL = "FECHA M\u00c1XIMA DEL PROX. CONTROL";
    private static final String HEADING_OBSERVACIONES = "OBSERVACIONES";
    private static final String HEADING_INSPECCION_REALIZADA_POR = "INSPECCI\u00d3N REALIZADA POR";
    
    
    private static final String HEADING_NUMERO_SERIE = "N\u00FAMERO DE SERIE";
    private static final String HEADING_NOMBRE_UNIDAD = "NOMBRE DE UNIDAD";
    private static final String HEADING_NUMERO_REGISTRO_HIDROCARBURO = "N\u00DAMERO DE REGISTRO HIDROCARBURO";
    private static final String HEADING_ANIO_FABRICACION = "A\u00D1O DE FABRICACI\u00D3N";
    private static final String HEADING_NOMBRE_FABRICANTE = "NOMBRE DEL FABRICANTE";
    private static final String HEADING_MES_FABRICACION = "MES DE FABRICACI\u00D3N";
    private static final String HEADING_CAPACIDAD_TANQUE = "CAPACIDAD TANQUE";
    private static final String HEADING_NUMERO_TANQUE = "N\u00DAMERO DE TANQUE";
    private static final String HEADING_NUMERO_COPARTIMIENTO = "N\u00DAMERO DE COPARTIMIENTO";
    private static final String HEADING_F_PROX_PRUEB_HERMETICIDAD = "FECHA PR\u00D3XIMA PRUEBA HERMETICIDAD";
    private static final String HEADING_DIRECCION_COMPLETA = "DIRECCI\u00D3N COMPLETA";
    private static final String HEADING_ESTADO_TANQUE = "ESTADO TANQUE";

    private static final String HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_FABRICACION = "FABRICACI\u00d3N";
    private static final String HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_CUERPO = "CUERPO";
    private static final String HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_CABEZALES = "CABEZALES";
    private static final String HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_CERTIFICADO_CONFORMIDAD = "CERTIFICADO DE CONFORMIDAD";
    private static final String HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_REPORTE_DATOS = "REPORTE DE DATOS U-1 \u00d3 U-1A";
    private static final String HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_CERTIFICADO_INSPECCION = "CERTIFICADO DE INSPECCI\u00d3N";

    private static final String HEADING_FICHA_TECNICA_TANQUE_CODIGO_OSINERGMIN = "C\u00f3digo Osinergmin";
    private static final String HEADING_FICHA_TECNICA_TANQUE_REGISTRO_HIDROCARBURO = "Registro de Hidrocarburo";
    private static final String HEADING_FICHA_TECNICA_TANQUE_ESTADO_R_H_O = "Estado de R.H.O";
    private static final String HEADING_FICHA_TECNICA_TANQUE_RAZON_SOCIAL = "Raz\u00f3n Social";
    private static final String HEADING_FICHA_TECNICA_TANQUE_AGENTE_ACTIVIDAD = "Agente y/o Actividad";
    private static final String HEADING_FICHA_TECNICA_TANQUE_NUMERO_TANQUE = "N\u00b0 de Tanque";
    private static final String HEADING_FICHA_TECNICA_TANQUE_NUMERO_SERIE = "N\u00b0 de Serie";
    private static final String HEADING_FICHA_TECNICA_TANQUE_ESTADO_TANQUE = "Estado";
    private static final String HEADING_FICHA_TECNICA_TANQUE_MES_FABRICACION = "Mes de Fabricaci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_ANIO_FABRICACION = "A\u00f1o de Fabricaci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_NOMBRE_FABRICANTE = "Nombre de Fabricante";
    private static final String HEADING_FICHA_TECNICA_TANQUE_FECHA_INSTALACION = "Fecha de Instalaci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_CUENTA_SISTEMA = "\u00bfCuenta con Sistema Redundante Previsto para Reducci\u00f3n de Distancia de Seguridad?";
    private static final String HEADING_FICHA_TECNICA_TANQUE_FORMA_MONTAJE = "Forma de Montaje";
    private static final String HEADING_FICHA_TECNICA_TANQUE_PROPIETARIO_TANQUE = "Propietario del Tanque";
    private static final String HEADING_FICHA_TECNICA_TANQUE_CODIGO_ASME = "C\u00f3digo ASME Secci\u00f3n VIII Divisi\u00f3n 1 - Edici\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_CAPACIDAD_TANQUE = "Capacidad del Tanque (GL)";
    private static final String HEADING_FICHA_TECNICA_TANQUE_TIPO_TANQUE = "Tipo de Tanque";
    private static final String HEADING_FICHA_TECNICA_TANQUE_MAWP = "MAWP (M\u00e1xima Presi\u00f3n de Trabajo Admisible)(PSI)";
    private static final String HEADING_FICHA_TECNICA_TANQUE_PRESION_PRUEBA = "Presi\u00f3n de Prueba Hidrost\u00e1tica (PSI)";
    private static final String HEADING_FICHA_TECNICA_TANQUE_MATERIAL_CUERO = "Material";
    private static final String HEADING_FICHA_TECNICA_TANQUE_ESPESOR_NOMINAL = "Espesor Nominal (mm)";
    private static final String HEADING_FICHA_TECNICA_TANQUE_LONGITUD_TOTAL = "Longitud Total (m)";
    private static final String HEADING_FICHA_TECNICA_TANQUE_DIAMETRO_INTERIOR = "Di\u00e1metro Interior (m)";
    private static final String HEADING_FICHA_TECNICA_TANQUE_MATERIAL_CABEZALES = "Material";
    private static final String HEADING_FICHA_TECNICA_TANQUE_ESPESOR_CABEZALES = "Espesor M\u00ednimo (mm)";
    private static final String HEADING_FICHA_TECNICA_TANQUE_NUMERO_CERTIFICADO = "N\u00famero de Certificado";
    private static final String HEADING_FICHA_TECNICA_TANQUE_ORGANISMO_CERTIFICADO = "Organismo de Certificaci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_FECHA_CERTIFICADO = "Fecha de Certificaci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_NUMERO_CERTIFICADO_AUTORIZACION = "N\u00b0 del Certificado de Autorizaci\u00f3n del Fabricante";
    private static final String HEADING_FICHA_TECNICA_TANQUE_AGENCIA_AUTORIZADA = "Agencia Autorizada de la National Board";
    private static final String HEADING_FICHA_TECNICA_TANQUE_INSPECTOR_AUTORIZADO = "Inspector Autorizado";
    private static final String HEADING_FICHA_TECNICA_TANQUE_FECHA_INSPECCION = "Fecha de Inspecci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_NRO_CERTIFICADO = "N\u00b0 de Certificado";
    private static final String HEADING_FICHA_TECNICA_TANQUE_ORGANISMO_INSPECCION = "Organismo de Inspecci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_CODIGO_INSPECCION = "C\u00f3digo de Inspecci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_FECHA_CERTIFICACION = "Fecha de Certificaci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_VIDA_REMANTENTE = "Vida Remanente del Recipiente (A\u00f1os)";
    private static final String HEADING_FICHA_TECNICA_TANQUE_FECHA_PROXIMA_INSPECCION_EXTERNA = "Fecha Pr\u00f3xima Inspecci\u00f3n Externa";
    private static final String HEADING_FICHA_TECNICA_TANQUE_FECHA_PROXIMA_INSPECCION_INTERNA = "Fecha Pr\u00f3xima Inspecci\u00f3n Interna";
    private static final String HEADING_FICHA_TECNICA_TANQUE_INFORMACION_ENVIADA = "Informaci\u00f3n Enviada (SI / NO)";
    
    private static final String HEADING_FICHA_TECNICA_TANQUE_SERVICIO = "Servicio";
    private static final String HEADING_FICHA_TECNICA_TANQUE_ACCESORIO = "Accesorio";
    private static final String HEADING_FICHA_TECNICA_TANQUE_MARCA = "Marca";
    private static final String HEADING_FICHA_TECNICA_TANQUE_MODELO = "Modelo";
    private static final String HEADING_MES_ANIO_FABRICACION = "Mes - A\u00f1o de Fabricaci\u00f3n";
    private static final String HEADING_FICHA_TECNICA_TANQUE_ARCHIVO_ADJUNTO = "Archivo Adjunto (SI/NO)";
    
    private static final String TITLE_ROW_LISTADO_AGENTE = "LISTADO DE AGENTES Y/O INSTALACIONES";
    private static final String TITLE_ROW_FECHA_REPORTE = "Fecha de reporte:";
    private static final String FILE_NAME = "ReporteUO";
    private static final String FILE_NAME_EXTENSION = ".xlsx";
    private DateFormat dateFormat1 = new SimpleDateFormat("ddMMyyyyHHmm");
    private DateFormat dateFormat2 = new SimpleDateFormat("dd/MM/yyyy");
    private Date date = new Date();
    private String dateTimeFmt = dateFormat1.format(date);
    private String dateFmt = dateFormat2.format(date);

    private static  final String[] agenteHeaders = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_RUC,
            HEADING_RAZON_SOCIAL,
            HEADING_DIRECCION_OPERATIVA,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_ESTADO_RH,
            HEADING_EMPRESA_BANDERA_RUC,
            HEADING_EMPRESA_BANDERA_RAZON_SOCIAL,
            HEADING_REPRESENT_LEGAL,
            HEADING_DOC_REPRESENT_LEGAL,
            HEADING_TELF_REPRESENT_LEGAL
    };
    
    private static final String[] repruebaCilindroGNV = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_NRO_REPRUEBA,
            HEADING_NRO_MODULO,
            HEADING_NRO_SERIE,
            HEADING_FECHA_REPRUEBA,
            HEADING_CENTRO_REVISION_CILINDROS,
            HEADING_RESULTADO_REPRUEBA,
            HEADING_NRO_CERTIFICADO,
            HEADING_FECHA_CERTIFICADO,
            HEADING_INSPECTOR,
            HEADING_FECHA_PROX_REPRUEBA
    }; 
    private static final String[] repruebaCilindroGNC = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_NRO_REPRUEBA,
            HEADING_NRO_MODULO,
            HEADING_NRO_SERIE,
            HEADING_FECHA_REPRUEBA,
            HEADING_CENTRO_REVISION_CILINDROS,
            HEADING_RESULTADO_REPRUEBA,
            HEADING_NRO_CERTIFICADO,
            HEADING_FECHA_CERTIFICADO,
            HEADING_INSPECTOR,
            HEADING_FECHA_PROX_REPRUEBA
    }; 

    private static final String[] tanqueClHeaders = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_DIRECCION_OPERATIVA,
            HEADING_TANQUE_NRO,
            HEADING_NRO_SERIE,
            HEADING_MES_FAB,
            HEADING_ANIO_FAB,
            HEADING_NOMBRE_FAB,
            HEADING_TIPO_INSTALACION,
            HEADING_MATERIAL,
            HEADING_CAPACIDAD_TOTAL,
            HEADING_NRO_COMPARTIMIENTOS,
            HEADING_PRODUCTO,
            HEADING_CAPACIDAD_COMPARTIMIENTO,
            HEADING_FECHA_ULTIMA_PRUEB_HERMETICIDAD,
            HEADING_FECHA_PROX_PRUEB_HERMETICIDAD,
            HEADING_ESTADO
    };

    private static final String[] cilindroGlpHeaders = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_RACK_NRO,
            HEADING_TIPO_CILINDRO,
            HEADING_CANT_CILINDRO,
            HEADING_CAPACIDAD_TOTAL
    };

    private static final String[] tanqueGlpHeaders = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_DIRECCION_OPERATIVA,
            HEADING_TANQUE_NRO,
            HEADING_NRO_SERIE,
            HEADING_MES_FAB,
            HEADING_ANIO_FAB,
            HEADING_NOMBRE_FAB,
            HEADING_FECHA_INSTALACION,
            HEADING_CAPACIDAD,
            HEADING_TIPO_TANQUE,
            HEADING_TIPO_ACERO,
            HEADING_TIPO_INSTALACION,
            HEADING_NORMA_DISENIO,
            HEADING_PORC_RADIOGRAFIADO,
            HEADING_PRESION_PRUEB_HIDROST,
            HEADING_MAX_PRESION_TRABAJO_ADMISIBLE,
            HEADING_FECHA_CERTIFICACION,
            HEADING_CERTIFICADOR,
            HEADING_NOMBRE_CERTIFICADOR,
            HEADING_NRO_CERTIFICADO,
            HEADING_ESTADO,
            HEADING_FECHA_ULT_INSP_INTERNA,
            HEADING_INSPECCION_INTERNA,
            HEADING_FECHA_ULT_INSP_EXTERNA,
            HEADING_INSPECCION_EXTERNA
    };
    
    private static final String[] tanquesClHeader = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_NUMERO_SOLICITUD,
            HEADING_TANQUE_NRO,
            HEADING_NRO_SERIE,
            HEADING_PRODUCTO,
            HEADING_CAPACIDAD_COMPARTIMIENTO,
            HEADING_FECHA_REGISTRO,
            HEADING_FECHA_SOLICITUD,
            HEADING_FECHA_PROGRAMADA,
            HEADING_FECHA_INICIO,
            HEADING_HORA_INICIO,
            HEADING_FECHA_FIN,
            HEADING_HORA_FIN,
            HEADING_RESULTADO,
            HEADING_RESULTADO_COMPARTIMIENTO,
            HEADING_RESULTADO_TUBERIA,
            HEADING_NUMERO_CERTIFICADO,
            HEADING_NUMERO_INFORME,
            HEADING_SUSPENDE_SCOP,
            HEADING_CANTIDAD_REPROGRAMACIONES,
            HEADING_ORGANISMO_INSPECCION,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_DIRECCION_OPERATIVA            
    };
    
    private static final String[] InspMantLimpTanqueCLHeader = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_TANQUE_NRO,
            HEADING_PRODUCTO,
            HEADING_CAPACIDAD_COMPARTIMIENTO,
            HEADING_TIPO_ACCION,
            HEADING_NRO_ACCION,
            HEADING_FECHA_REGISTRO,
            HEADING_FECHA_PROGRAMADA,
            HEADING_CANTIDAD_REPROGRAMACIONES,
            HEADING_FECHA_INICIO,
            HEADING_HORA_INICIO,
            HEADING_FECHA_FIN,
            HEADING_HORA_FIN,
            HEADING_RESULTADO,
            HEADING_REALIZADO_POR,
            HEADING_RUC,
            HEADING_RAZON_SOCIAL
    };
    
    private static final String[] TanqueCLHeader = {
    	    HEADING_NUMERO_SERIE,
    	    HEADING_CODIGO_OSINERGMIN,
    	    HEADING_NOMBRE_UNIDAD,
    	    HEADING_RAZON_SOCIAL,
    	    HEADING_NUMERO_REGISTRO_HIDROCARBURO,
    	    HEADING_ANIO_FABRICACION,
    	    HEADING_NOMBRE_FABRICANTE,
    	    HEADING_MES_FABRICACION,
    	    HEADING_TIPO_INSTALACION,
    	    HEADING_MATERIAL,
    	    HEADING_CAPACIDAD_TANQUE,
    	    HEADING_NUMERO_TANQUE,
    	    HEADING_NUMERO_COPARTIMIENTO,
    	    HEADING_CAPACIDAD_COMPARTIMIENTO,
    	    HEADING_F_PROX_PRUEB_HERMETICIDAD,
    	    HEADING_DIRECCION_COMPLETA,
    	    HEADING_DEPARTAMENTO,
    	    HEADING_PROVINCIA,
    	    HEADING_DISTRITO,
    	    HEADING_ESTADO_TANQUE
    	};

    private static final String[] fichaTecnicaTanqueGlpHeader = {
    	    HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_FABRICACION,
    	    HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_CUERPO,
    	    HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_CABEZALES,
    	    HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_CERTIFICADO_CONFORMIDAD,
    	    HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_REPORTE_DATOS,
    	    HEADING_FICHA_TENICA_TANQUE_PRINCIPAL_CERTIFICADO_INSPECCION
    };
    
    private static final String[] fichaTecnicaTanqueGlpSubHeader = {
    		HEADING_FICHA_TECNICA_TANQUE_CODIGO_OSINERGMIN,
    		HEADING_FICHA_TECNICA_TANQUE_REGISTRO_HIDROCARBURO,
    		HEADING_FICHA_TECNICA_TANQUE_ESTADO_R_H_O,
    		HEADING_FICHA_TECNICA_TANQUE_RAZON_SOCIAL,
    		HEADING_FICHA_TECNICA_TANQUE_AGENTE_ACTIVIDAD,
    		HEADING_FICHA_TECNICA_TANQUE_NUMERO_TANQUE,
    		HEADING_FICHA_TECNICA_TANQUE_NUMERO_SERIE,
    		HEADING_FICHA_TECNICA_TANQUE_ESTADO_TANQUE,
    		HEADING_FICHA_TECNICA_TANQUE_MES_FABRICACION,
    		HEADING_FICHA_TECNICA_TANQUE_ANIO_FABRICACION,
    		HEADING_FICHA_TECNICA_TANQUE_NOMBRE_FABRICANTE,
    		HEADING_FICHA_TECNICA_TANQUE_FECHA_INSTALACION,
    		HEADING_FICHA_TECNICA_TANQUE_CUENTA_SISTEMA,
    		HEADING_FICHA_TECNICA_TANQUE_FORMA_MONTAJE,
    		HEADING_FICHA_TECNICA_TANQUE_PROPIETARIO_TANQUE,
    		HEADING_FICHA_TECNICA_TANQUE_CODIGO_ASME,
    		HEADING_FICHA_TECNICA_TANQUE_CAPACIDAD_TANQUE,
    		HEADING_FICHA_TECNICA_TANQUE_TIPO_TANQUE,
    		HEADING_FICHA_TECNICA_TANQUE_MAWP,
    		HEADING_FICHA_TECNICA_TANQUE_PRESION_PRUEBA,
    		HEADING_FICHA_TECNICA_TANQUE_MATERIAL_CUERO,
    		HEADING_FICHA_TECNICA_TANQUE_ESPESOR_NOMINAL,
    		HEADING_FICHA_TECNICA_TANQUE_LONGITUD_TOTAL,
    		HEADING_FICHA_TECNICA_TANQUE_DIAMETRO_INTERIOR,
    		HEADING_FICHA_TECNICA_TANQUE_MATERIAL_CABEZALES,
    		HEADING_FICHA_TECNICA_TANQUE_ESPESOR_CABEZALES,
    		HEADING_FICHA_TECNICA_TANQUE_NUMERO_CERTIFICADO,
    		HEADING_FICHA_TECNICA_TANQUE_ORGANISMO_CERTIFICADO,
    		HEADING_FICHA_TECNICA_TANQUE_FECHA_CERTIFICADO,
    		HEADING_FICHA_TECNICA_TANQUE_NUMERO_CERTIFICADO_AUTORIZACION,
    		HEADING_FICHA_TECNICA_TANQUE_AGENCIA_AUTORIZADA,
    		HEADING_FICHA_TECNICA_TANQUE_INSPECTOR_AUTORIZADO,
    		HEADING_FICHA_TECNICA_TANQUE_FECHA_INSPECCION,
    		HEADING_FICHA_TECNICA_TANQUE_NRO_CERTIFICADO,
    		HEADING_FICHA_TECNICA_TANQUE_ORGANISMO_INSPECCION,
    		HEADING_FICHA_TECNICA_TANQUE_CODIGO_INSPECCION,
    		HEADING_FICHA_TECNICA_TANQUE_FECHA_CERTIFICACION,
    		HEADING_FICHA_TECNICA_TANQUE_VIDA_REMANTENTE,
    		HEADING_FICHA_TECNICA_TANQUE_FECHA_PROXIMA_INSPECCION_EXTERNA,
    		HEADING_FICHA_TECNICA_TANQUE_FECHA_PROXIMA_INSPECCION_INTERNA,
    		HEADING_FICHA_TECNICA_TANQUE_INFORMACION_ENVIADA
    };
    
    private static final String[] fichaTecnicaAccesorioTanqueGlpSubHeader = {
    		HEADING_FICHA_TECNICA_TANQUE_CODIGO_OSINERGMIN,
    		HEADING_FICHA_TECNICA_TANQUE_REGISTRO_HIDROCARBURO,
    		HEADING_FICHA_TECNICA_TANQUE_ESTADO_R_H_O,
    		HEADING_FICHA_TECNICA_TANQUE_RAZON_SOCIAL,
    		HEADING_FICHA_TECNICA_TANQUE_AGENTE_ACTIVIDAD,
    		HEADING_FICHA_TECNICA_TANQUE_NUMERO_TANQUE,
    	    HEADING_FICHA_TECNICA_TANQUE_SERVICIO,
    	    HEADING_FICHA_TECNICA_TANQUE_ACCESORIO,
    	    HEADING_FICHA_TECNICA_TANQUE_MARCA,
    	    HEADING_FICHA_TECNICA_TANQUE_MODELO,
    	    HEADING_MES_ANIO_FABRICACION,
    	    HEADING_FICHA_TECNICA_TANQUE_ARCHIVO_ADJUNTO,
    		HEADING_FICHA_TECNICA_TANQUE_INFORMACION_ENVIADA
    };
    
    private static final String[] InspMantLimpInspectoresHeader = {
    		HEADING_TIPO_ACCION,
            HEADING_NRO_ACCION,
            HEADING_ESTADO,
            HEADING_FECHA_INICIO,
            HEADING_HORA_INICIO,
            HEADING_FECHA_FIN,
            HEADING_HORA_FIN,
            HEADING_REALIZADO_POR,
            HEADING_RUC,
            HEADING_RAZON_SOCIAL,
            HEADING_NRO_IDENT_INSPECTOR,
            HEADING_NOMBRE_INSPECTOR            
    };
    
    private static final String[] PHInspectoresHEADER = {
            HEADING_NUMERO_SOLICITUD,
            HEADING_ESTADO,
            HEADING_FECHA_INICIO,
            HEADING_HORA_INICIO,
            HEADING_FECHA_FIN,
            HEADING_HORA_FIN,
            HEADING_CODIGO_OSINERGMIN,
            HEADING_RAZON_SOCIAL,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_ORGANISMO_INSPECCION,
            HEADING_NRO_IDENT_INSPECTOR,
            HEADING_NOMBRE_INSPECTOR           
    };
    
    private static final String[] PHEquiposHEADER = {
            HEADING_NUMERO_SOLICITUD,
            HEADING_ESTADO,
            HEADING_FECHA_INICIO,
            HEADING_HORA_INICIO,
            HEADING_FECHA_FIN,
            HEADING_HORA_FIN,
            HEADING_CODIGO_OSINERGMIN,
            HEADING_RAZON_SOCIAL,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_ORGANISMO_INSPECCION,
            HEADING_TIPO_EQUIPO,
            HEADING_EQUIPO,
            HEADING_COMPONENTE_USO_STE
    };

    private static final String[] cilindroClHeaders =  {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_NRO_CILINDRO,
            HEADING_CAPACIDAD_CILINDRO,
            HEADING_PRODUCTO,
            HEADING_ESTADO
    };

    private static final String[] cilindroGnvHeaders = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_DIRECCION_OPERATIVA,
            HEADING_NRO_CILINDRO,
            HEADING_NRO_MODULO,
            HEADING_NRO_SERIE,
            HEADING_FECHA_INSTALACION,
            HEADING_MES_CERT_FAB,
            HEADING_ANIO_CERT_FAB,
            HEADING_PAIS_FAB,
            HEADING_TIPO_CILINDRO,
            HEADING_CAPACIDAD_CILINDRO_LTS,
            HEADING_EMPRESA_CERTIF,
            HEADING_NORMA_DISENIO,
            HEADING_EMPRESA_CERTIF_REPRUEBA,
            HEADING_FECHA_REPRUEBA,
            HEADING_PRESION_REPRUEBA,
            HEADING_RESULTADO_REPRUEBA,
            HEADING_FECHA_ULT_REPRUEBA,            
            HEADING_FECHA_PROX_REPRUEBA,
            HEADING_ESTADO
    };
    
    private static final String[] cilindroGncHeaders = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_DIRECCION_OPERATIVA,
            HEADING_NRO_CILINDRO,
            HEADING_NRO_MODULO,
            HEADING_NRO_SERIE,
            HEADING_FECHA_INSTALACION,
            HEADING_MES_CERT_FAB,
            HEADING_ANIO_CERT_FAB,
            HEADING_PAIS_FAB,
            HEADING_TIPO_CILINDRO,
            HEADING_CAPACIDAD_CILINDRO_LTS,
            HEADING_EMPRESA_CERTIF,
            HEADING_NORMA_DISENIO,
            HEADING_EMPRESA_CERTIF_REPRUEBA,
            HEADING_FECHA_REPRUEBA,
            HEADING_PRESION_REPRUEBA,
            HEADING_RESULTADO_REPRUEBA,
            HEADING_FECHA_ULT_REPRUEBA,            
            HEADING_FECHA_PROX_REPRUEBA,
            HEADING_ESTADO
    };
    
    private static final String[] pbaHermeticidadHeaders = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_NUMERO_SOLICITUD,
            HEADING_TANQUE_NRO,
            HEADING_NRO_COMPARTIMIENTO,
            HEADING_PRODUCTO,
            HEADING_CAPACIDAD_COMPARTIMIENTO,
            HEADING_ESTADO_SOLICITUD,
            HEADING_FECHA_SOLICITUD,
            HEADING_FECHA_PROGRAMADA,
            HEADING_FECHA_INICIO,
            HEADING_HORA_INICIO,
            HEADING_FECHA_FIN,
            HEADING_HORA_FIN,
            HEADING_FIN_REGISTRO,
            HEADING_RESULTADO,
            HEADING_RESULTADO_COMPARTIMIENTO,
            HEADING_RESULTADO_TUBERIA,
            HEADING_NRO_CERTIFICADO,
            HEADING_NUMERO_INFORME,
            HEADING_CANTIDAD_REPROGRAMACIONES,
            HEADING_ORGANISMO_INSPECCION,            
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_DIRECCION_OPERATIVA
    };
    
    private static final String[] repruebasCilindrosGNVHeader = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_NRO_REPRUEBA,
            HEADING_NRO_MODULO,
            HEADING_NRO_SERIE,
            HEADING_FECHA_REPRUEBA,
            HEADING_CENTRO_REVISION_CILINDROS,
            HEADING_RESULTADO,
            HEADING_NUMERO_CERTIFICADO,
            HEADING_FECHA_EMISION_CERTIFICADO,
            HEADING_INSPECTOR,           
            HEADING_FECHA_PROX_REPRUEBA,
    };
    private static final String[] repruebasCilindrosGNCHeader = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_NRO_REPRUEBA,
            HEADING_NRO_MODULO,
            HEADING_NRO_SERIE,
            HEADING_FECHA_REPRUEBA,
//            HEADING_CENTRO_REVISION_CILINDROS,
            HEADING_RESULTADO,
            HEADING_NUMERO_CERTIFICADO,
            HEADING_FECHA_EMISION_CERTIFICADO,
            HEADING_INSPECTOR,           
            HEADING_FECHA_PROX_REPRUEBA,
    };
    
    private static final String[] pruebasGlpHeader = {
            HEADING_CODIGO_OSINERGMIN,
            HEADING_REGISTRO_HIDRO,
            HEADING_RAZON_SOCIAL,
            HEADING_AGENTE_ACTIVIDAD,
            HEADING_NUMERO_SOLICITUD,
            HEADING_NRO_SERIE,
            HEADING_CAPACIDAD_TOTAL,
            HEADING_ESTADO_SOLICITUD,
            HEADING_FECHA_PROGRAMADA,
            HEADING_FECHA_INICIO,
            HEADING_HORA_INICIO,
            HEADING_FECHA_FIN,
            HEADING_HORA_FIN,
            HEADING_RESULTADO,
            HEADING_CANTIDAD_REPROGRAMACIONES,
            HEADING_ORGANISMO_INSPECCION,            
            HEADING_DEPARTAMENTO,
            HEADING_PROVINCIA,
            HEADING_DISTRITO,
            HEADING_DIRECCION_OPERATIVA
    };
    
    private static final String[] inspeccionTanqueGnlHeader = {
        HEADING_CODIGO_OSINERGMIN,
        HEADING_REGISTRO_HIDRO,
        HEADING_RAZON_SOCIAL,
        HEADING_AGENTE_ACTIVIDAD,
        HEADING_DEPARTAMENTO,
        HEADING_PROVINCIA,
        HEADING_DISTRITO,
        HEADING_TANQUE_GNL,
        HEADING_TIPO_INSPECCION,
        HEADING_REALIZADO_A,
        HEADING_FECHA_INSPECCION,
        HEADING_FECHA_MAX_PROX_CONTROL,
        HEADING_RESULTADO,
        HEADING_OBSERVACIONES,
        HEADING_INSPECCION_REALIZADA_POR,
        HEADING_NOMBRE_INSPECTOR,
        HEADING_ESTADO
};
    
    private List<ExportarExcelDTO> exportarExcelAgenteDtoLst;
    private List<List<ExportarExcelDTO>> exportarExcelCompAlmacenamiento;
    private List<ExportarPruebaHermeticidadDTO> exportarPruebaHermeticidad;
    private List<ExportarRepruebaGnvDTO> exportarRpbaGnv;
    private List<ExportarRepruebaGncDTO> exportarRpbaGnc;
    private List<ExportarPHEquiposDTO> exportarPHEquipos;
    private List<ExportarPHInspectoresDTO> exportarPHInspectores;
    private List<ExportarProgramaIMLDTO> exportarProgramaIML;
    private List<ExportarIMLInspectoresDTO> exportarIMLInsp;
    private List<ExportarPruebaGlpDTO> exportarPruebaGlp;
    private List<ExportarInspeccionTanqueGnlDTO> exportarInspeccionTanqueGnl;
    private List<ExportarExcelTanquesClDTO> exportarExcelTanquesCl;
    private List<ExportarFichaTecnicaTanqueGlpDTO> exportarFichaTecnicaTanqueGlp;
    private List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> exportarFichaTecnicaAccesorioTanqueGlp;

    private XSSFWorkbook wb;
    private Map<String, XSSFCellStyle> styles;
    private int typeExcel;

    public ExportarExcel(List<ExportarExcelTanquesClDTO> exportarExcelTanquesCl, List<ExportarPruebaHermeticidadDTO> exportarPruebaHermeticidad,List<ExportarPHEquiposDTO> exportarPHEquipos, 
    					 List<ExportarPHInspectoresDTO> exportarPHInspectores,List<ExportarRepruebaGnvDTO> exportarRepruebaGnv,
    					 List<ExportarRepruebaGncDTO> exportarRepruebaGnc,
    					 List<ExportarProgramaIMLDTO> exportarProgramaIML,
    					 List<ExportarIMLInspectoresDTO> exportarIMLInsp,
    					 List<ExportarPruebaGlpDTO> exportarPruebaGlp,
    					 List<ExportarInspeccionTanqueGnlDTO> exportarInspeccionTanqueGnl,
    					 List<ExportarFichaTecnicaTanqueGlpDTO> exportarFichaTecnicaTanqueGlp,
    					 List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> exportarFichaTecnicaAccesorioTanqueGlp
    					 ) {
    	
    	if (exportarPruebaHermeticidad != null) {
        	Log.info("datos exportarPruebaHerm : " + exportarPruebaHermeticidad.size());
            this.exportarPruebaHermeticidad = exportarPruebaHermeticidad;
            this.exportarPHEquipos = exportarPHEquipos;
            this.exportarPHInspectores = exportarPHInspectores;
        }        
        if (exportarRepruebaGnv != null) {
        	Log.info("datos exportarRepruebaGnv : " + exportarRepruebaGnv.size());
            this.exportarRpbaGnv = exportarRepruebaGnv;
        }
        if (exportarRepruebaGnc != null) {
        	Log.info("datos exportarRepruebaGnc : " + exportarRepruebaGnc.size());
            this.exportarRpbaGnc = exportarRepruebaGnc;
        }
        if (exportarProgramaIML != null) {
        	Log.info("datos exportarProgramaIML : " + exportarProgramaIML.size());
            this.exportarProgramaIML = exportarProgramaIML;
            this.exportarIMLInsp = exportarIMLInsp;
        }
        if (exportarPruebaGlp != null) {
        	Log.info("datos exportarPruebaGlp : " + exportarPruebaGlp.size());
            this.exportarPruebaGlp = exportarPruebaGlp;
        }
        if (exportarExcelTanquesCl != null) {
        	Log.info("datos exportarExcelTanquesCl : " + exportarExcelTanquesCl.size());
            this.exportarExcelTanquesCl = exportarExcelTanquesCl;
        }
        if (exportarInspeccionTanqueGnl != null) {
        	Log.info("datos exportarInspeccionTanqueGnl : " + exportarInspeccionTanqueGnl.size());
            this.exportarInspeccionTanqueGnl = exportarInspeccionTanqueGnl;
        }
        if (exportarFichaTecnicaTanqueGlp != null) {
        	Log.info("datos exportarFichaTecnicaTanqueGlp : " + exportarFichaTecnicaTanqueGlp.size());
            this.exportarFichaTecnicaTanqueGlp = exportarFichaTecnicaTanqueGlp;
            Log.info("datos exportarFichaTecnicaAccesorioTanqueGlp : " + exportarFichaTecnicaAccesorioTanqueGlp.size());
            this.exportarFichaTecnicaAccesorioTanqueGlp = exportarFichaTecnicaAccesorioTanqueGlp;
        }
        
        this.wb = new XSSFWorkbook();
        this.styles = createStyles(wb);
    }

    public ExportarExcelDTO generateExcel(String[] ListaExportaciones) {
        Boolean resultPruebaHermeticidad;
        Boolean resultPHEquipo;
        Boolean resultPHInspectores;
        Boolean resultRpbaGnv;
        Boolean resultRpbaGnc;
        Boolean resultProgramIML;
        Boolean resultIMLInsp;
        Boolean resulPruebaGlp;
        Boolean resulTanquesCL;
        Boolean resultFichaTecnicaTanqueGlp;

        ExportarExcelDTO exportarExcelDTO;
        
        if(ListaExportaciones.length > 0) {
	        for(String value : ListaExportaciones) {
	        	if (value.equals("InspMantLimp")){
	            	resultProgramIML = generateProgramacionInspMantLimpSheets();
	                resultIMLInsp = generateIMLInspectorSheets();        		
	        	}
	        	if (value.equals("PruebaHermeticidad")){
	            	resultPruebaHermeticidad = generatePruebaHermeticidadSheets();
	            	resultPHEquipo = generatePHEquipos();
	            	resultPHInspectores = generatePHInspectoresSheet();      		
	        	}
	        	if (value.equals("RepruebaGNV")){
	            	resultRpbaGnv = generateRpbaCilindroGnvSheets();   		
	        	}	
	        	if (value.equals("RepruebaGNC")){
	            	resultRpbaGnc = generateRpbaCilindroGncSheets();   		
	        	}	
	        	if (value.equals("PruebaGLP")){
	        		resulPruebaGlp = generatePruebaGlpSheets();   		
	        	}
	        	if ("FichaTecnicaCL".equalsIgnoreCase(value.trim())) {
	        	    resulTanquesCL = generateTanquesClSheets();   		
	        	}
	        	if (value.equals("InspeccionTanqueGnl")){
	        		generateInspeccionTanqueGnlSheets();   		
	        	}
	        	if (value.equals(Constantes.TIPO_EXPORTACION_FICHA_TECNICA_TANQUE_GLP)) {
	        		generateFichaTecnicaTanqueGlpSheets();
	        		generateFichaTecnicaAccesorioTanqueGlpSheets();
	        	}
	        }
	        exportarExcelDTO = outputExcel();
	        exportarExcelDTO.setExportarExcelResult(1);
	        
        	return exportarExcelDTO;
        }else {
            exportarExcelDTO = new ExportarExcelDTO();
            exportarExcelDTO.setExportarExcelResult(0);
            return exportarExcelDTO;        	
        }    
    }

    private ExportarExcelDTO outputExcel() {
        /*
        try {
            String fileName = FILE_NAME + "-" + dateTimeFmt + FILE_NAME_EXTENSION;
            FileOutputStream fileOutputStream = new FileOutputStream(new File("\\\\VBOXSVR\\Puente\\" + fileName));
            wb.write(fileOutputStream);
            fileOutputStream.close();
            wb.close();
        } catch (IOException e) {
            e.printStackTrace();
            LOG.error("Error - ExportarExcel - outputExcel " + e);
        }
        */
        ExportarExcelDTO exportarExcelDTO = new ExportarExcelDTO();
        try {
            ByteArrayOutputStream outByteStream = new ByteArrayOutputStream();
            wb.write(outByteStream);
            exportarExcelDTO.setOutArray(outByteStream.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return exportarExcelDTO;
    }

    private boolean generateAgenteSheet() {
        try {
            // Agente Sheet
            XSSFSheet agenteSheet = wb.createSheet(AGENTE_SHEET);
            // Title row
            XSSFRow agenteTitleRow = agenteSheet.createRow(0);
            agenteTitleRow.setHeightInPoints(45);
            XSSFCell agenteTitleCell = agenteTitleRow.createCell(0);
            agenteTitleCell.setCellValue(TITLE_ROW_LISTADO_AGENTE);
            agenteTitleCell.setCellStyle(styles.get("title"));
            agenteSheet.addMergedRegion(CellRangeAddress.valueOf("$A$1:$O$1"));
            // Sub title row
            XSSFRow agenteSubTitleRow = agenteSheet.createRow(1);
            agenteTitleRow.setHeightInPoints(25);
            XSSFCell agenteSubTitleCell = agenteSubTitleRow.createCell(0);
            agenteSubTitleCell.setCellValue(TITLE_ROW_FECHA_REPORTE + " " + dateFmt);
            agenteSubTitleCell.setCellStyle(styles.get("subTitle"));
            agenteSheet.addMergedRegion(CellRangeAddress.valueOf("$A$2:$O$2"));
            // Header row
            XSSFRow agenteHeaderRow = agenteSheet.createRow(2);
            agenteHeaderRow.setHeightInPoints(20);
            XSSFCell agenteHeaderCell;
            for (int i = 0; i < agenteHeaders.length; i++) {
                agenteHeaderCell = agenteHeaderRow.createCell(i);
                agenteHeaderCell.setCellValue(agenteHeaders[i]);
                agenteHeaderCell.setCellStyle(styles.get("header"));
                agenteSheet.autoSizeColumn(i);
                int getColumnWidth = agenteSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                    agenteSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                    case 2:
                        agenteSheet.setColumnWidth(i, 9000);
                        break;
                    case 4:
                        agenteSheet.setColumnWidth(i, 9000);
                        break;
                    case 5:
                        agenteSheet.setColumnWidth(i, 15000);
                        break;
                    case 12:
                        agenteSheet.setColumnWidth(i, 8000);
                        break;
                }
            }
            // Values row
            int agenteValuesRow = 3;
            for (int i = 0; i < exportarExcelAgenteDtoLst.size(); i++) {
                XSSFRow row = agenteSheet.createRow(agenteValuesRow);
                for (int i2 = 0; i2 < agenteHeaders.length; i2++) {
                    row.createCell(i2);
                }
                agenteValuesRow++;
            }
            // Fill values row
            int agenteFillValuesRow = 3;
            for (int i = 0; i < exportarExcelAgenteDtoLst.size(); i++) {
                XSSFRow row = agenteSheet.getRow(agenteFillValuesRow);
                List<ExportarExcelDTO> exportarExcelDtoLst = exportarExcelAgenteDtoLst;
                int counter = 0;
                // Codigo Osinergmin
                if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Registro hidrocarburo
                if (exportarExcelDtoLst.get(i).getRegistroHidrocarburo() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRegistroHidrocarburo());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Actividad y/o agente
                if (exportarExcelDtoLst.get(i).getActividad() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getActividad());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Ruc
                if (exportarExcelDtoLst.get(i).getRucEmpresa() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRucEmpresa());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Razon social
                if (exportarExcelDtoLst.get(i).getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Direccion operativa
                if (exportarExcelDtoLst.get(i).getDireccionOperativa() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDireccionOperativa());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Departamento
                if (exportarExcelDtoLst.get(i).getDepartamento() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDepartamento());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Provincia
                if (exportarExcelDtoLst.get(i).getProvincia() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getProvincia());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Distrito
                if (exportarExcelDtoLst.get(i).getDistrito() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDistrito());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Estado de rh
                if (exportarExcelDtoLst.get(i).getEstadoRh() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEstadoRh());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Empresa bandera - ruc
                if (exportarExcelDtoLst.get(i).getEmpresaBanderaRuc() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaBanderaRuc());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Empresa bandera - razon social
                if (exportarExcelDtoLst.get(i).getEmpresaBanderaRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaBanderaRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Representante legal
                if (exportarExcelDtoLst.get(i).getRepresentanteLegal() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRepresentanteLegal());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Documento de representante legal
                if (exportarExcelDtoLst.get(i).getCodumentoRepresentanteLegal() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodumentoRepresentanteLegal());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Telefono de representante legal
                if (exportarExcelDtoLst.get(i).getTelefonoRepresentanteLegal() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTelefonoRepresentanteLegal());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                agenteFillValuesRow++;
            }
            return true;
        } catch(Exception ex) {
            LOG.error("Error - ExportarExcel - generateAgenteSheet " + ex);
            return false;
        }
    }

    private List<ExportarExcelDTO> setNumero(List<ExportarExcelDTO> exportarExcelDtoLst, Boolean setNumeroModulo) {
        int counter = 0;
        int counter2 = 0;
        Long numero = 0L;
        String temp;
        while (counter < exportarExcelDtoLst.size()) {
            temp = exportarExcelDtoLst.get(counter2).getCodigoOsinermin();
            if (exportarExcelDtoLst.get(counter).getCodigoOsinermin().equals(temp)) {
                numero++;
                exportarExcelDtoLst.get(counter).setNumero(BigInteger.valueOf(numero.intValue()));
            } else {
                numero = 0L;
                counter2 = counter;
                continue;
            }
            counter++;
        }
        if (setNumeroModulo) {
            int counterModulo = 0;
            int counterModulo2 = 0;
            Long numeroModulo = 1L;
            Long tempModulo;
            String tempModulo2;
            while (counterModulo < exportarExcelDtoLst.size()) {
                tempModulo = exportarExcelDtoLst.get(counterModulo2).getIdModulo();
                tempModulo2 = exportarExcelDtoLst.get(counterModulo2).getCodigoOsinermin();
                if (exportarExcelDtoLst.get(counterModulo).getCodigoOsinermin().equals(tempModulo2)) {
                    if (exportarExcelDtoLst.get(counterModulo).getIdModulo().equals(tempModulo)) {
                        exportarExcelDtoLst.get(counterModulo).setNumeroModulo(BigInteger.valueOf(numeroModulo.intValue()));
                    } else {
                        numeroModulo++;
                        exportarExcelDtoLst.get(counterModulo).setNumeroModulo(BigInteger.valueOf(numeroModulo.intValue()));
                    }
                } else {
                    numeroModulo = 1L;
                    counterModulo2 = counterModulo;
                    continue;
                }
                counterModulo++;
            }
        }
        return exportarExcelDtoLst;
    }
    
    private boolean generateCompAlmacenamientoSheets() {
        try {
            for (int i = 0; i < exportarExcelCompAlmacenamiento.size(); i++) {
                List<ExportarExcelDTO> exportarExcelDtoLst = null;
                switch (i) {
                    case 0:
                        if (!(exportarExcelCompAlmacenamiento.get(0).size() == 0)) {
                            exportarExcelDtoLst = exportarExcelCompAlmacenamiento.get(0);
                            generateTanqueClSheet(setNumero(exportarExcelDtoLst, false));
                            //generateTanqueClSheet(exportarExcelDtoLst);
                        }
                        break;
                    case 1:
                        if (!(exportarExcelCompAlmacenamiento.get(1).size() == 0)) {
                            exportarExcelDtoLst = exportarExcelCompAlmacenamiento.get(1);
                            generateCilindroGlpSheet(exportarExcelDtoLst);
                        }
                        break;
                    case 2:
                        if (!(exportarExcelCompAlmacenamiento.get(2).size() == 0)) {
                            exportarExcelDtoLst = exportarExcelCompAlmacenamiento.get(2);
                            generateTanqueGlpSheet(setNumero(exportarExcelDtoLst, false));
                            //generateTanqueGlpSheet(exportarExcelDtoLst);
                        }
                        break;
                    case 3:
                        if (!(exportarExcelCompAlmacenamiento.get(3).size() == 0)) {
                            exportarExcelDtoLst = exportarExcelCompAlmacenamiento.get(3);
                            generateCilindroClSheet(setNumero(exportarExcelDtoLst, false));
                            //generateCilindroClSheet(exportarExcelDtoLst);
                        }
                        break;
                    case 4:
                        if (!(exportarExcelCompAlmacenamiento.get(4).size() == 0)) {
                            exportarExcelDtoLst = exportarExcelCompAlmacenamiento.get(4);
                            generateCilindroGnvSheet(setNumero(exportarExcelDtoLst, true));
                            //generateCilindroGnvSheet(exportarExcelDtoLst);
                        }
                        break;
                    case 5:
                        if (!(exportarExcelCompAlmacenamiento.get(5).size() == 0)) {
                            exportarExcelDtoLst = exportarExcelCompAlmacenamiento.get(5);
                            generateCilindroGncSheet(setNumero(exportarExcelDtoLst, true));
                            //generateCilindroGnvSheet(exportarExcelDtoLst);
                        }
                        break;
                }
            }
            return true;
        } catch (Exception ex) {
            LOG.error("Error - ExportarExcel - generateCompAlmacenamientoSheets " + ex);
            return false;
        }
    }
    
    private boolean generatePruebaGlpSheets() {
    	
    	try {
    		LOG.info("pruebas glp inicio");
    		XSSFSheet PruebaTanqueGlpSheet = wb.createSheet(PRUEBA_TANQUE_GLP_SHEET);
    		
    		XSSFRow RpbaCilindroGnvHeaderRow = PruebaTanqueGlpSheet.createRow(0);
            RpbaCilindroGnvHeaderRow.setHeightInPoints(20);
            XSSFCell PruebaTanqueGlpCell;
            
            for (int i = 0; i < pruebasGlpHeader.length; i++) {
            	PruebaTanqueGlpCell = RpbaCilindroGnvHeaderRow.createCell(i);
            	PruebaTanqueGlpCell.setCellValue(pruebasGlpHeader[i]);
            	PruebaTanqueGlpCell.setCellStyle(styles.get("header"));
            	PruebaTanqueGlpSheet.autoSizeColumn(i);
                int getColumnWidth = PruebaTanqueGlpSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                	PruebaTanqueGlpSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                    case 2:
                    	PruebaTanqueGlpSheet.setColumnWidth(i, 9000);
                        break;
                }
            }
            
            LOG.info("Tamanio en ExportarExcel.java : " + exportarPruebaGlp.size());
            // Values row
            int tanqueClValuesRow = 1;
            for (int i = 0; i < exportarPruebaGlp.size(); i++) {
                XSSFRow row = PruebaTanqueGlpSheet.createRow(tanqueClValuesRow);
                for (int i2 = 0; i2 < pruebasGlpHeader.length; i2++) {
                    row.createCell(i2);
                }
                tanqueClValuesRow++;
            }
            
            int cilindroGnvFillValuesRow = 1;
            
            for (ExportarPruebaGlpDTO obj : exportarPruebaGlp) {
                XSSFRow row = PruebaTanqueGlpSheet.getRow(cilindroGnvFillValuesRow);
                int counter = 0;
                
                // Codigo osinergmin
                if (obj.getCodigoOsinergmin() != null) {
                	LOG.info("Cod Os: " + obj.getCodigoOsinergmin() );
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCodigoOsinergmin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Registro hidrocarduro
                if (obj.getRegistroHidrocarburo() != null) {
                    LOG.info("Reg Hd: " + obj.getRegistroHidrocarburo());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRegistroHidrocarburo());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Razon Social
                if (obj.getRazonSocial() != null) {
                    LOG.info("Razon: " + obj.getRazonSocial());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Actividad y/o agente
                if (obj.getActividad() != null) {
                    LOG.info("getActividad: " + obj.getActividad());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getActividad());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
                // Numero de Solicitud
                if (obj.getNroSolicitudUnidadSupervisa() != null) {
                    LOG.info("getNroSolicitudUnidadSupervisa: " + obj.getNroSolicitudUnidadSupervisa());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroSolicitudUnidadSupervisa());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
             // Numero de Serie
                if (obj.getNumeroSerie() != null) {
                    LOG.info("getNumeroSerie: " + obj.getNumeroSerie());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNumeroSerie());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
             //Capacidad Total
                if (obj.getCapacidadTotal() != null) {
                    LOG.info("getCapacidadTotal: " + obj.getCapacidadTotal());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCapacidadTotal());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
             // ESTADO
                LOG.info("getEstado: " + obj.getEstado());
                if (obj.getEstado() != null) {
                	String estado = "";
                	if (obj.getEstado().toUpperCase().equals("E")) {
                		estado = "EN REGISTRO";
                	}else if (obj.getEstado().toUpperCase().equals("F")) {
                		estado = "FINALIZADO";
                	}else if (obj.getEstado().toUpperCase().equals("P")) {
                		estado = "PROGRAMADO";
                	}else if (obj.getEstado().toUpperCase().equals("C")) {
                		estado = "CANCELADO";
                	}else if (obj.getEstado().toUpperCase().equals("R")) {
                		estado = "REPROGRAMADO";
                	}else
                		estado = obj.getEstado();
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(estado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
                // Fecha Solicitud
//                LOG.info("getFechaSolicitud: " + obj.getFechaSolicitud());
//                if (obj.getFechaSolicitud() != null) {
//                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaSolicitud());
//                    row.getCell(counter).setCellStyle(styles.get("cell"));
//                    row.getCell(counter).setCellValue(date);
//                    counter++;
//                } else {
//                    row.getCell(counter).setCellStyle(styles.get("cell"));
//                    counter++;
//                }
                
                // Fecha Programada
                LOG.info("getFechaProgramada: " + obj.getFechaProgramada());
                if (obj.getFechaProgramada() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaProgramada());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
                // FECHA INICIO
                LOG.info("getFechaInicio: " + obj.getFechaInicio());
                if (obj.getFechaInicio() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaInicio());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             //HORA INICIO
                LOG.info("getHoraInicio: " + obj.getHoraInicio());
                if (obj.getHoraInicio() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraInicio());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //FECHA FIN
                LOG.info("getFechaFin: " + obj.getFechaFin());
                if (obj.getFechaFin() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaFin());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
              //HORA FIN
                LOG.info("getHoraFin: " + obj.getHoraFin());
                if (obj.getHoraFin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraFin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
              //RESULTADO
                LOG.info("getResultadoPrueba: " + obj.getResultadoPrueba());
                if (obj.getResultadoPrueba() != null) {
                	String resultado = "";
                	if (obj.getResultadoPrueba().toUpperCase().equals("A")){
                		resultado = "APROBADO";
                	}else if (obj.getResultadoPrueba().toUpperCase().equals("R")) {
                		resultado = "RECHAZADO";
                	}else if (obj.getResultadoPrueba().toUpperCase().equals("C")) {
                		resultado = "CONDENADO";
                	}else if (obj.getResultadoPrueba().toUpperCase().equals("N")) {
                		resultado = "NO CONFORME";
                	}else if (obj.getResultadoPrueba().toUpperCase().equals("O")) {
                		resultado = "OBSERVADO";
                	}else if (obj.getResultadoPrueba().toUpperCase().equals("E")) {
                		resultado = "EN REGISTRO";
                	}else
                		resultado = obj.getResultadoPrueba();
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(resultado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
             // CANTIDAD REPROGRAMACIONES
                LOG.info("getCantReprogramaciones: " + obj.getCantReprogramaciones());
                if (obj.getCantReprogramaciones() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCantReprogramaciones());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
             // ORGANISMO DE INSPECCION
                LOG.info("getEmpresaAcreditada: " + obj.getEmpresaAcreditada());
                if (obj.getEmpresaAcreditada() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getEmpresaAcreditada());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
             // Departamento
                LOG.info("DEP: " + obj.getDepartamento());
                if (obj.getDepartamento() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDepartamento());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Provincia
                LOG.info("getProvincia" + obj.getProvincia());
                if (obj.getProvincia() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getProvincia());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Distrito
                LOG.info("getDistrito" + obj.getDistrito());
                if (obj.getDistrito() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDistrito());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }  
                
             //Direccion Operativa
                LOG.info("getDireccionOperativa" + obj.getDireccionOperativa());
                if (obj.getDireccionOperativa() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDireccionOperativa());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                cilindroGnvFillValuesRow++;
            }
    		
    		return true;
		} catch (Exception e) {
			LOG.info("Error generando excel (generatePruebaGlpSheets): " + e.getMessage());
			 e.printStackTrace();
			LOG.info("buscando pba GLP");
			return false;
		}
    }
    
    private boolean generateIMLInspectorSheets(){
    	
    	try {
    		LOG.info("pruebas generateIMLInspectorSheets inicio");
    		//RPBA CILINDRO GNV SHEET
            XSSFSheet RpbaCilindroGnvSheet = wb.createSheet(INSP_MANT_LIMPIEZA_INSPECTOR_SHEET);
            // Header row
            XSSFRow RpbaCilindroGnvHeaderRow = RpbaCilindroGnvSheet.createRow(0);
            RpbaCilindroGnvHeaderRow.setHeightInPoints(20);
            XSSFCell RpbaCilindroGnvHeaderCell;
            
            for (int i = 0; i < InspMantLimpInspectoresHeader.length; i++) {
            	RpbaCilindroGnvHeaderCell = RpbaCilindroGnvHeaderRow.createCell(i);
            	RpbaCilindroGnvHeaderCell.setCellValue(InspMantLimpInspectoresHeader[i]);
            	RpbaCilindroGnvHeaderCell.setCellStyle(styles.get("header"));
            	RpbaCilindroGnvSheet.autoSizeColumn(i);
                int getColumnWidth = RpbaCilindroGnvSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                	RpbaCilindroGnvSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                    case 2:
                    	RpbaCilindroGnvSheet.setColumnWidth(i, 9000);
                        break;
                }
            }
            
            LOG.info("Tamanio en ExportarExcel.java : " + exportarIMLInsp.size());
            // Values row
            int tanqueClValuesRow = 1;
            for (int i = 0; i < exportarIMLInsp.size(); i++) {
                XSSFRow row = RpbaCilindroGnvSheet.createRow(tanqueClValuesRow);
                for (int i2 = 0; i2 < InspMantLimpInspectoresHeader.length; i2++) {
                    row.createCell(i2);
                }
                tanqueClValuesRow++;
            }
            // Fill values row
            int tanqueClFillValuesRow = 1;
            for(ExportarIMLInspectoresDTO obj : exportarIMLInsp){            	
            	XSSFRow row = RpbaCilindroGnvSheet.getRow(tanqueClFillValuesRow);
                int counter = 0;
                
             // TIPO DE ACCION
                if (obj.getTipoRevision() != null) {
                	String accion = "";
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    if (obj.getTipoRevision().toUpperCase().equals("I"))
                    	accion = "INSPECCION";
                    if (obj.getTipoRevision().toUpperCase().equals("M"))
                    	accion = "MANTENIMIENTO";
                    if (obj.getTipoRevision().toUpperCase().equals("L"))
                    	accion = "LIMPIEZA";
                    row.getCell(counter).setCellValue(accion);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // NRO ACCION
                if (obj.getNroProgramacion() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroProgramacion());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // ESTADO
                if (obj.getEstado() != null) {
                	String estado = "";
                	if (obj.getEstado().toUpperCase().equals("E")) {
                		estado = "EN REGISTRO";
                	}else if (obj.getEstado().toUpperCase().equals("F")) {
                		estado = "FINALIZADO";
                	}else
                		estado = obj.getEstado();
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(estado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // FECHA INICIO
                if (obj.getFechaInicio() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaInicio());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             //HORA INICIO
                if (obj.getHoraInicio() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraInicio());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //FECHA FIN
                if (obj.getFechaFin() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaFin());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
              //HORA FIN
                if (obj.getHoraFin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraFin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //realizado por
                if (obj.getTipoPersonal() != null) {
                	String value = "";
                	if (obj.getTipoPersonal().toUpperCase().equals("I"))
                		value = "INTERNO";
                	if (obj.getTipoPersonal().toUpperCase().equals("E"))
                		value = "EXTERNO";
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(value);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //RUC
                if (obj.getRuc() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRuc());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //RAZON SOCIAL
                if (obj.getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //DNI
                if (obj.getNroDocIdentidad() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroDocIdentidad());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //NOMBRE INSPECTOR
                if (obj.getInspector() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getInspector());
                    counter++;
                }else{
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
            	tanqueClFillValuesRow++;
            }
			
    		return true;
		} catch (Exception e) {
			LOG.info("Error generando excel (generateIMLInspectorSheets): " + e.getMessage());
			return false;
		}
    	
    }
    
    private boolean generateProgramacionInspMantLimpSheets() {
    	
    	try {
    		//RPBA CILINDRO GNV SHEET
            XSSFSheet RpbaCilindroGnvSheet = wb.createSheet(INSP_MANT_LIMPIEZA_SHEET);
            // Header row
            XSSFRow RpbaCilindroGnvHeaderRow = RpbaCilindroGnvSheet.createRow(0);
            RpbaCilindroGnvHeaderRow.setHeightInPoints(20);
            XSSFCell RpbaCilindroGnvHeaderCell;
            
            for (int i = 0; i < InspMantLimpTanqueCLHeader.length; i++) {
            	RpbaCilindroGnvHeaderCell = RpbaCilindroGnvHeaderRow.createCell(i);
            	RpbaCilindroGnvHeaderCell.setCellValue(InspMantLimpTanqueCLHeader[i]);
            	RpbaCilindroGnvHeaderCell.setCellStyle(styles.get("header"));
            	RpbaCilindroGnvSheet.autoSizeColumn(i);
                int getColumnWidth = RpbaCilindroGnvSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                	RpbaCilindroGnvSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                    case 2:
                    	RpbaCilindroGnvSheet.setColumnWidth(i, 9000);
                        break;
                }
            }
            // Values row
            int tanqueClValuesRow = 1;
            for (int i = 0; i < exportarProgramaIML.size(); i++) {
                XSSFRow row = RpbaCilindroGnvSheet.createRow(tanqueClValuesRow);
                for (int i2 = 0; i2 < InspMantLimpTanqueCLHeader.length; i2++) {
                    row.createCell(i2);
                }
                tanqueClValuesRow++;
            }
            // Fill values row
            int tanqueClFillValuesRow = 1;
            for(ExportarProgramaIMLDTO obj : exportarProgramaIML){            	
            	XSSFRow row = RpbaCilindroGnvSheet.getRow(tanqueClFillValuesRow);
                int counter = 0;
                
             // Codigo osinergmin
                if (obj.getCodigoOsinergmin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCodigoOsinergmin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // Registro hidrocarburo
                if (obj.getRegistroHidrocarburo() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRegistroHidrocarburo());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // RazonSocial
                if (obj.getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Actividad y/o agente
                if (obj.getAgenteInstalacion() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getAgenteInstalacion());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //DEPARTAMENTO
                if (obj.getDepartamento() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDepartamento());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                } 
                // Provincia
                if (obj.getProvincia() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getProvincia());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Distrito
                if (obj.getDistrito() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDistrito());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // NRO TANQUE - SERIE
                if (obj.getNroTanque() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroTanque());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }                
             // PRODUCTO
                if (obj.getProducto() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getProducto());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // CAPACIDAD DE COMPARTIMIENTO
                if (obj.getCapacidad()  != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCapacidad());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // TIPO DE ACCION
                if (obj.getTipoRevision() != null) {
                	String accion = "";
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    if (obj.getTipoRevision().toUpperCase().equals("I"))
                    	accion = "INSPECCION";
                    if (obj.getTipoRevision().toUpperCase().equals("M"))
                    	accion = "MANTENIMIENTO";
                    if (obj.getTipoRevision().toUpperCase().equals("L"))
                    	accion = "LIMPIEZA";
                    row.getCell(counter).setCellValue(accion);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // NRO ACCION
                if (obj.getNroProgramacion() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroProgramacion());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // FECHA DE REGISTRO
                if (obj.getFechaRegistro()!= null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaRegistro());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // FECHA PROGRAMADA
                if (obj.getFechaProgramacion() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaProgramacion());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // CANTIDAD REPROGRAMACIONES
                if (obj.getCantReprogramaciones() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCantReprogramaciones());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // FECHA INICIO
                if (obj.getFechaInicio() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaInicio());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             //HORA INICIO
                if (obj.getHoraInicio() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraInicio());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //FECHA FIN
                if (obj.getFechaFin() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaFin());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
              //HORA FIN
                if (obj.getHoraFin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraFin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //RESULTADO
                if (obj.getResultadoRevision() != null) {
                	String resultado = "";
                	if (obj.getResultadoRevision().toUpperCase().equals("C")) {
                		resultado = "CONFORME";
                	}else if (obj.getResultadoRevision().toUpperCase().equals("N")) {
                		resultado = "TOMAR ACCI\u00d3N";
                	}else
                		resultado = obj.getResultadoRevision();
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(resultado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                //realizado por
                if (obj.getTipoPersonal() != null) {
                	String value = "";
                	if (obj.getTipoPersonal().toUpperCase().equals("I"))
                		value = "INTERNO";
                	if (obj.getTipoPersonal().toUpperCase().equals("E"))
                		value = "EXTERNO";
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(value);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //RUC
                if (obj.getRuc() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRuc());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //RAZON SOCIAL
                if (obj.getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
            	tanqueClFillValuesRow++;
            }
            
            return true;
		} catch (Exception e) {
			LOG.info("Error generando excel: " + e.getMessage());
			return false;
		}
    }
    
    private boolean generatePHInspectoresSheet(){
    	
    	try {
    		//RPBA CILINDRO GNV SHEET
            XSSFSheet RpbaCilindroGnvSheet = wb.createSheet(PH_INSPECTORES_SHEET);
            // Header row
            XSSFRow RpbaCilindroGnvHeaderRow = RpbaCilindroGnvSheet.createRow(0);
            RpbaCilindroGnvHeaderRow.setHeightInPoints(20);
            XSSFCell RpbaCilindroGnvHeaderCell;
            
            for (int i = 0; i < PHInspectoresHEADER.length; i++) {
            	RpbaCilindroGnvHeaderCell = RpbaCilindroGnvHeaderRow.createCell(i);
            	RpbaCilindroGnvHeaderCell.setCellValue(PHInspectoresHEADER[i]);
            	RpbaCilindroGnvHeaderCell.setCellStyle(styles.get("header"));
            	RpbaCilindroGnvSheet.autoSizeColumn(i);
                int getColumnWidth = RpbaCilindroGnvSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                	RpbaCilindroGnvSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                    case 2:
                    	RpbaCilindroGnvSheet.setColumnWidth(i, 9000);
                        break;
                }
            }
            // Values row
            int tanqueClValuesRow = 1;
            for (int i = 0; i < exportarPHInspectores.size(); i++) {
                XSSFRow row = RpbaCilindroGnvSheet.createRow(tanqueClValuesRow);
                for (int i2 = 0; i2 < PHInspectoresHEADER.length; i2++) {
                    row.createCell(i2);
                }
                tanqueClValuesRow++;
            }
            // Fill values row
            int tanqueClFillValuesRow = 1;
            for(ExportarPHInspectoresDTO obj : exportarPHInspectores){
            	
            	XSSFRow row = RpbaCilindroGnvSheet.getRow(tanqueClFillValuesRow);
                int counter = 0;
                
             // NRO SOLICITUD
                if (obj.getNroSolicitudUS() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroSolicitudUS());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
             // ESTADO
                if (obj.getEstado() != null) {
                	String estado = "";
                	if (obj.getEstado().toUpperCase().equals("E")) {
                		estado = "EN REGISTRO";
                	}else if (obj.getEstado().toUpperCase().equals("F")) {
                		estado = "FINALIZADO";
                	}else if (obj.getEstado().toUpperCase().equals("I")) {
                		estado = "PRUEBA CONCLUIDA";
                	}else
                		estado = obj.getEstado();
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(estado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // FECHA INICIO
                if (obj.getFechaInicio() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaInicio());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             //HORA INICIO
                if (obj.getHoraInicio() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraInicio());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //FECHA FIN
                if (obj.getFechaFin() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaFin());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
              //HORA FIN
                if (obj.getHoraFin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraFin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
             // Codigo osinergmin
                if (obj.getCodigoOsinergmin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCodigoOsinergmin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
             // RazonSocial
                if (obj.getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
              //DEPARTAMENTO
                if (obj.getDepartamento() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDepartamento());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                } 
                // Provincia
                if (obj.getProvincia() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getProvincia());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Distrito
                if (obj.getDistrito() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDistrito());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }               

                //ORGANISMO DE INSPECCION
                  if (obj.getEmpresaAcreditada() != null) {
                  	row.getCell(counter).setCellStyle(styles.get("cell"));
                      row.getCell(counter).setCellValue(obj.getEmpresaAcreditada());
                      counter++;
                  } else {
                      row.getCell(counter).setCellStyle(styles.get("cell"));
                      counter++;
                  }
                

                  //NRO IDENTIFICACION INSPECTOR
                    if (obj.getNroDocIdentidad() != null) {
                    	row.getCell(counter).setCellStyle(styles.get("cell"));
                        row.getCell(counter).setCellValue(obj.getNroDocIdentidad());
                        counter++;
                    } else {
                        row.getCell(counter).setCellStyle(styles.get("cell"));
                        counter++;
                    }
                    
                  //NOMRE INSPECTOR
                    if (obj.getInspector() != null) {
                    	row.getCell(counter).setCellStyle(styles.get("cell"));
                        row.getCell(counter).setCellValue(obj.getInspector());
                        counter++;
                    } else {
                        row.getCell(counter).setCellStyle(styles.get("cell"));
                        counter++;
                    }
                	tanqueClFillValuesRow++;              
            }
			
    		return true;
		} catch (Exception e) {
			LOG.info("Error generando excel: " + e.getMessage());
			return false;
		}
    	
    }

    private boolean generateRpbaCilindroGnvSheets(){
    	
    	try {

    		//RPBA CILINDRO GNV SHEET
            XSSFSheet RpbaCilindroGnvSheet = wb.createSheet(REPRUEBAS_CILINDRO_GNV_SHEET);
            // Header row
            XSSFRow RpbaCilindroGnvHeaderRow = RpbaCilindroGnvSheet.createRow(0);
            RpbaCilindroGnvHeaderRow.setHeightInPoints(20);
            XSSFCell RpbaCilindroGnvHeaderCell;
            
            for (int i = 0; i < repruebasCilindrosGNVHeader.length; i++) {
            	RpbaCilindroGnvHeaderCell = RpbaCilindroGnvHeaderRow.createCell(i);
            	RpbaCilindroGnvHeaderCell.setCellValue(repruebasCilindrosGNVHeader[i]);
            	RpbaCilindroGnvHeaderCell.setCellStyle(styles.get("header"));
            	RpbaCilindroGnvSheet.autoSizeColumn(i);
                int getColumnWidth = RpbaCilindroGnvSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                	RpbaCilindroGnvSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                    case 2:
                    	RpbaCilindroGnvSheet.setColumnWidth(i, 9000);
                        break;
                }
            }
            // Values row
            int tanqueClValuesRow = 1;
            for (int i = 0; i < exportarRpbaGnv.size(); i++) {
                XSSFRow row = RpbaCilindroGnvSheet.createRow(tanqueClValuesRow);
                for (int i2 = 0; i2 < repruebasCilindrosGNVHeader.length; i2++) {
                    row.createCell(i2);
                }
                tanqueClValuesRow++;
            }
            // Fill values row
            int tanqueClFillValuesRow = 1;
            for(ExportarRepruebaGnvDTO obj : exportarRpbaGnv){
            	
            	XSSFRow row = RpbaCilindroGnvSheet.getRow(tanqueClFillValuesRow);
                int counter = 0;
                
             // Codigo osinergmin
                if (obj.getCodigoOsinergmin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCodigoOsinergmin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // Registro hidrocarburo
                if (obj.getRegistroHidrocarburo() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRegistroHidrocarburo());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // RazonSocial
                if (obj.getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Actividad y/o agente
                if (obj.getAgenteInstalacion() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getAgenteInstalacion());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //DEPARTAMENTO
                if (obj.getDepartamento() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDepartamento());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                } 
                // Provincia
                if (obj.getProvincia() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getProvincia());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Distrito
                if (obj.getDistrito() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDistrito());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                //nro de reprueba
                if (obj.getNroSolicitudUS() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroSolicitudUS());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //nro de modulo
                if (obj.getNroModulo() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroModulo());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //nro de Serie
                if (obj.getNroSerie() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroSerie());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //Fecha  Reprueba
                if (obj.getFechaReprueba() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaReprueba());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //CENTRO DE REVISION PERIODICA DE CILINDROS
                if (obj.getNroSerie() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue("");
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //RESULTADO
                if (obj.getResultado() != null) {
                	String resultado = "";
                	if (obj.getResultado().toUpperCase().equals("A")) {
                		resultado = "APROBADO";
                	}else if (obj.getResultado().toUpperCase().equals("R")) {
                		resultado = "RECHAZADO";
                	}else if (obj.getResultado().toUpperCase().equals("C")) {
                		resultado = "CONDENADO";
                	}else 
                		resultado = obj.getResultado();
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(resultado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //CODIGO DE CERTIFICACION
                if (obj.getNroCertificado() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroCertificado());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                //FECHA EMISION CERTIFICADO
                  if (obj.getFechaEmisionCertificado() != null) {
                	  String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaEmisionCertificado());
                      row.getCell(counter).setCellStyle(styles.get("cell"));
                      row.getCell(counter).setCellValue(date);
                      counter++;
                  } else {
                      row.getCell(counter).setCellStyle(styles.get("cell"));
                      counter++;
                  }
                //INSPECTOR
                  if (obj.getInspector() != null) {
                      row.getCell(counter).setCellStyle(styles.get("cell"));
                      row.getCell(counter).setCellValue(obj.getInspector());
                      counter++;
                  } else {
                      row.getCell(counter).setCellStyle(styles.get("cell"));
                      counter++;
                  }
                //FECHA DE PROXIMA REPRUEBA
                  if (obj.getFechaProximaReprueba() != null) {
                	  String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaProximaReprueba());
                      row.getCell(counter).setCellStyle(styles.get("cell"));
                      row.getCell(counter).setCellValue(date);
                      counter++;
                  } else {
                      row.getCell(counter).setCellStyle(styles.get("cell"));
                      counter++;
                  }            	
            	tanqueClFillValuesRow++;
            }
			return true;
		} catch (Exception e) {
			LOG.info("Error generando excel: " + e.getMessage());
	    	return false;
		}
    }
    
    private boolean generateRpbaCilindroGncSheets(){
    	
    	try {

            XSSFSheet RpbaCilindroGncSheet = wb.createSheet(REPRUEBAS_CILINDRO_GNC_SHEET);
            XSSFRow RpbaCilindroGncHeaderRow = RpbaCilindroGncSheet.createRow(0);
            RpbaCilindroGncHeaderRow.setHeightInPoints(20);
            XSSFCell RpbaCilindroGncHeaderCell;
            
            for (int i = 0; i < repruebasCilindrosGNCHeader.length; i++) {
            	RpbaCilindroGncHeaderCell = RpbaCilindroGncHeaderRow.createCell(i);
            	RpbaCilindroGncHeaderCell.setCellValue(repruebasCilindrosGNCHeader[i]);
            	RpbaCilindroGncHeaderCell.setCellStyle(styles.get("header"));
            	RpbaCilindroGncSheet.autoSizeColumn(i);
                int getColumnWidth = RpbaCilindroGncSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                	RpbaCilindroGncSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                    case 2:
                    	RpbaCilindroGncSheet.setColumnWidth(i, 9000);
                        break;
                    case 3:
                    	RpbaCilindroGncSheet.setColumnWidth(i, 15000);
                        break;
                    case 7:
                    	RpbaCilindroGncSheet.setColumnWidth(i, 9000);
                        break;
                    default:
                    	break;
                }
            }
            // Values row
            int tanqueClValuesRow = 1;
            for (int i = 0; i < exportarRpbaGnc.size(); i++) {
                XSSFRow row = RpbaCilindroGncSheet.createRow(tanqueClValuesRow);
                for (int i2 = 0; i2 < repruebasCilindrosGNCHeader.length; i2++) {
                    row.createCell(i2);
                }
                tanqueClValuesRow++;
            }
            // Fill values row
            int tanqueClFillValuesRow = 1;
            for(ExportarRepruebaGncDTO obj : exportarRpbaGnc){
            	
            	XSSFRow row = RpbaCilindroGncSheet.getRow(tanqueClFillValuesRow);
                int counter = 0;
                
             // Codigo osinergmin
                if (obj.getCodigoOsinergmin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getCodigoOsinergmin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
             // Registro hidrocarburo
                if (obj.getRegistroHidrocarburo() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getRegistroHidrocarburo());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
                // RazonSocial
                if (obj.getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
                // Actividad y/o agente
                if (obj.getAgenteInstalacion() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getAgenteInstalacion());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
              //DEPARTAMENTO
                if (obj.getDepartamento() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getDepartamento());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                } 
                // Provincia
                if (obj.getProvincia() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getProvincia());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
                // Distrito
                if (obj.getDistrito() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getDistrito());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
                //nro de reprueba
                if (obj.getNroSolicitudUS() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getNroSolicitudUS());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
              //nro de modulo
                if (obj.getNroModulo() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getNroModulo());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
              //nro de Serie
                if (obj.getNroSerie() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getNroSerie());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
              //Fecha  Reprueba
                if (obj.getFechaReprueba() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaReprueba());
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
              //CENTRO DE REVISION PERIODICA DE CILINDROS
//                if (obj.getNroSerie() != null) {
//                    row.getCell(counter).setCellStyle(styles.get("cell"));
//                    row.getCell(counter).setCellValue("");
//                    counter++;
//                } else {
//                    row.getCell(counter).setCellStyle(styles.get("cell"));
//                    counter++;
//                }
              //RESULTADO
                if (obj.getResultado() != null) {
                	String resultado = "";
                	if (obj.getResultado().toUpperCase().equals("A")) {
                		resultado = "APROBADO";
                	}else if (obj.getResultado().toUpperCase().equals("R")) {
                		resultado = "RECHAZADO";
                	}else if (obj.getResultado().toUpperCase().equals("C")) {
                		resultado = "CONDENADO";
                	}else 
                		resultado = obj.getResultado();
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(resultado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
              //CODIGO DE CERTIFICACION
                if (obj.getNroCertificado() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    row.getCell(counter).setCellValue(obj.getNroCertificado());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell_va"));
                    counter++;
                }
                //FECHA EMISION CERTIFICADO
                  if (obj.getFechaEmisionCertificado() != null) {
                	  String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaEmisionCertificado());
                      row.getCell(counter).setCellStyle(styles.get("cell_va"));
                      row.getCell(counter).setCellValue(date);
                      counter++;
                  } else {
                      row.getCell(counter).setCellStyle(styles.get("cell_va"));
                      counter++;
                  }
                //INSPECTOR
                  if (obj.getInspector() != null) {
                      row.getCell(counter).setCellStyle(styles.get("cell_va"));
                      row.getCell(counter).setCellValue(obj.getInspector());
                      counter++;
                  } else {
                      row.getCell(counter).setCellStyle(styles.get("cell_va"));
                      counter++;
                  }
                //FECHA DE PROXIMA REPRUEBA
                  if (obj.getFechaProximaReprueba() != null) {
                	  String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaProximaReprueba());
                      row.getCell(counter).setCellStyle(styles.get("cell_va"));
                      row.getCell(counter).setCellValue(date);
                      counter++;
                  } else {
                      row.getCell(counter).setCellStyle(styles.get("cell_va"));
                      counter++;
                  }            	
            	tanqueClFillValuesRow++;
            }
			return true;
		} catch (Exception e) {
			LOG.info("Error generando excel: " + e.getMessage());
	    	return false;
		}
    }
    
    private boolean generatePHEquipos(){
    	try {    		
    		//PH - EQUIPOS SHEET
            XSSFSheet PHEquiposSheet = wb.createSheet(PH_EQUIPOS_SHEET);
            // Header row
            XSSFRow PHEquiposHeaderRow = PHEquiposSheet.createRow(0);
            PHEquiposHeaderRow.setHeightInPoints(20);
            XSSFCell PHEquiposHeaderCell;
            
            for (int i = 0; i < PHEquiposHEADER.length; i++) {
            	PHEquiposHeaderCell = PHEquiposHeaderRow.createCell(i);
            	PHEquiposHeaderCell.setCellValue(PHEquiposHEADER[i]);
            	PHEquiposHeaderCell.setCellStyle(styles.get("header"));
            	PHEquiposSheet.autoSizeColumn(i);
                int getColumnWidth = PHEquiposSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                	PHEquiposSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                    case 2:
                    	PHEquiposSheet.setColumnWidth(i, 9000);
                        break;
                }
            }
            // Values row
            int tanqueClValuesRow = 1;
            for (int i = 0; i < exportarPHEquipos.size(); i++) {
                XSSFRow row = PHEquiposSheet.createRow(tanqueClValuesRow);
                for (int i2 = 0; i2 < PHEquiposHEADER.length; i2++) {
                    row.createCell(i2);
                }
                tanqueClValuesRow++;
            }
            // Fill values row
            int tanqueClFillValuesRow = 1;
            for(ExportarPHEquiposDTO obj : exportarPHEquipos){
            	
                XSSFRow row = PHEquiposSheet.getRow(tanqueClFillValuesRow);
                int counter = 0;
                
             // NUMERO SOLICITUD
                if (obj.getNroSolicitudUS() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroSolicitudUS());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // ESTADO
                if (obj.getEstado() != null) {
                	String estado = "";
                	if (obj.getEstado().toUpperCase().equals("F")){
                		estado = "FINALIZADO";
                	}else if(obj.getEstado().toUpperCase().equals("I")) {
                		estado = "PRUEBA CONCLUIDA";
                	}else
                		estado = obj.getEstado();
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(estado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // FECHA INICIO
                if (obj.getFechaInicio() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaInicio());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             //HORA INICIO
                if (obj.getHoraInicio() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraInicio());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //FECHA FIN
                if (obj.getFechaFin() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaFin());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
              //HORA FIN
                if (obj.getHoraFin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraFin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // Codigo osinergmin
                if (obj.getCodigoOsinergmin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCodigoOsinergmin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // Razon Social
                if (obj.getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //DEPARTAMENTO
                if (obj.getDepartamento() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDepartamento());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                } 
                // Provincia
                if (obj.getProvincia() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getProvincia());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Distrito
                if (obj.getDistrito() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDistrito());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //ORGANISMO DE INSPECCION
                if (obj.getEmpresaAcreditada() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getEmpresaAcreditada());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                //TIPO DE EQUIPO
                if (obj.getTipoEquipo() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getTipoEquipo());
                    counter++;
                } else {
                  row.getCell(counter).setCellStyle(styles.get("cell"));
                  counter++;
                }
                //EQUIPO
                if (obj.getEquipo() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getEquipo());
                    counter++;
                  } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                  }

                //COMPONENTE USO EN STE
                if (obj.getComponente() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getComponente());
                    counter++;
                  } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                  }               
                tanqueClFillValuesRow++;
            }
			
    		return true;
		} catch (Exception e) {
            LOG.error("Error - ExportarExcel - generatePruebaHermeticidadSheets " + e);
            return false;
		}
    	
    }
    
    private boolean generatePruebaHermeticidadSheets(){
    	Log.info("generatePruebaHermeticidadSheets");
    	
    	try {
    		
    		//PBA HERMETICIDAD SHEET
            XSSFSheet PbaHermeticidadSheet = wb.createSheet(PRUEBAS_HERMETICIDAD_SHEET);
            // Header row
            XSSFRow PbaHermeticidadHeaderRow = PbaHermeticidadSheet.createRow(0);
            PbaHermeticidadHeaderRow.setHeightInPoints(20);
            XSSFCell pbaHermeticidadHeaderCell;
            
            for (int i = 0; i < pbaHermeticidadHeaders.length; i++) {
            	pbaHermeticidadHeaderCell = PbaHermeticidadHeaderRow.createCell(i);
            	pbaHermeticidadHeaderCell.setCellValue(pbaHermeticidadHeaders[i]);
            	pbaHermeticidadHeaderCell.setCellStyle(styles.get("header"));
            	PbaHermeticidadSheet.autoSizeColumn(i);
                int getColumnWidth = PbaHermeticidadSheet.getColumnWidth(i);
                if (getColumnWidth < 6000) {
                	PbaHermeticidadSheet.setColumnWidth(i, 6000);
                }
                switch (i) {
                    case 2:
                    	PbaHermeticidadSheet.setColumnWidth(i, 9000);
                        break;
                }
            }
            // Values row
            int tanqueClValuesRow = 1;
            for (int i = 0; i < exportarPruebaHermeticidad.size(); i++) {
                XSSFRow row = PbaHermeticidadSheet.createRow(tanqueClValuesRow);
                for (int i2 = 0; i2 < pbaHermeticidadHeaders.length; i2++) {
                    row.createCell(i2);
                }
                tanqueClValuesRow++;
            }
            // Fill values row
            int tanqueClFillValuesRow = 1;
            for(ExportarPruebaHermeticidadDTO obj : exportarPruebaHermeticidad){
            	
                XSSFRow row = PbaHermeticidadSheet.getRow(tanqueClFillValuesRow);
                int counter = 0;
                                
                // Codigo osinergmin
                if (obj.getCodigoOsinergmin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCodigoOsinergmin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Registro hidrocarburo
                if (obj.getRegistroHidrocarburo() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRegistroHidrocarburo());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // RazonSocial
                if (obj.getRazonSocial() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getRazonSocial());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Actividad y/o agente
                if (obj.getActividad() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getActividad());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // NUMERO DE SOLICITUD
                if (obj.getNroSolicitudUnidadSupervisa() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNroSolicitudUnidadSupervisa());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // NUMERO TANQUE - SERIE
                if (obj.getNumeroTanque() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNumeroTanque());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // NUMERO COMPARTIMIENTO - SERIE
                if (obj.getNumeroCompartimiento() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNumeroCompartimiento());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // PRODUCTO
                if (obj.getProducto() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getProducto());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // CAPACIDAD
                if (obj.getCapacidad() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCapacidad());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // ESTADO - SOLICITUD
                if (obj.getEstado() != null) {
                	String estado = "";
                	if (obj.getEstado().toUpperCase().equals("F")) {
                		estado = "FINALIZADO";
                	}else if (obj.getEstado().toUpperCase().equals("P")) {
                		estado = "PROGRAMADO";
                	}else if (obj.getEstado().toUpperCase().equals("E")) {
                		estado = "EN REGISTRO";
                	}else if (obj.getEstado().toUpperCase().equals("C")) {
                		estado = "CANCELADO";
                    }else if (obj.getEstado().toUpperCase().equals("I")) {
                        estado = "PRUEBA CONCLUIDA";
                    }else if (obj.getEstado().toUpperCase().equals("R")) {
                        estado = "REPROGRAMADO";
                	}else 
                		estado = obj.getEstado();
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(estado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // FECHA SOLICITUD
                if (obj.getFechaSolicitud() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaSolicitud());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // FECHA PROGRAMADA
                if (obj.getFechaProgramada() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaProgramada());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             // FECHA INICIO
                if (obj.getFechaInicio() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaInicio());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
             //HORA INICIO
                if (obj.getHoraInicio() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraInicio());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //FECHA FIN
                if (obj.getFechaFin() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaFin());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                
              //HORA FIN
                if (obj.getHoraFin() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getHoraFin());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //HORA FIN
                if (obj.getFechaFinResultado() != null) {
                	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaFinResultado());
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(date);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //RESULTADO
                if (obj.getResultadoPrueba() != null) {
                	String resultado = "";
                	if (obj.getResultadoPrueba().toUpperCase().equals("A")) {
                		resultado = "HERMETICO";
                	}else if (obj.getResultadoPrueba().toUpperCase().equals("N")) {
                		resultado = "NO HERMETICO";
                	}else if (obj.getResultadoPrueba().toUpperCase().equals("I")) {
                		resultado = "PRUEBA INCOMPLETA";
                	}else
                		resultado = obj.getResultadoPrueba();
                	
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(resultado);
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //RESULTADO COMPARTIMIENTO
                if (obj.getFlagResultadoCompartimiento() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                	if (obj.getFlagResultadoCompartimiento().toUpperCase().equals("C"))
                		row.getCell(counter).setCellValue("CON FUGA");
                	if (obj.getFlagResultadoCompartimiento().toUpperCase().equals("S"))
                		row.getCell(counter).setCellValue("SIN FUGA");
                	if (obj.getFlagResultadoCompartimiento().toUpperCase().equals("N"))
                		row.getCell(counter).setCellValue("NO APLICA");
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //RESULTADO TUBERIA
                if (obj.getFlagResultadoTuberia() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                	if (obj.getFlagResultadoTuberia().toUpperCase().equals("C"))
                		row.getCell(counter).setCellValue("CON FUGA");
                	if (obj.getFlagResultadoTuberia().toUpperCase().equals("S"))
                		row.getCell(counter).setCellValue("SIN FUGA");
                	if (obj.getFlagResultadoTuberia().toUpperCase().equals("N"))
                		row.getCell(counter).setCellValue("NO APLICA");
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //NUMERO CERTIFICAD
                if (obj.getNumeroCertificado() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNumeroCertificado());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //NUMERO INFORME
                if (obj.getNumeroInforme() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getNumeroInforme());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //SUSPENDE SCOP
//                if (obj.getNumeroInforme() != null) {
//                	row.getCell(counter).setCellStyle(styles.get("cell"));
//                    row.getCell(counter).setCellValue("SUSPENDE SCOP");
//                    counter++;
//                } else {
//                    row.getCell(counter).setCellStyle(styles.get("cell"));
//                    counter++;
//                }
              //CANTIDAD DE REPROGRAMACIONES
                if (obj.getCantReprogramaciones() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getCantReprogramaciones());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //ORGANISMO DE INSPECCION
                if (obj.getEmpresaAcreditada() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getEmpresaAcreditada());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
              //DEPARTAMENTO
                if (obj.getDepartamento() != null) {
                	row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDepartamento());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                } 
                // Provincia
                if (obj.getProvincia() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getProvincia());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // Distrito
                if (obj.getDistrito() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDistrito());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }
                // DIRECCION UNIDAD OPERATIVA
                if (obj.getDireccionOperativa() != null) {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    row.getCell(counter).setCellValue(obj.getDireccionOperativa());
                    counter++;
                } else {
                    row.getCell(counter).setCellStyle(styles.get("cell"));
                    counter++;
                }     
                tanqueClFillValuesRow++;
            }
    		return true;
		} catch (Exception ex) {
            LOG.error("Error - ExportarExcel - generatePruebaHermeticidadSheets " + ex.getMessage());
            return false;
		}
    }

    private boolean generateTanquesClSheets() {
        try {
            LOG.info("Tanques CL - Generacion de Excel");
            XSSFSheet tanquesClSheet = wb.createSheet("TANQUES_CL");

            // Crear encabezado
            XSSFRow headerRow = tanquesClSheet.createRow(0);
            headerRow.setHeightInPoints(20);
            for (int i = 0; i < TanqueCLHeader.length; i++) {
                XSSFCell cell = headerRow.createCell(i);
                cell.setCellValue(TanqueCLHeader[i]);
                cell.setCellStyle(styles.get("header"));
                tanquesClSheet.autoSizeColumn(i);
                int width = tanquesClSheet.getColumnWidth(i);
                if (width < 6000) {
                    tanquesClSheet.setColumnWidth(i, 6000);
                }
            }

            // Crear y llenar filas
            int rowIndex = 1;
            for (ExportarExcelTanquesClDTO dto : exportarExcelTanquesCl) {
                XSSFRow row = tanquesClSheet.createRow(rowIndex);
                int col = 0;

                XSSFCell cell;

                // NUMERO SERIE
                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getNumeroSerie() != null ? dto.getNumeroSerie() : "");

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getCodigoOsinergmin() != null ? dto.getCodigoOsinergmin() : "");

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getNombreUnidad() != null ? dto.getNombreUnidad() : "");

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getRazonSocial() != null ? dto.getRazonSocial() : "");

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getNumeroRegistroHidrocarburo() != null ? dto.getNumeroRegistroHidrocarburo() : "");

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getAnioFabricacion() != null ? dto.getAnioFabricacion() : 0); // Asigna 0 si es null

                // NOMBRE FABRICANTE
                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getNombreFabricante() != null ? dto.getNombreFabricante() : "");

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getMesFabricacion() != null ? dto.getMesFabricacion() : "");

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getTipoInstalacion() != null ? dto.getTipoInstalacion() : "");

                // MATERIAL
                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getMaterial() != null ? dto.getMaterial() : "");

                // CAPACIDAD TANQUE
                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getCapacidadTanque() != null ? dto.getCapacidadTanque() : 0.0); // Si es null, asigna 0.0

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getNumeroTanque() != null ? dto.getNumeroTanque() : "");

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getNumeroCopartimiento() != null ? dto.getNumeroCopartimiento() : "");

                // CAPACIDAD COMPARTIMIENTO
                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getCapacidadCompartimiento() != null ? dto.getCapacidadCompartimiento() : 0.0);

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getfProxPruebHermeticidad() != null ? formatDate(dto.getfProxPruebHermeticidad()) : "");

                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getDireccionCompleta() != null ? dto.getDireccionCompleta() : "");

                // DEPARTAMENTO
                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getDepartamento() != null ? dto.getDepartamento() : "");

                // PROVINCIA
                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getProvincia() != null ? dto.getProvincia() : "");

                // DISTRITO
                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getDistrito() != null ? dto.getDistrito() : "");

                // ESTADO TANQUE
                cell = row.createCell(col++);
                cell.setCellStyle(styles.get("cell"));
                cell.setCellValue(dto.getEstadoTanque() != null ? dto.getEstadoTanque() : "");

                rowIndex++;
            }

            return true;

        } catch (Exception e) {
            LOG.error("Error generando Excel Tanques CL: " + e.getMessage(), e);
            return false;
        }
    }


    private String formatDate(Date date) {
        return new SimpleDateFormat("dd-MM-yyyy").format(date);
    }

    
    private void generateTanqueClSheet(List<ExportarExcelDTO> exportarExcelDtoLst) {
        // Agente Sheet
        XSSFSheet tanqueClSheet = wb.createSheet(TANQUE_CL_SHEET);
        // Header row
        XSSFRow agenteHeaderRow = tanqueClSheet.createRow(0);
        agenteHeaderRow.setHeightInPoints(20);
        XSSFCell agenteHeaderCell;
        for (int i = 0; i < tanqueClHeaders.length; i++) {
            agenteHeaderCell = agenteHeaderRow.createCell(i);
            agenteHeaderCell.setCellValue(tanqueClHeaders[i]);
            agenteHeaderCell.setCellStyle(styles.get("header"));
            tanqueClSheet.autoSizeColumn(i);
            int getColumnWidth = tanqueClSheet.getColumnWidth(i);
            if (getColumnWidth < 6000) {
                tanqueClSheet.setColumnWidth(i, 6000);
            }
            switch (i) {
                case 2:
                    tanqueClSheet.setColumnWidth(i, 9000);
                    break;
            }
        }
        // Values row
        int tanqueClValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = tanqueClSheet.createRow(tanqueClValuesRow);
            for (int i2 = 0; i2 < tanqueClHeaders.length; i2++) {
                row.createCell(i2);
            }
            tanqueClValuesRow++;
        }
        // Fill values row
        int tanqueClFillValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = tanqueClSheet.getRow(tanqueClFillValuesRow);
            int counter = 0;
            // Codigo osinergmin
            if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Registro hidrocarburo
            if (exportarExcelDtoLst.get(i).getRegistroHidrocarburo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRegistroHidrocarburo());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // RazonSocial
            if (exportarExcelDtoLst.get(i).getRazonSocial() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRazonSocial());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Actividad y/o agente
            if (exportarExcelDtoLst.get(i).getActividad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getActividad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Departamento
            if (exportarExcelDtoLst.get(i).getDepartamento() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDepartamento());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Provincia
            if (exportarExcelDtoLst.get(i).getProvincia() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getProvincia());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Distrito
            if (exportarExcelDtoLst.get(i).getDistrito() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDistrito());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }       
            // Direccion de unidad operativa
            if (exportarExcelDtoLst.get(i).getDireccionOperativa() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDireccionOperativa());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            } 
            // Numero
            if (exportarExcelDtoLst.get(i).getNumero() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumero().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero serie
            if (exportarExcelDtoLst.get(i).getNumeroSerie() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroSerie().toUpperCase());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Mes de fabricacion
            if (exportarExcelDtoLst.get(i).getMesFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getMesFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Anio de fabricacion
            if (exportarExcelDtoLst.get(i).getAnioFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getAnioFabricacion().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Nombre fabricante
            if (exportarExcelDtoLst.get(i).getNombreFabricante() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNombreFabricante());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Tipo instalacion
            if (exportarExcelDtoLst.get(i).getTipoInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoInstalacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Capacidad total
            if (exportarExcelDtoLst.get(i).getCapacidadTotal() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCapacidadTotal().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Cantidad de compartimientos
            if (exportarExcelDtoLst.get(i).getCantidadCompartimentos() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCantidadCompartimentos().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Producto
            if (exportarExcelDtoLst.get(i).getProducto() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getProducto());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Capacidad de compartimiento
            if (exportarExcelDtoLst.get(i).getCapacidad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCapacidad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Material
            if (exportarExcelDtoLst.get(i).getMaterial() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getMaterial());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de ultima prueba hermeticidad
            if (exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad() != null) {
            	//String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaUlitimaPruebaHermeticidad());
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de proxima prueba hermeticidad
            if (exportarExcelDtoLst.get(i).getFechaProximaPruebaHermeticidad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaProximaPruebaHermeticidad().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Estado
            if (exportarExcelDtoLst.get(i).getTipoEstado() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoEstado());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            tanqueClFillValuesRow++;
        }
    }

    private void generateCilindroGlpSheet(List<ExportarExcelDTO> exportarExcelDtoLst) {
        // Agente Sheet
        XSSFSheet cilindroGlpSheet = wb.createSheet(CILINDRO_GLP_SHEET);
        // Header row
        XSSFRow cilindroGlpHeaderRow = cilindroGlpSheet.createRow(0);
        cilindroGlpHeaderRow.setHeightInPoints(20);
        XSSFCell cilindroGlpHeaderCell;
        for (int i = 0; i < cilindroGlpHeaders.length; i++) {
            cilindroGlpHeaderCell = cilindroGlpHeaderRow.createCell(i);
            cilindroGlpHeaderCell.setCellValue(cilindroGlpHeaders[i]);
            cilindroGlpHeaderCell.setCellStyle(styles.get("header"));
            cilindroGlpSheet.autoSizeColumn(i);
            int getColumnWidth = cilindroGlpSheet.getColumnWidth(i);
            if (getColumnWidth < 6000) {
                cilindroGlpSheet.setColumnWidth(i, 6000);
            }
            switch (i) {
                case 2:
                    cilindroGlpSheet.setColumnWidth(i, 16000);
                    break;
                case 4:
                    cilindroGlpSheet.setColumnWidth(i, 9000);
                        break;
            }
        }
        // Values row
        int cilindroGlpValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = cilindroGlpSheet.createRow(cilindroGlpValuesRow);
            for (int i2 = 0; i2 < cilindroGlpHeaders.length; i2++) {
                row.createCell(i2);
            }
            cilindroGlpValuesRow++;
        }
        // Fill values row
        int cilindroGlpFillValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = cilindroGlpSheet.getRow(cilindroGlpFillValuesRow);
            int counter = 0;
            // Codigo osinergmin
            if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Registro hidrocarburo
            if (exportarExcelDtoLst.get(i).getRegistroHidrocarburo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRegistroHidrocarburo());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Actividad y/o agente
            if (exportarExcelDtoLst.get(i).getActividad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getActividad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero de rack
            if (exportarExcelDtoLst.get(i).getNumeroRack() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroRack());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Tipo de cilindro
            if (exportarExcelDtoLst.get(i).getTipoCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoCilindro());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Cantidad de cilindros
            if (exportarExcelDtoLst.get(i).getCantidadCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCantidadCilindro());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Capacidad total
            if (exportarExcelDtoLst.get(i).getCapacidad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCapacidad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            cilindroGlpFillValuesRow++;
        }
    }

    private void generateTanqueGlpSheet(List<ExportarExcelDTO> exportarExcelDtoLst) {
        // Sheet
        XSSFSheet tanqueGlpSheet = wb.createSheet(PRUEBA_TANQUE_GLP_SHEET);
        // Header row
        XSSFRow tanqueGlpHeaderRow = tanqueGlpSheet.createRow(0);
        tanqueGlpHeaderRow.setHeightInPoints(20);
        XSSFCell tanqueGlpHeaderCell;
        for (int i = 0; i < tanqueGlpHeaders.length; i++) {
            tanqueGlpHeaderCell = tanqueGlpHeaderRow.createCell(i);
            tanqueGlpHeaderCell.setCellValue(tanqueGlpHeaders[i]);
            tanqueGlpHeaderCell.setCellStyle(styles.get("header"));
            tanqueGlpSheet.autoSizeColumn(i);
            int getColumnWidth = tanqueGlpSheet.getColumnWidth(i);
            if (getColumnWidth < 6000) {
                tanqueGlpSheet.setColumnWidth(i, 6000);
            }
            switch (i) {
                case 2:
                    tanqueGlpSheet.setColumnWidth(i, 9000);
                    break;
            }
//            LOG.info("generateTanqueGlpSheet(1): " + tanqueGlpHeaders[i]);
//            LOG.info("generateTanqueGlpSheet(2): " + tanqueGlpHeaders.length );
        }
        // Values row
        int tanqueGlpValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = tanqueGlpSheet.createRow(tanqueGlpValuesRow);
            for (int i2 = 0; i2 < tanqueGlpHeaders.length; i2++) {
                row.createCell(i2);
            }
            tanqueGlpValuesRow++;
        }
        // Fill values row
        int tanqueGlpFillValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = tanqueGlpSheet.getRow(tanqueGlpFillValuesRow);
            int counter = 0;
            // Codigo osinergmin
            if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Registro hidrocarburo
            if (exportarExcelDtoLst.get(i).getRegistroHidrocarburo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRegistroHidrocarburo());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Razon Social
            if (exportarExcelDtoLst.get(i).getRazonSocial() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRazonSocial());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }            
            // Actividad y/o agente
            if (exportarExcelDtoLst.get(i).getActividad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getActividad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Departamento
            if (exportarExcelDtoLst.get(i).getDepartamento() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDepartamento());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Provincia
            if (exportarExcelDtoLst.get(i).getProvincia() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getProvincia());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Distrito
            if (exportarExcelDtoLst.get(i).getDistrito() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDistrito());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }       
            // Direccion de unidad operativa
            if (exportarExcelDtoLst.get(i).getDireccionOperativa() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDireccionOperativa());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            } 
            // Numero
            if (exportarExcelDtoLst.get(i).getNumero() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumero().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero serie
            if (exportarExcelDtoLst.get(i).getNumeroSerie() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroSerie().toUpperCase());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Mes de fabricacion
            if (exportarExcelDtoLst.get(i).getMesFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getMesFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Anio de fabricacion
            if (exportarExcelDtoLst.get(i).getAnioFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getAnioFabricacion().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Nombre de fabricante
            if (exportarExcelDtoLst.get(i).getNombreFabricante() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNombreFabricante());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de instalacion
            if (exportarExcelDtoLst.get(i).getFechaInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaInstalacion().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Capacidad
            if (exportarExcelDtoLst.get(i).getCapacidadTotal() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCapacidadTotal().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Tipo de tanque
            if (exportarExcelDtoLst.get(i).getTipoTanque() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoTanque());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Tipo de acero
            if (exportarExcelDtoLst.get(i).getTipoAcero() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoAcero());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Tipo de instalacion
            if (exportarExcelDtoLst.get(i).getTipoInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoInstalacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Norma de disenio
            if (exportarExcelDtoLst.get(i).getNormaDisenio() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNormaDisenio());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // % de radiografiado
            if (exportarExcelDtoLst.get(i).getPorcentajeRadiografiado() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPorcentajeRadiografiado().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Presion de prueba hidrostatica
            if (exportarExcelDtoLst.get(i).getPresionPruebaHidrostat() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPresionPruebaHidrostat().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Max presion de trabajo admisible
            if (exportarExcelDtoLst.get(i).getMaxPresionTrabajoAdmisible() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getMaxPresionTrabajoAdmisible().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de certificacion
            if (exportarExcelDtoLst.get(i).getFechaCertificacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaCertificacion().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Certificado por
            if (exportarExcelDtoLst.get(i).getEmpresaCertificadora() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaCertificadora());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Nombre certificador
            if (exportarExcelDtoLst.get(i).getNombreCertificador() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNombreCertificador());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero de certificado
            if (exportarExcelDtoLst.get(i).getNumeroCertificado() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroCertificado());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Estado
            if (exportarExcelDtoLst.get(i).getTipoEstado() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoEstado());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de ultima inspeccion Interna
            if (exportarExcelDtoLst.get(i).getAnioInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue("fecha inspeccion interna");
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            //inspeccion Interna realizada
            if (exportarExcelDtoLst.get(i).getAnioInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue("inspeccion interna Realizada");
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            //Fecha de ultima inspeccion externa
            if (exportarExcelDtoLst.get(i).getAnioInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue("Fecha de ultima inspeccion externa");
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            //Inspeccion externa realizada
            if (exportarExcelDtoLst.get(i).getAnioInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue("Inspeccion externa realizada");
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            
            tanqueGlpFillValuesRow++;
        }
    }

    private void generateCilindroClSheet(List<ExportarExcelDTO> exportarExcelDtoLst) {
        // Sheet
        XSSFSheet cilindroClSheet = wb.createSheet(CILINDRO_CL_SHEET);
        // Header row
        XSSFRow cilindroClHeaderRow = cilindroClSheet.createRow(0);
        cilindroClHeaderRow.setHeightInPoints(20);
        XSSFCell cilindroClHeaderCell;
        for (int i = 0; i < cilindroClHeaders.length; i++) {
            cilindroClHeaderCell = cilindroClHeaderRow.createCell(i);
            cilindroClHeaderCell.setCellValue(cilindroClHeaders[i]);
            cilindroClHeaderCell.setCellStyle(styles.get("header"));
            cilindroClSheet.autoSizeColumn(i);
            int getColumnWidth = cilindroClSheet.getColumnWidth(i);
            if (getColumnWidth < 6000) {
                cilindroClSheet.setColumnWidth(i, 6000);
            }
            switch (i) {
                case 2:
                    cilindroClSheet.setColumnWidth(i, 14000);
                    break;
                case 5:
                    cilindroClSheet.setColumnWidth(i, 9000);
                    break;
            }
        }
        // Values row
        int cilindroClValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = cilindroClSheet.createRow(cilindroClValuesRow);
            for (int i2 = 0; i2 < cilindroClHeaders.length; i2++) {
                row.createCell(i2);
            }
            cilindroClValuesRow++;
        }
        // Fill values row
        int cilindroClFillValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = cilindroClSheet.getRow(cilindroClFillValuesRow);
            int counter = 0;
            // Codigo osinergmin
            if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Registro hidrocarduro
            if (exportarExcelDtoLst.get(i).getRegistroHidrocarburo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRegistroHidrocarburo());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Actividad y/o agente
            if (exportarExcelDtoLst.get(i).getActividad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getActividad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero
            if (exportarExcelDtoLst.get(i).getNumero() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumero().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Capacidad de cilindro
            if (exportarExcelDtoLst.get(i).getCapacidadCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCapacidadCilindro().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Producto
            if (exportarExcelDtoLst.get(i).getProducto() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getProducto());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Estado
            if (exportarExcelDtoLst.get(i).getTipoEstado() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoEstado());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            cilindroClFillValuesRow++;
        }
    }
    private void generateCilindroGnvSheet(List<ExportarExcelDTO> exportarExcelDtoLst) {
        // Sheet
        XSSFSheet cilindroGncSheet = wb.createSheet(CILINDRO_GNC_SHEET);
        // Header row
        XSSFRow cilindroGncHeaderRow = cilindroGncSheet.createRow(0);
        cilindroGncHeaderRow.setHeightInPoints(20);
        XSSFCell cilindroGncHeaderCell;
        for (int i = 0; i < cilindroGncHeaders.length; i++) {
            cilindroGncHeaderCell = cilindroGncHeaderRow.createCell(i);
            cilindroGncHeaderCell.setCellValue(cilindroGncHeaders[i]);
            cilindroGncHeaderCell.setCellStyle(styles.get("header"));
            cilindroGncSheet.autoSizeColumn(i);
            int getColumnWidth = cilindroGncSheet.getColumnWidth(i);
            if (getColumnWidth < 6000) {
                cilindroGncSheet.setColumnWidth(i, 6000);
            }
            switch (i) {
                case 2:
                    cilindroGncSheet.setColumnWidth(i, 9000);
                    break;
            }
        }
        // Values row
        int cilindroGncValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = cilindroGncSheet.createRow(cilindroGncValuesRow);
            for (int i2 = 0; i2 < cilindroGncHeaders.length; i2++) {
                row.createCell(i2);
            }
            cilindroGncValuesRow++;
        }
        // Fill values row
        int cilindroGncFillValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = cilindroGncSheet.getRow(cilindroGncFillValuesRow);
            int counter = 0;
            // Codigo osinergmin
            if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Registro hidrocarduro
            if (exportarExcelDtoLst.get(i).getRegistroHidrocarburo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRegistroHidrocarburo());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Razon Social
            if (exportarExcelDtoLst.get(i).getRazonSocial() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRazonSocial());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Actividad y/o agente
            if (exportarExcelDtoLst.get(i).getActividad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getActividad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
         // Departamento
            if (exportarExcelDtoLst.get(i).getDepartamento() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDepartamento());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Provincia
            if (exportarExcelDtoLst.get(i).getProvincia() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getProvincia());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Distrito
            if (exportarExcelDtoLst.get(i).getDistrito() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDistrito());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }       
            // Direccion de unidad operativa
            if (exportarExcelDtoLst.get(i).getDireccionOperativa() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDireccionOperativa());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            } 
            // Numero
            if (exportarExcelDtoLst.get(i).getNumero() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumero().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero modulo
            if (exportarExcelDtoLst.get(i).getNumeroModulo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroModulo().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero serie
            if (exportarExcelDtoLst.get(i).getNumeroSerie() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroSerie().toUpperCase());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de instalacion
            if (exportarExcelDtoLst.get(i).getFechaInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaInstalacion().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Mes de fabricacion
            if (exportarExcelDtoLst.get(i).getMesFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getMesFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Anio de fabricacion
            if (exportarExcelDtoLst.get(i).getAnioFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getAnioFabricacion().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Pais de fabricacion
            if (exportarExcelDtoLst.get(i).getPaisFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPaisFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Tipo de cilindro
            if (exportarExcelDtoLst.get(i).getTipoCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoCilindro());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Capacidad de cilindro
            if (exportarExcelDtoLst.get(i).getCapacidadCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCapacidadCilindro().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Empresa certificadora
            if (exportarExcelDtoLst.get(i).getEmpresaCertificadora() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaCertificadora());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Norma de disenio
            if (exportarExcelDtoLst.get(i).getNormaDisenio() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNormaDisenio());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Empresa certificadora de reprueba
            if (exportarExcelDtoLst.get(i).getEmpresaCertificadoraReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaCertificadoraReprueba());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de reprueba
            if (exportarExcelDtoLst.get(i).getFechaReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaReprueba().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Presion de reprueba
            if (exportarExcelDtoLst.get(i).getPresionReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPresionReprueba().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Resultado de reprueba
            if (exportarExcelDtoLst.get(i).getTipoResultadoReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoResultadoReprueba());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha ultima Reprueba
            if (exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha proxima reprueba
            if (exportarExcelDtoLst.get(i).getFechaProximaReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaProximaReprueba().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Estado
            if (exportarExcelDtoLst.get(i).getTipoEstado() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoEstado());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            cilindroGncFillValuesRow++;
        }
    }
    private void generateCilindroGncSheet(List<ExportarExcelDTO> exportarExcelDtoLst) {
        // Sheet
        XSSFSheet cilindroGncSheet = wb.createSheet(CILINDRO_GNC_SHEET);
        // Header row
        XSSFRow cilindroGncHeaderRow = cilindroGncSheet.createRow(0);
        cilindroGncHeaderRow.setHeightInPoints(20);
        XSSFCell cilindroGncHeaderCell;
        for (int i = 0; i < cilindroGncHeaders.length; i++) {
            cilindroGncHeaderCell = cilindroGncHeaderRow.createCell(i);
            cilindroGncHeaderCell.setCellValue(cilindroGncHeaders[i]);
            cilindroGncHeaderCell.setCellStyle(styles.get("header"));
            cilindroGncSheet.autoSizeColumn(i);
            int getColumnWidth = cilindroGncSheet.getColumnWidth(i);
            if (getColumnWidth < 6000) {
                cilindroGncSheet.setColumnWidth(i, 6000);
            }
            switch (i) {
                case 2:
                    cilindroGncSheet.setColumnWidth(i, 9000);
                    break;
            }
        }
        // Values row
        int cilindroGncValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = cilindroGncSheet.createRow(cilindroGncValuesRow);
            for (int i2 = 0; i2 < cilindroGncHeaders.length; i2++) {
                row.createCell(i2);
            }
            cilindroGncValuesRow++;
        }
        // Fill values row
        int cilindroGncFillValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = cilindroGncSheet.getRow(cilindroGncFillValuesRow);
            int counter = 0;
            // Codigo osinergmin
            if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Registro hidrocarduro
            if (exportarExcelDtoLst.get(i).getRegistroHidrocarburo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRegistroHidrocarburo());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Razon Social
            if (exportarExcelDtoLst.get(i).getRazonSocial() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRazonSocial());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Actividad y/o agente
            if (exportarExcelDtoLst.get(i).getActividad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getActividad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
         // Departamento
            if (exportarExcelDtoLst.get(i).getDepartamento() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDepartamento());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Provincia
            if (exportarExcelDtoLst.get(i).getProvincia() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getProvincia());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Distrito
            if (exportarExcelDtoLst.get(i).getDistrito() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDistrito());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }       
            // Direccion de unidad operativa
            if (exportarExcelDtoLst.get(i).getDireccionOperativa() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDireccionOperativa());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            } 
            // Numero
            if (exportarExcelDtoLst.get(i).getNumero() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumero().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero modulo
            if (exportarExcelDtoLst.get(i).getNumeroModulo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroModulo().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero serie
            if (exportarExcelDtoLst.get(i).getNumeroSerie() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroSerie().toUpperCase());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de instalacion
            if (exportarExcelDtoLst.get(i).getFechaInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaInstalacion().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Mes de fabricacion
            if (exportarExcelDtoLst.get(i).getMesFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getMesFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Anio de fabricacion
            if (exportarExcelDtoLst.get(i).getAnioFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getAnioFabricacion().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Pais de fabricacion
            if (exportarExcelDtoLst.get(i).getPaisFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPaisFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Tipo de cilindro
            if (exportarExcelDtoLst.get(i).getTipoCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoCilindro());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Capacidad de cilindro
            if (exportarExcelDtoLst.get(i).getCapacidadCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCapacidadCilindro().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Empresa certificadora
            if (exportarExcelDtoLst.get(i).getEmpresaCertificadora() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaCertificadora());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Norma de disenio
            if (exportarExcelDtoLst.get(i).getNormaDisenio() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNormaDisenio());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Empresa certificadora de reprueba
            if (exportarExcelDtoLst.get(i).getEmpresaCertificadoraReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaCertificadoraReprueba());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de reprueba
            if (exportarExcelDtoLst.get(i).getFechaReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaReprueba().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Presion de reprueba
            if (exportarExcelDtoLst.get(i).getPresionReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPresionReprueba().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Resultado de reprueba
            if (exportarExcelDtoLst.get(i).getTipoResultadoReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoResultadoReprueba());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha ultima Reprueba
            if (exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha proxima reprueba
            if (exportarExcelDtoLst.get(i).getFechaProximaReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaProximaReprueba().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Estado
            if (exportarExcelDtoLst.get(i).getTipoEstado() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoEstado());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            cilindroGncFillValuesRow++;
        }
    }
    
    private void generateRepruebasCilindroGnvSheet(List<ExportarExcelDTO> exportarExcelDtoLst){
        // Sheet
        XSSFSheet repruebasCilindroGnvSheet = wb.createSheet(CILINDRO_GNV_SHEET);
        // Header row
        XSSFRow repruebasCilindroGnvHeaderRow = repruebasCilindroGnvSheet.createRow(0);
        repruebasCilindroGnvHeaderRow.setHeightInPoints(20);
        XSSFCell repruebasCilindroGnvHeaderCell;
        for (int i = 0; i < cilindroGnvHeaders.length; i++){
        	repruebasCilindroGnvHeaderCell = repruebasCilindroGnvHeaderRow.createCell(i);
        	repruebasCilindroGnvHeaderCell.setCellValue(cilindroGnvHeaders[i]);
        	repruebasCilindroGnvHeaderCell.setCellStyle(styles.get("header"));
        	repruebasCilindroGnvSheet.autoSizeColumn(i);
            int getColumnWidth = repruebasCilindroGnvSheet.getColumnWidth(i);
            if (getColumnWidth < 6000){
            	repruebasCilindroGnvSheet.setColumnWidth(i, 6000);
            }
            switch (i) {
                case 2:
                	repruebasCilindroGnvSheet.setColumnWidth(i, 9000);
                    break;
            }
        }
        // Values row
        int cilindroGnvValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = repruebasCilindroGnvSheet.createRow(cilindroGnvValuesRow);
            for (int i2 = 0; i2 < cilindroGnvHeaders.length; i2++) {
                row.createCell(i2);
            }
            cilindroGnvValuesRow++;
        }
        // Fill values row
        int cilindroGnvFillValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = repruebasCilindroGnvSheet.getRow(cilindroGnvFillValuesRow);
            int counter = 0;
            // Codigo osinergmin
            if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Registro hidrocarduro
            if (exportarExcelDtoLst.get(i).getRegistroHidrocarburo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRegistroHidrocarburo());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Razon Social
            if (exportarExcelDtoLst.get(i).getRazonSocial() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRazonSocial());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Actividad y/o agente
            if (exportarExcelDtoLst.get(i).getActividad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getActividad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
         // Departamento
            if (exportarExcelDtoLst.get(i).getDepartamento() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDepartamento());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Provincia
            if (exportarExcelDtoLst.get(i).getProvincia() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getProvincia());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Distrito
            if (exportarExcelDtoLst.get(i).getDistrito() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDistrito());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }       
            // Direccion de unidad operativa
            if (exportarExcelDtoLst.get(i).getDireccionOperativa() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDireccionOperativa());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            } 
            // Numero
            if (exportarExcelDtoLst.get(i).getNumero() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumero().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero modulo
            if (exportarExcelDtoLst.get(i).getNumeroModulo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroModulo().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero serie
            if (exportarExcelDtoLst.get(i).getNumeroSerie() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroSerie().toUpperCase());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de instalacion
            if (exportarExcelDtoLst.get(i).getFechaInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaInstalacion().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Mes de fabricacion
            if (exportarExcelDtoLst.get(i).getMesFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getMesFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Anio de fabricacion
            if (exportarExcelDtoLst.get(i).getAnioFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getAnioFabricacion().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Pais de fabricacion
            if (exportarExcelDtoLst.get(i).getPaisFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPaisFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Tipo de cilindro
            if (exportarExcelDtoLst.get(i).getTipoCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoCilindro());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Capacidad de cilindro
            if (exportarExcelDtoLst.get(i).getCapacidadCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCapacidadCilindro().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Empresa certificadora
            if (exportarExcelDtoLst.get(i).getEmpresaCertificadora() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaCertificadora());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Norma de disenio
            if (exportarExcelDtoLst.get(i).getNormaDisenio() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNormaDisenio());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Empresa certificadora de reprueba
            if (exportarExcelDtoLst.get(i).getEmpresaCertificadoraReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaCertificadoraReprueba());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de reprueba
            if (exportarExcelDtoLst.get(i).getFechaReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaReprueba().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Presion de reprueba
            if (exportarExcelDtoLst.get(i).getPresionReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPresionReprueba().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Resultado de reprueba
            if (exportarExcelDtoLst.get(i).getTipoResultadoReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoResultadoReprueba());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha ultima Reprueba
            if (exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha proxima reprueba
            if (exportarExcelDtoLst.get(i).getFechaProximaReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaProximaReprueba().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Estado
            if (exportarExcelDtoLst.get(i).getTipoEstado() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoEstado());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            cilindroGnvFillValuesRow++;
        }
    }

    private void generateRepruebasCilindroGncSheet(List<ExportarExcelDTO> exportarExcelDtoLst){
        // Sheet
        XSSFSheet repruebasCilindroGncSheet = wb.createSheet(CILINDRO_GNC_SHEET);
        // Header row
        XSSFRow repruebasCilindroGncHeaderRow = repruebasCilindroGncSheet.createRow(0);
        repruebasCilindroGncHeaderRow.setHeightInPoints(20);
        XSSFCell repruebasCilindroGncHeaderCell;
        for (int i = 0; i < cilindroGncHeaders.length; i++){
        	repruebasCilindroGncHeaderCell = repruebasCilindroGncHeaderRow.createCell(i);
        	repruebasCilindroGncHeaderCell.setCellValue(cilindroGncHeaders[i]);
        	repruebasCilindroGncHeaderCell.setCellStyle(styles.get("header"));
        	repruebasCilindroGncSheet.autoSizeColumn(i);
            int getColumnWidth = repruebasCilindroGncSheet.getColumnWidth(i);
            if (getColumnWidth < 6000){
            	repruebasCilindroGncSheet.setColumnWidth(i, 6000);
            }
            switch (i) {
                case 2:
                	repruebasCilindroGncSheet.setColumnWidth(i, 9000);
                    break;
            }
        }
        // Values row
        int cilindroGncValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = repruebasCilindroGncSheet.createRow(cilindroGncValuesRow);
            for (int i2 = 0; i2 < cilindroGnvHeaders.length; i2++) {
                row.createCell(i2);
            }
            cilindroGncValuesRow++;
        }
        // Fill values row
        int cilindroGncFillValuesRow = 1;
        for (int i = 0; i < exportarExcelDtoLst.size(); i++) {
            XSSFRow row = repruebasCilindroGncSheet.getRow(cilindroGncFillValuesRow);
            int counter = 0;
            // Codigo osinergmin
            if (exportarExcelDtoLst.get(i).getCodigoOsinermin() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCodigoOsinermin());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Registro hidrocarduro
            if (exportarExcelDtoLst.get(i).getRegistroHidrocarburo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRegistroHidrocarburo());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Razon Social
            if (exportarExcelDtoLst.get(i).getRazonSocial() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getRazonSocial());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Actividad y/o agente
            if (exportarExcelDtoLst.get(i).getActividad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getActividad());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
         // Departamento
            if (exportarExcelDtoLst.get(i).getDepartamento() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDepartamento());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Provincia
            if (exportarExcelDtoLst.get(i).getProvincia() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getProvincia());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Distrito
            if (exportarExcelDtoLst.get(i).getDistrito() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDistrito());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }       
            // Direccion de unidad operativa
            if (exportarExcelDtoLst.get(i).getDireccionOperativa() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getDireccionOperativa());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            } 
            // Numero
            if (exportarExcelDtoLst.get(i).getNumero() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumero().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero modulo
            if (exportarExcelDtoLst.get(i).getNumeroModulo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroModulo().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Numero serie
            if (exportarExcelDtoLst.get(i).getNumeroSerie() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNumeroSerie().toUpperCase());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de instalacion
            if (exportarExcelDtoLst.get(i).getFechaInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaInstalacion().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Mes de fabricacion
            if (exportarExcelDtoLst.get(i).getMesFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getMesFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Anio de fabricacion
            if (exportarExcelDtoLst.get(i).getAnioFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getAnioFabricacion().intValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Pais de fabricacion
            if (exportarExcelDtoLst.get(i).getPaisFabricacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPaisFabricacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Tipo de cilindro
            if (exportarExcelDtoLst.get(i).getTipoCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoCilindro());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Capacidad de cilindro
            if (exportarExcelDtoLst.get(i).getCapacidadCilindro() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getCapacidadCilindro().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Empresa certificadora
            if (exportarExcelDtoLst.get(i).getEmpresaCertificadora() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaCertificadora());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Norma de disenio
            if (exportarExcelDtoLst.get(i).getNormaDisenio() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getNormaDisenio());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Empresa certificadora de reprueba
            if (exportarExcelDtoLst.get(i).getEmpresaCertificadoraReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getEmpresaCertificadoraReprueba());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha de reprueba
            if (exportarExcelDtoLst.get(i).getFechaReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaReprueba().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Presion de reprueba
            if (exportarExcelDtoLst.get(i).getPresionReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getPresionReprueba().floatValue());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Resultado de reprueba
            if (exportarExcelDtoLst.get(i).getTipoResultadoReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoResultadoReprueba());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha ultima Reprueba
            if (exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaUlitimaPruebaHermeticidad().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Fecha proxima reprueba
            if (exportarExcelDtoLst.get(i).getFechaProximaReprueba() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getFechaProximaReprueba().toString());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            // Estado
            if (exportarExcelDtoLst.get(i).getTipoEstado() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                row.getCell(counter).setCellValue(exportarExcelDtoLst.get(i).getTipoEstado());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell"));
                counter++;
            }
            cilindroGncFillValuesRow++;
        }
    }
    
    private boolean generateInspeccionTanqueGnlSheets(){
        XSSFSheet sheet = wb.createSheet(INSPECCIONES_TANQUES_GNL_SHEET);
        XSSFRow headerRow = sheet.createRow(0);
        headerRow.setHeightInPoints(20);

        for (int i = 0; i < inspeccionTanqueGnlHeader.length; i++) {
        	XSSFCell headerCell = headerRow.createCell(i);
        	headerCell.setCellValue(inspeccionTanqueGnlHeader[i]);
        	headerCell.setCellStyle(styles.get("header"));
        	sheet.autoSizeColumn(i);
            int getColumnWidth = sheet.getColumnWidth(i);
            if (getColumnWidth < 6000) {
            	sheet.setColumnWidth(i, 6000);
            }
            switch (i) {
                case 2:
                	sheet.setColumnWidth(i, 9000);
                    break;
                case 3:
                	sheet.setColumnWidth(i, 15000);
                    break;
                case 8:
                	sheet.setColumnWidth(i, 9000);
                    break;
                case 9:
                	sheet.setColumnWidth(i, 20000);
                    break;
                default:
                	break;
            }
        }
        // Values row
        int tanqueClValuesRow = 1;
        for (int i = 0; i < exportarInspeccionTanqueGnl.size(); i++) {
            XSSFRow row = sheet.createRow(tanqueClValuesRow);
            for (int i2 = 0; i2 < inspeccionTanqueGnlHeader.length; i2++) {
                row.createCell(i2);
            }
            tanqueClValuesRow++;
        }
        // Fill values row
        int tanqueClFillValuesRow = 1;
        for(ExportarInspeccionTanqueGnlDTO obj : exportarInspeccionTanqueGnl){
        	
        	XSSFRow row = sheet.getRow(tanqueClFillValuesRow);
            int counter = 0;
            
         // Codigo osinergmin
            if (obj.getCodigoOsinergmin() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getCodigoOsinergmin());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
         // Registro hidrocarburo
            if (obj.getRegistroHidrocarburo() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getRegistroHidrocarburo());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            // RazonSocial
            if (obj.getRazonSocial() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getRazonSocial());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            // Actividad y/o agente
            if (obj.getAgenteInstalacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getAgenteInstalacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Departamento
            if (obj.getDepartamento() != null) {
            	row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getDepartamento());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            } 
            // Provincia
            if (obj.getProvincia() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getProvincia());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            // Distrito
            if (obj.getDistrito() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getDistrito());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Numero de serie de tanque
            if (obj.getNumeroTanque() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getNumeroSerieTanque());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Tipo de inspeccion
            if (obj.getTipoInspeccion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getTipoInspeccion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Realizado a
            if (obj.getRealizadoA() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getRealizadoA());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Fecha Inspeccion
            if (obj.getFechaInspeccion() != null) {
            	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaInspeccion());
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(date);
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Fecha maxima de proximi control
            if (obj.getFechaMaximoProximoControl() != null) {
            	String date = new SimpleDateFormat("dd-MM-yyyy").format(obj.getFechaMaximoProximoControl());
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(date);
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Resultado
            if (obj.getResultadoInspeccion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getResultadoInspeccion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Observaciones
            if (obj.getObservacion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getObservacion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Realizada por
            if (obj.getRealizadaPor() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getRealizadaPor());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Nombre del inspector
            if (obj.getNombreInspector() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getNombreInspector());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
            //Nombre del inspector
            if (obj.getEstadoInspeccionDescripcion() != null) {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                row.getCell(counter).setCellValue(obj.getEstadoInspeccionDescripcion());
                counter++;
            } else {
                row.getCell(counter).setCellStyle(styles.get("cell_va"));
                counter++;
            }
        	tanqueClFillValuesRow++;
        }
		return true;
    }
    ////////////////////
    private boolean generateFichaTecnicaTanqueGlpSheets() {
        XSSFSheet sheet = wb.createSheet(FICHA_TECNICA_TANQUE_GLP_SHEET);
        
        if (styles == null) {
            styles = new HashMap<String, XSSFCellStyle>();
        }
        
        XSSFRow titulosRow = sheet.createRow(0);
        titulosRow.setHeightInPoints(30);
        
        // Crear estilo para títulos fusionados - FONDO NEGRO, LETRAS BLANCAS
        XSSFCellStyle tituloStyleNegro = wb.createCellStyle();
        tituloStyleNegro.setAlignment(CellStyle.ALIGN_CENTER);
        tituloStyleNegro.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
        tituloStyleNegro.setFillForegroundColor(IndexedColors.BLACK.getIndex());
        tituloStyleNegro.setFillPattern(CellStyle.SOLID_FOREGROUND);
        tituloStyleNegro.setBorderTop(CellStyle.BORDER_THIN);
        tituloStyleNegro.setBorderBottom(CellStyle.BORDER_THIN);
        tituloStyleNegro.setBorderLeft(CellStyle.BORDER_THIN);
        tituloStyleNegro.setBorderRight(CellStyle.BORDER_THIN);
        
        XSSFFont tituloFont = wb.createFont();
        tituloFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
        tituloFont.setFontHeightInPoints((short)12);
        tituloFont.setColor(IndexedColors.WHITE.getIndex()); // Letras blancas
        tituloStyleNegro.setFont(tituloFont);
        
        // Guardar estilo en el map
        styles.put("titulo_negro", tituloStyleNegro);
        
        // Crear estilo con color personalizado
        XSSFCellStyle azulStyle = wb.createCellStyle();
        azulStyle.setAlignment(CellStyle.ALIGN_CENTER);
        azulStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
        azulStyle.setBorderTop(CellStyle.BORDER_THIN);
        azulStyle.setBorderBottom(CellStyle.BORDER_THIN);
        azulStyle.setBorderLeft(CellStyle.BORDER_THIN);
        azulStyle.setBorderRight(CellStyle.BORDER_THIN);

        // Configurar color de fondo personalizado #0070C0
        // Los valores RGB son: R=0, G=112, B=192
        XSSFColor azulPersonalizado = new XSSFColor(new java.awt.Color(0, 112, 192));
        azulStyle.setFillForegroundColor(azulPersonalizado);
        azulStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);

        // Fuente blanca en negrita
        XSSFFont azulFont = wb.createFont();
        azulFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
        azulFont.setFontHeightInPoints((short)11);
        azulFont.setColor(IndexedColors.WHITE.getIndex()); // Texto blanco
        azulStyle.setFont(azulFont);
        
        // Guardar estilo en el map
        styles.put("titulo_negro", tituloStyleNegro);
        
        // Fusionar secciones (títulos principales) - desde columna P en adelante
        fusionarSeccion(sheet, titulosRow, tituloStyleNegro, "P", "T", fichaTecnicaTanqueGlpHeader[0]); // TANQUE MÓVIL
        fusionarSeccion(sheet, titulosRow, azulStyle, "U", "X", fichaTecnicaTanqueGlpHeader[1]); // CUERPO
        fusionarSeccion(sheet, titulosRow, tituloStyleNegro, "Y", "Z", fichaTecnicaTanqueGlpHeader[2]); // CABEZALES
        fusionarSeccion(sheet, titulosRow, azulStyle, "AA", "AC", fichaTecnicaTanqueGlpHeader[3]); // CERTIFICADO DE CONFORMIDAD
        fusionarSeccion(sheet, titulosRow, tituloStyleNegro, "AD", "AG", fichaTecnicaTanqueGlpHeader[4]); // REPORTE DE DATOS U-1 ó U-1A
        fusionarSeccion(sheet, titulosRow, azulStyle, "AH", "AN", fichaTecnicaTanqueGlpHeader[5]); // CERTIFICADO DE INSPECCIÓN
        
        XSSFRow subHeaderRow = sheet.createRow(1);
        subHeaderRow.setHeightInPoints(25);
        
        // Crear estilo para subtítulos
        XSSFCellStyle subTituloStyle = wb.createCellStyle();
        subTituloStyle.setAlignment(CellStyle.ALIGN_CENTER);
        subTituloStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
        subTituloStyle.setBorderTop(CellStyle.BORDER_THIN);
        subTituloStyle.setBorderBottom(CellStyle.BORDER_THIN);
        subTituloStyle.setBorderLeft(CellStyle.BORDER_THIN);
        subTituloStyle.setBorderRight(CellStyle.BORDER_THIN);
        subTituloStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        subTituloStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
        
        XSSFFont subTituloFont = wb.createFont();
        subTituloFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
        subTituloFont.setFontHeightInPoints((short)11);
        subTituloFont.setColor(IndexedColors.BLACK.getIndex()); // Letras negras
        subTituloStyle.setFont(subTituloFont);
        
        // Guardar estilo en el map
        styles.put("subtitulo_gris", subTituloStyle);
        
        // Subtítulos desde columna 0 (A) hasta el final
        for (int i = 0; i < fichaTecnicaTanqueGlpSubHeader.length; i++) {
            XSSFCell subHeaderCell = subHeaderRow.createCell(i);
            subHeaderCell.setCellValue(fichaTecnicaTanqueGlpSubHeader[i]);
            subHeaderCell.setCellStyle(subTituloStyle);
            
            // Ajustar ancho de columna
            ajustarAnchoColumna(sheet, i, fichaTecnicaTanqueGlpSubHeader[i]);
        }
        
        // Estilo para texto alineado a la izquierda
        if (!styles.containsKey("cell_left")) {
            XSSFCellStyle leftStyle = wb.createCellStyle();
            leftStyle.setAlignment(CellStyle.ALIGN_LEFT);
            leftStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            leftStyle.setBorderTop(CellStyle.BORDER_THIN);
            leftStyle.setBorderBottom(CellStyle.BORDER_THIN);
            leftStyle.setBorderLeft(CellStyle.BORDER_THIN);
            leftStyle.setBorderRight(CellStyle.BORDER_THIN);
            styles.put("cell_left", leftStyle);
        }
        
        // Estilo para fechas alineadas al centro
        if (!styles.containsKey("cell_center")) {
            XSSFCellStyle centerStyle = wb.createCellStyle();
            centerStyle.setAlignment(CellStyle.ALIGN_CENTER);
            centerStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            centerStyle.setBorderTop(CellStyle.BORDER_THIN);
            centerStyle.setBorderBottom(CellStyle.BORDER_THIN);
            centerStyle.setBorderLeft(CellStyle.BORDER_THIN);
            centerStyle.setBorderRight(CellStyle.BORDER_THIN);
            styles.put("cell_center", centerStyle);
        }
        
        // Estilo para números alineados a la derecha
        if (!styles.containsKey("cell_right")) {
            XSSFCellStyle rightStyle = wb.createCellStyle();
            rightStyle.setAlignment(CellStyle.ALIGN_RIGHT);
            rightStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            rightStyle.setBorderTop(CellStyle.BORDER_THIN);
            rightStyle.setBorderBottom(CellStyle.BORDER_THIN);
            rightStyle.setBorderLeft(CellStyle.BORDER_THIN);
            rightStyle.setBorderRight(CellStyle.BORDER_THIN);
            styles.put("cell_right", rightStyle);
        }
        
        // =====================================================
        // FILAS DE DATOS (desde fila 2)
        // =====================================================
        int dataStartRow = 2;
        int rowIndex = dataStartRow;
        
        for (ExportarFichaTecnicaTanqueGlpDTO obj : exportarFichaTecnicaTanqueGlp) {
            XSSFRow row = sheet.createRow(rowIndex);
            
            // Mapear valores a columnas (desde columna 0)
            mapearValoresAFila(obj, row);
            
            rowIndex++;
        }
        
        // Congelar paneles para facilitar visualización
        sheet.createFreezePane(0, 2); // Congelar desde fila 2, columna 0
        
        return true;
    }
    
    private boolean generateFichaTecnicaAccesorioTanqueGlpSheets() {
        XSSFSheet sheet = wb.createSheet(FICHA_TECNICA_ACCESORIO_TANQUE_GLP_SHEET);
        
        if (styles == null) {
            styles = new HashMap<String, XSSFCellStyle>();
        }
        
        XSSFRow titulosRow = sheet.createRow(0);
        titulosRow.setHeightInPoints(30);
        
        // Crear estilo para títulos fusionados - FONDO NEGRO, LETRAS BLANCAS
        XSSFCellStyle tituloStyleNegro = wb.createCellStyle();
        tituloStyleNegro.setAlignment(CellStyle.ALIGN_CENTER);
        tituloStyleNegro.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
        tituloStyleNegro.setFillForegroundColor(IndexedColors.BLACK.getIndex());
        tituloStyleNegro.setFillPattern(CellStyle.SOLID_FOREGROUND);
        tituloStyleNegro.setBorderTop(CellStyle.BORDER_THIN);
        tituloStyleNegro.setBorderBottom(CellStyle.BORDER_THIN);
        tituloStyleNegro.setBorderLeft(CellStyle.BORDER_THIN);
        tituloStyleNegro.setBorderRight(CellStyle.BORDER_THIN);
        
        XSSFFont tituloFont = wb.createFont();
        tituloFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
        tituloFont.setFontHeightInPoints((short)12);
        tituloFont.setColor(IndexedColors.WHITE.getIndex()); // Letras blancas
        tituloStyleNegro.setFont(tituloFont);
        
        // Guardar estilo en el map
        styles.put("titulo_negro", tituloStyleNegro);
        
        // Fusionar secciones (títulos principales) - desde columna P en adelante
        fusionarSeccion(sheet, titulosRow, tituloStyleNegro, "G", "L", "ACCESORIOS"); // ACCESORIO
        
        XSSFRow subHeaderRow = sheet.createRow(1);
        subHeaderRow.setHeightInPoints(25);
        
        // Crear estilo para subtítulos
        XSSFCellStyle subTituloStyle = wb.createCellStyle();
        subTituloStyle.setAlignment(CellStyle.ALIGN_CENTER);
        subTituloStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
        subTituloStyle.setBorderTop(CellStyle.BORDER_THIN);
        subTituloStyle.setBorderBottom(CellStyle.BORDER_THIN);
        subTituloStyle.setBorderLeft(CellStyle.BORDER_THIN);
        subTituloStyle.setBorderRight(CellStyle.BORDER_THIN);
        subTituloStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        subTituloStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
        
        XSSFFont subTituloFont = wb.createFont();
        subTituloFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
        subTituloFont.setFontHeightInPoints((short)11);
        subTituloFont.setColor(IndexedColors.BLACK.getIndex()); // Letras negras
        subTituloStyle.setFont(subTituloFont);
        
        // Guardar estilo en el map
        styles.put("subtitulo_gris", subTituloStyle);
        
        // Subtítulos desde columna 0 (A) hasta el final
        for (int i = 0; i < fichaTecnicaAccesorioTanqueGlpSubHeader.length; i++) {
            XSSFCell subHeaderCell = subHeaderRow.createCell(i);
            subHeaderCell.setCellValue(fichaTecnicaAccesorioTanqueGlpSubHeader[i]);
            subHeaderCell.setCellStyle(subTituloStyle);
            
            // Ajustar ancho de columna
            ajustarAnchoColumna(sheet, i, fichaTecnicaAccesorioTanqueGlpSubHeader[i]);
        }
        
        // Estilo para texto alineado a la izquierda
        if (!styles.containsKey("cell_left")) {
            XSSFCellStyle leftStyle = wb.createCellStyle();
            leftStyle.setAlignment(CellStyle.ALIGN_LEFT);
            leftStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            leftStyle.setBorderTop(CellStyle.BORDER_THIN);
            leftStyle.setBorderBottom(CellStyle.BORDER_THIN);
            leftStyle.setBorderLeft(CellStyle.BORDER_THIN);
            leftStyle.setBorderRight(CellStyle.BORDER_THIN);
            styles.put("cell_left", leftStyle);
        }
        
        // Estilo para fechas alineadas al centro
        if (!styles.containsKey("cell_center")) {
            XSSFCellStyle centerStyle = wb.createCellStyle();
            centerStyle.setAlignment(CellStyle.ALIGN_CENTER);
            centerStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            centerStyle.setBorderTop(CellStyle.BORDER_THIN);
            centerStyle.setBorderBottom(CellStyle.BORDER_THIN);
            centerStyle.setBorderLeft(CellStyle.BORDER_THIN);
            centerStyle.setBorderRight(CellStyle.BORDER_THIN);
            styles.put("cell_center", centerStyle);
        }
        
        // Estilo para números alineados a la derecha
        if (!styles.containsKey("cell_right")) {
            XSSFCellStyle rightStyle = wb.createCellStyle();
            rightStyle.setAlignment(CellStyle.ALIGN_RIGHT);
            rightStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            rightStyle.setBorderTop(CellStyle.BORDER_THIN);
            rightStyle.setBorderBottom(CellStyle.BORDER_THIN);
            rightStyle.setBorderLeft(CellStyle.BORDER_THIN);
            rightStyle.setBorderRight(CellStyle.BORDER_THIN);
            styles.put("cell_right", rightStyle);
        }
        
        // =====================================================
        // FILAS DE DATOS (desde fila 2)
        // =====================================================
        int dataStartRow = 2;
        int rowIndex = dataStartRow;
        
        for (ExportarFichaTecnicaAccesorioTanqueGlpDTO obj : exportarFichaTecnicaAccesorioTanqueGlp) {
            XSSFRow row = sheet.createRow(rowIndex);
            
            // Mapear valores a columnas (desde columna 0)
            mapearValoresAFila(obj, row);
            
            rowIndex++;
        }
        
        // Congelar paneles para facilitar visualización
        sheet.createFreezePane(0, 2); // Congelar desde fila 2, columna 0
        
        return true;
    }

    private void mapearValoresAFila(ExportarFichaTecnicaTanqueGlpDTO obj, XSSFRow row) {
        int colIndex = 0; // Comenzar desde columna A
        
        // TEXTOS - Alineación izquierda (códigos, nombres, descripciones)
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getCodigoOsinergmin());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getRegistroHidrocarburo());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getEstadoRHO());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getRazonSocial());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getDescripcionAgenteActividad());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getNumeroTanque());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getNumeroSerieTanque());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getEstadoTanque());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getMesFabricacionTanque());
        
        // Año fabricación (número convertido a string para alineación izquierda)
        String anioFabricacion = obj.getAnioFabricacionTanque() != null ? obj.getAnioFabricacionTanque().toString() : null;
        colIndex = crearCeldaStringCenter(row, colIndex, anioFabricacion);
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getNombreFabricanteTanque());        

        colIndex = crearCeldaFechaCenter(row, colIndex, obj.getFechaInstalacionTanque());

        colIndex = crearCeldaStringCenter(row, colIndex, obj.getCuentaSistemaRedundanteTanque());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getFormaMontajeTanque());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getPropietarioTanque());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getCodigoAsmeSeccionDivisionEdicion());
        
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getCapacidadTanqueFabricacion());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getTipoTanqueFabricacion()); // Texto
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getMaximoPresionTrabajoAdmisible());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getPresionPruebaHidrostatica());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getMaterialCuerpo()); // Texto
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getEspesorNominalCuerpo());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getLongitudTotalCuerpo());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getDiametroInteriorCuerpo());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getMaterialCabezal()); // Texto
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getEspesorNominalCabezal());
        
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getNumeroCertificadoCertConformidad());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getOrganismoCertConformidad());
        
        colIndex = crearCeldaFechaCenter(row, colIndex, obj.getFechaCertConformidad());
        
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getNumeroCertificadoAutorizacionFabricanteReporteDato());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getAgenciaAutorizadaNationaBoardReporteDato());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getInspeccionAutorizadoReporteDato());
        
        colIndex = crearCeldaFechaCenter(row, colIndex, obj.getFechaInspeccionReporteDato());
        
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getNumeroCertificadoInspeccion());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getOrganismoInspeccionCertificadoInspeccion());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getCodigoInspeccionCertificadoInspeccion());
        
        colIndex = crearCeldaFechaCenter(row, colIndex, obj.getFechaCertificacionCertificadoInspeccion());
        
        String vidaRemanente = obj.getVidaRemanenteCertificadoInspeccion() != null ? obj.getVidaRemanenteCertificadoInspeccion().toString() : null;
        colIndex = crearCeldaStringCenter(row, colIndex, vidaRemanente);
        
        colIndex = crearCeldaFechaCenter(row, colIndex, obj.getFechaProximaInspeccionExternaCertificadoInspeccion());
        colIndex = crearCeldaFechaCenter(row, colIndex, obj.getFechaProximaInspeccionInternaCertificadoInspeccion());
        
        crearCeldaStringCenter(row, colIndex, obj.getInformacionEnviada());
    }
    
    private void mapearValoresAFila(ExportarFichaTecnicaAccesorioTanqueGlpDTO obj, XSSFRow row) {
        int colIndex = 0; // Comenzar desde columna A
        
        // TEXTOS - Alineación izquierda (códigos, nombres, descripciones)
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getCodigoOsinergmin());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getRegistroHidrocarburo());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getEstadoRHO());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getRazonSocial());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getDescripcionAgenteActividad());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getNumeroTanque());
        //
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getDescripcionServicio());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getDescripcionAccesorio());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getMarca());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getModelo());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getDatosFabricacion());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getDescripcionArchivoAdjunto());
        colIndex = crearCeldaStringCenter(row, colIndex, obj.getInformacionEnviada());
    }

    /**
     * Fusiona una sección y agrega el título con estilo
     */
    private void fusionarSeccion(XSSFSheet sheet, XSSFRow row, XSSFCellStyle style, String colInicio, String colFin, String titulo) {
        int startCol = CellReference.convertColStringToIndex(colInicio);
        int endCol = CellReference.convertColStringToIndex(colFin);
        
        // Fusionar celdas
        sheet.addMergedRegion(new CellRangeAddress(0, 0, startCol, endCol));
        
        // Crear celda con título
        XSSFCell cell = row.createCell(startCol);
        cell.setCellValue(titulo);
        cell.setCellStyle(style);
    }

    /**
     * Ajusta el ancho de columna basado en el contenido
     */
    private void ajustarAnchoColumna(XSSFSheet sheet, int colIndex, String texto) {
        sheet.autoSizeColumn(colIndex);
        int currentWidth = sheet.getColumnWidth(colIndex);
        int minWidth = 6000;
        
        // Ajustes específicos por índice de columna
        if (colIndex == 2 || colIndex == 8) { // Columnas C e I
            sheet.setColumnWidth(colIndex, 9000);
        } else if (colIndex == 3) { // Columna D
            sheet.setColumnWidth(colIndex, 15000);
        } else if (colIndex == 9) { // Columna J
            sheet.setColumnWidth(colIndex, 20000);
        } else if (currentWidth < minWidth) {
            sheet.setColumnWidth(colIndex, minWidth);
        }
    }

    /**
     * Crea una celda de texto con alineación center
     */
    private int crearCeldaStringCenter(XSSFRow row, int colIndex, String valor) {
        XSSFCell cell = row.createCell(colIndex);
        cell.setCellStyle(styles.get("cell_center"));
        if (valor != null && !valor.isEmpty()) {
            cell.setCellValue(valor);
        }
        return colIndex + 1;
    }

    /**
     * Crea una celda de número con alineación derecha
     */
    private int crearCeldaStringCenter(XSSFRow row, int colIndex, Number valor) {
        XSSFCell cell = row.createCell(colIndex);
        cell.setCellStyle(styles.get("cell_center"));
        if (valor != null) {
            cell.setCellValue(valor.doubleValue());
        }
        return colIndex + 1;
    }

    /**
     * Crea una celda de fecha con alineación centrada
     */
    private int crearCeldaFechaCenter(XSSFRow row, int colIndex, Date valor) {
        XSSFCell cell = row.createCell(colIndex);
        cell.setCellStyle(styles.get("cell_center"));
        if (valor != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            String date = sdf.format(valor);
            cell.setCellValue(date);
        }
        return colIndex + 1;
    }
    
    /////////////////
    private static Map<String, XSSFCellStyle> createStyles(XSSFWorkbook wb) {
        Map<String, XSSFCellStyle> styles = new HashMap<String, XSSFCellStyle>();
        XSSFCellStyle style;

        XSSFFont titleFont = wb.createFont();
        titleFont.setFontHeightInPoints((short)16);
        titleFont.setBold(true);
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setFont(titleFont);
        style.setWrapText(true);
        styles.put("title", style);

        XSSFFont subTitleFont = wb.createFont();
        subTitleFont.setFontHeightInPoints((short)12);
        subTitleFont.setBold(true);
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setFont(subTitleFont);
        style.setWrapText(true);
        styles.put("subTitle", style);

        XSSFFont headerFont = wb.createFont();
        headerFont.setFontHeightInPoints((short)12);
        headerFont.setColor(IndexedColors.WHITE.getIndex());
        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setFillBackgroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setFont(headerFont);
        style.setWrapText(true);
        styles.put("header", style);

        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setWrapText(true);
        style.setBorderRight(BorderStyle.THIN);
        style.setRightBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderLeft(BorderStyle.THIN);
        style.setLeftBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderTop(BorderStyle.THIN);
        style.setTopBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderBottom(BorderStyle.THIN);
        style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
        styles.put("cell", style);
        

        style = wb.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setWrapText(true);
        style.setBorderRight(BorderStyle.THIN);
        style.setRightBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderLeft(BorderStyle.THIN);
        style.setLeftBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderTop(BorderStyle.THIN);
        style.setTopBorderColor(IndexedColors.BLACK.getIndex());
        style.setBorderBottom(BorderStyle.THIN);
        style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
        styles.put("cell_va", style);

        return  styles;
    }
}
