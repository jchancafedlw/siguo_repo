var busquedaUnidadSupervisada = ( function(){ 
	var path="pages/unidadSupervisada";
	
	var alphaOptions = {
		allowNumeric  : false,
		allowLatin    : true,
		allowUpper    : true,
		allowLower    : false,
		allowCaseless : true,
		allowOtherCharSets : false,
		allowSpace    : true,
		allow		  : 'Ñ'
	 };   
	
	var codigo = {
			allowNumeric  : true,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : false,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : false,
			allow		  : '-'
		 };
	
	var alphaNumOptions = {
			allowNumeric  : true,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : false,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : true
//					forceUpper    : true, 
		};
			
	 var numericOptions = {
		allowMinus   : false,
		allowThouSep : false
	 };
	 
	 function filtrarCampos(){
			$("#txtCodigoOsinerg").numeric(numericOptions);
			$("#txtRho").alphanum(codigo);
			$("#txtPlaca").alphanum(codigo);
			$("#txtRazonSocialPropietario").alphanum(alphaNumOptions);
			$("#txtFullDireccion").alphanum(alphaNumOptions);
		}
	 
	 function filtrarCamposBusquedaAvanzada(){
			$("#baTxtCodigoOsinerg").numeric(numericOptions);
			$("#baTxtNroITF").numeric(numericOptions);
			$("#baTxtNroExpediente").numeric(numericOptions);
			$("#baTxtNroRho").alphanum(codigo);
			
			$("#baTxtPlaca").alphanum(codigo);
			$("#baTxtNumeroDocumento").numeric(numericOptions);
			$("#baTxtRazonSocialPropietario").alphanum(alphaOptions);
			$("#baTxtRazonSocial").alphanum(alphaOptions);
			$("#baTxtFullDireccion").alphanum(alphaNumOptions);
			
		}
			  
	function  crearNuevaUnidadSupervisada(){
		$("#btnNuevaUnidad").click(function(){
			var URL = baseURL +path+"/nuevaUnidadSupervisada";
			$.get(URL,{ index: 0 },function(data){
			    $("#createContainer").html(data);
			});
		});		
	}		
	function limpiarSimple(){
		$("#busquedaSimpleUnidadSuperisada input[type=text]").each(function( index ) {
			  $(this).val("");
		});
		$("#busquedaSimpleUnidadSuperisada select").each(function( index ) {
			  $(this).val("");
			  $(this).trigger("change");
		});
	}	
	function limpiarAvanzado(){
		$("#busquedaAvanzadaUnidadSuperisada input[type=text]").each(function( index ) {
			  $(this).val("");
		});
		$("#busquedaAvanzadaUnidadSuperisada select").each(function( index ) {
			  $(this).val("-1");
		});
	}	
	
	
	function botonesLimpiar(){
		$("#btnLimpiar").click(function(){
			limpiarSimple();
		}); 
		$("#btnBusquedaAvanzadaLimpiar").click(function(){
			limpiarAvanzado();			
		});
	}	
	
		function dialogBusquedaAvanzada(){		
		dialog('dlgBusquedaAvanzada', null, false, 'dialogBusqueda');		
		$("#btnMostrarDlgBusqAvanzada").click(function(){
			$('#dlgBusquedaAvanzada').dialog("open");
		});		
		$("#btnBusquedaRegresar").click(function(){
			$('#dlgBusquedaAvanzada').dialog("close");
		});					
		//carga el dialog para busqueda actividad en arbol
		$("#baTxtActividad").click(function(){
			var URL = baseURL +path+"/busquedaSeleccionActividad";
			$.get(URL,{ index: 0 },function(data){
			    $("#createContainer").html(data);
			});
		});
		/*
		$("#baTxtFullDireccion").autocomplete({
	      source: baseURL +path+"/findDireccionesUnidadAutocomplete",
		  appendTo: "#dlgBusquedaAvanzada",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });		
		$("#baTxtRazonSocialPropietario").autocomplete({
	      source: baseURL +path+"/findRazonSocialPropietario",
		  appendTo: "#dlgBusquedaAvanzada",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });
	    */
		
		$("#btnBusquedaAvanzadaFind").click(function(){
			actualizarGridUnidadesSupervisadasAvanzada();
			
		});
	}	
	
	
	// Private Methods
	function comboDepartamentos(){
		$('#cmbDepartamento').change(
			function() { 
				$.getJSON(baseURL+path+"/findProvincias", {
					idDepartamento : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idProvincia + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#cmbProvincia').html(html);
					html = '<option value="">--Seleccione--</option>';
					$('#cmbDistritos').html(html);
				});
		});
	}
	
	function comboProvincias(){
		$('#cmbProvincia').change(
			function() { 
				$.getJSON(baseURL +path+"/findDistritos", {
					idDepartamento : $("#cmbDepartamento").val(),
					idProvincia : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idDistrito + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#cmbDistrito').html(html);
				});
		});
	}
	
	
	function bacomboDepartamentos(){
		$('#baCmbDepartamento').change(
			function() { 
				$.getJSON(baseURL +path+"/findProvincias", {
					idDepartamento : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idProvincia + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#baCmbProvincia').html(html);
					html = '<option value="">--Seleccione--</option>';
					$('#baCmbDistrito').html(html);
				});
		});
	}
	

	function bacomboProvincias(){
		$('#baCmbProvincia').change(
			function() { 
				$.getJSON(baseURL +path+"/findDistritos", {
					idDepartamento : $("#baCmbDepartamento").val(),
					idProvincia : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idDistrito + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#baCmbDistrito').html(html);
				});
		});
	}
	function botonesBuscar(){
				
		$("#btnBusquedaNormal").click(function(){
			actualizarGridUnidadesSupervisadas();
		});
		
	}	
	
	function mensajeValidaciones(divMsje,id,mensaje){ 
		$("#"+divMsje).show();
		$("#"+divMsje).html(mensaje);
		$("#"+divMsje).addClass("divAlert");
		$('#'+id).focus();	  
		
	}
	function clearDiv(div){
		$("#"+div).show();
		$("#"+div).html("");
		$("#"+div).removeClass("divAlert");
	}
	
	function actualizarGridUnidadesSupervisadasAvanzada(){
		var codigoOsinerg=$("#baTxtCodigoOsinerg").val();
		var nroPlaca=$("#baTxtPlaca").val();
		var registroHidrocarburos=$("#baTxtNroRho").val();
		var razonSocial=$("#baTxtRazonSocialPropietario").val();
		var direccionOperativa=$("#baTxtFullDireccion").val();
		var idDepartamento=$("#baCmbDepartamento").val();
		var idProvincia=$("#bacmbProvincia").val();
		var idDistrito=$("#bacmbDistrito").val();
		var expediente=$("#baTxtNroExpediente").val();
		var nroITF=$("#baTxtNroITF").val();
		var nombreUnidad=$("#baTxtRazonSocial").val();
	    var estadoHidrocarburo=$("#baCmbEstadoRHO").val();
	    var codigoActividad=$("#baTxtCodigoActividad").val();
	    var tipoDoc=$("#baCmbTipoDocumento").val();
	    var nroDoc=$("#baTxtNumeroDocumento").val();
	    
	    
	    if(nroDoc!=""){ 
	    	if(tipoDoc=="-1"){
	    		mensajeValidaciones("mensajeAlerta","baCmbTipoDocumento","Seleccionar Tipo Documento");
	    		
	    	}
	    	else { $('#dlgBusquedaAvanzada').dialog("close");
	    		clearDiv("mensajeAlerta");
	    	}  
	    }else
	    	{
	    	$('#dlgBusquedaAvanzada').dialog("close");
	    	}
		
//		$("#gridUnidadesSupervisadas").jqGrid('setGridParam',{ postData: { codigoOsinerg: codigoOsinerg,nroPlaca:nroPlaca,registroHidrocarburos:registroHidrocarburos,razonSocial:razonSocial,direccionOperativa:direccionOperativa,idDepartamento:idDepartamento,idProvincia:idProvincia,idDistrito:idDistrito
//			,expediente:expediente,nroITF:nroITF, nombreUnidad:nombreUnidad, estadoHidrocarburo:estadoHidrocarburo, actividad:codigoActividad,tipoDoc:tipoDoc,nroDoc:nroDoc} });
//		$("#gridUnidadesSupervisadas").trigger("reloadGrid");
		
		//////////////////////////////////////////////////////////////
		$data = { codigoOsinerg: codigoOsinerg,
				   nroPlaca:nroPlaca,
				   registroHidrocarburos:registroHidrocarburos,
				   razonSocial:razonSocial,
				   direccionOperativa:direccionOperativa,
				   idDepartamento:idDepartamento,
				   idProvincia:idProvincia,
				   idDistrito:idDistrito,
				   expediente:expediente,
				   nroITF:nroITF, 
				   nombreUnidad:nombreUnidad, 
				   estadoHidrocarburo:estadoHidrocarburo, 
				   actividad:codigoActividad,
				   tipoDoc:tipoDoc,
				   nroDoc:nroDoc};
		///////////////////////////////////////////////////////////////
		$.post(baseURL  + path + "/findUnidadSupervisada", $data, function(data) {
			if (data.resultado === 0) {
				$("#gridUnidadesSupervisadas").trigger("reloadGrid");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});		
		
	}
	
	function actualizarGridUnidadesSupervisadas(){
//		alert('actualizarGridUnidadesSupervisadas');
		var codigoOsinerg=$("#txtCodigoOsinerg").val();
		var nroPlaca=$("#txtPlaca").val();
		var registroHidrocarburos=$("#txtRho").val();
		var razonSocial=$("#txtRazonSocialPropietario").val();
		var direccionOperativa=$("#txtFullDireccion").val();
		var idDepartamento=$("#cmbDepartamento").val();
		var idProvincia=$("#cmbProvincia").val();
		var idDistrito=$("#cmbDistrito").val();
		var expediente="";
		var nroITF="";
		var nombreUnidad="";
	    var estadoHidrocarburo="";
	    var codigoActividad="";
	    var tipoDoc="";
	    var nroDoc="";

	    //////////////////////////////////////////////////////////////
		$data = { codigoOsinerg: codigoOsinerg,
				   nroPlaca:nroPlaca,
				   registroHidrocarburos:registroHidrocarburos,
				   razonSocial:razonSocial,
				   direccionOperativa:direccionOperativa,
				   idDepartamento:idDepartamento,
				   idProvincia:idProvincia,
				   idDistrito:idDistrito,
				   expediente:expediente,
				   nroITF:nroITF, 
				   nombreUnidad:nombreUnidad, 
				   estadoHidrocarburo:estadoHidrocarburo, 
				   actividad:codigoActividad,
				   tipoDoc:tipoDoc,
				   nroDoc:nroDoc};
		
		$.post(baseURL  + path + "/findUnidadSupervisada", $data, function(data) {
			if (data.resultado === 0) {
				$("#gridUnidadesSupervisadas").trigger("reloadGrid");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});		
		
//		$("#gridUnidadesSupervisadas").jqGrid('setGridParam',{ postData: { codigoOsinerg: codigoOsinerg,nroPlaca:nroPlaca,registroHidrocarburos:registroHidrocarburos,razonSocial:razonSocial,direccionOperativa:direccionOperativa,idDepartamento:idDepartamento,idProvincia:idProvincia,idDistrito:idDistrito
//			,expediente:expediente,nroITF:nroITF, nombreUnidad:nombreUnidad, estadoHidrocarburo:estadoHidrocarburo, actividad:codigoActividad,tipoDoc:tipoDoc,nroDoc:nroDoc} });
//		$("#gridUnidadesSupervisadas").trigger("reloadGrid");
	}	
	function gridUnidadesSupervisadas(){		 	    
	    			
		var colNames = ['Id', 'CÓDIGO OSINERGMIN','REGISTRO DE HIDROCARBURO', 'PLACA', 'ACTIVIDAD', 'RAZÓN SOCIAL','DIRECCION OPERATIVA'];
	    var colModel = [
	        { name : "idUnidadSupervisada", width : 20, sortable : false, hidden:true, align : "center" },
			{ name : "codigoOsinergmin", width : 100, sortable : false, align : "center" },
			{ name : "nroRegistroHidrocarburo", width : 100, sortable : false, align : "center" },
			{ name : "nroPlaca", width : 50, sortable : false, align : "left" },
			{ name : "actividad", width : 300, sortable : false, align : "left" },
			{ name : "razonSocial", width : 150, sortable : false, align : "left" },
			{ name : "direccion", width : 150, sortable : false, align : "left" }
	    ];

	    var url = baseURL +path+"/find";
	    var grid = jqgridRemote("gridUnidadesSupervisadas", true, 10, colNames, colModel, url, null, "indice", "Unidad Supervisada", null);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){
				fila = grid.getRowData(rowid);
				$("#linkVerUnidadSupervisada").attr('onClick', "busquedaUnidadSupervisada.verUnidadSupervisada("+fila.idUnidadSupervisada+")");
	        	$("#linkEditarUnidadSupervisada").attr('onClick', "busquedaUnidadSupervisada.editarUnidadSupervisada("+fila.idUnidadSupervisada+")");
			} } );
		$('#contextMenuUnidadesSupervisadas').puicontextmenu({  
	    	   target:$('#gridUnidadesSupervisadas')  
	    });	    
	}	
	function verUnidadSupervisada(idUnidadSupervisada){
		redir(baseURL+"pages/unidadSupervisada/detalle?unidadSupervisada="+idUnidadSupervisada);
//		if(idUnidadSupervisada%2==0){
//			redir(baseURL+"pages/unidadSupervisada/detalle?unidadSupervisada=2");
//		}else{
//			redir(baseURL+"pages/unidadSupervisada/detalle?unidadSupervisada=1");
//		}
	}	
	function editarUnidadSupervisada(idUnidadSupervisada){
		redir(baseURL+"pages/unidadSupervisada/editar?unidadSupervisada="+idUnidadSupervisada);
//		if(idUnidadSupervisada%2==0){
//			redir(baseURL+"pages/unidadSupervisada/editar?unidadSupervisada=2");
//		}else{
//			redir(baseURL+"pages/unidadSupervisada/editar?unidadSupervisada=1");
//		}
	}	
	function formularioBusqueda(){
		/*$("#txtFullDireccion").autocomplete({
	      source: baseURL +"pages/unidadSupervisada//findDireccionesUnidadAutocomplete",
//	      appendTo: "#dialogNuevoCertificado",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });
		$("#txtRazonSocialPropietario").autocomplete({
	      source: baseURL +"pages/unidadSupervisada//findRazonSocialPropietario",
//		      appendTo: "#dialogNuevoCertificado",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });*/
	}	
	function trazabilidad(){
		$("#btnTrazabilidad").click(function(){
			if(idUnidadSupervisada == -1){
				mensajeGrowl("error", "Error", "Debe seleccionar una Unidad Supervisada");
			}else{
				redir(baseURL+"pages/unidadSupervisada/trazabilidad?unidadSupervisada="+idUnidadSupervisada);
			}
		});		
	}	
	
	function obtenerUnidadSupervisada(rowd_id){
		idUnidadSupervisada = rowd_id;
	}
        	
	return {
		gridUnidadesSupervisadas: gridUnidadesSupervisadas,
		botonesLimpiar: botonesLimpiar,
		dialogBusquedaAvanzada: dialogBusquedaAvanzada,
		botonesBuscar: botonesBuscar,
		crearNuevaUnidadSupervisada : crearNuevaUnidadSupervisada,
		verUnidadSupervisada: verUnidadSupervisada,
		editarUnidadSupervisada: editarUnidadSupervisada,
		formularioBusqueda: formularioBusqueda,
		comboDepartamentos:comboDepartamentos,
		bacomboDepartamentos:bacomboDepartamentos,
		comboProvincias:comboProvincias,
		bacomboProvincias:bacomboProvincias,
		formularioBusqueda: formularioBusqueda,	
		trazabilidad:trazabilidad,
		obtenerUnidadSupervisada:obtenerUnidadSupervisada,
		filtrarCampos:filtrarCampos,
		filtrarCamposBusquedaAvanzada:filtrarCamposBusquedaAvanzada

	};		
})();
$(function(){		
	busquedaUnidadSupervisada.gridUnidadesSupervisadas();
	busquedaUnidadSupervisada.botonesLimpiar();
	busquedaUnidadSupervisada.dialogBusquedaAvanzada();
	busquedaUnidadSupervisada.botonesBuscar();
	busquedaUnidadSupervisada.crearNuevaUnidadSupervisada(); 
	busquedaUnidadSupervisada.formularioBusqueda();		
	busquedaUnidadSupervisada.comboDepartamentos();
	busquedaUnidadSupervisada.bacomboDepartamentos();
	busquedaUnidadSupervisada.comboProvincias();
	busquedaUnidadSupervisada.bacomboProvincias();
	busquedaUnidadSupervisada.filtrarCampos();
	busquedaUnidadSupervisada.filtrarCamposBusquedaAvanzada();
    busquedaUnidadSupervisada.trazabilidad();
	
});