/**
* Resumen                        
* Objeto                 : cilindroCl.js
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de almacenamientos cilindroGnv.
* Fecha de Creación      : 18/10/2017.
* PR de Creación         : REQF-006 - BITMINDS.
* Autor                  : BITMINDS CONSULTORS SAC.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
var cilindroCl = {
		grid: function(gridId) {
			// Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
			$("link[href*='bootstrap.min.css']").remove();

			var colNames = [
				"idCilindroCl", "Nº Cilindro","Capacidad de Cilindro", "Estado" 
			];
			var colModel = [
				{ name : "idCilindroCl", width : 90, sortable : false, hidden: true, align : "center" },
				{ name : "numero", width : 100, sortable : false, hidden: false, align : "center" },
				{ name : "capacidad", width : 200, sortable : false, hidden: false, align : "center" },
				{ name : "idTipoEstado.descripcion", width : 140, sortable : false, hidden: false, align : "center" }
			];
			var url = baseURL + "pages/cilindroCl/buscarCilindroCl";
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
	            caption: "Listado de Cilindro de CL",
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
                    $('#linkConsultarCilindroCl').attr('onClick', 'cilindroCl.abrirDialogMantenimiento("consultar","'+rowid +'","gridCilindroCl")');
                    $('#linkEditarCilindroCl').attr('onClick', 'cilindroCl.abrirDialogMantenimiento("modificar","'+rowid +'","gridCilindroCl")');
                    $('#linkEliminarCilindroCl').attr('onClick', 'cilindroCl.validarEliminar("' + rowid +'")');

                    $('#contextMenuCilindroCl li a[value="CO-ALMACENAMIENTO"]').html($('#divEnlaceTagConsultarCilindroCl').html());
                    $('#contextMenuCilindroCl li a[value="MO-ALMACENAMIENTO"]').html($('#divEnlaceTagEditarCilindroCl').html());
                    $('#contextMenuCilindroCl li a[value="EL-ALMACENAMIENTO"]').html($('#divEnlaceTagEliminarCilindroCl').html());
	            },
	            loadComplete: function(data){
                    $('#contextMenuCilindroCl').parent().css('opacity',1);
                    $('#contextMenuCilindroCl').parent().remove();
                    if($('#tipo').val()!='CO'){
                        $('#divContextMenuCilindroCl').html("<ul id='contextMenuCilindroCl'>"
                            +"<li><a id='linkConsultarCilindroCl' value='CO-ALMACENAMIENTO'></a></li>"
                            +"<li><a id='linkEditarCilindroCl' value='MO-ALMACENAMIENTO'></a></li>"
                            +"<li><a id='linkEliminarCilindroCl' value='EL-ALMACENAMIENTO'></a></li>"
                            + "</ul>");
                    }else{
                        $('#divContextMenuCilindroCl').html("<ul id='contextMenuCilindroCl'>"
                            +"<li><a id='linkConsultarCilindroCl' value='CO-ALMACENAMIENTO'></a></li>"
                            + "</ul>");
                    }
                    $('#contextMenuCilindroCl').puicontextmenu({
                        target: $('#gridCilindroCl')
                    });
                    $('#correlativoCilindroCl').val(data.registros+1);
	            }
	       });
		},
		abrirDialogMantenimiento: function(accion, rowId, gridId){
			var tipoAlmacenamiento = "Cilindro de CL";
			var titleDialog;
			var url = baseURL + "pages/cilindroCl/abrirMantenimientoCilindroCl";
			var row = $("#" + gridId).jqGrid("getRowData", rowId);
            switch (accion) {
                case constant.accion.insertar:
                    titleDialog = 'Nuevo ' + tipoAlmacenamiento;
                    break;
                case constant.accion.consultar:
                    titleDialog = 'Consultar ' + tipoAlmacenamiento;
                    break;
                case constant.accion.modificar:
                    titleDialog = 'Editar' + tipoAlmacenamiento;
                    break;
                default:
                    titleDialog = '';
                    break;
            }
            var data = {
                accion: accion,
                idCilindroCl: row.idCilindroCl
            };
	        $.ajax({
	            url:url,
	            type:"POST",
	            async:false,
	            data: data,
	            beforeSend:loading.open,
	            success:function(data){
	                loading.close();
                    $('#idCilindroClSel').val(row.idCilindroCl);
	                $("#dialogMantenimientoCilindroCl").html(data);
	    			$('#dialogMantenimientoCilindroCl').dialog({
	    				resizable: false,
	    				draggable: true,
	    				autoOpen: true,
	    	            height:"auto",
	    	            width: "500px",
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
                            $('#numero').val($('#correlativoCilindroCl').val());
                            $('#idTipoEstado').attr('disabled', true);
                            break;
                        case constant.accion.consultar:
                            $('#numero').val(row.numero);
                            $('#formMantenimientoCilindroCl input, #formMantenimientoCilindroCl select').attr('disabled', true);
                            $('#btnGuardarMantenimiento, #btnEditarMantenimiento').parent().addClass('d-none');
                            $("#btnAbrirBuscarProducto").parent().addClass('d-none');
                            $('#btnCerrarMantenimiento').attr('disabled', false);
                            break;
                        case constant.accion.modificar:
                            $('#numero').val(row.numero);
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
            confirmer.open(constant.preguntaConfirmacion.remove,"cilindroCl.procesarEliminar('"+rowid+"')");
        },
        procesarEliminar: function (rowid){
            var row = $('#gridCilindroCl').jqGrid('getRowData', rowid);
            var data = {
                idCilindroCl: row.idCilindroCl
            };
            $.ajax({
                url:baseURL + "pages/cilindroCl/deleteCilindroCl",
                type:'post',
                async:false,
                dataType:'json',
                data: data,
                beforeSend:muestraLoading,
                success:function(data){
                    ocultaLoading();
                    if(data.resultado=="SUCCESS"){
                        mensajeGrowl("success", data.mensaje, "");
                        cilindroCl.grid("CilindroCl");
                    }else {
                        mensajeGrowl("error", data.mensaje, "");
                    }
                },
                error:errorAjax
            });
        }
};
$(function(){
	$('#btnNuevoCilindroCl').click(function(){
		cilindroCl.abrirDialogMantenimiento('insertar', '', 'gridCilindroCl');
	});
	cilindroCl.grid("CilindroCl");
});