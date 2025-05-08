/**
* Resumen                        
* Objeto                 : almacenamientos.js
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de almacenamientos.
* Fecha de Creación      : 24/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
var resultado = "";
var fechaProximaPrueba;
var anioHermeticidad;
var mesFabricacion;
var meses = {
	    "ENERO": 1,
	    "FEBRERO": 2,
	    "MARZO": 3,
	    "ABRIL": 4,
	    "MAYO": 5,
	    "JUNIO": 6,
	    "JULIO": 7,
	    "AGOSTO": 8,
	    "SEPTIEMBRE": 9,
	    "OCTUBRE": 10,
	    "NOVIEMBRE": 11,
	    "DICIEMBRE": 12
	};


var mantenimientoAlmacenamiento ={
		procesarGridAlmacenamiento: function(nombreGrid){
	    var nombres = ['idAlmacenamiento','Tanque N°'
	                    ,'Cantidad Compartimientos','idMesFabricacion.idMaestroColumna','Mes de Fabricaci&oacute;n','Año de Fabricaci&oacute;n',
	                    'Mes - Año de Fabricaci&oacute;n',
	                    'N° Serie','Capacidad Total','capacidad','estado','idUnidadMedidaCapNom','longitud','idUnidadMedidaLongitud','diametro',
	                    'idUnidadMedidaDiametro','idUbicacionTanque',
	                    // REQF-002 - BITMINDS - Inicio
	                    'fechaInstalacion','nombreFabricante','idTipoTanque','ejeMayor','idUnidadEjeMayor','ejeMenor','idUnidadEjeMenor', 
	                    'profundidad','idUnidadProfundidad','lado','idUnidadLado','alto','idUnidadAlto','ancho','idUnidadAncho','idMaterial','espesor',
	                    'idUnidadEspesor','idPared','proteccionPintura','proteccionCatodica','proteccionRevestimiento','idTipoEstado','Estado','tuberiaEnterrado'];
	    				// REQF-002 - BITMINDS - Fin
	    var columnas = [
	        { name : "idAlmacenamiento", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "numero", width : 55, sortable : false, hidden: false, align : "center" },
		    { name : "cantidadCompartimientos", width : 95, sortable : false, hidden: false, align : "center" },
	        { name : "idMesFabricacion.idMaestroColumna", width : 70, sortable : false, hidden: true, align : "center"},
	        { name : "idMesFabricacion.descripcion", width : 110, sortable : false, hidden: true, align : "center"},
	        { name : "anioFabricacion", width : 110, sortable : false, hidden: true, align : "center"},
	        { name : "mesAnioFabricacion", width : 110, sortable : false, hidden: false, align : "center"},
	        { name : "numeroSerie", width : 95, sortable : false, hidden: false, align : "center"},
	        { name : "capacidadAlmacenamientoGrilla", width : 115, sortable : false, hidden: false, align : "center",formatter: "dosDecimales"},
	        { name : "capacidad", width : 115, sortable : false, hidden: true, align : "center" },
	        { name : "estado", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadSupervisada", width : 150, sortable : false, hidden: true, align : "center"},
	        { name : "longitud", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadMedidaLongitud", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "diametro", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadMedidaDiametro", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idUbicacionTanque", width : 190, sortable : false, hidden: true, align : "center" },
	        // REQF-002 - BITMINDS - Inicio
	        { name : "fechaInstalacion", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "nombreFabricante", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idTipoTanque", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "ejeMayor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadEjeMayor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "ejeMenor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadEjeMenor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "profundidad", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadProfundidad", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "lado", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadLado", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "alto", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadAlto", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "ancho", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadAncho", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idMaterial", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "espesor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadEspesor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idPared", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "proteccionPintura", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "proteccionCatodica", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "proteccionRevestimiento", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idTipoEstado.idMaestroColumna", width : 135, sortable : false, hidden: true, align : "center" },
	        { name : "idTipoEstado.descripcion", width : 135, sortable : false, hidden: false, align : "center" },
	        { name : "tuberiaEnterrada", width : 135, sortable : false, hidden: true, align : "center" },
	        // REQF-002 - BITMINDS - Fin
	  	];
	    
	    var url = "/siguoweb/pages/almacenamiento/findAlmacenamientos";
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
            	idUnidadSupervisada: $('#IdUnidadSupervisada').val()
            },
            hidegrid: false,
            rowNum: 20,
            mtype:'GET',
            pager: "#paginacion"+nombreGrid,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: nombres,
            colModel: columnas,
            height: "auto",
            viewrecords: true,
            caption: "Listado de Tanques de CL", //REQF-002 - BITMINDS
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idAlmacenamiento"
            },
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkConsultarAlmacenamiento').attr('onClick', 'mantenimientoAlmacenamiento.abrirMantenimientoAlmacenamiento("consultar","'+rowid +'","gridAlmacenamiento")');
                $('#linkEditarAlmacenamiento').attr('onClick', 'mantenimientoAlmacenamiento.abrirMantenimientoAlmacenamiento("modificar","'+rowid +'","gridAlmacenamiento")');
                $('#linkEliminarAlmacenamiento').attr('onClick', 'mantenimientoAlmacenamiento.validarEliminarAlmacenamiento("' + rowid +'")');
                $('#linkAgregarCompartimiento').attr('onClick', 'mantenimientoCompartimiento.abrirMantenimientoCompartimiento("insertar","'+rowid +'","gridAlmacenamiento")');
                
                if($('#divEnlaceTagConsultarAlmacenamiento input').html()!=null){
                    $('#contextMenuAlmacenamiento li a[value="CO-ALMACENAMIENTO"]').html($('#divEnlaceTagConsultarAlmacenamiento').html());
                } else {  
                    $('#contextMenuAlmacenamiento li a[value="CO-ALMACENAMIENTO"]').remove();
                }
                
                if($('#divEnlaceTagEditarAlmacenamiento input').html()!=null){
                    $('#contextMenuAlmacenamiento li a[value="MO-ALMACENAMIENTO"]').html($('#divEnlaceTagEditarAlmacenamiento').html());
                } else {  
                    $('#contextMenuAlmacenamiento li a[value="MO-ALMACENAMIENTO"]').remove();
                }
                
                if($('#divEnlaceTagEliminarAlmacenamiento input').html()!=null){
                    $('#contextMenuAlmacenamiento li a[value="EL-ALMACENAMIENTO"]').html($('#divEnlaceTagEliminarAlmacenamiento').html());
                } else {  
                    $('#contextMenuAlmacenamiento li a[value="EL-ALMACENAMIENTO"]').remove();
                }
                
                if($('#divEnlaceTagAgregarCompartimiento input').html()!=null){
                    $('#contextMenuAlmacenamiento li a[value="IN-COMPARTIMIENTO"]').html($('#divEnlaceTagAgregarCompartimiento').html());
                } else {  
                    $('#contextMenuAlmacenamiento li a[value="IN-COMPARTIMIENTO"]').remove();
                }
            },
            loadComplete: function(data){
            	$('#contextMenuAlmacenamiento').parent().css('opacity',1);
            	$('#contextMenuAlmacenamiento').parent().remove();
            	if($('#tipo').val()!='CO'){
	                $('#divContextMenuAlmacenamiento').html("<ul id='contextMenuAlmacenamiento'>"
	                		+"<li> <a value='CO-ALMACENAMIENTO'></a></li>"
	            			+"<li> <a value='MO-ALMACENAMIENTO'></a></li>"
	            			+"<li> <a value='EL-ALMACENAMIENTO'></a></li>"
	            			+"<li> <a value='IN-COMPARTIMIENTO'></a></li>"
	                    + "</ul>");
                }else{
                	$('#divContextMenuAlmacenamiento').html("<ul id='contextMenuAlmacenamiento'>"
                			+"<li> <a value='CO-ALMACENAMIENTO'></a></li>"
                			+ "</ul>"); 	
                }
                $('#contextMenuAlmacenamiento').puicontextmenu({
                    target: $('#gridAlmacenamiento')
                });
            }
        });
	},
	
	procesarGridAlmacenamientoTemp: function(nombreGrid){
	    var nombres = ['idItem','idAlmacenamiento','Tanque N°'
	                    ,'Cantidad Compartimientos','idMesFabricacion.idMaestroColumna','Mes de Fabricaci&oacute;n','Año de Fabricaci&oacute;n',
	                    'Mes - Año de Fabricaci&oacute;n',
	                    'N° Serie','Capacidad Total','capacidad','estado','idUnidadMedidaCapNom','longitud','idUnidadMedidaLongitud','diametro',
	                    'idUnidadMedidaDiametro','idUbicacionTanque',
	                    'fechaInstalacion','nombreFabricante','idTipoTanque','ejeMayor','idUnidadEjeMayor','ejeMenor','idUnidadEjeMenor', 
	                    'profundidad','idUnidadProfundidad','lado','idUnidadLado','alto','idUnidadAlto','ancho','idUnidadAncho','idMaterial','espesor',
	                    'idUnidadEspesor','idPared','proteccionPintura','proteccionCatodica','proteccionRevestimiento','idTipoEstado','Estado','tuberiaEnterrado'];
	    var columnas = [
	        { name : "idItem", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idAlmacenamiento", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "numero", width : 55, sortable : false, hidden: false, align : "center" },
		    { name : "totalCompartimiento", width : 95, sortable : false, hidden: false, align : "center" },
	        { name : "idMesFabricacion.idMaestroColumna", width : 70, sortable : false, hidden: true, align : "center"},
	        { name : "idMesFabricacion.descripcion", width : 110, sortable : false, hidden: true, align : "center"},
	        { name : "anioFabricacion", width : 110, sortable : false, hidden: true, align : "center"},
	        { name : "mesFabricacion", width : 110, sortable : false, hidden: false, align : "center"},
	        { name : "numeroSerie", width : 95, sortable : false, hidden: false, align : "center"},
	        { name : "capacidadAlmacenamientoGrilla", width : 115, sortable : false, hidden: false, align : "center",formatter: "dosDecimales"},
	        { name : "capacidad", width : 115, sortable : false, hidden: true, align : "center" },
	        { name : "estado", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadSupervisada", width : 150, sortable : false, hidden: true, align : "center"},
	        { name : "longitud", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadMedidaLongitud", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "diametro", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadMedidaDiametro", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idUbicacionTanque", width : 190, sortable : false, hidden: true, align : "center" },
	        // REQF-002 - BITMINDS - Inicio
	        { name : "fechaInstalacion", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "nombreFabricante", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idTipoTanque", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "ejeMayor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadEjeMayor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "ejeMenor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadEjeMenor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "profundidad", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadProfundidad", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "lado", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadLado", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "alto", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadAlto", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "ancho", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadAncho", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idMaterial", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "espesor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidadEspesor", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "idPared", width : 190, sortable : false, hidden: true, align : "center" },
	        { name : "proteccionPintura", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "proteccionCatodica", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "proteccionRevestimiento", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idTipoEstado.idMaestroColumna", width : 135, sortable : false, hidden: true, align : "center" },
	        { name : "idTipoEstado.descripcion", width : 135, sortable : false, hidden: false, align : "center" },
	        { name : "tuberiaEnterrada", width : 135, sortable : false, hidden: true, align : "center" },
	        // REQF-002 - BITMINDS - Fin
	  	];
	    
	    var url = "/siguoweb/pages/almacenamiento/findAlmacenamientosTemporales";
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
            	idUnidadSupervisadaTemp: $('#IdUnidadSupervisada').val()
            },
            hidegrid: false,
            rowNum: 20,
            mtype:'GET',
            pager: "#paginacion"+nombreGrid,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: nombres,
            colModel: columnas,
            height: "auto",
            viewrecords: true,
            caption: "Listados de Tanques nuevos Registrados por el Agente", //REQF-002 - BITMINDS
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idItem"
            },
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkConsultarAlmacenamientoTemp').attr('onClick', 'mantenimientoAlmacenamiento.abrirMantenimientoAlmacenamientoTemp("consultar","'+rowid +'","gridAlmacenamientoTemp")');
                $('#linkEditarAlmacenamientoTemp').attr('onClick', 'mantenimientoAlmacenamiento.abrirMantenimientoAlmacenamientoTemp("modificar","'+rowid +'","gridAlmacenamientoTemp")');
                $('#linkEliminarAlmacenamientoTemp').attr('onClick', 'mantenimientoAlmacenamiento.validarEliminarAlmacenamientoTemp("' + rowid +'")');
                //$('#linkAgregarCompartimientoTemp').attr('onClick', 'mantenimientoCompartimiento.abrirMantenimientoCompartimiento("insertar","'+rowid +'","gridAlmacenamientoTemp")');
                
                
                    $('#contextMenuAlmacenamientoTemp li a[value="CO-ALMACENAMIENTO"]').html($('#divEnlaceTagConsultarAlmacenamientoTemp').html());
               // } else {  
               // 	console.log("2ew")
               //     $('#contextMenuAlmacenamientoTemp li a[value="CO-ALMACENAMIENTO"]').remove();
                
              //  if($('#divEnlaceTagEditarAlmacenamientoTemp input').html()!=null){
                    $('#contextMenuAlmacenamientoTemp li a[value="MO-ALMACENAMIENTO"]').html($('#divEnlaceTagEditarAlmacenamientoTemp').html());
              //  } else {  
              //      $('#contextMenuAlmacenamientoTemp li a[value="MO-ALMACENAMIENTO"]').remove();
              //  }
                
              //  if($('#divEnlaceTagEliminarAlmacenamientoTemp input').html()!=null){
                    $('#contextMenuAlmacenamientoTemp li a[value="EL-ALMACENAMIENTO"]').html($('#divEnlaceTagEliminarAlmacenamientoTemp').html());
               // } else {  
               //     $('#contextMenuAlmacenamientoTemp li a[value="EL-ALMACENAMIENTO"]').remove();
              //  }
                
              //  if($('#divEnlaceTagAgregarCompartimientoTemp input').html()!=null){
                    $('#contextMenuAlmacenamientoTemp li a[value="IN-COMPARTIMIENTO"]').html($('#divEnlaceTagAgregarCompartimientoTemp').html());
              //  } else {  
              //      $('#contextMenuAlmacenamientoTemp li a[value="IN-COMPARTIMIENTO"]').remove();
              //  }
            },
            loadComplete: function(data){
            	
            	$('#contextMenuAlmacenamientoTemp').parent().css('opacity',1);
            	$('#contextMenuAlmacenamientoTemp').parent().remove();
                $('#divContextMenuAlmacenamientoTemp').html("");

            	if($('#tipo').val()!='CO'){
	                $('#divContextMenuAlmacenamientoTemp').html("<ul id='contextMenuAlmacenamientoTemp'>"
	                		+"<li> <a value='CO-ALMACENAMIENTO'></a></li>"
	            			+"<li> <a value='MO-ALMACENAMIENTO'></a></li>"
	            			+"<li> <a value='EL-ALMACENAMIENTO'></a></li>"
	            			//+"<li> <a value='IN-COMPARTIMIENTO'></a></li>"
	                    + "</ul>");
                }else{
                	$('#divContextMenuAlmacenamientoTemp').html("<ul id='contextMenuAlmacenamientoTemp'>"
                			+"<li> <a value='CO-ALMACENAMIENTO'></a></li>"
                			+ "</ul>"); 	
                }
            	$('#contextMenuAlmacenamientoTemp').puicontextmenu({
                    target: $('#gridAlmacenamientoTemp')
                });
            }
        });
	},
	
	abrirMantenimientoAlmacenamiento: function(accion, rowid, idGrid){

		switch (accion){
	        case 'insertar' :
	            title="Nuevo Tanque";break;
	        case 'modificar' :
	            title="Editar Tanque";break;
	        case 'consultar' :
	        	
	            title="Consultar Tanque";break;
	            
	        default :
	            title="";break;
		}
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);

		// BITMINDS - Inicio
		if (!rowid.length == 0) {
			var fechaInstalacionParse = $.datepicker.parseDate("yy-mm-dd", row.fechaInstalacion);
			var fechaInstalacionFormatted = $.datepicker.formatDate("dd/mm/yy", fechaInstalacionParse);
		}
		
        anioHermeticidad = row.anioFabricacion;
        mesFabricacion = row['idMesFabricacion.descripcion'];
        
		// BITMINDS - Fin
        $.ajax({
            url:baseURL + "pages/almacenamiento/abrirMantenimientoAlmacenamiento",
            type:'POST',
            async:false,
            data:{
            	accion								: accion,
            	idAlmacenamiento					: row.idAlmacenamiento,
            	capacidad							: row.capacidad,
            	numero								: row.numero,
            	anioFabricacion						: row.anioFabricacion,
            	numeroSerie							: row.numeroSerie,
            	estado								: row.estado,
            	'idMesFabricacion.idMaestroColumna'	: row['idMesFabricacion.idMaestroColumna'],
            	longitud							: row.longitud,
            	idUnidadMedidaLongitud				: row.idUnidadMedidaLongitud,
            	diametro							: row.diametro,
            	idUnidadMedidaDiametro				: row.idUnidadMedidaDiametro,
            	idUbicacionTanque					: row.idUbicacionTanque,
            	cantidadCompartimientos				: row.cantidadCompartimientos,
            	// REQF-002 - BITMINDS - Inicio
            	fechaInstalacion					: fechaInstalacionFormatted,
    	        nombreFabricante					: row.nombreFabricante,
    	        idTipoTanque						: row.idTipoTanque,
    	        ejeMayor							: row.ejeMayor,
    	        idUnidadEjeMayor					: row.idUnidadEjeMayor,	
    	        ejeMenor							: row.ejeMenor,
    	        idUnidadEjeMenor					: row.idUnidadEjeMenor,
    	        profundidad							: row.profundidad,
    	        idUnidadProfundidad					: row.idUnidadProfundidad,
    	        lado								: row.lado,
    	        idUnidadLado						: row.idUnidadLado,
    	        alto								: row.alto,
    	        idUnidadAlto						: row.idUnidadAlto,
    	        ancho								: row.ancho,
    	        idUnidadAncho						: row.idUnidadAncho,
    	        idMaterial							: row.idMaterial,
    	        espesor								: row.espesor,
    	        idUnidadEspesor						: row.idUnidadEspesor,
    	        idPared								: row.idPared,
    	        proteccionPintura					: row.proteccionPintura,
    	        proteccionCatodica					: row.proteccionCatodica,
    	        proteccionRevestimiento				: row.proteccionRevestimiento,
    	        tuberiaEnterrada				: row.tuberiaEnterrada,
                'idTipoEstado.idMaestroColumna'		: row['idTipoEstado.idMaestroColumna']
            	// REQF-002 - BITMINDS - Fin
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoAlmacenamiento").html(data);
                $("#dialogMantenimientoAlmacenamiento").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "auto",
                    position: ['center', 'top+20'],
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: title,
                    closeText: "Cerrar",
                    close: function(event, ui) {
                        $(this).empty();
                    }
                });
                mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamiento('CompartimientoAlmacenamiento',row.idAlmacenamiento,accion);
                mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamientoTemp2('CompartimientoAlmacenamientoTemp',row.idAlmacenamiento,accion,1);

                if(accion=='insertar'){
                	$('#botonEditarAlmacenamiento input').attr('style', 'display:none');
                	$('#botonGuardarAlmacenamientoTemp input').attr('style', 'display:none');

                	$('#divNroTanque').hide();
                }else if(accion=='modificar'){
                	$('#divNroTanque').show();
                	$('#botonGuardarAlmacenamiento input').attr('style', 'display:none');
                	$('#botonGuardarAlmacenamientoTemp input').attr('style', 'display:none');
                }else if(accion=='consultar'){
                	mantenimientoAlmacenamiento.procesarGridConsultaProductosAlmacenamiento('ProductoAlmacenamiento',row.idAlmacenamiento,null,null);
                	$('#formularioAlmacenamiento input, #formularioAlmacenamiento select').attr('disabled', true);
                	$('#botonGuardarAlmacenamiento div,#botonEditarAlmacenamiento div').attr('style', 'display:none');
                	$('#botonGuardarAlmacenamientoTemp div,#botonEditarAlmacenamientoTemp div').attr('style', 'display:none');

                	$('#divNroTanque').show();
                }
                
            },
            error:errorAjax
        });
	},
	abrirMantenimientoAlmacenamientoTemp: function(accion, rowid, idGrid){

		switch (accion){
	        case 'insertar' :
	            title="Nuevo Tanque";break;
	        case 'modificar' :
	            title="Migrar Tanque";break;
	        case 'consultar' :
	        	
	            title="Consultar Tanque";break;
	            
	        default :
	            title="";break;
		}
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);

		// BITMINDS - Inicio
		if (!rowid.length == 0) {
			var fechaInstalacionParse = $.datepicker.parseDate("yy-mm-dd", row.fechaInstalacion);
			var fechaInstalacionFormatted = $.datepicker.formatDate("dd/mm/yy", fechaInstalacionParse);
		}
        anioHermeticidad = row.anioFabricacion;
        mesFabricacion = row['idMesFabricacion.descripcion'];
        
		// BITMINDS - Fin
        $.ajax({
            url:baseURL + "pages/almacenamiento/abrirMantenimientoAlmacenamientoTemp",
            type:'POST',
            async:false,
            data:{
            	accion								: accion,
            	idItem								: row.idItem,
            	idAlmacenamiento					: row.idAlmacenamiento,
            	capacidad							: row.capacidad,
            	numero								: row.numero,
            	anioFabricacion						: row.anioFabricacion,
            	numeroSerie							: row.numeroSerie,
            	estado								: row.estado,
            	'idMesFabricacion.idMaestroColumna'	: row['idMesFabricacion.idMaestroColumna'],
            	longitud							: row.longitud,
            	idUnidadMedidaLongitud				: row.idUnidadMedidaLongitud,
            	diametro							: row.diametro,
            	idUnidadMedidaDiametro				: row.idUnidadMedidaDiametro,
            	idUbicacionTanque					: row.idUbicacionTanque,
            	cantidadCompartimientos				: row.cantidadCompartimientos,
            	// REQF-002 - BITMINDS - Inicio
            	fechaInstalacion					: fechaInstalacionFormatted,
    	        nombreFabricante					: row.nombreFabricante,
    	        idTipoTanque						: row.idTipoTanque,
    	        ejeMayor							: row.ejeMayor,
    	        idUnidadEjeMayor					: row.idUnidadEjeMayor,	
    	        ejeMenor							: row.ejeMenor,
    	        idUnidadEjeMenor					: row.idUnidadEjeMenor,
    	        profundidad							: row.profundidad,
    	        idUnidadProfundidad					: row.idUnidadProfundidad,
    	        lado								: row.lado,
    	        idUnidadLado						: row.idUnidadLado,
    	        alto								: row.alto,
    	        idUnidadAlto						: row.idUnidadAlto,
    	        ancho								: row.ancho,
    	        idUnidadAncho						: row.idUnidadAncho,
    	        idMaterial							: row.idMaterial,
    	        espesor								: row.espesor,
    	        idUnidadEspesor						: row.idUnidadEspesor,
    	        idPared								: row.idPared,
    	        proteccionPintura					: row.proteccionPintura,
    	        proteccionCatodica					: row.proteccionCatodica,
    	        proteccionRevestimiento				: row.proteccionRevestimiento,
    	        tuberiaEnterrada					: row.tuberiaEnterrada,
                'idTipoEstado.idMaestroColumna'		: row['idTipoEstado.idMaestroColumna']
            	// REQF-002 - BITMINDS - Fin
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoAlmacenamiento").html(data);
                $("#dialogMantenimientoAlmacenamiento").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "auto",
                    position: ['center', 'top+20'],
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: title,
                    closeText: "Cerrar",
                    close: function(event, ui) {
                        $(this).empty();
                    }
                });
                mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamientoTemp('CompartimientoAlmacenamiento',row.idItem,accion,0);
                //mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamientoTemp2('CompartimientoAlmacenamiento',row.idItem,accion,0);

                if(accion=='insertar'){
                	$('#botonEditarAlmacenamiento input').attr('style', 'display:none');
                	$('#divNroTanque').hide();
                }else if(accion=='modificar'){
                	$('#divNroTanque').show();
                	$('#botonGuardarAlmacenamiento input').attr('style', 'display:none');
                	$('#botonEditarAlmacenamiento input').attr('style', 'display:none');

                	
                }else if(accion=='consultar'){
                	mantenimientoAlmacenamiento.procesarGridConsultaProductosAlmacenamientoTemp('ProductoAlmacenamiento',row.idItem,null,null);
                	$('#formularioAlmacenamiento input, #formularioAlmacenamiento select').attr('disabled', true);
                	$('#botonGuardarAlmacenamiento div,#botonEditarAlmacenamiento div').attr('style', 'display:none');
                	$('#botonEditarAlmacenamiento div,#botonEditarAlmacenamiento div').attr('style', 'display:none');
                	$('#botonGuardarAlmacenamientoTemp div,#botonEditarAlmacenamientoTemp div').attr('style', 'display:none');

                	$('#divNroTanque').show();
                }
                
            },
            error:errorAjax
        });
	},
	validarEliminarAlmacenamiento: function (rowid){
		confirmer.open(constant.preguntaConfirmacion.remove,"mantenimientoAlmacenamiento.procesarEliminarAlmacenamiento('"+rowid+"','"+false+"')");
	},
	procesarEliminarAlmacenamiento: function (rowid, eliminarCompartimiento){
		var row = $('#gridAlmacenamiento').jqGrid('getRowData', rowid);
	    $.ajax({
	        url:baseURL + "pages/almacenamiento/eliminarAlmacenamiento",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data:{
	        	idAlmacenamiento: rowid,
	        	eliminarCompartimiento: eliminarCompartimiento
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
	            }else if(data.resultado=="RESTRICT"){
	            	confirmer.open(data.mensaje,"mantenimientoAlmacenamiento.procesarEliminarAlmacenamiento('"+rowid+"','"+true+"')");
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	validarEliminarAlmacenamientoTemp: function (rowid){
		confirmer.open(constant.preguntaConfirmacion.remove,"mantenimientoAlmacenamiento.procesarEliminarAlmacenamientoTemp('"+rowid+"','"+false+"')");
	},
	procesarEliminarAlmacenamientoTemp: function (rowid, eliminarCompartimiento){
		var row = $('#gridAlmacenamientoTemp').jqGrid('getRowData', rowid);
	    $.ajax({
	        url:baseURL + "pages/almacenamiento/eliminarAlmacenamientoTemp",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data:{
	        	idItem: rowid,
	        	eliminarCompartimiento: eliminarCompartimiento
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                mantenimientoAlmacenamiento.procesarGridAlmacenamientoTemp('AlmacenamientoTemp');
	                mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');

	            }else if(data.resultado=="RESTRICT"){
	            	confirmer.open(data.mensaje,"mantenimientoAlmacenamiento.procesarEliminarAlmacenamientoTemp('"+rowid+"','"+true+"')");
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	procesarGridCompartimientoAlmacenamiento: function(nombreGrid, idAlmacenamiento,accion){
	    var nombres = ['idCompartimiento','idAlmacenamiento','Compartimiento N°'
	                    ,'Exclusivo','Sistema de Recuperaci&oacute;n de vapor','Capacidad','capacidad','Tiene Sif&oacute;n Hacia','Fecha de pr&oacute;xima hermeticidad','estado','estado','idUnidMediCompartimiento', '']; // REQF-002 - BITMINDS
	    var columnas = [
	        { name : "idCompartimiento", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idAlmacenamiento.idAlmacenamiento", width : 55, sortable : false, hidden: true, align : "center" },
		    { name : "numero", width : 120, sortable : false, hidden: false, align : "center" },
	        { name : "exclusivo", width : 100, sortable : false, hidden: true, align : "center",formatter: "descripcionConfirmacionExclusivo"}, //REQF-002 - BITMINDS
	        { name : "sistemaRecVapores", width : 100, sortable : false, hidden: false, align : "center",formatter: "descripcionConfirmacionSistema"},
	        { name : "idUnidMediCompartimiento.nombreCorto", width : 120, sortable : false, hidden: false, align : "center",formatter: "descripcionCapacidadCompartimiento"},
	        { name : "capacidad", width : 130, sortable : false, hidden: true, align : "center"},
	        { name : "componenteAlmacenamientoSifon", width : 170, sortable : false, hidden: false, align : "center" },
	        { name : "fechaProxPruebHermeticidadDDMMYYYY", width : 120, sortable : false, hidden: false, align : "center"},
	        { name : "estado", width : 120, sortable : false, hidden: true, align : "center" },
            { name : "idTipoEstado.descripcion", width : 120, sortable : false, hidden: false, align : "center" }, // REQF-002 - BITMINDS
	        { name : "idUnidMediCompartimiento.idUnidadMedida", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "fechaProxPruebHermeticidad", width : 50, sortable : false, hidden: true, align : "center" }
	  	];
	    
	    var url = "/siguoweb/pages/almacenamiento/findCompartimientos";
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
            	idAlmacenamiento: idAlmacenamiento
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
            caption: "Listado de Compartimientos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idCompartimiento"
            },
            onSelectRow: function(rowid, status) {
            	var row=$('#grid'+nombreGrid).jqGrid("getRowData",rowid);
            	mantenimientoAlmacenamiento.procesarGridConsultaProductosAlmacenamiento('ProductoAlmacenamiento',idAlmacenamiento,rowid,row.numero);
            	grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
            	if(accion!='consultar'){
	            	$('#linkEditarCompartimientoAlmacenamiento').attr('onClick', 'mantenimientoCompartimiento.abrirMantenimientoCompartimientoAlmacenamiento("modificar","'+rowid +'","gridCompartimientoAlmacenamiento")');
	                $('#linkEliminarCompartimientoAlmacenamiento').attr('onClick', 'mantenimientoCompartimiento.validarEliminarCompartimiento("' + rowid +'","editarTanque")');
	                
	                if($('#divEnlaceTagEditarCompartimientoAlmacenamiento input').html()!=null){
	                    $('#contextMenuCompartimientoAlmacenamiento li a[value="MO-COMPARTIMIENTO"]').html($('#divEnlaceTagEditarCompartimientoAlmacenamiento').html());
	                } else {
	                    $('#contextMenuCompartimientoAlmacenamiento li a[value="MO-COMPARTIMIENTO"]').remove();
	                }
	                
	                if($('#divEnlaceTagEliminarCompartimientoAlmacenamiento input').html()!=null){
	                    $('#contextMenuCompartimientoAlmacenamiento li a[value="EL-COMPARTIMIENTO"]').html($('#divEnlaceTagEliminarCompartimientoAlmacenamiento').html());
	                } else {
	                    $('#contextMenuCompartimientoAlmacenamiento li a[value="EL-COMPARTIMIENTO"]').remove();
	                }
            	}
            },
            loadComplete: function(data){
            	if(accion!='consultar'){
	            	$('#contextMenuCompartimientoAlmacenamiento').parent().css('opacity',1);
	            	$('#contextMenuCompartimientoAlmacenamiento').parent().remove();
	            	if($('#tipo').val()!='CO'){	
		                $('#divContextMenuCompartimientoAlmacenamiento').html("<ul id='contextMenuCompartimientoAlmacenamiento'>"
		                		+"<li> <a value='MO-COMPARTIMIENTO'></a></li>"
		            			+"<li> <a value='EL-COMPARTIMIENTO'></a></li>"
		                    + "</ul>");
	            	}
	            	
	                $('#contextMenuCompartimientoAlmacenamiento').puicontextmenu({
	                    target: $('#gridCompartimientoAlmacenamiento')
	                });
	                
	                if((data.registros)==1){
	                	$('#idUMCompartimientoHabilita').val('0');
	                } else if((data.registros)>1){
	                	$('#idUMCompartimientoHabilita').val('1');
	                }
            	}
            }
        });
	},
	procesarGridCompartimientoAlmacenamientoTemp: function(nombreGrid, idItem,accion,flag){
	    var nombres = ['idItem','idCompartimiento','idAlmacenamiento','Compartimiento N°'
	                    ,'Exclusivo','Sistema de Recuperaci&oacute;n de vapor','Capacidad','capacidad','Tiene Sif&oacute;n Hacia','Fecha de pr&oacute;xima hermeticidad','estado','estado','idUnidMediCompartimiento', '']; // REQF-002 - BITMINDS
	    var columnas = [
	        { name : "idItem", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idCompartimiento", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idAlmacenamiento.idAlmacenamiento", width : 55, sortable : false, hidden: true, align : "center" },
		    { name : "numero", width : 120, sortable : false, hidden: false, align : "center" },
	        { name : "exclusivo", width : 100, sortable : false, hidden: true, align : "center",formatter: "descripcionConfirmacionExclusivo"}, //REQF-002 - BITMINDS
	        { name : "sistemaRecVapores", width : 100, sortable : false, hidden: false, align : "center",formatter: "descripcionConfirmacionSistema"},
	        { name : "idUnidMediCompartimiento.nombreCorto", width : 120, sortable : false, hidden: false, align : "center",formatter: "descripcionCapacidadCompartimiento"},
	        { name : "capacidad", width : 130, sortable : false, hidden: true, align : "center"},
	        { name : "componenteAlmacenamientoSifon", width : 170, sortable : false, hidden: false, align : "center" },
	        { name : "fechaProxPruebHermeticidadDDMMYYYY", width : 120, sortable : false, hidden: false, align : "center"},
	        { name : "estado", width : 120, sortable : false, hidden: true, align : "center" },
            { name : "idTipoEstado.descripcion", width : 120, sortable : false, hidden: false, align : "center" }, // REQF-002 - BITMINDS
	        { name : "idUnidMediCompartimiento.idUnidadMedida", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "fechaProxPruebHermeticidad", width : 50, sortable : false, hidden: true, align : "center" }
	  	];
	    
	    var url = "/siguoweb/pages/almacenamiento/findCompartimientosTemp";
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
            	idItem: idItem,
            	flag: 	flag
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
            caption: "Listado de Compartimientos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idItem"
            },
            onSelectRow: function(rowid, status) {
            	var row=$('#grid'+nombreGrid).jqGrid("getRowData",rowid);

            	mantenimientoAlmacenamiento.procesarGridConsultaProductosAlmacenamientoTemp('ProductoAlmacenamiento',idItem,rowid,row.numero);
            	grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
            	if(accion!='consultar'){
	            	//$('#linkEditarCompartimientoAlmacenamientoTemp').attr('onClick', 'mantenimientoCompartimiento.abrirMantenimientoCompartimientoAlmacenamientoTemp("modificar","'+rowid +'","gridCompartimientoAlmacenamiento")');
	                //$('#linkEliminarCompartimientoAlmacenamiento').attr('onClick', 'mantenimientoCompartimiento.validarEliminarCompartimiento("' + rowid +'","editarTanque")');
	
	              //  if($('#divEnlaceTagEditarCompartimientoAlmacenamientoTemp input').html()!=null){
	             //       $('#contextMenuCompartimientoAlmacenamiento li a[value="MO-COMPARTIMIENTO"]').html($('#divEnlaceTagEditarCompartimientoAlmacenamientoTemp').html());
	              //  } else {
	                    $('#contextMenuCompartimientoAlmacenamiento li a[value="MO-COMPARTIMIENTO"]').remove();
	              //  }
	                
	               // if($('#divEnlaceTagEliminarCompartimientoAlmacenamiento input').html()!=null){
	               //    $('#contextMenuCompartimientoAlmacenamiento li a[value="EL-COMPARTIMIENTO"]').html($('#divEnlaceTagEliminarCompartimientoAlmacenamiento').html());
	               // } else {
	                    $('#contextMenuCompartimientoAlmacenamiento li a[value="EL-COMPARTIMIENTO"]').remove();
	               // }
	                    $('#contextMenuCompartimientoAlmacenamiento').parent().css('opacity',1);
		            	$('#contextMenuCompartimientoAlmacenamiento').parent().remove();
            	}
            },
            loadComplete: function(data){
            	if(accion!='consultar'){
	            	$('#contextMenuCompartimientoAlmacenamiento').parent().css('opacity',1);
	            	$('#contextMenuCompartimientoAlmacenamiento').parent().remove();
	            	if($('#tipo').val()!='CO'){	
		                $('#divContextMenuCompartimientoAlmacenamiento').html("<ul id='contextMenuCompartimientoAlmacenamiento'>"
		                		+"<li> <a value='MO-COMPARTIMIENTO'></a></li>"
		            			+"<li> <a value='EL-COMPARTIMIENTO'></a></li>"
		                    + "</ul>");
	            	}
	            	
	                $('#contextMenuCompartimientoAlmacenamiento').puicontextmenu({
	                    target: $('#gridCompartimientoAlmacenamiento')
	                });
	                
	                if((data.registros)==1){
	                	$('#idUMCompartimientoHabilita').val('0');
	                } else if((data.registros)>1){
	                	$('#idUMCompartimientoHabilita').val('1');
	                }
            	}
            }
        });
	},
	procesarGridCompartimientoAlmacenamientoTemp2: function(nombreGrid, idItem,accion,flag){
	
	    var nombres = ['idItem','idCompartimiento','idAlmacenamiento','Compartimiento N°'
	                    ,'Exclusivo','Sistema de Recuperaci&oacute;n de vapor','Capacidad','capacidad','Tiene Sif&oacute;n Hacia','Fecha de pr&oacute;xima hermeticidad','estado','estado','idUnidMediCompartimiento', '']; // REQF-002 - BITMINDS
	    var columnas = [
	        { name : "idItem", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idCompartimiento", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idAlmacenamiento.idAlmacenamiento", width : 55, sortable : false, hidden: true, align : "center" },
		    { name : "numero", width : 120, sortable : false, hidden: false, align : "center" },
	        { name : "exclusivo", width : 100, sortable : false, hidden: true, align : "center",formatter: "descripcionConfirmacionExclusivo"}, //REQF-002 - BITMINDS
	        { name : "sistemaRecVapores", width : 100, sortable : false, hidden: false, align : "center",formatter: "descripcionConfirmacionSistema"},
	        { name : "idUnidMediCompartimiento.nombreCorto", width : 120, sortable : false, hidden: false, align : "center",formatter: "descripcionCapacidadCompartimiento"},
	        { name : "capacidad", width : 130, sortable : false, hidden: true, align : "center"},
	        { name : "componenteAlmacenamientoSifon", width : 170, sortable : false, hidden: false, align : "center" },
	        { name : "fechaProxPruebHermeticidadDDMMYYYY", width : 120, sortable : false, hidden: false, align : "center"},
	        { name : "estado", width : 120, sortable : false, hidden: true, align : "center" },
            { name : "idTipoEstado.descripcion", width : 120, sortable : false, hidden: false, align : "center" }, // REQF-002 - BITMINDS
	        { name : "idUnidMediCompartimiento.idUnidadMedida", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "fechaProxPruebHermeticidad", width : 50, sortable : false, hidden: true, align : "center" }
	  	];
	    
	    var url = "/siguoweb/pages/almacenamiento/findCompartimientosTemp";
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
            	idItem: idItem,
            	flag: 	flag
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
            caption: "Listado de Compartimientos Registrados por el Agente",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idItem"
            },
//            onSelectRow: function(rowid, status) {

//            	var row=$('#grid'+nombreGrid).jqGrid("getRowData",rowid);
//
//            	mantenimientoAlmacenamiento.procesarGridConsultaProductosAlmacenamientoTemp('ProductoAlmacenamiento',idItem,rowid,row.numero);
//            	grid.resetSelection();
//           },
            onRightClickRow: function(rowid, iRow, iCol, e) {
            	var row=$('#grid'+nombreGrid).jqGrid("getRowData",rowid);

            	if(accion!='consultar'){
	                $('#linkEliminarCompartimientoAlmacenamientoTemp').attr('onClick', 'mantenimientoCompartimiento.validarEliminarCompartimientoTemp("' + rowid +'","editarTanque")');
	                $('#linkEditarCompartimientoAlmacenamientoTemp2').attr('onClick', 'mantenimientoCompartimiento.validarMigrarCompartimiento("' + rowid +'","agregarCompartimiento")');
	                
	                if($('#divEnlaceTagEliminarCompartimientoAlmacenamientoTemp input').html()!=null){
	                    $('#contextMenuCompartimientoAlmacenamientoTemp li a[value="EL-COMPARTIMIENTO"]').html($('#divEnlaceTagEliminarCompartimientoAlmacenamientoTemp').html());
	                } else {
	                    $('#contextMenuCompartimientoAlmacenamientoTemp li a[value="EL-COMPARTIMIENTO"]').remove();
	                }
	                
	                if($('#divEnlaceTagEditarCompartimientoAlmacenamientoTemp2 input').html()!=null){
	                   $('#contextMenuCompartimientoAlmacenamientoTemp li a[value="IN-COMPARTIMIENTO"]').html($('#divEnlaceTagEditarCompartimientoAlmacenamientoTemp2').html());
	                } else {
	                    $('#contextMenuCompartimientoAlmacenamientoTemp li a[value="IN-COMPARTIMIENTO"]').remove();
	                }
            	}
            },
            loadComplete: function(data){
            	if(accion!='consultar'){
	            	$('#contextMenuCompartimientoAlmacenamientoTemp').parent().css('opacity',1);
	            	$('#contextMenuCompartimientoAlmacenamientoTemp').parent().remove();
	            	if($('#tipo').val()!='CO'){	
		                $('#divContextMenuCompartimientoAlmacenamientoTemp').html("<ul id='contextMenuCompartimientoAlmacenamientoTemp'>"
		                		+"<li> <a value='EL-COMPARTIMIENTO'></a></li>"
		            			+"<li> <a value='IN-COMPARTIMIENTO'></a></li>"

		                    + "</ul>");
	            	}
	            	
	                $('#contextMenuCompartimientoAlmacenamientoTemp').puicontextmenu({
	                    target: $('#gridCompartimientoAlmacenamientoTemp')
	                });
	                
	                if((data.registros)==1){
	                	$('#idUMCompartimientoHabilita').val('0');
	                } else if((data.registros)>1){
	                	$('#idUMCompartimientoHabilita').val('1');
	                }
            	}
            }
        });
	},
	procesarGridConsultaProductosAlmacenamiento: function(nombreGrid, idAlmacenamiento,idCompartimiento, numeroCompartimiento){
		var nombres = ['idProductoXCompartimiento','IdProducto','idCompartimiento','Compartimiento N°','Estado de Compartimiento','Producto N°','Código', 'Nombre Corto', 'Nombre']; // REQF-002 - BITMINDS
		var columnas = [
			{name : "idProductoXCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "producto.idProducto",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "compartimiento.idCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "numeroCompartimiento",width : 120,sortable : false,hidden: false,align : "center"},
            {name: 'idTipoEstado', width: 200, align: 'center', editable: false, edittype: 'select', // REQF-002 - BITMINDS
                editoptions: {
                    value: function() { return buildSelect(); }
                },
                formatter: function (cellvalue, options, rowObject, action) {
            	   var options= '<select disabled>';
                    $.ajax({
                        url:baseURL + "pages/almacenamiento/getTipoEstadoProductoLst",
                        type:'POST',
                        async:false,
                        data:{},
                        success:function(datos){
                            for(i=0;i<datos['tipoEstadoProductoLst'].length;i++){
                                if (cellvalue == datos['tipoEstadoProductoLst'][i].idMaestroColumna) {
                                    options=options+'<option value='+ datos['tipoEstadoProductoLst'][i].idMaestroColumna +' selected="selected">' + datos['tipoEstadoProductoLst'][i]['descripcion'].toString() + '</option>';
                                }else{
                                    options=options+'<option value='+ datos['tipoEstadoProductoLst'][i].idMaestroColumna +'>' + datos['tipoEstadoProductoLst'][i]['descripcion'].toString() + '</option>';
								}
                            }
                            options=options+'</select>';
                        },
                        error:errorAjax
                    })
                    return options;
                }
            },
			{name : "numeroProducto",width : 70,sortable : false,hidden: true,align : "center"}, // REQF-002 - BITMINDS
			{name : "producto.codigo",width : 90,sortable : false,hidden: false,align : "center"},
			{name : "producto.nombreCorto",width : 150,sortable : false,hidden: true,align : "center"}, // REQF-002 - BITMINDS
			{name : "producto.nombreLargo", width : 150,sortable : false,hidden: false,align : "center"},
		];
	    
	    var url = "/siguoweb/pages/almacenamiento/findProductosConsultaAlmacenamiento";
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
            	idAlmacenamiento	: idAlmacenamiento,
            	idCompartimiento	: idCompartimiento,
            	numeroCompartimiento: numeroCompartimiento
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
            caption: "Listado de Productos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idProductoXCompartimiento"
            },
            onSelectRow: function(rowid, status) {

            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
            	
            },
            loadComplete: function(data){
            }
        });
	},
	
	procesarGridConsultaProductosAlmacenamientoTemp: function(nombreGrid, idItem,idCompartimiento, numeroCompartimiento){
		var nombres = ['idProductoXCompartimiento','IdProducto','idCompartimiento','Compartimiento N°','Estado de Compartimiento','Producto N°','Código', 'Nombre Corto', 'Nombre']; // REQF-002 - BITMINDS
		var columnas = [
			{name : "idProductoXCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "producto.idProducto",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "compartimiento.idCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "numeroCompartimiento",width : 120,sortable : false,hidden: false,align : "center"},
            {name: 'idTipoEstado.idMaestroColumna', width: 200, align: 'center', editable: false, edittype: 'select', // REQF-002 - BITMINDS
                editoptions: {
                    value: function() { return buildSelect(); }
                },
                formatter: function (cellvalue, options, rowObject, action) {
            	   var options= '<select disabled>';
                    $.ajax({
                        url:baseURL + "pages/almacenamiento/getTipoEstadoProductoLst",
                        type:'POST',
                        async:false,
                        data:{},
                        success:function(datos){
                            for(i=0;i<datos['tipoEstadoProductoLst'].length;i++){
                                if (cellvalue == datos['tipoEstadoProductoLst'][i].idMaestroColumna) {
                                    options=options+'<option value='+ datos['tipoEstadoProductoLst'][i].idMaestroColumna +' selected="selected">' + datos['tipoEstadoProductoLst'][i]['descripcion'].toString() + '</option>';
                                }else{
                                    options=options+'<option value='+ datos['tipoEstadoProductoLst'][i].idMaestroColumna +'>' + datos['tipoEstadoProductoLst'][i]['descripcion'].toString() + '</option>';
								}
                            }
                            options=options+'</select>';
                        },
                        error:errorAjax
                    })
                    return options;
                }
            },
			{name : "numeroProducto",width : 70,sortable : false,hidden: true,align : "center"}, // REQF-002 - BITMINDS
			{name : "producto.codigo",width : 90,sortable : false,hidden: false,align : "center"},
			{name : "producto.nombreCorto",width : 150,sortable : false,hidden: true,align : "center"}, // REQF-002 - BITMINDS
			{name : "producto.nombreLargo", width : 150,sortable : false,hidden: false,align : "center"},
		];
	    
	    var url = "/siguoweb/pages/almacenamiento/findProductosConsultaAlmacenamientoTemp";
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
            	idItem	: idItem,
            	idCompartimiento	: idItem,
            	numeroCompartimiento: numeroCompartimiento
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
            caption: "Listado de Productos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idProductoXCompartimiento"
            },
            onSelectRow: function(rowid, status) {
            },
            loadComplete: function(data){
            }
        });
	},
};

// Compartimiento
var mantenimientoCompartimiento ={
		procesarGridCompartimiento: function(nombreGrid, idAlmacenamiento,accion){
	    var nombres = ['idCompartimiento','idAlmacenamiento','Compartimiento N°'
	                    ,'Sistema de Recuperaci&oacute;n de vapor','Capacidad','capacidad','estado','idUnidMediCompartimiento.idUnidadMedida', 'Fecha de pr&oacute;xima hermeticidad'];
	    var columnas = [
	        { name : "idCompartimiento", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idAlmacenamiento", width : 55, sortable : false, hidden: true, align : "center" },
		    { name : "numero", width : 120, sortable : false, hidden: false, align : "center" },
	        { name : "sistemaRecVapores", width : 200, sortable : false, hidden: false, align : "center",formatter: "descripcionConfirmacionSistema"},
	        { name : "idUnidMediCompartimiento.nombreCorto", width : 120, sortable : false, hidden: false, align : "center",formatter: "descripcionCapacidadCompartimiento"},
	        { name : "capacidad", width : 130, sortable : false, hidden: true, align : "center"},
	        { name : "estado", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "idUnidMediCompartimiento.idUnidadMedida", width : 50, sortable : false, hidden: true, align : "center" },
	        { name : "fechaProxPruebHermeticidadDDMMYYYY", width : 120, sortable : false, hidden: false, align : "center" }
	  	];
	    
	    var url = "/siguoweb/pages/almacenamiento/findCompartimientos";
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
            	idAlmacenamiento: idAlmacenamiento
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
            caption: "Listado de Compartimientos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idCompartimiento"
            },
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
            	if(accion!='consultar'){
	            	$('#linkAgregarProductoCompartimiento').attr('onClick', 'mantenimientoProducto.abrirMantenimientoProducto("insertar","'+rowid +'","gridCompartimiento")');
	                $('#linkEliminarCompartimiento').attr('onClick', 'mantenimientoCompartimiento.validarEliminarCompartimiento("' + rowid +'","agregarCompartimiento")');
	                
	                if($('#divEnlaceTagAgregarProductoCompartimiento input').html()!=null){
	                    $('#contextMenuCompartimiento li a[value="IN-PRODUCTO"]').html($('#divEnlaceTagAgregarProductoCompartimiento').html());
	                } else {
	                    $('#contextMenuCompartimiento li a[value="IN-PRODUCTO"]').remove();
	                }
	                
	                if($('#divEnlaceTagEliminarCompartimiento input').html()!=null){
	                    $('#contextMenuCompartimiento li a[value="EL-COMPARTIMIENTO"]').html($('#divEnlaceTagEliminarCompartimiento').html());
	                } else {
	                    $('#contextMenuCompartimiento li a[value="EL-COMPARTIMIENTO"]').remove();
	                }
            	}
            },
            loadComplete: function(data){
            	if(accion!='consultar'){
	            	$('#contextMenuCompartimiento').parent().css('opacity',1);
	            	$('#contextMenuCompartimiento').parent().remove();
	            	if($('#tipo').val()!='CO'){	
		                $('#divContextMenuCompartimiento').html("<ul id='contextMenuCompartimiento'>"
		                		+"<li> <a value='IN-PRODUCTO'></a></li>"
		            			+"<li> <a value='EL-COMPARTIMIENTO'></a></li>"
		                    + "</ul>");
	            	}
	                $('#contextMenuCompartimiento').puicontextmenu({
	                    target: $('#gridCompartimiento')
	                });
	                
	                if(data.registros!=0){
	                	$('#idUMCompartimiento').val(data.UMCompartimiento);
	                	$('#idUMCompartimiento').attr('disabled', true);
	                }else{
	                	$('#idUMCompartimiento').attr('disabled', false);
	                }
            	}
            }
        });
	},
	
	abrirMantenimientoCompartimiento: function(accion, rowid, idGrid){
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		
		const tieneProteccion =
			  row.proteccionCatodica === "1" ||
			  row.proteccionPintura === "1" ||
			  row.proteccionRevestimiento === "1";
		
		
		if(row.idMaterial === "" ||row.idPared === "" || row.anioFabricacion === "" || row['idMesFabricacion.descripcion'] === "" || !tieneProteccion){ 

    		alert("No se puede agregar compartimiento, antes debe completar los campos obligatorios del tanque.");
    		return;
    	}		
		
		consultarCodigo(row.idPared);
		var tipoHermeticidad = resultado;
		
		consultarCodigo(row.idMaterial);
		var materialHermeticidad = resultado;
		
    	var mesHermeticidad = row['idMesFabricacion.descripcion'];
    	var fechaInstalacion = new Date(row.anioFabricacion, meses[mesHermeticidad]);
    	var actual = new Date();
        var edadTanque = actual.getFullYear() - fechaInstalacion.getFullYear(); 
        var mesActual = actual.getMonth() +1;
        var mesInstalacionFecha = fechaInstalacion.getMonth();
        var protCatodica = row.proteccionCatodica;
        var protPintura = row.proteccionPintura;
        var protRevestimiento = row.proteccionRevestimiento;
        
        if (mesActual < mesInstalacionFecha) {
            edadTanque--;
        }
     // Calcular la edad en años
        var proximaPrueba = null;

        // Verificando las condiciones del tanque

        // Si el tanque es de fibra de vidrio
           if (materialHermeticidad === "Fibra de Vídrio") {
               if (edadTanque <= 20) {
                   if (proximaPrueba === null) {
                       proximaPrueba = 10;
                   }
               } else {
                   if (proximaPrueba === null) {
                       proximaPrueba = 5;
                   }
               }
           }
           // Si el tanque es metálico y tiene pared doble
           else if (materialHermeticidad === "Metálico" && tipoHermeticidad === "Pared Doble") {
               if (edadTanque <= 20) {
                   if (proximaPrueba === null) {
                       proximaPrueba = 10;
                   }
               } else {
                   if (proximaPrueba === null) {
                       proximaPrueba = 5;
                   }
               }
           }
           // Si el tanque es metálico sin pared doble
           else if (materialHermeticidad === "Metálico") {
               // Si tiene protección catódica
               if (protCatodica === '1') {
                   if (edadTanque <= 14) {
                       if (proximaPrueba === null) {
                           proximaPrueba = 7;
                       }
                   } else if (edadTanque > 14 && edadTanque <= 24) {
                       if (proximaPrueba === null) {
                           proximaPrueba = 5;
                       }
                   } else {
                       if (proximaPrueba === null) {
                           proximaPrueba = 3;
                       }
                   }
               }
               // Si tiene revestimiento asfáltico
               else if (protPintura === '1') {
                   if (edadTanque <= 15) {
                       if (proximaPrueba === null) {
                           proximaPrueba = 5;
                       }
                   } else if (edadTanque > 15 && edadTanque <= 24) {
                       if (proximaPrueba === null) {
                           proximaPrueba = 5;
                       }
                   } else if (edadTanque > 24 && edadTanque <= 30) {
                       if (proximaPrueba === null) {
                           proximaPrueba = 3;
                       }
                   } else {
                       if (proximaPrueba === null) {
                           proximaPrueba = 1;
                       }
                   }
               }
               // Si tiene protección de revestimiento
               else if (protRevestimiento === '1') {
                   if (edadTanque <= 14) {
                       if (proximaPrueba === null) {
                           proximaPrueba = 7;
                       }
                   } else if (edadTanque > 14 && edadTanque <= 24) {
                       if (proximaPrueba === null) {
                           proximaPrueba = 5;
                       }
                   } else {
                       if (proximaPrueba === null) {
                           proximaPrueba = 3;
                       }
                   }
               }
           }

        fechaProximaPrueba = new Date(actual); 
        fechaProximaPrueba.setFullYear(actual.getFullYear() + proximaPrueba);

        
		switch (accion){
	        case 'insertar' :
	            title="Agregar Compartimiento";break;
	        case 'modificar' :
	            title="Editar Compartimiento";break;
	            
	        default :
	            title="";break;
		}
		
        $.ajax({
            url:baseURL + "pages/almacenamiento/abrirMantenimientoCompartimiento",
            type:'POST',
            async:false,
            data:{
            	accion									: accion,
            	idCompartimiento						: row.idCompartimiento,
            	'idAlmacenamiento.idAlmacenamiento'		: row['idAlmacenamiento'],
            	'idAlmacenamiento.numero'				: row.numero,
            	exclusivo								: row.exclusivo,
            	sistemaRecVapores						: row.sistemaRecVapores,
            	capacidad								: 0,
            	'idAlmacenamiento.capacidad'			: row.capacidad,
            	estado									: row.estado,
            	idUnidMediCompartimiento				: row.idUnidMediCompartimiento,
            	'idAlmacenamiento.idUbicacionTanque'	: row.idUbicacionTanque
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoCompartimiento").html(data);
                $("#dialogMantenimientoCompartimiento").dialog({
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

                if(accion=='insertar'){
                	mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento',row['idAlmacenamiento'],accion);
                	$('#botonEditarCompartimiento input').attr('style', 'display:none');
                	$('#divLblNroCompartimiento').hide();
                	$('#divNroCompartimiento').hide();
                    

                   
                	let mesLimiteNum = 1;  
                    let mesFabricacionNum = meses[mesHermeticidad]; 

                    
                	 $("#idProximaPruebaHermeticidadCompartimiento").attr('disabled', false);
                	 
                	 if (row.anioFabricacion >= 2022) {
                		    if (mesFabricacionNum > mesLimiteNum || (mesFabricacionNum === mesLimiteNum && row.anioFabricacion > 2022)) {
                		        // Si el mes es posterior al mes límite o el año es mayor y el mes es igual al límite
                		        $("#idProximaPruebaHermeticidadCompartimiento").attr('disabled', true);
                		        let fechaFormateada = formatDateToDDMMYYYY(fechaProximaPrueba);
                		        $("#idProximaPruebaHermeticidadCompartimiento").val(fechaFormateada);
                		    }
                		}
                	
                	
                }else if(accion=='modificar'){
                	$('#botonGuardarCompartimiento input').attr('style', 'display:none');
                	$('#divLblNroCompartimiento').show();
                	$('#divNroCompartimiento').show();

                	
                }
                
            },
            error:errorAjax
        });
	},
	abrirMantenimientoCompartimientoAlmacenamiento: function(accion, rowid, idGrid){
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		var idAlmacenamiento;
		var capacidadCompartimiento;
		var capacidadTotal;
		switch (accion){
	        case 'insertar' :
	            title="Agregar Compartimiento";break;
	        case 'modificar' :
	            title="Editar Compartimiento";break;
	            
	        default :
	            title="";break;
		}
		
        $.ajax({
            url:baseURL + "pages/almacenamiento/abrirMantenimientoCompartimiento",
            type:'POST',
            async:false,
            data:{
            	accion										: accion,
            	idCompartimiento							: row.idCompartimiento,
            	'idAlmacenamiento.idAlmacenamiento'			: row['idAlmacenamiento.idAlmacenamiento'],
            	'idAlmacenamiento.numero'					: $('#idNumeroTanqueAlmacenamiento').val(),
            	numero										: row.numero,
            	exclusivo									: row.exclusivo,
            	sistemaRecVapores							: row.sistemaRecVapores,
            	capacidad									: row.capacidad,
            	'idAlmacenamiento.capacidad'				: $('#idCapacidadTotalAlmacenamiento').val(),
            	estado										: row.estado,
            	'idUnidMediCompartimiento.idUnidadMedida'	: row['idUnidMediCompartimiento.idUnidadMedida'],
            	'idAlmacenamiento.idUbicacionTanque'		: $('#idUMUbicacionAlmacenamiento').val()
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoCompartimiento").html(data);
                $("#dialogMantenimientoCompartimiento").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "auto",
                    position: ['center', 'top+80'],
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: title,
                    closeText: "Cerrar",
                    close: function(event, ui) {
                        $(this).empty();
                    }
                });
                
                if(accion=='insertar'){
                	mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento',row['idAlmacenamiento.idAlmacenamiento'],accion);
                	$('#botonEditarCompartimiento input').attr('style', 'display:none');
                }else if(accion=='modificar'){
                	// Listar Productos
                	mantenimientoCompartimiento.procesarGridProductoCompartimiento('ProductoAsociado',accion);
                	$('#xbotonGuardarCompartimiento input').attr('style', 'display:none');
                	if($('#idUMCompartimientoHabilita').val()=='1'){
                		$('#idUMCompartimiento').attr('disabled', true);
                	}
                	
                    let mesFabricacionNum = meses[mesFabricacion]; 
                	let mesLimiteNum = 1;  
                	 $("#idProximaPruebaHermeticidadCompartimiento").attr('disabled', false);
                	 
                	if ((anioHermeticidad === 2022 && mesFabricacionNum > mesLimiteNum)) {
                	    $("#idProximaPruebaHermeticidadCompartimiento").attr('disabled', true);
                        
                	}
                }
                
            },
            error:errorAjax
        });
	},
	abrirMantenimientoCompartimientoAlmacenamientoTemp: function(accion, rowid, idGrid){
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		var idAlmacenamiento;
		var capacidadCompartimiento;
		var capacidadTotal;
		switch (accion){
	        case 'insertar' :
	            title="Agregar Compartimiento";break;
	        case 'modificar' :
	            title="Editar Compartimiento";break;
	            
	        default :
	            title="";break;
		}
		
        $.ajax({
            url:baseURL + "pages/almacenamiento/abrirMantenimientoCompartimientoTemp",
            type:'POST',
            async:false,
            data:{
            	accion										: accion,
            	idItem										: row.idItem,
            	'idAlmacenamiento.idAlmacenamiento'			: row['idAlmacenamiento.idAlmacenamiento'],
            	'idAlmacenamiento.numero'					: $('#idNumeroTanqueAlmacenamiento').val(),
            	numero										: row.numero,
            	exclusivo									: row.exclusivo,
            	sistemaRecVapores							: row.sistemaRecVapores,
            	capacidad									: row.capacidad,
            	'idAlmacenamiento.capacidad'				: $('#idCapacidadTotalAlmacenamiento').val(),
            	estado										: row.estado,
            	'idUnidMediCompartimiento.idUnidadMedida'	: row['idUnidMediCompartimiento.idUnidadMedida'],
            	'idAlmacenamiento.idUbicacionTanque'		: $('#idUMUbicacionAlmacenamiento').val()
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoCompartimiento").html(data);
                $("#dialogMantenimientoCompartimiento").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "auto",
                    position: ['center', 'top+80'],
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: title,
                    closeText: "Cerrar",
                    close: function(event, ui) {
                        $(this).empty();
                    }
                });
                
                if(accion=='insertar'){
                	mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento',row['idAlmacenamiento.idAlmacenamiento'],accion);
                	$('#botonEditarCompartimiento input').attr('style', 'display:none');
                }else if(accion=='modificar'){
                	// Listar Productos
                	mantenimientoCompartimiento.procesarGridProductoCompartimientoTemp('ProductoAsociado',accion,row.idItem );
                	$('#xbotonGuardarCompartimiento input').attr('style', 'display:none');
                	if($('#idUMCompartimientoHabilita').val()=='1'){
                		$('#idUMCompartimiento').attr('disabled', true);
                	}
                	
                    let mesFabricacionNum = meses[mesFabricacion]; 
                	let mesLimiteNum = 1;  
                	 $("#idProximaPruebaHermeticidadCompartimiento").attr('disabled', false);
                	 
                	if ((anioHermeticidad === 2022 && mesFabricacionNum > mesLimiteNum)) {
                	    $("#idProximaPruebaHermeticidadCompartimiento").attr('disabled', true);
                        
                	}
                }
                
            },
            error:errorAjax
        });
	},
	validarMigrarCompartimiento: function (rowid,tipoMenu){
		confirmer.open(constant.preguntaConfirmacion.migrar,"mantenimientoCompartimiento.procesarMigrarCompartimiento('"+rowid+"','"+tipoMenu+"','"+false+"')");
	},
	procesarMigrarCompartimiento: function (rowid, tipoMenu,eliminarProducto){
		var row;
		var idAlmacenamiento;
		var capacidadAlmacenamiento;
		
		if(tipoMenu=='agregarCompartimiento'){
			row = $('#gridCompartimientoAlmacenamientoTemp').jqGrid('getRowData', rowid);
			idAlmacenamiento=$('#idAlmacenamiento').val();
			capacidadAlmacenamiento=$('#idCapacidadAlmacenamiento').val();

        }else if(tipoMenu=='editarTanque'){
        	row = $('#gridCompartimientoAlmacenamiento').jqGrid('getRowData', rowid);
        	idAlmacenamiento=$('#idAlmacenamiento').val();
        	capacidadAlmacenamiento=$('#idCapacidadTotalAlmacenamiento').val();
        }
		
	    $.ajax({
	        url:baseURL + "pages/almacenamiento/guardarCompartimientoTemp",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data:{
	        	accion								: 'insertar',
	        	idCompartimiento					: row.idCompartimiento,
            	'idAlmacenamiento.idAlmacenamiento'	: idAlmacenamiento,
            	capacidad							: row.capacidad,
            	eliminarProducto					: eliminarProducto,
            	numero								: row.numero,
            	idProductoXCompartimiento			: $('#idProductoXCompartimiento').val(),

	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                
	               // mantenimientoAlmacenamiento.procesarGridAlmacenamientoTemp('AlmacenamientoTemp');
	                mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
	                mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento',idAlmacenamiento,'editar');
                    mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamiento('CompartimientoAlmacenamiento',idAlmacenamiento,'editar');
	               // mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamientoTemp2('CompartimientoAlmacenamientoTemp',idAlmacenamiento,'editar',1);
	                console.log(tipoMenu);
	                if(tipoMenu=='agregarCompartimiento'){
	                	
	                	mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamientoTemp2('CompartimientoAlmacenamientoTemp',idAlmacenamiento,'editar',1);
		                mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento',idAlmacenamiento,'editar');

		            	$('#idCapacidadAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
	                }else if(tipoMenu=='editarTanque'){
	                    mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamiento('CompartimientoAlmacenamiento',row.idAlmacenamiento,accion);
	                	mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamientoTemp2('CompartimientoAlmacenamientoTemp',idAlmacenamiento,'editar',1);

		            	$('#idCapacidadTotalAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
	                }
	            }else if(data.resultado=="RESTRICT"){
	            	confirmer.open(data.mensaje,"mantenimientoCompartimiento.procesarEliminarCompartimiento('"+rowid+"','"+tipoMenu+"','"+true+"')");
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	validarEliminarCompartimientoTemp: function (rowid,tipoMenu){
		confirmer.open(constant.preguntaConfirmacion.remove,"mantenimientoCompartimiento.procesarEliminarCompartimientoTemp('"+rowid+"','"+tipoMenu+"','"+false+"')");
	},
	procesarEliminarCompartimientoTemp: function (rowid, tipoMenu,eliminarProducto){
		var row;
		var idAlmacenamiento;
		var capacidadAlmacenamiento;
		var idAlmacenamiento;
		var idAlmacenamiento2;
		if(tipoMenu=='agregarCompartimiento'){
			row = $('#gridCompartimientoAlmacenamientoTemp').jqGrid('getRowData', rowid);
			
			idAlmacenamiento=$('#idAlmacenamientoCompartimiento').val();
			capacidadAlmacenamiento=$('#idCapacidadAlmacenamiento').val();
        }else if(tipoMenu=='editarTanque'){
        	row = $('#gridCompartimientoAlmacenamientoTemp').jqGrid('getRowData', rowid);
        	idAlmacenamiento=$('#idItem').val();
			idAlmacenamiento2=row['idAlmacenamiento.idAlmacenamiento']

        	capacidadAlmacenamiento=$('#idCapacidadTotalAlmacenamiento').val();
        }
    	console.log(tipoMenu);
    	console.log(idAlmacenamiento);
    	console.log();
    	console.log(row);
		
	    $.ajax({
	        url:baseURL + "pages/almacenamiento/eliminarCompartimientoTemp",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data:{
	        	capacidadAlmacenamiento				: capacidadAlmacenamiento,
	        	idCompartimiento					: row.idCompartimiento,
	        	idItem								: row.idItem,
            	'idAlmacenamiento.idAlmacenamiento'	: idAlmacenamiento,
            	capacidad							: row.capacidad,
            	eliminarProducto					: eliminarProducto
	        },
	        beforeSend:muestraLoading,
	        success: function(data) {
	            ocultaLoading();
	            if (data.resultado == "SUCCESS") {
	                

	                mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
	                mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento', idAlmacenamiento2, 'editar');
                    mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamientoTemp2('CompartimientoAlmacenamientoTemp', idAlmacenamiento2, 'editar',1);

	                if (tipoMenu == 'agregarCompartimiento') {
	                	console.log(idAlmacenamiento);
	                    mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamientoTemp2('CompartimientoAlmacenamientoTemp', idAlmacenamiento2, 'editar',1);
		                mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento',idAlmacenamiento2, 'editar');

		            	$('#idCapacidadAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
	                } else if (tipoMenu == 'editarTanque') {
	                	console.log(idAlmacenamiento2);
	                    mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamiento('CompartimientoAlmacenamiento', idAlmacenamiento2, 'editar');
		                mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento', idAlmacenamiento2, 'editar');
	                    $('#idCapacidadTotalAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);

	                }
	            } else if (data.resultado == "RESTRICT") {
	                confirmer.open(data.mensaje, "mantenimientoCompartimiento.procesarEliminarCompartimientoTemp('" + row.idItem + "','" + tipoMenu + "','" + true + "')");
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	validarEliminarCompartimiento: function (rowid,tipoMenu){
		confirmer.open(constant.preguntaConfirmacion.remove,"mantenimientoCompartimiento.procesarEliminarCompartimiento('"+rowid+"','"+tipoMenu+"','"+false+"')");
	},
	procesarEliminarCompartimiento: function (rowid, tipoMenu,eliminarProducto){
		var row;
		var idAlmacenamiento;
		var capacidadAlmacenamiento;
		
		if(tipoMenu=='agregarCompartimiento'){
			row = $('#gridCompartimiento').jqGrid('getRowData', rowid);
			idAlmacenamiento=$('#idAlmacenamientoCompartimiento').val();
			capacidadAlmacenamiento=$('#idCapacidadAlmacenamiento').val();
        }else if(tipoMenu=='editarTanque'){
        	row = $('#gridCompartimientoAlmacenamiento').jqGrid('getRowData', rowid);
        	idAlmacenamiento=$('#idAlmacenamiento').val();
        	capacidadAlmacenamiento=$('#idCapacidadTotalAlmacenamiento').val();
        }
		
	    $.ajax({
	        url:baseURL + "pages/almacenamiento/eliminarCompartimiento",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data:{
	        	capacidadAlmacenamiento				: capacidadAlmacenamiento,
	        	idCompartimiento					: row.idCompartimiento,
            	'idAlmacenamiento.idAlmacenamiento'	: idAlmacenamiento,
            	capacidad							: row.capacidad,
            	eliminarProducto					: eliminarProducto
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                
	                mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
	                console.log(tipoMenu);

	                if(tipoMenu=='agregarCompartimiento'){
		                mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento',idAlmacenamiento,'editar');
		            	$('#idCapacidadAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
	                }else if(tipoMenu=='editarTanque'){
	                	mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamiento('CompartimientoAlmacenamiento',idAlmacenamiento,'editar');
		            	$('#idCapacidadTotalAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
	                }
	            }else if(data.resultado=="RESTRICT"){
	            	confirmer.open(data.mensaje,"mantenimientoCompartimiento.procesarEliminarCompartimiento('"+rowid+"','"+tipoMenu+"','"+true+"')");
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	procesarGridProductoCompartimiento : function(nombreGrid,accion){
		var nombres = ['idProductoXCompartimiento','IdProducto','idCompartimiento','Compartimiento N°','Estado de Compartimiento','Producto N°','Código', 'Nombre Corto', 'Nombre Largo'];
		var columnas = [
			{name : "idProductoXCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "producto.idProducto",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "compartimiento.idCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "numeroCompartimiento",width : 100,sortable : false,hidden: false,align : "center"},
            {name: 'idTipoEstado', width: 180, align: 'center', editable: false, edittype: 'select', // REQF-002 - BITMINDS
                editoptions: {
                    value: function() { return buildSelect(); }
                },
                formatter: function (cellvalue, options, rowObject, action) {
                    var options= '<select id="idTipoEstado" name="idTipoEstado">';
                    $.ajax({
                        url:baseURL + "pages/almacenamiento/getTipoEstadoProductoLst",
                        type:'POST',
                        async:false,
                        data:{},
                        success:function(datos){
                            for(i=0;i<datos['tipoEstadoProductoLst'].length;i++){
                                if (cellvalue == datos['tipoEstadoProductoLst'][i].idMaestroColumna) {
                                    options=options+'<option value='+ datos['tipoEstadoProductoLst'][i].idMaestroColumna +' selected="selected">' + datos['tipoEstadoProductoLst'][i]['descripcion'].toString() + '</option>';
                                }else{
                                    options=options+'<option value='+ datos['tipoEstadoProductoLst'][i].idMaestroColumna +'>' + datos['tipoEstadoProductoLst'][i]['descripcion'].toString() + '</option>';
                                }
                            }
                            options=options+'</select>';
                        },
                        error:errorAjax
                    })
                    return options;
                }
            },
			{name : "numeroProducto",width : 70,sortable : false,hidden: false,align : "center"},
			{name : "producto.codigo",width : 70,sortable : false,hidden: false,align : "center"},
			{name : "producto.nombreCorto",width : 150,sortable : false,hidden: false,align : "center"},
			{name : "producto.nombreLargo", width : 150,sortable : false,hidden: false,align : "center"},
		];
		var url = "/siguoweb/pages/almacenamiento/findProductos";
		
		$('#gridContenedor'+nombreGrid).html("");
		var grid = $("<table>",{
			"id" : "grid" + nombreGrid
		});
		var pager = $("div",{
			"id" : "paginacion" + nombreGrid
		});
		$('#gridContenedor' + nombreGrid).append(grid).append(pager);

		grid.jqGrid({
			url : url,
			datatype: "json",
            postData: {
            	idCompartimiento: $('#idCompartimiento').val(),
            	numeroCompartimiento: $('#numeroCompartimiento').val()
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
            caption: "Producto", // REQF-002 - BITMINDS
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idProductoXCompartimiento"
            },
            
            onRightClickRow: function(rowid, iRow, iCol, e) {
            	if(accion!='consultar'){
	                $('#linkEliminarProductoAsociado').attr('onClick', 'mantenimientoProducto.validarEliminarProductoXCompartimiento("' + rowid +'","editarCompartimiento")');
	                
	                if($('#divEnlaceTagEliminarProductoAsociado input').html()!=null){
	                    $('#contextMenuProductoAsociado li a[value="EL-PRODUCTO"]').html($('#divEnlaceTagEliminarProductoAsociado').html());
	                } else {
	                    $('#contextMenuProductoAsociado li a[value="EL-PRODUCTO"]').remove();
	                }
            	}
            },
            
            loadComplete: function(data){
            	if(accion!='consultar'){
	            	$('#contextMenuProductoAsociado').parent().css('opacity',1);
	            	$('#contextMenuProductoAsociado').parent().remove();
	            	if($('#tipo').val()!='CO'){
		                $('#divContextMenuProductoAsociado').html("<ul id='contextMenuProductoAsociado'>"
		            			+"<li> <a value='EL-PRODUCTO'></a></li>"
		                    + "</ul>");
	            	}
	                $('#contextMenuProductoAsociado').puicontextmenu({
	                    target: $('#gridProductoAsociado')
	                });
	                
	                $('#idExistenteMC').val(data.idExistente);
	            	$('#idProductoExistenteMC').val(data.idProductoExistente);
	            	cargarComboComponenteAlmacenamiento(data.idProductoExistente);
	            	// REQF-002 - BITMINDS - Inicio
	            	if (data.filas[0] !== undefined) {
                        $('#idProductoXCompartimiento').val(data.filas[0].idProductoXCompartimiento);
					}
                    // REQF-002 - BITMINDS - Fin
            	}
            }
            			
		});
	},
	procesarEliminarCompartimiento: function (rowid, tipoMenu,eliminarProducto){
		var row;
		var idAlmacenamiento;
		var capacidadAlmacenamiento;
        console.log(tipoMenu);
		
		if(tipoMenu=='agregarCompartimiento'){
			row = $('#gridCompartimiento').jqGrid('getRowData', rowid);
			idAlmacenamiento=$('#idAlmacenamientoCompartimiento').val();
			capacidadAlmacenamiento=$('#idCapacidadAlmacenamiento').val();
        }else if(tipoMenu=='editarTanque'){
        	row = $('#gridCompartimientoAlmacenamiento').jqGrid('getRowData', rowid);
        	idAlmacenamiento=$('#idAlmacenamiento').val();
        	capacidadAlmacenamiento=$('#idCapacidadTotalAlmacenamiento').val();
        }
		
	    $.ajax({
	        url:baseURL + "pages/almacenamiento/eliminarCompartimiento",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data:{
	        	capacidadAlmacenamiento				: capacidadAlmacenamiento,
	        	idCompartimiento					: row.idCompartimiento,
            	'idAlmacenamiento.idAlmacenamiento'	: idAlmacenamiento,
            	capacidad							: row.capacidad,
            	eliminarProducto					: eliminarProducto
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                
	                mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
	                if(tipoMenu=='agregarCompartimiento'){
		                mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento',idAlmacenamiento,'editar');
		            	$('#idCapacidadAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
	                }else if(tipoMenu=='editarTanque'){
	                	mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamiento('CompartimientoAlmacenamiento',idAlmacenamiento,'editar');
		            	$('#idCapacidadTotalAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
	                }
	            }else if(data.resultado=="RESTRICT"){
	            	confirmer.open(data.mensaje,"mantenimientoCompartimiento.procesarEliminarCompartimiento('"+rowid+"','"+tipoMenu+"','"+true+"')");
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	procesarGridProductoCompartimientoTemp : function(nombreGrid,accion,idItem){
		var nombres = ['idProductoXCompartimiento','IdProducto','idCompartimiento','Compartimiento N°','Estado de Compartimiento','Producto N°','Código', 'Nombre Corto', 'Nombre Largo'];
		var columnas = [
			{name : "idProductoXCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "producto.idProducto",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "compartimiento.idCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
			{name : "numeroCompartimiento",width : 100,sortable : false,hidden: false,align : "center"},
            {name: 'idTipoEstado', width: 180, align: 'center', editable: false, edittype: 'select', // REQF-002 - BITMINDS
                editoptions: {
                    value: function() { return buildSelect(); }
                },
                formatter: function (cellvalue, options, rowObject, action) {
                    var options= '<select id="idTipoEstado" name="idTipoEstado">';
                    $.ajax({
                        url:baseURL + "pages/almacenamiento/getTipoEstadoProductoLst",
                        type:'POST',
                        async:false,
                        data:{},
                        success:function(datos){
                            for(i=0;i<datos['tipoEstadoProductoLst'].length;i++){
                                if (cellvalue == datos['tipoEstadoProductoLst'][i].idMaestroColumna) {
                                    options=options+'<option value='+ datos['tipoEstadoProductoLst'][i].idMaestroColumna +' selected="selected">' + datos['tipoEstadoProductoLst'][i]['descripcion'].toString() + '</option>';
                                }else{
                                    options=options+'<option value='+ datos['tipoEstadoProductoLst'][i].idMaestroColumna +'>' + datos['tipoEstadoProductoLst'][i]['descripcion'].toString() + '</option>';
                                }
                            }
                            options=options+'</select>';
                        },
                        error:errorAjax
                    })
                    return options;
                }
            },
			{name : "numeroProducto",width : 70,sortable : false,hidden: false,align : "center"},
			{name : "producto.codigo",width : 70,sortable : false,hidden: false,align : "center"},
			{name : "producto.nombreCorto",width : 150,sortable : false,hidden: false,align : "center"},
			{name : "producto.nombreLargo", width : 150,sortable : false,hidden: false,align : "center"},
		];
		var url = "/siguoweb/pages/almacenamiento/findProductosTemp";
		
		$('#gridContenedor'+nombreGrid).html("");
		var grid = $("<table>",{
			"id" : "grid" + nombreGrid
		});
		var pager = $("div",{
			"id" : "paginacion" + nombreGrid
		});
		$('#gridContenedor' + nombreGrid).append(grid).append(pager);

		grid.jqGrid({
			url : url,
			datatype: "json",
            postData: {
            	idItem: idItem,
            	numeroCompartimiento: $('#numeroCompartimiento').val()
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
            caption: "Producto", // REQF-002 - BITMINDS
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idProductoXCompartimiento"
            },
            
//            onRightClickRow: function(rowid, iRow, iCol, e) {
//            	if(accion!='consultar'){
//	                $('#linkEliminarProductoAsociado').attr('onClick', 'mantenimientoProducto.validarEliminarProductoXCompartimiento("' + rowid +'","editarCompartimiento")');
//	                
//	                if($('#divEnlaceTagEliminarProductoAsociado input').html()!=null){
//	                    $('#contextMenuProductoAsociado li a[value="EL-PRODUCTO"]').html($('#divEnlaceTagEliminarProductoAsociado').html());
//	                } else {
//	                    $('#contextMenuProductoAsociado li a[value="EL-PRODUCTO"]').remove();
//	                }
//            	}
//            },
            
            loadComplete: function(data){
            	if(accion!='consultar'){
	            	$('#contextMenuProductoAsociado').parent().css('opacity',1);
	            	$('#contextMenuProductoAsociado').parent().remove();
	            	if($('#tipo').val()!='CO'){
		                $('#divContextMenuProductoAsociado').html("<ul id='contextMenuProductoAsociado'>"
		            			+"<li> <a value='EL-PRODUCTO'></a></li>"
		                    + "</ul>");
	            	}
	                $('#contextMenuProductoAsociado').puicontextmenu({
	                    target: $('#gridProductoAsociado')
	                });
	                
	                $('#idExistenteMC').val(data.idExistente);
	            	$('#idProductoExistenteMC').val(data.idProductoExistente);
	            	cargarComboComponenteAlmacenamientoTemp(data.idProductoExistente, data.filas[0].compartimiento.idItem);
	            	// REQF-002 - BITMINDS - Inicio
	            	if (data.filas[0] !== undefined) {
                        $('#idProductoXCompartimiento').val(data.filas[0].idProductoXCompartimiento);
					}
                    // REQF-002 - BITMINDS - Fin
            	}
            }
            			
		});
	}
};

//Compartimiento
var mantenimientoProducto ={
	procesarGridProducto : function(nombreGrid, accion){
		var nombres = ['idProductoXCompartimiento','IdProducto','idCompartimiento','Producto N°','Código', 'Nombre Corto', 'Nombre Largo','Estado'];
		var columnas = [{name : "idProductoXCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "producto.idProducto",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "compartimiento.idCompartimiento",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "numeroProducto",width : 70,sortable : false,hidden: false,align : "center"},
		                {name : "producto.codigo",width : 70,sortable : false,hidden: false,align : "center"},
		                {name : "producto.nombreCorto",width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "producto.nombreLargo", width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "estadoVigencia", width : 50,sortable : false,hidden: false,align : "center"}
		                ];
		var url = "/siguoweb/pages/almacenamiento/findProductos";
		
		$('#gridContenedor'+nombreGrid).html("");
		var grid = $("<table>",{
			"id" : "grid" + nombreGrid
		});
		var pager = $("div",{
			"id" : "paginacion" + nombreGrid
		});
		$('#gridContenedor' + nombreGrid).append(grid).append(pager);
	
		grid.jqGrid({
			url : url,
			datatype: "json",
            postData: {  
            	idCompartimiento: $('#idCompartimientoProducto').val()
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
            caption: "Listado de Productos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idProductoXCompartimiento"
            },
            onSelectRow: function(rowid, status) {
	            grid.resetSelection();
	        },
            onRightClickRow: function(rowid, iRow, iCol, e) {
            	if(accion!='consultar'){
	                $('#linkEliminarProductoCompartimiento').attr('onClick', 'mantenimientoProducto.validarEliminarProductoXCompartimiento("' + rowid +'","agregarProducto")');
	                                
	                if($('#divEnlaceTagEliminarProductoCompartimiento input').html()!=null){
	                    $('#contextMenuProductoCompartimiento li a[value="EL-PRODUCTO"]').html($('#divEnlaceTagEliminarProductoCompartimiento').html());
	                } else {
	                    $('#contextMenuProductoCompartimiento li a[value="EL-PRODUCTO"]').remove();
	                }
            	}
            },
            loadComplete: function(data){
            	if(accion!='consultar'){
	            	$('#contextMenuProductoCompartimiento').parent().css('opacity',1);
	            	$('#contextMenuProductoCompartimiento').parent().remove();
	            	if($('#tipo').val()!='CO'){	
		                $('#divContextMenuProductoCompartimiento').html("<ul id='contextMenuProductoCompartimiento'>"
		            			+"<li> <a value='EL-PRODUCTO'></a></li>"
		                    + "</ul>");
	            	}
	                $('#contextMenuProductoCompartimiento').puicontextmenu({
	                    target: $('#gridProductoCompartimiento')
	                });
	                
	                $('#idExistente').val(data.idExistente);
	            	$('#idProductoExistente').val(data.idProductoExistente);
            	}
            },
			
		});
		
	},
	procesarGridProductoBusqueda : function(nombreGrid){
		var nombres = ['IdProducto','Código', 'Nombre Corto', 'Nombre Largo'];
		var columnas = [{name : "idProducto",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "codigo",width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "nombreCorto",width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "nombreLargo", width : 150,sortable : false,hidden: false,align : "center"},
		                ];
		var url = "/siguoweb/pages/almacenamiento/buscarProductoBusqueda";
		$("#gridContenedor"+nombreGrid).html("");
		var grid = $("<table>",{
			"id" : "grid" + nombreGrid
		});
		var pager = $("<div>",{
			"id" : "paginacion" + nombreGrid
		});
		$("#gridContenedor" + nombreGrid).append(grid).append(pager);

		grid.jqGrid({
			url : url,
			datatype: "json",
            postData: {  
            	idUnidadSupervisada: $('#IdUnidadSupervisada').val(),
            	 nombreLargo : $('#idNombreLargoBusqueda').val(),
            	 nombreCorto : $('#idNombreCortoBusqueda').val()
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
            caption: "Búsqueda de Productos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idProducto"
            },
            onSelectRow: function(rowid, status) {
            	$('#idProductoSeleccionado').val(rowid);
            	$('#idProductoSeleccionadoMC').val(rowid);
            	
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                
            },
            loadComplete: function(data){
            	
            }
			
		});
		
	},
	procesarGridProductoBusquedaMC : function(nombreGrid){
		var nombres = ['IdProducto','Código', 'Nombre Corto', 'Nombre Largo'];
		var columnas = [{name : "idProducto",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "codigo",width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "nombreCorto",width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "nombreLargo", width : 150,sortable : false,hidden: false,align : "center"},
		                ];
		var url = "/siguoweb/pages/almacenamiento/buscarProductoBusqueda";
		$("#gridContenedor"+nombreGrid).html("");
		var grid = $("<table>",{
			"id" : "grid" + nombreGrid
		});
		var pager = $("<div>",{
			"id" : "paginacion" + nombreGrid
		});
		$("#gridContenedor" + nombreGrid).append(grid).append(pager);

		grid.jqGrid({
			url : url,
			datatype: "json",
            postData: {
            	 nombreLargo : $('#idNombreLargoBusquedaMC').val(),
            	 nombreCorto : $('#idNombreCortoBusquedaMC').val(),
	             idUnidadSupervisada : $("#IdUnidadSupervisada").val()            	 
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
            caption: "Búsqueda de Productos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idProducto"
            },
            onSelectRow: function(rowid, status) {
            	$('#idProductoSeleccionadoMC').val(rowid);
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                
            },
            loadComplete: function(data){
            	
            }
			
		});
		
	},
	abrirMantenimientoProducto: function(accion, rowid, idGrid){
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		var idAlmacenamiento;
		var capacidadCompartimiento;
		var capacidadTotal;
		switch (accion){
	        case 'insertar' :
	            title="Agregar Producto";break;
	        case 'modificar' :
	            title="Editar Compartimiento";break;
	            
	        default :
	            title="";break;
		}
		
        $.ajax({
            url:baseURL + "pages/almacenamiento/abrirMantenimientoProducto",
            type:'POST',
            async:false,
            data:{
            	accion									: accion,
            	idCompartimiento						: row.idCompartimiento,
            	'idAlmacenamiento.idAlmacenamiento'		: row['idAlmacenamiento.idAlmacenamiento'],
            	'idAlmacenamiento.numero'				: $('#idNumeroTanqueCompartimiento').val(),
            	'idAlmacenamiento.capacidad'			: $('#idCapacidadAlmacenamiento').val(),
            	numero									: row.numero,
            	'idUnidMediCompartimiento.nombreCorto'	: row['idUnidMediCompartimiento.nombreCorto']
            },
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoProductoCompartimiento").html(data);
                $("#dialogMantenimientoProductoCompartimiento").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "auto",
                    position: ['center', 'top+80'],
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: title,
                    closeText: "Cerrar",
                    close: function(event, ui) {
                        $(this).empty();
                    }
                });
                
                if(accion=='insertar'){
                	mantenimientoProducto.procesarGridProducto('ProductoCompartimiento',accion);
                }
                
            },
            error:errorAjax
        });
	},
	validarEliminarProductoXCompartimiento: function (rowid,tipoMenu){
		confirmer.open(constant.preguntaConfirmacion.remove,"mantenimientoProducto.procesarEliminarProductoXCompartimiento('"+rowid+"','"+tipoMenu+"')");
	},
	procesarEliminarProductoXCompartimiento: function (rowid, tipoMenu){
		var row;
		var idCompartimiento;
		
		if(tipoMenu=='agregarProducto'){
			row = $('#gridProductoCompartimiento').jqGrid('getRowData', rowid);
        }else if(tipoMenu=='editarCompartimiento'){
        	row = $('#gridProductoAsociado').jqGrid('getRowData', rowid);
        }
		
	    $.ajax({
	        url:baseURL + "pages/almacenamiento/eliminarProductoXCompartimiento",
	        type:'post',
	        async:false,
	        data:{
	        	idProductoXCompartimiento	: row.idProductoXCompartimiento,
	        	//idCompartimiento			: row.idCompartimiento,
	        	idCompartimiento			: row['compartimiento.idCompartimiento'],
	        	//idProducto					: row.idProducto
	        	idProducto					: row['producto.idProducto']
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                
	                if(tipoMenu=='agregarProducto'){
		                mantenimientoProducto.procesarGridProducto('ProductoCompartimiento','editar');
		            	$('#idExistente').val('');
	                }else if(tipoMenu=='editarCompartimiento'){
	                	mantenimientoCompartimiento.procesarGridProductoCompartimiento('ProductoAsociado','editar');
		            	$('#idExistenteMC').val('');
	                }
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	}
};

$(function(){
	$('#btnNuevoAlmacenamiento').click(function() {
		mantenimientoAlmacenamiento.abrirMantenimientoAlmacenamiento('insertar',"",'gridAlmacenamiento');
		});
		
	confirmer.start();
	boton.closeDialog();
	mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
	mantenimientoAlmacenamiento.procesarGridAlmacenamientoTemp('AlmacenamientoTemp');
	
	// Fecha
	$("#idFechaInstalacionAlmacenamiento").mask("99/99/9999",{placeholder:"dd/mm/yyyy"});

});

jQuery.extend($.fn.fmatter, {
	descripcionConfirmacionSistema: function(cellvalue, options, rowdata) {
        var retorno="";
        if(rowdata.sistemaRecVapores=='1'){
        	retorno='SI';
        }else if(rowdata.sistemaRecVapores=='0'){
        	retorno='NO';
        }
	return retorno;
    }
});
jQuery.extend($.fn.fmatter, {
	descripcionConfirmacionExclusivo: function(cellvalue, options, rowdata) {
        var retorno="";
        if( rowdata.exclusivo=='1'){
        	retorno='SI';
        }else if( rowdata.exclusivo=='0'){
        	retorno='NO';
        }
        return retorno;
    }
});
jQuery.extend($.fn.fmatter, {
	descripcionCapacidadCompartimiento: function(cellvalue, options, rowdata) {
		var retorno="";
		var total=(rowdata.capacidad + " "+rowdata.idUnidMediCompartimiento.nombreCorto);
		
		var valorGrilla = (total).split(' ');
        var numero=(valorGrilla[0]).split(".");
        if(rowdata.capacidadAlmacenamientoGrilla=='0'){
        	retorno=rowdata.capacidadAlmacenamientoGrilla;
        }else{
        	if(numero[1]==undefined){
            	retorno=valorGrilla[0]+".00 "+valorGrilla[1];
            }else if(numero[1].length==1){
            	retorno=valorGrilla[0]+"0 "+valorGrilla[1];
            }else{
            	retorno=total;
            }
        }
		
        return retorno;
    }
});

jQuery.extend($.fn.fmatter, {
	dosDecimales: function(cellvalue, options, rowdata) {
        var retorno="";
        var valorGrilla = (rowdata.capacidadAlmacenamientoGrilla).split(' ');
        var numero=(valorGrilla[0]).split(".");
        if(rowdata.capacidadAlmacenamientoGrilla=='0'){
        	retorno=rowdata.capacidadAlmacenamientoGrilla;
        }else{
        	if(numero[1]==undefined){
            	retorno=valorGrilla[0]+".00 "+valorGrilla[1];
            }else if(numero[1].length==1){
            	retorno=valorGrilla[0]+"0 "+valorGrilla[1];
            }else{
            	retorno=rowdata.capacidadAlmacenamientoGrilla;
            }
        }
        
        return retorno;
    }
});


function cargarComboComponenteAlmacenamiento(idProducto){
    //para limpiar el combo de compartimientos
	var options = optionVacia('--SELECCIONE--');
	$('#idCompartimientoSifonHacia').html(options);
	var idUnidadSupervisada = $('#IdUnidadSupervisada').val();
	var idCompartimiento = $('#idCompartimiento').val();
	//para llenar el combo de compartimientos
	if (idProducto != undefined && idProducto != 'undefined' && idProducto != null && idProducto != ""){
		if(idUnidadSupervisada != null && idUnidadSupervisada != '' && idProducto != null && idProducto != ''){
			procesarComponenteAlmacenamientoSifon(idProducto);
		}
	}
}

function cargarComboComponenteAlmacenamientoTemp(idProducto, idItem){
    //para limpiar el combo de compartimientos
	var options = optionVacia('--SELECCIONE--');
	$('#idCompartimientoSifonHacia').html(options);
	var idUnidadSupervisada = $('#IdUnidadSupervisada').val();
	var idCompartimiento = $('#idCompartimiento').val();
	//para llenar el combo de compartimientos
	if (idProducto != undefined && idProducto != 'undefined' && idProducto != null && idProducto != ""){
		if(idUnidadSupervisada != null && idUnidadSupervisada != '' && idProducto != null && idProducto != ''){
			procesarComponenteAlmacenamientoSifonTemp(idProducto,idItem);
		}
	}
}

function procesarComponenteAlmacenamientoSifonTemp(idProducto, idItem){
	var idUnidadSupervisada = $('#IdUnidadSupervisada').val();
	var idCompartimiento = $('#idCompartimiento').val();
	//para llenar el combo de compartimientos
	if (idProducto != undefined && idProducto != 'undefined' && idProducto != null && idProducto != ""){
		$.ajax({
	        url:baseURL + "pages/almacenamiento/procesarCompartimientosUnidadSupervisadaProductoTemp",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data:{
	        	idUnidadSupervisada : idUnidadSupervisada,
	        	idCompartimiento : idItem,
	        	idProducto : idProducto,
	        	soloActivos : true
            },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	            	cargarSelect(data);
	            }else{
	                
	            }
	        },
	        error:errorAjax
	    });
	}
}

function procesarComponenteAlmacenamientoSifon(idProducto){
	var idUnidadSupervisada = $('#IdUnidadSupervisada').val();
	var idCompartimiento = $('#idCompartimiento').val();
	//para llenar el combo de compartimientos
	if (idProducto != undefined && idProducto != 'undefined' && idProducto != null && idProducto != ""){
		$.ajax({
	        url:baseURL + "pages/almacenamiento/procesarCompartimientosUnidadSupervisadaProducto",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data:{
	        	idUnidadSupervisada : idUnidadSupervisada,
	        	idCompartimiento : idCompartimiento,
	        	idProducto : idProducto,
	        	soloActivos : true
            },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	            	cargarSelect(data);
	            }else{
	                
	            }
	        },
	        error:errorAjax
	    });
	}
}

function cargarSelect(data){
	var valueSelected = data.compartimiento.idCompartimientoSifonHacia;
	var dato = null;
	var options = '';
	options = optionVacia('--SELECCIONE--');
	var lista = data.lista;
	if(lista != null && lista.length && lista.length > 0){
		arrayData = new Array();
        for(var i=0; i<lista.length; i++){
        	dato = { label: null, value: null, valueCode: null };
        	dato.label = lista[i].label;
        	dato.value = lista[i].value;
        	dato.valueCode = nvl(lista[i].valueCode,'');
        	arrayData[i] = dato;
        	if(valueSelected != null && valueSelected != undefined && valueSelected != 'null' && valueSelected != ''){
        		if(lista[i].value == valueSelected){
                	options += '<option value="'+lista[i].value+'" codigo="'+nvl(lista[i].valueCode,'')+'" selected>'+lista[i].label+"</option>";
                }else{
                	options += '<option value="'+lista[i].value+'" codigo="'+nvl(lista[i].valueCode,'')+'">'+lista[i].label+"</option>";
                }
        	}else{
        		options += '<option value="'+lista[i].value+'" codigo="'+nvl(lista[i].valueCode,'')+'">'+lista[i].label+"</option>";
        	}
        }
	}
	$('#idCompartimientoSifonHacia').html(options);
}

function nvl(value1, value2){
	if(value1 == null || value1 == undefined || value1 == 'null'){
		return value2;
	}else{
		return value1;
	}
}

function optionVacia(defaultText){
	return '<option selected value="">' + defaultText + '</option>';
}

function consultarCodigo(codigoMaestro) {
    var data = {
        codigo: codigoMaestro
    };
    $.ajax({
        url: baseURL + "pages/almacenamiento/findMaestroByCodigo",
        type: 'post',
        async: false,
        data: data,
        success:function(data){
             resultado = (data['lstMaestro'][0].descripcion);
        },
        error:errorAjax
    })
}

function formatDateToDDMMYYYY(date) {
    let day = date.getDate();        // Obtener el día
    let month = date.getMonth() + 1; // Obtener el mes (los meses comienzan desde 0)
    let year = date.getFullYear();   // Obtener el año

    // Asegurar que el día y el mes tengan 2 dígitos
    day = (day < 10) ? '0' + day : day;
    month = (month < 10) ? '0' + month : month;

    return day + '/' + month + '/' + year;
}
