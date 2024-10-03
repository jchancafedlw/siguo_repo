var mainTanqueGlpPlantaEnv = {
    gridTanqueGlpPlantaEnv: function(gridId) {
        $("link[href*='bootstrap.min.css']").remove();

        var nombres = ['', '', '', '', '', '', 'N&deg; INSPECCIÓN ', 'RAZON SOCIAL', 'TANQUE GLP', 'TIPO DE INSPECCIÓN', 'ESTADO', 'FECHA' + '\n' + 'DE LA'+ '\n' +'INSPECCI&Oacute;N',/*'FECHA' + '\n' + 'DE '+ '\n' + 'SIGUIENTE'+ '\n' +'INSPECCI&Oacute;N',*/ 'FECHA DE REGISTRO', ''];
    	var columnas = [

    		{ name: "idTanqueGLP", width: 30, sortable: false, hidden: true, align: "left" },
    		{ name: "idTipoPrueba", width: 30, sortable: false, hidden: true, align: "left" },
    		{ name: "idUnidadSupervisadaGLP", width: 30, sortable: false, hidden: true, align: "left" },
    		{ name: "idResultadoPruebaReprueba", width: 30, sortable: false, hidden: true, align: "left" },
    		{ name: "idSolicitudPruebaReprueba", width: 30, sortable: false, hidden: true, align: "left" },
    		{ name: "idEmpresaAcreditada", width: 30, sortable: false, hidden: true, align: "left" },
    		{ name: "nroSolicitudUnidadSupervisa", width: 200, sortable: false, hidden: false, align: "left" },
    		{ name: "empresaAcreditada", width: 150, sortable: false, hidden: true, align: "left" },
    		{ name: "numeroSerieGLP", width: 125, sortable: false, align: "left" },
    		{ name: "flagInspeccion", width: 285, sortable: false, align: "left", formatter: "fmtFlagInspeccion" },
    		{ name: "estado", width: 100, sortable: false, hidden: false, align: "left", formatter: "fmtEstadoSolicitud" },
    		{ name: "fechaInicio", width: 95, sortable: false, hidden: false, align: "left", formatter: "fmtFechaInicio" },
    		//{ name: "fechaFin", width: 105, sortable: false, hidden: false, align: "left", formatter: "fmtFechaF" },
    		{ name: "fechaCreacion", width: 95, sortable: false, hidden: false, align: "left", formatter: "fmtFechaC" },
    		{ name: "fechaSolicitud", width: 75, sortable: false, hidden: true, align: "left", formatter: "fmtFechaS" },
    		
    	];
        var url = "/siguoweb/pages/tanqueGlpPlantaEnv/buscarInspeccionTanquesGlpPlantaEnv";
        $("#gridContenedor"+gridId).html("");
        var grid = $("<table>", {
            "id": "grid"+gridId
        });
        var pager = $("<div>", {
            "id": "paginacion"+gridId
        });
        $("#gridContenedor"+gridId).append(grid).append(pager);

        grid.jqGrid({
            url: url,
            datatype: "json",
            postData: {
            	idUnidadSupervisadaGLP: $('#IdUnidadSupervisada').val(),
            },
            hidegrid: false,
            rowNum: 10,
            mtype:'GET',
            pager: "#paginacion"+gridId,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: nombres,
            colModel: columnas,
            height: "auto",
            viewrecords: true,
            caption: "Listado de Inspecciones de Tanques de GLP",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "id" + gridId
            },
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkConsultarTanqueGlpPlantaEnv').attr('onClick', 'mainTanqueGlpPlantaEnv.abrirDialogMantenimientoTanqueGlpPlantaEnv("consultar","'+rowid +'","gridTanqueGlpPlantaEnv")');
                //$('#linkEditarTanqueGlpPlantaEnv').attr('onClick', 'mainTanqueGlpPlantaEnv.abrirDialogMantenimientoTanqueGlpPlantaEnv("modificar","'+rowid +'","gridTanqueGlpPlantaEnv")');
                //$('#linkEliminarTanqueGlpPlantaEnv').attr('onClick', 'mainTanqueGlpPlantaEnv.validarEliminarTanqueGlpPlantaEnv("' + rowid +'")');
                //$('#linkAccesorioTanqueGlpPlantaEnv').attr('onClick', 'mainTanqueGlpPlantaEnv.abrirDialogAccesorioTanqueGlpPlantaEnv("' + rowid +'")');
                
                $('#contextMenuTanqueGlpPlantaEnv li a[value="CO-ALMACENAMIENTO"]').html($('#divLinkTagConsultarTanqueGlpPlantaEnv').html());
               // $('#contextMenuTanqueGlpPlantaEnv li a[value="MO-ALMACENAMIENTO"]').html($('#divLinkTagEditarTanqueGlpPlantaEnv').html());
               // $('#contextMenuTanqueGlpPlantaEnv li a[value="EL-ALMACENAMIENTO"]').html($('#divLinkTagEliminarTanqueGlpPlantaEnv').html());
               // $('#contextMenuTanqueGlpPlantaEnv li a[value="CO-ACCESORIO"]').html($('#divLinkTagAccesorioTanqueGlpPlantaEnv').html());
            },
            loadComplete: function(data){
                $('#contextMenuTanqueGlpPlantaEnv').parent().css('opacity',1);
                $('#contextMenuTanqueGlpPlantaEnv').parent().remove();
                if($('#tipo').val()!='CO'){
                    $('#divContextMenuTanqueGlpPlantaEnv').html("<ul id='contextMenuTanqueGlpPlantaEnv'>"
                        +"<li> <a id='linkConsultarTanqueGlpPlantaEnv' value='CO-ALMACENAMIENTO'></a></li>"
                       // +"<li> <a id='linkEditarTanqueGlpPlantaEnv' value='MO-ALMACENAMIENTO'></a></li>"
                      // +"<li> <a id='linkEliminarTanqueGlpPlantaEnv' value='EL-ALMACENAMIENTO'></a></li>"
                      //  +"<li> <a id='linkAccesorioTanqueGlpPlantaEnv' value='CO-ACCESORIO'></a></li>"
                        + "</ul>");
                }else{
                    $('#divContextMenuTanqueGlpPlantaEnv').html("<ul id='contextMenuTanqueGlpPlantaEnv'>"
                        +"<li> <a id='linkConsultarTanqueGlpPlantaEnv' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }
                $('#contextMenuTanqueGlpPlantaEnv').puicontextmenu({
                    target: $('#gridTanqueGlpPlantaEnv')
                });
            }
        });
    },
    
    mesAnioColumnFormatter: function(cellvalue, options, rowObject){
    	return rowObject.mesFabricacion + ' - ' + rowObject.anioFabricacion;
    },
    
    
    abrirDialogMantenimientoTanqueGlpPlantaEnv: function(accion, rowId, gridId) {
    	
        

        var titleDialog;
        var row = $('#'+gridId).jqGrid("getRowData",rowId);
        
       // console.log(row)
        var data = {
            accion : accion,
            idResultadoPruebaReprueba : row.idResultadoPruebaReprueba,
            idSolicitudPruebaReprueba : row.idSolicitudPruebaReprueba,
            idUnidadSupervisadaGLP 	  :	row.idUnidadSupervisadaGLP,
        };        var sel = row.flagInspeccion;
 
       // switch (accion) {

                titleDialog = 'RESULTADO DE ' + sel;


        $.ajax({
            url:baseURL + "pages/tanqueGlpPlantaEnv/abrirInspeccionTanqueGlpPlantaEnv",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogInspTanqueGlpPlantaEnv").html(data);
                $('#dialogInspTanqueGlpPlantaEnv').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "950px",
                    modal: true,

                    dialogClass: 'dialogModal',
                    title: titleDialog,
                    close: function(event, ui) {
                        $("link[href*='bootstrap.min.css']").remove();
                    }
                });
                
                $form = $('#formInspTanqueGlpPlantaEnv');
                
            },
            error:errorAjax
        });
    },
    
    validarEliminarTanqueGlpPlantaEnv: function (rowid){
        confirmer.open(constant.preguntaConfirmacion.remove,"mainTanqueGlpPlantaEnv.procesarEliminarTanqueGlpPlantaEnv('"+rowid+"')");
    },
    
    
    
    abrirDialogAccesorioTanqueGlpPlantaEnv: function(rowId){
    	var row = $('#gridTanqueGlpPlantaEnv').jqGrid("getRowData", rowId);
        //$("#contextMenuAccesorioTanqueGlpPlantaEnv").remove();
    	 
        $.ajax({
            url:baseURL + "pages/tanqueGlpPlantaEnv/abrirAccesorioTanqueGlpPlantaEnv",
            type:'GET',
            async:false,
            data: {
                idTanqueGlpPlantaEnv : row.idTanqueGlpPlantaEnv,
                idUnidadSupervisada: $('#IdUnidadSupervisada').val()
            },
            beforeSend: loading.open,
            success:function(data){
                loading.close();
                $("#dialogAccesorioTanqueGlpPlantaEnv").html(data);
                $('#dialogAccesorioTanqueGlpPlantaEnv').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "1200px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: 'Accesorios del Tanque de GLP de Plantas Envasadoras',
                    close: function(event, ui) {
                        $("link[href*='bootstrap.min.css']").remove();
                        //$("#contextMenuAccesorioTanqueGlpPlantaEnv").remove();
                        
                    }
                });

            },
            error:errorAjax
        });
    },
    
    procesarEliminarTanqueGlpPlantaEnv: function (rowid, eliminarCompartimiento){
        var row = $('#gridTanqueGlpPlantaEnv').jqGrid('getRowData', rowid);
        $.ajax({
            url:baseURL + "pages/tanqueGlpPlantaEnv/eliminarTanqueGlpPlantaEnv",
            type:'post',
            async:false,
            dataType:'json',
            data:{
                idTanqueGlpPlantaEnv: row.idTanqueGlpPlantaEnv,
            },
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    mainTanqueGlpPlantaEnv.gridTanqueGlpPlantaEnv('TanqueGlpPlantaEnv');
                }else {
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
}

$(function(){
    $('#btnNuevoTanqueGlpPlantaEnv').click(function(){
        mainTanqueGlpPlantaEnv.abrirDialogMantenimientoTanqueGlpPlantaEnv('insertar', '', 'gridTanqueGlpPlantaEnv');
    });
    mainTanqueGlpPlantaEnv.gridTanqueGlpPlantaEnv('TanqueGlpPlantaEnv');
});

jQuery.extend($.fn.fmatter, {
	fmtEstadoSolicitud: function(cellvalue, options, rowdata) {
		var sel = rowdata.estado;
		var tex = '';

		if (sel == "E") {
			tex = 'EN REGISTRO ';
			return tex + "<img src=\"" + baseURL + "/../images/info2.png\" class='InformeES' id='" + rowdata.idSolicitudPruebaReprueba + "%" + rowdata.estado + "'style=\"cursor: pointer; width: 16px;\" title=\"Informe de Estado\"/>";
		} else {
			if (sel == "F") {
				tex = 'FINALIZADO ';
				return tex + "<img src=\"" + baseURL + "/../images/info2.png\" class='InformeES' id='" + rowdata.idSolicitudPruebaReprueba + "%" + rowdata.estado + "'style=\"cursor: pointer; width: 16px;\" title=\"Informe de Estado\"/>";;
			}

		}
	}
});

jQuery.extend($.fn.fmatter, {
	fmtFlagInspeccion: function(cellvalue, options, rowdata) {

		var sel = rowdata.flagInspeccion;
		var tex = '';

		if (sel == "INSPRE") {
			tex = 'INSPECCIÓN PREVENTIVA';
		} else if (sel == "INSA510I") {
			tex = 'INSPECCIÓN API 510 DURANTE LA INSTALACIÓN';
		} else if (sel == "INSA510") {
			tex = 'INSPECCIÓN API 510';
		} else if (sel == "INSA579") {
			tex = 'INSPECCIÓN API 579-1/ASME FFS-1';
		} else if (sel =="INSARR") {
			tex = "ALTERACIÓN, REPARACIÓN O RECLASIFICACIÓN";
		} else if (sel == "INSDIN") {
        	tex = "INSPECCIÓN DURANTE LA INSTALACIÓN";
		} else if (sel == "INSPER") {
			tex = "INSPECCIÓN PERIÓDICA";
		} else if (sel == "PRUPER") {
			tex = "PRUEBA PERIÓDICA";
		} else if (sel == "INSREP") {
			tex = "REPARACIÓN";
		} else if (sel == "INSMOD") {
			tex = "MODIFICACIÓN";
		} else if (sel == "INSREU") {
			tex = "REUBICACIÓN";
		}
    		
		//gasocentro       
        if (sel == "INSPEX") {
        	tex = "INSPECCIÓN EXTERNA";
		} else if (sel == "INSPIN") {
			tex = "INSPECCIÓN INTERNA";
		} else if (sel == "INSPACC") {
			tex = "INSPECCIÓN DE ACCESORIOS";
		} else if (sel == "RECAPER") {
			tex = "RECALIFICACIÓN PERIÓDICA";
		} else if (sel == "RECAREP") {
			tex = "RECALIFICACIÓN POR REPARACIÓN";
		} else if (sel == "RECAALT") {
			tex = "RECALIFICACIÓN POR ALTERACIÓN";
		}else if (sel == "RECAREU") {
			tex = "RECALIFICACIÓN POR REUBICACIÓN"; 
		}else if (sel == "PRUHID") {
			descripcion = "PRUEBA HIDROSTÁTICA"; 
		}else if (sel == "PRUHERM") {
			descripcion = "PRUEBA DE HERMETICIDAD (PRUEBA DE FUGAS)"; 
		}else if (sel == "MANTBOM") {
			descripcion = "MANTENIMIENTO DE LA BOMBA"; 
		}else if (sel == "MANTSIS") {
			descripcion = "MANTENIMIENTO DEL SISTEMA DE TUBERÍAS"; 
		}else if (sel == "REPACC") {
			descripcion = "REPARACIÓN DE ACCESORIOS"; 
		//consumidor directo
		}else if (sel == "INSPPAR") {
			tex = "INSPECCIÓN PARCIAL";
		} else if (sel == "INSPTOT") {
			tex = "INSPECCIÓN TOTAL";
		} else if (sel == "INSPMOD") {
			tex = "MODIFICACIÓN";
		} else if (sel == "INSPREC") {
			tex = "RECALIFICACIÓN";
		} else if (sel == "INSPREU") {
			tex = "REUBICACIÓN";
		}else if (sel == "INPSREPA") {
			tex = "REPARACIÓN";    		
        //uni transporte
		}else if (sel == "INSPEXT") {
			tex = "INSPECCIÓN EXTERNA";
		} else if (sel == "INSPINT") {
			tex = "INSPECCIÓN INTERNA";
		} else if (sel == "INPSHIDR") {
			tex = "PRUEBA HIDROSTÁTICA";
		} else if (sel == "PRUHER") {
			tex = "PRUEBA DE HERMETICIDAD (PRUEBA DE FUGAS)";
		} else if (sel == "MEDESP") {
			tex = "MEDICIÓN DE ESPESORES";
		}else if (sel == "REVOPE") {
			tex = "REVISIÓN DE OPERATIVIDAD DE TANQUES Y ACCESORIOS";    		
		}else if (sel == "INSPREP") {
			tex = "REPARACIÓN";
		} else if (sel == "INSPMOD") {
			tex = "MODIFICACIÓN";
		}else if (sel == "INSPREC") {
			tex = "RECALIFICACIÓN";
		} else if (sel == "INSPREI") {
			tex = "REINSTALACIÓN";
		}else if (sel == "MANBOM") {
			tex = "MANTENIMIENTO DE LA BOMBA Y MEDIDOR";
		} else if (sel == "MANSIS") {
			tex = "MANTENIMIENTO DEL SISTEMA DE TUBERÍAS";
		}else if (sel == "VERVALINT") {
			tex = "VERIFICACIÓN DE CIERRE DE VÁLVULAS INTERNAS DE CIERRE AUTOMÁTICO";
		} else if (sel == "INSPRUEMAN") {
			tex = "INSPECCIONES Y PRUEBAS DE LAS MANGUERAS PARA DESCARGA DE GLP";
		}else if (sel == "OTROS") {
			tex = "OTROS";
		}
        
    		
		return tex;
	}
});

jQuery.extend($.fn.fmatter, {
	fmtFechaC: function(cellvalue, options, rowdata) {
		var dateVar = rowdata.fechaCreacion;

		var fechaR = convertirFecha(dateVar);

		return fechaR;
	}
});

jQuery.extend($.fn.fmatter, {
	fmtFechaS: function(cellvalue, options, rowdata) {
		var dateVar = rowdata.fechaSolicitud;

		var fechaS = convertirFecha(dateVar);

		return fechaS;

	}
});

jQuery.extend($.fn.fmatter, {
	fmtFechaA: function(cellvalue, options, rowdata) {
		var dateVar = rowdata.fechaInicio;

		var fechaA = convertirFecha(dateVar);

		return fechaA;

	}
});

jQuery.extend($.fn.fmatter, {
	fmtFechaPPH: function(cellvalue, options, rowdata) {
		var dateVar = rowdata.fechaProxPrueba;

		var fechaPPH = convertirFecha(dateVar);

		return fechaPPH;

	}
});

jQuery.extend($.fn.fmatter, {
	fmtFechaF: function(cellvalue, options, rowdata) {
		var dateVar = rowdata.fechaFin;

		if (dateVar != null && dateVar != "" && dateVar != 0) {
			var fechaF = convertirFecha(dateVar);
		} else {
			var fechaF = "";
		}

		return fechaF;

	}
});

jQuery.extend($.fn.fmatter, {
	fmtFechaInicio: function(cellvalue, options, rowdata) {
		var dateVar = rowdata.fechaInicio;

		if (dateVar != null) {

			var fechaF = convertirFecha(dateVar);
		} else {
			var fechaF = "";
		}

		return fechaF;

	}
});


function convertirFecha(f) {

	var dateVar = f;
	var d = new Date(dateVar);

	if (dateVar != null) {

		if (d.getDate() < 10) {
			var dia = '0' + d.getDate();
		} else {
			var dia = d.getDate();
		}

		if ((d.getMonth() + 1) < 10) {
			var mes = '0' + (d.getMonth() + 1);
		} else {
			var mes = d.getMonth() + 1;
		}

		var fecha = dia + '/' + mes + '/' + d.getFullYear();

	} else {
		var fecha = '--/--/----';
	}

	return fecha;
}
