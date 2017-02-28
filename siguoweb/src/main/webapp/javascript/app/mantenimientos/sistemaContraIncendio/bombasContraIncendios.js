/**
* Resumen                        
* Objeto                 : bombasContraIncendios.js
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de BombasContraIncendios.
* Fecha de Creación      : 02/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Víctor Rojas
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
var nBombas = 0;		
var mantenimientoBombas = {
	procesarGridBombas : function(nombreGrid) {
	    var nombres = ['IdBomba','Bomba N°','Tipo de Bomba','idTipoBomba.idMaestroColumna','Caudal Nominal (GPM)','Presi&oacute;n Nominal(PSI)','Tipo de Motor',
	                   'idTipoBomba.idMaestroColumna','PotenciaValue','Potencia de Motor','idUnidadMedidaPotencia.idUnidadMedida','Velocidad de Motor (RPM)','Marca Bomba','Certificacion Bomba','Marca Motor','Certificacion Motor'];
		var columnas = [
		                {name : "idBombaIncendio",width : 50,sortable : false,hidden: true,align : "center"},
		                {name : "numeroBombaIncendio",width : 70,sortable : false,hidden: false,align : "center"},
		                {name : "idTipoBomba.descripcion", width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "idTipoBomba.idMaestroColumna", width : 150,sortable : false,hidden: true,align : "center"},
			            {name : "caudalNominal",width : 150,sortable : false,hidden: false,align : "center" },
		                {name : "presionNominal",width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "idTipoMotor.descripcion",width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "idTipoMotor.idMaestroColumna", width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "potenciaMotor", width : 150,sortable : false,hidden: true,align : "center"},
			            {name : "potenciaMotorUnidad",width : 150,sortable : false,hidden: false,align : "center"},
			            {name : "idUnidadMedidaPotencia.idUnidadMedida",width : 150,sortable : false,hidden: true,align : "center"},
			            {name : "velocidadMotor",width : 150,sortable : false,hidden: false,align : "center"},
			            {name : "marcaBomba",width:100,hidden:true},
			            {name : "certificacionBomba",width:100,hidden:true},
			            {name : "marcaMotor",width:100,hidden:true},
			            {name : "certificacionMotor",width:100,hidden:true}
			           ];
		var url = "/siguoweb/pages/sistemaBombasIncendio/listarBombas";
		var nombreGrid = "Bombas";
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
            caption: "Listado de Bombas Contra Incendios",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idBombaIncendio"
            },
            
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
           
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkVerBomba').attr('onClick', 'mantenimientoBombas.abrirMantenimientoBomba("consultar","'+rowid +'","gridBombas")');
                $('#linkEditarBomba').attr('onClick', 'mantenimientoBombas.abrirMantenimientoBomba("modificar","'+rowid +'","gridBombas")');
                $('#linkEliminarBomba').attr('onClick', 'mantenimientoBombas.validarEliminarBomba("' + rowid + '","grid'+ nombreGrid +'")');
                
                if($('#divEnlaceTagVerBomba input').html()!=null){
                    $('#contextMenuBombas li a[value="CO-BOMBA"]').html($('#divEnlaceTagVerBomba').html());
                } else {  
                    $('#contextMenuBombas li a[value="CO-BOMBA"]').remove();
                }
                
                if($('#divEnlaceTagEditarBomba input').html()!=null){
                    $('#contextMenuBombas li a[value="MO-BOMBA"]').html($('#divEnlaceTagEditarBomba').html());
                } else {  
                    $('#contextMenuBombas li a[value="MO-BOMBA"]').remove();
                }
                
                if($('#divEnlaceTagEliminarBomba input').html()!=null){
                    $('#contextMenuBombas li a[value="EL-BOMBA"]').html($('#divEnlaceTagEliminarBomba').html());
                } else {  
                    $('#contextMenuBombas li a[value="EL-BOMBA"]').remove();
                }
                
            },
            loadComplete: function(data){
            	nBombas = data.registros+1;
            	$('#contextMenuBombas').parent().css('opacity',1);
            	$('#contextMenuBombas').parent().remove();
            	if($('#tipo').val()!='CO'){     
                $('#divContextMenuBombas').html("<ul id='contextMenuBombas'>"
                		+"<li> <a value='CO-BOMBA'></a></li>"
            			+"<li> <a value='MO-BOMBA'></a></li>"
            			+"<li> <a value='EL-BOMBA'></a></li>"
                    + "</ul>");
            	}else{
                    $('#divContextMenuBombas').html("<ul id='contextMenuBombas'>"
                    		+"<li> <a value='CO-BOMBA'></a></li>"
                    	       + "</ul>");
                	
                }
                $('#contextMenuBombas').puicontextmenu({
                    target: $('#gridBombas')
                });
               
            }
            
        });
    },
	abrirMantenimientoBomba: function(accion, rowid, idGrid){
		switch (accion){
	        case 'insertar' :
	            title="Nuevo Bomba Contra Incendios";break;
	        case 'modificar' :
	            title="Editar Bomba Contra Incendios";break;
	        case 'consultar' :
	            $('#formularioBomba input , #formularioBomba select').attr('disabled', true);
	            title="Consultar Bomba Contra Incendios";
	            break;
	        default :
	            title="";break;
		}

		
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		$.ajax({
            url:baseURL + "pages/sistemaBombasIncendio/mantenimientoBomba",
            type:'POST',
            async:false,
            data:{
            	accion: accion,
            	idBomba:row.idBomba,
            	numeroBombaIncendio:row.numeroBombaIncendio,
            	capacidadNominal: row.capacidadNominal,
            	idBombaIncendio: row.idBombaIncendio,
            	'idTipoBomba.idMaestroColumna' : row['idTipoBomba.idMaestroColumna'],
            	caudalNominal: row.caudalNominal,
            	presionNominal:  row.presionNominal,
            	'idTipoMotor.idMaestroColumna' : row['idTipoMotor.idMaestroColumna'],
            	potenciaMotor : row.potenciaMotor,
            	velocidadMotor: row.velocidadMotor,  
            	idUnidadMedidaCaudal: row.idUnidadMedidaCaudal,
            	idUnidadMedidaPresion: row.idUnidadMedidaPresion,
            	idUnidadMedidaVelocidad: row.idUnidadMedidaVelocidad,
            	'idUnidadMedidaPotencia.idUnidadMedida' :  row['idUnidadMedidaPotencia.idUnidadMedida'],
            	'idUnidadSupervisada.idUnidadSupervisada' : row['idUnidadSupervisada.idUnidadSupervisada'],
            	marcaBomba : row["marcaBomba"],
            	certificacionBomba : row["certificacionBomba"],
            	marcaMotor : row["marcaMotor"],
            	certificacionMotor : row["certificacionMotor"]
            },
            beforeSend:loading.open,
            success:function(data){
            	loading.close();
                $("#dialogMantenimientoBombas").html(data);
                $("#dialogMantenimientoBombas").dialog({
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
               if ( accion == 'consultar' ) {
            	   $('#formularioBomba input , #formularioBomba select').attr('disabled', true);
            	   $('#botonBomba div').attr('style','display:none');
            	   $('#divGuardarBomba').attr('style','display:none');
			   }
               if(accion == 'insertar'){
            	   $('#idNumeroBomba').val(nBombas);
               }

                
            },
            error:errorAjax
		});
	},
    
    validarEliminarBomba:function(rowid, idGrid){
    	confirmer.open(constant.preguntaConfirmacion.remove, "mantenimientoBombas.procesarEliminarBomba('"+rowid+"',"+idGrid+")");
    },

	procesarEliminarBomba: function(rowid, idGrid){
		$.ajax({
			url: baseURL + "pages/sistemaBombasIncendio/eliminarBomba",
			type: 'post',
			async:false,
			data:{
				idBomba : rowid
			},
			beforeSend:muestraLoading,
			success:function(data){
				ocultaLoading();
				if( data.resultado=="SUCCESS"){
					mensajeGrowl("success", data.mensaje, "");
				}else{
					mensajeGrowl("error", data.mensaje, "");
				}
			},
			error:errorAjax
		});
		mantenimientoBombas.procesarGridBombas();
	}
};



$(function(){
	$('#btnNuevoBomba').click(function() {
		mantenimientoBombas.abrirMantenimientoBomba('insertar',"",'Bombas');
		
	});
	mantenimientoBombas.procesarGridBombas();
	confirmer.start();
	boton.closeDialog();

});        
        
       