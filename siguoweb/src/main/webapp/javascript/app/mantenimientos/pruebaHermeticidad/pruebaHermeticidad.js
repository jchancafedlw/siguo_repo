
var OrgInspSTE = "";

$(function() {

	initInicioBandejaResultadoPruebaHermeticidad();
	listarSolicitudesAtendidasPruebaHermeticidad(0);
});

function initInicioBandejaResultadoPruebaHermeticidad() {
	$('body').off('click', '.ConsultarPH');
	
	confirm.start();	
	//	OrgInspSTE = document.getElementById("nameOrgInspSTE").innerText;
	//alert(OrgInspSTE);

	$('#btnBuscarSolicitudPendiente').click(function() {
		listarSolicitudesPendientesPruebaHermeticidad();
	});

	$('#btnBuscarSolicitudAtendida').click(function() {
		listarSolicitudesAtendidasPruebaHermeticidad();
	});

	$("#btnExportarP").click(function(e) {
		pasarDatosPHPendientesTabla();
		$("#tablitaPHPendientes tr").remove();
	});

	$("#btnExportarA").click(function(e) {
		pasarDatosPHAtendidasTabla();
		$("#tablitaPHAtendidas tr").remove();
	});

	$('body').on('click', '.Reprogramar', function() {
		var tipoOpcion = "R";
		var cadenaRep = $(this).attr("id");
		var arrayCadenaR = cadenaRep.split("%");

		var id = arrayCadenaR[0];
		var fechaSolicitud = arrayCadenaR[1];

		if (id == '' || id == 'null') {
			id = '';
		} else { id = arrayCadenaR[0]; }

		if (fechaSolicitud == '' || fechaSolicitud == 'null') {
			fechaSolicitud = '';
		} else { fechaSolicitud = arrayCadenaR[1]; }

		abrirFrmReprogCancel(id, tipoOpcion, fechaSolicitud);
	});

	$('body').on('click', '.Cancelar', function() {
		var tipoOpcion = "C";
		var id = $(this).attr("id");
		abrirFrmReprogCancel(id, tipoOpcion, "");
	});

	//---- FUNCION CONSULTAR - SOLICITUDES ATENDIDAS ---------
	$('body').on('click', '.ConsultarPH', function() {
		$('#dialogResultadoSolicitudPruebaHermeticidad').modal('show');
		
		var estado = "CONSULTA";

		var cadena = $(this).attr("id");

		var arrayCadena = cadena.split("%");

		var idResultadoPruebaReprueba = arrayCadena[0];
		var idEmpresaAcreditada = arrayCadena[1];
		var idCompartimiento = arrayCadena[2];
		var numeroCompartimiento = arrayCadena[3];
		var numeroTanque = arrayCadena[4];
		var fInicio = arrayCadena[5];
		var resultadoPrueba = arrayCadena[6];
		var idUnidSupervTanque = arrayCadena[7];
		var empresaAcreditada = arrayCadena[8];

		if (idResultadoPruebaReprueba == '' || idResultadoPruebaReprueba == 'null') {
			idResultadoPruebaReprueba = '';
		} else { idResultadoPruebaReprueba = arrayCadena[0]; }

		if (idEmpresaAcreditada == '' || idEmpresaAcreditada == 'null') {
			idEmpresaAcreditada = '';
		} else { idEmpresaAcreditada = arrayCadena[1]; }

		if (idCompartimiento == '' || idCompartimiento == 'null') {
			idCompartimiento = '';
		} else { idCompartimiento = arrayCadena[2]; }

		if (numeroCompartimiento == '' || numeroCompartimiento == 'null') {
			numeroCompartimiento = '';
		} else { numeroCompartimiento = arrayCadena[3]; }

		if (numeroTanque == '' || numeroTanque == 'null') {
			numeroTanque = '';
		} else { numeroTanque = arrayCadena[4]; }

		if (fInicio == '' || fInicio == 'null') {
			fInicio = '';
		} else { fInicio = arrayCadena[5]; }

		if (resultadoPrueba == '' || resultadoPrueba == 'null') {
			resultadoPrueba = '';
		} else { resultadoPrueba = arrayCadena[6]; }

		if (idUnidSupervTanque == '' || idUnidSupervTanque == 'null') {
			idUnidSupervTanque = '';
		} else { idUnidSupervTanque = arrayCadena[7]; }
		
		if (empresaAcreditada == '' || empresaAcreditada == 'null') {
			empresaAcreditada = '';
		} else { empresaAcreditada = arrayCadena[8]; }

		abrirFrmResultadoPruebaHermeticidadAux();
		TraerDatosConsultaResPH(idResultadoPruebaReprueba, idEmpresaAcreditada, idCompartimiento, numeroCompartimiento, numeroTanque, fInicio, resultadoPrueba, idUnidSupervTanque, estado,empresaAcreditada);

	});
	//--- HASTA ACA --------------------------------------------------------------------------------------------------------------

	$('body').on('click', '.Registrar', function() {
		var estado = "NUEVO_REGISTRO";

		var cadena = $(this).attr("id");

		var arrayCadena = cadena.split("%");

		var idSolicitudPruebaReprueba = arrayCadena[0];
		var idEmpresaAcreditada = arrayCadena[1];
		var idCompartimiento = arrayCadena[2];
		var numeroCompartimiento = arrayCadena[3];
		var numeroTanque = arrayCadena[4];
		var idUnidSupervTanque = arrayCadena[5];
		var idResultadoPruebaReprueba = arrayCadena[6];
		var fechaSolicitud = arrayCadena[7];
		var fechaRegSol = arrayCadena[8];
		var nroSolicitudUnidadSupervisa = arrayCadena[9];


		if (idSolicitudPruebaReprueba == '' || idSolicitudPruebaReprueba == 'null') {
			idSolicitudPruebaReprueba = '';
		} else { idSolicitudPruebaReprueba = arrayCadena[0]; }

		if (idEmpresaAcreditada == '' || idEmpresaAcreditada == 'null') {
			idEmpresaAcreditada = '';
		} else { idEmpresaAcreditada = arrayCadena[1]; }

		if (idCompartimiento == '' || idCompartimiento == 'null') {
			idCompartimiento = '';
		} else { idCompartimiento = arrayCadena[2]; }

		if (numeroCompartimiento == '' || numeroCompartimiento == 'null') {
			numeroCompartimiento = '-';
		} else { numeroCompartimiento = arrayCadena[3]; }

		if (numeroTanque == '' || numeroTanque == 'null') {
			numeroTanque = '-';
		} else { numeroTanque = arrayCadena[4]; }

		abrirFrmResultadoPruebaHermeticidad();
		TraerDatosResPH(idSolicitudPruebaReprueba, idEmpresaAcreditada, idCompartimiento, numeroCompartimiento, numeroTanque, idUnidSupervTanque, idResultadoPruebaReprueba, fechaSolicitud, estado, nroSolicitudUnidadSupervisa, fechaRegSol, '');

		$("#button-id").children().addClass("button-ok");
		$("#registroRV").children().addClass("button-ok");
		$(".button-ok").css({ display: "block" });

	});

	$('body').on('click', '.RegistrarE', function() {
		var estado = "EN_REGISTRO";

		var cadena = $(this).attr("id");

		var arrayCadena = cadena.split("%");

		var idSolicitudPruebaReprueba = arrayCadena[0];
		var idEmpresaAcreditada = arrayCadena[1];
		var idCompartimiento = arrayCadena[2];
		var numeroCompartimiento = arrayCadena[3];
		var numeroTanque = arrayCadena[4];
		var idUnidSupervTanque = arrayCadena[5];
		var idResultadoPruebaReprueba = arrayCadena[6];
		var fechaSolicitud = arrayCadena[7];
		var fechaRegSol = arrayCadena[8];
		var fechaIni = arrayCadena[9];
		var nroSolicitudUnidadSupervisa = arrayCadena[10];

		if (idSolicitudPruebaReprueba == '' || idSolicitudPruebaReprueba == 'null') {
			idSolicitudPruebaReprueba = '';
		} else { idSolicitudPruebaReprueba = arrayCadena[0]; }

		if (idEmpresaAcreditada == '' || idEmpresaAcreditada == 'null') {
			idEmpresaAcreditada = '';
		} else { idEmpresaAcreditada = arrayCadena[1]; }

		if (idCompartimiento == '' || idCompartimiento == 'null') {
			idCompartimiento = '';
		} else { idCompartimiento = arrayCadena[2]; }

		if (numeroCompartimiento == '' || numeroCompartimiento == 'null') {
			numeroCompartimiento = '';
		} else { numeroCompartimiento = arrayCadena[3]; }

		if (numeroTanque == '' || numeroTanque == 'null') {
			numeroTanque = '';
		} else { numeroTanque = arrayCadena[4]; }

		abrirFrmResultadoPruebaHermeticidad();
		TraerDatosResPH(idSolicitudPruebaReprueba, idEmpresaAcreditada, idCompartimiento, numeroCompartimiento, numeroTanque, idUnidSupervTanque, idResultadoPruebaReprueba, fechaSolicitud, estado, nroSolicitudUnidadSupervisa, fechaRegSol, fechaIni);

		$("#button-id").children().addClass("button-ok");
		$("#registroRV").children().addClass("button-ok");
		$(".button-ok").css({ display: "block" });

	});

	$('body').on('click', '.ConsultarE', function() {
		//         var estado ="CONSULTAR";
		//         
		//   	   var cadena = $(this).attr("id");
		//    	   
		//    	   var arrayCadena = cadena.split("%");
		//    	   
		//    	   var idSolicitudPruebaReprueba = arrayCadena[0];
		//    	   var idEmpresaAcreditada       = arrayCadena[1];
		//    	   var idCompartimiento          = arrayCadena[2];
		//    	   var numeroCompartimiento      = arrayCadena[3];
		//    	   var numeroTanque              = arrayCadena[4];
		//    	   var idUnidSupervTanque        = arrayCadena[5];
		//    	   var idResultadoPruebaReprueba = arrayCadena[6];
		//    	   var fechaSolicitud            = arrayCadena[7];
		//    	   var nroSolicitudUnidadSupervisa = arrayCadena[8];
		//
		//    	   
		//    	   if (idSolicitudPruebaReprueba == '' || idSolicitudPruebaReprueba == 'null'){idSolicitudPruebaReprueba ='';
		//  	   } else {idSolicitudPruebaReprueba = arrayCadena[0];}
		//    	   
		//    	   if (idEmpresaAcreditada == ''  || idEmpresaAcreditada == 'null'){idEmpresaAcreditada ='' ;
		//         } else {idEmpresaAcreditada =arrayCadena[1] ;}
		//    	   
		//    	   if (idCompartimiento == '' || idCompartimiento == 'null'){idCompartimiento = '';
		//  	   } else {idCompartimiento =arrayCadena[2];}
		//    	   
		//    	   if (numeroCompartimiento == '' || numeroCompartimiento == 'null'){numeroCompartimiento = '';
		//  	   } else {numeroCompartimiento =arrayCadena[3];}
		//    	 
		//    	   if (numeroTanque == '' || numeroTanque == 'null'){numeroTanque = '';
		//  	   } else {numeroTanque =arrayCadena[4];}
		//          
		//          abrirFrmResultadoPruebaHermeticidad();
		//          TraerDatosResPH(idSolicitudPruebaReprueba,idEmpresaAcreditada,idCompartimiento,numeroCompartimiento,numeroTanque,idUnidSupervTanque,idResultadoPruebaReprueba,fechaSolicitud,estado,nroSolicitudUnidadSupervisa);
		//          bloquearDesbloquearCampos();

	});

}

function ReloadGrid() {

	$("#gridSolicitudesPendientes").jqGrid("setGridParam", { datatype: "json" })
		.trigger("reloadGrid", [{ current: true, page: 1 }]);

}

function convertirFecha(f) {

	var dateVar = f;
	var d = new Date(dateVar);

	if (dateVar != null) {

		if(d.getDate<10){
			var dia = '0' + d.getDate();
		}else{
			var dia = d.getDate();
		}

		if ((d.getMonth() + 1) < 10) {
			var mes = '0' + (d.getMonth() + 1);
		} else {
			var mes = d.getMonth() + 1;
		}

		var fecha = dia + '/' + mes + '/' + d.getFullYear();

	} else {
		var fecha = '--/--/----';
	}

	return fecha;
}

//----------- ABRIR FORMULARIO RESULTADO PRUEBA DE HERMETICIDAD -----------------
function abrirFrmResultadoPruebaHermeticidad() {

	$.ajax({
		url: baseURL + "pages/resultadosPruebasHermeticidad/abrirFrmResultadoPruebaHermeticidad",
		type: 'get',
		async: false,
		beforeSend: muestraLoading,
		success: function(data) {
			ocultaLoading();

			$("#dialogResultadoSolicitudPruebaHermeticidad").html(data);

			$("#dialogResultadoSolicitudPruebaHermeticidad").dialog({

				resizable: false,
				draggable: true,
				autoOpen: true,
				height: "auto",
				width: "1260",
				position: ['center', 'top+30'],
				modal: true,
				dialogClass: 'dialog',
				title: "PRUEBAS DE HERMETICIDAD - REGISTRO DE RESULTADOS",
				closeText: "Cerrar",
				close: function(event, ui) {
					$(this).dialog("close");
					ReloadGrid();
					listarSolicitudesPendientesPruebaHermeticidad();
				}

			});

		},

		error: errorAjax
	});
}

function pasarDatosPHPendientesTabla() {

	SolicitudesPendientesPHEnTabla();

	$('.jqgfirstrow').addClass('noExl');

	$('td[dir="ltr"]').attr('class', 'noExl');

	$("#tablitaPHPendientes").table2excel({
		exclude: ".noExl",
		name: "Excel Document Name",
		filename: "SolicitudesPendientesPruebaHermeticidad",
		sheetName: "Solicitudes Prueba Hermeticidad Pendientes ",
		fileext: ".xls",
		exclude_img: true,
		exclude_links: true,
		exclude_inputs: true
	});
}

function SolicitudesPendientesPHEnTabla() {

	//Filtro

	var id_option = document.getElementById("cmbTipoBusquedaSolP").selectedIndex;

	if (id_option == 1) {
		var buscaNSolicitud = $("#txtBusquedaSolP").val();
	} else {
		if (id_option == 2) {
			var buscaEmpresa = $("#txtBusquedaSolP").val();
		}
	}

	//--------------------------------------

	$.ajax({
		url: baseURL + "pages/resultadosPruebasHermeticidad/DatosSolicitudesPruebaReprueba",
		type: 'GET',
		async: false,
		data: {
			idTipoPrueba: '1234',
			estado: 'P',
			nroSolicitudUnidadSupervisa: buscaNSolicitud,
			empresaAcreditada: OrgInspSTE.toUpperCase(),
			empresaUOTanque: buscaEmpresa
		},
		beforeSend: muestraLoading,
		success: function(data) {
			var tex = "<tr>";
			tex = tex + "<th>NRO SOLICITUD</th>";
			tex = tex + "<th>EMPRESA - UNIDAD OPERATIVA</th>";
			tex = tex + "<th>UNIDAD ALMACENAMIENTO</th>";
			tex = tex + "<th>COMPARTIMIENTO</th>";
			tex = tex + "<th>ESTADO</th>";
			tex = tex + "<th>FECHA DE SOLICITUD</th>";
			tex = tex + "<th>FECHA PROGRAMADA</th>";
			tex = tex + "</tr>";

			ocultaLoading();
			$.each(data.filas, function(index, value) {
				var estado = "";
				if (value.estado.toUpperCase() == 'P')
					estado = 'PROGRAMADO';
				if (value.estado.toUpperCase() == 'R')
					estado = 'REPROGRAMADO';
				if (value.estado.toUpperCase() == 'C')
					estado = 'CANCELADO';
				if (value.estado.toUpperCase() == 'E')
					estado = 'EN REGISTRO';
				if (value.estado.toUpperCase() == 'I')
					estado = 'PRUEBA CONCLUIDA';
				if (value.estado.toUpperCase() == 'F')
					estado = 'FINALIZADO';

				tex = tex + "<tr>";
				tex = tex + '<td>' + value.nroSolicitudUnidadSupervisa + '</td>';
				tex = tex + '<td>' + value.empresaUOTanque + '</td>';
				tex = tex + '<td>' + value.numeroTanque + '</td>';
				tex = tex + '<td>' + value.numeroCompartimiento + '</td>';
				tex = tex + '<td>' + estado + '</td>';
				tex = tex + '<td>' + convertirFecha(value.fechaCreacion) + '</td>';
				tex = tex + '<td>' + convertirFecha(value.fechaSolicitud) + '</td>';
				tex = tex + "</tr>";

			});

			$("#tablitaPHPendientes").append(tex);
		},
		error: errorAjax
	});
}

function pasarDatosPHAtendidasTabla() {

	SolicitudesAtendidasPHEnTabla();

	$('.jqgfirstrow').addClass('noExl');

	$('td[dir="ltr"]').attr('class', 'noExl');

	$("#tablitaPHAtendidas").table2excel({
		exclude: ".noExl",
		name: "Excel Document Name",
		filename: "SolicitudesAtendidasPruebaHermeticidad",
		sheetName: "Solicitudes Prueba Hermeticidad Atendidas ",
		fileext: ".xls",
		exclude_img: true,
		exclude_links: true,
		exclude_inputs: true
	});
}

function SolicitudesAtendidasPHEnTabla() {

	//Filtro

	var id_optionA = document.getElementById("cmbTipoBusquedaSolA").selectedIndex;

	if (id_optionA == 1) {
		var buscaNSolicitudA = $("#txtBusquedaSolA").val();
	} else {
		if (id_optionA == 2) {
			var buscaEmpresaA = $("#txtBusquedaSolA").val();
		}
	}

	//--------------------------------------

	$.ajax({
		url: baseURL + "pages/resultadosPruebasHermeticidad/DatosSolicitudesPruebaReprueba",
		type: 'GET',
		async: false,
		data: {
			idTipoPrueba: '1234',
			estado: 'F',
			nroSolicitudUnidadSupervisa: buscaNSolicitudA,
			empresaAcreditada: OrgInspSTE.toUpperCase(),
			empresaUOTanque: buscaEmpresaA
		},
		beforeSend: muestraLoading,
		success: function(data) {
			var tex = "<tr>";
			tex = tex + "<th>NRO SOLICITUD</th>";
			tex = tex + "<th>EMPRESA - UNIDAD OPERATIVA</th>";
			tex = tex + "<th>UNIDAD ALMACENAMIENTO</th>";
			tex = tex + "<th>COMPARTIMIENTO</th>";
			tex = tex + "<th>ESTADO</th>";
			tex = tex + "<th>FECHA DE SOLICITUD</th>";
			tex = tex + "<th>FECHA PROGRAMADA</th>";
			tex = tex + "<th>FECHA DE EJECUCIÓN</th>";
			tex = tex + "<th>RESULTADO</th>";
			tex = tex + "</tr>";

			ocultaLoading();
			$.each(data.filas, function(index, value) {
				var estado = "";
				if (value.estado.toUpperCase() == 'P')
					estado = 'PROGRAMADO';
				if (value.estado.toUpperCase() == 'R')
					estado = 'REPROGRAMADO';
				if (value.estado.toUpperCase() == 'C')
					estado = 'CANCELADO';
				if (value.estado.toUpperCase() == 'E')
					estado = 'EN REGISTRO';
				if (value.estado.toUpperCase() == 'I')
					estado = 'PRUEBA CONCLUIDA';
				if (value.estado.toUpperCase() == 'F')
					estado = 'FINALIZADO';

				var resultado = "";
				if (value.resultadoPrueba == "A") {
					resultado = 'HERMETICO';
				} else {
					if (value.resultadoPrueba == "N") {
						resultado = 'NO HERMETICO';
					}
				}

				tex = tex + "<tr>";
				tex = tex + '<td>' + value.nroSolicitudUnidadSupervisa + '</td>';
				tex = tex + '<td>' + value.empresaUOTanque + '</td>';
				tex = tex + '<td>' + value.numeroTanque + '</td>';
				tex = tex + '<td>' + value.numeroCompartimiento + '</td>';
				tex = tex + '<td>' + estado + '</td>';
				tex = tex + '<td>' + convertirFecha(value.fechaCreacion) + '</td>';
				tex = tex + '<td>' + convertirFecha(value.fechaSolicitud) + '</td>';
				tex = tex + '<td>' + convertirFecha(value.fechaInicio) + '</td>';
				tex = tex + '<td>' + resultado + '</td>';
				tex = tex + "</tr>";

			});

			$("#tablitaPHAtendidas").append(tex);
		},
		error: errorAjax
	});
}

//------- HASTA ACA -------------------------------------------------------------

function listarSolicitudesPendientesPruebaHermeticidad(flg_load) {
	if (flg_load === undefined) {
		flg_load = 1;
	}

	$("#gridContenedorSolicitudesPendientes").html("");

	var grid = $("<table>", {
		"id": "gridSolicitudesPendientes"
	});

	var pager = $("<div>", {
		"id": "paginacionSolicitudesPendientes"
	});

	$("#gridContenedorSolicitudesPendientes").append(grid).append(pager);

	var nombres = ['', '', '', '', '', 'N° SOLICITUD', '', 'EMPRESA', 'UNIDAD ALMACENAMIENTO', '', 'COMPARTIMIENTO', 'ESTADO', 'FECHA DE SOLICITUD', 'FECHA PROGRAMADA', '', 'OPCI&Oacute;N'];
	var columnas = [
		{ name: "idSolicitudPruebaReprueba", width: 30, sortable: false, hidden: true, align: "left" },
		{ name: "idUnidSupervTanque", width: 5, sortable: false, hidden: true, align: "left" },
		{ name: "idSolicitudPruebaReprueba ", width: 5, sortable: false, hidden: true, align: "left" },
		{ name: "idResultadoPruebaReprueba", width: 5, sortable: false, hidden: true, align: "left" },
		{ name: "idEmpresaAcreditada", width: 30, sortable: false, hidden: true, align: "left" },
		{ name: "nroSolicitudUnidadSupervisa", width: 190, sortable: false, hidden: false, align: "left" },
		{ name: "empresaAcreditada", width: 190, sortable: false, hidden: true, align: "left" },
		{ name: "empresaUOTanque", width: 190, sortable: false, align: "left" },
		{ name: "numeroTanque", width: 160, sortable: false, hidden: false, align: "left", formatter: "fmtNTanque" },
		{ name: "idCompartimiento", width: 100, sortable: false, hidden: true, align: "left" },
		{ name: "numeroCompartimiento", width: 120, sortable: false, hidden: false, align: "left" },
		{ name: "estado", width: 120, sortable: false, hidden: false, align: "left", formatter: "fmtEstadoSol" },
		{ name: "fechaCreacion", width: 150, sortable: false, hidden: false, align: "left", formatter: "fmtFechaSol" },
		{ name: "fechaSolicitud", width: 150, sortable: false, hidden: false, align: "left", formatter: "fmtFechaProgSol" },
		{ name: "fechaInicio", width: 150, sortable: false, hidden: true, align: "left" },
		{ name: "opcion", width: 202, sortable: false, hidden: false, align: "center", formatter: "OpcionesSol" }

	];

	//Filtro

	//    var id_option = document.getElementById("cmbTipoBusquedaSolP").selectedIndex;
	var id_option = 0;
	if (id_option == 1) {
		var buscaNSolicitud = $("#txtBusquedaSolP").val();
	} else {
		if (id_option == 2) {
			var buscaEmpresa = $("#txtBusquedaSolP").val();
		}
	}
	//--------------------------------------

	grid.jqGrid({
		url: baseURL + "pages/resultadosPruebasHermeticidad/listarSolicitudPruebaReprueba",
		datatype: "json",
		postData: {
			flg_load: flg_load,
			IdTipoPrueba: '1234',
			estado: 'P',
			nroSolicitudUnidadSupervisa: buscaNSolicitud,
			empresaAcreditada: OrgInspSTE.toUpperCase(),
			empresaUOTanque: buscaEmpresa
		},
		hidegrid: false,
		//rowNum: global.rowNumPrinc,
		rowNum: 20,
		pager: "#paginacionSolicitudesPendientes",
		emptyrecords: "No se encontraron resultados",
		recordtext: "{0} - {1}",
		loadtext: "Cargando",
		colNames: nombres,
		colModel: columnas,
		height: "auto",
		viewrecords: true,
		caption: "Listado de Solicitudes de Pruebas de Hermeticidad", 
		jsonReader: {
			root: "filas",
			page: "pagina",
			total: "total",
			records: "registros",
			repeatitems: false,
			id: "idSolicitudPruebaReprueba"
		},
		onSelectRow: function(rowid, status) {
			grid.resetSelection();
		},
		loadError: function(jqXHR) {
			errorAjax(jqXHR);
		}
	});

	//Descripcion Tanque
	jQuery.extend($.fn.fmatter, {
		fmtNTanque: function(cellvalue, options, rowdata) {
			var Ntanque = rowdata.numeroTanqueHermeticidad;

			return "Tanque N° " + Ntanque;
		}
	});

	
	//Botones Links
	jQuery.extend($.fn.fmatter, {
		OpcionesSol: function(cellvalue, options, rowdata) {

			var estado = rowdata.estado;
			var text = "";
			var fechaSolicitud = "";
			var fecharRegSol = "";

			var dateVar = rowdata.fechaSolicitud;
			var dateVarRS = rowdata.fechaCreacion;
			var dateVarFI = rowdata.fechaInicio;

			fechaSolicitud = convertirFecha(dateVar);
			fechaRegSol = convertirFecha(dateVarRS);
			fechaIni = convertirFecha(dateVarFI);

			if (estado.toUpperCase() == "P" || estado.toUpperCase() == "R") {

				text = "<a class='Reprogramar' title='Reprogramar' id='" + rowdata.idSolicitudPruebaReprueba + "%" + fechaSolicitud + "%" + "' style='cursor: pointer;text-decoration:none;' ><u> Reprogramar </u></a>" + "  " +
					"<a class='Registrar' title='Registrar' id='" + rowdata.idSolicitudPruebaReprueba + "%" + rowdata.idEmpresaAcreditada + "%" + rowdata.idCompartimiento + "%" + rowdata.numeroCompartimiento + "%" + rowdata.numeroTanque + "%" + rowdata.idUnidSupervTanque + "%" + rowdata.idResultadoPruebaReprueba + "%" + fechaSolicitud + "%" + fechaRegSol + "%" + rowdata.nroSolicitudUnidadSupervisa + "' style='cursor: pointer;text-decoration:none;' ><u> Registrar </u></a>" + "  " +
					"<a class='Cancelar' title='Cancelar' id='" + rowdata.idSolicitudPruebaReprueba + "' style='cursor: pointer;text-decoration:none;' ><u> Cancelar </u></a>";
			}

			if (estado.toUpperCase() == "E") {

				text = "<a class='RegistrarE' title='Registrar' id='" + rowdata.idSolicitudPruebaReprueba + "%" + rowdata.idEmpresaAcreditada + "%" + rowdata.idCompartimiento + "%" + rowdata.numeroCompartimiento + "%" + rowdata.numeroTanque + "%" + rowdata.idUnidSupervTanque + "%" + rowdata.idResultadoPruebaReprueba + "%" + fechaSolicitud + "%" + fechaRegSol + "%" + fechaIni + "%" + rowdata.nroSolicitudUnidadSupervisa + "' style='cursor: pointer;text-decoration:none;' ><u> Registrar </u></a>";

				/*text = "<a class='Reprogramar' id='"+ rowdata.idSolicitudPruebaReprueba +"' style='cursor: pointer;text-decoration:none;' ><u> Reprogramar </u></a>"+"  "+
							   "<a class='RegistrarE' id='"+ rowdata.idSolicitudPruebaReprueba +"%"+ rowdata.idEmpresaAcreditada +"%"+ rowdata.idCompartimiento +"%"+ rowdata.numeroCompartimiento +"%"+ rowdata.numeroTanque +"%"+ rowdata.idUnidSupervTanque +"%"+ rowdata.idResultadoPruebaReprueba + "%"+ fechaSolicitud +"' style='cursor: pointer;text-decoration:none;' ><u> Registrar </u></a>"+"  "+
							   "<a class='Cancelar' id='"+ rowdata.idSolicitudPruebaReprueba +"' style='cursor: pointer;text-decoration:none;' ><u> Cancelar </u></a>";  */
			}

			return text;

		}
	});

	//Estado
	jQuery.extend($.fn.fmatter, {
		fmtEstadoSol: function(cellvalue, options, rowdata) {
			var sel = rowdata.estado;
			var tex = '';
			if (sel == "P") {
				tex = 'PROGRAMADO';
			} else {
				if (sel == "R") {
					tex = 'REPROGRAMADO';
				} else {
					if (sel == "E") {
						tex = 'EN REGISTRO';
					} else {
						if (sel == "C") {
							tex = 'CANCELADO';
						}
					}
				}
			}
			return tex;
		}
	});

	jQuery.extend($.fn.fmatter, {
		fmtFechaSol: function(cellvalue, options, rowdata) {
			var dateVar = rowdata.fechaCreacion;
			var fecha = convertirFecha(dateVar);
			return fecha;

		}
	});

	jQuery.extend($.fn.fmatter, {
		fmtFechaProgSol: function(cellvalue, options, rowdata) {

			var dateVar = rowdata.fechaSolicitud;
			var fecha = convertirFecha(dateVar);
			return fecha;

		}
	});

}

function listarSolicitudesAtendidasPruebaHermeticidad(flg_load) {
	if (flg_load === undefined) {
		flg_load = 1;
	}

	$("#gridContenedorSolicitudesAtendidas").html("");

	var grid = $("<table>", {
		"id": "gridContenedorSolicitudesAtendidas"
	});

	var pager = $("<div>", {
		"id": "paginacionSolicitudesAtendidas"
	});

	$("#gridContenedorSolicitudesAtendidas").append(grid).append(pager);

	var nombres = ['', '', '', '', 'N° SOLICITUD', '', 'EMPRESA', 'UNIDAD ALMACENAMIENTO', '', 'COMPARTIMIENTO', 'ESTADO', 'FECHA DE SOLICITUD', 'FECHA PROGRAMADA', 'FECHA DE EJECUCI&OacuteN', 'RESULTADO', 'FECHA DE PR&Oacute;XIMA PRUEBA', 'OPCI&Oacute;N'];
	var columnas = [
		{ name: "idUnidSupervTanque", width: 5, sortable: false, hidden: true, align: "left" },
		{ name: "idResultadoPruebaReprueba", width: 30, sortable: false, hidden: true, align: "left" },
		{ name: "idEmpresaAcreditada", width: 30, sortable: false, hidden: true, align: "left" },
		{ name: "idSolicitudPruebaReprueba", width: 30, sortable: false, hidden: true, align: "left" },
		{ name: "nroSolicitudUnidadSupervisa", width: 180, sortable: false, hidden: false, align: "left" },
		{ name: "empresaAcreditada", width: 148, sortable: false, hidden: true, align: "left" },
		{ name: "empresaUOTanque", width: 180, sortable: false, align: "left" },
		{ name: "numeroTanque",  width: 95, sortable: false, hidden: false, align: "left", formatter: "fmtNTanque2" },
		{ name: "idCompartimiento", width: 100, sortable: false, hidden: true, align: "left" },
		{ name: "numeroCompartimiento", width: 100, sortable: false, hidden: false, align: "left" },
		
		{ name: "estado", width: 134, sortable: false, hidden: false, align: "left", formatter: "fmtEstadoSol2" },
		{ name: "fechaCreacion", width: 75, sortable: false, hidden: false, align: "left", formatter: "fmtFechaSol2" },
		{ name: "fechaSolicitud", width: 75, sortable: false, hidden: false, align: "left", formatter: "fmtFechaPPHSol2" },
		{ name: "fechaInicio", width: 75, sortable: false, hidden: false, align: "left", formatter: "fmtFechaESol2" },
		{ name: "resultadoPrueba", width: 78, sortable: false, hidden: false, align: "left", formatter: "fmtResultadoSol2" },
		{ name: "fechaProxPrueba", width: 75, sortable: false, hidden: false, align: "left", formatter: "fmtFechaPPH" },
		{ name: "opcion", width: 100, sortable: false, hidden: false, align: "center", formatter: "OpcionesSol2" }

	];

	//Filtro
	var id_optionA = 0;
	var buscaEmpresaA = "";
	var buscaNSolicitudA = undefined;
	//    var id_optionA = document.getElementById("cmbTipoBusquedaSolA").selectedIndex;
	//    
	//    if (id_optionA == 1){
	//    	var buscaNSolicitudA = $("#txtBusquedaSolA").val();}else{
	//    		if (id_optionA == 2){
	    			var buscaEmpresaA = $("#txtBusquedaSolA").val();
	//		}


	grid.jqGrid({
		url: baseURL + "pages/resultadosPruebasHermeticidad/listarSolicitudPruebaReprueba",
		datatype: "json",
		postData: {
			flg_load: flg_load,
			idTipoPrueba: '2504',
			estado: 'F',
			//nroSolicitudUnidadSupervisa: $("#codigoOsinergmin").val(),
			empresaAcreditada: OrgInspSTE.toUpperCase(),
			empresaUOTanque: buscaEmpresaA
		},
		hidegrid: false,
		//rowNum: global.rowNumPrinc,
		rowNum: 20,
		pager: "#paginacionSolicitudesAtendidas",
		emptyrecords: "No se encontraron resultados",
		recordtext: "{0} - {1}",
		loadtext: "Cargando",
		colNames: nombres,
		colModel: columnas,
		height: "auto",
		viewrecords: true,
		caption: "Listado de Solicitudes de Pruebas de Hermeticidad",
		jsonReader: {
			root: "filas",
			page: "pagina",
			total: "total",
			records: "registros",
			repeatitems: false,
			id: "idSolicitudPruebaReprueba"
		},
		onSelectRow: function(rowid, status) {
			grid.resetSelection();
		},
		loadError: function(jqXHR) {
			errorAjax(jqXHR);
		}
	});

	//Descripcion Tanque
	jQuery.extend($.fn.fmatter, {
		fmtNTanque2: function(cellvalue, options, rowdata) {
			var Ntanque = rowdata.numeroTanqueHermeticidad;

			return "Tanque N° " + Ntanque;
		}
	});

	//Botones Links
	jQuery.extend($.fn.fmatter, {
		OpcionesSol2: function(cellvalue, options, rowdata) {
			var dateVar = rowdata.fechaInicio;
			var fInicio = convertirFecha(dateVar);
			var est = rowdata.estado;

			if (est == "I" || est == "F") {
				return "<a class='ConsultarPH' id='" + rowdata.idResultadoPruebaReprueba + "%" + rowdata.idEmpresaAcreditada + "%" + rowdata.idCompartimiento + "%" + rowdata.numeroCompartimiento + "%" + rowdata.numeroTanque + "%" + fInicio + "%" + rowdata.resultadoPrueba + "%" + rowdata.idUnidSupervTanque +"%" + rowdata.empresaAcreditada + "' style='cursor: pointer;text-decoration:none;' ><u> Consultar </u></a>";
			}else{
				return "<a class='ConsultarPH' id='" + rowdata.idResultadoPruebaReprueba + "%" + rowdata.idEmpresaAcreditada + "%" + rowdata.idCompartimiento + "%" + rowdata.numeroCompartimiento + "%" + rowdata.numeroTanque + "%" + fInicio + "%" + rowdata.resultadoPrueba + "%" + rowdata.idUnidSupervTanque +"%" + rowdata.empresaAcreditada + "' style='cursor: pointer;text-decoration:none; display:none;'><u> Consultar </u></a>";

			}
		}
	});

	//Estado
	jQuery.extend($.fn.fmatter, {
		fmtEstadoSol2: function(cellvalue, options, rowdata) {
			
			var sel = rowdata.estado;
            var tex ='';
            if(sel=="P"){
            	tex='PROGRAMADO ';
            	return tex;
            }else{
            	if(sel=="R"){
                	tex='REPROGRAMADO ';
                	return tex;
                }else{
                	if(sel=="C"){
                    	tex='CANCELADO ';
                    	return tex;
                    }else{
                    	if(sel=="E"){
                        	tex='EN REGISTRO ';
                        	return tex;
                        }else{
                        	if(sel=="I"){
                            	tex='PRUEBA CONCLUIDA ';
                            	return tex ;
                            }else{
                            	if(sel=="F"){
                                	tex='FINALIZADO ';
                                	return tex;
                                }
                            }
                        }
                    }
				}
			}
            //return tex+"<img src=\"" + baseURL + "/../images/info2.png\" class='InformeES' id='"+ rowdata.idSolicitudPruebaReprueba +"%"+ rowdata.estado+"'style=\"cursor: pointer; width: 16px;\" title=\"Informe de Estado\"/>" ;
		}
	
	});

	//Estado
	jQuery.extend($.fn.fmatter, {
		fmtResultadoSol2: function(cellvalue, options, rowdata) {
			var sel = rowdata.resultadoPrueba;
			var tex = '';
			if (sel == "A") {
				tex = 'HERMETICO';
			} else {
				if (sel == "N") {
					tex = 'NO HERMETICO';
				}if (sel == "I") {
					tex = 'PRUEBA INCOMPLETA';
				}
			}
			return tex;
		}
	});

	jQuery.extend($.fn.fmatter, {
		fmtFechaSol2: function(cellvalue, options, rowdata) {
			var dateVar = rowdata.fechaCreacion;
			var fecha = convertirFecha(dateVar);
			return fecha;

		}
	});

	jQuery.extend($.fn.fmatter, {
		fmtFechaPPHSol2: function(cellvalue, options, rowdata) {

			var dateVar2 = rowdata.fechaSolicitud;

			var fecha = convertirFecha(dateVar2);

			return fecha;

		}
	});

	jQuery.extend($.fn.fmatter, {
		fmtFechaESol2: function(cellvalue, options, rowdata) {
			var dateVar = rowdata.fechaInicio;
			var fecha = convertirFecha(dateVar);
			return fecha;

		}
	});

	jQuery.extend($.fn.fmatter, {
		fmtFechaPPH: function(cellvalue, options, rowdata) {
			var dateVar = rowdata.fechaProxPrueba;

			var fechaPPH = convertirFecha(dateVar);

			return fechaPPH;

		}
	});

}

//---- ABRIR FORMULARIO RESULTADO PRUEBA DE HERMETICIDAD - MODO CONSULTA ---------------------------
function abrirFrmResultadoPruebaHermeticidadAux() {
	$.ajax({
		url: baseURL + "pages/resultadosPruebasHermeticidad/abrirFrmResultadoPruebaHermeticidad",
		type: 'get',
		async: false,
		beforeSend: muestraLoading,
		success: function(data) {
			ocultaLoading();
			$("#dialogFrmPH").html(data);
			
//			$("#dialogFrmPH").dialog({
//
//				resizable: false,
//				draggable: true,
//				autoOpen: true,
//				height: "auto",
//				width: "1260",
//				position: ['center', 'top+30'],
//				modal: true,
//				dialogClass: 'dialog',
//				title: "PRUEBAS DE HERMETICIDAD - CONSULTAR RESULTADOS",
//				closeText: "Cerrar",
//				close: function(event, ui) {
//					$(this).dialog("close");
//					listarSolicitudesPendientesPruebaHermeticidad(0);
//				}
//
//			});

		},

		error: errorAjax
	});
}

function abrirFrmReprogCancel(id, tipoOpcion, fechaSolicitud) {
	var title = ""
	if (tipoOpcion == "R") {
		title = "REPROGRAMAR SOLICITUD"
	}
	if (tipoOpcion == "C") {
		title = "CANCELAR SOLICITUD"
	}
	$.ajax({
		url: baseURL + "pages/resultadosPruebasHermeticidad/abrirEstadoReprogCancel",
		type: 'get',
		async: false,
		beforeSend: muestraLoading,
		success: function(data) {
			ocultaLoading();

			$("#dialogFrmEstadoReprogCancel").html(data);

			$("#dialogFrmEstadoReprogCancel").dialog({
				resizable: false,
				draggable: true,
				autoOpen: true,
				height: "auto",
				width: "500",
				position: ['center', 'top+30'],
				modal: true,
				dialogClass: 'dialog',
				title: title,
				closeText: "Cerrar",
				open: function(event, ui) {
					verificarDatosSolicitud(id, tipoOpcion, fechaSolicitud);
				},
				close: function(event, ui) {
					$(this).dialog("close");
					listarSolicitudesPendientesPruebaHermeticidad(0);
				}
			});

		},

		error: errorAjax
	});
}