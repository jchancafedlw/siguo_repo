var busquedaUnidadSupervisada = ( function(){
	
	function btnBuscarEmpresas(){
		$('#bsq_btnBuscarEmpresa').click(function() { 
			postData = {
	    		tipoIdentificacion: $("#bsq_cmbTipoDocumento").val(),
	    		numeroIdentificacion: $("#bsq_txtNumeroDocumento").val(),
	    		nombreMultiple: $("#bsq_txtNombreMultiple").val()
			};
			procesarGridBusquedaEmpresasSupervisadas(postData);
	    });
	}
	function btnLimpiar(){
		$("#bsq_btnLimpiar").click(function(){
			$(".bsq_empresaSupervisada input[type=text]").each(function( index ) {
				  $(this).val("");
			});
			$(".bsq_empresaSupervisada select").each(function( index ) {
				  $(this).val("");
				  $(this).trigger("change");
			});
		});
	}
	
	function procesarGridBusquedaEmpresasSupervisadas(postData){
		$("#bsq_gridContenedorEmpresasSupervisadas").html("");
		var grid = $("<table>", {
	        "id" : "gridEmpresasSupervisadas"
	    });
	    var pager = $("<div>", {
	        "id" : "paginacionEmpresasSupervisadas"
	    });
	    $("#bsq_gridContenedorEmpresasSupervisadas").append(grid).append(pager);
	    var nombres = ['Tipo','Num Doc','Razón Social','Nombre Comercial','CIIU','Tipo Persona','Activo'];
	    var columnas = [
			{
			    name : "codigoTipoIdentificacion",
			    width : 40,
			    sortable : false,
			    hidden: false,
			    align : "rigth"
			},
			{
			    name : "empresa.numeroIdentificacion",
			    width : 80,
			    sortable : false,
			    hidden: false,
			    align : "left"
			},
			{
			    name : "razonSocialYNombreCompleto",
				width : 250,
				sortable : false,
				hidden: false,
				align : "rigth"
			},
			{
			    name : "empresa.nombreComercial",
			    width : 150,
			    sortable : false,
			    hidden: false,
			    align : "rigth"
			},
			{
		    	name : "empresa.ciiuPrincipal",
		        width : 50,
		        sortable : false,
		        hidden: false,
		        align : "center"
			}, 
			{
		    	name : "descripcionTipoEmpresa",
		        width : 100,
		        sortable : false,
		        hidden: false,
		        align : "rigth"
			},
			{
				name : "empresa.activo",
				width : 50,
				sortable : false,
				hidden: true,
				align : "center"
			}		  
		];
	    grid.jqGrid({
	        url: baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusqueda/buscarEmpresaSupervisada",
			datatype: "json",
			postData: postData,
			rownumbers : false,
	        hidegrid : false,
	        rowNum : 8,
	        pager : "#paginacionEmpresasSupervisadas",
//	        toppager: true,
//	        toppagerOnly: true,
	        emptyrecords : "No se encontraron resultados",
//	        emptyrecords : "",
	        loadtext : "Cargando",
	        colNames : nombres,
	        colModel : columnas,
//	        height: 209,//8*26+1
	        height : 'auto',
//	        width: 'auto',
	        scrollOffset: 0,
	        viewrecords : true,
	        caption : "Empresas Supervisadas",
	        autowidth: true,
	        rowattr: function (row) {
	            if (row.activo === "NO") {
	            	return {"class": "disabled-row"};
	            } 
	        },
	        onSelectRow: function(rowid, status, e) {
	        	if (status){
	        		$('#bsq_btnSeleccionarEmpresa').removeClass('button_1 disabled');
	        		$('#bsq_btnSeleccionarEmpresa').removeAttr("disabled");
	        	}else{
	        		$('#bsq_btnSeleccionarEmpresa').addClass('button_1 disabled');
	        		$('#bsq_btnSeleccionarEmpresa').attr("disabled", "disabled");
	        		grid.resetSelection();
	        	}
	        },
	        onRightClickRow: function(rowid, iRow, iCol, e){
//	        	$('#linkVerLocalidad').attr('href', baseURL + 'pages/mantenimiento/localidad/viewLocalidad?idLocalidad='+rowid);
//	        	$('#linkEditarLocalidad').attr('href', baseURL + 'pages/mantenimiento/localidad/editLocalidad?idLocalidad='+rowid);
	        },
	        ondblClickRow: function(rowid, iRow, iCol, e){
	        	seleccionarYenviarEmpresaSupervisada();
	        },
	        jsonReader : {
	            root : "filas", //la lista de registros a mostrar en el grid
	            page : "pagina", //la pagina actual
	            total : "total", //total de paginas
	            records : "registros", //numero total de registros
	            repeatitems : false,
	            id : "empresa.idEmpresaSupervisada"
	        },        
			loadComplete: function(data){
//				$('#contextMenu').parent().remove();
//				$('#divContextMenu').html("<ul id='contextMenu'>"
//						+"<li> <a id='linkVerLocalidad' data-icon='ui-icon-search' title='Ver Localidad'></a> </li>"
//	        			+"<li> <a id='linkEditarLocalidad' data-icon='ui-icon-pencil' title='Editar Localidad'></a></li>"
//	        		+"</ul>");
//				$('#contextMenu').puicontextmenu({  
//			    	   target:$('#grid')  
//			    });
			}          
	    });	
	}
	function btnNuevo(){
		$("#bsq_btnNuevaEmpresa").click(function(){
			redir(baseURL+"pages/mantenimiento/empresaSupervisada/crearEmpresaSupervisada");
		});
	}
	
	return {
		btnBuscarEmpresas: btnBuscarEmpresas,
		btnLimpiar: btnLimpiar,
		btnNuevo: btnNuevo
	};		
})();

$(function(){
	busquedaUnidadSupervisada.btnBuscarEmpresas();
	busquedaUnidadSupervisada.btnLimpiar();	
	busquedaUnidadSupervisada.btnNuevo();
});

//$(function(){
//	
//	var idDialog = $('#idDialogBusquedaEmpresaSupervisada').val();
//	
//	$('#bsq_btnSeleccionarEmpresa').click(function() { 
//		seleccionarYenviarEmpresaSupervisada();
//	});
//	
//	$('#bsq_btnNuevaEmpresa').click(function() { 
//		var URL = baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusqueda/openDialogNuevaEmpresa";
//	    $.get(URL,function(data){
//		    $("#containerDlgCreacionDetalleEdicionEmpresa").html(data);
//		});	
//    });
//	
//	$('#bsq_btnCerrarBusquedaEmpresa').click(function() { 
//		$("#" + idDialog).dialog('close');
//    });
//	
//	var postData; 
////	procesarGridBusquedaEmpresasSupervisadas(postData);
//	
//	
//	
//	$("#" + idDialog).dialog({
//    	resizable: false,
//		draggable: false,
//		autoOpen: true,
//		height: "auto",
//		width: 750,
//		dialogClass: 'dialogBusqueda',
//		modal: true,
//		title: 'Búsqueda Empresa',
//		position: { my: "center bottom", at: "center center", of: window },
//		close: function( event, ui ) {
//			$(this).dialog("destroy");
//			$(this).remove();
//		}
//    });
//});
//
//function seleccionarYenviarEmpresaSupervisada(){
//	var gridEmpSup = $('#gridEmpresasSupervisadas');
//    var selRowId = gridEmpSup.jqGrid ('getGridParam', 'selrow');
//    //TODO
////    alert(selRowId);
//    $.getJSON(baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusqueda/selectEmpresaSupervisada", {
//    	idEmpresaSupervisada : selRowId,
//		ajax : 'true'
//	}, function(data) {
//		if (data.resultado === 0) {
//			var funcionJS = $('#listenerJsDialogBusquedaEmpresaSupervisada').val();
//			eval(funcionJS);
//			var idDialog = $('#idDialogBusquedaEmpresaSupervisada').val();
//			$("#" + idDialog).dialog('close');
//		} else {
//			
//		}
//	});
//}
//
//
//
//function listenerDlgNuevaEmpresa(){
//	$('#dlgBusquedaEmpresa').dialog('close');
//	var funcionJS = $('#listenerJsDialogBusquedaEmpresaSupervisada').val();
//	eval(funcionJS);
//}
