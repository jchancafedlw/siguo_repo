var dialogBusquedaSunat = ( function(){
	
	function filtrarBusquedaSunat(){
		var numericOptions = {
			allowMinus   : false,
		    allowThouSep : false
		};
		$("#snt_txtCampo").numeric(numericOptions);
		
		var alphaOptions = {
			allowNumeric  : true,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : true,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : true,
			allow		  : 'Ñ'
		};					
		$("#snt_txtRazonSocial").alphanum(alphaOptions);
	}
	
	function cmbTipoDocumento(){
		$("#snt_tipoBUsqueda").change(function(){
			var valor = $(this).val();
			//RUC
			if(valor=="1"){
				$("#snt_txtCampo").show();
				$("#snt_txtRazonSocial").hide();
			}else{ //RAZON SOCIAL
				$("#snt_txtCampo").hide();
				$("#snt_txtRazonSocial").show();				
			}
		});
	}
	
	function detalleRuc(ruc,mostrarVolver){
		//cargar datos			
//		mostrarDetalle(mostrarVolver);					
//		alert("ruc: "+ruc+", mostrarVolver : "+mostrarVolver);		
		$.getJSON(baseURL + "pages/mantenimiento/empresaSupervisada/selectEmpresaSunat", {
	    	ruc : ruc,
			ajax : 'true'
		}, function(data) {
			if (data.resultado == 0) {			
				if(mostrarVolver==true)
					$("#snt_btnVerBusqueda").show();
				else
					$("#snt_btnVerBusqueda").hide();			
				$("#snt_busqueda_block").hide();
				$("#snt_detalle_block").show();
				//cargamos data de sunat
				$("#snt_detalle_ruc").html(data.empresa.nroRUC);
				$("#snt_detalle_tipoContribuyente").html(data.empresa.tipoContribuyente);
				$("#snt_detalle_nombreComercial").html(data.empresa.nombreCompletoRazonSocial);
				$("#snt_detalle_fechaInscripcion").html(data.empresa.fechaInscripcion);
				$("#snt_detalle_fechaInicioActividades").html(data.empresa.fechaInicioActividades);
				$("#snt_detalle_condificionContribuyente").html(data.empresa.condicionContribuyente);
				$("#snt_detalle_direccionDomicilioFiscal").html(data.empresa.direccionDomicilioFiscal);
			} else {
				
			}
		});
		return false;
	}
	
	function mostrarBusqueda(){
		
		
		$("#snt_busqueda_block").show();
		$("#snt_detalle_block").hide();
		
		
	}
	
//	function mostrarDetalle(mostrarVolver){
//		$("#snt_busqueda_block").hide();
//		$("#snt_detalle_block").show();
//		if(mostrarVolver==true){
//			$("#snt_btnVerBusqueda").show();
//		}else{
//			$("#snt_btnVerBusqueda").hide();
//		}
//	}
	
	function dialogBusqueda(){
		cmbTipoDocumento();
		filtrarBusquedaSunat();
		$('#dialogBusquedaSunat').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: true,
	        height: 450,
			width: "auto",
	        dialogClass: 'dialogBusqueda',
	        modal: true,
	        close: function( event, ui ) {
				$(this).dialog("destroy");
				$(this).remove();
				$("#dialogConfirmacionImportarSunat").dialog("destroy");
				$("#dialogConfirmacionImportarSunat").remove();
			}
	    });			
		btnBuscar();
		btnVolverBusqueda();		
		dialogConfirmacionImportar();		
	}	
	function dialogConfirmacionImportarSunat(){
		btnConfirmacionSi();
		btnConfirmacionNo();
		var idDialog = "dialogConfirmacionImportarSunat";
		$('#' + idDialog).dialog({
			resizable : false,
			draggable : false,
			autoOpen : false,
			height : "auto",
			width : "auto",
			dialogClass : 'dialogConfirmacion',
			modal : true
		});
	}
	function btnConfirmacionSi(){
		var idDialog = "dialogConfirmacionImportarSunat";
		$('#' + idDialog + ' .btnConfirmacionSi').click(function() {
			$("#" + idDialog).dialog("close");	
			$('#dialogBusquedaSunat').dialog("close");			
			$.get(baseURL  + "pages/unidadSupervisada/moduloDatosEmpresa/importarEmpresaSunat", 
	    			null, 
	    			function(data) {
					if (data.resultado === 0) {						
						mensajeGrowl("success", "Empresa ingresada correctamente", "");
						//TODO cambiar por namespace
						$("#gridEmpresaSupervisada").trigger("reloadGrid");
						$("#gridDireccionesEmpresa").trigger("reloadGrid");
						$("#gridRepresentantesLegal").trigger("reloadGrid");
						$("#du_nombreComercial").val("");
					} else {
						mensajeGrowl("error", "Error", data.mensaje);
					}
			});				
		});
	}
	function btnConfirmacionNo(){
		var idDialog = "dialogConfirmacionImportarSunat";
		$('#' + idDialog + ' .btnConfirmacionNo').click(function() {
			$("#" + idDialog).dialog("close");
		});
	}	
	function btnVolverBusqueda(){
		$("#snt_btnVerBusqueda").click(function(){
			mostrarBusqueda();
		});
	}
	function btnBuscar(){
		$("#snt_btnBuscar").click(function(){
			tipoBusqueda = $("#snt_tipoBUsqueda").val();								
			//razon social
			if(tipoBusqueda==2){
				$("#snt_txtCampo").removeAttr("validate");
				$("#snt_txtRazonSocial").attr("validate", "[O]");
				var validar = $('#buscarRuc_form').validateAllForm("#divMensajeValidacionSunat");
				if(validar){
					rzSocial = $("#snt_txtRazonSocial").val();
					if(rzSocial.length>=5){
						mostrarBusqueda();
						procesarGrid();
					}else{
						mensajeGrowl("error","Error","Debe ingresar por lo menos 5 caracteres.");
					}
				}																			
			}else if(tipoBusqueda==1){
				ruc = $("#snt_txtCampo").val();
				$("#snt_txtCampo").attr("validate","[O][SN]");
				$("#snt_txtRazonSocial").removeAttr("validate");
				var validar = $('#buscarRuc_form').validateAllForm("#divMensajeValidacionSunat");
				if(validar){
					detalleRuc(ruc);
				}				
			}
			
						
		});
	}
	function formaterRuc(ruc){
		return "<a href='#' onclick='dialogBusquedaSunat.detalleRuc("+ruc+",true); return false;'>"+ruc+"</a>";
	}
	function procesarGrid(){			
		$("#snt_gridContenedor").html("");
		var grid = $("<table>", { "id" : "gridSunat" });
	    var pager = $("<div>", {"id" : "paginacionSunat" });
	    $("#snt_gridContenedor").append(grid).append(pager);    
	    var nombres = [ 'RUC','RAZÓN SOCIAL'];
	    var columnas = [ 
	      {
	        name : "nroIdentificacion",
	        width : 100,
	        sortable : false,
	        hidden: false,
	        align : "center",
	        formatter: formaterRuc
	      },
	      {
		    name : "razonSocial",
		    width : 200,
		    sortable : false,
		    align : "left"
		  }
	    ];
	    
//	    postData = $("#siguoUniMedSearch_form").serialize();
	    postData = {
	    	nombre: $("#snt_txtRazonSocial").val()	    	
	    };
	    
	    var dataGrid = [];  
	   
	    $.getJSON(baseURL + "pages/mantenimiento/empresaSupervisada/findSunat", postData, function(data) {
	    	//alert(data.resultado);
			if (data.resultado == 0) {					
				dataGrid = data.listado;
				grid.jqGrid({    	
			    	data: dataGrid,
					datatype: "local",
					rownumbers : true,
			        hidegrid : false,
			        rowNum : 5,
			        pager : "#paginacionSunat",    
			        emptyrecords : "No se encontraron resultados",
			        loadtext : "Cargando",
			        colNames : nombres,
			        colModel : columnas,
			        height: "auto",
			        scrollOffset: 0,
			        viewrecords : true,
			        caption : "Datos de SUNAT",
			        autowidth: true,
			        rowattr: function (row) {
//			            if (row.activo === "NO") {
//			            	return {"class": "disabled-row"};
//			            } 
			        }
			    });	
			}else{
				mensajeGrowl("error", "Error", data.mensaje);
			}
	    });
	    
	}
	
	function dialogConfirmacionImportar(){				
		$("#snt_btnSeleccionar").click(function(){
			$("#dialogConfirmacionImportarSunat").dialog("open");
		});		
	}
	return {
		dialogBusqueda: dialogBusqueda,
		dialogConfirmacionImportarSunat: dialogConfirmacionImportarSunat,
		detalleRuc: detalleRuc
	};		
})();

$(function(){
	dialogBusquedaSunat.dialogBusqueda();	
	dialogBusquedaSunat.dialogConfirmacionImportarSunat();
});