var empresaBandera = (function(){ 
	 function inicio(){
		empresaBandera.procesarGridEmpresaBandera();
		$('#btnNuevoEmpresaBandera').click(function() {
			empresaBandera.abrirEmpresaBandera('insertar', null);
		});
	 }
	 
	 function procesarGridEmpresaBandera(){
	    var nombres = ['idUnidSupEmprBandera', 'idEmpresaBandera', 'idUnidadSupervisada','Raz&oacute;n Social','R.U.C.','Direcci&oacute;n','Representante Legal','Tel&eacute;fono'];
	    var columnas = [
	        { name : "idUnidSupEmprBandera", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idEmpresaBandera.idEmpresaBandera", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadSupervisada", width : 55, sortable : false, hidden: true, align : "center" },
	        { name : "idEmpresaBandera.rzonScial", width : 200, sortable : false, hidden: false, align : "left"},
	        { name : "idEmpresaBandera.ruc", width : 85, sortable : false, hidden: false, align : "center"},
	        { name : "idEmpresaBandera.direccion", width : 267, sortable : false, hidden: false, align : "left"},
	        { name : "idEmpresaBandera.rprsntnteLgalNombre", width : 250, sortable : false, hidden: false, align : "left" },
	        { name : "idEmpresaBandera.telefono", width : 100, sortable : false, hidden: false, align : "left" }
	  	];
	    var nombreGrid="EmpresaBandera";
	    var url = baseURL + "pages/empresaBandera/listarUnidSupEmprBandera";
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
            postData: {  
            	idUnidadSupervisada: $('#idUnidadSupervisadaEmpresaBandera').val()
            },
            hidegrid: false,
            rowNum: 5,
            mtype:'POST',
            pager: "#paginacion"+nombreGrid,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: nombres,
            colModel: columnas,
            height: "auto",
            viewrecords: true,
            caption: "Listado de Empresas Banderas", 
            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "idUnidSupEmprBandera" },
            onSelectRow: function(rowid, status) {
                //grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkConsultarEmpresaBandera').attr('onClick', 'empresaBandera.abrirEmpresaBandera("consultar","'+rowid+'")');
                $('#linkEditarEmpresaBandera').attr('onClick', 'empresaBandera.abrirEmpresaBandera("modificar","'+rowid +'")');
                $('#linkEliminarEmpresaBandera').attr('onClick', 'empresaBandera.validarActualizarEmpresaBandera("eliminar","'+rowid+'")');
                
                if($('#divEnlaceTagConsultarEmpresaBandera input').html()!=null){
                    $('#contextMenuEmpresaBandera li a[value="CO-EMPRESABANDERA"]').html($('#divEnlaceTagConsultarEmpresaBandera').html());
                } else {  
                    $('#contextMenuEmpresaBandera li a[value="CO-EMPRESABANDERA"]').remove();
                }
                
                if($('#divEnlaceTagEditarEmpresaBandera input').html()!=null){
                    $('#contextMenuEmpresaBandera li a[value="MO-EMPRESABANDERA"]').html($('#divEnlaceTagEditarEmpresaBandera').html());
                } else {  
                    $('#contextMenuEmpresaBandera li a[value="MO-EMPRESABANDERA"]').remove();
                }
                
                if($('#divEnlaceTagEliminarEmpresaBandera input').html()!=null){
                    $('#contextMenuEmpresaBandera li a[value="EL-EMPRESABANDERA"]').html($('#divEnlaceTagEliminarEmpresaBandera').html());
                } else {  
                    $('#contextMenuEmpresaBandera li a[value="EL-EMPRESABANDERA"]').remove();
                }
            },
            loadComplete: function(data){
            	$('#contextMenuEmpresaBandera').parent().css('opacity',1);
            	$('#contextMenuEmpresaBandera').parent().remove();
            	if($('#tipo').val()!='CO'){
	                $('#divContextMenuEmpresaBandera').html("<ul id='contextMenuEmpresaBandera'>"
	                		+"<li><a value='CO-EMPRESABANDERA'></a></li>"
	            			+"<li><a value='MO-EMPRESABANDERA'></a></li>"
	            			+"<li><a value='EL-EMPRESABANDERA'></a></li>"
	                    + "</ul>");
            	} else {
            		$('#divContextMenuEmpresaBandera').html("<ul id='contextMenuEmpresaBandera'>"
            				+"<li><a value='CO-EMPRESABANDERA'></a></li>"	            			
	                    + "</ul>");
            	}
                $('#contextMenuEmpresaBandera').puicontextmenu({
                    target: $('#grid'+nombreGrid)
                });
            }
        });
	} 
	 
	function abrirEmpresaBandera (accion, rowid){		
		switch (accion){
	        case 'insertar' :
	            title="Nuevo Empresa Bandera";break;
	        case 'modificar' :
	            title="Editar Empresa Bandera";break;
	        case 'consultar' :
	            title="Consultar Empresa Bandera";break;
	            $('#formularioEmmpresaBandera input, #formularioEmmpresaBandera select,#formularioEmmpresaBandera textarea').attr('readonly', true);;
	        default :
	            title="";break;
		}
		var idEmpresaBandera=null;
		var idUnidSupEmprBandera=null;
		if(rowid!=null && accion!='insertar'){
			var row=$('#gridEmpresaBandera').jqGrid("getRowData",rowid);
			idEmpresaBandera=row['idEmpresaBandera.idEmpresaBandera'];
			idUnidSupEmprBandera=row.idUnidSupEmprBandera;
		}
		
        $.ajax({
            url:baseURL + "pages/empresaBandera/abrirMantenimientoEmpresaBandera",
            type:'GET',
            async:false,
            data:{
            	accion: accion,
            	idEmpresaBandera:idEmpresaBandera,
            	idUnidSupEmprBandera:idUnidSupEmprBandera
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoEmpresaBandera").html(data);
                $("#dialogMantenimientoEmpresaBandera").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "1100",
                    position: ['center', 'top+80'],
                    modal: true,
                    dialogClass: 'dialog',
                    title: title,
                    close: function(event, ui) {
        				$(this).empty();
        			}
                });
                if(accion=='consultar'){
                	$("#frmMantEmpresaBandera :input").prop("disabled", true);
                	$("#btnBuscarEmpresaBandera").css("display", "none");
                } else {
                	$("#frmMantEmpresaBandera :input").prop("disabled", false);
                	$("#btnBuscarEmpresaBandera").css("display", "block");
                }
            },
            error:errorAjax
        });
	}
	
	function validarActualizarEmpresaBandera (accion, rowid){
		if(accion=='eliminar'){
			confirmer.open(constant.preguntaConfirmacion.remove,"empresaBandera.procesarActualizarEmpresaBandera('"+accion+"','"+rowid+"')");
		} 
	}
	
	function procesarActualizarEmpresaBandera (accion, rowid){
		var estado=constant.estado.inactivo;
		var idUnidSupEmprBandera=null;
		var row=$('#gridEmpresaBandera').jqGrid("getRowData",rowid);
		if(row !=null && row.idUnidSupEmprBandera!=null){	
			idUnidSupEmprBandera=row.idUnidSupEmprBandera;
		}
		
	    $.ajax({
	        url:baseURL + "pages/empresaBandera/actualizarEmpresaBandera",
	        type:'post',
	        async:false,
	        data:{
	        	idUnidSupEmprBandera:idUnidSupEmprBandera,
	        	estado: estado
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                empresaBandera.procesarGridEmpresaBandera();
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    }); 
	}
	return {
		inicio:inicio,
		procesarGridEmpresaBandera:procesarGridEmpresaBandera,
		abrirEmpresaBandera:abrirEmpresaBandera,
		validarActualizarEmpresaBandera:validarActualizarEmpresaBandera,
		procesarActualizarEmpresaBandera:procesarActualizarEmpresaBandera
	};		
})();
$(function(){	
	confirmer.start();
	boton.closeDialog();
	empresaBandera.inicio();
});