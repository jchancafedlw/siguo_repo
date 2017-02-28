var naccion="";
var validaNuevoAspersor = -1;
var validaTanque = -1;
var contadorAspersores=0;
var contadorTanques;
var totalAspersores =0;
var idTanque;
var aspersorView = (function(){ 
	 var path="pages/valvulaActuacion";
	 function procesarGridAspersor(){	
		// Listar Aspersor
	 	var nombres = ['idAspersor', 'idUnidadSupervisada', 'idTipoUbicacionAspersor', 'estadoUbicacion', 'Ubicaci&oacute;n', 'idTanque', 'idTipoInstalacion', 'Tipo Instalaci&oacute;n', 'N° Serie', 'Cantidad', 'Marca','Modelo','Angulo de Descarga', 'Factor K'];
	    var columnas = [
	        { name : "idAspersor", width : 20, sortable : false, hidden:true, align : "left" },
			{ name : "idUnidadSupervisada", width : 20, sortable : false, hidden:true, align : "left" },
			{ name : "tipoUbicacionAspersor.idMaestroColumna", width : 20, sortable : false, hidden:true, align : "left" },
			{ name : "estadoUbicacion", width : 20, sortable : false, hidden:true, align : "left" },
			{ name : "tipoUbicacionAspersor.descripcion", width : 175, sortable : false, align : "left" },
			{ name : "tanque.idTanque", width : 20, sortable : false, hidden:true, align : "left" },
			{ name : "tanque.idTipoInstalacion.idMaestroColumna", width : 20, sortable : false, hidden:true, align : "left" },
			{ name : "tanque.idTipoInstalacion.descripcion", width : 100, sortable : false, align : "center", formatter:"formatoVacioTipoInstalacion" },
			{ name : "tanque.serie", width : 120, sortable : false, align : "center", formatter:"formatoVacioSerie" },
			{ name : "cantidad", width : 60, sortable : false, align : "center" },
			{ name : "marca", width : 130, sortable : false, align : "left" },
			{ name : "modelo", width : 150, sortable : false, align : "left" },
			{ name : "anguloDescarga", width : 50, sortable : false, align : "center" },
			{ name : "factork", width : 102, sortable : false, align : "center",formatter:"formatoFactork" }				
	    ];
	    
	    var nombreGrid="Aspersor";
	    var url = baseURL +"pages/aspersor/listarAspersor"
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
            	idUnidadSupervisada: $('#idUnidadSupervisadaAspersor').val()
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
            caption: "Listado de Aspersores",
            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "idAspersor" },
            onSelectRow: function(rowid, status) {
                //grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkConsultarAspersor').attr('onClick', 'aspersorView.abrirAspersor("consultar","'+rowid+'")');
                $('#linkEditarAspersor').attr('onClick', 'aspersorView.abrirAspersor("modificar","'+rowid +'")');
                $('#linkEliminarAspersor').attr('onClick', 'aspersorView.validarActualizarAspersor("eliminar","'+rowid+'")');
                
                if($('#divEnlaceTagConsultarAspersor input').html()!=null){
                    $('#contextMenuAspersor li a[value="CO-ASPERSOR"]').html($('#divEnlaceTagConsultarAspersor').html());
                } else {  
                    $('#contextMenuAspersor li a[value="CO-ASPERSOR"]').remove();
                }
                
                if($('#divEnlaceTagEditarAspersor input').html()!=null){
                    $('#contextMenuAspersor li a[value="MO-ASPERSOR"]').html($('#divEnlaceTagEditarAspersor').html());
                } else {  
                    $('#contextMenuAspersor li a[value="MO-ASPERSOR"]').remove();
                }
                
                if($('#divEnlaceTagEliminarAspersor input').html()!=null){
                    $('#contextMenuAspersor li a[value="EL-ASPERSOR"]').html($('#divEnlaceTagEliminarAspersor').html());
                } else {  
                    $('#contextMenuAspersor li a[value="EL-ASPERSOR"]').remove();
                }
            },
            loadComplete: function(data){
            	$('#contextMenuAspersor').parent().css('opacity',1);
            	$('#contextMenuAspersor').parent().remove();
            	if($('#tipo').val()!='CO'){
	                $('#divContextMenuAspersor').html("<ul id='contextMenuAspersor'>"
	                		+"<li><a value='CO-ASPERSOR'></a></li>"
	            			+"<li><a value='MO-ASPERSOR'></a></li>"
	            			+"<li><a value='EL-ASPERSOR'></a></li>"
	                    + "</ul>");
            	} else {
            		$('#divContextMenuAspersor').html("<ul id='contextMenuAspersor'>"
	                		+"<li><a value='CO-ASPERSOR'></a></li>"
	                    + "</ul>");
            	}
                $('#contextMenuAspersor').puicontextmenu({
                    target: $('#grid'+nombreGrid)
                });
                totalAspersores = data.totalAspersores;
                contadorAspersores =  data.contadorAspersores;
                contadorTanques = data.contadorTanques;
                totalTanques = data.totalTanques;
            }
        }); 
	 }
	 
	 function abrirAspersor (accion, rowid){		
		switch (accion){
	        case 'insertar' :
	            title="Nuevo Aspersor";break;
	        case 'modificar' :
	            title="Editar Aspersor";break;
	        case 'consultar' :
	            title="Consultar Aspersor";break;
	            $('#formMantAspersor input, #formMantAspersor select,#formMantAspersor textarea,#formMantAspersor checkbox').attr('readonly', true);		            
	        default :
	            title="";break;
		}
		var tipoAspersor="";
		var rowdata=$('#gridAspersor').jqGrid("getRowData",rowid);
		var idAspersor=null;
		if(accion!='insertar'){
			idAspersor=rowdata.idAspersor;
			if(accion=='modificar' || accion=='consultar'){
	        	if(rowdata["tanque.idTanque"]!=""){
	        		tipoAspersor = "tipoTanque";
	        		$('#tipoAspersor').val("tipoTanque");
	        	}        	
	        }
		}	
        $.ajax({
            url:baseURL + "pages/aspersor/abrirMantenimientoAspersor",
            type:'GET',
            async:false,
            data:{
            	accion: accion,
            	idAspersor: idAspersor,
            	tipoAspersor : tipoAspersor,
            	idTanque : rowdata["tanque.idTanque"],
            	idUnidadSupervisada: $('#idUnidadSupervisadaAspersor').val(),
            	ubicacionSeleccionada:rowdata["tipoUbicacionAspersor.idMaestroColumna"]
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantAspersor").html(data);                
                $("#dialogMantAspersor").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "1150",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: title,
                    close: function(event, ui) {
        				$(this).empty();
        			}
                });
                
                if(accion=='consultar'){
                	$("#formMantAspersor :input").prop("disabled", true);
                	if(rowdata["tanque.idTanque"]==""){
                		$('#gridContenedorDetalleAspersor').attr('style','display:none'); 
                	}
                }
                if(accion=='modificar'){
                	if(rowdata["tanque.idTanque"]==""){
                		$('#gridContenedorDetalleAspersor').attr('style','display:none'); 
                	}
                	if(rowdata["tanque.idTanque"]!=""){
                	   $('#tipoAspersor').val("tipoTanque");
                	}	
                	$("#aspersor").val(rowdata.idAspersor);
                	$("#accion").val(accion);
                }
            },
            error:errorAjax
        }); 
	 }
	 
	 function validarActualizarAspersor (accion, rowid){
		 if(accion=='eliminar') { 
			 confirmer.open(constant.preguntaConfirmacion.remove,"aspersorView.procesarActualizarAspersor('"+rowid+"')");
		 }
	}
	 
	 function procesarActualizarAspersor(rowid){
		 var row=$('#gridAspersor').jqGrid("getRowData",rowid);
		 $.ajax({
			url: baseURL + "pages/aspersor/eliminarAspersor",
	        type:'post',
	        async:false,
	        data:{
	        	idAspersor:row.idAspersor,
	        	idTanque  :row["tanque.idTanque"]
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                  contadorAspersores--;
	               if(idTanque!=null){
	            	  contadorTanques--;
	               }
	                
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	     });  
		
		 aspersorView.procesarGridAspersor();
	 }
	 
	 function inicioAspersor(){
			$('#btnNuevoAspersorDlg').click(function() {
				if( contadorAspersores == totalAspersores ){
					mensajeGrowl("warn", "No se puede ingresar m&aacute;s Aspersores","");
				}else{
					aspersorView.abrirAspersor('insertar', null);
					naccion = "insertar";
				}
				if(contadorTanques == totalTanques){
					$('#gridContenedorDetalleAspersor').attr('style','display:none'); 
				}
			});
			aspersorView.procesarGridAspersor();
	}
	return {
		procesarGridAspersor: procesarGridAspersor,
		inicioAspersor: inicioAspersor,
		abrirAspersor: abrirAspersor,
		validarActualizarAspersor: validarActualizarAspersor,
		procesarActualizarAspersor:procesarActualizarAspersor
	};		
})();

jQuery.extend($.fn.fmatter, { 
	formatoVacioTipoInstalacion: function(cellvalue, options, rowdata) {    	
		var html="--";
		if(rowdata.tanque!=null && rowdata.tanque.idTipoInstalacion!=null && rowdata.tanque.idTipoInstalacio.descripcion!=null){
			html=rowdata.tanque.idTipoInstalacio.descripcion;
		}
		return html; 
    },
    formatoVacioSerie: function(cellvalue, options, rowdata) {    	
		var html="--";
		if(rowdata.tanque!=null && rowdata.tanque.serie!=null){
			html=rowdata.tanque.serie;
		}
		return html; 
    },
    formatoFactork: function(cellvalue, options, rowdata) {
    		var html="";		
    		var factor=rowdata.factork+"";
    		if(factor.indexOf('.')!=-1){
    			if(factor.split(".")[1].length < 2){    
    				if( isNaN( parseFloat( factor ) ) ) return;
    				factor = parseFloat(factor).toFixed(2);
    		    }  
    		} 
    		else if (factor.indexOf('.')==-1 && factor.length!=0){ 
    			factor = factor+'.00';
    		}
    		if(factor!=null){
    			html=factor;
    		}
    		return html; 
        }

});   
$(function(){	
	confirmer.start();
	boton.closeDialog();
	aspersorView.inicioAspersor();
});