var direccionAgente = (function(){ 
	 function inicio(){
		 direccionAgente.procesarGridDireccionUnidadSupervisada();
		$('#btnNuevoDireccionAgente').click(function() {
			direccionAgente.abrirDireccionAgente('insertar', null);
		});
	 }
	 
	 function procesarGridDireccionUnidadSupervisada(){
		    var nombres = ['idDireccionUnidadSupervisada', 'idUnidadSupervisada','idTipoDireccion','Tipo Direcci&oacute;n','Direcci&oacute;n',
		                   'idTipoVia','tipoVia','descVia','numVia','idDepartamento','Departamento','idProvincia','Provincia','idDistrito','Distrito',
		                   'interior','manzana','lote','kilometro','blockChalet','etapa','numeroDepartamento','urbanizacion','referencia',
		                   'Tel&eacute;fono','telf_2','telf_3','Correo','Fax','estado'];
		    var columnas = [
		        { name : "idDirccionUnidadSuprvisada", width : 50, sortable : false, hidden: true, align : "center" },
			    { name : "idUnidadSupervisada", width : 50, sortable : false, hidden: true, align : "center" },
			    { name : "idTipoDireccion.idMaestroColumna", width : 150, sortable : false, hidden: true, align : "center" },
			    { name : "idTipoDireccion.descripcion", width : 90, sortable : false, hidden: false, align : "center" },
			    { name : "direccionCompleta", width : 250, sortable : false, hidden: false, align : "center" },
			    { name : "idTipoVia.idMaestroColumna", width : 150, sortable : false, hidden: true, align : "center" },
			    { name : "idTipoVia.descripcion", width : 150, sortable : false, hidden: true, align : "center" },
			    { name : "descripcionVia", width : 150, sortable : false, hidden: true, align : "center" },
			    { name : "numeroVia", width : 150, sortable : false, hidden: true, align : "center" },
			    { name : "departamento.idDepartamento", width : 90, sortable : false, hidden: true, align : "center"},
		        { name : "departamento.nombre", width : 90, sortable : false, hidden: false, align : "center"},
		        { name : "provincia.idProvincia", width : 90, sortable : false, hidden: true, align : "center"},
		        { name : "provincia.nombre", width : 90, sortable : false, hidden: false, align : "center"},
		        { name : "distrito.idDistrito", width : 90, sortable : false, hidden: true, align : "center"},
		        { name : "distrito.nombre", width : 90, sortable : false, hidden: false, align : "center"},		        
		        { name : "interior", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "manzana", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "lote", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "kilometro", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "blockChalet", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "etapa", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "numeroDepartamento", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "urbanizacion", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "referencia", width : 80, sortable : false, hidden: true, align : "center" },		        
		        { name : "telefono1", width : 80, sortable : false, hidden: false, align : "center" },
		        { name : "telefono2", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "telefono3", width : 80, sortable : false, hidden: true, align : "center" },
		        { name : "correoElectronico", width : 120, sortable : false, hidden: false, align : "center" },
		        { name : "fax", width : 78, sortable : false, hidden: false, align : "center" },
		        { name : "estado", width : 80, sortable : false, hidden: true, align : "center" }
		  	];
	    
	    var nombreGrid="DireccionAgente";
	    var url = baseURL +"pages/direccionAgente/listarDireccionAgente";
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
            	idUnidadSupervisada: $('#idUnidadSupervisadaDireccionUnidadSupervisada').val()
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
            caption: "Listado de Direcci\u00F3n Agente",
            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "idDireccionUnidadSupervisada" },
            onSelectRow: function(rowid, status) {
                //grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkConsultarDireccionUnidadSupervisada').attr('onClick', 'direccionAgente.abrirDireccionAgente("consultar","'+rowid+'")');
                $('#linkEditarDireccionUnidadSupervisada').attr('onClick', 'direccionAgente.abrirDireccionAgente("modificar","'+rowid +'")');
                $('#linkEliminarDireccionUnidadSupervisada').attr('onClick', 'direccionAgente.validarActualizarDireccionUnidadSupervisada("eliminar","'+rowid+'")');
                
                if($('#divEnlaceTagConsultarDireccionUnidadSupervisada input').html()!=null){
                    $('#contextMenuDireccionUnidadSupervisada li a[value="CO-DireccionUnidadSupervisada"]').html($('#divEnlaceTagConsultarDireccionUnidadSupervisada').html());
                } else {  
                    $('#contextMenuDireccionUnidadSupervisada li a[value="CO-DireccionUnidadSupervisada"]').remove();
                }
                
                if($('#divEnlaceTagEditarDireccionUnidadSupervisada input').html()!=null){
                    $('#contextMenuDireccionUnidadSupervisada li a[value="MO-DireccionUnidadSupervisada"]').html($('#divEnlaceTagEditarDireccionUnidadSupervisada').html());
                } else {  
                    $('#contextMenuDireccionUnidadSupervisada li a[value="MO-DireccionUnidadSupervisada"]').remove();
                }
                
                if($('#divEnlaceTagEliminarDireccionUnidadSupervisada input').html()!=null){
                    $('#contextMenuDireccionUnidadSupervisada li a[value="EL-DireccionUnidadSupervisada"]').html($('#divEnlaceTagEliminarDireccionUnidadSupervisada').html());
                } else {  
                    $('#contextMenuDireccionUnidadSupervisada li a[value="EL-DireccionUnidadSupervisada"]').remove();
                }
            },
            loadComplete: function(data){
            	$('#contextMenuDireccionUnidadSupervisada').parent().css('opacity',1);
            	$('#contextMenuDireccionUnidadSupervisada').parent().remove();
            	if($('#tipo').val()!='CO'){	
            	$('#divContextMenuDireccionUnidadSupervisada').html("<ul id='contextMenuDireccionUnidadSupervisada'>"
                		+"<li><a value='CO-DireccionUnidadSupervisada'></a></li>"
            			+"<li><a value='MO-DireccionUnidadSupervisada'></a></li>"
            			+"<li><a value='EL-DireccionUnidadSupervisada'></a></li>"
                    + "</ul>");
            	}else{
            		$('#divContextMenuDireccionUnidadSupervisada').html("<ul id='contextMenuDireccionUnidadSupervisada'>"
            				+"<li><a value='CO-DireccionUnidadSupervisada'></a></li>"
            				+ "</ul>");
            	}
                $('#contextMenuDireccionUnidadSupervisada').puicontextmenu({           
                    target: $('#grid'+nombreGrid)
                });
            }
        }); 
	} 
	 
	function abrirDireccionAgente (accion, rowid){		
		switch (accion){
	        case 'insertar' :
	            title="Nuevo Dirección Agente";break;
	        case 'modificar' :
	            title="Editar Dirección Agente";break;
	        case 'consultar' :
	            title="Consultar Dirección Agente";break;
	            $('#frmMantDireccionUnidadSupervisada input, #frmMantDireccionUnidadSupervisada select,#frmMantDireccionUnidadSupervisada textarea').attr('readonly', true);;
	        default :
	            title="";break;
		}
		var idDireccionUnidadSupervisada=null;
		if(rowid!=null && accion!='insertar'){
			var row=$('#gridDireccionAgente').jqGrid("getRowData",rowid);
			idDireccionUnidadSupervisada=row.idDirccionUnidadSuprvisada;			
		}
		
        $.ajax({
            url:baseURL + "pages/direccionAgente/abrirMantenimientoDireccionAgente",
            type:'get',
            async:false,
            data:{
            	accion: accion,
            	idDirccionUnidadSuprvisada:idDireccionUnidadSupervisada
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoDireccionAgente").html(data);
                $("#dialogMantenimientoDireccionAgente").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "900",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: title,
                    close: function(event, ui) {
        				$(this).empty();
        			}
                });
                if(accion=='consultar'){
                	$("#frmMantDireccionUnidadSupervisada :input").prop("disabled", true);
                	$("#btnGuardarMantDireccionAgente").css("display", "none");
                } else {
                	//$("#frmMantDireccionUnidadSupervisada :input").prop("disabled", false);
                	$("#btnGuardarMantDireccionAgente").css("display", "block");
                }
            },
            error:errorAjax
        });
	}
	
	function validarActualizarDireccionUnidadSupervisada (accion, rowid){
		if(accion=='eliminar'){
			pregunta = constant.preguntaConfirmacion.remove;
			confirmer.open(pregunta,"direccionAgente.procesarActualizarDireccionUnidadSupervisada('"+accion+"','"+rowid+"')");
		} 
	}
	
	function procesarActualizarDireccionUnidadSupervisada (accion, rowid){
		var row=$('#gridDireccionAgente').jqGrid("getRowData",rowid);
	    $.ajax({
	        url:baseURL + "pages/direccionAgente/eliminarDireccionAgente",
	        type:'post',
	        async:false,
	        data:{
	        	idDirccionUnidadSuprvisada: row.idDirccionUnidadSuprvisada
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                direccionAgente.procesarGridDireccionUnidadSupervisada();
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    }); 
	}
	return {
		inicio:inicio,
		procesarGridDireccionUnidadSupervisada:procesarGridDireccionUnidadSupervisada,
		abrirDireccionAgente:abrirDireccionAgente,
		validarActualizarDireccionUnidadSupervisada:validarActualizarDireccionUnidadSupervisada,
		procesarActualizarDireccionUnidadSupervisada:procesarActualizarDireccionUnidadSupervisada
	};		
})();
$(function(){	
	confirmer.start();
	boton.closeDialog();
	direccionAgente.inicio();
});