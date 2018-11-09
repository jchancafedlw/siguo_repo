var fotos = ( function(){
	// Private variables / properties
	var path="pages/unidadSupervisada/moduloFotosUnidadSupervisada";
	 var alphaOptions = {
			   allowNumeric  : false,
			   allowLatin    : true,
			   allowUpper    : true,
			   allowLower    : false,
			   allowCaseless : true,
			   allowOtherCharSets : false,
			   allowSpace    : true,
			   allow		  : 'Ñ'
			//   forceUpper    : true, 
			  };   
	 var codigo = {
				allowNumeric  : true,
				allowLatin    : true,
				allowUpper    : true,
				allowLower    : false,
				allowCaseless : true,
				allowOtherCharSets : false,
				allowSpace    : false,
				allow		  : '-'
			 };
	 var numericOptions = {
			  allowMinus   : false,
			  allowThouSep : false
			  };
	 
	var i = 0;
	
	// Public Methods
	function fieldsetFotos(){
		
			$( "#lstFotos" ).empty();
//			$( "#lstFotos" ).append("<li><img src='http://www.diariolaprimeraperu.com/online/images/2011/mayo/21/mnc1.jpg' width='500' height='313' alt='INTERIOR DEL LOCAL' title='INTERIOR'/></li>");
//			$( "#lstFotos" ).append("<li><img src='/siguoweb/images/grifo.jpg' width='500' height='313' alt='INTERIOR DEL LOCAL' title='INTERIOR'/></li>");
			if(actividadConfiguracion.tipoActividad == 'LOCAL'){
				$( "#lstFotos" ).append("<li><img src='/siguoweb/images/grifo.jpg' width='500' height='313' alt='INTERIOR DEL LOCAL' title='INTERIOR'/></li>");
			}else if(actividadConfiguracion.tipoActividad == 'TRANSPORTE' ){
				$( "#lstFotos" ).append("<li><img src='/siguoweb/images/optimus.jpg' width='500' height='313' alt='INTERIOR DEL LOCAL' title='INTERIOR'/></li>");
			}
		
		btnAgregarFoto();
		galeriaFotos();
		procesarGridFotos();
		
	}
	
	function dialogNuevaFoto(){
		inputFile();
		comboboxMaestroColumna('new_cboTipoDocumento', baseURL + path + "/findTiposProceso");
		calendar('new_dtpFechaCaptura');
		btnCrearFoto();
		btnCerrarDlgNuevo();
		
		$('#dialogNuevaFoto').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			dialogClass: 'dialogNuevo',
	        modal: true,
	        width: "auto",
	        open: function( event, ui ) {
	        	$("#file_name").val('');
		        $("#new_txtTituloFoto").alphanum(alphaOptions);
	        	$("#new_txtTituloFoto").val('');
	        	$("#new_dtpFechaCaptura").val('');
	        	$("#new_txtDescripcionFoto").val('');
	        	$("#new_txtDescripcionFoto").alphanum(alphaOptions);
	        	$("#new_txtNroDocumento").val('');
	        	$("#new_txtNroDocumento").alphanum(codigo);
	        	$("#new_cboTipoDocumento").val('');
	        	$("#new_chkFotoPrinciapl").prop('checked', false);
	        	
	        } 
	    });
	}
	
	function dialogEditarFoto(){		
		inputFileEditar();
		comboboxMaestroColumna('edt_cboTipoDocumento', baseURL + path +"/findTiposProceso");
		calendar('edt_dtpFechaCaptura');
		btnEditarFoto();
		btnCerrarDlgEditar();	
		 
		$('#dialogEditarFoto').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			dialogClass: 'dialogEditar',
	        modal: true,
	        width: "auto",
	        open: function( event, ui ) {
	      	$("#edt_file_name").val('');
	        $("#edt_txtTituloFoto").alphanum(alphaOptions);
	        	$("#edt_txtTituloFoto").val('');
	        	$("#edt_dtpFechaCaptura").val('');
	        	$("#edt_txtDescripcionFoto").val('');
	        	$("#edt_txtDescripcionFoto").alphanum(alphaOptions);
	        	$("#edt_txtNroDocumento").val('');
	        	$("#edt_txtNroDocumento").alphanum(codigo);
	        	$("#edt_cboTipoDocumento").val('');
	        	$("#edt_chkFotoPrinciapl").prop('checked', false);
	        } 
	    });
	}
	function dialogVerFoto(){		
		//inputFileEditar();
		calendar('vw_dtpFechaCaptura');
		comboboxMaestroColumna('vw_cboTipoDocumento', baseURL + path +"/findTiposProceso");
		
		btnCerrarDlgVer();
		$('#dialogVerFoto').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			dialogClass: 'dialogDetalle',
	        modal: true,
	        width: "auto",
	        open: function( event, ui ) {
	        	$("#edt_file_name").val('');
	    	    $("#vw_txtTituloFoto").val('');
	        	$("#vw_dtpFechaCaptura").val('');
	        	$("#vw_txtDescripcionFoto").val('');
	        	
	        } 
	    });
	}
	function dialogConfirmacionNuevaFoto(){
		btnConfirmacionNuevoSi();
		btnConfirmacionNuevoNo();
		$('#dialogConfirmacionNuevaFoto').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
	}
	function dialogConfirmacionEditarFoto(){
		btnConfirmacionEditarSi();
		btnConfirmacionEditarNo();
		$('#dialogConfirmacionEditarFoto').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
	}
	// Private Methods
	function btnAgregarFoto(){
		$('#btnNuevaFoto').click(function() {  
	    	$('#dialogNuevaFoto').dialog('open');
	    });
	}
	function inputFile(){
		$('input[name="archivos[' +  i + ']"]').change(function() {
			if ($(this).val() != '') $('#file_name').val($(this).val().replace(/C:\\fakepath\\/i, ''));
		});
	}
	function inputFileEditar(){
		$('input[name="edt_archivos[' +  i + ']"]').change(function() {
			if ($(this).val() != '') $('#edt_file_name').val($(this).val().replace(/C:\\fakepath\\/i, ''));
		});
	}
	function btnCrearFoto(){
		$('#btnCrearFoto').click(function() {
			var validar = $('#formNuevaFoto').validateAllForm("#divMensajeValidacionCreacionFoto");
			if (validar){
				//$("#dialogNuevaFoto").dialog("close");	
				$("#dialogConfirmacionNuevaFoto #mensaje").html('¿Esta seguro de guardar la foto?');
				$("#dialogConfirmacionNuevaFoto").dialog("open");
			}
		});
	}
	
	function enviarDatosFoto(resultado,mensaje){
		if(!resultado){
			if($("#new_chkFotoPrinciapl").is(':checked')) { $("#new_fotoPrincipal").val("1");}
			
			var url = baseURL + path + "/guardarFotosUnidad";
			$.get(url, $("#formNuevaFoto").serialize(), function(data) {
				$("#dialogConfirmacionNuevaFoto").dialog("close");
				if (data.resultado === 0) {
					$("#dialogNuevaFoto").dialog("close");
					mensajeGrowl("success", "Foto ingresada correctamente", "");
					$("#gridFotos").trigger("reloadGrid");
				}else{
					mensajeGrowl("error", "Error", data.error);
				}					
			});
					
		}else {
			mensajeGrowl("error", "Error", mensaje);
			$("#dialogConfirmacionNuevaFoto").dialog("close");
		}
		
	}
	
	function enviarDatosFotoEdit(resultado, mensaje){
		if(!resultado){
			if($("#edt_chkFotoPrinciapl").is(':checked')) { $("#edt_fotoPrincipal").val("1");}
			
			var url = baseURL + path + "/actualizarFotosUnidad";
			$.get(url, $("#formEditarFoto").serialize(), function(data) {
				$("#dialogConfirmacionEditarFoto").dialog("close");
				if (data.resultado === 0) {
					$('#dialogEditarFoto').dialog('close');
					mensajeGrowl("success", "Foto actualizada correctamente", "");
					$("#gridFotos").trigger("reloadGrid");
				}else{
					mensajeGrowl("error", "Error", data.error);
				}
					
			});
		}else{
			$("#dialogConfirmacionEditarFoto").dialog("close");
		}
	}
	
	function btnEditarFoto(index){
		$('#btnEditarFoto').click(function() {
			var validar = $('#formEditarFoto').validateAllForm("#divMensajeValidacionEdicionFoto");
			if (validar){
//				$('#dialogEditarFoto').dialog('close');
				$("#dialogConfirmacionEditarFoto #edt_mensaje").html('¿Esta seguro de editar la foto?');
				$("#dialogConfirmacionEditarFoto").dialog("open");
			}
		});
	}
	
	function btnCerrarDlgNuevo(){
		$('#btnCerrarNuevaFoto').click(function() { 
			$('#dialogNuevaFoto').dialog('close');
	    });
	}
	function btnCerrarDlgEditar(){
		$('#btnCerrarEditarFoto').click(function() { 
			$('#dialogEditarFoto').dialog('close');
	    });
	}
	function btnCerrarDlgVer(){
		$('#btnCerrarVerFoto').click(function() { 
			$('#dialogVerFoto').dialog('close');
	    });
	}

	function btnConfirmacionNuevoSi(){
		$('#btnConfirmacionNuevaFotoSi').click(function(){		
			
			$("#formArchivo").submit();	
		});
		$('#dialogConfirmacionNuevaFoto .btnConfirmacionNuevaFotoNo').click(function() {
			$("#dialogConfirmacionNuevaFoto").dialog("close");
		});
	}
	function btnConfirmacionEditarSi(){
		$('#edt_btnConfirmacionNuevaFotoSi').click(function(){
			$("#formArchivoEdit").submit();	
		});
		$('#dialogConfirmacionEditarFoto.edt_btnConfirmacionNuevaFotoNo').click(function(){
			$("#dialogConfirmacionEditarFoto").dialog("close");
		});
	}
	function btnConfirmacionNuevoNo(){
		$('#btnConfirmacionNuevaFotoNo').click(function(){
			$("#dialogConfirmacionNuevaFoto").dialog("close");
		});
	}
	function btnConfirmacionEditarNo(){
		$('#edt_btnConfirmacionNuevaFotoNo').click(function(){
			$("#dialogConfirmacionEditarFoto").dialog("close");
		});
	}
	function galeriaFotos(){
		$('#galFotos').puigalleria({  
            panelWidth: 500,  
            panelHeight: 250  
        });
	}
	function procesarGridFotos(){
		
		var colNames = ['Nombre Foto','Título Foto','Proceso','Nro. Documento','Fecha Captura','Ruta'];
		var colModel = [ 
		    {name:"nombreArchivo", width:150, sortable:false, hidden:false, align:"center"},
		    {name:"titulo", width:150, sortable:false, hidden:false, align:"center"},
		    {name:"descTipoProceso", width:150, sortable:false, hidden:false, align:"center"},
		    {name:"nroDocumento", width:150, sortable:false, hidden:false, align:"center"},
		    {name:"fechaCaptura", width:150, sortable:false, hidden:false, align:"center", formatter:fecha},
		    {name:"archivo", width:150, sortable:false, hidden:true, align:"center"}
//	  	  	{name:"activo", width:150, sortable:false, hidden:true, align:"center"}
	  	];
		var url = baseURL + path + "/find";
		var grid = jqgridRemote("gridFotos", false, null, colNames, colModel, url, null, "idDocumentoAdjunto", "", null);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){ 
				var page = grid.getGridParam('page');
	        	var rows = grid.getGridParam('rowNum');
//	        	var index = ((page-1)*rows) + iRow - 1;
	        //	fila = grid.getRowData(rowid);
	        	//$("#lstFotos").attr(fila.archivo);
	        	$("#linkVerFoto").attr('onClick', "fotos.verFoto("+rowid+")");
	        	$('#linkEditarFoto').attr('onClick', "fotos.editarFoto("+rowid+")");
	        	$('#linkEliminarFoto').attr('onClick', "fotos.eliminarFoto("+rowid+")");
	        	//$('#linkDescargarFoto').attr('onClick', "fotos.descargarFoto("+rowid+")");
			} } );
		$('#contextMenuFotos').puicontextmenu({  
	    	   target:$('#gridFotos')  
	    });
	}
	function descargarFoto(index){
		$(".hidden_idFotoSelected2").val(index);
		$("#dialogConfirmacionDescargarFoto").dialog("open");
		
	}
	function dialogDescargarFoto() {
		$('#dialogConfirmacionDescargarFoto').dialog({
			resizable : false,
			draggable : false,
			autoOpen : false,
			height : "auto",
			width : "auto",
			dialogClass : 'dialogConfirmacion',
			modal : true
		});
		$('#dialogConfirmacionDescargarFoto .btnConfirmacionSi').click(function() {
			$("#dialogConfirmacionDescargarFoto").dialog("close");
			var $indice = $(".hidden_idFotoSelected").val();
		});
	}
	
	function verFoto(index){
		//abrimos el dialog
		$('#dialogVerFoto').dialog('open');
		
		var URL = baseURL + path + "/mostrar";
		$.get(URL, {
			idDocumentoAdjunto: index
		}, function(data) {
			$("#vw_txtTituloFoto").val(data.titulo);
			$("#vw_file_name").val(data.nombreArchivo);
			$("#vw_txtNroDocumento").val(data.nroDocumento);
			$("#vw_cboTipoDocumento").val(data.idProceso);	
	    	$("#vw_dtpFechaCaptura").val(fecha(data.fechaCaptura));
	    	$("#vw_txtDescripcionFoto").val(data.descripcion);
	    	if(data.fotoPrincipal=="1"){
	    		$("#vw_chkFotoPrinciapl").prop('checked', true);
	    	}
			
		});
		
    	
	}
	function editarFoto(index){
    	//abrimos el dialog
		$('#dialogEditarFoto').dialog('open');	
		
		//cargamos la data
		var URL = baseURL + path + "/mostrar";
		$.get(URL, {
			idDocumentoAdjunto: index
		}, function(data) {
		$("#edt_idDocumentoAdjunto").val(data.idDocumentoAdjunto);	
		$("#edt_file_name").val(data.nombreArchivo);
		$("#edt_cboTipoDocumento").val(data.idProceso);	
		$("#edt_txtNroDocumento").val(data.nroDocumento);
    	$("#edt_txtTituloFoto").val(data.titulo);
    	$("#edt_dtpFechaCaptura").val(fecha(data.fechaCaptura));
    	$("#edt_txtDescripcionFoto").val(data.descripcion);
    	if(data.fotoPrincipal=="1"){
    		$("#edt_chkFotoPrinciapl").prop('checked', true);
    	}		
		});
	}
	function eliminarFoto(index){
		$(".hidden_idFotoSelected").val(index);
		$("#dialogConfirmacionEliminarFoto").dialog("open");
		
	}
	
	// Private Methods
	function dialogEliminarFoto() {
		$('#dialogConfirmacionEliminarFoto').dialog({
			resizable : false,
			draggable : false,
			autoOpen : false,
			height : "auto",
			width : "auto",
			dialogClass : 'dialogConfirmacion',
			modal : true
		});
		$('#dialogConfirmacionEliminarFoto .btnConfirmacionSi').click(function() {
			$("#dialogConfirmacionEliminarFoto").dialog("close");
			var $indice = $(".hidden_idFotoSelected").val();
		
			
			var URL = baseURL + path + "/eliminarFotoUnidad";
			$.post(URL, {
				idDocumentoAdjunto: $indice
			}, function(data) {
				if (data.resultado === 0) {
					mensajeGrowl("info", "Registro eliminado correctamente", "");
					$("#gridFotos").trigger("reloadGrid");
				}else{
					mensajeGrowl("error", "Error", data.error);
				}
			});

		});
		$('#dialogConfirmacionEliminarFoto .btnConfirmacionNo').click(function() {
			$("#dialogConfirmacionEliminarFoto").dialog("close");
		});
	}
	// Public API
	return {
		verFoto:verFoto,
		editarFoto:editarFoto,
		eliminarFoto:eliminarFoto,
		descargarFoto:descargarFoto,
		fieldsetFotos:fieldsetFotos,
		dialogNuevaFoto:dialogNuevaFoto,
		dialogEditarFoto: dialogEditarFoto,
		dialogVerFoto: dialogVerFoto,
		dialogEliminarFoto: dialogEliminarFoto,
		dialogDescargarFoto:dialogDescargarFoto,
		dialogConfirmacionNuevaFoto:dialogConfirmacionNuevaFoto,
		dialogConfirmacionEditarFoto: dialogConfirmacionEditarFoto,
		enviarDatosFoto:enviarDatosFoto,
		enviarDatosFotoEdit:enviarDatosFotoEdit
		
	};
})();

$(function(){
	fotos.fieldsetFotos();
	fotos.dialogNuevaFoto();
	fotos.dialogEditarFoto();
	fotos.dialogVerFoto();
	fotos.dialogEliminarFoto();
	fotos.dialogDescargarFoto();
	fotos.dialogConfirmacionNuevaFoto();
	fotos.dialogConfirmacionEditarFoto();
});


