var dialogBuscarUnidadSupervisada = {
		
	initGridUnidadSupervisada : function (){
		var razonSocial=$("#txtBusquedaRazonSocial").val();
			
		var data = {
				razonSocial:razonSocial
			};
			
		var nombres = ['Id', 'C&Oacute;DIGO OSINERGMIN','UNIDAD SUPERVISADA'];
		var columnas = [
		        { name : "idUnidadSupervisada", sortable : false, hidden:true, align : "center" },
				{ name : "codigoOsinergmin", width : 120, sortable : false, align : "center" },
				{ name : "nombreUnidad", width : 575, sortable : false, align : "left" }
		    ];
		    
		var nombreGrid="UnidadSupervisadaBusqueda";
		var url = baseURL + "pages/permisoRicMasivo/findUnidadSupervisada";
		$("#gridContenedor"+nombreGrid).html("");
	        var grid = $("<table>", {
	            "id": "grid"+nombreGrid
	    });
	    var pager = $("<div>", {
	            "id": "paginacion"+nombreGrid
	       });
	    $("#gridContenedor"+nombreGrid).append(grid).append(pager);
	        
	    grid.jqGrid({
	            url: url,
	            datatype: "json",
	            postData: data,
	            hidegrid: false,
	            rowNum: 10,
	            mtype:'POST',
	            pager: "#paginacion"+nombreGrid,
	            emptyrecords: "No se encontraron resultados",
	            recordtext: "{0} - {1}",
	            loadtext: "Cargando",
	            colNames: nombres,
	            colModel: columnas,
	            width: "100%",
	            height: "auto",
	            viewrecords: true,
	            caption: "LISTADO DE UNIDADES OPERATIVAS",
	            beforeRequest: function(){
					return false;
				},
	            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "idUnidadSupervisada" },
	            onSelectRow: function(rowid, status) {
	            },
	            onRightClickRow: function(rowid) {
	            	var row = $('#gridUnidadSupervisadaBusqueda').jqGrid("getRowData",rowid);
	            	var idUnidadSupervisada = row['idUnidadSupervisada'];
	            	$('#linkNuevoEvp').attr('onClick', 'dialogBuscarUnidadSupervisada.abrirPopupNuevo("N","' + rowid + '")');
	            },
	            loadComplete: function(data){
	            	$('#contextMenuUnidadSupervisadaBusqueda').parent().remove();
	                $('#divContextMenuUnidadSupervisadaBusqueda').html("<ul id='contextMenuUnidadSupervisadaBusqueda'>"
	                        + "<li><a id='linkNuevoEvp' data-icon='ui-icon-pencil' title='Registrar'>Registrar permiso</a></li>"
	                        + "</ul>");
	                $('#contextMenuUnidadSupervisadaBusqueda').puicontextmenu({
	                    target: $('#gridUnidadSupervisadaBusqueda')
	                });
	                $('#contextMenuUnidadSupervisadaBusqueda').parent().css('width','182px');
	            }
	        });
	        $("#gridUnidadSupervisadaBusqueda").jqGrid('setGridParam', {
	            beforeRequest: function() {
	                return true;
	            }
	        });
	},
	findGridUnidadSupervisada : function (){
		var razonSocial = $("#txtBusquedaRazonSocial").val();
		var sUrl = baseURL + "pages/permisoRicMasivo/findUnidadSupervisada";
		$('#gridUnidadSupervisadaBusqueda').jqGrid('setGridParam', {
			url: sUrl ,
			postData: {
				razonSocial:razonSocial
			},
			page: 1
		 }).trigger('reloadGrid');
	},
	limpiarBusquedaRazonSocial : function (){
		$("#txtBusquedaRazonSocial").val("");
	},
	procesoBotonBusquedaCerrar : function (){
		busquedaPermisoRicMasivo.gridPermisoRicMasivo();
		$("#dialogNuevoPermisoEvp").dialog('close');
	},
	inicializarObjetos : function (){
		$("#btnBusqueda2").click(function(){
			dialogBuscarUnidadSupervisada.findGridUnidadSupervisada();
		});
		$("#btnBusquedaLimpiar").click(function(){
			dialogBuscarUnidadSupervisada.limpiarBusquedaRazonSocial();
		});
		$("#btnBusquedaCerrar").click(function(){
			dialogBuscarUnidadSupervisada.procesoBotonBusquedaCerrar();
		});
	},
	abrirPopupNuevo : function (metodo, idUnidadSupervisada){
	   var titleDialog = "REGISTRAR PERMISO"
	   var nombreUnidadSupervisada = $("#txtBusquedaRazonSocial").val(); 
	   var data = {
			idUnidadSupervisada : idUnidadSupervisada,
	                metodo : metodo
	        };
	   $.ajax({
	        url: baseURL + "pages/permisoRicMasivo/abrirDialogJustificacion",
	        type:'POST',
	        async:false,
	        data: data,
	        beforeSend:loading.open,
	        success:function(data){
	        	loading.close();
	            $("#dialogJustificacionPermiso").html(data);
	            $('#dialogJustificacionPermiso').dialog({
	            	resizable: false,
	                draggable: true,
	                autoOpen: true,
	                height:"auto",
	                width: "400px",
	                modal: true,
	                dialogClass: 'dialogModal',
	                title: titleDialog
	            });
	        },
	        error:errorAjax
	   });
	}
		
}
$(function(){
	dialogBuscarUnidadSupervisada.initGridUnidadSupervisada();
	dialogBuscarUnidadSupervisada.inicializarObjetos();
});