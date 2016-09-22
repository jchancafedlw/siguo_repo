/**
* Resumen                        
* Objeto                 : almacenamientoAgua.js
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de AlmacenamientoAgua.
* Fecha de Creación      : 15/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Víctor Rojas
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/

var mantenimientoAlmacenamientoAgua = {
	procesamientoGridAlmacenamientoAgua : function(nombreGrid) {
		var nombres = 	['Pozo&#92;Tanque N°','idAlmAgua','Tipo de Material','Tipo de Material','Capacidad (m3)'];
		var columnas =  [
		                 {name : "numeroAlmacenamientoAgua",width : 200,sortable : false,hidden: false,align : "center"},
		                 {name : "idAlmacenamientoAgua",width : 200,sortable : false,hidden: true,align : "center"},
			             {name : "idTipoMaterial.descripcion", width : 200,sortable : false,hidden: false,align : "center"},
			             {name : "idTipoMaterial.idMaestroColumna", width : 200,sortable : false,hidden: true,align : "center"},
			             {name : "capacidadAlmacenamiento", width : 200,sortable : false,hidden: false,align : "center", formatter:"formatoCapacidadAA"}
			             ];
		
		var url = "/siguoweb/pages/almacenamientoAgua/buscarAlmacenamientoAgua";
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
            	idUnidadSupervisada: $('#idUnidadSupervisada').val()
            },
            hidegrid: false,
            rowNum: 5,
            mtype:'GET',
            pager: "#paginacion"+nombreGrid,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: nombres,
            colModel: columnas,
            height: "auto",
            viewrecords: true,
            caption: "Listado de Almacenamiento de Agua",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idAlmacenamientoAgua",
             
            },
            
            onSelectRow: function(rowid, status) {
               grid.resetSelection();
            
            },
            
            onRightClickRow: function(rowid) {
                $('#linkVerAlmacenAgua').attr('onClick', 'mantenimientoAlmacenamientoAgua.abrirMantenimientoAlmacenamientoAgua("consultar","'+rowid +'","gridAlmacenamientoAgua")');
                $('#linkEditarAlmacenAgua').attr('onClick', 'mantenimientoAlmacenamientoAgua.abrirMantenimientoAlmacenamientoAgua("modificar","'+rowid +'","gridAlmacenamientoAgua")');
                $('#linkEliminarAlmacenAgua').attr('onClick', 'mantenimientoAlmacenamientoAgua.validarEliminarAlmacenamientoAgua("' + rowid + '","grid'+ nombreGrid +'")');
                
                if($('#divEnlaceTagVerAlmacenAgua input').html()!=null){
                    $('#contextMenuAlmacenAgua li a[value="CO-ALMACENAGUA"]').html($('#divEnlaceTagVerAlmacenAgua').html());
                } else {  
                    $('#contextMenuAlmacenAgua li a[value="CO-ALMACENAGUA"]').remove();
                }
                
                if($('#divEnlaceTagEditarAlmacenAgua input').html()!=null){
                    $('#contextMenuAlmacenAgua li a[value="MO-ALMACENAGUA"]').html($('#divEnlaceTagEditarAlmacenAgua').html());
                } else {  
                    $('#contextMenuAlmacenAgua li a[value="MO-ALMACENAGUA"]').remove();
                }
                
                if($('#divEnlaceTagEliminarAlmacenAgua input').html()!=null){
                    $('#contextMenuAlmacenAgua li a[value="EL-ALMACENAGUA"]').html($('#divEnlaceTagEliminarAlmacenAgua').html());
                } else {  
                    $('#contextMenuAlmacenAgua li a[value="EL-ALMACENAGUA"]').remove();
                }
            },
            
            loadComplete: function(data){
            	nAgua = data.registros+1;
            	
            	$('#idNumeroAlmacenamientoAgua').val(data.numeroAlmacenamientoAgua); 
            	$('#idSumaCapacidad').val(data.sumaCapacidad); 
            	 
            	$('#contextMenuAlmacenAgua').parent().css('opacity',1);
            	$('#contextMenuAlmacenAgua').parent().remove();
            	if($('#tipo').val()!='CO'){	  
            	$('#divContextMenuAlmacenAgua').html("<ul id='contextMenuAlmacenAgua'>"
                  		+"<li> <a value='CO-ALMACENAGUA'></a></li>"
              			+"<li> <a value='MO-ALMACENAGUA'></a></li>"
              			+"<li> <a value='EL-ALMACENAGUA'></a></li>"
                      + "</ul>");
            	}else{
            		$('#divContextMenuAlmacenAgua').html("<ul id='contextMenuAlmacenAgua'>"
                      		+"<li> <a value='CO-ALMACENAGUA'></a></li>"
                          + "</ul>");
            	}
                  $('#contextMenuAlmacenAgua').puicontextmenu({
                      target: $('#gridAlmacenamientoAgua')
                  });
                  twoDigits();
            }            
        });
	

	},
	abrirMantenimientoAlmacenamientoAgua: function(accion, rowid, idGrid){
		switch (accion){
        case 'insertar' :
            title="Nuevo Almacenamiento de Agua";break;
        case 'modificar' :
            title="Editar Almacenamiento de Agua";break;
        case 'consultar' :
            $('#formularioAlmacenAgua input , #formularioAlmacenAgua select').attr('disabled', true);
            title="Consultar Almacenamiento de Agua";
            break;
        default :
            title="";break;
		}
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
	    $.ajax({
        	 url:baseURL + "pages/almacenamientoAgua/mantenimientoAlmacenamientoAgua",
             type:'POST',
             async:false,
             beforeSend:loading.open,
             data:{
            	 accion:accion,
            	 numeroAlmacenamientoAgua:row.numeroAlmacenamientoAgua,
            	 idAlmacenamientoAgua:row.idAlmacenamientoAgua,
            	 'idTipoMaterial.idMaestroColumna':row['idTipoMaterial.idMaestroColumna'],
            	 capacidadAlmacenamiento:row.capacidadAlmacenamiento,
            	 'idUnidadSupervisada.idUnidadSupervisada' : row['idUnidadSupervisada.idUnidadSupervisada']
            },
            beforeSend:loading.open,
             success:function(data){
            	 loading.close();
            	 $("#dialogMantenimientoAlmacenAgua").html(data);
            	 $("#dialogMantenimientoAlmacenAgua").dialog({
                     resizable: false,
                     draggable: true,
                     autoOpen: true,
                     height:"auto",
                     width: "auto",
                     modal: true,
                     dialogClass: 'dialogModal',
                     title: title,
                     closeText: "Cerrar",
                     close: function(event, ui) {
                         $(this).empty();
                     }
                 });
            	 if( accion == 'consultar'){
            		 $('#formularioAlmacenAgua input , #formularioAlmacenAgua select').attr('disabled', true);
                     $('#btnGuardarAlmacenAgua').attr('style','display:none');
            	 }
            	 if( accion == 'insertar'){
              	     $('#idNumeroAgua').val(nAgua);
              	  
                 }
             },
             error:errorAjax
        });
        	
            
	},
	validarEliminarAlmacenamientoAgua: function(rowid, idGrid){
    	confirmer.open(constant.preguntaConfirmacion.remove, "mantenimientoAlmacenamientoAgua.procesarEliminarAlmacenamientoAgua('"+rowid+"',"+idGrid+")");
    },
    procesarEliminarAlmacenamientoAgua: function(rowid, idGrid){
		$.ajax({
			url: baseURL + "pages/almacenamientoAgua/eliminarAlmacenamientoAgua",
			type: 'post',
			async:false,
			data:{
				idAlmacenamientoAgua : rowid
			},
			beforeSend:muestraLoading,
			success:function(data){
				ocultaLoading();
				if( data.resultado=="SUCCESS"){
					mensajeGrowl("success", data.mensaje, "");
					mantenimientoAlmacenamientoAgua.procesamientoGridAlmacenamientoAgua('AlmacenamientoAgua');
				}else{
					mensajeGrowl("error", data.mensaje, "");
				}
			},
			error:errorAjax
		});
	}
    
};

jQuery.extend($.fn.fmatter, { 
	formatoCapacidadAA: function(cellvalue, options, rowdata) {  
		var html="";		
		var capacidad=rowdata.capacidadAlmacenamiento+"";
		if(capacidad.indexOf('.')!=-1){
			if(capacidad.split(".")[1].length < 2){    
				if( isNaN( parseFloat( capacidad ) ) ) return;
		    	capacidad = parseFloat(capacidad).toFixed(2);
		    }  
		} 
		else if (capacidad.indexOf('.')==-1 && capacidad.length!=0){ 
			capacidad = capacidad+'.00';
		}
		if(capacidad!=null){
			html=capacidad;
		}
		return html; 
    }
}); 

	
$(function(){
	$('#btnNuevoAlmacenAgua').click(function(){
		mantenimientoAlmacenamientoAgua.abrirMantenimientoAlmacenamientoAgua('insertar', "", 'AlmacenamientoAgua');
	});
	confirmer.start();	
	boton.closeDialog();
	mantenimientoAlmacenamientoAgua.procesamientoGridAlmacenamientoAgua('AlmacenamientoAgua');
});