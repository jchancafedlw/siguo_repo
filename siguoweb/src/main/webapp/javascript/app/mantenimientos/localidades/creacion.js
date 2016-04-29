//var baseURL="/siguoweb/";

$(function(){
	comboDepartamentos();
	comboProvincias();
	$('#btnCrearLocalidad').click(function() {
		var mensaje = validarLocalidad();
		if (mensaje == ""){
    		mostrarDialogConfirmacion("Esta seguro de guardar la localidad?");
		}else{
			mensajeGrowl("error", mensaje, "");
		}
	});
	$('#btnLimpiar').click(function() {
		limpiarFormulario();
	});
	$('#btnRegresar').click(function() {
		window.location.href = baseURL + 'pages/principalController/principal1';
	});
	dialogConfirmacion();
});

function comboDepartamentos(){
	$('#cmbDepartamentos').change(
		function() {
			$.getJSON(baseURL + "pages/mantenimiento/localidad/findProvincias", {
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
}

function comboProvincias(){
	$('#cmbProvincias').change(
		function() {
			$.getJSON(baseURL + "pages/mantenimiento/localidad/findDistritos", {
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
		$.get(baseURL  + "pages/mantenimiento/localidad/crearLocalidad", $("#formLocalidad").serialize(), function(data) {
			if (data.resultado === 0) {
				limpiarFormulario();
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

function validarLocalidad(){
	var codDepartamento =$("#cmbDepartamentos").val();
	var codProvincia =$("#cmbProvincias").val();
	var codDistrito =$("#cmbDistritos").val();
	var nombreLocalidad = $("#txtNombreLocalidad").val();
	if (codDepartamento == ""){
		return "Debe seleccionar un departamento";
	}
	if (codProvincia == ""){
		return "Debe seleccionar una provincia";
	}
	if (codDistrito == ""){
		return "Debe seleccionar un distrito";
	}
	if (nombreLocalidad == ""){
		return "Debe ingresar un nombre";
	}
	return "";
}

function mostrarDialogConfirmacion(mensajeDialog){
	$("#mensaje").html(mensajeDialog);
	$("#dialogConfirmacion").dialog("open");
}

function limpiarFormulario(){
	$('#cmbDepartamentos').val('');
	var html = '<option value="">--Seleccione--</option>';
	$('#cmbProvincias').html(html);
	$('#cmbDistritos').html(html);
	$('#txtNombreLocalidad').val('');
}
