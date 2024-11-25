/**
* Resumen                        
* Objeto                 : cilindroGnv.js
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de almacenamientos cilindroGnv.
* Fecha de Creación      : 11/10/2017.
* PR de Creación         : REQF-005 - BITMINDS.
* Autor                  : BITMINDS CONSULTORS SAC.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/

var cilindroGnv = {
	grid: function(gridId) {
        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
        $("link[href*='bootstrap.min.css']").remove();

        var colNames = [
			"idCilindroGnv", "idModulo","Nº de Módulo", "Nº Serie", "Fecha de certificación de fabricación",
			"Nº de Cilindro", "Capacidad", "Estado"
		];
		var colModel = [
			{ name : "idCilindroGnv", width : 50, sortable : false, hidden: true, align : "center" },
			{ name : "idModulo.idModulo", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "moduloFmt", width : 120, sortable : false, hidden: false, align : "center" },
			{ name : "numeroSerie", width : 70, sortable : false, hidden: false, align : "center" },
			{ name : "fechaCertificacionFabricacion", width : 150, sortable : false, hidden: false, align : "center", formatter:'date', formatoptions:{srcformat:"Y-m-d",newformat:"d/m/Y"} },
			{ name : "numero", width : 120, sortable : false, hidden: false, align : "center" },
			{ name : "capacidadFmt", width : 80, sortable : false, hidden: false, align : "center" },
			{ name : "idTipoEstado.descripcion", width : 120, sortable : false, hidden: false, align : "center" }
		];
		var url = baseURL + "pages/cilindroGnv/buscarCilindroGnv"; 
		var postData = {
			idUnidadSupervisada: $('#IdUnidadSupervisada').val()
		};
		var grid = $("<table>", {
			"id": "grid"+gridId
		});
		var pager = $("<div>", {
			"id": "paginacion"+gridId
		});
		$("#gridContainer"+gridId).html("");
		$("#gridContainer"+gridId).append(grid).append(pager);

		grid.jqGrid({
			url: url,
			datatype: "json",
			postData: postData,
			hidegrid: false,
			rowNum: 5,
			mtype:'GET',
			pager: "#paginacion"+gridId,
			emptyrecords: "No se encontraron resultados",
			recordtext: "{0} - {1}",
			loadtext: "Cargando",
			colNames: colNames,
			colModel: colModel,
			height: "auto",
			viewrecords: true,
			caption: "Listado de Cilindro de GNV-C",
			jsonReader: {
				root: "filas",
				page: "pagina",
				total: "total",
				records: "registros",
				repeatitems: false,
				id: "id" + gridId
			},
			onSelectRow: function(rowid, status) {
				grid.resetSelection();
			},
			onRightClickRow: function(rowid, iRow, iCol, e) {
				$('#linkConsultarCilindroGnv').attr('onClick', 'cilindroGnv.abrirDialogMantenimiento("consultar","'+rowid +'","gridCilindroGnv")');
				$('#linkEditarCilindroGnv').attr('onClick', 'cilindroGnv.abrirDialogMantenimiento("modificar","'+rowid +'","gridCilindroGnv")');
				$('#linkEliminarCilindroGnv').attr('onClick', 'cilindroGnv.validarEliminar("' + rowid +'")');

				$('#contextMenuCilindroGnv li a[value="CO-ALMACENAMIENTO"]').html($('#divEnlaceTagConsultarCilindroGnv').html());
				$('#contextMenuCilindroGnv li a[value="MO-ALMACENAMIENTO"]').html($('#divEnlaceTagEditarCilindroGnv').html());
				$('#contextMenuCilindroGnv li a[value="EL-ALMACENAMIENTO"]').html($('#divEnlaceTagEliminarCilindroGnv').html());
			},
			loadComplete: function(data){
				$('#contextMenuCilindroGnv').parent().css('opacity',1);
				$('#contextMenuCilindroGnv').parent().remove();
				if($('#tipo').val()!='CO'){
					$('#divContextMenuCilindroGnv').html("<ul id='contextMenuCilindroGnv'>"
						+"<li> <a id='linkConsultarCilindroGnv' value='CO-ALMACENAMIENTO'></a></li>"
						+"<li> <a id='linkEditarCilindroGnv' value='MO-ALMACENAMIENTO'></a></li>"
						+"<li> <a id='linkEliminarCilindroGnv' value='EL-ALMACENAMIENTO'></a></li>"
						+ "</ul>");
				}else{
					$('#divContextMenuCilindroGnv').html("<ul id='contextMenuCilindroGnv'>"
						+"<li> <a id='linkConsultarCilindroGnv' value='CO-ALMACENAMIENTO'></a></li>"
						+ "</ul>");
				}
				$('#contextMenuCilindroGnv').puicontextmenu({
					target: $('#gridCilindroGnv')
				});
				$('#correlativoCilindroGnv').val(data.registros+1);

				if (data.moduloDisponible !== 1) {
					$("#btnNuevoCilindroGnv").prop("disabled", true);
                    $("#btnNuevoCilindroGnv").addClass("btn_disable");
				} else {
                    if ($("#btnNuevoCilindroGnv").prop('disabled')) {
                        $("#btnNuevoCilindroGnv").prop("disabled", false);
                        $("#btnNuevoCilindroGnv").removeClass("btn_disable");
                    }
                }
			}
	   });
	},
	abrirDialogModulo: function() {
		var titleDialog = "Módulo de GNV-C"
		var data = {};
		$.ajax({
			url:baseURL + "pages/cilindroGnv/abrirModuloCilindroGnv",
			type:'POST',
			async:false,
			data: data,
			beforeSend:loading.open,
			success:function(data){
				loading.close();
				$("#dialogModuloCilindroGnv").html(data);
				$('#dialogModuloCilindroGnv').dialog({
					resizable: false,
					draggable: true,
					autoOpen: true,
					height:"auto",
					width: "540px",
					modal: true,
					dialogClass: 'dialogModal',
					title: titleDialog,
                    close: function(event, ui) {
						// Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
						$("link[href*='bootstrap.min.css']").remove();
                    }
				});
			},
			error:errorAjax
		});
	},
	abrirDialogMantenimiento: function(accion, rowId, gridId) {
		var tipoAlmacenamiento = "Cilindro de GNV-C";
		var titleDialog;
		var url = baseURL + "pages/cilindroGnv/abrirMantenimientoCilindroGnv";
		var row = $("#" + gridId).jqGrid("getRowData", rowId);
		switch (accion) {
			case constant.accion.insertar:
				titleDialog = 'Nuevo ' + tipoAlmacenamiento;
				break;
			case constant.accion.consultar:
				titleDialog = 'Consultar ' + tipoAlmacenamiento;
				break;
			case constant.accion.modificar:
				titleDialog = 'Editar ' + tipoAlmacenamiento;
				break;
			default:
				titleDialog = '';
				break;
		}
		var data = {
			accion: accion,
			idCilindroGnv: row.idCilindroGnv,
			"idUnidadSupervisada.idUnidadSupervisada": $('#IdUnidadSupervisada').val()
		};
		$.ajax({
			url:url,
			type:'POST',
			async:false,
			data: data,
			beforeSend:loading.open,
			success:function(data){
				loading.close();
				$('#idCilindroGnvSel').val(row.idCilindroGnv);
				$("#dialogMantenimientoCilindroGnv").html(data);
				$('#dialogMantenimientoCilindroGnv').dialog({
					resizable: false,
					draggable: true,
					autoOpen: true,
					height:"auto",
					width: "800px",
					modal: true,
					dialogClass: 'dialogModal',
					title: titleDialog,
                    close: function(event, ui) {
                        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
                        $("link[href*='bootstrap.min.css']").remove();
                    }
				});
				switch (accion) {
					case constant.accion.insertar:
						$('#btnEditarMantenimiento').parent().addClass('d-none');
						$('#idTipoEstado').attr('disabled', true);
						break;
					case constant.accion.consultar:
						$('#formMantenimientoCilindroGnv input, #formMantenimientoCilindroGnv select').attr('disabled', true);
						$('#btnGuardarMantenimiento, #btnEditarMantenimiento').parent().addClass('d-none');
						$('#btnCerrarMantenimiento').attr('disabled', false);
						break;
					case constant.accion.modificar:
						$('#idModulo').attr('disabled', true);
						$('#btnGuardarMantenimiento').parent().addClass('d-none');
						break;
					default:
						break;
				}
			},
			error:errorAjax
		});
	},
	validarEliminar: function (rowid){
		confirmer.open(constant.preguntaConfirmacion.remove,"cilindroGnv.procesarEliminar('"+rowid+"')");
	},
    procesarEliminar: function (rowid){
        var row = $('#gridCilindroGnv').jqGrid('getRowData', rowid);
        var data = {
        	idCilindroGnv: row.idCilindroGnv
		};
        $.ajax({
            url:baseURL + "pages/cilindroGnv/deleteCilindroGnv",
            type:'post',
            async:false,
            dataType:'json',
            data: data,
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    cilindroGnv.grid("CilindroGnv");
                }else {
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    },
    validarRegistroNuevoModulo: function() {
    	var data = {
    		idUnidadSupervisada: $('#IdUnidadSupervisada').val()
    	};
    	$.ajax({
    	    url:baseURL + "pages/cilindroGnv/validarRegistroNuevoModulo",
    	    type:'post',
    	    async:false,
    	    dataType:'json',
    	    data: data,
    	    beforeSend:muestraLoading,
    	    success:function(data){
    	          ocultaLoading();
    	          if(data.resultado=="SUCCESS"){
    	        	  cilindroGnv.abrirDialogModulo();
    	          }else {
    	             mensajeGrowl("error", data.mensaje, "");
    	          }
    	     },
    	     error:errorAjax
    	});
    }
}

$(function(){
	$('#btnNuevoModulo').click(function(){
		cilindroGnv.abrirDialogModulo();
		//cilindroGnv.validarRegistroNuevoModulo();
	});
	$('#btnNuevoCilindroGnv').click(function(){
		cilindroGnv.abrirDialogMantenimiento('insertar', '', 'gridCilindroGnv');
	});
	cilindroGnv.grid("CilindroGnv");
});