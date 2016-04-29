var creacionDetalleEdicionCoordenada = ( function(){
	// Private variables / properties
	var idDialog = $('#idDialogCreacionDetalleEdicionCoordenada').val();
	var titulo = $('#tituloDialogCreacionDetalleEdicionCoordenada').val();
	var clase = $('#claseDialogCreacionDetalleEdicionCoordenada').val();
	var funcionJS = $('#listenerJsDialogCreacionDetalleEdicionCoordenada').val();
	var claseDireccion = $('#claseDireccion').val();
	var direccionCompleta = $('#direccionCompleta').val();
//	var path ="pages/unidadSupervisada";
	
	
	// Public Methods
	function dialogCreacionDetalleEdicionCoordenada(){		
		btnGuardarCoordenada();
		btnCerrar();
		if (clase === 'dialogDetalle'){
			$('#'+idDialog+' table tr td input').attr('disabled','disabled');
			$('#'+idDialog+' table tr td select').attr('disabled','disabled');
			$('#'+idDialog+' table tr td textarea').attr('disabled','disabled');
			$('#cde_btnGuardarCoordenada').hide();
		}		
		dialog(idDialog, titulo, true, clase);				
		$('#'+idDialog).on("dialogclose", function(event, ui) {
			$(this).dialog("destroy");
			$(this).remove();
			$("#dlgConfirmacion" + idDialog).dialog("destroy");
			$("#dlgConfirmacion" + idDialog).remove();		
		});									
		googleMap();
	}
	
	function btnGuardarCoordenada(){
		$("#cde_btnGuardarCoordenada").click(function(){
			var validar;
			validar = $('#formCreacionDetalleEdicionCoordenadaDireccion'+claseDireccion).validateAllForm("#divMensajeValidacionCoordenadaDireccionEmpresa"+claseDireccion);
			if(validar){
				$("#dlgConfirmacion" + idDialog +" #mensaje").html("¿Esta seguro de guardar la dirección?");
				$("#dlgConfirmacion" + idDialog).dialog("open");
			}	
			return false;
		});
	}
	
	function btnCerrar(){
		$("#cde_btnCancelarCoordenada").click(function(){			
			$("#"+idDialog).dialog("close");	
			return false;
		});
	}

	function btnConfirmacionSi(){
		$('#cde_btnConfirmacionGuardarDireccionSi').click(function(){
			$("#dlgConfirmacion"+ idDialog).dialog("close");
			var URL = null;
			if (clase =='dialogNuevo'){				
				URL = baseURL  + "pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/crearCoordenada" + claseDireccion;
			}else if (clase =='dialogEditar'){
				URL = baseURL  + "pages/mantenimiento/direcciones/dialog/creacionDetalleEdicion/editarCoordenada" + claseDireccion;
			}						
			$.get(URL, $("#formCreacionDetalleEdicionCoordenadaDireccion"+claseDireccion).serialize(), function(data) {
				if (data.resultado === 0) {
					$('#' + idDialog).dialog('close');					
					eval(funcionJS);
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	
	function dialogConfirmacionCreacionDetalleEdicionCoordenada(){
		btnConfirmacionSi();
		btnConfirmacionNo();
		dialog('dlgConfirmacion'+ idDialog, null, false, 'dialogConfirmacion');
	}
	
	function btnConfirmacionNo(){		
		$('#cde_btnConfirmacionGuardarDireccionNo').click(function(){			
			$("#dlgConfirmacion"+ idDialog).dialog("close");			
		});		
	}
	
	//private methods
	function googleMap(){
		var geocoder = new google.maps.Geocoder();
		var address= $("#cde_coordenada_precarga_coordenada").val();		
		geocoder.geocode( { 'address': address}, function(results, status) {
		    if (status == google.maps.GeocoderStatus.OK) {			    	
		    	pintarMapa(results[0].geometry.location.lat(), results[0].geometry.location.lng());		    			     
		    } else {		        
		        var latitud2 = ($("#cde_coordenada_latitud").val() != "") ? $("#cde_coordenada_latitud").val() :-12.048584624181858;
				var longitud2 = ($("#cde_coordenada_longitud").val() != "") ? $("#cde_coordenada_longitud").val() : -77.03108355402946;
		        pintarMapa(latitud2,longitud2);		        
		    }
		});
	}
	
	function pintarMapa(latitud, longitud){
		var $latitud = latitud;
		var $longitud = longitud;					
		var $mapProp = { center:new google.maps.LatLng($latitud,$longitud),
						 zoom:15,
						 mapTypeId:google.maps.MapTypeId.ROADMAP
			  		   };		
		var $map = new google.maps.Map(document.getElementById("googleMap") ,$mapProp);
		var $marker = new google.maps.Marker({ map: $map});
		var $infowindow =new google.maps.InfoWindow();
		if($latitud!="" && $longitud!="" && $latitud!=-6.000000000000001 && $longitud!=-77.66666699999996 ){
			var $initPos = new google.maps.LatLng($latitud, $longitud);
			$marker.setPosition($initPos);
			setMarker($initPos, $marker, $infowindow, $map);
		}
		else
		{
			var address="PERU "+direccionCompleta;
			var geocoder = new google.maps.Geocoder();
			  geocoder.geocode( { 'address': address}, function(results, status) {
			    if (status == google.maps.GeocoderStatus.OK) {
			      $map.setCenter(results[0].geometry.location);
			      $marker = new google.maps.Marker({
			          map: $map,
			          position: results[0].geometry.location
			      });
			    }
			  });
		}
		if(clase !== 'dialogDetalle'){
			google.maps.event.addListener($map, 'click', function(event) {
				var location1 = event.latLng;
				setMarker(location1, $marker, $infowindow, $map);
				$("#cde_coordenada_latitud").val(location1.lat());
				$("#cde_coordenada_longitud").val(location1.lng());
			});
		}		
		google.maps.event.addListener($marker,'click',function() {
			$infowindow.close();
			$infowindow.open($map,$marker);
			$map.setZoom(15);
			$map.setCenter($marker.getPosition());			
	    });	
	}
	
	function setMarker(position, marker, infowindow, map){
		marker.setPosition(position);
		infowindow.setContent('Latitud: ' + position.lat() +'<br>Longitud: ' + position.lng());
		infowindow.open(map,marker);
	}
	
	// Public API
	return {
		dialogCreacionDetalleEdicionCoordenada: dialogCreacionDetalleEdicionCoordenada,
		dialogConfirmacionCreacionDetalleEdicionCoordenada: dialogConfirmacionCreacionDetalleEdicionCoordenada
	};
})();

$(function(){
	
	creacionDetalleEdicionCoordenada.dialogCreacionDetalleEdicionCoordenada();
	creacionDetalleEdicionCoordenada.dialogConfirmacionCreacionDetalleEdicionCoordenada();
});
