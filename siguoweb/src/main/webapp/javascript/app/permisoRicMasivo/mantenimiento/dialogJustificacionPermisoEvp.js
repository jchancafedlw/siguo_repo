var justificacionPermiso = {
	
	procesar : function(){
		var metodo = $("#hidMetodo").val(); 
		if(metodo == 'I'){
			justificacionPermiso.inactivar();
		}else if (metodo == 'N'){
			justificacionPermiso.nuevo();
		}
	},
    inactivar : function () {
    	var idPermisoRicMasivo = $("#hidIdPermisoRicMasivo").val();
    	var justificacionAnulacion = $("#txtJustificacion").val(); 
		$.ajax({
            url:baseURL + "pages/permisoRicMasivo/inactivar",
            type:'post',
            async:false,
            data:{
            	idPermisoRicMasivo: idPermisoRicMasivo,
            	justificacionAnulacion : justificacionAnulacion
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                if(data.resultado == '0'){
                	mensajeGrowl("success", "Se Inactivó correctamente", "");
                	$("#cmbEstado").val('1');
                	busquedaPermisoRicMasivo.gridPermisoRicMasivo();
                	$("#dialogJustificacionPermiso").dialog('close');
                }else{
                	mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:function(jqXHR){errorAjax(jqXHR);}
        });
    },
    nuevo : function () {
    	var idUnidadSupervisada = $("#hidIdUnidadSupervisadaNuevo").val();
    	var justificacionRegistro = $("#txtJustificacion").val();
		$.ajax({
            url:baseURL + "pages/permisoRicMasivo/nuevo",
            type:'post',
            async:false,
            data:{
            	'idUnidadSupervisada.idUnidadSupervisada' : idUnidadSupervisada,
            	justificacionRegistro : justificacionRegistro
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                if(data.resultado == '0'){
                	mensajeGrowl("success", "Se guardo correctamente el permiso", "");
                	dialogBuscarUnidadSupervisada.findGridUnidadSupervisada();
                	$("#dialogJustificacionPermiso").dialog('close');
                }else{
                	mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:function(jqXHR){errorAjax(jqXHR);}
        });
    },
    inicializarObjetos : function (){
    	$("#btnProcesarPermiso").click(function(){
    		justificacionPermiso.procesar();
    	});
    	$("#btnCerrarDialogJustificacion").click(function(){
    		$("#dialogJustificacionPermiso").dialog('close');
    	});
    }
    
}

$(function(){
	var metodo = $("#hidMetodo").val();
	justificacionPermiso.inicializarObjetos();
	if(metodo == 'I') {
		$("#btnProcesarPermiso").attr('value','Inactivar');
		$("#btnProcesarPermiso").attr('title','Inactivar');
		$("#lblJustificacion").text('Justificación de anulación del permiso.');
	}else if (metodo == 'N'){
		$("#btnProcesarPermiso").attr('value','Grabar');
		$("#btnProcesarPermiso").attr('title','Grabar');
		$("#lblJustificacion").text('Justificación de registro del permiso.');
	}
	
});
