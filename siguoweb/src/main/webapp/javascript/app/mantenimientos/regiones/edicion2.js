//var baseURL="/siguoweb/";

function mensajeGrowl(tipo, texto, titulo){
	alert(texto);
}

$(function(){				
//	$("#chkActivo").puicheckbox();
	$('#btnEditarRegion').click(function() {
		var mensaje = validarRegion();
		if (mensaje == ""){
    		mostrarDialogConfirmacion("¿Esta seguro de editar la región?");
		}else{
			mensajeGrowl("error", mensaje, "");
		}
	});	
	dialogConfirmacion();
	botonDetalleDireccionRegion();
	accionCombos();	
	btnRegresar();
});

function btnRegresar(){
	$("#btnBusquedaRegion").click(function(){
		redir(baseURL  + "pages/mantenimiento/region/list2");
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
		$.post(baseURL  + "pages/mantenimiento/region/editarRegion", $("#formRegion").serialize(), function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("info", "Registro ingresado correctamente", "");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		}); 
	});
	$('#btnConfirmacionNo').click(function(){
		$("#dialogConfirmacion").dialog("close");
	});
}

function mostrarDialogConfirmacion(mensajeDialog){
	$("#mensaje").html(mensajeDialog);
	$("#dialogConfirmacion").dialog("open");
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
