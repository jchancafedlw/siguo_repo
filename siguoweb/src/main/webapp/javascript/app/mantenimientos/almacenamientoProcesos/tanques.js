/**
* Resumen                        
* Objeto                 : tanques.js
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de tanques.
* Fecha de Creación      : 22/07/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/

var botonConformidadMensaje=constant.estado.inactivo;
var mantenimientoCertificadosTanque ={
		procesarGridCertificadosTanque: function(nombreGrid, codigoCertificado, accion){			
			var nombres=[];
	        var columnas=[];
	        var tipoCertificado;	        
	        switch(nombreGrid){
	        	case constant.nombreGridAlmacenamientoProcesos.conformidad:
	        		tipoCertificado=constant.tipoCertificado.conformidad;
	        		nombres = ['idCertificadoTanque','N° de Certificado','idEntidadCertificadora.idMaestroColumna','Entidad Certificadora','Fecha de Emisión',
	        		           'idDocumentoAdjunto.idDocumentoAdjunto','Adjunto','Descargar','Estado',
	        		           'idTipoCertificadoTanque','idTanque'];
	        		columnas = [
	        		            { name : "idCertificadoTanque", width : 50, sortable : false, hidden: true, align : "center" },
	        		            
	        		            { name : "numeroCertificado", width : 90, sortable : false, hidden: false, align : "center" },
	        		            { name : "idEntidadCertificadora.idMaestroColumna", width : 10, sortable : false, hidden: true, align : "center"},
	        		            { name : "idEntidadCertificadora.descripcion", width : 200, sortable : false, hidden: false, align : "center"},
	        		            { name : "fechaEmision", width: 68, sortable: false, align: "left", align : "center", formatter:fecha},
	        		            { name : "idDocumentoAdjunto.idDocumentoAdjunto", width : 10, sortable : false, hidden: true, align : "center"},
	        		            { name : "idDocumentoAdjunto.nombreArchivo", width : 200, sortable : false, hidden: false, align : "center"},
	        		            { name : "idDocumentoAdjunto.rutaAlfresco", width: 70,align: "center",formatter: "descargarFileCertificado"},
	        		            { name : "estadoVigencia", width : 60, sortable : false, hidden: false, align : "center" },
	        		            
	        		            { name : "idTipoCertificadoTanque", width : 50, sortable : true, hidden: true, align : "center" },
	        		            { name : "idTanque", width : 50, sortable : false, hidden: true, align : "center" }
	        		            ];
					   			
					   			break;
	        	case constant.nombreGridAlmacenamientoProcesos.inspeccion:
	        		tipoCertificado=constant.tipoCertificado.inspeccion;	        		
	        		nombres = ['idCertificadoTanque','N° de Certificado','idEntidadCertificadora.idMaestroColumna','Entidad Certificadora','Vida Útil (años)','idUnidadMedidaVidaUtil',
	                           'Fecha de Inspección','Fecha de Próxima Inspección','Espesor  Tapas (mm)','Espesor Cuerpo (mm)','idDocumentoAdjunto.idDocumentoAdjunto','Adjunto','Descargar','Estado','idTipoCertificadoTanque','idTanque'];
	        		columnas = [
	        		            { name : "idCertificadoTanque", width : 50, sortable : false, hidden: true, align : "center" },
	        		            
	        		            { name : "numeroCertificado", width : 90, sortable : false, hidden: false, align : "center" },
	        		            { name : "idEntidadCertificadora.idMaestroColumna", width : 10, sortable : false, hidden: true, align : "center"},
	        		            { name : "idEntidadCertificadora.descripcion", width : 200, sortable : false, hidden: false, align : "center"},
	        		            { name : "vidaUtil", width : 50, sortable : false, hidden: false, align : "center" },
	        		            { name : "idUnidadMedidaVidaUtil", width : 10, sortable : true, hidden: true, align : "center" },
	        		            { name : "fechaUltimaInspeccion", width: 120, sortable: false, align: "left", align : "center", formatter:fecha},
	        		            { name : "fechaProximaInspeccion", width: 120, sortable: false, align: "left", align : "center", formatter:fecha},
	        		            { name : "espesorTapaActual",hidden: false,width : 50,align : "center",sortable : false},
	        		            { name : "espesorCuerpoActual",hidden: false,width : 50,align : "center",sortable : false},
	        		            { name : "idDocumentoAdjunto.idDocumentoAdjunto", width : 10, sortable : false, hidden: true, align : "center"},
	        		            { name : "idDocumentoAdjunto.nombreArchivo", width : 160, sortable : false, hidden: false, align : "center"},
	        		            { name : "idDocumentoAdjunto.rutaAlfresco", width: 70,align: "center",formatter: "descargarFileCertificado"},
	        		            { name : "estadoVigencia", width : 60, sortable : false, hidden: false, align : "center" },
	        		            { name : "idTipoCertificadoTanque", width : 50, sortable : true, hidden: true, align : "center" },
	        		            { name : "idTanque", width : 50, sortable : false, hidden: true, align : "center" }
	        		            ];
					   			
					   			break;
	        }
		    var url=baseURL + "pages/tanque/findCertificadosTanque";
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
		        	idTanque: $('#idTanque').val(),
		        	codigoCertificado: codigoCertificado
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
		        caption: "Listado de Certificados",
		        jsonReader: {
		            root: "filas",
		            page: "pagina",
		            total: "total",
		            records: "registros",
		            repeatitems: false,
		            id: "idCertificadoTanque"
		        },
		        onSelectRow: function(rowid, status) {
		            grid.resetSelection();
		        },
		        onRightClickRow: function(rowid, iRow, iCol, e) {
		        	if(accion!=constant.accion.consultar){		        		
			            $('#linkConsultar'+nombreGrid).attr('onClick', 'mantenimientoCertificadosTanque.abrirMantenimientoCertificadosTanque("consultar","'+rowid +'","grid'+nombreGrid+'","'+tipoCertificado+'")');
			            $('#linkEditar'+nombreGrid).attr('onClick', 'mantenimientoCertificadosTanque.abrirMantenimientoCertificadosTanque("modificar","'+rowid +'","grid'+nombreGrid+'","'+tipoCertificado+'")');
			            $('#linkEliminar'+nombreGrid).attr('onClick', 'mantenimientoCertificadosTanque.validarEliminarCertificadoTanque("'+ rowid +'","'+nombreGrid+'")');
			            
			            if($('#divEnlaceTagConsultar'+nombreGrid+' input').html()!=null){
			                $('#contextMenu'+nombreGrid+' li a[value="CO-TANQUE"]').html($('#divEnlaceTagConsultar'+nombreGrid).html());
			            } else {  
			                $('#contextMenu'+nombreGrid+' li a[value="CO-TANQUE"]').remove();
			            }
			            
			            if($('#divEnlaceTagEditar'+nombreGrid+' input').html()!=null){
			                $('#contextMenu'+nombreGrid+' li a[value="MO-TANQUE"]').html($('#divEnlaceTagEditar'+nombreGrid).html());
			            } else {  
			                $('#contextMenu'+nombreGrid+' li a[value="MO-TANQUE"]').remove();
			            }
			            
			            if($('#divEnlaceTagEliminar'+nombreGrid+' input').html()!=null){
			                $('#contextMenu'+nombreGrid+' li a[value="EL-TANQUE"]').html($('#divEnlaceTagEliminar'+nombreGrid).html());
			            } else {  
			                $('#contextMenu'+nombreGrid+' li a[value="EL-TANQUE"]').remove();
			            }
		        	}
		        },
		        loadComplete: function(data){
		        	if(accion!=constant.accion.consultar){
			        	$('#contextMenu'+nombreGrid).parent().css('opacity',1);
			        	$('#contextMenu'+nombreGrid).parent().remove();
			        	if($('#tipo').val()!='CO'){	 
				            $('#divContextMenu'+nombreGrid).html("<ul id='contextMenu"+nombreGrid+"'>"
				            		+"<li> <a value='CO-TANQUE'></a></li>"
				        			+"<li> <a value='MO-TANQUE'></a></li>"
				        			+"<li> <a value='EL-TANQUE'></a></li>"
				                + "</ul>");
			        	}else{
			        		 $('#divContextMenu'+nombreGrid).html("<ul id='contextMenu"+nombreGrid+"'>"
			        				+"<li> <a value='CO-TANQUE'></a></li>"
					                + "</ul>");
			        	}
			            $('#contextMenu'+nombreGrid).puicontextmenu({
			                target: $('#grid'+nombreGrid)
			            });
						
			            if(nombreGrid==constant.nombreGridAlmacenamientoProcesos.conformidad && (data.registros)!=0){
			            	botonConformidadMensaje=constant.estado.activo;
			        	}else if(nombreGrid==constant.nombreGridAlmacenamientoProcesos.conformidad && (data.registros)==0 && accion!=constant.accion.insertar){
			        		botonConformidadMensaje=constant.estado.inactivo;
			        	}
		        	}
		        }
	    });
	},
	abrirMantenimientoCertificadosTanque: function (accion, rowid, idGrid, tipoCertificado){
			var titutloCertificado=tipoCertificado;
			if(titutloCertificado==constant.tipoCertificado.inspeccion)
				titutloCertificado=constant.tipoCertificado.titulo;
			switch (accion){
		        case constant.accion.insertar :
		            title="Nuevo Certificado de "+titutloCertificado;break;
		        case constant.accion.modificar :
		            title="Editar Certificado de "+titutloCertificado;break;
		        case constant.accion.consultar :
		            title="Consultar Certificado de "+titutloCertificado;break;
		        default :
		            title="";break;
			}
			
			var row=$('#'+idGrid).jqGrid("getRowData",rowid);
	        $.ajax({
	            url:baseURL + "pages/tanque/abrirMantenimientoCertificadosTanque",
	            type:'POST',
	            async:false,
	            data:{
	            	accion: accion,
	            	tipoCertificado: tipoCertificado,
	            	
	            	idCertificadoTanque:row.idCertificadoTanque,
	            	numeroCertificado: row.numeroCertificado,
	            	'idEntidadCertificadora.idMaestroColumna': row['idEntidadCertificadora.idMaestroColumna'],
	            	fechaEmision: row.fechaEmision,
	            	fechaUltimaInspeccion: row.fechaUltimaInspeccion,
	            	fechaProximaInspeccion: row.fechaProximaInspeccion,
	            	vidaUtil: row.vidaUtil,
	            	idUnidadMedidaVidaUtil: row.idUnidadMedidaVidaUtil,
	            	estado: row.estado,
	            	idTipoCertificadoTanque: row.idTipoCertificadoTanque,
	            	idTanque: row.idTanque,
	            	'idDocumentoAdjunto.idDocumentoAdjunto': row['idDocumentoAdjunto.idDocumentoAdjunto'],
	            	'idDocumentoAdjunto.nombreArchivo': row['idDocumentoAdjunto.nombreArchivo'],
	            	'idDocumentoAdjunto.rutaAlfresco': row['idDocumentoAdjunto.rutaAlfresco'],
	            	espesorTapaActual : row["espesorTapaActual"],
	            	espesorCuerpoActual : row["espesorCuerpoActual"]
	            },
	            beforeSend:loading.open,
	            success:function(data){
	                loading.close();
	                $("#dialogMantenimientoCertificadosTanque").html(data);
	                $("#dialogMantenimientoCertificadosTanque").dialog({
	                    resizable: false,
	                    draggable: true,
	                    autoOpen: true,
	                    height:"auto",
	                    width: "auto",
	                    modal: true,
	                    dialogClass: 'dialogModal',
	                    title: title,
	                    closeText: "Cerrar"
	                });
	                if(accion==constant.accion.consultar){
	                	$('#botonGuardarCertificadoTanque').find('div').removeAttr('style');
	                	$('#botonGuardarCertificadoTanque div').attr('style', 'display:none');
	                	
	                	$('#botonEditarCertificadoTanque').find('div').removeAttr('style');
	                	$('#botonEditarCertificadoTanque div').attr('style', 'display:none');
	                	
	                	$('#formularioCertificado input, #formularioCertificado select').attr('disabled', true);
	                }else if(accion==constant.accion.insertar){
	                	$('#botonEditarCertificadoTanque').find('div').removeAttr('style');
	                	$('#botonEditarCertificadoTanque div').attr('style', 'display:none');
	                }else if(accion==constant.accion.modificar){
	                	$('#botonGuardarCertificadoTanque').find('div').removeAttr('style');
	                	$('#botonGuardarCertificadoTanque div').attr('style', 'display:none');
	                }
	            },
	            error:errorAjax
	        });
		
	},
	
	validarEliminarCertificadoTanque: function (rowid, idGrid){
		confirmer.open(constant.preguntaConfirmacion.remove,"mantenimientoCertificadosTanque.procesarEliminarCertificadoTanque('"+rowid+"','"+idGrid+"')");
	},
	procesarEliminarCertificadoTanque: function (rowid, idGrid){
		var grid;
		if(idGrid==constant.nombreGridAlmacenamientoProcesos.conformidad){
			grid=constant.codigoTipoCertificado.conformidad;
		}else if(idGrid==constant.nombreGridAlmacenamientoProcesos.inspeccion){
			grid=constant.codigoTipoCertificado.inspeccion;
		}
	    $.ajax({
	        url:baseURL + "pages/tanque/eliminarCertificadoTanque",
	        type:'post',
	        async:false,
	        data:{
	        	idCertificadoTanque: rowid
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                mantenimientoCertificadosTanque.procesarGridCertificadosTanque(idGrid,grid,constant.accion.modificar);
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	}
};

var mantenimientoTanque ={
		procesarGridTanques: function(nombreGrid){
	    var nombres = ['Id','Tanque N°'
	                    ,'N° Serie','Tipo de Tanque','idTipoTanque.idMaestroColumna','Tipo de Instalación','idTipoInstalacion.idMaestroColumna','Capacidad Nominal (gal.)'
	                    ,'estado','idUnidadMedidaCapNom','anioFabricacion','presionDisenio'
	                    ,'idUnidadMedidaPreDis','presionPrueba','idUnidadMedidaPrePru','pruebaRadiografica'
	                    ,'idUnidadMedidaPruRad','diametroInterior','idUnidadMedidaDiaInt','diametroExterior'
	                    ,'idUnidadMedidaDiaExt','longitudCilindro','idUnidadMedidaLonCil','longitudTotal'
	                    ,'idUnidadMedidaLonTot','espesorTapas','idUnidadMedidaEspTap','espesorCuerpo'
	                    ,'idUnidadMedidaEspCue','materialTapas','materialCuerpo','idUnidadSupervisada.idUnidadSupervisada'];
	    var columnas = [
	        { name : "idTanque", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "numeroTanque", width : 55, sortable : false, hidden: false, align : "center" },
	        { name : "serie", width :180, sortable : false, hidden: false, align : "left"},
	        { name : "idTipoTanque.descripcion", width : 190, sortable : false, hidden: false, align : "center"},
	        { name : "idTipoTanque.idMaestroColumna", width : 190, sortable : false, hidden: true, align : "center"},
	        { name : "idTipoInstalacion.descripcion", width : 190, sortable : false, hidden: false, align : "center" },
	        { name : "idTipoInstalacion.idMaestroColumna", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "capacidadNominal", width : 80, sortable : false, hidden: false, align : "center" },
	        
	        { name : "estado", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaCapNom", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "anioFabricacion", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "presionDisenio", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaPreDis", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "presionPrueba", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaPrePru", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "pruebaRadiografica", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaPruRad", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "diametroInterior", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaDiaInt", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "diametroExterior", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaDiaExt", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "longitudCilindro", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaLonCil", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "longitudTotal", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaLonTot", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "espesorTapas", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaEspTap", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "espesorCuerpo", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadMedidaEspCue", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "materialTapas", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "materialCuerpo", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadSupervisada.idUnidadSupervisada", width : 150, sortable : false, hidden: true, align : "center"}
	  	];
	    
	    var url = "/siguoweb/pages/tanque/findTanques";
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
            caption: "Listado de Tanques",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idTanque"
            },
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkConsultarTanque').attr('onClick', 'mantenimientoTanque.abrirMantenimientoTanques("consultar","'+rowid +'","gridTanques")');
                $('#linkEditarTanque').attr('onClick', 'mantenimientoTanque.abrirMantenimientoTanques("modificar","'+rowid +'","gridTanques")');
                $('#linkEliminarTanque').attr('onClick', 'mantenimientoTanque.validarEliminarTanque("' + rowid +'")');
                
                if($('#divEnlaceTagConsultarTanque input').html()!=null){
                    $('#contextMenuTanques li a[value="CO-TANQUE"]').html($('#divEnlaceTagConsultarTanque').html());
                } else {  
                    $('#contextMenuTanques li a[value="CO-TANQUE"]').remove();
                }
                
                if($('#divEnlaceTagEditarTanque input').html()!=null){
                    $('#contextMenuTanques li a[value="MO-TANQUE"]').html($('#divEnlaceTagEditarTanque').html());
                } else {  
                    $('#contextMenuTanques li a[value="MO-TANQUE"]').remove();
                }
                
                if($('#divEnlaceTagEliminarTanque input').html()!=null){
                    $('#contextMenuTanques li a[value="EL-TANQUE"]').html($('#divEnlaceTagEliminarTanque').html());
                } else {  
                    $('#contextMenuTanques li a[value="EL-TANQUE"]').remove();
                }
            },
            loadComplete: function(data){
            	$('#contextMenuTanques').parent().css('opacity',1);
            	$('#contextMenuTanques').parent().remove();
            	if($('#tipo').val()!='CO'){	
	                $('#divContextMenuTanques').html("<ul id='contextMenuTanques'>"
	                		+"<li> <a value='CO-TANQUE'></a></li>"
	            			+"<li> <a value='MO-TANQUE'></a></li>"
	            			+"<li> <a value='EL-TANQUE'></a></li>"
	                    + "</ul>");
            	}else{
            		 $('#divContextMenuTanques').html("<ul id='contextMenuTanques'>"
                     		+"<li> <a value='CO-TANQUE'></a></li>"
                         + "</ul>");
            	}
                $('#contextMenuTanques').puicontextmenu({
                    target: $('#gridTanques')
                });
                $('#correlativo').val(data.registros+1);
            }
        });
	},
	
	abrirMantenimientoTanques: function(accion, rowid, idGrid){
		switch (accion){
	        case constant.accion.insertar :
	            title="Nuevo Tanque";break;
	        case constant.accion.modificar :
	            title="Editar Tanque";break;
	        case constant.accion.consultar :
	        	$('#formularioTanque input, #formularioTanque select').attr('disabled', true);
	            title="Consultar Tanque";break;
	            
	        default :
	            title="";break;
		}
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
        $.ajax({
            url:baseURL + "pages/tanque/abrirMantenimientoTanques",
            type:'POST',
            async:false,
            data:{
            	accion: accion,
            	idTanque:row.idTanque,
            	numeroTanque: row.numeroTanque,
            	estado: row.estado,
            	serie: row.serie,
            	capacidadNominal		: row.capacidadNominal,
            	idUnidadMedidaCapNom	: row.idUnidadMedidaCapNom,
            	'idTipoInstalacion.idMaestroColumna' 		: row['idTipoInstalacion.idMaestroColumna'],
            	anioFabricacion 		: row.anioFabricacion,
            	presionDisenio 			: row.presionDisenio,
            	idUnidadMedidaPreDis 	: row.idUnidadMedidaPreDis,
            	presionPrueba 			: row.presionPrueba,
            	idUnidadMedidaPrePru 	: row.idUnidadMedidaPrePru,
            	pruebaRadiografica 		: row.pruebaRadiografica,
            	idUnidadMedidaPruRad 	: row.idUnidadMedidaPruRad,
            	diametroInterior 		: row.diametroInterior,
            	idUnidadMedidaDiaInt 	: row.idUnidadMedidaDiaInt,
            	diametroExterior 		: row.diametroExterior,
            	idUnidadMedidaDiaExt 	: row.idUnidadMedidaDiaExt,
            	longitudCilindro		: row.longitudCilindro,
            	idUnidadMedidaLonCil 	: row.idUnidadMedidaLonCil,
            	longitudTotal 			: row.longitudTotal,
            	idUnidadMedidaLonTot 	: row.idUnidadMedidaLonTot,
            	espesorTapas 			: row.espesorTapas,
            	idUnidadMedidaEspTap 	: row.idUnidadMedidaEspTap,
            	espesorCuerpo 			: row.espesorCuerpo,
            	idUnidadMedidaEspCue 	: row.idUnidadMedidaEspCue,
            	materialTapas 			: row.materialTapas,
            	materialCuerpo 			: row.materialCuerpo,
            	'idTipoTanque.idMaestroColumna' 			: row['idTipoTanque.idMaestroColumna'],
            	'idUnidadSupervisada.idUnidadSupervisada' 	: row['idUnidadSupervisada.idUnidadSupervisada']
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoTanques").html(data);
                $("#dialogMantenimientoTanques").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "auto",
                    position: ['center', 'top+60'],
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: title,
                    closeText: "Cerrar",
                    close: function(event, ui) {
                        $(this).empty();
                    }
                });
                if(accion==constant.accion.consultar){
                	$('#botonGuardarTanque, #botonNuevaConformidad, #botonNuevaInspeccion').find('div').removeAttr('style');
                	$('#botonEditarTanque div,#botonGuardarTanque div,#botonNuevaConformidad div,#botonNuevaInspeccion div').attr('style', 'display:none');
                	
                	$('#formularioTanque input, #formularioTanque select').attr('disabled', true);
                }else if(accion==constant.accion.insertar){
                	$('#botonNuevaConformidad input,#botonNuevaInspeccion input').attr('style', 'display:none');
                	$('#idNumeroTanque').val($('#correlativo').val());
                	
                	$('#botonEditarTanque').find('div').removeAttr('style');
                	$('#botonEditarTanque div').attr('style', 'display:none');
                }else if(accion==constant.accion.modificar){
                	$('#botonGuardarTanque').find('div').removeAttr('style');
                	$('#botonGuardarTanque div').attr('style', 'display:none');
                }
                // Certificados de Conformidad
            	mantenimientoCertificadosTanque.procesarGridCertificadosTanque(constant.nombreGridAlmacenamientoProcesos.conformidad,constant.codigoTipoCertificado.conformidad,accion);
            	// Certificados de Inspección API 510
            	mantenimientoCertificadosTanque.procesarGridCertificadosTanque(constant.nombreGridAlmacenamientoProcesos.inspeccion,constant.codigoTipoCertificado.inspeccion,accion);
            },
            error:errorAjax
        });
	},
	validarEliminarTanque: function (rowid){
		confirmer.open(constant.preguntaConfirmacion.remove,"mantenimientoTanque.procesarEliminarTanque('"+rowid+"','"+false+"')");
	},
	procesarEliminarTanque: function (rowid, eliminarCertificado){
		var row = $('#gridTanques').jqGrid('getRowData', rowid);
	    $.ajax({
	        url:baseURL + "pages/tanque/eliminarTanque",
	        type:'post',
	        async:false,
	        data:{
	        	idTanque: rowid,
	        	eliminarCertificado: eliminarCertificado
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                mantenimientoTanque.procesarGridTanques(constant.nombreGridAlmacenamientoProcesos.tanque);
	            }else if(data.resultado=="RESTRICT"){
	            	confirmer.open(data.mensaje,"mantenimientoTanque.procesarEliminarTanque('"+rowid+"','"+true+"')");
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	}
};

jQuery.extend($.fn.fmatter, {
    descargarFileCertificado: function(cellvalue, options, rowdata) {
        var nombreArchivo=rowdata.idDocumentoAdjunto.nombreArchivo;
        var rutaAlfresco=rowdata.idDocumentoAdjunto.rutaAlfresco;
        var aplicationSpace='SIGUO';
        var enlaceCertificado=baseURL + 'pages/tanque/descargaArchivoAlfresco';
        var sel = '';
        if (nombreArchivo != null && nombreArchivo != '' && nombreArchivo != undefined){
        	 sel='<form method="post" action="'+enlaceCertificado+'">'+        	 
             		'<input type="hidden" name="nombreArchivo" value="'+nombreArchivo +'"></input>'+
             		'<input type="hidden" name="rutaAlfresco" value="'+rutaAlfresco +'"></input>'+
             		'<input type="hidden" name="aplicacionSpace" value="'+aplicationSpace +'"></input>'+
             		'<input type="submit" value="submit" style="display:none;"></input>'+
             		'<a class="link" href="javascript:;" onclick="parentNode.submit();">'+
             			'<img class="vam" width="17" height="18" src="'+baseURL+'images/stickers.png">'+
             		'</a>';
        	 	'</form>';
        }
        return sel;
    }
});

$(function(){
	$('#btnNuevoTanque').click(function() {mantenimientoTanque.abrirMantenimientoTanques(constant.accion.insertar,"",'gridTanques');});
	confirmer.start();
	boton.closeDialog();
	mantenimientoTanque.procesarGridTanques(constant.nombreGridAlmacenamientoProcesos.tanque);	
	
});


