var index=0;
function isNumber(evt) {
    evt = (evt) ? evt : window.event;
    var charCode = (evt.which) ? evt.which : evt.keyCode;
    if (charCode > 31 && (charCode < 48 || charCode > 57)) {
        return false;
    }
    return true;
};
var mantAspersorView = (function(){ 
	 var path="pages/aspersor";
	 
	 function inicioMantAspersor(){
		 
		 mantAspersorView.procesarGridDetalleAspersor();	
		 $('#btnGuardarMantAspersor').click(function() {
			 mantAspersorView.validarActualizarMantAspersor();
		 });
		 $('.ubicacionSI').change(function() {
			 var IdradioSI = $(this).attr("id");
			 var IdradioNO=IdradioSI.replace("SI", "NO");
			 var codigo=(IdradioSI.replace("SI", "")).replace("radio", "");
			 var grid='#gridContenedor'+codigo;
			 
			 if($(this).is(':checked')){				 
				 $('#'+IdradioNO).prop('checked', false);
				 $('#'+IdradioSI).prop('checked', true);
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor, ' + grid + ' .modelo, ' + grid + ' .angulo').prop("disabled", false);
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor, ' + grid + ' .modelo, ' + grid + ' .angulo').attr('readonly', false);
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor').attr("validate","[O]");
			 } else {
				 $('#'+IdradioNO).prop('checked', true);
				 $('#'+IdradioSI).prop('checked', false);				 
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor, ' + grid + ' .modelo, ' + grid + ' .angulo').prop("disabled", true);
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor, ' + grid + ' .modelo, ' + grid + ' .angulo').attr('readonly', true);
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor').removeAttr("validate");
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor').val('');	
			 }
		 });
		 
		 $(".ubicacionNO").change(function() {
			 var IdradioNO = $(this).attr("id");
			 var IdradioSI=IdradioNO.replace("NO", "SI");
			 var codigo=(IdradioSI.replace("SI", "")).replace("radio", "");
			 var grid='#gridContenedor'+codigo;
			 if($(this).is(':checked')){				 
				 $('#'+IdradioSI).prop('checked', false);
				 $('#'+IdradioNO).prop('checked', true);
				 
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor, ' + grid + ' .modelo, ' + grid + ' .angulo').prop("disabled", true);
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor, ' + grid + ' .modelo, ' + grid + ' .angulo').attr('readonly', true);
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor').removeAttr("validate");
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor, ' + grid + ' .modelo, ' + grid + ' .angulo').val('');	
			 } else {
				 $('#'+IdradioSI).prop('checked', true);
				 $('#'+IdradioNO).prop('checked', false);
				 
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor, ' + grid + ' .modelo, ' + grid + ' .angulo').prop("disabled", false);
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor, ' + grid + ' .modelo, ' + grid + ' .angulo').attr('readonly', false);
				 $(grid + ' .marca, ' + grid + ' .cantidad, ' + grid + ' .factor').attr("validate","[O]");
			 }	 	  
		 });
	 }
	 
	 function validarActualizarMantAspersor (){
		 var checkeado=false;
		 $('.marca').each(function(){
			 var Id = $(this).attr("id");
			 $('#'+Id).val($('#'+Id).val().trim());	
		 });
		 var validar = $('#formMantAspersor').validateAllForm("#divMensajeValidaFormMantAspersor");
		 if(validar){
			 validar = $('#formMantGridAspersor').validateAllForm("#divMensajeValidaFormMantGridAspersor");
			 if(validar){
				 var accion=$('#accionAspersor').val();
				 var msjAccion=constant.preguntaConfirmacion.edit;
				 if(accion=='insertar'){
					 msjAccion=constant.preguntaConfirmacion.save;
				 } 
				 confirmer.open(msjAccion,"mantAspersorView.procesarActualizarMantAspersor('"+accion+"')");
			 } else {
				 mensajeGrowl("warn", "Ingresar informaci&oacute;n en la tabla correctamente.", "");
			 }
		 } else {
			 mensajeGrowl("warn", "Ingresar informaci&oacute;n correctamente.", "");
		 }
	 }
	 
	 function getparameters(accion){
		//parametros
		 var x=0;
		 var parameters = "_=p";
		 parameters += "&accion="+accion;
		 parameters += "&idUnidadSupervisada="+$('#idUnidadSupervisadaMantAspersor').val();
		 //recorrer div de UBICACION ASPERSOR
		 $('.ubicacionSI').each(function() {
			 var IdradioSI=$(this).attr("id");
			 var codigo=(IdradioSI.replace("SI", "")).replace("radio", "");	
			 if($(this).is(':checked')){	
				 var grid='#gridContenedor'+codigo;
				 parameters += "&aspersorlist["+x+"].idUnidadSupervisada="+$('#idUnidadSupervisadaMantAspersor').val();
				 parameters += "&aspersorlist["+x+"].tipoUbicacionAspersor.idMaestroColumna="+$('#idTipoUbicacionAspersor'+codigo).val();
				 parameters += "&aspersorlist["+x+"].estadoAspersor=0";
				 parameters += "&aspersorlist["+x+"].estadoUbicacion=1";
				 $(grid + " input").each(function() {
					 var idInput=$(this).attr("id");
					 var classInput=$(this).attr("class");
					 parameters += "&aspersorlist["+x+"].idAspersor="+$('#txtIdAspersor'+codigo).val();
					 if(classInput=='cantidad'){
						 parameters += "&aspersorlist["+x+"].cantidad="+$('#'+idInput).val();
					 } else if(classInput=='marca'){
						 parameters += "&aspersorlist["+x+"].marca="+$('#'+idInput).val().trim().toUpperCase();
					 } else if(classInput.indexOf('factor')!=-1){
						 parameters += "&aspersorlist["+x+"].factork="+$('#'+idInput).val();
					 } else if(classInput=='modelo'){
						 parameters += "&aspersorlist["+x+"].modelo="+$('#'+idInput).val().trim().toUpperCase();
					 } else if(classInput=='angulo'){
						 parameters += "&aspersorlist["+x+"].anguloDescarga="+$('#'+idInput).val().trim().toUpperCase();
					 }				 				  
				 });				 
				 x++;
			 }	
		 });

		 $('.ubicacionNO').each(function() {
			 var IdradioNO=$(this).attr("id");
			 var codigo=(IdradioNO.replace("NO", "")).replace("radio", "");	
			 if($(this).is(':checked')){	
				 var grid='#gridContenedor'+codigo;
				 $(grid + " input").each(function() {
					 var idInput=$(this).attr("id");
					 var classInput=$(this).attr("class");
					 if(classInput=='idAspersor'){
						 if($('#'+idInput).val()!=''){
							 parameters += "&aspersorlist["+x+"].idUnidadSupervisada="+$('#idUnidadSupervisadaMantAspersor').val();
							 parameters += "&aspersorlist["+x+"].tipoUbicacionAspersor.idMaestroColumna="+$('#idTipoUbicacionAspersor'+codigo).val();
							 parameters += "&aspersorlist["+x+"].estadoAspersor=0";
							 parameters += "&aspersorlist["+x+"].estadoUbicacion=0";
							 parameters += "&aspersorlist["+x+"].idAspersor="+$('#txtIdAspersor'+codigo).val();
							 x++;
						 }else{
							 parameters += "&aspersorlist["+x+"].idUnidadSupervisada="+$('#idUnidadSupervisadaMantAspersor').val();
							 parameters += "&aspersorlist["+x+"].tipoUbicacionAspersor.idMaestroColumna="+$('#idTipoUbicacionAspersor'+codigo).val();
							 parameters += "&aspersorlist["+x+"].estadoAspersor=0";
							 parameters += "&aspersorlist["+x+"].estadoUbicacion=0";
							 parameters += "&aspersorlist["+x+"].idAspersor="+$('#txtIdAspersor'+codigo).val();
							 x++; 
						 }
					 }					 				  
				 });				 
			 }	
		 });
		
		 //->gridDetalleAspersor
		 var ids = jQuery("#gridDetalleAspersor").jqGrid('getDataIDs');
		 for(var i = 0; i<ids.length; i++){
			  var rowData = jQuery('#gridDetalleAspersor').jqGrid('getRowData', ids[i]);
			  if($('#cmbEstadoAspersor'+rowData['index']).val()=='1'){
				  parameters += "&aspersorlist["+x+"].idUnidadSupervisada="+$('#idUnidadSupervisadaMantAspersor').val();
				  parameters += "&aspersorlist["+x+"].tipoUbicacionAspersor.idMaestroColumna="+$('#tipoTanque').val();
				  if(rowData['tipoUbicacionAspersor.idMaestroColumna']!=''){
		        	  parameters += "&aspersorlist["+x+"].tipoUbicacionAspersor.idMaestroColumna="+$('#idTipoUbicacionAspersorTanque').val();
			      }
				  if(rowData['idAspersor']!=''){
		        	  parameters += "&aspersorlist["+x+"].idAspersor="+rowData['idAspersor'];
		          }
		          if(rowData['tanque.idTanque']!=''){
		        	  parameters += "&aspersorlist["+x+"].tanque.idTanque="+rowData['tanque.idTanque'];
		          }
		          if($('#cmbEstadoAspersor'+rowData['index']).val()!=''){
		        	  parameters += "&aspersorlist["+x+"].estadoAspersor="+$('#cmbEstadoAspersor'+rowData['index']).val();
		          }
		          if($('#txtCantidadTanque'+rowData['index']).val()!=''){
		        	  parameters += "&aspersorlist["+x+"].cantidad="+$('#txtCantidadTanque'+rowData['index']).val();
		          }
		          if($('#txtMarcaTanque'+rowData['index']).val().trim()!=''){
		        	  parameters += "&aspersorlist["+x+"].marca="+$('#txtMarcaTanque'+rowData['index']).val().trim().toUpperCase();
		          }
		          if($('#txtModeloTanque'+rowData['index']).val().trim()!=''){
		        	  parameters += "&aspersorlist["+x+"].modelo="+$('#txtModeloTanque'+rowData['index']).val().trim().toUpperCase();
		          }
		          if($('#txtAnguloDescargaTanque'+rowData['index']).val()!=''){
		        	  parameters += "&aspersorlist["+x+"].anguloDescarga="+$('#txtAnguloDescargaTanque'+rowData['index']).val();
		          }
		          if($('#txtFactorkTanque'+rowData['index']).val()!=''){
		        	  parameters += "&aspersorlist["+x+"].factork="+$('#txtFactorkTanque'+rowData['index']).val();
		        	  parameters += "&aspersorlist["+x+"].estadoUbicacion=1";
		          }	
		          x++;
			  } else {
				  if(rowData['idAspersor']!=''){
					  parameters += "&aspersorlist["+x+"].idUnidadSupervisada="+$('#idUnidadSupervisadaMantAspersor').val();
					  if($('#idTipoUbicacionAspersorTanque').val()){
						  parameters += "&aspersorlist["+x+"].tipoUbicacionAspersor.idMaestroColumna="+$('#tipoTanque').val();
						  //parameters += "&aspersorlist["+x+"].tipoUbicacionAspersor.idMaestroColumna="+$('#idTipoUbicacionAspersorTanque').val();
					  }
					  parameters += "&aspersorlist["+x+"].estadoAspersor="+$('#cmbEstadoAspersor'+rowData['index']).val();
					  parameters += "&aspersorlist["+x+"].idAspersor="+rowData['idAspersor'];
					  parameters += "&aspersorlist["+x+"].estadoUbicacion=0";	
					  x++;
				  }
			  }			  
		 }
		 return parameters;
	 }
	
	 function procesarActualizarMantAspersor(accion){
		 $.ajax({
			url: baseURL + path +"/actualizarAspersor",
	        type:'post',
	        async:false,
	        data: mantAspersorView.getparameters(accion), 
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                aspersorView.procesarGridAspersor();
	                $('#dialogMantAspersor').dialog('close');
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	 } 
	 
	 function procesarGridDetalleAspersor(){	
		// Listar Valvula Actuacion
		 	index=0;
		 	var nombres = ['idAspersor', 'idTanque', 'index', 'Tanque N°', 'N° Serie', 'idTipoTanque', 'Tipo de Tanque', 'idTipoInstalacion', 'Tipo de Instalaci&oacute;n', 'Aspersores', 'Cantidad(*)', 'Marca(*)','Modelo','&Aacutengulo Descarga', 'Factor K(*)'];
		    var columnas = [
		        { name : "idAspersor", width : 20, sortable : false, hidden:true, align : "left" },
				{ name : "tanque.idTanque", width : 20, sortable : false, hidden:true, align : "left" },
				{ name : "index", width : 20, sortable : false, hidden:true, align : "left", formatter:"numeroTanque" },
				{ name : "tanque.numeroTanque", width : 60, sortable : false, align : "center" },
				{ name : "tanque.serie", width : 120, sortable : false, align : "left" },
				{ name : "tanque.idTipoTanque.idMaestroColumna", width : 20, sortable : false, hidden:true, align : "left" },
				//{ name : "tanque.idTipoTanque.codigo", width : 70, sortable : false, align : "center", formatter:"descripcionTanquePulmonAS" },
				{ name : "tanque.idTipoTanque.descripcion", width : 70, sortable : false, align : "center" },
				{ name : "tanque.idTipoInstalacion.idMaestroColumna", width : 20, sortable : false, hidden:true, align : "left" },
				{ name : "tanque.idTipoInstalacion.descripcion", width : 140, sortable : false, align : "left" },
				{ name : "estadoAspersor", width : 80, sortable : false, align : "center", formatter:"formatoEstadoAspersorAS" },
				{ name : "cantidad", width : 110, sortable : false, align : "center", formatter:"formatoCantidadAS" },
				{ name : "marca", width : 140, sortable : false, align : "center", formatter:"formatoMarcaAS" },
				{ name : "modelo", width : 140, sortable : false, align : "center", formatter:"formatoModeloAS" },
				{ name : "anguloDescarga", width : 110, sortable : false, align : "center", formatter:"formatoAnguloDescargaAS"},
				{ name : "factorK", width : 110, sortable : false, align : "center", formatter:"formatoFactorkAS" }				
		    ];
		    
		    var nombreGrid="DetalleAspersor";
		    var url = baseURL + path +"/findTanqueAspersor";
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
	            	accion: $('#accionAspersor').val(),
	            	tipoAspersor : $('#tipoAspersor').val(),
	            	idAspersor: $('#idAspersorMantAspersor').val(),
	            	idUnidadSupervisada: $('#idUnidadSupervisadaMantAspersor').val()
	            },
	            hidegrid: false,
	            //rowNum: 10,
	            mtype:'POST',
	            pager: "#paginacion"+nombreGrid,
	            emptyrecords: "No se encontraron resultados",
	            recordtext: "{0} - {1}",
	            loadtext: "Cargando",
	            colNames: nombres,
	            colModel: columnas,
	            height: "auto",
	            viewrecords: true,
	            caption: "Detalle de Tanques con Aspersor",
	            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "tanque.idTanque" },
	            onSelectRow: function(rowid, status) {
	                grid.resetSelection();
	            },
	            onRightClickRow: function(rowid, iRow, iCol, e) {},
	            loadComplete: function(data){
	            	mantAspersorView.validacionInicial();
	            	twoDigits();
	            }
	        });  
	 }
	 
	 function validacionInicial(){
		 $(".modelo").alphanum(constant.valida.alphanum.alfanumerico);
		 $(".angulo").alphanum(constant.valida.alphanum.numeros);
		 $(".marca").alphanum(constant.valida.alphanum.alfanumerico);
		 $(".cantidad").alphanum(constant.valida.alphanum.numeros);
		 $(".factor").numeric(constant.valida.alphanum.decimal);
		 
		 if($('#accionAspersor').val()=='consultar'){
			 $("#formMantGridAspersor :input").prop("disabled", true);
			 $('#formMantGridAspersor input, #formMantGridAspersor select').attr('readonly', true);
		 }
		 
		 if($('#accionAspersor').val()!='consultar') {		 
			 $(".cmbEstadoAspersor").change(function(){
		   		  	var Id = $(this).attr("id");
		   		  	var value = $('#'+Id).val();
		   		  	var nroFila=Id.replace("cmbEstadoAspersor", "");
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
				 
			 $('.cmbEstadoAspersor').each(function() {
				   var Id=$(this).attr("id");
				   var value=$('#'+Id).val();
				   var nroFila=Id.replace("cmbEstadoAspersor", "");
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
		 inicioMantAspersor:inicioMantAspersor,
		 validarActualizarMantAspersor:validarActualizarMantAspersor,
		 procesarActualizarMantAspersor:procesarActualizarMantAspersor,
		 procesarGridDetalleAspersor:procesarGridDetalleAspersor,
		 validacionInicial:validacionInicial,
		 getparameters:getparameters
	};		
})();


jQuery.extend($.fn.fmatter, { 
	descripcionTanquePulmonAS: function(cellvalue, options, rowdata) {    	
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
    formatoEstadoAspersorAS: function(cellvalue, options, rowdata) {
    	var idcmb="cmbEstadoAspersor"+index;
    	var html='<select id="'+idcmb+'" class="cmbEstadoAspersor" style="width: 70px;">';
    	if($('#accionAspersor').val()=='modificar' && rowdata.estadoAspersor!='1'){    	
    		if(rowdata.idAspersor!=null){
    			html='<select id="'+idcmb+'" class="cmbEstadoAspersor" style="width: 70px;">';
    		} else {
    			html='<select id="'+idcmb+'" class="cmbEstadoAspersor" style="width: 70px;" disabled>';
    		}
    	}
    	if(rowdata.estadoAspersor=='1'){
    		html+='<option value="1" selected="selected">SI</option>';
    		html+='<option value="0">NO</option>';
    	} else if(rowdata.estadoAspersor=='0'){
    		html+='<option value="1">SI</option>';
    		html+='<option value="0" selected="selected">NO</option>';
    	} else {
    		if($('#accionAspersor').val()=='modificar'){
    			html+='<option value="1">SI</option>';
	    		html+='<option value="0" selected>NO</option>';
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
	    		} else {
	    			html+='<option value="1">SI</option>';
		    		html+='<option value="0">NO</option>';
	    		}  
    		}
    	}
    	return html;
    },
    formatoCantidadAS: function(cellvalue, options, rowdata) {
    	var idTxt="txtCantidadTanque"+index;
    	var valor="";
    	if(rowdata.cantidad!=null){
    		valor=rowdata.cantidad;
    	}
    	var html='<input id="'+idTxt+'" class="fila'+index+' cantidad obligatorio'+index+'" name="'+idTxt+'" maxlength="10" type="text" value="'+valor+'" style="width:80px;text-align:Center;" validate="[O]" />';
    	return html;
    },
    formatoAnguloDescargaAS: function(cellvalue, options, rowdata) {
    	var idTxt="txtAnguloDescargaTanque"+index;
    	var valor="";
    	if(rowdata.anguloDescarga!=null){
    		valor=rowdata.anguloDescarga;
    	}
    	var html='<input id="'+idTxt+'" class="fila'+index+' anguloDescarga '+index+'" name="'+idTxt+'" maxlength="3" type="text" onkeypress="return isNumber(event)" value="'+valor+'" style="width:80px;text-align:Center;" />';
    	return html;
    },
    formatoMarcaAS: function(cellvalue, options, rowdata) {
    	var idTxt="txtMarcaTanque"+index;
    	var valor="";
    	if(rowdata.marca!=null){
    		valor=rowdata.marca;
    	}
    	var html='<input id="'+idTxt+'" class="fila'+index+' marca obligatorio'+index+'" name="'+idTxt+'" maxlength="150" type="text" value="'+valor+'" style="width:110px;" validate="[O]" />';
    	return html;
    },
    formatoModeloAS: function(cellvalue, options, rowdata) {
    	var idTxt="txtModeloTanque"+index;
    	var valor="";
    	if(rowdata.modelo!=null){
    		valor=rowdata.modelo;
    	}
    	var html='<input id="'+idTxt+'" class="fila'+index+' modelo '+index+'" name="'+idTxt+'" maxlength="255" type="text" value="'+valor+'" style="width:110px;" />';
    	return html;
    },
    formatoFactorkAS: function(cellvalue, options, rowdata) {
    	var idTxt="txtFactorkTanque"+index;
    	var valor="";
    	if(rowdata.factork!=null){
    		valor=rowdata.factork;
    	}
    	var html='<input id="'+idTxt+'" class="fila'+index+' factor two-digits obligatorio'+index+'" name="'+idTxt+'" type="text" value="'+valor+'" style="width:80px;text-align:Center;" validate="[O]" />';
    	return html;
    }
}); 

$(function(){	
	confirmer.start();
	boton.closeDialog();
	aspersorView.procesarGridAspersor();
	mantAspersorView.inicioMantAspersor();		
});
//@ sourceURL=mantenimientoAspersor.js