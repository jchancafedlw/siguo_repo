var colSumCapacidad=0;
var cantidadRacksCilindro=0;
var cantidadMaximaRegistroRack=0;
var mantenimientoGalonesGLP = ( function(){ 
	var path="pages/balonesGLP";

	function gridBombaGLP(){		 	    
		
		var nombreGrid="BalonGLP";
		var colNames = ['Balon', 'Estado', 'Rack N°','idProducto','Tipo cilindro', 'Cantidad de Balones', 'Capacidad Total', 'nombreMarca'];
	    var colModel = [
	        { name : "idBalon", width : 50, sortable : false, hidden:true, align : "center" },
	        { name : "estado", width : 90, sortable : false, hidden:true, align : "center" },
	        { name : "numeroRack", width : 90, sortable : false, hidden:false, align : "center" },
	        { name : "idProducto.idProducto", width : 90, sortable : false, hidden:true, align : "center" },
	        { name : "idProducto.nombreLargo", width : 255, sortable : false, hidden:false, align : "center" },
	        { name : "cantidadBalones", width : 100, sortable : false, hidden:false, align : "center" },
	        { name : "capacidad", width : 100, sortable : false, hidden:false, align : "center" },
	        { name : "nombreMarca", width : 100, sortable : false, hidden:true, align : "center" }
			]
	    
	    var url = baseURL +path+"/listarBalonesGLP";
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
	        colNames: colNames,
	        colModel: colModel,
	        height: "auto",
	        viewrecords: true,
	        caption: "Listado de Cilindros de GLP", // REQF-003 - BITMINDS
	        jsonReader: {
	            root: "filas",
	            page: "pagina",
	            total: "total",
	            records: "registros",
	            repeatitems: false,
	            id: "id"+nombreGrid
	        },	        
	        onSelectRow: function(rowid, status) {
	            grid.resetSelection();
	        },	       
	        onRightClickRow: function(rowid, iRow, iCol, e) {
	            $('#linkVerBalonGLP').attr('onClick', 'mantenimientoGalonesGLP.dialogFormularioBalonGLP("ver","'+rowid + '","grid'+ nombreGrid +'")');
	            $('#linkEditarBalonGLP').attr('onClick', 'mantenimientoGalonesGLP.dialogFormularioBalonGLP("modificar","'+rowid + '","grid'+ nombreGrid +'")');
	            $('#linkEliminarBalonGLP').attr('onClick', 'mantenimientoGalonesGLP.validarEliminarBalonGLP("' + rowid + '","grid'+ nombreGrid +'")');
	            
	            if($('#divEnlaceTagVerBalonGLP input').html()!=null){
	                $('#contextMenuBalonGLP li a[value="CO-BALON"]').html($('#divEnlaceTagVerBalonGLP').html());
	            } else {  
	                $('#contextMenuBalonGLP li a[value="CO-BALON"]').remove();
	            }
	            
	            if($('#divEnlaceTagEditarBalonGLP input').html()!=null){
	                $('#contextMenuBalonGLP li a[value="MO-BALON"]').html($('#divEnlaceTagEditarBalonGLP').html());
	            } else {  
	                $('#contextMenuBalonGLP li a[value="MO-BALON"]').remove();
	            }
	            
	            if($('#divEnlaceTagEliminarBalonGLP input').html()!=null){
	                $('#contextMenuBalonGLP li a[value="EL-BALON"]').html($('#divEnlaceTagEliminarBalonGLP').html());
	            } else {  
	                $('#contextMenuBalonGLP li a[value="EL-BALON"]').remove();
	            }
	        },
	        loadComplete: function(data){
	        	numeroNumeroRack=data.registros+1;
	        	colSumCapacidad=data.sumaCapacitad;
	        	cantidadRacksCilindro=data.cantidadRacks;
	        	cantidadMaximaRegistroRack=data.cantidadMaximaRegistroRack;
	        	$('#contextMenuBalonGLP').parent().css('opacity',1);
	        	$('#contextMenuBalonGLP').parent().remove();
	        	if($('#tipo').val()!='CO'){                           
	            $('#divContextMenuBalonGLP').html("<ul id='contextMenuBalonGLP'>"
	            		+"<li> <a value='CO-BALON'></a></li>"
	        			+"<li> <a value='MO-BALON'></a></li>"
	        			+"<li> <a value='EL-BALON'></a></li>"
	                + "</ul>");
	        	} else{
	        		$('#divContextMenuBalonGLP').html("<ul id='contextMenuBalonGLP'>"
	                		+"<li> <a value='CO-BALON'></a></li>"
	                		+ "</ul>");
	        	}
	            $('#contextMenuBalonGLP').puicontextmenu({
	                target: $('#gridBalonGLP')
	            });            
	        }        
	    });    
	}	
	
	function dialogFormularioBalonGLP(accion,rowid,idGrid){
		var msg = "La cantidad máxima permitida de Balones es 720";
		var msgRack = "No puede registrar más de 3 Racks de cilindros GLP.";
		var optMensaje = false;
		var flagRacksCilindro = false;
		var flagColSumCapacidad = false;
		
		if (colSumCapacidad >= 720){
			optMensaje = true;
			flagColSumCapacidad = true;
		}
		
		if((cantidadRacksCilindro + 1) > cantidadMaximaRegistroRack){
			optMensaje = true;
			flagRacksCilindro = true;
		}
		
		if(optMensaje){
			if (flagColSumCapacidad && flagRacksCilindro){
				msg = msg + " y " + msgRack;
			}
			if (flagColSumCapacidad && !flagRacksCilindro){
				msg = msg + ".";
			}
			if (!flagColSumCapacidad && flagRacksCilindro){
				msg = msgRack;
			}
		}
		
		if(accion=='insertar' && optMensaje) {
			mensajeGrowl("warn", msg, "");
		} else{
			var row=$('#'+idGrid).jqGrid("getRowData",rowid);
			switch (accion){
			    case 'insertar' :
			        title="Nuevo";break;
			    case 'modificar' :
			        title="Editar";break;
			    case 'ver' :
			        title="Consultar";break;
			    default :
			        title="";break;
			}
			
			$("#dlgNuevoBalonGLP").dialog({
	            resizable: false,
	            draggable: true,
	            autoOpen: true,
	            height:"auto",
	            width: "auto",
	            modal: true,
	            dialogClass: 'dialogModal',
	            title: title + ' Cilindro de GLP', //REQF-003 - BITMINDS
	            close: function(event, ui) {
					//$(this).empty();
				}
	        });	
			
			$("#accionBalonGLP").val(accion);
			$("#txtnumeroRack").val(row.numeroRack);
			$("#txtCantidadBalones").val(row.cantidadBalones);
			$("#idBalon").val(row.idBalon);
			$("#txtCapadidadInicial").val(row.capacidad);
			$("#txtCapacidadBalones").val(row.capacidad);
			$("#txtMarcaBalones").val(row.nombreMarca);
			$("#btnGuardarBalonGLP").hide();
			$("#btnEditarBalonGLP").hide();
			$('#txtnumeroRack').attr('disabled','disabled');
			$('#idProducto').attr('disabled','disabled');
			// REQF-003 - BITMINDS - Inicio
			$('#txtCapacidadBalones').attr('disabled','disabled');
			// REQF-003 - BITMINDS - Fin
			
			var validarMaxBalon = $('#divMensajeValidaFormMantBalonesGLP');
			validarMaxBalon.hide();
			validarMaxBalon.html("");
			$("#txtCantidadBalones").blur(function(){
				var count = $(this).val().length; 
				if(count=1) { 
					 if($(this).val()>24 || $(this).val()==0) {
						$(this).val("");
						$('#txtCapacidadBalones').val(''); // REQF-003 - BITMINDS
						return;
					 }
					 $('#txtCapacidadBalones').val($(this).val()*10); // REQF-003 - BITMINDS
				 } 
			});
			
			if(accion=="insertar"){
				$('#idCantidadBalones').find('input').removeAttr('disabled');
				$('#txtMarcaBalones').prop("disabled", false); // REQF-003 - BTIMINDS
				$('#txtnumeroRack').val(numeroNumeroRack);
				$("#btnGuardarBalonGLP").show();
			} else if(accion=="modificar"){
				$('#idCantidadBalones').find('input').removeAttr('disabled');
				$('#txtMarcaBalones').prop("disabled", false); // REQF-003 - BTIMINDS
				$("#btnEditarBalonGLP").show();		
			} else if(accion=="ver"){
				$('#txtCantidadBalones').attr('disabled','disabled');
				$('#txtMarcaBalones').prop("disabled", true); // REQF-003 - BTIMINDS
			}
		}
	}
	
	function validarFormularioBalonGLP(){	
		var accion=$("#accionBalonGLP").val();
		var validarMaxBalon = $('#divMensajeValidaFormMantBalonesGLP');
		if(accion=="modificar"){		
			validarMaxBalon.hide();
			validarMaxBalon.html("");				
			var nuevaCapacidad=(colSumCapacidad-$("#txtCapadidadInicial").val())+$("#txtCantidadBalones").val()*10;
			var validarEditar = $('#balonGlpForm').validateAllForm("#divMensajeValidaFormMantBalonesGLP");
			if(nuevaCapacidad>720){
				validarMaxBalon.show();
				validarMaxBalon.focus();
				validarMaxBalon.html("* La cantidad máxima permitida de Balones es 720");
			}else{
				if(validarEditar){
					validarMaxBalon.hide();
					validarMaxBalon.html("");
					confirmer.open(constant.preguntaConfirmacion.edit,"mantenimientoGalonesGLP.procEditarBalonGLP()");	
				}
			}
		} else if(accion=="insertar"){		
			validarMaxBalon.hide();
			validarMaxBalon.html("");		
			var validar = $('#balonGlpForm').validateAllForm("#divMensajeValidaFormMantBalonesGLP");				
			nuevaCapacidad=colSumCapacidad+$("#txtCantidadBalones").val()*10;
			if(nuevaCapacidad>720){
				validarMaxBalon.show();
				validarMaxBalon.focus();
				validarMaxBalon.html("* La cantidad máxima permitida de Balones es 720");
				return;
			
			}else{
				validarMaxBalon.hide();
				validarMaxBalon.html("");
				if(validar){
					confirmer.open(constant.preguntaConfirmacion.save,"mantenimientoGalonesGLP.btnConfirmacionGuardarSi()");
				}
			}
		}
	}
	function btnConfirmacionGuardarSi(){
		$('#txtnumeroRack').removeAttr('disabled');
		$('#idProducto').removeAttr('disabled');
		$('#txtCapacidadBalones').removeAttr('disabled'); // REQF-003 - BITMINDS
		
		var URL = baseURL + path +"/guardarBalonGLP";

		$.post(URL, 
			$("#balonGlpForm").serialize(), 
			function(data) {
			if(data.resultado=="SUCCESS"){
				mensajeGrowl("success", data.mensaje, "");	
				$('#dlgNuevoBalonGLP').dialog("close");
				gridBombaGLP();
			} else {
                mensajeGrowl("error", data.mensaje, "");
            }
				
			}
		);	
	}
	
	function procEditarBalonGLP(){
		$('#txtnumeroRack').removeAttr('disabled');
		$('#idProducto').removeAttr('disabled');
		$('#txtCapacidadBalones').removeAttr('disabled'); // REQF-003 - BITMINDS
		
		var URL = baseURL + path +"/editarBalonGLP";
		$.post(
			URL, 
			$("#balonGlpForm").serialize(), 
			function(data) {
				if(data.resultado=="SUCCESS"){
					mensajeGrowl("success", data.mensaje, "");	
				$('#dlgNuevoBalonGLP').dialog("close");
				gridBombaGLP();	
				} else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
				
			}
		);
	}
	
	function validarEliminarBalonGLP(rowid,idGrid){
		confirmer.open(constant.preguntaConfirmacion.remove,"mantenimientoGalonesGLP.procEliminarBalonGLP('"+rowid+"','"+idGrid+"')");
	}
	
	function procEliminarBalonGLP(rowid,idGrid){		
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		var URL = baseURL + path +"/eliminarBalonGLP";		
		$.ajax({
			url: URL,
			type: 'post',
			async:false,
			data:{
				idBalon:row.idBalon,
				idUnidadSupervisada:$("#idUnidadSupervisada").val()
			},
			beforeSend:muestraLoading,
			success:function(data){
				ocultaLoading();
				if( data.resultado=="SUCCESS"){
					mensajeGrowl("success", "Se eliminó el registro satisfactoriamente", "");
					gridBombaGLP();
				}else{
					mensajeGrowl("error", data.mensaje, "");
				}
			},
			error:errorAjax
		});	
	}

	return {
		gridBombaGLP:gridBombaGLP,
		dialogFormularioBalonGLP:dialogFormularioBalonGLP,
		validarEliminarBalonGLP:validarEliminarBalonGLP,
		procEliminarBalonGLP:procEliminarBalonGLP,
		procEditarBalonGLP:procEditarBalonGLP,
		btnConfirmacionGuardarSi:btnConfirmacionGuardarSi,
		validarFormularioBalonGLP:validarFormularioBalonGLP
	};	
})();

$(function(){
	boton.closeDialog();
	mantenimientoGalonesGLP.gridBombaGLP();
	$('#btnNuevoBalonGLP').click(function() {mantenimientoGalonesGLP.dialogFormularioBalonGLP('insertar',"",'');});
	$('#txtnumeroRack').alphanum(constant.valida.alphanum.numeros);
	$('#txtCantidadBalones').numeric(constant.valida.alphanum.cantidadBalones);
	
	$('#btnEditarBalonGLP').click(function(){
		mantenimientoGalonesGLP.validarFormularioBalonGLP();
	});	
	$('#btnGuardarBalonGLP').click(function(){
		mantenimientoGalonesGLP.validarFormularioBalonGLP();
	});
});