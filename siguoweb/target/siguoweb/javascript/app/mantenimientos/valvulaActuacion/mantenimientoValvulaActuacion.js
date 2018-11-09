var index=0;
var mantValvulaActuacionView = (function(){ 
	 var path="pages/valvulaActuacion";
	 
	 function inicioMantValvulaActuacion(){	 
		 $("#txtMarcaVA").alphanum(constant.valida.alphanum.alfanumerico);
		 $("#txtModeloVA").alphanum(constant.valida.alphanum.alfanumerico);
		 $("#txtUbicacionVA").alphanum(constant.valida.alphanum.descrip);
		 $("#txtUbicacionPulseadoresVA").alphanum(constant.valida.alphanum.alfanumerico);
		 twoDigits()
		 $(document).ready(function() {
			 //mantValvulaActuacionView.procesarGridDetalleValvulaActuacion();
			 mantValvulaActuacionView.mostrarGridDetalleValvula();
			 if($('#accionValvulaActuacion').val()=='insertar'){
				 $('#txtValvulaVA').val(correlativoVA);
			 }			 		 
		 });
		 
		 $('#btnGuardarMantValvulaActuacion').click(function() {
			 mantValvulaActuacionView.validarActualizarMantValvulaAccion();
		 });	
		 
		 $('#cmbSistemaActivacionVA').change(function() {
			 mantValvulaActuacionView.mostrarGridDetalleValvula();
		 });
	 }	 
	 
	 function mostrarGridDetalleValvula(){
		 if($('#cmbSistemaActivacionVA').find(':selected').attr('codigo') != constant.codigoRociadorPiloto.rociadorPiloto){
			 mantValvulaActuacionView.procesarGridDetalleValvulaActuacion(-1, -1);
			 $("#formMantGridValvulaActuacion").css("display","none");
		 } else {
			 mantValvulaActuacionView.procesarGridDetalleValvulaActuacion($('#idValvulaActuacionMantValvulaActuacion').val(), $('#idUnidadSupervisadaMantValvulaActuacion').val());
			 $("#formMantGridValvulaActuacion").css("display","");
		 }
	 }
	 
	 function validarActualizarMantValvulaAccion (){
		 var checkeado=false;
		 $('#txtMarcaVA').val($('#txtMarcaVA').val().trim());
		 $('#txtModeloVA').val($('#txtModeloVA').val().trim());
		 $('#txtUbicacionVA').val($('#txtUbicacionVA').val().trim());
		 $('#txtUbicacionPulseadoresVA').val($('#txtUbicacionPulseadoresVA').val().trim());
		 $('.marca').each(function(){
			 var Id = $(this).attr("id");
			 $('#'+Id).val($('#'+Id).val().trim());	
		 });
		 $('#divCheckSistemaApertura input[type="checkbox"]').each(function(){
			 if($(this).is(':checked')){
				 checkeado=true;
			 } 
		 });		 
		 
		 var validar = $('#formMantValvulaActuacion').validateAllForm("#divMensajeValidaFormMantValvulaActuacion");
		 if(validar){
			 if(checkeado){
				 validar = $('#formMantGridValvulaActuacion').validateAllForm("#divMensajeValidaFormMantGridValvulaActuacion");
				 if(validar){
					 var accion=$('#accionValvulaActuacion').val();
					 var msjAccion=constant.preguntaConfirmacion.edit;
					 if(accion=='insertar'){
						 msjAccion=constant.preguntaConfirmacion.save;
					 } 
					 confirmer.open(msjAccion,"mantValvulaActuacionView.procesarActualizarMantValvulaAccion('"+accion+"')");
				 } else {
					 mensajeGrowl("warn", "Ingresar informaci&oacute;n en el listado correctamente.", "");
				 }
			 }  else {
				 mensajeGrowl("warn", "Debe seleccionar al menos un Sistema de Apertura de V&aacute;lvula de Actuaci&oacute;n.", ""); 
			 }
		 }
		 else {
			 mensajeGrowl("warn", "Ingresar informaci&oacute;n correctamente.", "");
		 }		 
	 }
	 
	 function getparameters(accion){
		//parametros
		 var x=0;
		 var parameters = "_=p";
		 parameters += "&accion="+accion;
		 parameters += "&idUnidadSupervisada="+$('#idUnidadSupervisadaMantValvulaActuacion').val();
		 var idValvulaActuacion="";
		 if(accion!='insertar'){
			 idValvulaActuacion=$('#idValvulaActuacionMantValvulaActuacion').val(); 
		 }
		 parameters += "&idValvulaActuacion="+idValvulaActuacion;	 
		 parameters += "&marca="+$('#txtMarcaVA').val().trim().toUpperCase(); 
		 parameters += "&modelo="+$('#txtModeloVA').val().trim().toUpperCase(); 
		 parameters += "&ubicacion="+$('#txtUbicacionVA').val().trim().toUpperCase(); 
		 parameters += "&idSistemaActivacion="+$('#cmbSistemaActivacionVA').val(); 
		 parameters += "&ubicacionPulsadores="+$('#txtUbicacionPulseadoresVA').val().trim().toUpperCase(); 
		 //->divCheckSistemaApertura
		 $('#divCheckSistemaApertura input[type="checkbox"]').each(function(){
			 if($(this).is(':checked')){
				 parameters += "&sistemasAperturaList["+x+"].valvulaActuacion.idValvulaActuacion="+$('#idValvulaActuacionMantValvulaActuacion').val();
				 parameters += "&sistemasAperturaList["+x+"].tipoApertura.idMaestroColumna="+this.id;
				 parameters += "&sistemasAperturaList["+x+"].estado=1";
				 x++;
			 } 
		 });
		 //->gridDetalleValvulaActuacion
		 var ids = jQuery("#gridDetalleValvulaActuacion").jqGrid('getDataIDs');
		 for(var i = 0; i<ids.length; i++){
			  var rowData = jQuery('#gridDetalleValvulaActuacion').jqGrid('getRowData', ids[i]);
	          if(rowData['idDetalleValvulaActuacion']!=''){
	        	  parameters += "&detalleValvulaActuacionList["+i+"].idDetalleValvulaActuacion="+rowData['idDetalleValvulaActuacion'];
	          }
	          if(rowData['idValvulaActuacion']!=''){
	        	  parameters += "&detalleValvulaActuacionList["+i+"].idValvulaActuacion="+rowData['idValvulaActuacion'];
	          }
	          if(rowData['tanque.idTanque']!=''){
	        	  parameters += "&detalleValvulaActuacionList["+i+"].tanque.idTanque="+rowData['tanque.idTanque'];
	          }
	          if($('#cmbRociadorPiloto'+rowData['index']).val()!=''){
	        	  parameters += "&detalleValvulaActuacionList["+i+"].rociadorPiloto="+$('#cmbRociadorPiloto'+rowData['index']).val();
	          }
	          if($('#txtCantidad'+rowData['index']).val()!=''){
	        	  parameters += "&detalleValvulaActuacionList["+i+"].cantidad="+$('#txtCantidad'+rowData['index']).val();
	          }
	          if($('#txtMarca'+rowData['index']).val().trim()!=''){
	        	  parameters += "&detalleValvulaActuacionList["+i+"].marca="+$('#txtMarca'+rowData['index']).val().trim().toUpperCase();
	          }
	          if($('#cmbColor'+rowData['index']).val()!=''){
	        	  parameters += "&detalleValvulaActuacionList["+i+"].idColorBulbo="+$('#cmbColor'+rowData['index']).val();
	          }
	          if($('#txtTemperatura'+rowData['index']).val()!=''){
	        	  parameters += "&detalleValvulaActuacionList["+i+"].temperatura="+$('#txtTemperatura'+rowData['index']).val();
	          }
	          if($('#txtFactorK'+rowData['index']).val()!=''){
	        	  parameters += "&detalleValvulaActuacionList["+i+"].factorK="+$('#txtFactorK'+rowData['index']).val();
	          }
		 }
		 return parameters;
	 }
	
	 function procesarActualizarMantValvulaAccion(accion){
		 $.ajax({
			url: baseURL + path +"/actualizarValvulaActuacion",
	        type:'post',
	        async:false,
	        data: mantValvulaActuacionView.getparameters(accion), 
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                valvulaActuacionView.procesarGridValvulaActuacion();
	                $('#dialogDetalleValvulaActuacion').dialog('close');
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });  
	 } 
	 
	 function procesarGridDetalleValvulaActuacion(idValvulaActuacion, idUnidadSupervisada){	
		// Listar Valvula Actuacion
		 	index=0;
		 	var nombres = ['idDetalleValvulaActuacion', 'idValvulaActuacion', 'idTanque', 'index', 'Tanque N°', 'N° Serie', 'idTipoTanque', 'Tipo de Tanque', 'idTipoInstalacion', 'Tipo de Instalaci&oacute;n', 'Rociadores Piloto', 'Cantidad(*)', 'Marca(*)', 'Color Bulbo', 'Temperatura(*C)', 'Factor K'];
		    var columnas = [
		        { name : "idDetalleValvulaActuacion", width : 20, sortable : false, hidden:true, align : "left" },
		        { name : "idValvulaActuacion", width : 20, sortable : false, hidden:true, align : "left" },
				{ name : "tanque.idTanque", width : 20, sortable : false, hidden:true, align : "left" },
				{ name : "index", width : 20, sortable : false, hidden:true, align : "left", formatter:"numeroTanque" },
				{ name : "tanque.numeroTanque", width : 40, sortable : false, align : "center" },
				{ name : "tanque.serie", width : 70, sortable : false, align : "left" },
				{ name : "tanque.idTipoTanque.idMaestroColumna", width : 20, sortable : false, hidden:true, align : "left" },
				//{ name : "tanque.idTipoTanque.codigo", width : 50, sortable : false, align : "center", formatter:"descripcionTanquePulmon" },
				//{ name : "tanque.idTipoTanque.codigo", width : 50, sortable : false, align : "center", hidden:true },
				{ name : "tanque.idTipoTanque.descripcion", width : 90, sortable : false, align : "center"},
				{ name : "tanque.idTipoInstalacion.idMaestroColumna", width : 20, sortable : false, hidden:true, align : "left" },
				{ name : "tanque.idTipoInstalacion.descripcion", width : 90, sortable : false, align : "left" },
				{ name : "rociadorPiloto", width : 70, sortable : false, align : "center", formatter:"formatoRociadorPilto" },
				{ name : "cantidad", width : 80, sortable : false, align : "center", formatter:"formatoCantidad" },
				{ name : "marca", width : 110, sortable : false, align : "center", formatter:"formatoMarca" },
				{ name : "idColorBulbo", width : 140, sortable : false, align : "center", formatter:"formatoColorBulvo" },
				{ name : "temperatura", width : 90, sortable : false, align : "center", formatter:"formatoTemperatura" },
				{ name : "factorK", width : 80, sortable : false, align : "center", formatter:"formatoFactork" }
		    ];
		    
		    var nombreGrid="DetalleValvulaActuacion";
		    var url = baseURL + path +"/listarDetalleValvulaActuacion";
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
	            	/*idValvulaActuacion: $('#idValvulaActuacionMantValvulaActuacion').val(),
	            	idUnidadSupervisada: $('#idUnidadSupervisadaMantValvulaActuacion').val()*/
	            	idValvulaActuacion: idValvulaActuacion,
	            	idUnidadSupervisada: idUnidadSupervisada
	            },
	            hidegrid: false,
	            //rowNum: 5,
	            mtype:'POST',
	            pager: "#paginacion"+nombreGrid,
	            emptyrecords: "No se encontraron resultados",
	            recordtext: "{0} - {1}",
	            loadtext: "Cargando",
	            colNames: nombres,
	            colModel: columnas,
	            height: "auto",
	            viewrecords: true,
	            caption: "Detalle de las V&aacute;lvulas de actuaci&oacute;n",
	            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "tanque.idTanque" },
	            onSelectRow: function(rowid, status) {
	                grid.resetSelection();
	            },
	            onRightClickRow: function(rowid, iRow, iCol, e) {},
	            loadComplete: function(data){
	            	validacionGrid();
	            	twoDigits();
	            }
	        });  
	 }
	 
	 function validacionGrid(){
		 $(".marca").alphanum(constant.valida.alphanum.alfanumerico);
		 $(".cantidad").alphanum(constant.valida.alphanum.numeros);
		 $(".temperatura").numeric(constant.valida.alphanum.decimal);
		 $(".factor").numeric(constant.valida.alphanum.decimal);
		 
		 if($('#accionValvulaActuacion').val()=='consultar'){
			 $("#formMantGridValvulaActuacion :input").prop("disabled", true);
			 $('#formMantGridValvulaActuacion input, #formMantGridValvulaActuacion select').attr('readonly', true);
		 } else {
			 $("#formMantGridValvulaActuacion :input").prop("disabled", false);
			 
			 $(".cmbRociadorPiloto").change(function(){
		   		  	var Id = $(this).attr("id");
		   		  	var value = $('#'+Id).val();
		   		  	var nroFila=Id.replace("cmbRociadorPiloto", "");
		   			var fila=".fila"+nroFila;
		   			var obligatorio=".obligatorio"+nroFila;
		   			if(value=='0'){
		   				$(fila).prop("disabled", true);
		   				$(fila).val('');
		   				$(obligatorio).removeAttr("validate");
		   			} else {
		   				$(fila).prop("disabled", false);
		   				$(obligatorio).attr("validate","[O]");
		   			}
		   	 });
				 
			 $('.cmbRociadorPiloto').each(function() {
				   var Id=$(this).attr("id");
				   var value=$('#'+Id).val();
				   var nroFila=Id.replace("cmbRociadorPiloto", "");
				   var fila=".fila"+nroFila;
				   var obligatorio=".obligatorio"+nroFila;
				   if(value=='0'){
					    $(fila).prop("disabled", true);
				   		$(fila).val('');
				   		$(obligatorio).removeAttr("validate");
				   		
				   	} else {
				   		$(fila).prop("disabled", false);
				   		$(obligatorio).attr("validate","[O]");
				   	}
			 });		 
		 }
	 }
	 
	 return {
		 inicioMantValvulaActuacion:inicioMantValvulaActuacion,
		 validarActualizarMantValvulaAccion:validarActualizarMantValvulaAccion,
		 procesarActualizarMantValvulaAccion:procesarActualizarMantValvulaAccion,
		 procesarGridDetalleValvulaActuacion:procesarGridDetalleValvulaActuacion,
		 validacionGrid:validacionGrid,
		 getparameters:getparameters,
		 mostrarGridDetalleValvula:mostrarGridDetalleValvula
	};		
})();

jQuery.extend($.fn.fmatter, { 
	descripcionTanquePulmon: function(cellvalue, options, rowdata) {    	
		var html="NO";
		if(rowdata.tanque.idTipoTanque.codigo==constant.tipoTanque.pul){
			html="SI";
		}
		return html; 
    },
    numeroTanque: function(cellvalue, options, rowdata) {
    	var html="";
    	index++;
    	html=index;
    	return html;
    },
    formatoRociadorPilto: function(cellvalue, options, rowdata) {
    	var idcmb="cmbRociadorPiloto"+index;
    	var html='<select id="'+idcmb+'" class="cmbRociadorPiloto" style="width: 62px;">';
    	if(rowdata.rociadorPiloto=='1'){
    		html+='<option value="1" selected="selected">SI</option>';
    		html+='<option value="0">NO</option>';
    	} else if(rowdata.rociadorPiloto=='0'){
    		html+='<option value="1">SI</option>';
    		html+='<option value="0" selected="selected">NO</option>';
    	} else {    		
    		var codigoTipoInstalacion=rowdata.tanque.idTipoInstalacion.codigo;
    		var codigoTipoTanquePumon=rowdata.tanque.idTipoTanque.codigo;
    		//Tipo Instalacion==>Enterrado/Monticulado   Pulmon==>SI/NO
    		if((codigoTipoInstalacion==constant.tipoInstalacion.enterrado || codigoTipoInstalacion==constant.tipoInstalacion.monticulado)){
    			html+='<option value="1">SI</option>';
        		html+='<option value="0" selected="selected">NO</option>';
    		}
    		//Tipo Instalacion==>Semimontado/Superficie   Pulmon==>SI 
    		else if((codigoTipoInstalacion==constant.tipoInstalacion.semimonticulado || codigoTipoInstalacion==constant.tipoInstalacion.superficie) && (codigoTipoTanquePumon==constant.tipoTanque.pul)){
    			html+='<option value="1">SI</option>';
        		html+='<option value="0" selected="selected">NO</option>';
    		}
    		//Tipo Instalacion==>Semimontado/Superficie   Pulmon==>NO
    		else if((codigoTipoInstalacion==constant.tipoInstalacion.semimonticulado || codigoTipoInstalacion==constant.tipoInstalacion.superficie) && (codigoTipoTanquePumon!=constant.tipoTanque.pul)){
    			html+='<option value="1" selected="selected">SI</option>';
        		html+='<option value="0">NO</option>';
    		}
    		else {
	    		html+='<option value="1">SI</option>';
	    		html+='<option value="0">NO</option>';
    		}
    	}
    	return html;
    },
    formatoCantidad: function(cellvalue, options, rowdata) {
    	var idTxt="txtCantidad"+index;
    	var valor="";
    	if(rowdata.cantidad!=null){
    		valor=rowdata.cantidad;
    	}
    	var html='<input id="'+idTxt+'" class="fila'+index+' cantidad obligatorio'+index+'" name="'+idTxt+'" maxlength="10" type="text" value="'+valor+'" style="width:50px;text-align:Center;" validate="[O]" />';
    	return html;
    },
    formatoMarca: function(cellvalue, options, rowdata) {
    	var idTxt="txtMarca"+index;
    	var valor="";
    	if(rowdata.marca!=null){
    		valor=rowdata.marca;
    	}
    	var html='<input id="'+idTxt+'" class="fila'+index+' marca obligatorio'+index+'" name="'+idTxt+'" maxlength="200" type="text" value="'+valor+'" style="width:80px;" validate="[O]" />';
    	return html;
    },
    formatoColorBulvo: function(cellvalue, options, rowdata) {
    	var html="";
    	var idcmb="cmbColor"+index;
    	var valor="";
    	if(rowdata.idColorBulbo!=null){
    		valor=rowdata.idColorBulbo;
    	}
    	html=$('#divColor').html();
    	var value='value="'+valor+'"';
    	var nuevoValue='value="'+valor+'" selected="selected"';
    	html=html.replace("cmbColor", idcmb);
    	html=html.replace(value, nuevoValue);
    	html=html.replace("fila", "fila"+index);
    	
    	return html;    	
    },
    formatoTemperatura: function(cellvalue, options, rowdata) {
    	var idTxt="txtTemperatura"+index;
    	var valor="";
    	if(rowdata.temperatura!=null){
    		valor=rowdata.temperatura;
    	}
    	var html='<input id="'+idTxt+'" class="fila'+index+' temperatura two-digits" name="'+idTxt+'" type="text" value="'+valor+'" style="width:50px;text-align:Center;" />';
    	
    	return html;
    },
    formatoFactork: function(cellvalue, options, rowdata) {
    	var idTxt="txtFactorK"+index;
    	var valor="";
    	if(rowdata.factorK!=null){
    		valor=rowdata.factorK;
    	}
    	var html='<input id="'+idTxt+'" class="fila'+index+' factor two-digits" name="'+idTxt+'" type="text" value="'+valor+'" style="width:50px;text-align:Center;" />';
    	return html;
    }
}); 

$(function(){	
	confirmer.start();
	boton.closeDialog();
	mantValvulaActuacionView.inicioMantValvulaActuacion();	
});