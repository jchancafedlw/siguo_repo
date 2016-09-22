/**
* Resumen                        
* Objeto                 : areaProceso.js
* Descripción            : JavaScript que maneja inserción y modificación del Area Proceso.
* Fecha de Creación      : 12/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/

var numeroNuevaBomba=0;
var numeroNuevaCompresora=0;

var listasDinamicas ={
		procesarCapacidadCilindros: function(idAreaProceso){
			$.ajax({
	            url:baseURL + "pages/areaProceso/obtenerCapacidadCilindros",
	            type:'get',
	            async:false,
	            data:{
	            	idAreaProceso: idAreaProceso,
	                ajax: 'true'
	            },
	            success:function(data){
	                if(data.resultado == 0){
	                    var html='';
	                    
	                    if($('#idAreaProceso').val()!=''){
		                    for(var x = 0; x < data.listaCilindrosCapacidad.length;x++){
		                        var idCilindro = data.listaCilindrosCapacidad[x].idCilindroAreaProceso;
		                        var nombreCorto = data.listaCilindrosCapacidad[x].idProducto.nombreCorto + " Kg";
		                        var estado=data.listaCilindrosCapacidad[x].estado;
		                        var seleccionado=data.listaCilindrosCapacidad[x].seleccionado;
		                        if(estado==constant.estado.activo){
		                        	if(x==0){
		                        		html += '<div class="large"><label >Capacidad de los cilindros para envasado:</label></div>';
		                        	}
			                        html += '<div class="lbl-ap-espacio"></div>';
			                        html += '<div>';
		                        
			                        if(seleccionado==constant.estado.activo){
			                        	html += '<input id="C' + idCilindro + '" type="checkbox" name="C' + idCilindro + '" value="C' + idCilindro + '" checked />';
			                        }else{
			                        	html += '<input id="C' + idCilindro + '" type="checkbox" name="C' + idCilindro + '" value="C' + idCilindro + '"  />';
			                        }
		                        
			                        html += '<label for="C' + idCilindro + '" class="checkbox">' + nombreCorto + '</label>';
			                        html += '</div>';
		                        }
		                    }
	                    }else{
	                    	for(var x = 0; x < data.listaProductoCilindros.length;x++){
		                        var idProducto = data.listaProductoCilindros[x].idProducto;
		                        var nombreCorto = data.listaProductoCilindros[x].nombreCorto + " Kg";
		                        var estado=data.listaProductoCilindros[x].estado;
		                        if(estado==constant.estado.activo){
		                        	if(x==0){
		                        		html += '<div class="large"><label >Capacidad de los cilindros para envasado:</label></div>';
		                        	}
			                        html += '<div class="lbl-ap-espacio"></div>';
			                        html += '<div>';
			                        
			                        html += '<input id="idCi' + idProducto + '" type="checkbox" name="idCi' + idProducto + '" value="' + idProducto + '"  />';
			                        
			                        html += '<label for="idCi' + idProducto + '" class="checkbox">' + nombreCorto + '</label>';
			                        html += '</div>';
		                        }
		                    }
	                    	
	                    }
	                    $('#idCilindros').html(html);
	                    $("#idCilindros").css('display','inline-block');
	                }
	            },
	            error:errorAjax
	        });
	},
	
	procesarSistemasEnvasado: function(idAreaProceso){
		$.ajax({
            url:baseURL + "pages/areaProceso/obtenerSistemasEnvasado",
            type:'get',
            async:false,
            data:{
            	idAreaProceso: idAreaProceso,
                ajax: 'true'
            },
            success:function(data){
                if(data.resultado == 0){
                    var html='';
                    if($('#idAreaProceso').val()!=''){
	                    for(var x = 0; x < data.listaSistemasEnvase.length;x++){
	                        var idSistemaEnvasado = data.listaSistemasEnvase[x].idSistemaEnvasado;
	                        var descripcion = data.listaSistemasEnvase[x].idTipoSistemaEnvasado.descripcion;
	                        var cantidad=data.listaSistemasEnvase[x].cantidadBalanzas;
	                        var estado=data.listaSistemasEnvase[x].estado;
	                        if(estado==constant.estado.activo){
	                        	if(x==0){
	                        		html += '<div class="filaForm" >';
	                                html += '<div class="lbl-ap-medium"><label style="font-size:12px; font-weight: bold; color: black;">Tipo de Sistema de Envasado</label></div>';
	                                html += '<div class="lbl-ap-large" style="vertical-align:top;"><label style="font-size:12px;  font-weight: bold; color: black; ">Cantidad de Balanzas</label></div>';
	                                html += '</div>';
	                        	}
		                        html += '<div class="filaForm">';
		                                                
		                        html += '<div class="lbl-ap-medium" style="text-align: center;"><label >' + descripcion + ':</label></div>';
		                        
		                        html += '<div class="lbl-ap-large">';
		                        if(cantidad!=null){
		                        	html += '<input type="text" id="S' + idSistemaEnvasado + '" name="S' + idSistemaEnvasado + '" value="' + cantidad + '" maxlength="2" style="width: 70px;" />';
		                        }else{
		                        	html += '<input type="text" id="S' + idSistemaEnvasado + '" name="S' + idSistemaEnvasado + '" maxlength="2" style="width: 70px;" />';
		                        }
		                        html += '</div>';
		                        
		                        html += '</div>';
	                        }
	                    }
	                    
                    }else{
                    	for(var x = 0; x < data.listaMaestroSistemas.length;x++){
	                        var idMaestroColumna = data.listaMaestroSistemas[x].idMaestroColumna;
	                        var descripcion = data.listaMaestroSistemas[x].descripcion;
	                        var estado=data.listaMaestroSistemas[x].estado;
	                        if(estado==constant.estado.activo){
	                        	if(x==0){
	                        		html += '<div class="filaForm" >';
	                                html += '<div class="lbl-ap-medium"><label style="font-size:12px; font-weight: bold; color: black;">Tipo de Sistema de Envasado</label></div>';
	                                html += '<div class="lbl-ap-large" style="vertical-align:top;"><label style="font-size:12px;  font-weight: bold; color: black; ">Cantidad de Balanzas</label></div>';
	                                html += '</div>';
	                        	}
		                        html += '<div class="filaForm">';
		                                                
		                        html += '<div class="lbl-ap-medium" style="text-align: center;"><label >' + descripcion + '</label></div>';
		                        
		                        html += '<div class="lbl-ap-large">';
		                        
		                        html += '<input type="text" id="idSis' + idMaestroColumna + '" name="idSis' + idMaestroColumna + '" style="width: 70px;" />';
		                        
		                        html += '</div>';
		                        
		                        html += '</div>';
	                        }
	                    }
                    }
                    $('#idSistemasEnvasado').html(html);
                    $('#filaForm').alphanum(constant.valida.alphanum.numeros);
                    // Lista de Sistemas de Envase
            		$('#idSistemasEnvasado input[type="text"]').each(function(){
            			$('#'+this.id).alphanum(constant.valida.alphanum.numeros);
            		});
                }
            },
            error:errorAjax
        });
},
};
var mantenimientoElemento ={
		procesarGridElementosAreaProceso: function(nombreGrid, codigoElemento,titulo, accion){
			var nombres=[];
	        var columnas=[];
	        switch(nombreGrid){
	        	case constant.nombreGridAlmacenamientoProcesos.bomba:
	        		nombres = ['idElementoAreaProceso','Bomba GLP N°','idTipoElementoAreaProceso','Marca','Modelo','Serie','idAreaProceso.idAreaProceso'];
	        		titulo="Bombas GLP";
					   			break;
	        	case constant.nombreGridAlmacenamientoProcesos.compresor:
	        		nombres = ['idElementoAreaProceso','Compresor GLP N°','idTipoElementoAreaProceso','Marca','Modelo','Serie','idAreaProceso.idAreaProceso'];
	        		titulo="Compresores GLP";   			
	        		break;
	        }
	        
	        columnas = [
    		            { name : "idElementoAreaProceso", width : 50, sortable : false, hidden: true, align : "center"},
    		            { name : "numeroElemento", width : 100, sortable : false, hidden: false, align : "center" },
    		            { name : "idTipoElementoAreaProceso", width : 10, sortable : false, hidden: true, align : "center"},
    		            { name : "marca", width : 85, sortable : false, hidden: false, align : "left"},
    		            { name : "modelo", width: 85, sortable: false, hidden: false, align: "left",  formatter:fecha},
    		            { name : "serie", width : 100, sortable : false, hidden: false, align : "center"},
    		            { name : "idAreaProceso.idAreaProceso", width : 50, sortable : false, hidden: true, align : "center"}
    		            ];
	        
		    var url=baseURL + "pages/areaProceso/findElementoAreaProceso";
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
		        	idAreaProceso: $('#idAreaProceso').val(),
		        	codigoElemento: codigoElemento
		        },
		        hidegrid: false,
		        rowNum: 5,
		        mtype:'GET',
		        pager: "#paginacion"+nombreGrid,
		        emptyrecords: "Sin registros",
		        recordtext: "{0} - {1}",
		        loadtext: "Cargando",
		        colNames: nombres,
		        colModel: columnas,
		        height: "auto",
		        viewrecords: true,
		        caption: "Listado de "+titulo,
		        jsonReader: {
		            root: "filas",
		            page: "pagina",
		            total: "total",
		            records: "registros",
		            repeatitems: false,
		            id: "idElementoAreaProceso"
		        },
		        onSelectRow: function(rowid, status) {
		            grid.resetSelection();
		        },
		        onRightClickRow: function(rowid, iRow, iCol, e) {
		        	//if(accion!=constant.accion.consultar){		        		
			            $('#linkConsultar'+nombreGrid).attr('onClick', 'mantenimientoElemento.abrirMantenimientoElementoAreaProceso("consultar","'+rowid +'","grid'+nombreGrid+'","'+nombreGrid+'")');
			            $('#linkEditar'+nombreGrid).attr('onClick', 'mantenimientoElemento.abrirMantenimientoElementoAreaProceso("modificar","'+rowid +'","grid'+nombreGrid+'","'+nombreGrid+'")');
			            $('#linkEliminar'+nombreGrid).attr('onClick', 'mantenimientoElemento.validarEliminarElementoAreaProceso("'+ rowid +'","'+nombreGrid+'")');
			            
			            if($('#divEnlaceTagConsultar'+nombreGrid+' input').html()!=null){
			                $('#contextMenu'+nombreGrid+' li a[value="CO-ELEMENTO"]').html($('#divEnlaceTagConsultar'+nombreGrid).html());
			            } else {
			                $('#contextMenu'+nombreGrid+' li a[value="CO-ELEMENTO"]').remove();
			            }
			            
			            if($('#divEnlaceTagEditar'+nombreGrid+' input').html()!=null){
			                $('#contextMenu'+nombreGrid+' li a[value="MO-ELEMENTO"]').html($('#divEnlaceTagEditar'+nombreGrid).html());
			            } else {
			                $('#contextMenu'+nombreGrid+' li a[value="MO-ELEMENTO"]').remove();
			            }
			            
			            if($('#divEnlaceTagEliminar'+nombreGrid+' input').html()!=null){
			                $('#contextMenu'+nombreGrid+' li a[value="EL-ELEMENTO"]').html($('#divEnlaceTagEliminar'+nombreGrid).html());
			            } else {

			                $('#contextMenu'+nombreGrid+' li a[value="EL-ELEMENTO"]').remove();
			            }
		        	//}            
		        },
		        loadComplete: function(data){
		        	if(nombreGrid==constant.nombreGridAlmacenamientoProcesos.bomba){
		        		$('#idNumeroBombas').val(data.registros);
		        		numeroNuevaBomba=data.registros+1;
		        	}
		        		
		        	if(nombreGrid==constant.nombreGridAlmacenamientoProcesos.compresor){
		        		$('#idNumeroCompresoras').val(data.registros);
		        		numeroNuevaCompresora=data.registros+1;
		        	}	        		
		        	
		        	if(accion!=constant.accion.consultar){
			        	$('#contextMenu'+nombreGrid).parent().css('opacity',1);
			        	$('#contextMenu'+nombreGrid).parent().remove();
			        	if($('#tipo').val()!='CO'){	 
			            $('#divContextMenu'+nombreGrid).html("<ul id='contextMenu"+nombreGrid+"'>"
			            		+"<li> <a value='CO-ELEMENTO'></a></li>"
			        			+"<li> <a value='MO-ELEMENTO'></a></li>"
			        			+"<li> <a value='EL-ELEMENTO'></a></li>"
			                + "</ul>");
			        	}else{
			        		$("#formMantAreaProceso :input").prop("disabled", true);
			        		$('#linkConsultarBomba').removeAttr("disabled");
			        		$('#linkConsultarCompresor').removeAttr("disabled");
			        		 $('#divContextMenu'+nombreGrid).html("<ul id='contextMenu"+nombreGrid+"'>"
					            		+"<li> <a value='CO-ELEMENTO'></a></li>"
					            +"</ul>");		
			        	}
			            $('#contextMenu'+nombreGrid).puicontextmenu({
			                target: $('#grid'+nombreGrid)
			            });			            
		        	}
		        }
	    });
	},
	abrirMantenimientoElementoAreaProceso: function (accion, rowid, idGrid, tipoElemento){
		var nuevoNumero;
		switch (accion){
	        case constant.accion.insertar :
	            title="Nuevo "+tipoElemento+ " GLP";
	            if(tipoElemento==constant.nombreGridAlmacenamientoProcesos.bomba){
	            	nuevoNumero=numeroNuevaBomba;
	        	}
	        		
	        	if(tipoElemento==constant.nombreGridAlmacenamientoProcesos.compresor){
	        		nuevoNumero=numeroNuevaCompresora;
	        	}
	            break;
	        case constant.accion.modificar :
	            title="Editar "+tipoElemento+ " GLP";break;
	        case constant.accion.consultar :
	            title="Consultar "+tipoElemento+ " GLP";break;
	        default :
	            title="";break;
		}
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		if(accion==constant.accion.insertar){
			row.numeroElemento=nuevoNumero;
		}
		
        $.ajax({
            url:baseURL + "pages/areaProceso/abrirMantenimientoElementoAreaProceso",
            type:'POST',
            async:false,
            data:{
            	accion: accion,
            	tipoElemento: tipoElemento,
            	
            	idElementoAreaProceso:row.idElementoAreaProceso,
            	numeroElemento: row.numeroElemento,
            	'idTipoElementoAreaProceso.idMaestroColumna': row['idTipoElementoAreaProceso.idMaestroColumna'],
            	marca: row.marca,
            	modelo: row.modelo,
            	serie: row.serie,
            	'idAreaProceso.idAreaProceso': row['idAreaProceso.idAreaProceso']
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoElementoAreaProceso").html(data);
                $("#dialogMantenimientoElementoAreaProceso").dialog({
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
                
                if(accion==constant.accion.insertar){
                	$('#botonEditarElementoAreaProceso').find('div').removeAttr('style');
                	$('#botonEditarElementoAreaProceso div').attr('style', 'display:none');
                }else if(accion==constant.accion.modificar){
                	$('#botonGuardarElementoAreaProceso').find('div').removeAttr('style');
                	$('#botonGuardarElementoAreaProceso div').attr('style', 'display:none');
	        	}else if(accion==constant.accion.consultar){
                	$('#botonEditarElementoAreaProceso, #botonGuardarElementoAreaProceso').find('div').removeAttr('style');
                	$('#botonEditarElementoAreaProceso div,#botonGuardarElementoAreaProceso div').attr('style', 'display:none');
                	
                	$('#formMantElementos input').attr('disabled', true);
                }
            },
            error:errorAjax
        });
	},
	
	validarEliminarElementoAreaProceso: function (rowid, idGrid){
		confirmer.open("¿Ud. est&aacute; seguro de eliminar este registro?","mantenimientoElemento.procesarEliminarElemento('"+rowid+"','"+idGrid+"')");
	},
	procesarEliminarElemento: function (rowid, idGrid){
		var grid;
		var titulo;
		if(idGrid==constant.nombreGridAlmacenamientoProcesos.bomba){
			grid=constant.codigoElemento.bomba;
			titulo="Bombas GLP";
		}else if(idGrid==constant.nombreGridAlmacenamientoProcesos.compresor){
			grid=constant.codigoElemento.compresor;
			titulo="Compresores GLP";
		}
	    $.ajax({
	        url:baseURL + "pages/areaProceso/eliminarElemento",
	        type:'post',
	        async:false,
	        data:{
	        	idElemento: rowid
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                titulo="Bombas GLP";
	                mantenimientoElemento.procesarGridElementosAreaProceso(idGrid,grid,titulo,constant.accion.modificar);
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	}
};


function validaGuardarAreaProceso(accion){
	var validar = $('#formMantAreaProceso').validateAllForm("#divMensajeValidaFormMantAreaProceso");
	var pregunta;
    if(accion==constant.accion.modificar){
    	pregunta=constant.preguntaConfirmacion.edit;
    }else if(accion==constant.accion.insertar){
    	pregunta=constant.preguntaConfirmacion.save;
    }
    if(validar){
    	confirmer.open(pregunta,"guardarAreaProceso('"+accion+"')");
    }
}

function guardarAreaProceso(accion) {
	
	// Parametros
    var x=0;
    var parameters = "_=p";
    parameters += "&accion="+accion;
    parameters += "&idAreaProceso="+$('#idAreaProceso').val();
    parameters += "&cantidadZonasGlp="+$('#idCantidadZonasCarga').val();
    parameters += "&areaPlataforma="+$('#idAreaPlataforma').val();
    parameters += "&cantCilindrosPlataforma="+$('#idNumeroCilindrosPlataforma').val();
    parameters += "&areaNoPlataforma="+$('#idAreaNoPlataforma').val();
    parameters += "&cantCilindrosNoPlataforma="+$('#idNumeroCilindrosNoPlataforma').val();
    parameters += "&idUnidadMedidaAreaPlataforma="+$('#idUMAreaPlataforma').val();
    parameters += "&idUnidadMedidaAreaNoPlataforma="+$('#idUMAreaNoPlataforma').val();
    parameters += "&idUnidadSupervisada.idUnidadSupervisada="+$('#idUnidadSupervisada').val();
    
    if(accion==constant.accion.modificar){
    	// Lista de Capacidad de Cilindros
    	$('#idCilindros input[type="checkbox"]').each(function(){
    		parameters += "&cilindroAreaProcesoDTOList["+x+"].idCilindroAreaProceso="+(this.id).replace('C','');
    		var seleccionado = (this.checked ? "1" : "0");
    		parameters +="&cilindroAreaProcesoDTOList["+x+"].seleccionado="+seleccionado;
    		parameters +="&cilindroAreaProcesoDTOList["+x+"].estado=1";
    		x++;
    	});
    	
    	// Lista de Sistemas de Envase
    	$('#idSistemasEnvasado input[type="text"]').each(function(){
    		parameters += "&sistemaEnvaseAreaProcesoDTOList["+x+"].idSistemaEnvasado="+(this.id).replace('S','');
    		parameters +="&sistemaEnvaseAreaProcesoDTOList["+x+"].cantidadBalanzas="+$(this).val();
    		parameters +="&sistemaEnvaseAreaProcesoDTOList["+x+"].estado=1";
    		x++;
    	});
    }
	
    $.ajax({
        url:baseURL + "pages/areaProceso/guardarAreaProceso",
        type:'post',
        async:false,
        data:parameters,
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");

            	
            	
            	if(accion==constant.accion.insertar){
            		$('#botonNuevaBomba input,#botonNuevoCompresor input').attr('style', 'display:inline-block');
            		
            		$('#idAreaProceso').val(data.AreaProceso.idAreaProceso);
                	$('#areaProceso').val(data.AreaProceso);
            		
            		listasDinamicas.procesarCapacidadCilindros(data.AreaProceso.idAreaProceso);
                	listasDinamicas.procesarSistemasEnvasado(data.AreaProceso.idAreaProceso);
            		$('#botonGuardarAreaProceso').find('div').removeAttr('style');
                	$('#botonGuardarAreaProceso div').attr('style', 'display:none');
                	
                	$('#botonModificarAreaProceso').find('div').removeAttr('style');
                	$('#botonModificarAreaProceso div').attr('style', 'display:inline-block');
            	}
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}

$(function() {
	confirmer.start();
	boton.closeDialog();
	
	listasDinamicas.procesarCapacidadCilindros($('#idAreaProceso').val());
	listasDinamicas.procesarSistemasEnvasado($('#idAreaProceso').val());
	
	$('#btnGuardarAreaProceso').click(function() {validaGuardarAreaProceso(constant.accion.insertar);});
	$('#btnEditarAreaProceso').click(function() {validaGuardarAreaProceso(constant.accion.modificar);});
	
	$('#btnNuevaBomba').click(function() {mantenimientoElemento.abrirMantenimientoElementoAreaProceso(constant.accion.insertar,"",'grid'+constant.nombreGridAlmacenamientoProcesos.bomba,constant.nombreGridAlmacenamientoProcesos.bomba);});
	$('#btnNuevoCompresor').click(function() {mantenimientoElemento.abrirMantenimientoElementoAreaProceso(constant.accion.insertar,"",'grid'+constant.nombreGridAlmacenamientoProcesos.compresor,constant.nombreGridAlmacenamientoProcesos.compresor);});
	
	// Bombas GLP
	mantenimientoElemento.procesarGridElementosAreaProceso(constant.nombreGridAlmacenamientoProcesos.bomba,constant.codigoElemento.bomba,' Bombas GLP',constant.accion.modificar);
	// Compresoras GLP
	mantenimientoElemento.procesarGridElementosAreaProceso(constant.nombreGridAlmacenamientoProcesos.compresor,constant.codigoElemento.compresor,' Compresores GLP',constant.accion.modificar);
	
	if(!$('#idAreaProceso').val()!=''){
		$('#botonNuevaBomba input,#botonNuevoCompresor input').attr('style', 'display:none');
		
		$('#botonModificarAreaProceso').find('div').removeAttr('style');
    	$('#botonModificarAreaProceso div').attr('style', 'display:none');
		
		$('#idCilindros input, #idCilindros label').attr('disabled', true);
		$('#idSistemasEnvasado input, #idSistemasEnvasado label').attr('disabled', true);
	}else{
		
		$('#botonGuardarAreaProceso').find('div').removeAttr('style');
    	$('#botonGuardarAreaProceso div').attr('style', 'display:none');
		
		$('#idCilindros input, #idCilindros label').removeAttr('disabled');
		$('#idSistemasEnvasado input, #idSistemasEnvasado label').removeAttr('disabled');
		
		
	}
	
	if($('#tipo').val()=='CO'){
		$('#botonModificarAreaProceso').find('div').removeAttr('style');
    	$('#botonModificarAreaProceso div').attr('style', 'display:none');
    	
    	$('#botonGuardarAreaProceso').find('div').removeAttr('style');
    	$('#botonGuardarAreaProceso div').attr('style', 'display:none');
	}
	
	$('#idCantidadZonasCarga').alphanum(constant.valida.alphanum.numeros);
	$('#idNumeroCilindrosPlataforma').alphanum(constant.valida.alphanum.numeros);
	
	$('#idNumeroCilindrosNoPlataforma').alphanum(constant.valida.alphanum.numeros);
	
	$('#idAreaPlataforma').numeric(constant.valida.alphanum.decimalTanques);
	$('#idAreaNoPlataforma').numeric(constant.valida.alphanum.decimalTanques);
	
	twoDigits();
});