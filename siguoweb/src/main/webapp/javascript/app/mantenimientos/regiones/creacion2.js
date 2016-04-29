//var baseURL="/siguoweb/";

function mensajeGrowl(tipo, texto, titulo){
	alert(texto);
}


$(function(){
			
	$('#btnCrearRegion').click(function() {
		var mensaje = validarRegion();
		if (mensaje == ""){
    		mostrarDialogConfirmacion("¿Esta seguro de guardar la region?");
		}else{
			mensajeGrowl("error", mensaje, "");
		}
	});	
	dialogConfirmacion();
	botonDetalleDireccionRegion();
	accionCombos();	
		
});

function accionCombos(){
	$('#cmbDepartamentos').change(
		function() {
			$.getJSON(baseURL + "pages/mantenimiento/region/findProvincias", {
				codigoDepartamento : $(this).val(),
				ajax : 'true'
			}, function(data) {
				var html = '<option value="">--Seleccione--</option>';
				var len = data.length;
				for ( var i = 0; i < len; i++) {
					html += '<option value="' + data[i].codigoProvincia + '">'
							+ data[i].descripcion + '</option>';
				}
				html += '</option>';
				$('#cmbProvincias').html(html);
				html = '<option value="">--Seleccione--</option>';
				$('#cmbDistritos').html(html);
			});
	});
	$('#cmbProvincias').change(
		function() {
			$.getJSON(baseURL + "pages/mantenimiento/region/findDistritos", {
				codigoDepartamento : $("#cmbDepartamentos").val(),
				codigoProvincia : $(this).val(),
				ajax : 'true'
			}, function(data) {
				var html = '<option value="">--Seleccione--</option>';
				var len = data.length;
				for ( var i = 0; i < len; i++) {
					html += '<option value="' + data[i].codigoDistrito + '">'
							+ data[i].descripcion + '</option>';
				}
				html += '</option>';
				$('#cmbDistritos').html(html);
			});
	});
}

function botonDetalleDireccionRegion(){
	$( "#detalleDirRegion" ).button({
		icons: {
		primary: "ui-icon-arrow-4-diag"
		},
		text: false
	});
		
	$('#detalleDirRegion').click(function(){
		//var options = {};	
		//options = { percent: 0 };		
		$( ".oculto" ).toggle("slow");//"scale", options, 500 );
		return false;
	});	
}


function limpiar(){
	$("#nombre").val("");
	$("#jefe").val("");
	$("#correoJefe").val("");
	$("#telefono").val("");
	$("#direccion").val("");
	$("#numeroVia").val("");
	$("#numeroDepartamento").val("");
	$("#manzana").val("");
	$("#lote").val("");
	$("#kilometro").val("");
	$("#etapa").val("");
	$("#referencia").val("");
	$("#urbanizacion").val("");
	$("#interior").val("");
	//$("#cmbDepartamentos").val("--Seleccione--");
	$("#cmbDepartamentos").html($("#cmbDepartamentos").html());
	$("#cmbDepartamentos").change();	
}

function dialogConfirmacion(){
	$('#dialogConfirmacion').dialog({
		resizable: false,
        draggable: false,
        autoOpen: false,
        height: "auto",
        minHeight:20,
        maxWidth: 500, 
        dialogClass: 'dialog' ,
        modal: true
    });
	$('#btnConfirmacionSi').click(function(){
		$("#dialogConfirmacion").dialog("close");
		$data = $("#formRegion").serialize();
		$.post(baseURL  + "pages/mantenimiento/region/create", $data , function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("info", "Registro ingresado correctamente", "");
				limpiar();
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		}); 
	});
	$('#btnConfirmacionNo').click(function(){
		$("#dialogConfirmacion").dialog("close");
	});
}

function validarRegion(){
	var nombre = $("#nombre").val(); 
	var jefe = $("#jefe").val();
	var correoJefe = $("#correoJefe").val();	
	if (nombre == ""){
		return "Debe ingresar un nombre";
	}
	if (jefe == ""){
		return "Debe ingresar un nombre de jefe";
	}
	if (correoJefe == ""){
		return "Debe ingresar un correo de jefe";
	}
	return "";
}

function mostrarDialogConfirmacion(mensajeDialog){
	$("#mensaje").html(mensajeDialog);
	$("#dialogConfirmacion").dialog("open");
}