var busquedaEmpresaSupervisada = ( function(){
	// Private variables / properties
	var idDialog = $('#idDialogBusquedaEmpresaSupervisada').val();
	var postData = null;
	var existeGrid = false;
//	var path = "pages/mantenimiento2/empresaSupervisada2/dialogBusqueda2";
	var path = "pages/mantenimiento/empresaSupervisada/dialogBusqueda";
	// Public Methods
	function dialogBusquedaEmpresaSupervisada(){
		fieldsetBusqueda();
		dialog(idDialog, 'Búsqueda Empresa', false, 'dialogBusqueda');
		$('#' + idDialog).dialog("option", "position", { my: "center bottom", at: "center center", of: window });
		$('#' + idDialog).on("dialogclose", function(event, ui) {
			$(this).dialog("destroy");
			$(this).remove();
		});
		$("#" + idDialog).dialog('open');
	}
	function listenerDlgNuevaEmpresa(){
		$('#dlgBusquedaEmpresa').dialog('close');
		var funcionJS = $('#listenerJsDialogBusquedaEmpresaSupervisada').val();
		eval(funcionJS);
	}
	// Private Methods
	function fieldsetBusqueda(){
		btnBuscarEmpresaSupervisada();
		btnSeleccionarEmpresaSupervisada();
		//btnNuevaEmpresa();
		btnCerrarDlgBusqueda();
	}
	function btnBuscarEmpresaSupervisada(){
		$('#bsq_btnBuscarEmpresa').click(function() { 			
			postData = {
				tipoDocumentoIdentidad: $("#bsq_cmbTipoDocumento").val(),
				nroIdentificacion: $("#bsq_txtNumeroDocumento").val(),
	    		nombreMultiple: $("#bsq_txtNombreMultiple").val()
			};
			if (existeGrid){
				$("#gridEmpresasSupervisadas").jqGrid("setGridParam", { "postData": postData });
				$("#gridEmpresasSupervisadas").trigger("reloadGrid");
			}else{
				procesarGridBusquedaEmpresasSupervisadas(postData);
				existeGrid = true;
			}
	    });
	}
	function btnSeleccionarEmpresaSupervisada(){
		$('#bsq_btnSeleccionarEmpresa').click(function() { 
			var gridEmpSup = $('#gridEmpresasSupervisadas');
		    var selRowId = gridEmpSup.jqGrid ('getGridParam', 'selrow');
			seleccionarYenviarEmpresaSupervisada(selRowId);
		});
	}
	function btnNuevaEmpresa(){
		$('#bsq_btnNuevaEmpresa').click(function() { 
			var URL = baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusqueda/openDialogNuevaEmpresa";
		    $.get(URL,function(data){
			    $("#containerDlgCreacionDetalleEdicionEmpresa").html(data);
			});	
	    });
	}
	function btnCerrarDlgBusqueda(){
		$('#bsq_btnCerrarBusquedaEmpresa').click(function() { 
			$("#" + idDialog).dialog('close');
	    });
	}
	//EOG
	function procesarGridBusquedaEmpresasSupervisadas(postData){
		var colNames = ['Tipo Documento','Número Documento','Razón Social','Nombre Comercial','Tipo Persona','Activo'];
		var colModel = [
            {name : "tipoDocumentoIdentidad.descripcion", width : 150, sortable : false, hidden: false, align : "center"},
			{name : "nroIdentificacion", width : 150, sortable : false, hidden: false, align : "right"},
			{name : "razonSocialYNombreCompleto",width :300, sortable : false, hidden: false, align : "left"},
			{name : "nombreComercial", width : 200, sortable : false, hidden: false, align : "left"},
//			{name : "empresa.ciiuPrincipal", width : 50, sortable : false, hidden: false, align : "center"},
			{name : "descripcionTipoEmpresa", width : 100, sortable : false, hidden: false, align : "left"},
			{name : "estado", width : 50, sortable : false, hidden: true, align : "center"}
		];
		//var url = baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusqueda/buscarEmpresaSupervisada";
		var url = baseURL + path +"/buscarEmpresaSupervisada";
		var grid = jqgridRemote("gridEmpresasSupervisadas", true, 8, colNames, colModel, url, postData, "idEmpresaSupervisada", "Empresas Supervisadas", null);
		grid.jqGrid('setGridParam', 
			{ onSelectRow: function(rowid, status, e){ 
				if (status){
	        		$('#bsq_btnSeleccionarEmpresa').removeClass('button_1 disabled');
	        		$('#bsq_btnSeleccionarEmpresa').removeAttr("disabled");
	        	}else{
	        		$('#bsq_btnSeleccionarEmpresa').addClass('button_1 disabled');
	        		$('#bsq_btnSeleccionarEmpresa').attr("disabled", "disabled");
	        		grid.resetSelection();
	        	}
			} } );
		grid.jqGrid('setGridParam', 
			{ ondblClickRow: function(rowid, iRow, iCol, e){
				seleccionarYenviarEmpresaSupervisada(rowid);
			} } );
	}
	function procesarGridBusquedaEmpresasSupervisadas2(postData){
		$("#bsq_gridContenedorEmpresasSupervisadas").html("");
		var grid = $("<table>", {
	        "id" : "gridEmpresasSupervisadas"
	    });
	    var pager = $("<div>", {
	        "id" : "paginacionEmpresasSupervisadas"
	    });
	    $("#bsq_gridContenedorEmpresasSupervisadas").append(grid).append(pager);
	    var nombres = ['Tipo Documento','Número Documento','Razón Social','Nombre Comercial','CIIU','Tipo Persona','Activo'];
	    var columnas = [
			{
			    name : "codigoTipoIdentificacion",
			    width :150,
			    sortable : false,
			    hidden: false,
			    align : "rigth"
			},
			{
			    name : "empresa.numeroIdentificacion",
			    width : 150,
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
//	        autowidth: true,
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
	        	seleccionarYenviarEmpresaSupervisada(rowid);
	        },
	        jsonReader : {
	            root : "filas", //la lista de registros a mostrar en el grid
	            page : "pagina", //la pagina actual
	            total : "total", //total de paginas
	            records : "registros", //numero total de registros
	            repeatitems : false,
	            id : "idEmpresaSupervisada"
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
	function seleccionarYenviarEmpresaSupervisada(rowid){		
	    $.getJSON(baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusqueda/selectEmpresaSupervisada", {
	    	idEmpresaSupervisada : rowid,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				var funcionJS = $('#listenerJsDialogBusquedaEmpresaSupervisada').val();				
				//alert("funcionJS: "+funcionJS);
				eval(funcionJS);
				var idDialog = $('#idDialogBusquedaEmpresaSupervisada').val();
				$("#" + idDialog).dialog('close');								
			} else {
				
			}
		});
	}
	// Public API
	return {
		dialogBusquedaEmpresaSupervisada: dialogBusquedaEmpresaSupervisada,
		listenerDlgNuevaEmpresa: listenerDlgNuevaEmpresa
	};
})();

$(function(){
	busquedaEmpresaSupervisada.dialogBusquedaEmpresaSupervisada();
});
