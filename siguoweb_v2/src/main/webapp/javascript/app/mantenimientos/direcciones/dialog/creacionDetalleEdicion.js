var creacionDetalleEdicionDireccion = ( function(){
	// Private variables / properties
	var idDialog = $('#idDialogCreacionDetalleEdicionDireccion').val();
	var titulo = $('#tituloDialogCreacionDetalleEdicionDireccion').val();
	var clase = $('#claseDialogCreacionDetalleEdicionDireccion').val();
	var funcionJS = $('#listenerJsDialogCreacionDetalleEdicionDireccion').val();
	var claseDireccion = $('#claseDireccion').val();
	var numericOptions = {
		allowMinus   : false,
		allowThouSep : false
	};
	// Public Methods
	function filtrarCampos(){
		$("#cde_txtInterior").numeric(numericOptions);
		$("#cde_txtBlock").numeric(numericOptions);
		$("#cde_txtEtapa").numeric(numericOptions);
		$("#cde_txtKilometro").numeric(numericOptions);
	}
		
	
	function dialogCreacionDetalleEdicionDireccion(){
		comboDepartamentos();
		comboProvincias();
		btnGuardarDireccion();
		btnCerrar();
		if (clase === 'dialogDetalle'){
			$('#'+idDialog+' table tr td input').attr('disabled','disabled');
			$('#'+idDialog+' table tr td select').attr('disabled','disabled');
			$('#'+idDialog+' table tr td textarea').attr('disabled','disabled');
		}
		dialog(idDialog, titulo, true, clase);
		$('#'+idDialog).on("dialogclose", function(event, ui) {
			$(this).dialog("destroy");
			$(this).remove();
			$("#dlgConfirmacion" + idDialog).dialog("destroy");
			$("#dlgConfirmacion" + idDialog).remove();
		});
	}
	
	function dialogConfirmacionCreacionDetalleEdicionDireccion(){
		btnConfirmacionSi();
		btnConfirmacionNo();
		dialog('dlgConfirmacion'+ idDialog, null, false, 'dialogConfirmacion');
	}
	// Private Methods
	function comboDepartamentos(){
		$('#cde_cmbDepartamentos').change(
			function() {
				$.getJSON(baseURL + "pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/findProvincias", {
					codigoDepartamento : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idProvincia + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#cde_cmbProvincias').html(html);
					html = '<option value="">--Seleccione--</option>';
					$('#cde_cmbDistritos').html(html);
				});
		});
	}
	
	function comboProvincias(){
		$('#cde_cmbProvincias').change(
			function() {
				$.getJSON(baseURL + "pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/findDistritos", {
					codigoDepartamento : $("#cde_cmbDepartamentos").val(),
					codigoProvincia : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idDistrito + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#cde_cmbDistritos').html(html);
				});
		});
	}
	
	function btnGuardarDireccion(){
		$('#cde_btnGuardarDireccion').click(function() {
			var validar;
			validar = $('#formCreacionDetalleEdicionDireccion'+claseDireccion).validateAllForm("#divMensajeValidacionDireccionEmpresa"+claseDireccion);
			if(validar){
				$("#dlgConfirmacion" + idDialog +" #mensaje").html("¿Esta seguro de guardar la dirección?");
				$("#dlgConfirmacion" + idDialog).dialog("open");
			}			
	    });
	}
	
	function btnCerrar(){
		$('#cde_btnCerrarDlgDireccion').click(function() { 
			$('#' + idDialog).dialog('close');
	    });
	}
	
	function btnConfirmacionSi(){
		$('#cde_btnConfirmacionGuardarDireccionSi').click(function(){
			$("#dlgConfirmacion"+ idDialog).dialog("close");
			$("#cde_txtDescripcionTipoDireccion").val($("#cde_cmbTiposDireccion :selected").text());
			$("#cde_txtDescripcionTipoVia").val($("#cde_cmbTipoVia :selected").text());
			$("#cde_txtNombreDepartamento").val($("#cde_cmbDepartamentos :selected").text());
			$("#cde_txtNombreProvincia").val($("#cde_cmbProvincias :selected").text());
			$("#cde_txtNombreDistrito").val($("#cde_cmbDistritos :selected").text());
			var URL = null;
			if (clase =='dialogNuevo'){
				URL = baseURL  + "pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/crear" + claseDireccion;
			}else if (clase =='dialogEditar'){
				URL = baseURL  + "pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/editar" + claseDireccion;
			}			
			$.get(URL, $("#formCreacionDetalleEdicionDireccion"+claseDireccion).serialize(), function(data) {
				if (data.resultado === 0) {
					$('#' + idDialog).dialog('close');
//					mensajeGrowl("success", "Dirección guardada correctamente", "");
					eval(funcionJS);
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionNo(){
		$('#cde_btnConfirmacionGuardarDireccionNo').click(function(){
			$("#dlgConfirmacion"+ idDialog).dialog("close");
		});
	}
	// Public API
	return {
		dialogCreacionDetalleEdicionDireccion: dialogCreacionDetalleEdicionDireccion,
		dialogConfirmacionCreacionDetalleEdicionDireccion: dialogConfirmacionCreacionDetalleEdicionDireccion,
		filtrarCampos:filtrarCampos
	};
})();

$(function(){
//	$("#new_btnAgregarCoordenada").click(function(){
//		  $('#dlgMaps').dialog("open");
//	});
	creacionDetalleEdicionDireccion.filtrarCampos();
	creacionDetalleEdicionDireccion.dialogCreacionDetalleEdicionDireccion();
	creacionDetalleEdicionDireccion.dialogConfirmacionCreacionDetalleEdicionDireccion();
//	$("#btnSeleccionPunto").click(function() {
//		$('#dlgMaps').dialog("close");
//	});
//	dialog('dlgMaps', null, false, 'dialogDetalle');
});
