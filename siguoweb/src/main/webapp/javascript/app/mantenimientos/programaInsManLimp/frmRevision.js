var dataPersonaN = [];
var dataDocumentA = [];
var dataIdRevPersNat = [];
var arrayIdPersonaN = [];
var arrayIdDocumentA = [];
var EditarRpersonal = [];
var EliminarRpersonal = [];
var idCompartimiento = "";
var tipoPersonalAux = "";
var flagPersonaAux = "";
var resultadoRevisionAux = "";
var idResultadoRevisionAux = "";
var idProgramacionAux = "";
var idPersonaJuridicaAux = "";
var idDocumentoAux = "";
var estadoResultado = "";
var nombreDocumento = "";
var Rpt = "";
var estado = "";
// variables para notificacion
var idUnidadSup = "";
var unidadS = "";
var correoE = "";
var destinoOsinergmin = "";
var nombrePersonal = "";
var cuerpoPlantillaD = "";
var asuntoPlantillaD = "";
var cuerpoPlantilla = "";
var asuntoPlantilla = "";
var nroProgramacion = "";
var nroCompartimiento = "";
var nroTanque = "";
var resultado = "";
var fechaI = "";
var fechaF = "";
var obs = "";
var descripcionMaster = "";
var idMaster = "";
var esTomarAccion;
var detalle="";
var titulo2Compartimiento = "";

$(function() {
	
	$("#txtFechaInicio").datepicker();
	$("#txtFechaFin").datepicker();
    $('#txtHoraInicioH').datetimepicker({format: 'HH:mm'});
	$('#txtHoraFinH').datetimepicker({format: 'HH:mm'});

	horaActual();
	initInicio();
	
	listarDocumentosLocal(0);

	$("#txtRazonSocial").attr('disabled', 'disabled');
	$("#txtTelefono").attr('disabled', 'disabled');
	$("#txtDireccion").attr('disabled', 'disabled');
	$("#txtEmail").attr('disabled', 'disabled');
	$("#cmbDepartamento").attr('disabled', 'disabled');
	$("#cmbProvincia").attr('disabled', 'disabled');
	$("#cmbDistrito").attr('disabled', 'disabled');
	
	
	
});

function validaNumericos(event) {
	if (event.charCode >= 48 && event.charCode <= 57) {
		return true;
	}
	return false;
}

function convertDateFormat(string) {
	var info = string.split('/');
	return info[1] + '/' + info[0] + '/' + info[2];
}

function compararFechas(fechaInicio, fechafin) {

	if (fechaInicio > fechafin || fechaInicio === fechafin)
		return false

	return true;
}

function frmConfirmacion(estadoRes, idResultadoRevision, mensaje) {

	bootbox.confirm({
		title : "CONFIRMACIÓN",
		message : mensaje,
		buttons : {
			confirm : {
				label : 'Aceptar',
				className : 'btn btn-primary'

			},
			cancel : {
				label : 'Cancelar',
				className : 'btn btn-default'
			}
		},
		callback : function(result) {

			if (result == true) {
				if (estadoRes == "E") {
					$("#btnGuardarRegistro").button("loading");
					setTimeout(function() {
						registrarResultadoRev(estadoRes, idResultadoRevision);
					}, 1000);

				} else {
					$("#btnFinalizarRegistro").button("loading");
					setTimeout(function() {
						ResultadoRevFinalizar(estadoRes, idResultadoRevision);
					}, 1000);

				}
			}
		}
	});
}

function frmAgregarDocumentoAdj() {

	bootbox.confirm({
		title : "CONFIRMACIÓN",
		message : "¿Ud est&aacute; seguro de adjuntar el documento?",
		buttons : {
			confirm : {
				label : 'Aceptar',
				className : 'btn btn-primary'
			},
			cancel : {
				label : 'Cancelar',
				className : 'btn btn-default'
			}
		},
		callback : function(result) {

			if (result == true) {

				$("#btnAgregarDoc").button("loading");

				setTimeout(function() {

					registrarDoc();

				}, 100);
			}
		}
	});
}

function frmEliminar(IdPersonaNatural, IdResultadoPersonaNatural,
		IdResultadoRevision) {

	bootbox.confirm({
		title : "CONFIRMACIÓN",
		message : "¿Ud est&aacute; seguro de Eliminar?",
		buttons : {
			confirm : {
				label : 'Aceptar',
				className : 'btn btn-primary'
			},
			cancel : {
				label : 'Cancelar',
				className : 'btn btn-default'
			}
		},
		callback : function(result) {

			if (result == true) {
				eliminarRPersonaAutorizado(IdPersonaNatural,
						IdResultadoPersonaNatural, IdResultadoRevision);

			}
		}
	});
}

function frmEliminarDocumentoAdj(IdResultadoRevision, IdResultadoDocumento) {

	bootbox.confirm({
		title : "CONFIRMACIÓN",
		message : "Ud est&aacute; seguro de Eliminar?",
		buttons : {
			confirm : {
				label : 'Aceptar',
				className : 'btn btn-primary'
			},
			cancel : {
				label : 'Cancelar',
				className : 'btn btn-default'
			}
		},
		callback : function(result) {

			if (result == true) {
				eliminarDoc(IdResultadoRevision, IdResultadoDocumento);
			}
		}
	});
}

function frmDatosXCompletar(mensaje) {

	bootbox.alert({
		title : "INFORMACIÓN",
		message : mensaje,
		callback : function() {
			registrarResultadoRevision();
		}
	})
}

function frmDatosObigatorios(mensaje) {

	bootbox.alert({
		title : "AVISO",
		message : mensaje,
		callback : function() {
			
		}
	})
}

function frmValidacionHora(mensaje) {
	bootbox.alert({
		title :  "CONFIRMACIÓN",
		message : mensaje,
		callback : function(result) {
				
			var horaS = $("#clock").val();
			var valor6 = horaS.split(":");
			
			var hS = valor6[0];
			var mS = valor6[1];
			var sS = valor6[2];
			
			$("#txtHoraFinH").val(hS+":"+mS);
			
		}
	});
}

function frmValidacionHoraActual(mensaje,btn) {
	bootbox.alert({
		title :  "CONFIRMACIÓN",
		message : mensaje,
		callback : function(result) {
				
			var horaS = $("#clock").val();
			var valor6 = horaS.split(":");
			
			var hS = valor6[0];
			var mS = valor6[1];
			var sS = valor6[2];
			
			$("#txtHoraFinH").val(hS+":"+mS);
			
			if (btn == "GUARDAR") {
			
			    camposQueFaltanRegistrar();
			
			}else if(btn == "FINALIZAR") {
				
				btnFinalizarRegistro();
			}	
			
		}
	});
}


$("#cmbDepartamento").change(function(){
    cargarProvincia();
    $("#cmbDistrito").val(0);
});

$("#cmbProvincia").change(function(){
	cargarDistrito();
});

function cargarDepartamento() {

	var ceros = "00";
	
	    $.ajax({
	        url:baseURL + "pages/InspMantLimp/cargarUbigeo",
	        type:'post',
	        async:false,
	        data:{
	            idProvincia:ceros,
	            idDistrito:ceros
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	        	
	            ocultaLoading();
	            fill.combo(data.filas,'idDepartamento','nombre','#cmbDepartamento');
	            
	        },
	        error:errorAjax
	    });
}

function cargarProvincia() {

	var ceros = "00";
	
	    $.ajax({
	        url:baseURL + "pages/InspMantLimp/cargarUbigeo",
	        type:'post',
	        async:false,
	        data:{
	        	idDepartamento:$("#cmbDepartamento").val(),
	            idDistrito:ceros
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	        	
	            ocultaLoading();
	            fill.combo(data.filas,'idProvincia','nombre','#cmbProvincia');
	            
	        },
	        error:errorAjax
	    });
}

function cargarDistrito() {
	
	    $.ajax({
	        url:baseURL + "pages/InspMantLimp/cargarUbigeo",
	        type:'post',
	        async:false,
	        data:{
	        	idDepartamento:$("#cmbDepartamento").val(),
	            idProvincia:$("#cmbProvincia").val()
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	        	
	            ocultaLoading();
	            fill.combo(data.filas,'idDistrito','nombre','#cmbDistrito');
	            
	        },
	        error:errorAjax
	    });
}

function horaFinActual(btn){		
	
	var fechaI = $("#txtFechaInicio").val();
	var fechaF = $("#txtFechaFin").val();
	var fechaA = $("#fechaActual").val();
	var horaI = $("#txtHoraInicioH").val();
	var horaF = $("#txtHoraFinH").val();
	var horaS = $("#clock").val();

	var valor1 = fechaI.split("/");
	var dia1 = valor1[0];
	var mes1 = valor1[1];
	var anho1 = valor1[2];

	var valor2 = fechaF.split("/");
	var dia2 = valor2[0];
	var mes2 = valor2[1];
	var anho2 = valor2[2];

	var valor3 = fechaA.split("/");
	var dia = valor3[0];
	var mes = valor3[1];
	var anho = valor3[2];

	var valor4 = horaI.split(":");
	var hI = valor4[0];
	var mI = valor4[1];

	var valor5 = horaF.split(":");
	var hF = valor5[0];
	var mF = valor5[1];
	
	var valor6 = horaS.split(":");
	var hS = valor6[0];
	var mS = valor6[1];
	var sS = valor6[2];

	var fI = new Date(anho1, Number(mes1) - 1, dia1, hI, mI);
	var fA = new Date(anho, Number(mes) - 1, dia,hF, mF);
	var fF = new Date(anho, Number(mes) - 1, dia, hF, mF);
	var fS = new Date(anho, Number(mes) - 1, dia,hS, mS);
	
	
	if (btn == "GUARDAR") {
			
		camposQueFaltanRegistrar();
		
	}else if(btn == "FINALIZAR") {
		
		btnFinalizarRegistro();
	}	
	
	/*if(fF.getTime() == fS.getTime()){}else{var mensaje = 'La Hora Fin se actualizará a la Hora Actual '+horaS;$("#txtHoraFinH").val(hS+":"+mS);frmValidacionHoraActual(mensaje,btn);return false;}*/
}
	
function initInicio() {

	$('body').off('click', '.DescargarDoc');
	
	var date = new Date();
	var hours = date.getHours();
	var minutes = date.getMinutes();
	var ampm = hours >= 24 ? 'pm' : 'am';
	hours = hours % 24;
	hours = hours ? hours : 24; // the hour '0' should be '12'
	minutes = minutes < 10 ? '0'+minutes : minutes;
	
	if(hours==24){
		
		hours =0;
		hours = hours < 10 ? '0'+hours : hours;
		
	}else{
		
		hours = hours;
		hours = hours < 10 ? '0'+hours : hours;		
	}
	
	var strTime = hours + ':' + minutes + ' ' + ampm;
 	
	$("#txtHoraInicioH").val(hours + ':' + minutes);
	$("#txtHoraFinH").val(hours + ':' + minutes);
	 
	
	function validacionHora(){
		var fecha = new Date();

		var fechaI = $("#txtFechaInicio").val();
		var fechaF = $("#txtFechaFin").val();
		var fechaA = $("#fechaActual").val();
		var horaI = $("#txtHoraInicioH").val();
		var horaF = $("#txtHoraFinH").val();
		var horaS = $("#clock").val();

		var valor1 = fechaI.split("/");
		var dia1 = valor1[0];
		var mes1 = valor1[1];
		var anho1 = valor1[2];

		var valor2 = fechaF.split("/");
		var dia2 = valor2[0];
		var mes2 = valor2[1];
		var anho2 = valor2[2];

		var valor3 = fechaA.split("/");
		var dia = valor3[0];
		var mes = valor3[1];
		var anho = valor3[2];

		var valor4 = horaI.split(":");
		var hI = valor4[0];
		var mI = valor4[1];

		var valor5 = horaF.split(":");
		var hF = valor5[0];
		var mF = valor5[1];
		
		var valor6 = horaS.split(":");
		var hS = valor6[0];
		var mS = valor6[1];
		var sS = valor6[2];

		var fI = new Date(anho1, Number(mes1) - 1, dia1, hI, mI);
		var fA = new Date(anho, Number(mes) - 1, dia,hF, mF);
		var fF = new Date(anho2, Number(mes2) - 1, dia2, hF, mF);
		var fS = new Date(anho, Number(mes) - 1, dia,hS, mS,sS);
		
		var fecInicio = new Date(anho1, Number(mes1) - 1, dia1);
		var fecFin    = new Date(anho2, Number(mes2) - 1, dia2);
		var fecActual = new Date(anho, Number(mes) - 1, dia);

		fecInicio.setHours(0,0,0,0);
		fecFin.setHours(0,0,0,0);
		fecActual.setHours(0,0,0,0);
		
		
        if (fechaF.length > 0) {
			
			if(fecInicio.getTime() == fecActual.getTime()&& fecFin.getTime() == fecActual.getTime()){
			   //alert('FECHA INICIO Y FECHA FIN SON IGUAL A FECHA ACTUAL');
			   if (fF < fI) {
					
					var mensaje = 'Hora no válida.';
					frmDatosObigatorios(mensaje);
					
					$("#txtHoraInicioH").val("");

					return false;

				}else if(fS < fF){
					var mensaje = 'Hora no válida. No debe ser mayor a la Hora Actual '+horaS+'';
					frmValidacionHora(mensaje);

					$("#txtHoraFinH").val("");
					
					return false;
					
				}
				
			}else if(fecInicio.getTime() != fecActual.getTime()&& fecFin.getTime() == fecActual.getTime()){	

			    //alert('FECHA INICIO ES DIFERENTE DE FECHA ACTUAL - FECHA FIN ES IGUAL A FECHA ACTUAL');
				if(fS < fF){
					var mensaje = 'Hora no válida. No debe ser mayor a la Hora Actual '+horaS+'';
					frmValidacionHora(mensaje);

					$("#txtHoraFinH").val("");
					
					return false;
				
			   }
				
			}else{
				if(fecInicio.getTime() == fecFin.getTime()){
					
					//alert('FECHA INICIO Y FECHA FIN SON IGUALES PERO DIFERENTES DE HORA ACTUAL');
					if (fF < fI) {
					
						var mensaje = 'Hora no válida.';
						frmDatosObigatorios(mensaje);
						
						$("#txtHoraInicioH").val("");

						return false;

					}
														   
				}else{
					
					//alert('FECHA INICIO Y FECHA FIN SON DIFERENTES');
					
				}
			}
		}
			
		/*if(fInicio.getTime() == fActual.getTime()&& fFin.getTime() == fActual.getTime()){
			
			if (fechaF.length > 0) {
						
				if (fF < fI) {
					
					var mensaje = 'Hora no válida.';
					frmDatosObigatorios(mensaje);
					
					$("#txtHoraInicioH").val("");

					return false;

				}else if(fS < fF){
					
					var mensaje = 'Hora no válida. No debe ser mayor a la Hora Actual '+horaS+'';
					frmValidacionHora(mensaje);

					$("#txtHoraFinH").val("");
					
					return false;
					
				}else{
					
					if(fI > fS){
				
						var mensaje = 'Hora no válida. No debe ser mayor a la Hora Actual'+horaS+'';
						frmValidacionHora(mensaje);

						$("#txtHoraInicioH").val("");
						
						$("#txtHoraFinH").val("");

						return false;				
					}				
				}

			} else {
			   
				if (fA < fI) {
					
					var mensaje = 'Hora no válida.';
					frmDatosObigatorios(mensaje);
					
					$("#txtHoraInicioH").val(""); 

					return false;

				}else if(fS < fA){
					
					var mensaje = 'Hora no válida. No debe ser mayor a la Hora Actual'+horaS+'';
					frmValidacionHora(mensaje);

					$("#txtHoraFinH").val("");

					return false;
					
				}else{

				   if(fI > fS){
				
						var mensaje = 'Hora no válida. No debe ser mayor a la Hora Actual ' +horaS+'';
						frmValidacionHora(mensaje);

						$("#txtHoraInicioH").val("");
						$("#txtHoraFinH").val("");

						return false;				
					}			
				}

			}

            
		}else{
			
			if(fS < fF){
				
				var mensaje = 'Hora no válida. No debe ser mayor a la Hora Actual '+horaS+'';
				frmValidacionHora(mensaje);

				$("#txtHoraFinH").val("");
				
				return false;
				
			}
			
		}*/

		
        
		
	}
	
//	$("html" ).click(function() {
//		validacionHora();
//		 
//	});

	$("#txtFechaInicio").change(function() {

		var fecha = new Date();

		var fechaI = $("#txtFechaInicio").val();
		var fechaF = $("#txtFechaFin").val();
		var fechaA = $("#fechaActual").val();
		var fechaC = $("#fechaCreacion").val();
		var fechaP = $("#fechaProgramacion").val();

		var valor1 = fechaI.split("/");
		var dia1 = valor1[0];
		var mes1 = valor1[1];
		var anho1 = valor1[2];

		var valor2 = fechaF.split("/");
		var dia2 = valor2[0];
		var mes2 = valor2[1];
		var anho2 = valor2[2];

		var valor3 = fechaA.split("/");
		var dia = valor3[0];
		var mes = valor3[1];
		var anho = valor3[2];

		var valor4 = fechaC.split("/");
		var dia4 = valor4[0];
		var mes4 = valor4[1];
		var anho4 = valor4[2];

		var valor5 = fechaP.split("/");
		var dia5 = valor5[0];
		var mes5 = valor5[1];
		var anho5 = valor5[2];

		var fI = new Date(anho1, Number(mes1) - 1, dia1);
		var fA = new Date(anho, Number(mes) - 1, dia);
		var fF = new Date(anho2, Number(mes2) - 1, dia2);
		var fC = new Date(anho4, Number(mes4) - 1, dia4);
		var fP = new Date(anho5, Number(mes5) - 1, dia5);

		if (fechaA.length > 0) {

			if (fI >= fC && fI <= fA) {

			} else {

				var mensaje = "Fecha no válida.";
				frmDatosObigatorios(mensaje);

				$("#txtFechaInicio").val("");

				return false;

			}

			if (fF < fI) {

				var mensaje = "Fecha no válida.";
				frmDatosObigatorios(mensaje);

				$("#txtFechaFin").val("");

				return false;
			}

		}

	});

	$("#txtFechaFin").change(function() {

		var fecha = new Date();

		var fechaI = $("#txtFechaInicio").val();
		var fechaF = $("#txtFechaFin").val();
		var fechaA = $("#fechaActual").val();
		var fechaC = $("#fechaCreacion").val();
		var fechaP = $("#fechaProgramacion").val();

		var valor1 = fechaI.split("/");
		var dia1 = valor1[0];
		var mes1 = valor1[1];
		var anho1 = valor1[2];

		var valor2 = fechaF.split("/");
		var dia2 = valor2[0];
		var mes2 = valor2[1];
		var anho2 = valor2[2];

		var valor3 = fechaA.split("/");
		var dia = valor3[0];
		var mes = valor3[1];
		var anho = valor3[2];

		var valor4 = fechaC.split("/");
		var dia4 = valor4[0];
		var mes4 = valor4[1];
		var anho4 = valor4[2];

		var valor5 = fechaP.split("/");
		var dia5 = valor5[0];
		var mes5 = valor5[1];
		var anho5 = valor5[2];

		var fI = new Date(anho1, Number(mes1) - 1, dia1);
		var fA = new Date(anho, Number(mes) - 1, dia);
		var fF = new Date(anho2, Number(mes2) - 1, dia2);
		var fC = new Date(anho4, Number(mes4) - 1, dia4);
		var fP = new Date(anho5, Number(mes5) - 1, dia5);

		if (fechaA.length > 0) {

			if (fF >= fC && fF <= fA) {

			} else {

				var mensaje = "Fecha no válida";
				frmDatosObigatorios(mensaje);

				$("#txtFechaFin").val("");

				return false;

			}

			if (fF < fI) {

				var mensaje = "Fecha no válida.";
				frmDatosObigatorios(mensaje);

				$("#txtFechaFin").val("");

				return false;

			}

		}

	});

	$('#btnValidarRUC').click(function() {
		
		if ($('#txtRuc').val().length == 11) {
           
		   $('#btnValidarRUC').button("loading");
		   
		    setTimeout(function() {

			     cargarDatosRuc();

		    }, 100);
		   
		}else{
			
			var mensaje = 'RUC Invalido. La longitud m&aacute;xima del RUC es de once(11).';
			frmDatosObigatorios(mensaje);
		}

	});
	
	$('#btnNuevaPers').click(function() {

		var idPRN = "";
		$('#PersonalAutorizado').modal('show');

		abrirInspectorAutorizadoA(idPRN);

		estado = "NUEVA_PERSONA";

		nuevoPersonalAutorizado(estado);
	});

	$("#uploadfile").change(function() {
		var filename = $("#uploadfile")[0].files[0];
		$('#nombreArchivoRR').text(filename.name);

		$("#btnAgregarDoc").prop("disabled", this.files.length == 0);

	});

	/*
	 * $('body').on('click', '#btnAgregarDoc',function(){
	 * //$('#btnAgregarDoc').click(function(){ frmAgregarDocumentoAdj(); });
	 */

	$('body').on('click', '#btnAgregarDoc', function(e) {
		e.preventDefault();
		e.stopImmediatePropagation();
		frmAgregarDocumentoAdj();
	});

	// DescargarDoc
	$('body').on('click', '.DescargarDoc', function() {
		console.log('download');
		var cadena = $(this).attr("id");

		var arrayCadena = cadena.split("%");

		var nombreDocumento = arrayCadena[0];
		var archivoAdjunto = arrayCadena[1];

		console.log(archivoAdjunto);
		// var blob = new Blob([archivoAdjunto], {type: 'application/pdf'});
		var blob = b64toBlob(archivoAdjunto, 'application/pdf');

		// creamos un FileReader para leer el Blob
		var reader = new FileReader();
		// Definimos la función que manejará el archivo
		// una vez haya terminado de leerlo
		reader.onload = function(event) {
			// Usaremos un link para iniciar la descarga
			var save = document.createElement('a');
			save.href = event.target.result;
			save.target = '_blank';
			// Truco: así le damos el nombre al archivo
			save.download = nombreDocumento;
			var clicEvent = new MouseEvent('click', {
				'view' : window,
				'bubbles' : true,
				'cancelable' : true
			});
			// Simulamos un clic del usuario
			// no es necesario agregar el link al DOM.
			save.dispatchEvent(clicEvent);
			// Y liberamos recursos...
			(window.URL || window.webkitURL).revokeObjectURL(save.href);
		};
		// Leemos el blob y esperamos a que dispare el evento "load"
		reader.readAsDataURL(blob);
	});

	$('#btnGuardarRegistro').click(function() {
		
		var ruc = "";
		var razonSocial = "";
		var direccion   = "";
		var email = "";
		var departamento = "";
		var provincia = "";
		var distrito = "";
		var valor_encontrado_obligatorio = 0;

		if ($("#txtExisteIdPersonaJuridica").val() == "NO") {
			
			if ($("#txtRazonSocial").val().length > 0) {
				
					if ($('input[id=chk_PsnalExterno]').is(':checked')) {

						var cmbTipoPersonal = $("#cmbTipoPersonal").val();

							if (cmbTipoPersonal == 2) {

								var txtIdPersonaJuridica = $("#txtIdPersonaJuridica").val();
								
								var txtRuc = $("#txtRuc").val();
								
								var txtRazonSocial = $("#txtRazonSocial").val();
								
								var txtDireccion = $("#txtDireccion").val();
								
								var txtEmail = $("#txtEmail").val();
								
								var cmbDepartamento = $("#cmbDepartamento").val();
								
								var cmbProvincia = $("#cmbProvincia").val();
								
								var cmbDistrito = $("#cmbDistrito").val();
								
								if (txtRuc.length <= 0) {
									
									ruc = '<span style="padding-left: 20px;">Ingresar N&uacute;mero de RUC y click en el bot&oacute;n VALIDAR.</span><br>';
								    valor_encontrado_obligatorio = 2;
								    
								    $("#txtExisteIdPersonaJuridica").val("NO")
									$("#txtIdPersonaJuridica").val("");
									$("#txtRazonSocial").val("");
									$("#txtTelefono").val("");
									cargarDepartamento();
									$("#cmbDepartamento").val("0");
									$("#cmbProvincia").val("0");
									$("#cmbDistrito").val("0");
									$("#txtDireccion").val("");
									$("#txtEmail").val("");
									$("#txtIdDep").val("");
									$("#txtIdDis").val("");
									$("#txtIdPro").val("");
									$("#txtDirec").val("");
									
									$("#txtRazonSocial").attr('disabled', 'disabled');
									$("#txtTelefono").attr('disabled', 'disabled');
									$("#txtDireccion").attr('disabled', 'disabled');
									$("#txtEmail").attr('disabled', 'disabled');
									$("#cmbDepartamento").attr('disabled', 'disabled');
									$("#cmbProvincia").attr('disabled', 'disabled');
									$("#cmbDistrito").attr('disabled', 'disabled');

								}else{
									
									if(txtRuc.length < 11) {
										
										ruc = '<span style="padding-left: 20px;">La longitud m&aacute;xima del RUC es de once(11). Rectificar y click en el bot&oacute;n VALIDAR.</span><br>';
										valor_encontrado_obligatorio = 2;

                                        $("#txtExisteIdPersonaJuridica").val("NO")
										$("#txtIdPersonaJuridica").val("");
										$("#txtRazonSocial").val("");
										$("#txtTelefono").val("");
										cargarDepartamento();
										$("#cmbDepartamento").val("0");
										$("#cmbProvincia").val("0");
										$("#cmbDistrito").val("0");
										$("#txtDireccion").val("");
										$("#txtEmail").val("");
										$("#txtIdDep").val("");
										$("#txtIdDis").val("");
										$("#txtIdPro").val("");
										$("#txtDirec").val("");
										
										$("#txtRazonSocial").attr('disabled', 'disabled');
										$("#txtTelefono").attr('disabled', 'disabled');
										$("#txtDireccion").attr('disabled', 'disabled');
										$("#txtEmail").attr('disabled', 'disabled');
										$("#cmbDepartamento").attr('disabled', 'disabled');
										$("#cmbProvincia").attr('disabled', 'disabled');
										$("#cmbDistrito").attr('disabled', 'disabled');
									}
								}
								
								if (txtRazonSocial.length <= 0) {

									razonSocial = '<span style="padding-left: 20px;">Ingresar Razón Social.</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (txtDireccion.length <= 0) {

									direccion = '<span style="padding-left: 20px;">Ingresar Dirección.</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (txtEmail.length <= 0) {

									email = '<span style="padding-left: 20px;">Ingresar Correo Electrónico .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbDepartamento.length <= 0) {

									departamento = '<span style="padding-left: 20px;">Seleccionar Departamento .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbProvincia.length <= 0) {

									provincia = '<span style="padding-left: 20px;">Seleccionar Provincia .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbDistrito.length <= 0) {

									distrito = '<span style="padding-left: 20px;">Seleccionar Distrito .</span><br>';
									valor_encontrado_obligatorio = 2;
								}

							}
						
					}
					
					if(valor_encontrado_obligatorio == 2){
	
						var mensaje = "Campos Obligatorios:" + "<br><br>" + ruc + razonSocial 
									+ direccion + email + departamento + provincia + distrito;

							frmDatosObigatorios(mensaje);

							return false;
						
					}else{
						guardarRUC("GUARDAR");
						//alert("GUARDAR RUC");
					}
					
			}else{
				horaFinActual("GUARDAR");
				//camposQueFaltanRegistrar();
			}
			
		}else if ($("#txtExisteIdPersonaJuridica").val() == "SI") {
			
			if ($("#txtRazonSocial").val().length > 0) {
				
				if ($('input[id=chk_PsnalExterno]').is(':checked')) {

						var cmbTipoPersonal = $("#cmbTipoPersonal").val();

							if (cmbTipoPersonal == 2) {

								var txtIdPersonaJuridica = $("#txtIdPersonaJuridica").val();
								
								var txtRuc = $("#txtRuc").val();
								
								var txtRazonSocial = $("#txtRazonSocial").val();
								
								var txtDireccion = $("#txtDireccion").val();
								
								var txtEmail = $("#txtEmail").val();
								
								var cmbDepartamento = $("#cmbDepartamento").val();
								
								var cmbProvincia = $("#cmbProvincia").val();
								
								var cmbDistrito = $("#cmbDistrito").val();
								
								if (txtRuc.length <= 0) {
									
									ruc = '<span style="padding-left: 20px;">Ingresar N&uacute;mero de RUC y click en el bot&oacute;n VALIDAR.</span><br>';
								    valor_encontrado_obligatorio = 2;
								    
								    $("#txtExisteIdPersonaJuridica").val("NO")
									$("#txtIdPersonaJuridica").val("");
									$("#txtRazonSocial").val("");
									$("#txtTelefono").val("");
									cargarDepartamento();
									$("#cmbDepartamento").val("0");
									$("#cmbProvincia").val("0");
									$("#cmbDistrito").val("0");
									$("#txtDireccion").val("");
									$("#txtEmail").val("");
									$("#txtIdDep").val("");
									$("#txtIdDis").val("");
									$("#txtIdPro").val("");
									$("#txtDirec").val("");
									
									$("#txtRazonSocial").attr('disabled', 'disabled');
									$("#txtTelefono").attr('disabled', 'disabled');
									$("#txtDireccion").attr('disabled', 'disabled');
									$("#txtEmail").attr('disabled', 'disabled');
									$("#cmbDepartamento").attr('disabled', 'disabled');
									$("#cmbProvincia").attr('disabled', 'disabled');
									$("#cmbDistrito").attr('disabled', 'disabled');

								}else{
									
									if(txtRuc.length < 11) {
										
										ruc = '<span style="padding-left: 20px;">La longitud m&aacute;xima del RUC es de once(11). Rectificar y click en el bot&oacute;n VALIDAR.</span><br>';
										valor_encontrado_obligatorio = 2;

                                        $("#txtExisteIdPersonaJuridica").val("NO")
										$("#txtIdPersonaJuridica").val("");
										$("#txtRazonSocial").val("");
										$("#txtTelefono").val("");
										cargarDepartamento();
										$("#cmbDepartamento").val("0");
										$("#cmbProvincia").val("0");
										$("#cmbDistrito").val("0");
										$("#txtDireccion").val("");
										$("#txtEmail").val("");
										$("#txtIdDep").val("");
										$("#txtIdDis").val("");
										$("#txtIdPro").val("");
										$("#txtDirec").val("");
										
										$("#txtRazonSocial").attr('disabled', 'disabled');
										$("#txtTelefono").attr('disabled', 'disabled');
										$("#txtDireccion").attr('disabled', 'disabled');
										$("#txtEmail").attr('disabled', 'disabled');
										$("#cmbDepartamento").attr('disabled', 'disabled');
										$("#cmbProvincia").attr('disabled', 'disabled');
										$("#cmbDistrito").attr('disabled', 'disabled');
									}
								}
								
								if (txtRazonSocial.length <= 0) {

									razonSocial = '<span style="padding-left: 20px;">Ingresar Razón Social.</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (txtDireccion.length <= 0) {

									direccion = '<span style="padding-left: 20px;">Ingresar Dirección.</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (txtEmail.length <= 0) {

									email = '<span style="padding-left: 20px;">Ingresar Correo Electrónico .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbDepartamento.length <= 0) {

									departamento = '<span style="padding-left: 20px;">Seleccionar Departamento .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbProvincia.length <= 0) {

									provincia = '<span style="padding-left: 20px;">Seleccionar Provincia .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbDistrito.length <= 0) {

									distrito = '<span style="padding-left: 20px;">Seleccionar Distrito .</span><br>';
									valor_encontrado_obligatorio = 2;
								}

							}
						
					}
					
					if(valor_encontrado_obligatorio == 2){
	
						var mensaje = "Campos Obligatorios:" + "<br><br>" + ruc + razonSocial 
									+ direccion + email + departamento + provincia + distrito;

							frmDatosObigatorios(mensaje);

							return false;
						
					}else{
						editarRUC("GUARDAR");
						
					}
				
			}
		}


	});

	$('#btnFinalizarRegistro').click(function() {
		
		var ruc = "";
		var razonSocial = "";
		var direccion   = "";
		var email = "";
		var departamento = "";
		var provincia = "";
		var distrito = "";
		var valor_encontrado_obligatorio = 0;
		
		if ($("#txtExisteIdPersonaJuridica").val() == "NO") {
			
			if ($("#txtRazonSocial").val().length > 0) {
				
				if ($('input[id=chk_PsnalExterno]').is(':checked')) {

						var cmbTipoPersonal = $("#cmbTipoPersonal").val();

							if (cmbTipoPersonal == 2) {

								var txtIdPersonaJuridica = $("#txtIdPersonaJuridica").val();
								
								var txtRuc = $("#txtRuc").val();
								
								var txtRazonSocial = $("#txtRazonSocial").val();
								
								var txtDireccion = $("#txtDireccion").val();
								
								var txtEmail = $("#txtEmail").val();
								
								var cmbDepartamento = $("#cmbDepartamento").val();
								
								var cmbProvincia = $("#cmbProvincia").val();
								
								var cmbDistrito = $("#cmbDistrito").val();
								
								if (txtRuc.length <= 0) {
									
									ruc = '<span style="padding-left: 20px;">Ingresar N&uacute;mero de RUC y click en el bot&oacute;n VALIDAR.</span><br>';
								    valor_encontrado_obligatorio = 2;
								    
								    $("#txtExisteIdPersonaJuridica").val("NO")
									$("#txtIdPersonaJuridica").val("");
									$("#txtRazonSocial").val("");
									$("#txtTelefono").val("");
									cargarDepartamento();
									$("#cmbDepartamento").val("0");
									$("#cmbProvincia").val("0");
									$("#cmbDistrito").val("0");
									$("#txtDireccion").val("");
									$("#txtEmail").val("");
									$("#txtIdDep").val("");
									$("#txtIdDis").val("");
									$("#txtIdPro").val("");
									$("#txtDirec").val("");
									
									$("#txtRazonSocial").attr('disabled', 'disabled');
									$("#txtTelefono").attr('disabled', 'disabled');
									$("#txtDireccion").attr('disabled', 'disabled');
									$("#txtEmail").attr('disabled', 'disabled');
									$("#cmbDepartamento").attr('disabled', 'disabled');
									$("#cmbProvincia").attr('disabled', 'disabled');
									$("#cmbDistrito").attr('disabled', 'disabled');

								}else{
									
									if(txtRuc.length < 11) {
										
										ruc = '<span style="padding-left: 20px;">La longitud m&aacute;xima del RUC es de once(11). Rectificar y click en el bot&oacute;n VALIDAR.</span><br>';
										valor_encontrado_obligatorio = 2;

                                        $("#txtExisteIdPersonaJuridica").val("NO")
										$("#txtIdPersonaJuridica").val("");
										$("#txtRazonSocial").val("");
										$("#txtTelefono").val("");
										cargarDepartamento();
										$("#cmbDepartamento").val("0");
										$("#cmbProvincia").val("0");
										$("#cmbDistrito").val("0");
										$("#txtDireccion").val("");
										$("#txtEmail").val("");
										$("#txtIdDep").val("");
										$("#txtIdDis").val("");
										$("#txtIdPro").val("");
										$("#txtDirec").val("");
										
										$("#txtRazonSocial").attr('disabled', 'disabled');
										$("#txtTelefono").attr('disabled', 'disabled');
										$("#txtDireccion").attr('disabled', 'disabled');
										$("#txtEmail").attr('disabled', 'disabled');
										$("#cmbDepartamento").attr('disabled', 'disabled');
										$("#cmbProvincia").attr('disabled', 'disabled');
										$("#cmbDistrito").attr('disabled', 'disabled');
									}
								}
								
								if (txtRazonSocial.length <= 0) {

									razonSocial = '<span style="padding-left: 20px;">Ingresar Razón Social.</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (txtDireccion.length <= 0) {

									direccion = '<span style="padding-left: 20px;">Ingresar Dirección.</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (txtEmail.length <= 0) {

									email = '<span style="padding-left: 20px;">Ingresar Correo Electrónico .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbDepartamento.length <= 0) {

									departamento = '<span style="padding-left: 20px;">Seleccionar Departamento .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbProvincia.length <= 0) {

									provincia = '<span style="padding-left: 20px;">Seleccionar Provincia .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbDistrito.length <= 0) {

									distrito = '<span style="padding-left: 20px;">Seleccionar Distrito .</span><br>';
									valor_encontrado_obligatorio = 2;
								}

							}
						
					}
					
					if(valor_encontrado_obligatorio == 2){
	
						var mensaje = "Campos Obligatorios:" + "<br><br>" + ruc + razonSocial 
									+ direccion + email + departamento + provincia + distrito;

							frmDatosObigatorios(mensaje);

							return false;
						
					}else{
						guardarRUC("FINALIZAR");
						//alert("GUARDAR RUC");
					}
			}else{
				//camposQueFaltanRegistrar();
				horaFinActual("FINALIZAR");
			}
			
		}else if ($("#txtExisteIdPersonaJuridica").val() == "SI") {
			
			if ($("#txtRazonSocial").val().length > 0) {
				
				if ($('input[id=chk_PsnalExterno]').is(':checked')) {

						var cmbTipoPersonal = $("#cmbTipoPersonal").val();

							if (cmbTipoPersonal == 2) {

								var txtIdPersonaJuridica = $("#txtIdPersonaJuridica").val();
								
								var txtRuc = $("#txtRuc").val();
								
								var txtRazonSocial = $("#txtRazonSocial").val();
								
								var txtDireccion = $("#txtDireccion").val();
								
								var txtEmail = $("#txtEmail").val();
								
								var cmbDepartamento = $("#cmbDepartamento").val();
								
								var cmbProvincia = $("#cmbProvincia").val();
								
								var cmbDistrito = $("#cmbDistrito").val();
								
								if (txtRuc.length <= 0) {
									
									ruc = '<span style="padding-left: 20px;">Ingresar N&uacute;mero de RUC y click en el bot&oacute;n VALIDAR.</span><br>';
								    valor_encontrado_obligatorio = 2;
								    
								    $("#txtExisteIdPersonaJuridica").val("NO")
									$("#txtIdPersonaJuridica").val("");
									$("#txtRazonSocial").val("");
									$("#txtTelefono").val("");
									cargarDepartamento();
									$("#cmbDepartamento").val("0");
									$("#cmbProvincia").val("0");
									$("#cmbDistrito").val("0");
									$("#txtDireccion").val("");
									$("#txtEmail").val("");
									$("#txtIdDep").val("");
									$("#txtIdDis").val("");
									$("#txtIdPro").val("");
									$("#txtDirec").val("");
									
									$("#txtRazonSocial").attr('disabled', 'disabled');
									$("#txtTelefono").attr('disabled', 'disabled');
									$("#txtDireccion").attr('disabled', 'disabled');
									$("#txtEmail").attr('disabled', 'disabled');
									$("#cmbDepartamento").attr('disabled', 'disabled');
									$("#cmbProvincia").attr('disabled', 'disabled');
									$("#cmbDistrito").attr('disabled', 'disabled');

								}else{
									
									if(txtRuc.length < 11) {
										
										ruc = '<span style="padding-left: 20px;">La longitud m&aacute;xima del RUC es de once(11). Rectificar y click en el bot&oacute;n VALIDAR.</span><br>';
										valor_encontrado_obligatorio = 2;

                                        $("#txtExisteIdPersonaJuridica").val("NO")
										$("#txtIdPersonaJuridica").val("");
										$("#txtRazonSocial").val("");
										$("#txtTelefono").val("");
										cargarDepartamento();
										$("#cmbDepartamento").val("0");
										$("#cmbProvincia").val("0");
										$("#cmbDistrito").val("0");
										$("#txtDireccion").val("");
										$("#txtEmail").val("");
										$("#txtIdDep").val("");
										$("#txtIdDis").val("");
										$("#txtIdPro").val("");
										$("#txtDirec").val("");
										
										$("#txtRazonSocial").attr('disabled', 'disabled');
										$("#txtTelefono").attr('disabled', 'disabled');
										$("#txtDireccion").attr('disabled', 'disabled');
										$("#txtEmail").attr('disabled', 'disabled');
										$("#cmbDepartamento").attr('disabled', 'disabled');
										$("#cmbProvincia").attr('disabled', 'disabled');
										$("#cmbDistrito").attr('disabled', 'disabled');
									}
								}
								
								if (txtRazonSocial.length <= 0) {

									razonSocial = '<span style="padding-left: 20px;">Ingresar Razón Social.</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (txtDireccion.length <= 0) {

									direccion = '<span style="padding-left: 20px;">Ingresar Dirección.</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (txtEmail.length <= 0) {

									email = '<span style="padding-left: 20px;">Ingresar Correo Electrónico .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbDepartamento.length <= 0) {

									departamento = '<span style="padding-left: 20px;">Seleccionar Departamento .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbProvincia.length <= 0) {

									provincia = '<span style="padding-left: 20px;">Seleccionar Provincia .</span><br>';
									valor_encontrado_obligatorio = 2;
								}
								
								if (cmbDistrito.length <= 0) {

									distrito = '<span style="padding-left: 20px;">Seleccionar Distrito .</span><br>';
									valor_encontrado_obligatorio = 2;
								}

							}
						
					}
					
					if(valor_encontrado_obligatorio == 2){
	
						var mensaje = "Campos Obligatorios:" + "<br><br>" + ruc + razonSocial 
									+ direccion + email + departamento + provincia + distrito;

						frmDatosObigatorios(mensaje);

						return false;
						
					}else{
						editarRUC("FINALIZAR");
					}
				
				//horaFinActual("GUARDAR");
				//camposQueFaltanRegistrar();
			}
		}

	});
	
	
	$('#btnRegresar').click(function() {

		ReloadGrid();
	});

	// $('#txtRazonSocial').attr('disabled','disabled');
	// $('#txtTelefono').attr('disabled','disabled');
};

function ReloadGrid() {

	$("#gridTanqueCL").jqGrid("setGridParam", {
		datatype : "json"
	}).trigger("reloadGrid", [ {
		current : true,
		page : 1
	} ]);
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

function horaActual() {
	
    var today = new Date();
    var hr = today.getHours();
    var min = today.getMinutes();
    var sec = today.getSeconds();

    m = checkTime(min);
    s = checkTime(sec);
    
	$("#clock").val(hr + ":" + m + ":" + s);

    var time = setTimeout(function(){
		horaActual(); 
	}, 500);
	
}

function checkTime(i) {
	
    if (i < 10) {
        i = "0"+i;
    }
    return i;
}

function TraerIDMasterIML(cod, dom, app) {

    $.ajax({
        url:baseURL + "pages/InspMantLimp/cargarComboTipo",
        type:'post',
        async:false,
        data:{
        	codigo : cod.toUpperCase(),
        	dominio : dom.toUpperCase(),
        	aplicacion : app.toUpperCase()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
        	$.each(data.filas, function( index, value ) {
            	
        		descripcionMaster = value.descripcion;
        		idMaster = value.idMaestroColumna;
        		
            });
            
        },
        error:errorAjax
    });
}

function BuscarPlantillaNotificacionIML() {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/traerPlantillaMsj",
		type : 'post',
		async : false,
		data : {
			codigoFuncionalidad : 'TF026'
		},
		beforeSend : muestraLoading,
		success : function(data) {

			ocultaLoading();

			$.each(data.filas, function(index, value) {
				// Cuerpo de Mensaje Plantilla
				cuerpoPlantilla = value.mensaje
				// Asunto de Mensaje Plantilla
				asuntoPlantilla = value.asunto;
			});

		},
		error : errorAjax
	});

}

function BuscarPlantillaDestinatario() {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/traerPlantillaPersonal",
		type : 'post',
		async : false,
		data : {
			codigoFuncionalidad : 'TF034'
		},
		beforeSend : muestraLoading,
		success : function(data) {

			ocultaLoading();

			$.each(data.filas, function(index, value) {
				// Correo de Usuario Osinergmin
				destinoOsinergmin = value.correoElectronico;
				//destinoOsinergmin = "correo de prueba";
				// Nombre de Personal
				nombrePersonal = value.nombreCompleto;
				// Cuerpo de Mensaje Plantilla
				cuerpoPlantillaD = value.mensaje;
				// Asunto de Mensaje Plantilla
				asuntoPlantillaD = value.asunto;
			});

		},
		error : errorAjax
	});
}

function EnviarCorreoInsManLim(correo, unidadOperativa, nroProgramacion,
		nroCompartimiento, nroTanque, resultado, fechaI, fechaF, obs) {

	TraerIDMasterIML('DESTNOT1', 'PARAMETRO_NOTIFICA', 'SIBAD');
	var emisor = descripcionMaster;
	
	BuscarPlantillaNotificacionIML();

	var asuntoFinal = asuntoPlantilla.replace(/{nro_programacion}/g,
			nroProgramacion);

	var mensajeFinal = cuerpoPlantilla.replace(/<br>/g, '\n').replace(
			/{unidad_operativa}/g, unidadOperativa).replace(
			/{nro_programacion}/g, nroProgramacion).replace(
			/{nro_compartimiento}/g, nroCompartimiento).replace(
			/{nro_tanque}/g, nroTanque).replace(/{resultado}/g, resultado)
			.replace(/{fecha_inicio}/g, fechaI).replace(/{fecha_fin}/g, fechaF)
			.replace(/{observacion}/g, obs);

	BuscarPlantillaDestinatario();

	var destinatario = destinoOsinergmin;

	var asuntoFinDest = asuntoPlantillaD.replace(/{nro_programacion}/g,
			nroProgramacion);

	var mensajeFinDest = cuerpoPlantillaD.replace(/<br>/g, '\n').replace(
			/{nombre_personal}/g, nombrePersonal).replace(
			/{unidad_operativa}/g, unidadOperativa).replace(
			/{nro_programacion}/g, nroProgramacion).replace(
			/{nro_compartimiento}/g, nroCompartimiento).replace(
			/{nro_tanque}/g, nroTanque).replace(/{resultado}/g, resultado)
			.replace(/{fecha_inicio}/g, fechaI).replace(/{fecha_fin}/g, fechaF)
			.replace(/{observacion}/g, obs);

	$.ajax({
		url : baseURL + "pages/InspMantLimp/sendEmail",
		type : "get",
		async : false,
		data : {
			destino : correo,
			correoEmisor : emisor,
			mensaje : mensajeFinal,
			asunto : asuntoFinal
		},
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();
			// alert("SE LE ENVIARÁ UNA NOTIFICACION A LA UNIDAD OPERATIVA");
		},
		error : errorAjax
	});

	EnviarNotificacionDestinatarioIML(destinatario, mensajeFinDest, asuntoFinDest, emisor);

}

function EnviarNotificacionDestinatarioIML(destinatario, mensajeDest, asuntoDest, emisor) {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/sendEmail",
		type : "get",
		async : false,
		data : {
			destino : destinatario,
			correoEmisor : emisor,
			mensaje : mensajeDest,
			asunto : asuntoDest
		},
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();
			alert("SE LE ENVIARÁ UNA NOTIFICACION A LA UNIDAD OPERATIVA");
		},
		error : errorAjax
	});
}

function registrarResultadoRevision() {

	//alert("ENTRO AL REGISTRO");
	
	var estadoRes = "E";
	var idResultadoRevision = $("#idResultadoRevision").val();
	var estadoRegistro = $("#estadoRegistro").val();
	var mensaje = "¿Desea guardar el registro?";

	if (estadoRegistro == "EN_REGISTRO") {
		//alert(estadoRegistro);
		frmConfirmacion(estadoRes, idResultadoRevision, mensaje);

	} else if (estadoRegistro == "NUEVO_REGISTRO") {
		//alert(estadoRegistro);
		frmConfirmacion(estadoRes, idResultadoRevision, mensaje);
	}
}
function btnFinalizarRegistro(){
	
	var estadoRes = "F";
	var idResultadoRevision = $("#idResultadoRevision").val();
	var estadoRegistro = $("#estadoRegistro").val();
	var mensaje = "No podrá realizar cambios.¿Está seguro de finalizar el registro?";

	var fecha = new Date();

	var fechaI = $("#txtFechaInicio").val();
	var fechaF = $("#txtFechaFin").val();
	var fechaA = $("#fechaActual").val();
	var horaI = $("#txtHoraInicioH").val();
	var horaF = $("#txtHoraFinH").val();

	var valor1 = fechaI.split("/");
	var dia1 = valor1[0];
	var mes1 = valor1[1];
	var anho1 = valor1[2];

	var valor2 = fechaF.split("/");
	var dia2 = valor2[0];
	var mes2 = valor2[1];
	var anho2 = valor2[2];

	var valor3 = fechaA.split("/");
	var dia = valor3[0];
	var mes = valor3[1];
	var anho = valor3[2];

	var valor4 = horaI.split(":");
	var hI = valor4[0];
	var mI = valor4[1];

	var valor5 = horaF.split(":");
	var hF = valor5[0];
	var mF = valor5[1];

	var fI = new Date(anho1, Number(mes1) - 1, dia1, hI, mI);
	var fA = new Date(anho, Number(mes) - 1, dia);
	var fF = new Date(anho2, Number(mes2) - 1, dia2, hF, mF);

	var txtFechaInicio = $("#txtFechaInicio").val();

	if (txtFechaInicio.length <= 0) {

		var mensaje = 'Ingrese una fecha de inicio.';
		frmDatosObigatorios(mensaje);

		return false;
	}

	var txtFechaFin = $("#txtFechaFin").val();

	if (txtFechaFin.length <= 0) {

		var mensaje = 'Ingrese una fecha de fin.';
		frmDatosObigatorios(mensaje);

		return false;
	}

	var txtHoraInicioH = $("#txtHoraInicioH").val();

	if (txtHoraInicioH.length <= 0) {

		var mensaje = 'Ingrese una hora de inicio.';
		frmDatosObigatorios(mensaje);

		return false;
	}

	var txtHoraFinH = $("#txtHoraFinH").val();

	if (txtHoraFinH.length <= 0) {

		var mensaje = 'Ingrese una hora de fin.';
		frmDatosObigatorios(mensaje);

		return false;
	}

	/*if (fF < fI) {

		var mensaje = 'Hora no válida.';
		frmDatosObigatorios(mensaje);

		$("#txtHoraFinH").val("");

		return false;

	} else  {
		
		//alert(fF +' < '+ fI);
	}*/

	if ($('input[name=Personal]').is(':checked')) {

	} else {

		var mensaje = 'Seleccione un tipo de personal.';
		frmDatosObigatorios(mensaje);

		return false;
	}

	if ($('input[id=chk_PsnalInterno]').is(':checked')) {

		if (dataPersonaN.length <= 0) {

			var mensaje = 'Falta agregar persona que realizó el mantenimiento.';
			frmDatosObigatorios(mensaje);

			return false;
		}

	}

	if ($('input[id=chk_PsnalExterno]').is(':checked')) {

		var cmbTipoPersonal = $("#cmbTipoPersonal").val();

		if (cmbTipoPersonal == 0) {

			var mensaje = 'Seleccione un tipo de personal externo.';
			frmDatosObigatorios(mensaje);

			return false;

		} else {

			if (cmbTipoPersonal == 1) {

				if (dataPersonaN.length <= 0) {

					var mensaje = 'Agregar persona que realizó el mantenimiento.';
					frmDatosObigatorios(mensaje);

					return false;
				}

			} else if (cmbTipoPersonal == 2) {

				var txtIdPersonaJuridica = $("#txtIdPersonaJuridica").val();
				
				var txtRazonSocial = $("#txtRazonSocial").val();
				
				var txtDireccion = $("#txtDireccion").val();
				
				var txtEmail = $("#txtEmail").val();
				
				var cmbDepartamento = $("#cmbDepartamento").val();
				
				var cmbProvincia = $("#cmbProvincia").val();
				
				var cmbDistrito = $("#cmbDistrito").val();

				if (txtIdPersonaJuridica.length <= 0) {
					
					var mensaje = 'Ingrese RUC.';
					frmDatosObigatorios(mensaje);

					return false;
				}
				
				if (txtRazonSocial.length <= 0) {
					
					var mensaje = 'Ingresar Razón Social.';
					frmDatosObigatorios(mensaje);

					return false;
				}
				
				if (txtDireccion.length <= 0) {

					var mensaje = 'Ingresar Dirección.';
					frmDatosObigatorios(mensaje);

					return false;
				}
				
				if (txtEmail.length <= 0) {

					var mensaje = 'Ingresar Correo Electrónico .';
					frmDatosObigatorios(mensaje);

					return false;
				}
				
				if (cmbDepartamento.length <= 0) {

					var mensaje = 'Seleccionar Departamento .';
					frmDatosObigatorios(mensaje);

					return false;
				}
				
				if (cmbProvincia.length <= 0) {

					var mensaje = 'Seleccionar Provincia.';
					frmDatosObigatorios(mensaje);

					return false;
				}
				
				if (cmbDistrito.length <= 0) {

					var mensaje = 'Seleccionar Distrito.';
					frmDatosObigatorios(mensaje);

					return false;
				}


				if (dataPersonaN.length <= 0) {

					var mensaje = 'Agregar persona que realizó el mantenimiento.';
					frmDatosObigatorios(mensaje);

					return false;
				}
			}
		}
	}

	if (dataDocumentA.length <= 0) {

		var mensaje = 'Falta agregar documento.';
		frmDatosObigatorios(mensaje);

		return false;
	}
	
	if (esTomarAccion==2) {
		var txtDetalle=$("#txtDetalle").val();
		if(txtDetalle.length <= 0){
			var mensaje= "Falta detalle del trabajo realizado/observaciones/evidencias."
			frmDatosObigatorios(mensaje);
			
			return false;
		}
	}

	if (estadoRegistro == "EN_REGISTRO") {

		frmConfirmacion(estadoRes, idResultadoRevision,
				mensaje);

	} else if (estadoRegistro == "NUEVO_REGISTRO") {

		frmConfirmacion(estadoRes, idResultadoRevision,
				mensaje);
	}

}

function camposQueFaltanRegistrar() {

	var fechaInicio = "";
	var fechaFin = "";
	var horaInicio = "";
	var horaFin = "";
	var tipoPersonal = "";
	var personaNatural = "";
	var tipoPersonalExterno = "";
	var personaJuridica = "";
	var razonSocial="";
	var direccion ="";
	var email="";
	var departamento="";
	var provincia="";
	var distrito="";
	var documento = "";
	var valor_encontrado_obligatorio = 0;
	var valor_encontrado_opcional = 0;
	
	
	var txtFechaInicio = $("#txtFechaInicio").val();

	if (txtFechaInicio.length <= 0) {

		fechaInicio = '<span style="padding-left: 20px;">Seleccionar una Fecha de Inicio.</span><br>';
		valor_encontrado_opcional = 1;
	}

	var txtFechaFin = $("#txtFechaFin").val();

	if (txtFechaFin.length <= 0) {

		fechaFin = '<span style="padding-left: 20px;">Seleccionar una Fecha de Fin.</span><br>';
		valor_encontrado_opcional = 1;
	}

	var txtHoraFinH = $("#txtHoraFinH").val();

	if (txtHoraFinH.length <= 0) {

		horaFin = '<span style="padding-left: 20px;">Ingresar una Hora de Fin.</span><br>';
		valor_encontrado_opcional = 1;
	}

	var txtHoraInicioH = $("#txtHoraInicioH").val();

	if (txtHoraInicioH.length <= 0) {

		horaInicio = '<span style="padding-left: 20px;">Ingresar una Hora de Inicio.</span><br>';
		valor_encontrado_opcional = 1;
	}

	if ($('input[name=Personal]').is(':checked')) {

	} else {

		tipoPersonal = '<span style="padding-left: 20px;">Seleccionar un Tipo de Personal.</span><br>';
		valor_encontrado_opcional = 1;
	}

	if ($('input[id=chk_PsnalInterno]').is(':checked')) {

		if (dataPersonaN.length <= 0) {

			personaNatural = '<span style="padding-left: 20px;">Agregar Persona que Realizó el Mantenimiento.</span><br>';
			valor_encontrado_opcional = 1;
		}

	}

	if ($('input[id=chk_PsnalExterno]').is(':checked')) {

		var cmbTipoPersonal = $("#cmbTipoPersonal").val();

		if (cmbTipoPersonal == 0) {

			tipoPersonalExterno = '<span style="padding-left: 20px;">Seleccionar un Tipo de Personal Externo.</span><br>';
			valor_encontrado_opcional = 1;
		
		} else {

			if (cmbTipoPersonal == 1) {

				if (dataPersonaN.length <= 0) {

					personaNatural = '<span style="padding-left: 20px;">Agregar Persona que Realizó el Mantenimiento.</span><br>';
					valor_encontrado_opcional = 1;
				}

			} else if (cmbTipoPersonal == 2) {

				var txtIdPersonaJuridica = $("#txtIdPersonaJuridica").val();
				
				var txtRazonSocial = $("#txtRazonSocial").val();
				
				var txtDireccion = $("#txtDireccion").val();
				
				var txtEmail = $("#txtEmail").val();
				
				var cmbDepartamento = $("#cmbDepartamento").val();
				
				var cmbProvincia = $("#cmbProvincia").val();
				
				var cmbDistrito = $("#cmbDistrito").val();

				/*if (txtIdPersonaJuridica.length <= 0) {

					personaJuridica = '<span style="padding-left: 20px;">Ingresar RUC.</span><br>';
					encontrado1 = 2;
				}*/
				
				if (txtRazonSocial.length <= 0) {

					razonSocial = '<span style="padding-left: 20px;">Ingresar Razón Social.</span><br>';
					valor_encontrado_obligatorio = 2;
				}
				
				if (txtDireccion.length <= 0) {

					direccion = '<span style="padding-left: 20px;">Ingresar Dirección.</span><br>';
					valor_encontrado_obligatorio = 2;
				}
				
				if (txtEmail.length <= 0) {

					email = '<span style="padding-left: 20px;">Ingresar Correo Electrónico.</span><br>';
					valor_encontrado_obligatorio = 2;
				}
				
				if (cmbDepartamento.length <= 0) {

					departamento = '<span style="padding-left: 20px;">Seleccionar Departamento.</span><br>';
					valor_encontrado_obligatorio = 2;
				}
				
				if (cmbProvincia.length <= 0) {

					provincia = '<span style="padding-left: 20px;">Seleccionar Provincia.</span><br>';
					valor_encontrado_obligatorio = 2;
				}
				
				if (cmbDistrito.length <= 0) {

					distrito = '<span style="padding-left: 20px;">Seleccionar Distrito.</span><br>';
					valor_encontrado_obligatorio = 2;
				}


				if (dataPersonaN.length <= 0) {

					personaNatural = '<span style="padding-left: 20px;">Agregar Persona que Realizó el Mantenimiento.</span><br>';
					valor_encontrado_opcional = 1;
				}
			}
		}
	}
	
	if (esTomarAccion==2) {
		var txtDetalle=$("#txtDetalle").val();
		if(txtDetalle.length <= 0){
			detalle = '<span style="padding-left: 20px;">Detalle del Trabajo realizado/Observaciones/Evidencias.</span><br>';
			valor_encontrado_opcional = 1;
		}else{
			detalle="";
		}
	}else{
		detalle="";
	}

	if (dataDocumentA.length <= 0) {

		documento = '<span style="padding-left: 20px;">Agregar Documento.</span><br>';
		valor_encontrado_opcional = 1;
	}

	if(valor_encontrado_obligatorio == 2){
		
		var mensaje = "Campos Obligatorios:" + "<br><br>" + razonSocial 
					+ direccion + email + departamento + provincia + distrito;

			frmDatosObigatorios(mensaje);

			return false;
		
	}else{

		if (valor_encontrado_opcional == 1 && valor_encontrado_obligatorio !=  2) {
            
			var mensaje = "Campos que faltan completar:" + "<br><br>" + fechaInicio
					+ fechaFin + horaInicio + horaFin + tipoPersonal
					+ personaNatural + tipoPersonalExterno + razonSocial 
					+ direccion + email + departamento + provincia + distrito + detalle + documento;

			frmDatosXCompletar(mensaje);

			return false;

		} else {

			registrarResultadoRevision();
			//alert("Registro con Exito");
		}
		
	}

}

$('body').on(
		'click',
		'.EliminarRpersonal',
		function(e) {

			e.preventDefault();
			e.stopImmediatePropagation();

			var cadena = $(this).attr("id");
			var arrayCadena = cadena.split("%");
			var IdPersonaNatural = arrayCadena[0];
			var IdResultadoPersonaNatural = arrayCadena[1];
			var IdResultadoRevision = arrayCadena[2];

			frmEliminar(IdPersonaNatural, IdResultadoPersonaNatural,
					IdResultadoRevision);

		});

$('body').on('click','.EditarRpersonal',function() {

			$('#PersonalAutorizado').modal('show');

			estado = "EDITAR_PERSONA";

			var cadena = $(this).attr("id");
			var arrayCadena = cadena.split("%");

			var idPersonaNatural = arrayCadena[0];
			var apellidoPaterno = arrayCadena[1];
			var apellidoMaterno = arrayCadena[2];
			var tipoDocumento = arrayCadena[3];
			var numeroDoc = arrayCadena[4];
			var telefono = arrayCadena[5];
			var nombre = arrayCadena[6];
			var idTipoDoc = arrayCadena[7]

			abrirInspectorAutorizadoA(idPersonaNatural);
			editarPersonalAutorizado(estado, idPersonaNatural, apellidoPaterno,
					apellidoMaterno, tipoDocumento, numeroDoc, telefono,
					idTipoDoc, nombre);
			desbloquearInput();
		});

$('body').on('click', '.eliminarDoc', function(e) {

	e.preventDefault();
	e.stopImmediatePropagation();

	var cadena = $(this).attr("id");
	var arrayCadena = cadena.split("%");
	var IdResultadoRevision = arrayCadena[0];
	var IdResultadoDocumento = arrayCadena[1];

	frmEliminarDocumentoAdj(IdResultadoRevision, IdResultadoDocumento);
});

$("input[name=Personal]").change(function() {
	
	if ($('input:radio[name=Personal]:checked').val() == "0") {
		        
		if(dataIdRevPersNat.length > 0){
			dataIdRevPersNat.forEach( function(valor, indice, array) {
				//alert("En el índice " + indice + " hay este valor: " + valor);
				eliminarRevisionPersonal(valor);
			});
		}
        
        dataIdRevPersNat.length = 0;
		dataPersonaN.length = 0;
		arrayIdPersonaN.length = 0;

		listarPersonasLocal(0);

		$("#cmbTipoPersonal").hide();
		$("#empresaJ").hide();
		$("#personaN").show();

		$("#tipoPersonalAux").val("I");
		$("#flagPersonaAux").val("");
		
		$("#txtExisteIdPersonaJuridica").val("NO");
		$("#txtRuc").val("");
		$("#txtIdPersonaJuridica").val("");
		$("#txtRazonSocial").val("");
		$("#txtTelefono").val("");
		cargarDepartamento();
		$("#cmbDepartamento").val("0");
		$("#cmbProvincia").val("0");
		$("#cmbDistrito").val("0");
		$("#txtDireccion").val("");
		$("#txtEmail").val("");
		$("#txtIdDep").val("");
		$("#txtDis").val("");
		$("#txtPro").val("");
		$("#txtDirec").val("");

		$("#txtRazonSocial").attr('disabled', 'disabled');
		$("#txtTelefono").attr('disabled', 'disabled');
		$("#txtDireccion").attr('disabled', 'disabled');
		$("#txtEmail").attr('disabled', 'disabled');
		$("#cmbDepartamento").attr('disabled', 'disabled');
		$("#cmbProvincia").attr('disabled', 'disabled');
		$("#cmbDistrito").attr('disabled', 'disabled');
		
	}

	if ($('input:radio[name=Personal]:checked').val() == "1") {
        
		if(dataIdRevPersNat.length > 0){
			dataIdRevPersNat.forEach( function(valor, indice, array) {
				//alert("En el índice " + indice + " hay este valor: " + valor);
				eliminarRevisionPersonal(valor);
			});
		}
        
        dataIdRevPersNat.length = 0;
		dataPersonaN.length = 0;
		arrayIdPersonaN.length = 0;
		
		$("#cmbTipoPersonal").val(0);
		$("#cmbTipoPersonal").show();
		$("#personaN").hide();

		$("#tipoPersonalAux").val("E");
		$("#flagPersonaAux").val("");
		
	}
});

$("#cmbTipoPersonal").change(function() {
	
	if ($("#cmbTipoPersonal").val() == "0") {
		
		if(dataIdRevPersNat.length > 0){
			dataIdRevPersNat.forEach( function(valor, indice, array) {
				//alert("En el índice " + indice + " hay este valor: " + valor);
				eliminarRevisionPersonal(valor);
			});
		}
        
        dataIdRevPersNat.length = 0;
		dataPersonaN.length = 0;
		arrayIdPersonaN.length = 0;
		
		listarPersonasLocal(0);
		
		$("#txtExisteIdPersonaJuridica").val("NO");
		$("#txtRuc").val("");
		$("#txtIdPersonaJuridica").val("");
		$("#txtRazonSocial").val("");
		$("#txtTelefono").val("");
		cargarDepartamento();
		$("#cmbDepartamento").val("0");
		$("#cmbProvincia").val("0");
		$("#cmbDistrito").val("0");
		$("#txtDireccion").val("");
		$("#txtEmail").val("");
		$("#txtIdDep").val("");
		$("#txtIdDis").val("");
		$("#txtIdPro").val("");
		$("#txtDirec").val("");
		
		$("#txtRazonSocial").attr('disabled', 'disabled');
		$("#txtTelefono").attr('disabled', 'disabled');
		$("#txtDireccion").attr('disabled', 'disabled');
		$("#txtEmail").attr('disabled', 'disabled');
		$("#cmbDepartamento").attr('disabled', 'disabled');
		$("#cmbProvincia").attr('disabled', 'disabled');
		$("#cmbDistrito").attr('disabled', 'disabled');
		
		$("#personaN").hide();
		$("#empresaJ").hide();
		$("#flagPersonaAux").val("");
	}

	if ($("#cmbTipoPersonal").val() == "1") {
		
		if(dataIdRevPersNat.length > 0){
			dataIdRevPersNat.forEach( function(valor, indice, array) {
				//alert("En el índice " + indice + " hay este valor: " + valor);
				eliminarRevisionPersonal(valor);
			});
		}
        
        dataIdRevPersNat.length = 0;
		dataPersonaN.length = 0;
		arrayIdPersonaN.length = 0;
		
		$("#personaN").show();
		$("#empresaJ").hide();

		$("#flagPersonaAux").val("N");

		$("#txtExisteIdPersonaJuridica").val("NO");
		$("#txtRuc").val("");
		$("#txtIdPersonaJuridica").val("");
		$("#txtTelefono").val("");
		$("#txtRazonSocial").val("");
		cargarDepartamento();
		$("#cmbDepartamento").val("0");
		$("#cmbProvincia").val("0");
		$("#cmbDistrito").val("0");
		$("#txtDireccion").val("");
		$("#txtEmail").val("");
		$("#txtIdDep").val("");
		$("#txtDis").val("");
		$("#txtPro").val("");
		$("#txtDirec").val("");
		
		$("#txtRazonSocial").attr('disabled', 'disabled');
		$("#txtTelefono").attr('disabled', 'disabled');
		$("#txtDireccion").attr('disabled', 'disabled');
		$("#txtEmail").attr('disabled', 'disabled');
		$("#cmbDepartamento").attr('disabled', 'disabled');
		$("#cmbProvincia").attr('disabled', 'disabled');
		$("#cmbDistrito").attr('disabled', 'disabled');

		
		listarPersonasLocal(0);
		

	}
	if ($("#cmbTipoPersonal").val() == "2") {
		
		if(dataIdRevPersNat.length > 0){
			dataIdRevPersNat.forEach( function(valor, indice, array) {
				//alert("En el índice " + indice + " hay este valor: " + valor);
				eliminarRevisionPersonal(valor);
			});
		}
        
        dataIdRevPersNat.length = 0;
		dataPersonaN.length = 0;
		arrayIdPersonaN.length = 0;
		
		$("#personaN").show();
		$("#empresaJ").show();
		listarPersonasLocal(0);

		$("#flagPersonaAux").val("J");
        
		$("#txtExisteIdPersonaJuridica").val("NO");
		$("#txtRuc").val("");
		$("#txtIdPersonaJuridica").val("");
		$("#txtRazonSocial").val("");
		$("#txtTelefono").val("");
		cargarDepartamento();
		$("#cmbDepartamento").val("0");
		$("#cmbProvincia").val("0");
		$("#cmbDistrito").val("0");
		$("#txtDireccion").val("");
		$("#txtEmail").val("");
		$("#txtIdDep").val("");
		$("#txtDis").val("");
		$("#txtPro").val("");
		$("#txtDirec").val("");
		
		$("#txtRazonSocial").attr('disabled', 'disabled');
		$("#txtTelefono").attr('disabled', 'disabled');
		$("#txtDireccion").attr('disabled', 'disabled');
		$("#txtEmail").attr('disabled', 'disabled');
		$("#cmbDepartamento").attr('disabled', 'disabled');
		$("#cmbProvincia").attr('disabled', 'disabled');
		$("#cmbDistrito").attr('disabled', 'disabled');


	}
});

function cargarDatosRuc() {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/cargarDatos",
		type : 'post',
		async : false,
		data : {
			ruc : $('#txtRuc').val()
		},
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();

			if (data.tamanio == 0) {
				consultarSUNAT($('#txtRuc').val());
				return false;
			} else {
				$.each(data.filas, function(index, value) {
					
					$("#btnValidarRUC").button("reset");

					$("#txtExisteIdPersonaJuridica").val("SI");
										
					$("#txtIdPersonaJuridica").val(value.idPersonaJuridica);
					$("#txtRuc").val(value.ruc);
					$("#txtRazonSocial").val(value.razonSocial);
					$("#txtTelefono").val(value.telefono);
					$("#txtDireccion").val(value.direccion);
					$("#txtEmail").val(value.email);
					$("#txtIdDep").val(value.departamento);
					$("#txtIdDis").val(value.provincia);
					$("#txtIdPro").val(value.distrito);
					cargarDepartamento();
					$('#cmbDepartamento option[value="' + value.departamento + '"]').attr("selected", true);
					cargarProvincia();
					$('#cmbProvincia option[value="' + value.provincia + '"]').attr("selected", true);
					cargarDistrito();
					$('#cmbDistrito option[value="' + value.distrito + '"]').attr("selected", true);
					$("#txtTelefono").attr('disabled', false);
					$("#txtRazonSocial").attr('disabled', 'disabled');
					$("#txtDireccion").attr('disabled', 'disabled');
					$("#txtEmail").attr('disabled', false);
					$("#cmbDepartamento").attr('disabled', 'disabled');
					$("#cmbProvincia").attr('disabled', 'disabled');
					$("#cmbDistrito").attr('disabled', 'disabled');
				});
			}
		},
		error : errorAjax
	});
}

function consultarSUNAT(ruc) {

	//alert("Entro a consultar SUNAT");
	
	$.ajax({
			url : baseURL + "pages/InspMantLimp/consultarSUNAT",
			type : 'post',
			async : false,
			data : {
				ruc : ruc
			},
			beforeSend : muestraLoading,
			success : function(data) {

				ocultaLoading();
				
				//alert("data.resultado : "+ data.resultado);
				//alert("data.filas : "+ data.resultado);

				if (data.resultado == '1') {
					
					//alert("NO FUNCIONA - ERROR");
					
					$("#btnValidarRUC").button("reset");

					$("#txtExisteIdPersonaJuridica").val("NO");

					var mensaje = 'Nro de Documento no encontrado, puede registrarlo.';
					frmDatosObigatorios(mensaje);

					$("#txtIdPersonaJuridica").val("");
					$("#txtRazonSocial").val("");
					$("#txtTelefono").val("");
					$("#txtIdPersonaJuridica").val("");
					$("#txtRazonSocial").val("");
					$("#txtTelefono").val("");
					cargarDepartamento();
					$("#cmbDepartamento").val("0");
					$("#cmbProvincia").val("0");
					$("#cmbDistrito").val("0");
					$("#txtDireccion").val("");
					$("#txtEmail").val("");
					
					$("#txtIdDep").val("");
					$("#txtDis").val("");
					$("#txtPro").val("");
					$("#txtDirec").val("");

					$("#txtRazonSocial").attr('disabled', false);
					$("#txtTelefono").attr('disabled', false);
					$("#txtDireccion").attr('disabled', false);
					$("#txtEmail").attr('disabled', false);
					$("#cmbDepartamento").attr('disabled', false);
					$("#cmbProvincia").attr('disabled', false);
					$("#cmbDistrito").attr('disabled', false);

					return false;

				} else {
												
						if (data.filas == 'REGISTRO NO ENCONTRADO') {
							
							    //alert("FUNCIONA - NO ENCONTRO DOCUMENTO");
							
							    $("#btnValidarRUC").button("reset");

								$("#txtExisteIdPersonaJuridica").val("NO");

								var mensaje = 'Documento no encontrado, puede registrarlo.';
								frmDatosObigatorios(mensaje);

								$("#txtIdPersonaJuridica").val("");
								$("#txtRazonSocial").val("");
								$("#txtTelefono").val("");
								cargarDepartamento();
								$("#cmbDepartamento").val("0");
								$("#cmbProvincia").val("0");
								$("#cmbDistrito").val("0");
								$("#txtDireccion").val("");
								$("#txtEmail").val("");

								$("#txtIdDep").val("");
								$("#txtIdDis").val("");
								$("#txtIdPro").val("");
								$("#txtDirec").val("");

								$("#txtRazonSocial").attr('disabled', false);
								$("#txtTelefono").attr('disabled', false);
								$("#txtDireccion").attr('disabled', false);
								$("#txtEmail").attr('disabled', false);
								$("#cmbDepartamento").attr('disabled', false);
								$("#cmbProvincia").attr('disabled', false);
								$("#cmbDistrito").attr('disabled', false);

								return false;

							} else {
								
								$.each(data.filas,function(index, value) {
									
									$("#btnValidarRUC").button("reset");

									$("#txtExisteIdPersonaJuridica").val("NO");
									
									$("#txtIdPersonaJuridica").val("");
									$("#txtRazonSocial").val("");
									$("#txtTelefono").val("");
									$("#cmbDepartamento").val("0");
									$("#cmbProvincia").val("0");
									$("#cmbDistrito").val("0");
									$("#txtDireccion").val("");
									$("#txtEmail").val("");

									$("#txtIdDep").val("");
									$("#txtIdDis").val("");
									$("#txtIdPro").val("");
									$("#txtDirec").val("");


									var provincia = value.idProvincia;
									var ubigeoPro = provincia.substr(2, 2);

									var distrito = value.idDistrito;
									var ubigeoDis = distrito.substr(4, 2);

									
									/*$("#txtRazonSocial").val(value.razonSocial);
									$("#txtDirec").val(value.direccion);*/
									$("#txtIdDep").val(value.idDepartamento);
									$("#txtIdDis").val(ubigeoDis);
									$("#txtIdPro").val(ubigeoPro);
									
									$("#txtRuc").val(value.ruc);
									$("#txtRazonSocial").val(value.razonSocial);
									$("#txtTelefono").val('-----');
									$("#txtDireccion").val(value.direccion);
									$("#txtEmail").val('-----');
									cargarDepartamento();
									$('#cmbDepartamento option[value="' + value.idDepartamento + '"]').attr("selected", true);
									cargarProvincia();
									$('#cmbProvincia option[value="' + ubigeoPro + '"]').attr("selected", true);
									cargarDistrito();
									$('#cmbDistrito option[value="' + ubigeoDis + '"]').attr("selected", true);
									
									$("#txtRazonSocial").attr('disabled', 'disabled');
									$("#txtTelefono").attr('disabled', false);
									$("#txtDireccion").attr('disabled', 'disabled');
									$("#txtEmail").attr('disabled', false);
									$("#cmbDepartamento").attr('disabled', 'disabled');
									$("#cmbProvincia").attr('disabled', 'disabled');
									$("#cmbDistrito").attr('disabled', 'disabled');

									
								});

							}
					
												
				}
			},
			error : errorAjax
		});
}

function guardarRUC(btn) {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/guardarRUC",
		type : 'post',
		async : false,
		data : {
		      ruc : $("#txtRuc").val(),
	  razonSocial : $("#txtRazonSocial").val(),
		 telefono : $("#txtTelefono").val(),
			idDep : $("#cmbDepartamento").val(),
			idDis : $("#cmbDistrito").val(),
			idPro : $("#cmbProvincia").val(),
			direc : $("#txtDireccion").val(),
			email : $("#txtEmail").val(),

		},
		beforeSend : muestraLoading,
		success : function(data) {

			ocultaLoading();
			
			if(data.resultado == 0){
				
				//alert(data.idPersonaJuridica)
				
				$("#txtExisteIdPersonaJuridica").val("SI");

				$("#txtIdPersonaJuridica").val(data.idPersonaJuridica);
				
				//camposQueFaltanRegistrar();
				horaFinActual(btn);
			}
		

		},
		error : errorAjax
	});

}

function editarRUC(btn) {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/editarRUC",
		type : 'post',
		async : false,
		data : {
			idPersonaJuridica : $("#txtIdPersonaJuridica").val(),
			ruc : $("#txtRuc").val(),
			razonSocial : $("#txtRazonSocial").val(),
			telefono : $("#txtTelefono").val(),
			idDep : $("#txtIdDep").val(),
			idDis : $("#txtIdDis").val(),
			idPro : $("#txtIdPro").val(),
			direc : $("#txtDireccion").val(),
			email : $("#txtEmail").val(),

		},
		beforeSend : muestraLoading,
		success : function(data) {

			ocultaLoading();

			if(data.resultado == 0){
								
				$("#txtExisteIdPersonaJuridica").val("SI");

				$("#txtIdPersonaJuridica").val(data.idPersonaJuridica);
				
				horaFinActual(btn);
			}
			
		},
		error : errorAjax
	});

}


function listarResultadoRevision(idResultadoRevision, fechaInicio, fechaFin) {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/ConsultarResultadoRevision",
		type : 'post',
		async : false,
		data : {
			idResultadoRevision : idResultadoRevision
		},
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();

			$.each(data.filas, function(index, value) {

				if (value.tipoPersonal == 'I') {

					llenarArrayTbPersonaNatural(idResultadoRevision);

					$("#tipoPersonalAux").val(value.tipoPersonal);
					$("#chk_PsnalExterno").removeAttr('checked');
					$("#chk_PsnalInterno").attr('checked', 'checked');
					$("#personaN").show();
					$("empresaJ").hide();

				} else if (value.tipoPersonal == 'E') {
					$("#tipoPersonalAux").val(value.tipoPersonal);
					$("#chk_PsnalInterno").removeAttr('checked');
					$("#chk_PsnalExterno").attr('checked', 'checked');
				}

				if (value.flagPersona == "J") {

					var vOption = "2";
					llenarArrayTbPersonaNatural(idResultadoRevision);
					var IdPJ = value.idPersonaJuridica;
					if (IdPJ !== null) {
						$("#flagPersonaAux").val(value.flagPersona);
						listarPersonaJuridica(value.idPersonaJuridica);
					}

					$('#cmbTipoPersonal option[value="' + vOption + '"]').attr(
							"selected", true);

					$("#personaN").show();
					$("#empresaJ").show();
					$('#cmbTipoPersonal').show();

				} else if (value.flagPersona == "N") {

					var vOption = "1";
					var IdPJ = value.idPersonaJuridica;
					llenarArrayTbPersonaNatural(idResultadoRevision);

					if (IdPJ !== null) {

						listarPersonaJuridica(value.idPersonaJuridica);
					}

					$('#cmbTipoPersonal option[value="' + vOption + '"]').attr(
							"selected", true);

					$("#personaN").show();
					$("#empresaJ").hide();
					$('#cmbTipoPersonal').show();

				}

				$("#txtFechaInicio").val(fechaInicio);
				$("#txtFechaFin").val(fechaFin);
				$("#txtHoraInicioH").val(value.horaInicio);
				$("#txtHoraFinH").val(value.horaFin);
				$("#txtDetalle").val(value.observacion);

			});

		},
		error : errorAjax
	});

}

function listarPersonaJuridica(idpersonaJuridica) {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/cargarDatos",
		type : 'post',
		async : false,
		data : {
			idPersonaJuridica : idpersonaJuridica
		},
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();

			$.each(data.filas, function(index, value) {

				//$("#txtRuc").val(value.ruc);
				//$("#txtRazonSocial").val(value.razonSocial);
				//$("#txtTelefono").val(value.telefono);
				$("#txtRuc").val(value.ruc);
				$("#txtIdPersonaJuridica").val(value.idPersonaJuridica);
				$("#txtRazonSocial").val(value.razonSocial);
				$("#txtTelefono").val(value.telefono);
				$("#txtDireccion").val(value.direccion);
				$("#txtEmail").val(value.email);
				cargarDepartamento();
				$('#cmbDepartamento option[value="' + value.departamento + '"]').attr("selected", true);
				cargarProvincia();
				$('#cmbProvincia option[value="' + value.provincia + '"]').attr("selected", true);
				cargarDistrito();
				$('#cmbDistrito option[value="' + value.distrito + '"]').attr("selected", true);

			});

		},
		error : errorAjax
	});

}

function bloquearDesbloquearCamposResultadoRevision(Rpt) {

	if (Rpt == 'HABILITAR') {
        //alert('HABILITAR');
		$(".estadoResultado").css({
			pointerEvents : "null"
		});
		$("#txtFechaInicio").attr('disabled', false);
		$("#txtFechaFin").attr('disabled', false);
		$("#txtHoraInicioH").attr('disabled', false);
		$("#txtHoraFinH").attr('disabled', false);
		$("#btnNuevaPers").attr('disabled', false);
		$("#btnAgregarDoc").attr('disabled', false);
		$("#btnGuardarRegistro").attr('disabled', false);
		$("#btnFinalizarRegistro").attr('disabled', false);
		$("input[type=radio]").attr('disabled', false);
		$("#txtDetalle").attr('disabled', false);
		$("#uploadfile").attr('disabled', false);
		$(".eliminarDoc").css({
			pointerEvents : "null"
		});
		$('.EditarRpersonal').css({
			pointerEvents : "null"
		});
		$('.EliminarRpersonal').css({
			pointerEvents : "null"
		});

	} else if (Rpt == 'DESHABILITAR') {

		$(".estadoResultado").css({
			pointerEvents : "none"
		});
		$("#cmbTipoPersonal").css({
			pointerEvents : "none"
		});
		$("#txtFechaInicio").attr('disabled', 'disabled');
		$("#txtFechaFin").attr('disabled', 'disabled');
		$("#txtHoraInicioH").attr('disabled', 'disabled');
		$("#txtHoraFinH").attr('disabled', 'disabled');
		$("#btnNuevaPers").attr('disabled', 'disabled');
		$("#btnAgregarDoc").attr('disabled', 'disabled');
		$("#btnGuardarRegistro").attr('disabled', 'disabled');
		$("#btnFinalizarRegistro").attr('disabled', 'disabled');
		$("input[type=radio]").attr('disabled', 'disabled');
		$("#txtDetalle").attr('disabled', 'disabled');
		$("#uploadfile").attr('disabled', 'disabled');
		$("#txtRuc").attr('disabled', 'disabled');
		$("#txtTelefono").attr('disabled', 'disabled');
		$("#txtRazonSocial").attr('disabled', 'disabled');
		$("#btnValidarRUC").attr('disabled', 'disabled');
		$(".eliminarDoc").css({
			pointerEvents : "none"
		});
		$('.EditarRpersonal').css({
			pointerEvents : "none"
		});
		$('.EliminarRpersonal').css({
			pointerEvents : "none"
		});

	}
}
function continuarRegistroResultadoRevision(estado, idResultadoRevision) {
	$("#estadoRegistro").val(estado);
	$("#idResultadoRevision").val(idResultadoRevision);
}

function informacionResultadoRevision(idProgramacion, numeroProgramacion,
		unidadAlmacenamiento, tipoRevision, idCompartimiento,
		idUnidadSupervisada, idResultadoRevision, fechaInicio, fechaFin,
		fechaProgramacion, resultadoRevision, fechaCreacion, estado,
		idPersonaJuridica, flagPersona) {

	titulo2Compartimiento = unidadAlmacenamiento;
	var cadena = numeroProgramacion.split("-");
	var V1 = cadena[0];
	var v2 = cadena[2];
	var v3 = cadena[3];
	var revision = "";
	
	var fechaActual = new Date();
	
	var fechaA = formatoFechas(fechaActual).split("-");
	var diaA  =  fechaA[0];
	var mesA  =  fechaA[1];
	var anioA =  fechaA[2];

	var valor = fechaCreacion.split("/");
	var dia  =  valor[0];
	var mes  =  valor[1];
	var anio =  valor[2];

	var valorF = fechaProgramacion.split("/");
	var diaF  =  valorF[0];
	var mesF  =  valorF[1];
	var anioF =  valorF[2];
   
   //   FECHA REGISTRO       FECHA ACTUAL      FECHA SOLICITUD
	
   $( "#txtFechaInicio" ).datepicker( "option", "minDate", dia + '/' + mes + '/' + anio ); 
   $( "#txtFechaInicio" ).datepicker( "option", "maxDate", diaA + '/' + mesA + '/' + anioA ); 
   $( "#txtFechaFin" ).datepicker( "option", "minDate", dia + '/' + mes + '/' + anio ); 
   $( "#txtFechaFin" ).datepicker( "option", "maxDate", diaA + '/' + mesA + '/' + anioA );


	if (V1 == 'INS') {

		revision = 'INSPECCIÓN';

	} else if (V1 == 'MAN') {

		revision = 'MANTENIMIENTO';

	} else if (V1 == 'LIM') {

		revision = 'LIMPIEZA';
	}

	var tRevision = tipoRevision;
	var tex = '';

	if (tRevision == 'I') {
		tex = 'Inspección';

	} else if (tRevision == 'M') {
		tex = 'Mantenimiento';

	} else if (tRevision == 'L') {
		tex = 'Limpieza';
	}

	if (idPersonaJuridica == 'null') {

		var idPersonaJuridicaRV = "";
		$("#txtExisteIdPersonaJuridica").val("NO");

	} else {

		var idPersonaJuridicaRV = idPersonaJuridica;
		$("#txtExisteIdPersonaJuridica").val("SI");

	}

	if (flagPersona == 'null') {

		var flagPersonaRV = "";
	} else {

		var flagPersonaRV = flagPersona;
	}

	$("#idProgramacionRevision").val(idProgramacion);
	$("#numeroProgramacionRevision").val(numeroProgramacion);
	$("#titulo1").text(
			"Datos de" + " " + revision + " " + "N°" + " " + v2 + "-" + v3);
	$("#titulo2").text(unidadAlmacenamiento);
	$("#titulo3").text(tex);
	$("#idCompartimientoRevision").val(idCompartimiento);
	$("#idUnidSupervisadaRevision").val(idUnidadSupervisada);
	$("#fechaProgramacion").val(fechaProgramacion);
	$("#txtIdPersonaJuridica").val(idPersonaJuridicaRV);
	$("#flagPersonaAux").val(flagPersonaRV);
	$("#fechaCreacion").val(fechaCreacion);

	var estadoRegistro = estado;
	$("#estadoRegistro").val(estado);

	if (estadoRegistro == "EN_REGISTRO") {
		listarCompartimientos(0, idCompartimiento, resultadoRevision, estado);
		listarResultadoRevision(idResultadoRevision, fechaInicio, fechaFin);
		llenarArrayTbDocumentos(idResultadoRevision);
		//Campos editables al seguir el registro.
		$("#txtTelefono").attr('disabled', false);
		$("#txtEmail").attr('disabled', false);
		

	} else {

		listarCompartimientos(0, idCompartimiento, resultadoRevision, estado);
		listarResultadoRevision(idResultadoRevision, fechaInicio, fechaFin);
		llenarArrayTbDocumentos(idResultadoRevision);
		
	}

}

function formatoFechas(StringFecha){

    var dateVar = StringFecha;
    var d=new Date(dateVar);
            
    if(dateVar != null){
            
        if(d.getDate() < 10){
            var dia = '0' + d.getDate();
        }else{
            var dia = d.getDate();
        }
                
        if((d.getMonth()+1) < 10){
            var mes = '0' + (d.getMonth() + 1);
        }else{
            var mes = d.getMonth() + 1;
        }
                
        var fecha = dia + '-' + mes + '-' + d.getFullYear();
               
    }else{
               
        var fecha = ''
    }
    return fecha;  
}


function informacionProgramacion(idProgramacion, numeroProgramacion,
		unidadAlmacenamiento, tipoRevision, idCompartimiento,
		idUnidadSupervisada, fechaProgramacion, estado, fechaCreacion) {

	var fechaActual = new Date();
	
	var cadena = numeroProgramacion.split("-");
	var V1 = cadena[0];
	var v2 = cadena[2];
	var v3 = cadena[3];
	
	var revision = "";
	
    var fechaA = formatoFechas(fechaActual).split("-");
    var diaA  =  fechaA[0];
    var mesA  =  fechaA[1];
    var anioA =  fechaA[2];

    var valor = fechaCreacion.split("/");
    var dia  =  valor[0];
    var mes  =  valor[1];
    var anio =  valor[2];

    var valorF = fechaProgramacion.split("/");
    var diaF  =  valorF[0];
    var mesF  =  valorF[1];
    var anioF =  valorF[2];
   
   //   FECHA REGISTRO       FECHA ACTUAL      FECHA PROGRAMACION
    
   $( "#txtFechaInicio" ).datepicker( "option", "minDate", dia + '/' + mes + '/' + anio ); 
   $( "#txtFechaInicio" ).datepicker( "option", "maxDate", diaA + '/' + mesA + '/' + anioA ); 
   $( "#txtFechaInicio" ).val(diaA + '/' + mesA + '/' + anioA);
   $( "#txtFechaFin" ).datepicker( "option", "minDate", dia + '/' + mes + '/' + anio ); 
   $( "#txtFechaFin" ).datepicker( "option", "maxDate", diaA + '/' + mesA + '/' + anioA );
	
	

	if (V1 == 'INS') {

		revision = 'INSPECCIÓN';

	} else if (V1 == 'MAN') {

		revision = 'MANTENIMIENTO';

	} else if (V1 == 'LIM') {

		revision = 'LIMPIEZA';
	}

	var tRevision = tipoRevision;
	var tex = '';

	if (tRevision == 'I') {
		tex = 'Inspección';

	} else if (tRevision == 'M') {
		tex = 'Mantenimiento';

	} else if (tRevision == 'L') {
		tex = 'Limpieza';
	}

	if (tRevision == 'I') {
		tex1 = 'la Inspección';

	} else if (tRevision == 'M') {
		tex1 = 'el Mantenimiento';

	} else if (tRevision == 'L') {
		tex1 = 'la Limpieza';
	}
	
	$("#estadoRegistro").val(estado);
	$("#idProgramacionRevision").val(idProgramacion);
	$("#numeroProgramacionRevision").val(numeroProgramacion);
	$("#titulo1").text(
			"Datos de" + " " + revision + " " + "N°" + " " + v2 + "-" + v3);
	$("#titulo2").text(unidadAlmacenamiento);
	$("#titulo3").text(tex);
	$("#titulo4").text("Seleccione el tipo de personal que realizó " + tex1);
	$("#idCompartimientoRevision").val(idCompartimiento);
	$("#idUnidSupervisadaRevision").val(idUnidadSupervisada);
	$("#fechaProgramacion").val(fechaProgramacion);
	$("#txtFechaInicio").val($("#fechaActual").val());
	$("#fechaCreacion").val(fechaCreacion);

	cargarDepartamento();

	listarCompartimientos(0, idCompartimiento, "", estado);

}

function compararFechas(fechaInicio, fechafin) {

	if (fechaInicio > fechafin)
		return false
	if (fechaInicio === fechafin)
		return false

	return true;
}

function actualizaEstadoProgramacion(estadoRes) {

	idProgramacionAux = $("#idProgramacionRevision").val();
	var fechaProgramacion;

	if ($("#txtFechaFin").val() == "" || $("#txtFechaFin").val() == undefined) {
		fechaProgramacion = new Date(0);

	} else {

		var fProgramacion = $("#txtFechaFin").val();
		var cadena = fProgramacion.split("/");
		var d = cadena[0];
		var m = cadena[1];
		var a = cadena[2];

		fechaProgramacion = m + "/" + d + "/" + a;
	}
	var fInicio = $("#fechaActual").val();
	var cadena = fInicio.split("/");
	var d = cadena[0];
	var m = cadena[1];
	var a = cadena[2];

	var fechaInicio = m + "/" + d + "/" + a;

	$
			.ajax({
				url : baseURL + "pages/InspMantLimp/reprogramarCancelar",
				type : 'post',
				async : false,
				data : {

					idProgramacion : idProgramacionAux,
					estado : estadoRes,
					fecha : fechaProgramacion,
				},
				beforeSend : muestraLoading,
				success : function(data) {
					ocultaLoading();

					if (data.resultado == "0") {
						var idUnidadSupervisada = $(
								"#idUnidSupervisadaRevision").val();
						listarTanqueCL(0, idUnidadSupervisada);

						$
								.ajax({
									url : baseURL
											+ "pages/InspMantLimp/RegistrarTrazProgramacion",
									type : 'post',
									async : false,
									data : {

										idProgramacion : idProgramacionAux,
										estado : estadoRes,
										fechaUltimoEstado : fechaInicio,
										motivo : "",
										observacion : "",
									},
									beforeSend : muestraLoading,
									success : function(data) {
										ocultaLoading();
										if (data.resultado == "0") {

										}
									},
									error : errorAjax
								});

					}
				},
				error : errorAjax
			});
}

function registrarDoc() {

	var form = $('#fileUploadForm')[0];
	var data = new FormData(form);

	var clase = "'" + "fa fa-spinner fa-spin" + "'";
	var button = '<div id="button_2">'
			+ ' <button type="button" id="btnAgregarDoc" title="Agregar" '
			+ ' class="btn btn-primary btn-block" '
			+ ' data-loading-text="<i class='
			+ clase
			+ ' ></i> Agregando"'
			+ ' disabled="disabled"  value="" style="height: 30px;">Agregar</button></div>';

	$.ajax({
		url : baseURL + "pages/InspMantLimp/registrar",
		enctype : 'multipart/form-data',
		type : 'post',
		processData : false,
		contentType : false,
		cache : false,
		data : data,

		success : function(data) {

			if (data.resultado == "0") {
				$("#btnAgregarDoc").button("reset");

				var input = $('#uploadfile');
				input.replaceWith(input.val('').clone(true));
				$('#nombreArchivoRR').text("")

				$("#button_2").remove();
				$("#button_1").append(button);
				// $("#btnAgregarDoc").attr('disabled','disabled');

				var idDocumentoAux = data.idDocumento;
				var nombreDocumento = data.nombreDocumento;
				var archivoAdjunto = data.archivoAdjunto;

				var objeto = {};

				objeto['idResultadoDocumento'] = idDocumentoAux;
				objeto['nombreDocumento'] = nombreDocumento;
				objeto['archivoAdjunto'] = archivoAdjunto;

				dataDocumentA.push(objeto);
				arrayIdDocumentA.push(idDocumentoAux);
				listarDocumentosLocal(0);

			} else {

			}
		},
		error : errorAjax
	});
}

function registrarResultadoRev(estadoRes, idResultadoRevision) {

	idProgramacionAux = $("#idProgramacionRevision").val();
	resultadoRevisionAux = $(".estadoResultado").val();
	idPersonaJuridicaAux = $("#txtIdPersonaJuridica").val();
	var fechaFin;
	var fechaInicio;

	if ($("#txtFechaFin").val() == "" || $("#txtFechaFin").val() == undefined) {
		fechaFin = new Date(0);

	} else {

		var fecFin = $("#txtFechaFin").val();
		var cadena = fecFin.split("/");
		var df = cadena[0];
		var mf = cadena[1];
		var af = cadena[2];

		fechaFin = mf + "/" + df + "/" + af;
	}

	if ($("#txtFechaInicio").val() == ""
			|| $("#txtFechaInicio").val() == undefined) {
		fechaInicio = new Date($("#txtFechaInicio").val());
	} else {

		fecInicio = $("#txtFechaInicio").val();
		var cadena = fecInicio.split("/");
		var di = cadena[0];
		var mi = cadena[1];
		var ai = cadena[2];

		fechaInicio = mi + "/" + di + "/" + ai;
	}

	if (resultadoRevisionAux == 1) {
		var CmbResultado = 'C';
	} else {
		var CmbResultado = 'N';
	}

	$.ajax({
		url : baseURL + "pages/InspMantLimp/registrarResultadoRevision",
		type : 'post',
		async : false,
		data : {
			idResultadoRevision : idResultadoRevision,
			idProgramacion : idProgramacionAux,
			fechaInicio : fechaInicio,
			horaInicio : $("#txtHoraInicioH").val() + "",
			fechaFin : fechaFin,
			horaFin : $("#txtHoraFinH").val() + "",
			tipoPersonal : $("#tipoPersonalAux").val(),
			flagPersona : $("#flagPersonaAux").val(),
			idPersonaJuridica : idPersonaJuridicaAux,
			resultadoRevision : CmbResultado,
			observacion : $("#txtDetalle").val().toUpperCase(),
			estadoResultado : estadoRes,

		},
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();
			var idUnidadSupervisada = $("#idUnidSupervisadaRevision").val();
			idResultadoRevisionAux = data.idResultadoRev;

			$("#idResultadoRevision").val(idResultadoRevisionAux);

			if (data.resultado == "0") {

				actualizaEstadoProgramacion(estadoRes);
				listarTanqueCL(0, idUnidadSupervisada);

				if (arrayIdPersonaN.length > 0) {
					registrarResultadoPersonaNaturalRV(idResultadoRevisionAux);
				}

				if (arrayIdDocumentA.length > 0) {
					registrarResultadoDoc(idResultadoRevisionAux);
				}

				listarPersonasLocal(0);
				listarDocumentosLocal(0);

				arrayIdPersonaN.length = 0;
				arrayIdDocumentA.length = 0;
				/*
				 * if(estadoRes == 'F' && CmbResultado == 'N'){
				 * 
				 * traerDatosProgramacionRevision(idResultadoRevisionAux);
				 * idUnidadSup = $("#idUnidSupervisadaRevision").val();
				 * 
				 * traerDatosUnidadSupervisada(idUnidadSup, '1126');
				 * EnviarCorreoInsManLim(correoE, unidadS, nroProgramacion,
				 * nroCompartimiento, nroTanque, resultado, fechaI, fechaF,
				 * obs); 
				 * //EnviarCorreoInsManLim("correo de prueba",
				 * unidadS, nroProgramacion, nroCompartimiento, nroTanque,
				 * resultado, fechaI, fechaF, obs);
				 * 
				 * traerDatosUnidadSupervisada(idUnidadSup, '1127');
				 * EnviarCorreoInsManLim(correoE, unidadS, nroProgramacion,
				 * nroCompartimiento, nroTanque, resultado, fechaI, fechaF,
				 * obs); 
				 * //EnviarCorreoInsManLim("correo de prueba",
				 * unidadS, nroProgramacion, nroCompartimiento, nroTanque,
				 * resultado, fechaI, fechaF, obs); 
				 * }
				 */
				$("#btnGuardarRegistro").button("reset");
				$("#btnFinalizarRegistro").button("reset");
				ReloadGrid();
				$('#btnRegresar').click();
				// $('#dialogFrmRevision').dialog('close');

				// window.setTimeout('location.reload()', 1000);
			}

		},
		error : errorAjax
	});
}

// ----- TRAER DATOS DE PROGRAMACION/REVISION ----------
function traerDatosProgramacionRevision(idRevision) {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/listarDatosProgramacionRev",
		type : 'post',
		async : false,
		data : {
			IdResultadoRevision : idRevision
		},
		beforeSend : muestraLoading,
		success : function(data) {

			ocultaLoading();

			$.each(data.filas, function(index, value) {

				nroProgramacion = value.numeroProgramacion;
				nroCompartimiento = value.numero;
				nroTanque = value.numeroSerie;
				resultado = value.resultadoRevision;
				fechaI = convertirFecha(value.fechaInicio);
				fechaF = convertirFecha(value.fechaFin);
				obs = value.observacion;
				if (resultado == 'N') {
					resultado = "NO CONFORME";
				} else {
					resultado = "CONFORME";
				}
				if (obs == null) {
					obs = "No Tiene Observaciones";
				} else {
					obs = value.observacion;
				}

			});

		},
		error : errorAjax
	});
}

// ----- TRAER DATOS DE UNIDAD SUPERVISADA ----------
function traerDatosUnidadSupervisada(idUnidSup, tipoDireccion) {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/TraerDatosUnidadSuperv",
		type : 'post',
		async : false,
		data : {
			idUnidadSupervisada : idUnidSup,
			idTipoDireccion : tipoDireccion
		},
		beforeSend : muestraLoading,
		success : function(data) {

			ocultaLoading();

			$.each(data.filas, function(index, value) {

				unidadS = value.nombreUnidad;
				correoE = value.correoElectronico;

			});

		},
		error : errorAjax
	});
}

function ResultadoRevFinalizar(estadoRes, idResultadoRevision) {

	registrarResultadoRev(estadoRes, idResultadoRevision);

}

function registrarResultadoDoc(idResultadoRevision) {

	$.each(arrayIdDocumentA, function(index, value) {

		var idDocumentoAdjunto_ = value;

		$.ajax({
			url : baseURL + "pages/InspMantLimp/registrarResultadoDocumento",
			type : 'post',
			async : false,
			data : {
				idResultadoRevision : idResultadoRevision,
				idDocumentoAdjunto : idDocumentoAdjunto_
			},
			beforeSend : muestraLoading,
			success : function(data) {
				ocultaLoading();

				if (data.resultado == "0") {

				}
			},
			error : errorAjax
		});

	});
}

function consultarTbResultadoDocumentos(IdResultadoRevision,
		IdResultadoDocumento) {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/listarDocumentosArray",
		type : 'post',
		async : false,
		data : {
			idResultadoRevision : IdResultadoRevision
		},
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();
			$.each(data.filas, function(index, value) {

				var idResultadoDocumento = value.idResultadoDocumento;

				if (idResultadoDocumento == IdResultadoDocumento) {

					$.ajax({
						url : baseURL + "pages/InspMantLimp/eliminarRDoc",
						type : 'post',
						async : false,
						data : {
							idResultadoDocumento : IdResultadoDocumento
						},
						beforeSend : muestraLoading,
						success : function(data) {
							ocultaLoading();
							if (data.resultado == "0") {

								listarDocumentosLocal(0);

							} else {

							}
						},
						error : errorAjax
					});
				} else {

				}

			});
		},
		error : errorAjax
	});

}

function consultarTbResultadoPersonaNatural(IdResultadoRevision, IdResultadoPersonaNatural) {

	$.ajax({
			url : baseURL + "pages/InspMantLimp/listarPersonasArray",
			type : 'post',
			async : false,
			data : {
				idResultadoRevision : IdResultadoRevision
			},
			beforeSend : muestraLoading,
			success : function(data) {
				ocultaLoading();
				$.each(data.filas, function(index, value) {

					var idResultadoPersonaNatural = value.idResultadoPersonaNatural;

					if (idResultadoPersonaNatural == IdResultadoPersonaNatural) {

						$.ajax({
								url : baseURL + "pages/InspMantLimp/eliminarRPersonaAutorizado",
								type : 'post',
								async : false,
								data : {
									idRPersonaN : IdResultadoPersonaNatural
								},
								beforeSend : muestraLoading,
								success : function(data) {
									ocultaLoading();
									if (data.resultado == "0") {
										listarPersonasLocal(0);
									} else {

									}
								},
								error : errorAjax
							});

						} else {

						}

					});

				listarPersonasLocal(0);

			},
			error : errorAjax
		});
}

function eliminarRPersonaAutorizado(IdPersonaNatural,
		IdResultadoPersonaNatural, IdResultadoRevision) {

	for ( var i in dataPersonaN) {
		if (dataPersonaN[i].idPersonaNatural == IdPersonaNatural) {

			dataPersonaN.splice(i, 1);
			arrayIdPersonaN.splice(i, 1);
			break;
		}
	}

	listarPersonasLocal(0);

	var IRV = IdResultadoRevision;
	var IRPN = IdResultadoPersonaNatural;

	if (IRV !== 'undefined') {

		consultarTbResultadoPersonaNatural(IdResultadoRevision,
				IdResultadoPersonaNatural);

	}
}

function eliminarRevisionPersonal(IdResultadoPersonaNatural){
	
	$.ajax({
		url : baseURL + "pages/InspMantLimp/eliminarRPersonaAutorizado",
		type : 'post',
		async : false,
		data : {
			idRPersonaN : IdResultadoPersonaNatural
		},
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();
			if (data.resultado == "0") {
				listarPersonasLocal(0);
			} else {

			}
		},
		error : errorAjax
	});
	
}

function eliminarDoc(IdResultadoRevision, IdResultadoDocumento) {

	for ( var i in dataDocumentA) {
		if (dataDocumentA[i].idResultadoDocumento == IdResultadoDocumento) {

			dataDocumentA.splice(i, 1);
			arrayIdDocumentA.splice(i, 1);
			break;
		}
	}

	listarDocumentosLocal(0);

	var IRV = IdResultadoRevision;
	var IRD = IdResultadoDocumento;

	if (IRV !== 'undefined') {

		consultarTbResultadoDocumentos(IdResultadoRevision,
				IdResultadoDocumento);
	}
}

function listarPersonas(flg_load, IdResultadoRevision) {

	if (flg_load === undefined) {
		flg_load = 1;
	}

	$("#gridContenedorPersonas").html("");

	var grid = $("<table>", {
		"id" : "gridPersonas1"
	});

	var pager = $("<div>", {
		"id" : "paginacionPersonas1"
	});

	$("#gridContenedorPersonas").append(grid).append(pager);

	var nombres = [ '', '', 'Nro', 'TIPO DOCUMENTO', 'NUMERO', 'PERSONA',
			'TELEFONO', 'OPCION' ];
	var columnas = [ {
		name : "idPersonaNatural",
		sortable : false,
		hidden : true
	}, {
		name : "n",
		width : 50,
		sortable : false,
		hidden : false,
		formatter : "NroFilasR"
	}, {
		name : "tipoDocumento",
		width : 150,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "numeroDoc",
		width : 150,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "nombreCompleto",
		width : 150,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "telefono",
		width : 100,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "opcion",
		width : 150,
		sortable : false,
		hidden : false,
		align : "center",
		formatter : "OpcionR"
	} ];

	grid.jqGrid({

		url : baseURL + "pages/InspMantLimp/listarPersonas",
		postData : {
			idResultadoRevision : IdResultadoRevision
		},
		datatype : "json",
		hidegrid : false,
		rowNum : 10,
		pager : "#paginacionPersonas",
		emptyrecords : "No se encontraron resultados",
		recordtext : "{0} - {1}",
		loadui : "disable",
		loadtext : "Cargando",
		colNames : nombres,
		colModel : columnas,
		height : "auto",
		viewrecords : true,
		caption : "Listado de Personas",
		jsonReader : {
			root : "filas",
			page : "pagina",
			total : "total",
			records : "registros",
			repeatitems : false
		},
		onSelectRow : function(rowid, status) {
			grid.resetSelection();
		},
		onCellSelect : function(cellcontent) {
			var rowdata = $(this).jqGrid("getRowData", cellcontent);
			idRPN = rowdata.idResultadoPersonaNatural;
		},
		loadError : function(jqXHR) {
			errorAjax(jqXHR);
		}
	});
			jQuery.extend($.fn.fmatter, {
				NroFilasR : function(cellvalue, options, rowdata) {
					var n = $("#gridContenedorPersonas tr").index() + 1;
					return n;
				}
			}),
			jQuery
					.extend(
							$.fn.fmatter,
							{
								OpcionR : function(cellvalue, options, rowdata) {

									return "<a class='EditarRpersonal' id='"
											+ rowdata.idPersonaNatural
											+ "' style='cursor: pointer;text-decoration:none;' ><u> Editar </u></a>"
											+ "\t"
											+ "<a class='EliminarRpersonal' id='"
											+ rowdata.idResultadoPersonaNatural
											+ "' style='cursor: pointer;text-decoration:none;' ><u> Eliminar</u></a>";

								}
							});
}

function listarPersonasLocal(flg_load) {

	if (flg_load === undefined) {
		flg_load = 1;
	}

	$("#gridContenedorPersonas").html("");

	var grid = $("<table>", {
		"id" : "gridPersonas"
	});

	var pager = $("<div>", {
		"id" : "paginacionPersonas"
	});

	$("#gridContenedorPersonas").append(grid).append(pager);

	var nombres = [ '', '', '', '', '', '', '', 'Nro', 'TIPO DOCUMENTO',
			'NUMERO', 'PERSONA', 'TELEFONO'
			//, 'OPCION'
			 ];
	var columnas = [ {
		name : "idPersonaNatural",
		sortable : false,
		hidden : true
	}, {
		name : "idResultadoPersonaNatural",
		sortable : false,
		hidden : true
	}, {
		name : "idResultadoRevision",
		sortable : false,
		hidden : true
	}, {
		name : "apellidoPaterno",
		width : 5,
		sortable : false,
		hidden : true,
		align : "center"
	}, {
		name : "apellidoMaterno",
		width : 5,
		sortable : false,
		hidden : true,
		align : "center"
	}, {
		name : "idTipoDoc",
		width : 5,
		sortable : false,
		hidden : true,
		align : "center"
	}, {
		name : "nombre",
		width : 5,
		sortable : false,
		hidden : true,
		align : "center"
	}, {
		name : "n",
		width : 30,
		sortable : false,
		hidden : false,
		formatter : "NroFilasR"
	}, {
		name : "tipoDocumento",
		width : 150,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "numeroDoc",
		width : 170,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "nombreCompleto",
		width : 250,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "telefono",
		width : 150,
		sortable : false,
		hidden : false,
		align : "center"
	}/*, {
		name : "opcion",
		width : 170,
		sortable : false,
		hidden : false,
		align : "center",
		formatter : "OpcionR"
	} */
	];

	grid.jqGrid({
		data : dataPersonaN,
		datatype : "local",
		hidegrid : false,
		rowNum : 10,
		pager : "#paginacionPersonas",
		emptyrecords : "No se encontraron resultados",
		recordtext : "{0} - {1}",
		loadui : "disable",
		loadtext : "Cargando",
		colNames : nombres,
		colModel : columnas,
		height : "auto",
		viewrecords : true,
		caption : "Listado de Personas que realizaron el mantenimiento",
		jsonReader : {
			root : "dataPersonaN",
			page : "pagina",
			total : "total",
			records : "registros",
			repeatitems : false
		},
		onSelectRow : function(rowid, status) {
			grid.resetSelection();
		},
		onCellSelect : function(cellcontent) {
			var rowdata = $(this).jqGrid("getRowData", cellcontent);
			idRPN = rowdata.idResultadoPersonaNatural;
		},
		loadError : function(jqXHR) {
			errorAjax(jqXHR);
		}
	});
			jQuery.extend($.fn.fmatter, {
				NroFilasR : function(cellvalue, options, rowdata) {
					var n = $("#gridContenedorPersonas tr").index() + 1;
					return n;
				}
			}),
			jQuery
					.extend(
							$.fn.fmatter,
							{
								OpcionR : function(cellvalue, options, rowdata) {

									var n = 0;

									return "<div class='row'><div class='col-lg-4'><a class='EditarRpersonal' id='"
											+ rowdata.idPersonaNatural
											+ "%"
											+ rowdata.apellidoPaterno
											+ "%"
											+ rowdata.apellidoMaterno
											+ "%"
											+ rowdata.tipoDocumento
											+ "%"
											+ rowdata.numeroDoc
											+ "%"
											+ rowdata.telefono
											+ "%"
											+ rowdata.nombre
											+ "%"
											+ rowdata.idTipoDoc
											+ "%"
											+ "' style='cursor: pointer;text-decoration:none;' ><u> Editar </u></a></div>"
											+ "\t"
											+

											"<div class='col-lg-4'><a class='EliminarRpersonal' id='"
											+ rowdata.idPersonaNatural
											+ "%"
											+ rowdata.idResultadoPersonaNatural
											+ "%"
											+ rowdata.idResultadoRevision
											+ "' style='cursor: pointer;text-decoration:none;' ><u> Eliminar</u></a></div>";

									n++;
								}
							});
}

function abrirInspectorAutorizadoA(idPRN) {

	var title = "";

	if (idPRN == "" || idPRN == "null") {
		title = "NUEVO PERSONAL AUTORIZADO";
		$("#titulo_modal_2").text(title);

	} else if (idPRN !== "" && idPRN !== "null") {
		title = "EDITAR PERSONAL AUTORIZADO";
		$("#titulo_modal_2").text(title);
	}

	$.ajax({
		url : baseURL + "pages/InspMantLimp/abrirFrmResultadoPersonal",
		type : 'get',
		async : false,
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();
			$("#dialogInspectorAutorizadoRR").html(data);
		},

		error : errorAjax
	});
}

function listarCompartimientos(flg_load, idCompartimiento, resultadoRevision,
		estado) {

	if (flg_load === undefined) {
		flg_load = 1;
	}

	$("#gridContenedorCompartimientos").html("");

	var grid = $("<table>", {
		"id" : "gridCompartimiento"
	});

	var pager = $("<div>", {
		"id" : "paginacionCompartimiento"
	});

	$("#gridContenedorCompartimientos").append(grid).append(pager);

	var nombres = [ 'COMPARTIMIENTO', 'CAPACIDAD', 'PRODUCTO',
			'RESULTADO FINAL' ];
	var columnas = [ {
		name : "numero",
		width : 200,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "capacidad",
		width : 150,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "nombreLargoProducto",
		width : 250,
		sortable : false,
		hidden : false,
		align : "left"
	}, {
		name : "resultadoFinal",
		width : 150,
		sortable : false,
		hidden : false,
		align : "center",
		formatter : "OpcionesRF"
	} ];

	grid.jqGrid({
		url : baseURL + "pages/InspMantLimp/listarCompartimientoPorId",
		datatype : "json",
		postData : {
			idCompartimiento : idCompartimiento
		},
		hidegrid : false,
		rowNum : 10,
		pager : "#paginacionCompartimiento",
		emptyrecords : "No se encontraron resultados",
		recordtext : "{0} - {1}",
		loadui : "disable",
		loadtext : "Cargando",
		colNames : nombres,
		colModel : columnas,
		height : "auto",
		viewrecords : true,
		caption : "Listado de Compartimientos "+ titulo2Compartimiento,
		jsonReader : {
			root : "filas",
			page : "pagina",
			total : "total",
			records : "registros",
			repeatitems : false
		},
		onSelectRow : function(rowid, status) {
			grid.resetSelection();
		},
		onCellSelect : function(cellcontent) {
			var rowData = $(this).jqGrid("getRowData", cellcontent);
			nombreEmpresa = rowData.razonSocial;
		},
		loadError : function(jqXHR) {
			errorAjax(jqXHR);
		}
	});
	jQuery
			.extend(
					$.fn.fmatter,
					{
						OpcionesRF : function(cellvalue, options, rowdata) {
							if (estado == "EN_REGISTRO") {

								if (resultadoRevision == "C") {

									return "<select id='"
											+ rowdata.idCompartimiento
											+ "' class='estadoResultado' onchange='changeResultadoFinal("+rowdata.idCompartimiento+");' style='width:120px'> <option value='1' selected> Conforme </option> <option value='2'> Tomar Accion </option> </select>";

								} else if (resultadoRevision == "N") {
									
									$('#lblDetalle').show();
									esTomarAccion=2;
									return "<select id='"
											+ rowdata.idCompartimiento
											+ "' class='estadoResultado' onchange='changeResultadoFinal("+rowdata.idCompartimiento+");' style='width:120px'> <option value='1'> Conforme </option> <option value='2'selected> Tomar Accion </option> </select>";

								} else {

									return "<select id='"
											+ rowdata.idCompartimiento
											+ "' class='estadoResultado' style='width:120px'><option value='1'> Conforme </option> <option value='2'> Tomar Accion </option> </select>";
								}

							} else if (estado == "NUEVO_REGISTRO") {

								return "<select id='"
										+ rowdata.idCompartimiento
										+ "' class='estadoResultado' onchange='changeResultadoFinal("+rowdata.idCompartimiento+");' style='width:120px'><option value='1'> Conforme </option> <option value='2'> Tomar Accion </option> </select>";

							} else {

								if (resultadoRevision == "C") {

									return "<span style='color:#0a9ee4 '>Conforme</span>"
//									return "<select id='"
//											+ rowdata.idCompartimiento
//											+ "' class='estadoResultado' style='width:120px;pointer-events: none;'> <option value='1' selected> Conforme </option> <option value='2'> Tomar Accion </option> </select>";

								} else if (resultadoRevision == "N") {

									$('#lblDetalle').show();
									return "<select id='"
											+ rowdata.idCompartimiento
											+ "' class='estadoResultado' style='width:120px;pointer-events: none;'> <option value='1'> Conforme </option> <option value='2'selected> Tomar Accion </option> </select>";

								} else {

									return "<select id='"
											+ rowdata.idCompartimiento
											+ "' class='estadoResultado' style='width:120px;pointer-events: none;'><option value='1'> Conforme </option> <option value='2'> Tomar Accion </option> </select>";
								}
							}

						}
					});
}

function changeResultadoFinal(idCompartimiento) {
	var selectBox = document.getElementById(idCompartimiento);
	var selectedValue = selectBox.options[selectBox.selectedIndex].value;
	if(selectedValue==1){
		$('#lblDetalle').hide();
		esTomarAccion=selectedValue;
		
	}else{
		$('#lblDetalle').show();
		esTomarAccion=selectedValue;
	}
	console.log("isResultadofinal: "+esTomarAccion);
}

function listarDocumentos(flg_load, idResultadoRevision) {

	if (flg_load === undefined) {
		flg_load = 1;
	}

	$("#gridContenedorDocumentos").html("");

	var grid = $("<table>", {
		"id" : "gridDocumentos"
	});

	var pager = $("<div>", {
		"id" : "paginacionDocumentos"
	});

	$("#gridContenedorDocumentos").append(grid).append(pager);

	var nombres = [ '', 'DOCUMENTO', 'ARCHIVO', 'OPCION' ];
	var columnas = [ {
		name : "idResultadoDocumento",
		sortable : false,
		hidden : true,
		align : "center"
	}, {
		name : "nombreDocumento",
		width : 150,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "archivo",
		width : 100,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "opcion",
		width : 100,
		sortable : false,
		hidden : false,
		align : "center",
		formatter : "OpLDE"
	} ];

	grid.jqGrid({
		url : baseURL + "pages/InspMantLimp/listarDocumentos",
		datatype : "json",
		postData : {
			idResultadoRevision : idResultadoRevision
		},
		hidegrid : false,
		rowNum : 10,
		pager : "#paginacionDocumentos",
		emptyrecords : "No se encontraron resultados",
		recordtext : "{0} - {1}",
		loadui : "disable",
		loadtext : "Cargando",
		colNames : nombres,
		colModel : columnas,
		height : "auto",
		viewrecords : true,
		caption : "Listado de Documentos",
		jsonReader : {
			root : "filas",
			page : "pagina",
			total : "total",
			records : "registros",
			repeatitems : false
		},
		onSelectRow : function(rowid, status) {
			grid.resetSelection();
		},
		onCellSelect : function(cellcontent) {
			var rowData = $(this).jqGrid("getRowData", cellcontent);
			nombreEmpresa = rowData.razonSocial;
		},
		loadError : function(jqXHR) {
			errorAjax(jqXHR);
		}
	});
	jQuery.extend($.fn.fmatter, {
		OpLDE : function(cellvalue, options, rowdata) {
			var iconbutton = '';

			if($("#estadoRegistro").val() == "CONSULTA"){
				
			iconbutton = "<img src=\"" + baseURL + "/../images/cancel2.png\" style=\"cursor: pointer;\" title=\"SOLO LECTURA\"/>";
					
			}else{
			
			iconbutton = "<img src=\"" + baseURL
					+ "/../images/eliminar.gif\" class='eliminarDoc' id='"
					+ rowdata.idResultadoDocumento
					+ "' style=\"cursor: pointer;\" title=\"Eliminar\"/>";
			
			}
			
			return iconbutton;
		}
	});
}

function listarDocumentosLocal(flg_load) {

	if (flg_load === undefined) {
		flg_load = 1;
	}

	$("#gridContenedorDocumentos").html("");

	var grid = $("<table>", {
		"id" : "gridDocumentos"
	});

	var pager = $("<div>", {
		"id" : "paginacionDocumentos"
	});

	$("#gridContenedorDocumentos").append(grid).append(pager);

	var nombres = [ '', '', 'DOCUMENTO', '', 'ARCHIVO'
	//, 'OPCION' 
	];
	var columnas = [ {
		name : "idResultadoDocumento",
		sortable : false,
		hidden : true,
		align : "center"
	}, {
		name : "idResultadoRevision",
		sortable : false,
		hidden : true,
		align : "center"
	}, {
		name : "nombreDocumento",
		width : 610,
		sortable : false,
		hidden : false,
		align : "center"
	}, {
		name : "archivoAdjunto",
		sortable : false,
		hidden : true,
		align : "center"
	}, {
		name : "archivo",
		width : 140,
		sortable : false,
		hidden : false,
		align : "center",
		formatter : "ArchivoLDE"
	}/*, {
		name : "opcion",
		width : 100,
		sortable : false,
		hidden : false,
		align : "center",
		formatter : "OpLDE"
	} */
	];

	grid.jqGrid({

		data : dataDocumentA,
		datatype : "local",
		hidegrid : false,
		rowNum : 5,
		pager : "#paginacionDocumentos",
		emptyrecords : "No se encontraron resultados",
		recordtext : "{0} - {1}",
		loadui : "disable",
		loadtext : "Cargando",
		colNames : nombres,
		colModel : columnas,
		height : "auto",
		viewrecords : true,
		caption : "Listado de Documentos",
		jsonReader : {
			root : "dataDocumentA",
			page : "pagina",
			total : "total",
			records : "registros",
			repeatitems : false
		},
		onSelectRow : function(rowid, status) {
			grid.resetSelection();
		},
		onCellSelect : function(cellcontent) {
			var rowData = $(this).jqGrid("getRowData", cellcontent);
			nombreEmpresa = rowData.razonSocial;
		},
		loadError : function(jqXHR) {
			errorAjax(jqXHR);
		}
	});
	jQuery.extend($.fn.fmatter, {
		OpLDE : function(cellvalue, options, rowdata) {
			var iconbutton = '';
			
			if($("#estadoRegistro").val() == "CONSULTA"){
				
			iconbutton = "<img src=\"" + baseURL + "/../images/cancel2.png\" style=\"cursor: pointer;\" title=\"SOLO LECTURA\"/>";
				
			}else{

			iconbutton = "<img src=\"" + baseURL
					+ "/../images/eliminar.gif\" class='eliminarDoc' id='"
					+ rowdata.idResultadoRevision + "%"
					+ rowdata.idResultadoDocumento
					+ "' style=\"cursor: pointer;\" title=\"Eliminar\"/>";
			}
			return iconbutton;
		}
	});

	jQuery.extend($.fn.fmatter, {
		ArchivoLDE : function(cellvalue, options, rowdata) {

			return "<img src=\"" + baseURL
					+ "/../images/file_doc.png\" class='DescargarDoc' id='"
					+ rowdata.nombreDocumento + "%" + rowdata.archivoAdjunto
					+ "' style=\"cursor: pointer;\" title=\"Descargar\"/>"

		}
	});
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

	var blob = new Blob(byteArrays, {
		type : contentType
	});
	return blob;
}

function registrarResultadoPersonaNaturalRV(idResultadoRevision) {

	$.each(arrayIdPersonaN, function(index, value) {

		var idPersonaNatural = value;
		var idRPersonaNatural = "";

		$.ajax({
			url : baseURL
					+ "pages/InspMantLimp/registrarResultadoPersonaNatural",
			type : 'post',
			async : false,
			data : {
				idRPersonaNatural : idRPersonaNatural,
				idResultadoRevision : idResultadoRevision,
				idPersonaNatural : idPersonaNatural
			},
			beforeSend : muestraLoading,
			success : function(data) {
				ocultaLoading();

				if (data.resultado == "0") {

				}
			},
			error : errorAjax
		});
	})

}

function llenarArrayTbDocumentos(IdResultadoRevision) {

	$.ajax({
		url : baseURL + "pages/InspMantLimp/listarDocumentosArray",
		type : 'post',
		async : false,
		data : {
			idResultadoRevision : IdResultadoRevision
		},
		beforeSend : muestraLoading,
		success : function(data) {
			ocultaLoading();
			$.each(data.filas, function(index, value) {

				var idDocumentoAux = value.idDocumentoAdjunto;
				var nombreDocumento = value.nombreDocumento;
				var archivoAdjunto = value.archivoAdjunto;

				var objeto = {};

				objeto['idResultadoDocumento'] = idDocumentoAux;
				objeto['nombreDocumento'] = nombreDocumento;
				objeto['archivoAdjunto'] = archivoAdjunto;

				dataDocumentA.push(objeto);
				listarDocumentosLocal(0);

			});
			listarDocumentosLocal(0);
		},
		error : errorAjax
	});
}

function llenarArrayTbPersonaNatural(IdResultadoRevision) {

	$
			.ajax({
				url : baseURL + "pages/InspMantLimp/listarPersonasArray",
				type : 'post',
				async : false,
				data : {
					idResultadoRevision : IdResultadoRevision
				},
				beforeSend : muestraLoading,
				success : function(data) {
					ocultaLoading();
					$
							.each(
									data.filas,
									function(index, value) {

										var idPersonaNatural = value.idPersonaNatural;
										var idResultadoPersonaNatural = value.idResultadoPersonaNatural;
										var idTipoDoc = value.idTipoDocumento;
										var TipoDoc = value.tipoDocumento
										var nroDoc = value.numeroDocumento;
										var ApPaterno = value.apellidoPaterno;
										var ApMaterno = value.apellidoMaterno;
										var nombre = value.nombre;
										var cip = value.cip;
										var telefono = value.telefono;

										var objeto = {};

										objeto['idPersonaNatural'] = idPersonaNatural;
										objeto['idResultadoPersonaNatural'] = idResultadoPersonaNatural;
										objeto['idTipoDoc'] = idTipoDoc;
										objeto['tipoDocumento'] = TipoDoc;
										objeto['numeroDoc'] = nroDoc;
										objeto['apellidoPaterno'] = ApPaterno;
										objeto['apellidoMaterno'] = ApMaterno;
										objeto['nombre'] = nombre;
										objeto['nombreCompleto'] = nombre + " "
												+ ApPaterno + " " + ApMaterno;
										objeto['telefono'] = telefono;

										dataPersonaN.push(objeto);
										listarPersonasLocal(0);
										dataIdRevPersNat.push(idResultadoPersonaNatural);

									});

					listarPersonasLocal(0);

				},
				error : errorAjax
			});

}
