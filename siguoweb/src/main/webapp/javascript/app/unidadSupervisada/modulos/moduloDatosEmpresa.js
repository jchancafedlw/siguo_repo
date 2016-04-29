var moduloDatosEmpresa = ( function(){
	// Private variables / properties
	var path ="pages/unidadSupervisada";
	var pathMod = "/moduloDatosEmpresa";
	
	var observerGrid = new ObserverObject();
	// Public Methods
//	function dialogHistorialEmpresa(){
//		procesarGridHistorialEmpresaSupervisada();
//		dialog('dialogHistorialEmpresa', null, false, 'dialogDetalle');
//	}
	
	var numericOptions = {
		allowMinus   : false,
	    allowThouSep : false
	};
	
	var numericOnlyOptions = {
			  allowMinus   : false,
		      allowThouSep : false,
		      allowDecSep  : false
		  };
	
	function filtrarCampos(){
		$("#aucNumeroDocumento").numeric(numericOnlyOptions);
		$("#aucNumeroDocumento").attr('maxlength','11');
		
		$("#rdDni").click(function(){
			$("#aucNumeroDocumento").val("");
			$("#aucNumeroDocumento").attr('maxlength','8');
		});	
		
		$("#rdRuc").click(function(){
			$("#aucNumeroDocumento").val("");
			$("#aucNumeroDocumento").attr('maxlength','11');
		});	
	}
	

	
	
	function fieldsetEmpresa(){
		filtrarCampos();
		fieldsetBusquedaEmpresa();
		fieldsetNuevaEmpresa();
		procesarGridEmpresaSupervisada();
		btnNuevaDireccionEmpresa();
		procesarGridDireccionesEmpresa();
		btnNuevoRepresentanteLegal();
		procesarGridRepresentantesLegales();
		dialogEliminarDireccionEmpresa();
		dialogEliminarRepresentanteLegal();
	}
	function verHistorial(){
//		$('#dialogHistorialEmpresa').dialog("open");
	}
	function verEmpresa(index){
		var URL = baseURL + path + pathMod +"/openDialogDetalleEmpresa";
		$.get(URL,{ index: index },function(data){
		    $("#containerDlgCreacionDetalleEdicionEmpresa").html(data);
		});
	}
	function editarEmpresa(index){
		var URL = baseURL + path + pathMod +"/openDialogEdicionEmpresa";
		$.get(URL,{ index: index },function(data){
		    $("#containerDlgCreacionDetalleEdicionEmpresa").html(data);
		});
	}
	function verDireccionEmpresa(index){
		var URL = baseURL + path + pathMod +"/openDialogDetalleDireccionEmpresa";
		$.get(URL,{ index: index },function(data){
		    $("#containerDlgCreacionDetalleEdicionDireccion").html(data);
		});
	}
	function editarDireccionEmpresa(index){
		var URL = baseURL + path + pathMod +"/openDialogEdicionDireccionEmpresa";
		$.get(URL,{ index: index },function(data){
		    $("#containerDlgCreacionDetalleEdicionDireccion").html(data);
		});
	}
	function eliminarDireccionEmpresa(index){
		$("#dcede_idDireccion").val(index);
		$("#dialogConfirmacionEliminarDireccionEmpresa").dialog("open");		
	}
	function verRepresentanteLegal(index){
		var URL = baseURL + path + pathMod + "/openDialogDetalleRepresentanteLegal";
		$.get(URL,{ index: index },function(data){
		    $("#containerDlgCreacionDetalleEdicionRepresentanteLegal").html(data);
		});
	}
	function editarRepresentanteLegal(index){
		var URL = baseURL + path + pathMod + "/openDialogEdicionRepresentanteLegal";
		$.get(URL,{ index: index },function(data){
		    $("#containerDlgCreacionDetalleEdicionRepresentanteLegal").html(data);
		});
	}
	function eliminarRepresentanteLegal(index){
		$("#dcerl_idRepresentante").val(index);
		$("#dialogConfirmacionEliminarRepresentanteLegal").dialog("open");
	}		
	
	function listenerDlgBusquedaEmpresa(){		
//		var postData = {actividad:actividadConfiguracion.idActividad};
		var postData = {};
		//alert("listenerDlgBusquedaEmpresa"+ baseURL  + path + pathMod +"/crearEmpresa");		
		$.get(baseURL  + path + pathMod +"/crearEmpresa", postData, function(data) {
			if (data.resultado === 0) {
				//eog
//				mensajeGrowl("success", "Empresa ingresada correctamente", "");
				$("#gridEmpresaSupervisada").trigger("reloadGrid");
				$("#gridDireccionesEmpresa").trigger("reloadGrid");
				$("#gridRepresentantesLegal").trigger("reloadGrid");
				$("#du_nombreComercial").val(data.nombreComercial);
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
			//EOG
			cdeUnidadSupervisada.isEmpresaValida();
		});	
	}
	function listenerDlgEdicionEmpresa(){
		$.get(baseURL + path + pathMod +"/editarEmpresa", null, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success", "Empresa ingresada correctamente", "");
				$("#gridEmpresaSupervisada").trigger("reloadGrid");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});	
	}	
	function listenerDlgNuevaDireccionEmpresa(){
		$.get(baseURL + path + pathMod + "/crearDireccionEmpresa", null, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success", "Dirección ingresada correctamente", "");
				$("#gridDireccionesEmpresa").trigger("reloadGrid");				
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
			//EOG
			cdeUnidadSupervisada.isEmpresaValida();
		});	
	}
	function listenerDlgEdicionDireccionEmpresa(){
		$.get(baseURL + path + pathMod + "/editarDireccionEmpresa", null, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success", "Dirección ingresada correctamente", "");
				$("#gridDireccionesEmpresa").trigger("reloadGrid");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});	
	}
	function listenerDlgNuevoRepresentanteLegal(){
		$.get(baseURL + path + pathMod + "/crearRepresentanteLegal", null, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success", "Representante legal ingresado correctamente", "");
				$("#gridRepresentantesLegal").trigger("reloadGrid");				
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
			//EOG
			cdeUnidadSupervisada.isEmpresaValida();
		});	
	}
	function listenerDlgEdicionRepresentanteLegal(){
		$.get(baseURL + path + pathMod + "/editarRepresentanteLegal", null, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success", "Representante legal ingresado correctamente", "");
				$("#gridRepresentantesLegal").trigger("reloadGrid");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});	
	}
	
	function listenerDlgNuevaCoordenadaDireccionEmpresa(){		
		$.get(baseURL + path + pathMod + "/crearCoordenadaDireccionEmpresa", null, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success", "Coordenada ingresada correctamente", "");
				$("#gridDireccionesEmpresa").trigger("reloadGrid");
				$("#containerDlgCreacionDetalleEdicionCoordenada").empty();
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	
	function listenerDlgEdicionCoordenadaDireccionEmpresa(){		
		$.get(baseURL + path + pathMod + "/editarCoordenadaDireccionEmpresa", null, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success", "Coordenada ingresada correctamente", "");
				$("#gridDireccionesEmpresa").trigger("reloadGrid");
				$("#containerDlgCreacionDetalleEdicionCoordenada").empty();
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	
	function modificarCoordenadaXY(latitud,longitud){
		alert("modificarCoordenadaXY");	
		var indice = $('#cde_indice').val();
			var latitud= $("#cde_coordenada_latitud").val();
			var longitud= $("#cde_coordenada_longitud").val();		
			$.get( baseURL + path + pathMod + "/editarCoordenadasDireccionEmpresa?coordenadaX="+latitud+"&coordenadaY="+longitud+"&indice="+indice, function(data) {
				if (data.resultado === 0) {
					mensajeGrowl("success", "Dirección ingresada correctamente", "");
					$("#gridDireccionesEmpresa").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});
			 $("#dlgCoordenadaDirEmpSup").dialog('close');
	
		}	 
	// Private Methods
	function dialogEliminarDireccionEmpresa(){
		$('#dialogConfirmacionEliminarDireccionEmpresa').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
		$('#dialogConfirmacionEliminarDireccionEmpresa #dcede_btnConfirmacionSi').click(function(){			
			$("#dialogConfirmacionEliminarDireccionEmpresa").dialog("close");			
			$data = {indice: $("#dcede_idDireccion").val()};
			$.post(baseURL + path + pathMod + "/eliminarDireccionEmpresa", $data, function(data) {
				if (data.resultado === 0) {					
					mensajeGrowl("info", "Registro eliminado correctamente", "");
					$("#gridDireccionesEmpresa").trigger("reloadGrid");						
				} else {
					mensajeGrowl("error", "Error", "error");
				}	
				//eog
				cdeUnidadSupervisada.isEmpresaValida();
			}); 										
		});
		$('#dialogConfirmacionEliminarDireccionEmpresa #dcede_btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionEliminarDireccionEmpresa").dialog("close");
		});
	}
	
	function dialogEliminarRepresentanteLegal(){
		$('#dialogConfirmacionEliminarRepresentanteLegal').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
		$('#dialogConfirmacionEliminarRepresentanteLegal #dcerl_btnConfirmacionSi').click(function(){			
			$("#dialogConfirmacionEliminarRepresentanteLegal").dialog("close");			
			$data = {indice: $("#dcerl_idRepresentante").val()};
			$.post(baseURL + path + pathMod + "/eliminarRepresentanteLegal", $data, function(data) {
				if (data.resultado === 0) {
					mensajeGrowl("info", "Registro eliminado correctamente", "");
					$("#gridRepresentantesLegal").trigger("reloadGrid");					
				} else {
					mensajeGrowl("error", "Error", "error");
				}
				//eog
				cdeUnidadSupervisada.isEmpresaValida();
			}); 										
		});
		$('#dialogConfirmacionEliminarRepresentanteLegal #dcerl_btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionEliminarRepresentanteLegal").dialog("close");
		});
	}
	
	function procesarGridHistorialEmpresaSupervisada(){
		var listaHistorialEmpresas = [
	      {tipoIdentificacion: "RUC", numeroIdentificacion: "20107474114",razonSocialYNombreCompleto: "ZETA GAS",usuarioModificacion: "SQUITO", fechaModificacion:"20/03/2014"},
	      {tipoIdentificacion: "RUC", numeroIdentificacion: "20147485140",razonSocialYNombreCompleto: "SOLGAS",usuarioModificacion: "GSANCHEZ", fechaModificacion:"10/11/2013"},
	      {tipoIdentificacion: "RUC", numeroIdentificacion: "20666474151",razonSocialYNombreCompleto: "PECSA GAS",usuarioModificacion: "SQUITO", fechaModificacion:"15/10/2011"},
	      {tipoIdentificacion: "RUC", numeroIdentificacion: "20488474178",razonSocialYNombreCompleto: "LIMA GAS",usuarioModificacion: "GSANCHEZ", fechaModificacion:"06/03/2010"}];
		var colNames = ['Tipo','Número Documento','Razón Social','Usuario','Fecha'];
		var colModel = [
	        {name:"tipoIdentificacion", width:40, sortable:false, hidden:false, align:"rigth"},
			{name:"numeroIdentificacion", width:80, sortable:false, hidden:false, align:"center"},
			{name:"razonSocialYNombreCompleto", width:250, sortable:false, hidden:false, align:"rigth"},
			{name:"usuarioModificacion", width:150, sortable:false, hidden:false, align:"rigth"},
			{name:"fechaModificacion", width:50, sortable:false, hidden:false, align:"center"}
		];
		var grid = jqgridLocal("gridHistorialEmpresaSupervisada", true, 5, colNames, colModel, listaHistorialEmpresas, null, "");
	}
	function fieldsetBusquedaEmpresa(){
		btnBuscarEmpresa();
		aucNumeroDocumento();
	}
	function fieldsetNuevaEmpresa(){
		btnNuevaEmpresa();
	}
	function btnBuscarEmpresa(){
		$("#btnBuscarEmpresa").click(function(){
			var URL = baseURL + path + pathMod +"/openDialogBusquedaEmpresa";
		    $.get(URL,function(data){
			    $("#containerDlgBusquedaEmpresa").html(data);
			});	
		});	
	}
	function seleccionarYenviarEmpresaSupervisada(rowid){
	    $.getJSON(baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusqueda/selectEmpresaSupervisada", {
	    	idEmpresaSupervisada : rowid,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {				
				listenerDlgBusquedaEmpresa();
				var idDialog = $('#idDialogBusquedaEmpresaSupervisada').val();
				$("#" + idDialog).dialog('close');								
			} else {
				
			}
		});
	}
	function aucNumeroDocumento(){
		$("input:radio[name=tipoDocumento]").click(function() {
		    $("#aucNumeroDocumento" ).autocomplete("option", "source", baseURL + path + pathMod +"/findEmpresasSupervisadasByDocument?tipoIdentificacion="+$(this).val());
		});
		$("#aucNumeroDocumento").autocomplete({
		    source: baseURL + path + pathMod +"/findEmpresasSupervisadasByDocument?tipoIdentificacion=RUC",
//		    appendTo: "#aucNumeroDocumento",
		    minLength: 1,
		    select: function( event, ui ) {
		    	seleccionarYenviarEmpresaSupervisada(ui.item.idEmpresaSupervisada);		    	
//		    	//ui.item.idEmpresaSupervisada		    	
//		    	var item = ui.item.label;
//		    	var index1 = item.indexOf("-");
//		    	var codigoTipoDoc = item.substring(0,index1);
//		    	var index2 = item.indexOf(" ",index1+2);
//		    	var numeroDoc = item.substring(index1+2,index2);
//		    	var nombreCompleto = item.substring(index2,item.length);
		    	
//		    	$.getJSON(baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusqueda/selectEmpresaSupervisada", {
//			    	idEmpresaSupervisada : ui.item.idEmpresaSupervisada,
//					ajax : 'true'
//				}, function(data) {
//					if (data.resultado === 0) {
////						var funcionJS = $('#listenerJsDialogBusquedaEmpresaSupervisada').val();				
////						alert("funcionJS: "+funcionJS);
////						eval(funcionJS);						
////						var idDialog = $('#idDialogBusquedaEmpresaSupervisada').val();
////						$("#" + idDialog).dialog('close');
//						mensajeGrowl("success", "Empresa ingresada correctamente", "");
//						$("#gridEmpresaSupervisada").trigger("reloadGrid");
//						$("#gridDireccionesEmpresa").trigger("reloadGrid");
//						$("#gridRepresentantesLegal").trigger("reloadGrid");
//						$("#du_nombreComercial").val(data.nombreComercial);
//					} else {
//						mensajeGrowl("error", "Error", data.mensaje);
//					}
//				});
		    	
//		    	$.get(baseURL  + path + pathMod +"/buscarEmpresaSunat", 
//		    			{codigoTipoDoc: codigoTipoDoc, numeroDoc:numeroDoc, nombreCompleto:nombreCompleto}, 
//		    			function(data) {
//					if (data.resultado === 0) {
//						$("#txtNumeroDocumento").val("");
//						mensajeGrowl("success", "Empresa ingresada correctamente", "");
//						$("#gridEmpresaSupervisada").trigger("reloadGrid");
//						$("#gridDireccionesEmpresa").trigger("reloadGrid");
//						$("#gridRepresentantesLegal").trigger("reloadGrid");
//						$("#du_nombreComercial").val(data.nombreComercial);
//					} else {
//						mensajeGrowl("error", "Error", data.mensaje);
//					}
//				});	
		    }
		}).data( "ui-autocomplete" )._renderItem = function( ul, item ) {
	      return $( "<li>" )
	        .append( "<a>" + item.descTipoDocumento + " - " + item.numeroDocumento + " " + item.nombreCompleto +"</a>" )
	        .appendTo( ul );
	    };
	}
	function btnNuevaEmpresa(){
		$("#btnNuevaEmpresa").click(function(){
			var fuente = $("input:radio[name=fuente]:checked").val();
			if (fuente === 'SUNAT/RENIEC'){
				var URL = baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusquedaSunat";
				$.get(URL,{ index: 0 },function(data){
					$("#containerDlgBusquedaSunat").html(data);
				});
			}else if (fuente === 'Manual'){
				var URL = baseURL + path + pathMod +"/openDialogNuevaEmpresa?fuente=MA";
			    $.get(URL,function(data){
				    $("#containerDlgCreacionDetalleEdicionEmpresa").html(data);
				});
			}
		});
	}
	function procesarGridEmpresaSupervisada(){
		var colNames = ['Tipo Documento','Número Documento','Razón Social','Nombre Comercial','Tipo Persona','Activo','Editable'];
		var colModel = [
	        {name:"tipoDocumentoIdentidad.codigo", width:150, sortable:false, hidden:false, align:"center"},
			{name:"nroIdentificacion", width:100, sortable:false, hidden:false, align:"center"},
			{name:"razonSocialYNombreCompleto", width:250, sortable:false, hidden:false, align:"rigth" },
			{name:"nombreComercial", width:170, sortable:false, hidden:false, align:"rigth"},
//			{name:"empresa.ciiuPrincipal", width:50, sortable:false, hidden:false, align:"center"},
			{name:"descripcionTipoEmpresa", width:60, sortable:false, hidden:false, align:"rigth"},
			{name:"estado", width:50, sortable:false, hidden:true, align:"center"},
			{name:"editable", width:50, sortable:false, hidden:true, align:"center"}
		];
		//alert("procesarGridEmpresaSupervisada: "+)
		var url = baseURL + path + pathMod +"/findEmpresas";
		var grid = jqgridRemote("gridEmpresaSupervisada", false, null, colNames, colModel, url, null, "idEmpresaSupervisada", "", habilitarBotonesDatosEmpresa);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){ 
				var page = grid.getGridParam('page');
	        	var rows = grid.getGridParam('rowNum');
	        	var index = ((page-1)*rows) + iRow - 1;
	        	fila = grid.getRowData(rowid);
	        	if("1"==fila.editable){
	        		$("#linkEditarEmpresa").parent().show();
	        	}else{
	        		$("#linkEditarEmpresa").parent().hide();
	        	}
//	        	$("#linkVerHistorialEmpresa").attr('onClick', "moduloDatosEmpresa.verHistorial()");
	        	$("#linkVerEmpresa").attr('onClick', "moduloDatosEmpresa.verEmpresa("+index+")");
	        	$('#linkEditarEmpresa').attr('onClick', "moduloDatosEmpresa.editarEmpresa("+index+")"); 
			} } );
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}else{
		        		observerGrid.notify(this.id);
		        	}
		        } 
			} 
		);
		$('#contextMenuEmpresaSupervisada').show();
		$('#contextMenuEmpresaSupervisada').puicontextmenu({  
	    	   target:$('#gridEmpresaSupervisada')  
	    });		
		//////////////
		//registrar objeto
		observerGrid.register("gridEmpresaSupervisada",grid,"resetSelection");
		//////////////
	}
	function btnNuevaDireccionEmpresa(){
		$("#btnNuevaDireccionEmpresa").click(function(){
			var URL = baseURL + 'pages/unidadSupervisada/moduloDatosEmpresa/openDialogNuevaDireccionEmpresa';
			//alert("btnNuevaDireccionEmpresa "+URL);
		    $.get(URL,function(data){
			    $("#containerDlgCreacionDetalleEdicionDireccion").html(data);
			});	
		});	
	}
	function coordenadaFormat(coordenada, options, rowObject){		
		var index = rowObject['index'];
		var tieneCoordenada = rowObject['tieneCoordenada'];
		var link;
		if(tieneCoordenada){
			link = "<a href='#' onclick='moduloDatosEmpresa.verCoordenada("+index+"); return false;'><img src='/siguoweb/images/mapa.png' height='16' width='16'></a>";
		}else{
			link = coordenada;
		}
//		return "<a href='#' onclick='moduloDatosEmpresa.verCoordenada("+index+"); return false;'>"+coordenada+"</a>";
		return link;
	}
	function procesarGridDireccionesEmpresa(){
//		var colNames = ['id','Tipo Dirección','Dirección','Departamento','Provincia','Distrito','Ubicación geográfica','Activo','indice','idDireccion','Tiene Coordenada','index'];
		var colNames = ['id','Dirección','Activo'];
		var colModel = [		    
		    {name:"idDireccion", width:50, sortable:false, hidden:true, align:"center"},
//		    {name:"tipoDireccion.descripcion", width:100, sortable:false, hidden:false, align:"rigth"},            
	        {name:"direccionCompleta", width:300, sortable:false, hidden:false, align:"rigth"},
//	        {name:"departamento.nombre", width:100, sortable:false, hidden:false, align:"rigth"},
//	        {name:"provincia.nombre", width:100, sortable:false, hidden:false, align:"rigth"},
//	        {name:"distrito.nombre", width:150, sortable:false, hidden:false, align:"rigth"},
//	        {name:"coordenadaTexto", width:150, sortable:false, hidden:false, align:"center", formatter: coordenadaFormat},
//	        {name:"coordenadaTexto", width:150, sortable:false, hidden:false, align:"left"},
	  	  	{name:"estado", width:50, sortable:false, hidden:true, align:"center"},
//	  	  	{name:"index", width:50, sortable:false, hidden:true, align:"center"},
//	  	  	{name:"idDireccionEmpresaSup", width:50, sortable:false, hidden:true, align:"center"},
//	  	  	{name:"tieneCoordenada", width:100, sortable:false, hidden:true, align:"rigth"},
//	  	  	{name:"index", width:100, sortable:false, hidden:true, align:"rigth"}
	  	];
		var url = baseURL + path + pathMod +"/findDireccionesEmpresa";
		var grid = jqgridRemotePost("gridDireccionesEmpresa", false, null, colNames, colModel, url, null, "index", "", null);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){ 				
				fila = grid.getRowData(rowid);
				var page = grid.getGridParam('page');
	        	var rows = grid.getGridParam('rowNum');
	        	var index = ((page-1)*rows) + iRow - 1;
				if("false"==fila.tieneCoordenada){					
					$("#linkEditarCoordenadaDireccionEmpresa .ui-menuitem-text").html("Agregar Coordenada");
					$('#linkEditarCoordenadaDireccionEmpresa').attr('title', "Agregar Coordenada");
	        		$('#linkEditarCoordenadaDireccionEmpresa').attr('onClick', "moduloDatosEmpresa.nuevaCoordenada("+index+")");
				}else{
					$("#linkEditarCoordenadaDireccionEmpresa .ui-menuitem-text").html("Editar Coordenada");
					$('#linkEditarCoordenadaDireccionEmpresa').attr('title', "Editar Coordenada");
	        		$('#linkEditarCoordenadaDireccionEmpresa').attr('onClick', "moduloDatosEmpresa.editarCoordenada("+index+")");
				}			
	        	$("#linkVerDireccionEmpresa").attr('onClick', "moduloDatosEmpresa.verDireccionEmpresa("+index+")");
	        	$('#linkEditarDireccionEmpresa').attr('onClick', "moduloDatosEmpresa.editarDireccionEmpresa("+index+")");
//	        	$('#linkVerCoordenadaDireccionEmpresa').attr('onClick', "moduloDatosEmpresa.verCoordenada("+index+")");	        	
	        	//$('#linkEditarCoordenadaDireccionEmpresa').attr('onClick', "moduloDatosEmpresa.editarCoordenada("+index+")");
	        	$('#linkEliminarDireccionEmpresa').attr('onClick', "moduloDatosEmpresa.eliminarDireccionEmpresa("+index+")");
			} } );
//		grid.jqGrid('setGridParam', 
//				{ onCellSelect: function(rowid, iCol, cellcontent, e){ 
//					if(iCol == 5 && rowid != null){
//						alert(rowid);
//						moduloDatosEmpresa.verCoordenada(rowid);
//					}
//				} } );
		grid.jqGrid('setGridParam', 
			{ loadComplete: function(data){ 
				var records = grid.getGridParam('records');
				if (records <= 1){
					$("#gridDireccionesUnidad").trigger("reloadGrid");
				}
			} } );
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}else{
		        		observerGrid.notify(this.id);
		        	}
		        } 
			} 
		);
		$('#contextMenuDireccionesEmpresa').show();
		$('#contextMenuDireccionesEmpresa').puicontextmenu({  
	    	   target:$('#gridDireccionesEmpresa')  
	    });
		//////////////
		//registrar objeto
		observerGrid.register("gridDireccionesEmpresa",grid, "resetSelection");
		//////////////
	}
	function btnNuevoRepresentanteLegal(){
		$("#btnNuevoRepresentanteLegal").click(function(){
			var URL = baseURL + path + pathMod + "/openDialogNuevoRepresentanteLegal";
		    $.get(URL,function(data){
			    $("#containerDlgCreacionDetalleEdicionRepresentanteLegal").html(data);
			});	
		});	
	}
	function procesarGridRepresentantesLegales(){
		//dmedrano
	    var colNames = ['id','Tipo Documento', 'Número Documento', 'Nombre Completo', 'Correo', 'Teléfono','Activo'];
		var colModel = [
            {name : "idEmpresaContacto", width : 150, sortable : false, hidden: true, align : "center"},
		    {name : "tipoDocumentoIdentidad.descripcion", width : 150, sortable : false, hidden: false, align : "center"},
		    {name : "numeroDocIdentidad", width : 100, sortable : false, hidden: false},
	        {name : "nombreCompleto", width : 250, sortable : false, hidden: false, align : "rigth"},
	        {name : "correoElectronico", width : 150, sortable : false, hidden: false, align : "rigth"},
	        {name : "telefonoContacto", width : 100, sortable : false, hidden: false, align : "center"},	              
	  	  	{name : "estado", width : 50, sortable : false, hidden: true, align : "center"}
	  	];
		var url = baseURL + path + pathMod + "/findRepresentantesLegalesEmpresa";
		var grid = jqgridRemote("gridRepresentantesLegal", false, null, colNames, colModel, url, null, "idEmpresaContacto", "", null);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){				
				var page = grid.getGridParam('page');
	        	var rows = grid.getGridParam('rowNum');
	        	var index = ((page-1)*rows) + iRow - 1;
	        	$("#linkVerRepresentanteLegal").attr('onClick', "moduloDatosEmpresa.verRepresentanteLegal("+index+")");
	        	$('#linkEditarRepresentanteLegal').attr('onClick', "moduloDatosEmpresa.editarRepresentanteLegal("+index+")");
	        	$('#linkEliminarRepresentanteLegal').attr('onClick', "moduloDatosEmpresa.eliminarRepresentanteLegal("+index+")");
			} } );
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}else{
		        		observerGrid.notify(this.id);
		        	}
		        } 
			} 
		);
		$('#contextMenuRepresentantesLegal').show();
		$('#contextMenuRepresentantesLegal').puicontextmenu({  
	    	   target:$('#gridRepresentantesLegal')  
	    });
		//////////////
		//registrar objeto
		observerGrid.register("gridRepresentantesLegal",grid, "resetSelection");
		//////////////
	}
	function habilitarBotonesDatosEmpresa(){
		var records = $('#gridEmpresaSupervisada').getGridParam('records');
		if (records > 0){
			$('#btnNuevaDireccionEmpresa').removeClass('button_1 disabled');
			$('#btnNuevaDireccionEmpresa').removeAttr("disabled");
			$('#btnNuevoRepresentanteLegal').removeClass('button_1 disabled');
			$('#btnNuevoRepresentanteLegal').removeAttr("disabled");
		}else{
			$('#btnNuevaDireccionEmpresa').addClass('button_1 disabled');
			$('#btnNuevaDireccionEmpresa').attr("disabled", "disabled");
			$('#btnNuevoRepresentanteLegal').addClass('button_1 disabled');
			$('#btnNuevoRepresentanteLegal').attr("disabled", "disabled");
		}
	};
	
	function nuevaCoordenada(index){		
		var URL = baseURL + path + pathMod +"/openDialogNuevaCoordenadaEmpresa";		
		$.get(URL,{ index: index },function(data){			
			$("#containerDlgCreacionDetalleEdicionCoordenada").empty();
		    $("#containerDlgCreacionDetalleEdicionCoordenada").html(data);
		});
	}
	
	function editarCoordenada(index){
		var URL = baseURL + path + pathMod +"/openDialogEdicionCoordenadaEmpresa";
		$.get(URL,{ index: index },function(data){
			$("#containerDlgCreacionDetalleEdicionCoordenada").empty();
		    $("#containerDlgCreacionDetalleEdicionCoordenada").html(data);
		});
	}
	
	function verCoordenada(index){
		var URL = baseURL + path + pathMod + "/openDialogDetalleCoordenadaEmpresa";
		$.get(URL,{ index: index },function(data){
			$("#containerDlgCreacionDetalleEdicionCoordenada").empty();
		    $("#containerDlgCreacionDetalleEdicionCoordenada").html(data);
		});
	}
	
	// Public API
	return {
//		dialogHistorialEmpresa:dialogHistorialEmpresa,
		fieldsetEmpresa: fieldsetEmpresa,
//		verHistorial: verHistorial,
		verEmpresa: verEmpresa,
		editarEmpresa: editarEmpresa,
		verDireccionEmpresa: verDireccionEmpresa,
		editarDireccionEmpresa: editarDireccionEmpresa,
		eliminarDireccionEmpresa: eliminarDireccionEmpresa,
		nuevaCoordenada: nuevaCoordenada,
		editarCoordenada: editarCoordenada,
		verCoordenada: verCoordenada,
		verRepresentanteLegal:verRepresentanteLegal,
		editarRepresentanteLegal:editarRepresentanteLegal,
		eliminarRepresentanteLegal: eliminarRepresentanteLegal,
		listenerDlgBusquedaEmpresa:listenerDlgBusquedaEmpresa,
		listenerDlgEdicionEmpresa:listenerDlgEdicionEmpresa,
		listenerDlgNuevaDireccionEmpresa:listenerDlgNuevaDireccionEmpresa,
		listenerDlgEdicionDireccionEmpresa:listenerDlgEdicionDireccionEmpresa,
		listenerDlgNuevoRepresentanteLegal:listenerDlgNuevoRepresentanteLegal,
		listenerDlgEdicionRepresentanteLegal:listenerDlgEdicionRepresentanteLegal,		
		listenerDlgNuevaCoordenadaDireccionEmpresa:listenerDlgNuevaCoordenadaDireccionEmpresa,
		listenerDlgEdicionCoordenadaDireccionEmpresa:listenerDlgEdicionCoordenadaDireccionEmpresa,
		modificarCoordenadaXY:modificarCoordenadaXY
	};
})();
$(function(){
//	moduloDatosEmpresa.dialogHistorialEmpresa();
	moduloDatosEmpresa.fieldsetEmpresa();
	
});



