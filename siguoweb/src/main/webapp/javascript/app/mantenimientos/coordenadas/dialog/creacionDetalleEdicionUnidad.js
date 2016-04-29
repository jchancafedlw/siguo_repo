var creacionDetalleEdicionCoordenadaUnidad = ( function(){
	// Private variables / properties
//	var idDialog = $('#idDialogCreacionDetalleEdicionDireccion').val();
	var titulo = $('#tituloDialogCreacionDetalleEdicionCoordenada').val();
	var clase = $('#claseDialogCreacionDetalleEdicionCoordenada').val();
//	var funcionJS = $('#listenerJsDialogCreacionDetalleEdicionDireccion').val();
//	var claseDireccion = $('#claseDireccion').val();
	var path ="pages/unidadSupervisada";
	
	
//	// Public Methods
//	function dialogCreacionDetalleEdicionCoordenada(){	
//		if (clase === 'dialogDetalle'){
//			$('#dlgCoordenadaDirUnidadSup'+' table tr td input').attr('disabled','disabled');
//			$('#dlgCoordenadaDirUnidadSup'+' table tr td select').attr('disabled','disabled');
//			$('#dlgCoordenadaDirUnidadSup'+' table tr td textarea').attr('disabled','disabled');
//			$('#cde_btnGuardarCoordenada').hide();
//		}
//		dialog("dlgCoordenadaDirUnidadSup", titulo, true, "dialogNuevo");				
//		$('#dlgCoordenadaDirUnidadSup').on("dialogclose", function(event, ui) {
//			$(this).dialog("destroy");
//			$(this).remove();
//			$("#dlgCoordenadaMaps").dialog("destroy");
//			$("#dlgCoordenadaMaps").remove();
////			$("#dlgConfirmacion" + idDialog).dialog("destroy");
////			$("#dlgConfirmacion" + idDialog).remove();
//		});
//		
//		$("#cde_btnGuardarCoordenada").click( mantenimientoUnidad.modificarCoordenadaXY);
//		
//				
//		$("#cde_btnCancelarCoordenada").click(function(){
//			$("#dlgCoordenadaDirUnidadSup").dialog("close");
//		});
//
//		googleMap();
//	}
//	
	
		
	
//	//private methods
//	function googleMap(){
//		alert('googleMap Unidad');
//		var $mapProp = { center:new google.maps.LatLng(-12.048584624181858,-77.03108355402946),
//						 zoom:15,
//						 mapTypeId:google.maps.MapTypeId.ROADMAP
//			  		   };		
//		var $map = new google.maps.Map(document.getElementById("googleMapUnidad") ,$mapProp);
//		var $marker = new google.maps.Marker({ map: $map});
//		var $infowindow =new google.maps.InfoWindow();
//		var $latitud = $("#cde_coordenada_latitud").val();
//		var $longitud = $("#cde_coordenada_longitud").val();
//		if($latitud!="" && $longitud!=""){
//			var $initPos = new google.maps.LatLng($latitud,$longitud);
//			$marker.setPosition($initPos);
//			setMarker($initPos, $marker, $infowindow, $map);
//		}
//		if(clase !== 'dialogDetalle'){
//			google.maps.event.addListener($map, 'click', function(event) {
//				var location1 = event.latLng;
//				setMarker(location1, $marker, $infowindow, $map);
//				$("#cde_coordenada_latitud").val(location1.lat());
//				$("#cde_coordenada_longitud").val(location1.lng());
//			});
//		}		
//		google.maps.event.addListener($marker,'click',function() {
//			$infowindow.close();
//			$infowindow.open($map,$marker);
//			$map.setZoom(15);
//			$map.setCenter($marker.getPosition());			
//	    });				
//	}
//	
//	function setMarker(position, marker, infowindow, map){
//		marker.setPosition(position);
//		infowindow.setContent('Latitud: ' + position.lat() +'<br>Longitud: ' + position.lng());
//		infowindow.open(map,marker);
//	}
	
//	function dialogConfirmacionCreacionDetalleEdicionDireccion(){
//		btnConfirmacionSi();
//		btnConfirmacionNo();
//		dialog('dlgConfirmacion'+ idDialog, null, false, 'dialogConfirmacion');
//	}
			
//	function btnGuardarDireccion(){
//		$('#cde_btnGuardarDireccion').click(function() {
//			//TODO VALIDAR!!!
//			$("#dlgConfirmacion" + idDialog +" #mensaje").html("Esta seguro de guardar la dirección?");
//			$("#dlgConfirmacion" + idDialog).dialog("open");
//	    });
//	}
	
//	function btnCerrar(){
//		$('#cde_btnCerrarDlgDireccion').click(function() { 
//			$('#' + idDialog).dialog('close');
//	    });
//	}
	
//	function btnConfirmacionSi(){
//		$('#cde_btnConfirmacionGuardarDireccionSi').click(function(){
//			$("#dlgConfirmacion"+ idDialog).dialog("close");
//			$("#cde_txtDescripcionTipoVia").val($("#cde_cmbTipoVia :selected").text());
//			$("#cde_txtNombreDepartamento").val($("#cde_cmbDepartamentos :selected").text());
//			$("#cde_txtNombreProvincia").val($("#cde_cmbProvincias :selected").text());
//			$("#cde_txtNombreDistrito").val($("#cde_cmbDistritos :selected").text());
//			var URL = null;
//			if (clase =='dialogNuevo'){
//				URL = baseURL  + "pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/crear" + claseDireccion;
//			}else if (clase =='dialogEditar'){
//				URL = baseURL  + "pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/editar" + claseDireccion;
//			}
//			$.get(URL, $("#formCreacionDetalleEdicionDireccion").serialize(), function(data) {
//				if (data.resultado === 0) {
//					$('#' + idDialog).dialog('close');
//					mensajeGrowl("success", "Dirección guardada correctamente", "");
//					eval(funcionJS);
//				} else {
//					mensajeGrowl("error", "Error", data.mensaje);
//				}
//			});	
//		});
//	}
//	function btnConfirmacionNo(){
//		$('#cde_btnConfirmacionGuardarDireccionNo').click(function(){
//			$("#dlgConfirmacion"+ idDialog).dialog("close");
//		});
//	}
	// Public API
	return {
		dialogCreacionDetalleEdicionCoordenada: dialogCreacionDetalleEdicionCoordenada,
//		dialogConfirmacionCreacionDetalleEdicionDireccion: dialogConfirmacionCreacionDetalleEdicionDireccion
	};
})();

$(function(){
	
	creacionDetalleEdicionCoordenadaUnidad.dialogCreacionDetalleEdicionCoordenada();
//	creacionDetalleEdicionDireccion.dialogConfirmacionCreacionDetalleEdicionDireccion();

//	$("#new_btnAgregarCoordenada").click(function(){
//		  $('#dlgMaps').dialog("open");
//	});
//	$("#btnSeleccionPunto").click(function() {
//		$('#dlgMaps').dialog("close");
//	});
//	dialog('dlgMaps', null, false, 'dialogDetalle');
});
