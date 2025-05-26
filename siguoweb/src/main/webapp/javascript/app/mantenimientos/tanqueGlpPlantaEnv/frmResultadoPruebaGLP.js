var dataDocumentAdj = [];
var dataPersonaN = [];
var dataIdResPersNat = [];
var dataPruebaTanGLP = [];
var arrayIdPersonaN = [];
var arrayIdDocumentAdj = [];
var arrayIdPruebaTanGLP = [];
var idSolPruebaReprueba = "";
var idResPruebaReprueba = "";
var idPruTanqGLPSolicita = "";
var fechaFin = "";
var fechaInicio = "";
var horaFin = "";
var horaInicio = "";
var tipoPersonal = "";
var estadoSolicitud = "";
var fc = "";
var fp = "";
var descripcionMaster = "";
var idMaster = "";

var nroSolicitud = "";
var insp = "";
var accionD = "";
var fechaInspeccion = new Date(null);
var fechaSigInspeccion = new Date(null);
var fechaExterna = new Date(null);

var vidaRemanente = 0.00;
var velocidadCorrosion = 0.00;
var fechaInterna = new Date(null);
var fechaSigInterna = new Date(null);



$(function() {

	
	$('#btnRegresarPGLP').click(function() {

		$('#dialogInspTanqueGlpPlantaEnv').dialog('close');
		//ReloadGrid();

	});
	
	$("#txtFechaInicioExt").datepicker();
	$("#txtFechaFinExt").datepicker();
	$("#txtFechaInsExterna").datepicker();
	$("#txtFechaSigInps1").datepicker();
	$("#txtFechaInsInterna").datepicker();
	$("#txtFechaSigInps2").datepicker();
	$("#txtFechaInsPrev").datepicker();
	$("#txtFechaIns579").datepicker();
	$("#txtFechaIns579Sig").datepicker();
	
	$("#txtFechaInsExternaI").attr('disabled', 'disabled');
	$("#txtFechaSigInps1I").attr('disabled', 'disabled');
	$("#txtFechaInsInternaI").attr('disabled', 'disabled');
	$("#txtFechaSigInps2I").attr('disabled', 'disabled');
	$("#velocidadI").attr('disabled', 'disabled');
	$("#vidaRemanente1I").attr('disabled', 'disabled');

	
	$("#txtFechaInsExterna").attr('disabled', 'disabled');
	$("#txtFechaSigInps1").attr('disabled', 'disabled');
	$("#txtFechaInsInterna").attr('disabled', 'disabled');
	$("#txtFechaSigInps2").attr('disabled', 'disabled');
	$("#txtFechaSigInps2").attr('disabled', 'disabled');

	
	$("#btnVersionarPGLP").hide();
	$("#txtInsRea").attr('disabled', 'disabled');//afc
	deshabilitarDiv("dInspTotal");
	deshabilitarDiv("dInspPar")

	llenarDatosFrmResultado()
	horaActual();
	initInicioGLP();
});

function horaActual() {

	var today = new Date();
	var hr = today.getHours();
	var min = today.getMinutes();
	var sec = today.getSeconds();

	m = checkTime(min);
	s = checkTime(sec);

	$("#clock").val(hr + ":" + m + ":" + s);

	var time = setTimeout(function() {
		horaActual();
	}, 500);

}


function checkTime(i) {

	if (i < 10) {
		i = "0" + i;
	}
	return i;
}


	
$("#cmbTipo_GLP_E").change(function() {

	if ($(this).val() == "O") {

		$("#btnAgregaGLP").attr("disabled", false);
		$('#cmbPruebaTanque').val(0);
		$('#cmbPruebaTanque').attr('disabled', false);
		$("#resultado").text("OBSERVADO");

	} else if ($(this).val() == "N") {

		$("#btnAgregaGLP").attr("disabled", false);
		$('#cmbPruebaTanque').val(0);
		$('#cmbPruebaTanque').attr('disabled', false);
		$("#resultado").text("NO CONFORME");

	} else if ($(this).val() == "C") {

		$("#btnAgregaGLP").attr("disabled", "disabled");
		$('#cmbPruebaTanque').val(0);
		$('#cmbPruebaTanque').attr('disabled', 'disabled');
		$("#resultado").text("CONFORME");
	}
});

$(".check1").on('change', function() {
	if ($(this).is(':checked')) {
		$("#txtFechaInsExterna").attr('disabled', false);
		$("#txtFechaSigInps1").attr('disabled', false);
	} else {
		$("#txtFechaInsExterna").val("");
		$("#txtFechaSigInps1").val("");
		$("#txtFechaInsExterna").attr('disabled', 'disabled');
		$("#txtFechaSigInps1").attr('disabled', 'disabled');
	}
});

$(".check2").on('change', function() {

	if ($(this).is(':checked')) {
		$("#txtFechaInsInterna").attr('disabled', false);
		$("#txtFechaSigInps2").attr('disabled', false);
	} else {
		$("#txtFechaInsInterna").val("");
		$("#txtFechaSigInps2").val("");
		$("#txtFechaInsInterna").attr('disabled', 'disabled');
		$("#txtFechaSigInps2").attr('disabled', 'disabled');
	}
});

$(".check1I").on('change', function() {

	if ($(this).is(':checked')) {
		$("#txtFechaInsExternaI").attr('disabled', false);
		$("#txtFechaSigInps1I").attr('disabled', false);
	} else {
		$("#txtFechaInsExternaI").val("");
		$("#txtFechaSigInps1I").val("");
		$("#txtFechaInsExternaI").attr('disabled', 'disabled');
		$("#txtFechaSigInps1I").attr('disabled', 'disabled');
	}
});

$(".check2I").on('change', function() {

	if ($(this).is(':checked')) {
		$("#txtFechaInsInternaI").attr('disabled', false);
		$("#txtFechaSigInps2I").attr('disabled', false);
	} else {
		$("#txtFechaInsInternaI").val("");
		$("#txtFechaSigInps2I").val("");
		$("#txtFechaInsInternaI").attr('disabled', 'disabled');
		$("#txtFechaSigInps2I").attr('disabled', 'disabled');
	}
});

function frmDatosObigatorios(mensaje) {

	bootbox.alert({
		title: "AVISO",
		message: mensaje,
		callback: function() {

		}
	})
}

function frmValidacionHora(mensaje) {

	bootbox.alert({
		title: "CONFIRMACIÓN",
		message: mensaje,
		callback: function(result) {

			var horaS = $("#clock").val();
			var valor6 = horaS.split(":");

			var hS = valor6[0];
			var mS = valor6[1];
			var sS = valor6[2];
			$("#txtHoraFin_E").val(hS + ":" + mS);

		}
	});
}

function frmValidacionHoraActual(mensaje, btn) {

	bootbox.alert({
		title: "CONFIRMACIÓN",
		message: mensaje,
		callback: function(result) {

			var horaS = $("#clock").val();
			var valor6 = horaS.split(":");

			var hS = valor6[0];
			var mS = valor6[1];
			var sS = valor6[2];

			$("#txtHoraFin_E").val(hS + ":" + mS);

			if (btn == "GUARDAR") {

				camposQueFaltanRegistrar();

			} else if (btn == "FINALIZAR") {

				btnFinRegistroPGLP();
			}

		}
	});
}


function horaFinActual(btn) {

	if (btn == "GUARDAR") {
		camposQueFaltanRegistrar();
	} else if (btn == "FINALIZAR") {
		btnFinRegistroPGLP();
	}

}

function initInicioGLP() {
	$('body').off('click', '#btnAgregarDoc_GLP');

	var date = new Date();
	var hours = date.getHours();
	var minutes = date.getMinutes();
	var ampm = hours >= 24 ? 'pm' : 'am';
	hours = hours % 24;
	hours = hours ? hours : 24; // the hour '0' should be '12'
	minutes = minutes < 10 ? '0' + minutes : minutes;

	if (hours == 24) {

		hours = 0;
		hours = hours < 10 ? '0' + hours : hours;

	} else {

		hours = hours;
		hours = hours < 10 ? '0' + hours : hours;
	}

	var strTime = hours + ':' + minutes + ' ' + ampm;

	$("#txtHoraInicio_E").val(hours + ':' + minutes);
	$("#txtHoraFin_E").val(hours + ':' + minutes);

	$('body').on('click', '#registroRV', function() {

		registrarPruebaTanqueGLP();

	});

	
	$('#btnGuardarPGLP').click(function() {

		horaFinActual("GUARDAR");
	});

	$('#btnFinRegistroPGLP').click(function() {


		horaFinActual("FINALIZAR");
	});
	
	$('#btnVersionarPGLP').click(function() {

		horaFinActual("FINALIZAR");
	});


	$('body').on('click', '.EliminarPruebaTanqueGLP', function(e) {

		e.preventDefault();
		e.stopImmediatePropagation();

		var cadena = $(this).attr("id");
		var arrayCadena = cadena.split("%");

		var IdPruebaTanqueGLP = arrayCadena[0];
		var idResultadoPruebaReprueba = arrayCadena[1];

		//confirm.open("¿Ud est&aacute; seguro de Eliminar?","eliminarPruebaTanqueGLP('" + IdPruebaTanqueGLP + "','"+ idResultadoPruebaReprueba +"')");
		confirmBootExt("CONFIRMACIÓN", "¿Ud est&aacute; seguro de Eliminar?", "eliminarPruebaTanqueGLP", IdPruebaTanqueGLP, idResultadoPruebaReprueba, "");
	});


	$('body').on('click', '.eliminarDoc', function(e) {

		e.preventDefault();
		e.stopImmediatePropagation();

		var cadena = $(this).attr("id");
		var arrayCadena = cadena.split("%");

		var idResultadoPruebaDocumento = arrayCadena[0];
		var idDocumentoAdjunto = arrayCadena[1];

		//confirm.open("¿Ud est&aacute; seguro de Eliminar?","eliminarDoc('" + idResultadoPruebaDocumento + "','" + idDocumentoAdjunto + "')");
		confirmBootExt("CONFIRMACIÓN", "¿Ud est&aacute; seguro de Eliminar?", "eliminarDoc", idResultadoPruebaDocumento, idDocumentoAdjunto, "");
	});

	$("#uploadfile").change(function() {

		//    	 if(arrayIdDocumentAdj.length <= 0){

		var filename = $("#uploadfile")[0].files[0];
		$('#nombreArchivoExt').text(filename.name);
		$("#btnAgregarDoc_GLP").prop("disabled", this.files.length == 0);

	});
	
	$('body').on('click', '#btnAgregarDoc_GLP', function(e) {

		e.preventDefault();
		e.stopImmediatePropagation();

		//confirm.open("¿Desea guardar el registro?","registrarDoc()");	
		confirmBootExt("CONFIRMACIÓN", "¿Ud est&aacute; seguro de adjuntar el documento?", "registrarDoc", "", "", "");
	});

	$('body').on('click', '.DescargarDocumentosRPHExt', function(e) {

		e.preventDefault();
		e.stopImmediatePropagation();
		var cadena = $(this).attr("id");

		var arrayCadena = cadena.split("%");

		var nombreDocumento = arrayCadena[0];
		var archivoAdjunto = arrayCadena[1];

		var blob = b64toBlob(archivoAdjunto, 'application/pdf');

		//creamos un FileReader para leer el Blob
		var reader = new FileReader();
		//Definimos la función que manejará el archivo
		//una vez haya terminado de leerlo
		reader.onload = function(event) {
			//Usaremos un link para iniciar la descarga 
			var save = document.createElement('a');
			save.href = event.target.result;
			save.target = '_blank';
			//Truco: así le damos el nombre al archivo 
			save.download = nombreDocumento;
			var clicEvent = new MouseEvent('click', {
				'view': window,
				'bubbles': true,
				'cancelable': true
			});
			//Simulamos un clic del usuario
			//no es necesario agregar el link al DOM.
			save.dispatchEvent(clicEvent);
			//Y liberamos recursos...
			(window.URL || window.webkitURL).revokeObjectURL(save.href);
		};
		//Leemos el blob y esperamos a que dispare el evento "load"
		reader.readAsDataURL(blob);
	});

	$("#txtFechaInicioExt").change(function() {

		//var fechaC = $("#fechaCreacion").val();
		//var fechaP = $("#fechaProgramacion").val();

		var fecha = new Date();

		var fechaA = formatoFechas(fecha);
		var fechaI = $("#txtFechaInicioExt").val();
		var fechaF = $("#txtFechaFinExt").val();
		var fechaC = fc;
		var fechaP = fp;

		var valor = fechaA.split("-");
		var dia = valor[0];
		var mes = valor[1];
		var anho = valor[2];

		var valor1 = fechaI.split("/");
		var dia1 = valor1[0];
		var mes1 = valor1[1];
		var anho1 = valor1[2];

		var valor2 = fechaF.split("/");
		var dia2 = valor2[0];
		var mes2 = valor2[1];
		var anho2 = valor2[2];

		var valor3 = fechaC.split("/");
		var dia3 = valor3[0];
		var mes3 = valor3[1];
		var anho3 = valor3[2];

		var valor4 = fechaP.split("/");
		var dia4 = valor4[0];
		var mes4 = valor4[1];
		var anho4 = valor4[2];

		var fI = new Date(anho1, Number(mes1) - 1, dia1);
		var fA = new Date(anho, Number(mes) - 1, dia);
		var fF = new Date(anho2, Number(mes2) - 1, dia2);
		var fC = new Date(anho3, Number(mes3) - 1, dia3);
		var fP = new Date(anho4, Number(mes4) - 1, dia4);


		if (fechaA.length > 0) {

			if (fI >= fC && fI <= fA) {


			} else {

				var addhtml2 = "Fecha no válida.";
				$("#txtFechaInicioExt").val("");
				ConfirmValidacionGLPEXT("ERROR", addhtml2);

				return false;
			}

			if (fF < fI) {

				var addhtml2 = "Fecha no válida.";
				$("#txtFechaFinExt").val("");
				ConfirmValidacionGLPEXT("ERROR", addhtml2);

				return false;

			}

		}


	});

	$("#txtFechaFinExt").change(function() {

		var fecha = new Date();

		var fechaA = formatoFechas(fecha);
		var fechaI = $("#txtFechaInicioExt").val();
		var fechaF = $("#txtFechaFinExt").val();
		var fechaC = fc;
		var fechaP = fp;

		// var fechaC = $("#fechaCreacion").val();
		// var fechaP = $("#fechaProgramacion").val();

		var valor = fechaA.split("-");
		var dia = valor[0];
		var mes = valor[1];
		var anho = valor[2];

		var valor1 = fechaI.split("/");
		var dia1 = valor1[0];
		var mes1 = valor1[1];
		var anho1 = valor1[2];

		var valor2 = fechaF.split("/");
		var dia2 = valor2[0];
		var mes2 = valor2[1];
		var anho2 = valor2[2];

		var valor3 = fechaC.split("/");
		var dia3 = valor3[0];
		var mes3 = valor3[1];
		var anho3 = valor3[2];

		var valor4 = fechaP.split("/");
		var dia4 = valor4[0];
		var mes4 = valor4[1];
		var anho4 = valor4[2];

		var fI = new Date(anho1, Number(mes1) - 1, dia1);
		var fF = new Date(anho2, Number(mes2) - 1, dia2);
		var fA = new Date(anho, Number(mes) - 1, dia);
		var fC = new Date(anho3, Number(mes3) - 1, dia3);
		var fP = new Date(anho4, Number(mes4) - 1, dia4);


		if (fechaA.length > 0) {

			if (fF >= fC && fF <= fA) {

			} else {

				var addhtml2 = 'Fecha no válida.';
				$("#txtFechaFinExt").val("");
				ConfirmValidacionGLPEXT("ERROR", addhtml2);

				return false;
			}

			if (fF < fI) {

				var addhtml2 = "Fecha no válida.";
				$("#txtFechaFinExt").val("");
				ConfirmValidacionGLPEXT("ERROR", addhtml2);

				return false;

			}

		}

	});

	$('#txtHoraInicio').change(function() {

		var fir = $('#txtFechaInicioExt').val();
		var ffr = $('#txtFechaFinExt').val();
		var hir = $("#txtHoraInicio_E").val();
		var hfr = $("#txtHoraFin_E").val();

		var vir = fir.split("/");
		var dir = vir[0];
		var mir = vir[1];
		var air = vir[2];

		var vfr = ffr.split("/");
		var dfr = vfr[0];
		var mfr = vfr[1];
		var afr = vfr[2];

		var fIni = mir + "/" + dir + "/" + air;
		var fFin = mfr + "/" + dfr + "/" + afr;

		if (Date.parse(fIni) == Date.parse(fFin)) {
			if (hfr != "") {
				if (hir >= hfr) {
					$('#txtHoraInicio_E').val('');
					//ConfirmDialogF("HORA INICIO NO VALIDA");
					var addhtml2 = "Hora de inicio no válida.";
					// $("#dialog-message-content").html(addhtml2);
					// $("#dialog-message").dialog("open");
					ConfirmValidacionGLPEXT("ERROR", addhtml2);
					return false;
				}
			}
		}

	});

	$('#txtHoraFin').change(function() {

		var fir = $('#txtFechaInicioExt').val();
		var ffr = $('#txtFechaFinExt').val();
		var hir = $("#txtHoraInicio_E").val();
		var hfr = $("#txtHoraFin_E").val();

		var vir = fir.split("/");
		var dir = vir[0];
		var mir = vir[1];
		var air = vir[2];

		var vfr = ffr.split("/");
		var dfr = vfr[0];
		var mfr = vfr[1];
		var afr = vfr[2];

		var fIni = mir + "/" + dir + "/" + air;
		var fFin = mfr + "/" + dfr + "/" + afr;

		if (Date.parse(fIni) == Date.parse(fFin)) {
			if (hir != "") {
				if (hir >= hfr) {
					$('#txtHoraFin_E').val('');
					//ConfirmDialogF("HORA FIN NO VALIDA");
					var addhtml2 = "Hora fin no válida.";
					// $("#dialog-message-content").html(addhtml2);
					// $("#dialog-message").dialog("open");
					ConfirmValidacionGLPEXT("ERROR", addhtml2);
					return false;
				}
			}
		}

	});
}

function ReloadGrid() {

	$("#gridPruebaGLP").jqGrid("setGridParam", { datatype: "json" })
		.trigger("reloadGrid", [{ current: true, page: 1 }]);
}

function b64toBlob(b64Data, contentType, sliceSize) {
	contentType = contentType || '';
	sliceSize = sliceSize || 512;

	var byteCharacters = atob(b64Data);
	var byteArrays = [];

	for (var offset = 0; offset < byteCharacters.length; offset += sliceSize) {
		var slice = byteCharacters.slice(offset, offset + sliceSize);

		var byteNumbers = new Array(slice.length);
		for (var i = 0; i < slice.length; i++) {
			byteNumbers[i] = slice.charCodeAt(i);
		}

		var byteArray = new Uint8Array(byteNumbers);

		byteArrays.push(byteArray);
	}

	var blob = new Blob(byteArrays, { type: contentType });
	return blob;
}

function confirmBootExt(titulo, mensaje, accion, param1, param2, param3) {

	bootbox.confirm({
		title: titulo,
		message: mensaje,
		buttons: {
			confirm: {
				label: 'Aceptar',
				className: 'btn btn-primary'
			},
			cancel: {
				label: 'Cancelar',
				className: 'btn btn-default'
			}
		},
		callback: function(result) {

			if (result == true) {
				if (accion == "registrar") {

					$("#btnGuardarPGLP").button("loading");

					setTimeout(function() {

						RegistrarPruebaTanqueGLPInpExterna(param1, param2);
						//registrar(param1,param2);						
					}, 100);
				}
				if (accion == "eliminarDoc") {
					$('#uploadfile').attr('disabled', false);
					eliminarDoc(param1, param2);
				}
				if (accion == "registrarDoc") {

					$("#btnAgregarDoc_GLP").button("loading");
					//alert("boton");
					setTimeout(function(e) {
						registrarDoc();
						//						$('#uploadfile').attr('disabled','disabled');

					}, 100);

				}

				if (accion == "eliminarPruebaTanqueGLP") {
					eliminarPruebaTanqueGLP(param1, param2);
					$('#uploadfile').removeAttr('disabled');
				}

			}
		}
	});
}

function ConfirmValidacionGLPEXT(titulo, mensaje) {
	bootbox.alert({
		title: titulo,
		message: mensaje,
		callback: function() {
			// $("#btnRegresar").click();
			// $(".tab_iml").click();           
		}
	})
}

function formatoFechas(StringFecha) {

	var dateVar = StringFecha;
	var d = new Date(dateVar);

	if (dateVar != null) {

		if (d.getDate() < 10) {
			var dia = '0' + d.getDate();
		} else {
			var dia = d.getDate();
		}

		if ((d.getMonth() + 1) < 10) {
			var mes = '0' + (d.getMonth() + 1);
		} else {
			var mes = d.getMonth() + 1;
		}

		var fecha = dia + '-' + mes + '-' + d.getFullYear();

	} else {

		var fecha = ''
	}
	return fecha;
}

function bloquearCampos() {


	$('#txtObservacion').attr('disabled', 'disabled');
	$("#cmbPruebaTanque").css({ pointerEvents: "none" });
	$("#dDocumento").hide();
	$("#btnGuardarPGLP").hide();
	$("#btnFinRegistroPGLP").hide();
	$("#check1").hide();
	$("#check2").hide();
	$("#cmbTipo_GLP_E").attr('disabled', 'disabled');

	$("#txtFechaInsExterna").attr('disabled', 'disabled');
	$("#txtFechaSigInps1").attr('disabled', 'disabled');
	$("#velocidad").attr('disabled', 'disabled');
	$("#txtFechaInsInterna").attr('disabled', 'disabled');
	$("#txtFechaSigInps2").attr('disabled', 'disabled');
	$("#vidaRemanente1").attr('disabled', 'disabled');
	$("#txtFechaInsPrev").attr('disabled', 'disabled');
	$("#txtFechaIns579").attr('disabled', 'disabled');
	$("#txtFechaIns579Sig").attr('disabled', 'disabled');
	$("#vidaRemanente2").attr('disabled', 'disabled');
	$("#txtInsRea").attr('disabled', 'disabled');//afc
	$("#txtFechaInsExternaI").attr('disabled', 'disabled');
	$("#txtFechaSigInps1I").attr('disabled', 'disabled');
	$("#velocidadI").attr('disabled', 'disabled');
	$("#txtFechaInsInternaI").attr('disabled', 'disabled');
	$("#txtFechaSigInps2I").attr('disabled', 'disabled');
	$("#vidaRemanente1I").attr('disabled', 'disabled');
}

function convertirFecha(f) {

	var dateVar = f;
	var d = new Date(dateVar);

	if (dateVar != null) {

		if (d.getDate() < 10) {
			var dia = '0' + d.getDate();
		} else {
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






function llenarDatosFrmResultado() {
	//prueba reprueba  
	var pruebaReprueba = tanqueDTO[0];
	var resultado = pruebaReprueba.resultadoPrueba; 
	var vidaRemanente2 = pruebaReprueba.vidaRemanente;
	var vidaRemanente1 = pruebaReprueba.vidaRemanente;
	var velocidadCorrosion = pruebaReprueba.velocidadCorrosion;
	var txtFechaInsInterna = convertirFecha(pruebaReprueba.fechaInterna);
	var txtFechaSigInps2 = convertirFecha(pruebaReprueba.fechaSigInterna);
	var idResPruebaReprueba = pruebaReprueba.idResultadoPruebaReprueba;
	var tipoInspeccion = pruebaReprueba.tipoInspeccion;
	
	//solicitud prueba
	var solicitudTanque = solicitudDTO[0];
	var insp = solicitudTanque.flagInspeccion; 
	var txtFechaInsPrev = convertirFecha(solicitudTanque.fechaInicio);
	var txtFechaIns579 = convertirFecha(solicitudTanque.fechaInicio);
	var txtFechaIns579Sig = convertirFecha(solicitudTanque.fechaFin);
	var numeroSerieGLP = solicitudTanque.numeroSerieGLP;
	var txtFechaInsExterna = convertirFecha(solicitudTanque.fechaInicio);
	var txtFechaSigInps1 = convertirFecha(solicitudTanque.fechaFin);
	var txtInsRea = (solicitudTanque.realizadoPor);//AFC
	var fExterna = convertirFecha(solicitudTanque.fechaExterna)

	
	
	
	
	
	document.getElementById('cmbTipo_GLP_E').value = resultado;
	document.getElementById('cmbTipo_GLP_E').disabled = true;
	$("#numeroSerie").text("Tanque GLP N° " + numeroSerieGLP);


	
	//$("#nota1").text("Nota: La inspección preventiva hace referencia a inspección de accesorios (válvulas internas, de seguridad, entre otros) y del tanque.");

	if (insp == "INSPRE") {

		$("#dInspPrev").show();
		$("#dInspApi510").hide();
		$("#dInsA579").hide();
		$("#dInspPar").hide();
		$("#dInspTotal").hide();
		$("#nota1").text("Nota: La inspección preventiva está relacionada con aquellas inspecciones periódicas, programadas en intervalos distintos a los requeridos por API 510; incluye la inspección de accesorios (válvulas internas, válvulas de seguridad, entre otros) e inspección visual del tanque.");
		$('#txtFechaInsPrev').val(txtFechaInsPrev);
		
	} else if (insp == "INSA510I") {
		$("#dInspPrev").show();
		$("#dInspApi510").hide();
		$("#dInspApi510I").show();
		$("#dInsA579").hide();
		$("#dInspPar").hide();
		$("#dInspTotal").hide();
		$("#nota2").text("Nota: La inspección API 510 durante la instalación está relacionada con aquella inspección efectuada al momento de la instalación del tanque.");
		$('#txtFechaInsPrev').val(txtFechaInsPrev);
		$('#txtFechaInsExternaI').val(fExterna);
		$('#txtFechaSigInps1I').val(txtFechaSigInps1);
		$('#txtFechaInsInternaI').val(txtFechaInsInterna);
		$('#txtFechaSigInps2I').val(txtFechaSigInps2);
		$('#velocidadI').val(velocidadCorrosion);
		$('#vidaRemanente1I').val(vidaRemanente1);
	}
	else if (insp == "INSA510") {
		$("#dInspPrev").hide();
		$("#dInspApi510").show();
		$("#dInsA579").hide();
		$("#dInspPar").hide();
		$("#dInspTotal").hide();
		$("#nota3").text("Nota: La inspección API 510 está relacionada con aquellas inspecciones periódicas, según la periodicidad requerida por el Código API 510 y que incluye la inspección interna y/o externa.");
		$('#txtFechaInsExterna').val(txtFechaInsExterna);
		$('#txtFechaSigInps1').val(txtFechaSigInps1);
		$('#txtFechaInsInterna').val(txtFechaInsInterna);
		$('#txtFechaSigInps2').val(txtFechaSigInps2);
		$('#velocidad').val(velocidadCorrosion);
		$('#vidaRemanente1').val(vidaRemanente1);

	}
	else if (insp == "INSA579") {
		$("#dInsA579").show();
		$("#dInspPrev").hide();
		$("#dInspApi510").hide();
		$("#dInspPar").hide();
		$("#dInspTotal").hide();
		$("#nota4").text("Nota: La inspección API 579-1/ASME FFS-1 está relacionada con aquella inspección para determinar si el tanque aún puede continuar en servicio.");
		$('#txtFechaIns579').val(txtFechaIns579);
		$('#txtFechaIns579Sig').val(txtFechaIns579Sig);
		$('#vidaRemanente2').val(vidaRemanente2);
		
	}
	else if (insp == "INSARR") {
		$("#dInspPrev").show();
		$("#dInspApi510").hide();
		$("#dInsA579").hide();
		$("#dInspPar").hide();
		$("#dInspTotal").hide();
		$("#nota5").text("Nota: La alteración, reparación o reclasificación requiere la presentación de toda la información exigida en el código API 510 y cualquier otra información pertinente que acredite las acciones efectuadas.");
		$('#txtFechaInsPrev').val(txtFechaInsPrev);
		
	}else if (insp == "INSDIN" || insp == "INSPER" || insp == "PRUPER" || insp == "INSREP" || insp == "INSMOD" || insp == "INSREU") {

		$("#dInspPrev").show();
		$("#dInspRea").show();
		$("#dInspApi510").hide();
		$("#dInsA579").hide();
		$("#dInspPar").hide();
		$("#dInspTotal").hide();
		$('#txtFechaInsPrev').val(txtFechaInsPrev);
		$('#txtInsRea').val(txtInsRea);
	}
	
	
	if (insp == "INSPPAR") {
		$("#dInspPar").show();
		$("#dInspRea").show();
		$("#dInspTotal").hide();
		$("#dInspPrev").show();
		$('#txtFechaInsPrev').val(txtFechaInsPrev);
		$('#txtInsRea').val(txtInsRea);
	}
	if (insp == "INSPTOT") {
		$("#dInspTotal").show();
		$("#dInspRea").show();
		$("#dInspPar").hide();
		$("#dInspPrev").show();
		$('#txtFechaInsPrev').val(txtFechaInsPrev);
		$('#txtInsRea').val(txtInsRea);
	}
	
	if (insp == "INSPEX" || insp == "INSPIN" || insp == "INSPACC" || insp == "RECAPER" || insp == "RECAREP" || insp == "RECAALT" || insp == "RECAREU" || insp == "PRUHID"  || insp == "PRUHERM" || insp == "MANTBOM" || insp == "MANTSIS" || insp == "REPACC") {
		if (txtFechaInsPrev != null && txtFechaInsPrev != "" && txtFechaInsPrev != 0) {
			$("#dInspPrev").show();
			$("#dInspRea").show();
			$("#dInspPar").hide();
			$("#dInspTotal").hide();
		$('#txtFechaInsPrev').val(txtFechaInsPrev);
		$('#txtInsRea').val(txtInsRea);
	}

	}
	
	if (insp == "INSPEXT" || insp == "INSPINT" || insp == "INPSHIDR" || insp == "PRUHER" || insp == "MEDESP" || insp == "REVOPE"||
			insp == "INSPREPA" || insp == "INSPMOD" || insp == "INSPREC" || insp == "INSPREI" || insp == "MANBOM" || insp == "MANSIS"||
			insp == "VERVALINT" || insp == "INSPRUEMAN" || insp == "OTROS" ) {
		
		if (txtFechaInsPrev != null && txtFechaInsPrev != "" && txtFechaInsPrev != 0) {
			$("#dInspPrev").show();
			$("#dInspRea").show();
			$("#dInspPar").hide();
			$("#dInspTotal").hide();
			$('#txtFechaInsPrev').val(txtFechaInsPrev);
			$('#txtInsRea').val(txtInsRea);
		}
	}
	
	if (insp == "INSPMOD" || insp == "INSPREC" || insp == "INSPREU" || insp == "INPSREPA") {
		if (txtFechaInsPrev != null && txtFechaInsPrev != "" && txtFechaInsPrev != 0) {
			$("#dInspPrev").show();
			$("#dInspRea").show();
			$("#dInspPar").hide();
			$("#dInspTotal").hide();
			$('#txtFechaInsPrev').val(txtFechaInsPrev);
			$('#txtInsRea').val(txtInsRea);
		}

	}
	
	if (insp == "INSPPAR" || insp == "INSPTOT"){
		const concatenado = tipoInspeccion;
        if (concatenado) {
           const valores = concatenado.split(", ");
            valores.forEach(valor => {
               const checkbox = document.querySelector(`input[value="${valor}"]`);
                if (checkbox) {
                    checkbox.checked = true;
                }
            });
        }
	}
	
	 //if (estado == "FINALIZADO") {

		//llenarDatosFrmResultado(idResPruebaReprueba);
		llenarArrayTbDocumentos(idResPruebaReprueba);
		listarDocumentosLocal(0);
	//}
	
}


function listarComboPruebaTanqueGLP() {

	//TraerIDMasterGLPExt('TPGLP', 'TIPO_PRUEBA', 'SIBAD');  OBser

	$.ajax({
		url: baseURL + "pages/PruebaTanqueGLP/listarComboPruebaTanqueGLP",
		type: 'post',
		async: false,
		data: {
			idTipoPrueba: idMaster,
		},
		beforeSend: muestraLoading,
		success: function(data) {
			ocultaLoading();

			$.each(data.filas, function(index, value) {

				$("#cmbPruebaTanque").append('<option value ="' + value.idPruebaTanqueGLP + '">' + value.nombrePruebaTanqueGLP + '</option>');

			});
		},
		error: errorAjax
	});
}

function dateFormat(string) {

	var info = string.split('/');

	return info[1] + '/' + info[0] + '/' + info[2];
}



function getBase64(file) {
  return new Promise((resolve, reject) => {
    const reader = new FileReader();
    reader.readAsDataURL(file);
    reader.onload = () => resolve(reader.result);
    reader.onerror = error => reject(error);
  });
}


//Documentos adjuntos

function llenarArrayTbDocumentos(idResultadoPruebaReprueba) {

	$.ajax({
		url: baseURL + "/pages/tanqueGlpPlantaEnv/listarDocumentosArray",
		type: 'post',
		async: false,
		data: {
			idResultadoPruebaReprueba: idResultadoPruebaReprueba
		},
		beforeSend: muestraLoading,
		success: function(data) {
			ocultaLoading();
			
			$.each(data.filas, function(index, value) {

				idResultadoPD = value.idResultadoPruebaDocumento;
				idResultadoPR = value.idResultadoPruebaReprueba;
				idDocumentoAdjunto = value.idDocumentoAdjunto;
				nombreDocumento = value.nombreDocumento;
				archivoAdjunto = value.archivoAdjunto
				
				var objeto = {};

				objeto['idResultadoPruebaDocumento'] = idResultadoPD;
				objeto['idResultadoPruebaReprueba'] = idResultadoPR;
				objeto['idDocumentoAdjunto'] = idDocumentoAdjunto;
				objeto['nombreDocumento'] = nombreDocumento;
				objeto['archivoAdjunto'] = archivoAdjunto;

				dataDocumentAdj.push(objeto);
				arrayIdDocumentAdj.push(idDocumentoAdjunto);
				listarDocumentosLocal(0);

			});
		},
		error: errorAjax
	});
}



function listarDocumentosLocal(flg_load) {

	
	if (flg_load === undefined) {
		flg_load = 1;
	}

	$("#gridContenedorDocumentos_GLP").html("");

	var grid = $("<table>", {
		"id": "gridDocumentos"
	});

	var pager = $("<div>", {
		"id": "paginacionDocumentos"
	});

	$("#gridContenedorDocumentos_GLP").append(grid).append(pager);




		var nombres = ['', '', '', 'DOCUMENTO', '', 'ARCHIVO'];
		var columnas = [
			{ name: "idResultadoPruebaDocumento", sortable: false, hidden: true, align: "center" },
			{ name: "idDocumentoAdjunto", sortable: false, hidden: true, align: "center" },
			{ name: "idResultadoPruebaReprueba", sortable: false, hidden: true, align: "center" },
			{ name: "nombreDocumento", width: 470, sortable: false, hidden: false, align: "left" },
			{ name: "archivoAdjunto", sortable: false, hidden: true, align: "center" },
			{ name: "archivo", width: 300, sortable: false, hidden: false, align: "center", formatter: "ArchivoRPH" }
		];
	
	grid.jqGrid({

		data: dataDocumentAdj,
		datatype: "local",
		hidegrid: false,
		rowNum: 2,
		pager: "#paginacionDocumentos",
		emptyrecords: "No se encontraron resultados",
		recordtext: "{0} - {1}",
		loadui: "disable",
		loadtext: "Cargando",
		colNames: nombres,
		colModel: columnas,
		height: "auto",
		viewrecords: true,
		//caption: "Listado de Documentos",
		jsonReader: {
			root: "dataDocumentAdj",
			page: "pagina",
			total: "total",
			records: "registros",
			repeatitems: false
		},
		onSelectRow: function(rowid, status) {
			grid.resetSelection();
		},

		loadError: function(jqXHR) {
			errorAjax(jqXHR);
		}
	});

	jQuery.extend($.fn.fmatter, {
		ArchivoRPH: function(cellvalue, options, rowdata) {

			return "<img src=\"" + baseURL + "/../images/file_doc.png\" class='DescargarDocumentosRPHExt' id='" + rowdata.nombreDocumento + "%" + rowdata.archivoAdjunto + "' style=\"cursor: pointer;\" title=\"Descargar\"/>"

		}
	});
}

function deshabilitarDiv(divcontainer) {
    const container = document.getElementById(divcontainer);
    const checkboxes = container.querySelectorAll("input[type=checkbox]");
    checkboxes.forEach(checkbox => {
        checkbox.disabled = true;
    });
}
