var idunidadSupervisadaAux =  "";
var codigoOsinergminAux    =  "";
var estado                 =  "";
var Rpt                    =  "";
var cod_osinergSGNV        =  "";

$(function() {
    initInicioEmpresasAcreditadas();
});

function initInicioEmpresasAcreditadas(){
	//cod_osinergSGNV = $(".cod_osinerg").text();
	
	cod_osinergSGNV = $("#codigoOsinergmin").val();
	encontrarUnidadSupervisadaGNV(cod_osinergSGNV);
	//idunidadSupervisadaAux = '15978';
		
    //listarRepruebas(0,idunidadSupervisadaAux);	
    //verificarUsuarioOsinergmin();
	
	$("#txtFiltroBusqueda").attr('disabled','disabled');

    $('#btnSolicitar').click(function() {
        abrirFrmRegistroSolicitudRepruebaGNV("","","","","","","");
    }); 

    $('#btnBuscarEmp').click(function() {
        listarRepruebas(0,idunidadSupervisadaAux);
        $("#tablitaSolGNV tr").remove();
    });

    $('body').on('click', '.Reprogramar',function(){
        var tipoOp = "R";
        //var id= $(this).attr("id");

        var cadena= $(this).attr("id");
        var arrayCadena = cadena.split("%");

        var id                = arrayCadena[0];
        var fechaProgramacion = arrayCadena[1];

        abrirFrmReprogramacionCancelacion(id, tipoOp, fechaProgramacion);
    });

    $('body').on('click', '.Cancelar',function(){
        var tipoOp = "C"
        var id= $(this).attr("id");
        abrirFrmReprogramacionCancelacion(id, tipoOp, "");
        
    });

    $('body').on('click', '.ConsultarGnv',function(){
        var cadena= $(this).attr("id");
        var arrayCadena = cadena.split("%");

        var idSolicitudPruebaReprueba = arrayCadena[0];
        var idEmpresaAcreditada = arrayCadena[1];
        var modulo = arrayCadena[2];
        var cilindro = arrayCadena[3];
        var fechaSolicitud = arrayCadena[4];
    

        abrirFrmRegistroSolicitudRepruebaGNV(idSolicitudPruebaReprueba, idEmpresaAcreditada, modulo, cilindro, fechaSolicitud); 
    });
    
    $('body').on('click', '.Registrar',function(){
    	
    	var cadena= $(this).attr("id");
    	var arrayCadena = cadena.split("%");
    	
    	var idUnidadSupervisada  = arrayCadena[0];
    	var idEmpresaAcreditada  = arrayCadena[1];
    	var nombreEmpresa        = arrayCadena[2];
    	var modulo               = arrayCadena[3];
    	var cilindro             = arrayCadena[4];
        var fechaCreacion        = arrayCadena[5];
    	var fechaSolicitud       = arrayCadena[6];
    	var idSolicitudPR        = arrayCadena[7];
    	var idResultadoPR        = arrayCadena[8];
        var numeroSerie          = arrayCadena[9];
        var idCilindroGNV        = arrayCadena[10];
        
        $("#ui-datepicker-div").remove();
    	abrirFrmReprueba(idUnidadSupervisada, idEmpresaAcreditada, 1);	
    	
    	estado="NUEVO_REGISTRO";
    	
    	repruebaCilindrosGNV(idUnidadSupervisada,idEmpresaAcreditada,nombreEmpresa,modulo,cilindro,fechaCreacion,fechaSolicitud,idSolicitudPR,estado,idResultadoPR,numeroSerie,idCilindroGNV);
    	
    	$( "#button-id").children().addClass( "button-ok" );
    	$( "#registroRV").children().addClass( "button-ok" );
    	$(".button-ok").css({display: "block"});
    });
    
    $('body').on('click', '.RegistrarE',function(){

    	var cadena= $(this).attr("id");
    	var arrayCadena = cadena.split("%");
    	
    	var idUnidadSupervisada  = arrayCadena[0];
        var idEmpresaAcreditada  = arrayCadena[1];
        var nombreEmpresa        = arrayCadena[2];
        var modulo               = arrayCadena[3];
        var cilindro             = arrayCadena[4];
        var fechaCreacion        = arrayCadena[5];
        var fechaSolicitud       = arrayCadena[6];
        var idSolicitudPR        = arrayCadena[7];
        var idResultadoPR        = arrayCadena[8];
        var numeroSerie          = arrayCadena[9];
        var idCilindroGNV        = arrayCadena[10];
        
        $("#ui-datepicker-div").remove();
    	abrirFrmReprueba(idUnidadSupervisada, idEmpresaAcreditada, 1);	
    		
    	estado="EN_REGISTRO";
    	
        repruebaCilindrosGNV(idUnidadSupervisada,idEmpresaAcreditada,nombreEmpresa,modulo,cilindro,fechaCreacion,fechaSolicitud,idSolicitudPR,estado,idResultadoPR,numeroSerie,idCilindroGNV);
        
    	$( "#button-id").children().addClass( "button-ok" );
    	$( "#registroRV").children().addClass( "button-ok" );
    	$(".button-ok").css({display: "block"});
    });
    
    $("#cmbTipoBusquedaGNV").change(function(){
        /*if  ( $("#cmbTipoBusquedaGNV").val() !== "" && $("#cmbTipoBusquedaGNV").val() !== undefined){
            $("select#cmbTipoEstado").prop('selectedIndex', 0); 
        }*/
    	
    	var id_option = document.getElementById("cmbTipoBusquedaGNV").selectedIndex;
    	
    	if(id_option == 0){
    		$("#txtFiltroBusqueda").val("");
    		$("#txtFiltroBusqueda").attr('disabled','disabled');
			$("#cmbTipoEstado").removeAttr('disabled');
    		$("#cmbTipoEstado").val(0);
			$("#cmbTipoEstado").empty();
			$("#cmbTipoEstado").append('<option value="0">--Seleccione--</option>');
			$("#cmbTipoEstado").append('<option value="1">PROGRAMADO</option>');
			$("#cmbTipoEstado").append('<option value="2">REPROGRAMADO</option>');
			$("#cmbTipoEstado").append('<option value="3">CANCELADO</option>');
			$("#cmbTipoEstado").append('<option value="4">EN REGISTRO</option>');
			$("#cmbTipoEstado").append('<option value="5">CONCLUIDO</option>');
    	}
        
        if (id_option == 1){
        	$("#txtFiltroBusqueda").removeAttr('disabled');
        	$("#cmbTipoEstado").removeAttr('disabled');
    		$("#cmbTipoEstado").val(0);
			$("#cmbTipoEstado").empty();
			$("#cmbTipoEstado").append('<option value="0">--Seleccione--</option>');
			$("#cmbTipoEstado").append('<option value="1">PROGRAMADO</option>');
			$("#cmbTipoEstado").append('<option value="2">REPROGRAMADO</option>');
			$("#cmbTipoEstado").append('<option value="3">CANCELADO</option>');
			$("#cmbTipoEstado").append('<option value="4">EN REGISTRO</option>');
			$("#cmbTipoEstado").append('<option value="5">CONCLUIDO</option>');}else{
        		if (id_option == 2){
        			$("#txtFiltroBusqueda").removeAttr('disabled');
                	$("#cmbTipoEstado").removeAttr('disabled');
            		$("#cmbTipoEstado").val(0);
        			$("#cmbTipoEstado").empty();
        			$("#cmbTipoEstado").append('<option value="0">--Seleccione--</option>');
        			$("#cmbTipoEstado").append('<option value="1">PROGRAMADO</option>');
        			$("#cmbTipoEstado").append('<option value="2">REPROGRAMADO</option>');
        			$("#cmbTipoEstado").append('<option value="3">CANCELADO</option>');
        			$("#cmbTipoEstado").append('<option value="4">EN REGISTRO</option>');
        			$("#cmbTipoEstado").append('<option value="5">CONCLUIDO</option>');}else{
    			if (id_option == 3){
    				$("#txtFiltroBusqueda").val('');
					$("#txtFiltroBusqueda").attr('disabled','disabled');
					$("#cmbTipoEstado").removeAttr('disabled');
					$("#cmbTipoEstado").val(0);
					$("#cmbTipoEstado").empty();
					$("#cmbTipoEstado").append('<option value="0">--Seleccione--</option>');
					$("#cmbTipoEstado").append('<option value="1">APROBADO</option>');
					$("#cmbTipoEstado").append('<option value="2">CONDENADO</option>');
					$("#cmbTipoEstado").append('<option value="3">RECHAZADO</option>');
    				}else{
    					if (id_option == 4){
    						$("#txtFiltroBusqueda").val('');
							$("#txtFiltroBusqueda").attr('disabled','disabled');
							$("#cmbTipoEstado").val(0);
							$("#cmbTipoEstado").empty();
							$("#cmbTipoEstado").append('<option value="0">--Seleccione--</option>');
		        			$("#cmbTipoEstado").append('<option value="1">PROGRAMADO</option>');
		        			$("#cmbTipoEstado").append('<option value="2">REPROGRAMADO</option>');
		        			$("#cmbTipoEstado").append('<option value="3">CANCELADO</option>');
		        			$("#cmbTipoEstado").append('<option value="4">EN REGISTRO</option>');
		        			$("#cmbTipoEstado").append('<option value="5">CONCLUIDO</option>');
							$("#cmbTipoEstado").attr('disabled','disabled');
    					}
    				}
    			}
    		}
    	
    });

    /*$("#cmbTipoEstado").change(function(){
        if  ( $("#cmbTipoEstado").val() !== "" && $("#cmbTipoEstado").val() !== undefined){
            $("select#cmbTipoBusquedaGNV").prop('selectedIndex', 0); 
        }
    });*/

    $('body').on('click', '.ConsultarE',function(){
    	var cadena= $(this).attr("id");
    	var arrayCadena = cadena.split("%");
    	
    	var idUnidadSupervisada  = arrayCadena[0];
        var idEmpresaAcreditada  = arrayCadena[1];
        var nombreEmpresa        = arrayCadena[2];
        var modulo               = arrayCadena[3];
        var cilindro             = arrayCadena[4];
        var fechaCreacion        = arrayCadena[5];
        var fechaSolicitud       = arrayCadena[6];
        var idSolicitudPR        = arrayCadena[7];
        var idResultadoPR        = arrayCadena[8];
        var numeroSerie          = arrayCadena[9];
        var idCilindroGNV        = arrayCadena[10];
        
        $("#ui-datepicker-div").remove();
    	abrirFrmReprueba(idUnidadSupervisada, idEmpresaAcreditada, 0);	
    	
    	estado="CONSULTAR";
    	Rpt = 'BLOQUEAR';
 
        repruebaCilindrosGNV(idUnidadSupervisada,idEmpresaAcreditada,nombreEmpresa,modulo,cilindro,fechaCreacion,fechaSolicitud,idSolicitudPR,estado,idResultadoPR,numeroSerie,idCilindroGNV);
        bloquearDesbloquearCampos(Rpt);
    	
    	$( "#button-id").children().addClass( "button-ok" );
    	$(".button-ok").css({display: "block"});
    });
       
    $('body').on('click', '.Informe',function(){
        var id= $(this).attr("id");
        abrirInformacion();
    });
    
    $("#btnExportar").click(function(e) {
        pasarDatos();
    });
}

function convertirFecha(f){

    var dateVar = f;
    var d=new Date(dateVar);
            
    if(dateVar != null){
            
        if(d.getDate() < 10){
            var dia = '0' + d.getDate();
        }else{
            var dia = d.getDate();
        }
               
        if((d.getMonth()+1) < 10){
            var mes = '0' + (d.getMonth() + 1);
        }else{
            var mes = d.getMonth() + 1;
        }
                
        var fecha = dia + '/' + mes + '/' + d.getFullYear();
                
    }else{
        var fecha = '--/--/----';
    }
  
    return fecha;
}

//----- ENCONTRAR UNIDAD SUPERVISADA ----------
function encontrarUnidadSupervisadaGNV(cod_osinergSGNV) {
    $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/encontrarUnidadSupervisada",
        type:'post',
        async:false,
        data:{
            codigoOsinergmin : cod_osinergSGNV
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            
            $.each(data.filas, function( index, value ) {
            	idunidadSupervisadaAux = value.idUnidadSupervisada;
            });
            
        },
        error:errorAjax
    });
    
    listarRepruebas(0,idunidadSupervisadaAux);
    verificarUsuarioOsinergmin();
}

function abrirInformacion(){ 
    var title="INFORMACIÓN";
    $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/abrirConfirmarSolicitudGNV", 
        type:'get',
        async:false,
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            //$(".modal-title").html(title);
			$("#titulo_modal_Info_GNV").text(title);
            $("#dialogInfo").html(data);
            cargarDatos($.trim(estadoAux), idAux);
            // $("#dialogInfo").dialog({
            //     position: ['center', 'top+2'],
            //     resizable: false,
            //     draggable: true,
            //     autoOpen: true,
            //     height:"auto",
            //     width: "400",
            //     modal: true,
            //     dialogClass: 'dialog',
            //     title: title,
            //     closeText: "Cerrar",
            //     open: function( event, ui ) {
            //         cargarDatos($.trim(estadoAux), idAux);
            //     }
            // });
        },
        error:errorAjax
    });
}

function pasarDatos(){
	
	SolicitudesRepruebaGNVEnTabla();

    $('.jqgfirstrow').addClass('noExl');
        
    $('td[dir="ltr"]').attr ('class', 'noExl');

    $("#tablitaSolGNV").table2excel({
        exclude: ".noExl",
        name: "Excel Document Name",
        filename: "SolicitudesRepruebasGNV",
        sheetName: "Solicitudes Reprueba GNV ",
        fileext: ".xls",
        exclude_img: true,
        exclude_links: true,
        exclude_inputs: true
    });
        
}

function SolicitudesRepruebaGNVEnTabla() {
	
	//Filtro
	var id_option = document.getElementById("cmbTipoBusquedaGNV").selectedIndex;
    var id_option2 = document.getElementById("cmbTipoEstado").selectedIndex;
    var buscaNReprueba = "";
    var buscaNombreEmp = "";
    var buscaEstado = "";
    var buscaResultado = "";
    
    if (id_option == 1){
    	buscaNReprueba = $("#txtFiltroBusqueda").val();}else{
    		if (id_option == 2){
    			buscaNombreEmp = $("#txtFiltroBusqueda").val();}else{
    				if (id_option == 3){
    					buscaNReprueba = "";
    					buscaNombreEmp = "";
    				    buscaEstado = "";
    				}else{
    					if (id_option == 4){
    						buscaNReprueba = "";
    						buscaNombreEmp = "";
        				    buscaEstado = "";
        				    buscaResultado = "";
        				}
    				}
    			}
		}
    
  //Buscar x Estado
    if (id_option != 3 && id_option2 == 1){
    	buscaEstado = "P";
	}else{
		if (id_option != 3 && id_option2 == 2){
	    	buscaEstado = "R";
		}else{
			if (id_option != 3 && id_option2 == 3){
		    	buscaEstado = "C";
			}else{
				if (id_option != 3 && id_option2 == 4){
			    	buscaEstado = "E";
				}else{
					if (id_option != 3 && id_option2 == 5){
				    	buscaEstado = "F";
					}
				}
			}
		}
	}
    
  //Buscar X Resultado
    if (id_option == 3 && id_option2 == 1){
    	buscaResultado = "A";
	}else{
		if (id_option == 3 && id_option2 == 2){
	    	buscaResultado = "C";
		}else{
			if (id_option == 3 && id_option2 == 3){
		    	buscaResultado = "R";
			}
		}
	}
    //--------------------------------------
	
    $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/DatosRepruebasCilindros",
        type:'GET',
        async:false,
        data:{
	        	idUnidSupervModulo: idunidadSupervisadaAux,
	        	   resultadoPrueba: buscaResultado,
	   nroSolicitudUnidadSupervisa: buscaNReprueba,
	             empresaAcreditada: buscaNombreEmp,
	                        estado: buscaEstado
        },
        beforeSend:muestraLoading,
        success:function(data){
            var tex ="<tr>";
            tex = tex + "<th>NRO DE REPRUEBA</th>";
            tex = tex + "<th>EMPRESA</th>";
            tex = tex + "<th>MODULO</th>";
            tex = tex + "<th>CILINDRO</th>";
            tex = tex + "<th>ESTADO</th>";
            tex = tex + "<th>FECHA DE CREACIÓN</th>";
            tex = tex + "<th>FECHA DE PROGRAMACIÓN</th>";
            tex = tex + "<th>FECHA DE SOLICITUD</th>";
            tex = tex + "<th>FECHA DE CERTIFICADO</th>";
            tex = tex + "<th>RESULTADO</th>";
            tex = tex + "</tr>";

            ocultaLoading();
            $.each(data.filas, function( index, value ) {
                var estado = "";
                if(value.estado.toUpperCase()=='P')
                    estado='PROGRAMADO';
                if(value.estado.toUpperCase()=='R')
                    estado='REPROGRAMADO';
                if(value.estado.toUpperCase()=='C')
                    estado='CANCELADO';
                if(value.estado.toUpperCase()=='E')
                    estado='EN REGISTRO';
                if(value.estado.toUpperCase()=='F')
                    estado='CONCLUIDO';
                
                var resultado = "";
                if(value.resultadoPrueba=="A"){
                	resultado='APROBADO';
                }else{
                	if(value.resultadoPrueba=="C"){
                		resultado='CONDENADO';
                    }else{
						if(value.resultadoPrueba=="R"){
							resultado='RECHAZADO';
						}
					}
                }

                tex = tex + "<tr>";
                tex = tex + '<td>'+ value.nroSolicitudUnidadSupervisa +'</td>';
                tex = tex + '<td>'+ value.empresaAcreditada +'</td>';
                tex = tex + '<td>'+ value.modulo +'</td>';
                tex = tex + '<td>'+ value.cilindro +'</td>';
                tex = tex + '<td>'+ estado +'</td>';
                tex = tex + '<td>'+ convertirFecha( value.fechaCreacion )+'</td>';
                tex = tex + '<td>'+ convertirFecha( value.fechaSolicitud ) +'</td>';
                tex = tex + '<td>'+ convertirFecha( value.fechaInicio ) +'</td>';
                tex = tex + '<td>'+ convertirFecha( value.fechaFin ) +'</td>';
                tex = tex + '<td>'+ resultado +'</td>';
                tex = tex + "</tr>";
                
            });

            $("#tablitaSolGNV").append(tex);
        },
        error:errorAjax
    });
} 

function verificarUsuarioOsinergmin() {

    $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/verificarUsuarioOsinergmin",
        type:'post',
        async:false,
        data:{
            idUnidadSupervisada : idunidadSupervisadaAux,
        },
        beforeSend:muestraLoading,
        success:function(data){
            
            ocultaLoading();

            $.each(data.filas, function( index, value ) {
                codigoOsinergminAux = value.codigoOsinergminUnidadSupervisada;
            });
            
        },
        error:errorAjax
    });
}

function listarRepruebas(flg_load,idunidadSupervisadaAux) {
	
	if (flg_load === undefined) {
        flg_load = 1;
    }
    
    $("#gridContenedorRepruebas").html("");
    
    var grid = $("<table>", {
        "id": "gridEmpAcred"
    });
    
    var pager = $("<div>", {
        "id": "paginacionEmpAcred"
    });
    
    $("#gridContenedorRepruebas").append(grid).append(pager);
    
    var nombres = ['','','','','','','Nº REPRUEBA','EMPRESA','MODULO','CILINDRO','ESTADO','FECHA DE CREACIÓN', 'FECHA PROGRAMADA', 'FECHA DE SOLICITUD', 'FECHA DE CERTIFICADO','RESULTADO','OPCIÓN'];
    var columnas = [
    	{name: "idCilindroGNV",width: 0, sortable: false, hidden: true, align: "left"},
        {name: "idResultadoPruebaReprueba",width: 0, sortable: false, hidden: true, align: "left"},
        {name: "numeroSerie",width: 0, sortable: false, hidden: true, align: "left"},
        {name: "idSolicitudPruebaReprueba",width: 0, sortable: false, hidden: true, align: "left"},
        {name: "idUnidSupervModulo",width: 0, sortable: false, hidden: true, align: "left"},
        {name: "idEmpresaAcreditada",width: 0, sortable: false, hidden: true, align: "left"},
    	{name: "nroSolicitudUnidadSupervisa",width: 195, sortable: false, hidden: false, align: "left"},
    	{name: "empresaAcreditada",width: 195, sortable: false, hidden: false, align: "left"},
    	{name: "modulo",width: 50, sortable: false, hidden: false, align: "left"},
    	{name: "cilindro",width: 50, sortable: false, align: "left"},
        {name: "estado",width: 115, sortable: false, hidden: false, align: "left", formatter: "fmtEstado"},
        {name: "fechaCreacion",width: 75, sortable: false, hidden: false, align: "left", formatter: "fmtFecha"},
        {name: "fechaSolicitud",width: 75, sortable: false, hidden: false, align: "left", formatter: "fmtFechaP"},
        {name: "fechaInicio",width: 75, sortable: false, hidden: false, align: "left", formatter: "fmtFechaR"},
        {name: "fechaEmisionCertificado", width: 75, sortable: false, hidden: false, align: "left", formatter: "fmtFechaFin"},
        {name: "resultadoPrueba",width: 77, sortable: false, hidden: false, align: "left", formatter:"fmtEstadoOP"},
        {name: "opcion",width: 210, sortable: false, hidden: false, align: "center", formatter:"Opciones"} 
     ];
    
//    var id_option = document.getElementById("cmbTipoBusquedaGNV").selectedIndex;
//    var id_option2 = document.getElementById("cmbTipoEstado").selectedIndex;


	var id_option = 0;
	var id_option2=0;
	
    var buscaNReprueba = "";
    var buscaNombreEmp = "";
    var buscaEstado = "";
    var buscaResultado = "";
    
    if (id_option == 1){
    	buscaNReprueba = $("#txtFiltroBusqueda").val();}else{
    		if (id_option == 2){
    			buscaNombreEmp = $("#txtFiltroBusqueda").val();}else{
    				if (id_option == 3){
    					buscaNReprueba = "";
    					buscaNombreEmp = "";
    				    buscaEstado = "";
    				}else{
    					if (id_option == 4){
    						buscaNReprueba = "";
    						buscaNombreEmp = "";
        				    buscaEstado = "";
        				    buscaResultado = "";
        				}
    				}
    			}
		}
    
  //Buscar x Estado
    if (id_option != 3 && id_option2 == 1){
    	buscaEstado = "P";
	}else{
		if (id_option != 3 && id_option2 == 2){
	    	buscaEstado = "R";
		}else{
			if (id_option != 3 && id_option2 == 3){
		    	buscaEstado = "C";
			}else{
				if (id_option != 3 && id_option2 == 4){
			    	buscaEstado = "E";
				}else{
					if (id_option != 3 && id_option2 == 5){
				    	buscaEstado = "F";
					}
				}
			}
		}
	}
    
  //Buscar X Resultado
    if (id_option == 3 && id_option2 == 1){
    	buscaResultado = "A";
	}else{
		if (id_option == 3 && id_option2 == 2){
	    	buscaResultado = "C";
		}else{
			if (id_option == 3 && id_option2 == 3){
		    	buscaResultado = "R";
			}
		}
	}
    
    grid.jqGrid({
        url: baseURL + "pages/repruebasCilindroGNV/listarSolicitudPruebaReprueba",
        datatype: "json",
        postData: {
        	
        	idUnidSupervModulo: idunidadSupervisadaAux,
        	   resultadoPrueba: buscaResultado,
   nroSolicitudUnidadSupervisa: buscaNReprueba,
             empresaAcreditada: buscaNombreEmp,
                        estado: buscaEstado
        },
        hidegrid: false,     
        rowNum: 20,
        pager: "#paginacionEmpAcred",
        emptyrecords: "No se encontraron resultados",
        recordtext: "{0} - {1}",
        loadtext: "Cargando",
        colNames: nombres,
        colModel: columnas,
        height: "auto",
        viewrecords: true,
        caption: "REPRUEBAS CILINDROS GNV-C",
        jsonReader: {
            root: "filas",
            page: "pagina",
            total: "total",
            records: "registros",
            repeatitems: false,
            id: "idSolicitudPruebaReprueba"
        },
        onSelectRow: function(rowid, status) {
            grid.resetSelection();
        },
        onCellSelect: function (cellcontent) {
            var rowData = $(this).jqGrid("getRowData", cellcontent);
            idAux = rowData.idSolicitudPruebaReprueba;
            estadoAux = rowData.estado;
            nombreEmpresa = rowData.razonSocial;
        },
        loadError: function(jqXHR) {
            errorAjax(jqXHR);
        }
    });
    jQuery.extend($.fn.fmatter, {
        fmtFecha: function(cellvalue, options, rowdata) {
            var dateVar = rowdata.fechaCreacion;
            var d=new Date(dateVar);
            
            if(dateVar != null){
            
                if(d.getDate() < 10){
                    var dia = '0' + d.getDate();
                }else{
                    var dia = d.getDate();
                }
                
                if((d.getMonth()+1) < 10){
                    var mes = '0' + (d.getMonth() + 1);
                }else{
                    var mes = d.getMonth() + 1;
                }
                
                var fecha = dia + '-' + mes + '-' + d.getFullYear();
                
            }else{
                
                var fecha = ''
            }
            return fecha;               
        }
    }); 
    jQuery.extend($.fn.fmatter, {
        Opciones: function(cellvalue, options, rowdata) {
            var estado = rowdata.estado;
            var text = "";
            var fechaSolicitud="";
            var fechaCreacion="";

    		var dateVar = rowdata.fechaSolicitud;
    		var d=new Date(dateVar);
    		
    		if((d.getMonth()+1) < 10){
    			var mes = '0' + (d.getMonth() + 1);
    		}else{
    			var mes = d.getMonth() + 1;
    		}
    		
    		fechaSolicitud = d.getDate()  + '/' + mes + '/' + d.getFullYear();



            var dateVarFC = rowdata.fechaCreacion;
            var dFC=new Date(dateVarFC);
            
            if((dFC.getMonth()+1) < 10){
                var mesFC = '0' + (dFC.getMonth() + 1);
            }else{
                var mesFC = dFC.getMonth() + 1;
            }
            
            fechaCreacion = dFC.getDate()  + '/' + mesFC + '/' + dFC.getFullYear();




    		
            var fechaA = new Date( rowdata.fechaSolicitud );

            var month = fechaA.getMonth()+1;
            var day = fechaA.getDate();

            var output =(day<10 ? '0' : '') + day + '/' +
                        (month<10 ? '0' : '') + month + '/' +    
                         fechaA.getFullYear();

            if (estado.toUpperCase() == "P" ||  estado.toUpperCase() =="R"){

//               text = "<button type='button' class='Reprogramar btn btn-link' data-placement='bottom' title='Reprogramar' id='"+ rowdata.idSolicitudPruebaReprueba +"%"+ fechaSolicitud +"' style='cursor: pointer;text-decoration:none;display:contents' data-toggle='modal' data-target='#RepCancelacion'><u> Reprogramar </u></a>&nbsp;&nbsp;"+
//                      "<button type='button' class='Registrar btn btn-link' data-placement='bottom' title='Registrar' id='"+ rowdata.idUnidSupervModulo +"%"+ rowdata.idEmpresaAcreditada + "%"+ rowdata.empresaAcreditada + "%"+ rowdata.modulo + "%"+ rowdata.cilindro +"%"+ convertirFecha( rowdata.fechaCreacion ) +"%"+ fechaSolicitud +"%"+ rowdata.idSolicitudPruebaReprueba +"%"+ rowdata.idResultadoPruebaReprueba +"%"+ rowdata.numeroSerie +"%"+ rowdata.idCilindroGNV +"' style='cursor: pointer;text-decoration:none;display:contents' data-toggle='modal' data-target='#ResRepbaGnv'><u> Registrar </u></a>&nbsp;&nbsp;" +
//                      "<button type='button' class='Cancelar btn btn-link' data-placement='bottom' title='Cancelar' id='"+ rowdata.idSolicitudPruebaReprueba +"' style='cursor: pointer;text-decoration:none;display:contents' data-toggle='modal' data-target='#RepCancelacion'><u> Cancelar </u></a>";
            }
            
            if (estado.toUpperCase() == "E" ){
//               text = "<button type='button' class='RegistrarE btn btn-link' data-placement='bottom' title='Registrar' id='"+ rowdata.idUnidSupervModulo +"%"+ rowdata.idEmpresaAcreditada + "%"+ rowdata.empresaAcreditada + "%"+ rowdata.modulo + "%"+ rowdata.cilindro +"%"+ convertirFecha( rowdata.fechaCreacion )  +"%"+ fechaSolicitud +"%"+ rowdata.idSolicitudPruebaReprueba +"%"+ rowdata.idResultadoPruebaReprueba +"%"+ rowdata.numeroSerie +"%"+ rowdata.idCilindroGNV +"' style='cursor: pointer;text-decoration:none;display:contents' data-toggle='modal' data-target='#ResRepbaGnv'><u> Registrar </u></a>&nbsp;&nbsp;" +
//                      "<button type='button' class='ConsultarE btn btn-link' data-placement='bottom' title='Consultar' id='"+ rowdata.idUnidSupervModulo +"%"+ rowdata.idEmpresaAcreditada + "%"+ rowdata.empresaAcreditada + "%"+ rowdata.modulo + "%"+ rowdata.cilindro +"%"+ convertirFecha( rowdata.fechaCreacion )  +"%"+ fechaSolicitud +"%"+ rowdata.idSolicitudPruebaReprueba +"%"+ rowdata.idResultadoPruebaReprueba +"%"+ rowdata.numeroSerie +"%"+ rowdata.idCilindroGNV +"' style='cursor: pointer;text-decoration:none;display:contents' data-toggle='modal' data-target='#ResRepbaGnv'><u> Consultar </u></a>";
            }
            
            if (estado.toUpperCase() == "F" ){
                text = "<button type='button' class='ConsultarE btn btn-link' data-placement='bottom' title='Consultar' id='"+ rowdata.idUnidSupervModulo +"%"+ rowdata.idEmpresaAcreditada + "%"+ rowdata.empresaAcreditada + "%"+ rowdata.modulo + "%"+ rowdata.cilindro +"%"+ convertirFecha( rowdata.fechaCreacion ) +"%"+ fechaSolicitud +"%"+ rowdata.idSolicitudPruebaReprueba +"%"+ rowdata.idResultadoPruebaReprueba +"%"+ rowdata.numeroSerie +"%"+ rowdata.idCilindroGNV +"' style='cursor: pointer;text-decoration:none;display:contents; color:blue' data-toggle='modal' data-target='#ResRepbaGnv'><u> Consultar </u></a>";
             }
            
            if (estado.toUpperCase() == 'C'){
//               text = "<button type='button' class='ConsultarGnv btn btn-link' data-placement='bottom' title='Consultar' id='"+ rowdata.idSolicitudPruebaReprueba + "%" + rowdata.idEmpresaAcreditada + "%" + rowdata.modulo + "%" + rowdata.cilindro + "%" + output + "' style='cursor: pointer;text-decoration:none;display:contents' data-toggle='modal' data-target='#solicitudGnv'><u> Consultar </u></a>";
            }
            return text;             
        }
    });

    jQuery.extend($.fn.fmatter, {
        fmtFechaP: function(cellvalue, options, rowdata) {
            var dateVar = rowdata.fechaSolicitud;
            var d=new Date(dateVar);
            
            if(dateVar != null){
            
                if(d.getDate() < 10){
                    var dia = '0' + d.getDate();
                }else{
                    var dia = d.getDate();
                }
                
                if((d.getMonth()+1) < 10){
                    var mes = '0' + (d.getMonth() + 1);
                }else{
                    var mes = d.getMonth() + 1;
                }
                
                var fecha = dia + '-' + mes + '-' + d.getFullYear();
                
            }else{
                
                var fecha = ''
            }
            return fecha;             
        }
    });

    jQuery.extend($.fn.fmatter, {
        fmtFechaFin: function(cellvalue, options, rowdata) {
            var dateVar = rowdata.fechaEmisionCertificado;
            var d=new Date(dateVar);
            
            if(dateVar != null){
            
                if(d.getDate() < 10){
                    var dia = '0' + d.getDate();
                }else{
                    var dia = d.getDate();
                }
                
                if((d.getMonth()+1) < 10){
                    var mes = '0' + (d.getMonth() + 1);
                }else{
                    var mes = d.getMonth() + 1;
                }
                
                var fecha = dia + '-' + mes + '-' + d.getFullYear();
                
            }else{
                
                var fecha = ''
            }
            return fecha;             
        }
    });

    jQuery.extend($.fn.fmatter, {
        fmtFechaR: function(cellvalue, options, rowdata) {
            var dateVar = rowdata.fechaInicio;
            var d=new Date(dateVar);
            
            if(dateVar != null){
            
                if(d.getDate() < 10){
                    var dia = '0' + d.getDate();
                }else{
                    var dia = d.getDate();
                }
                
                if((d.getMonth()+1) < 10){
                    var mes = '0' + (d.getMonth() + 1);
                }else{
                    var mes = d.getMonth() + 1;
                }
                
                var fecha = dia + '-' + mes + '-' + d.getFullYear();
                
            }else{
                
                var fecha = ''
            }
            return fecha;             
        }
    });

    jQuery.extend($.fn.fmatter, {
        fmtFechaC: function(cellvalue, options, rowdata) {
            var dateVar = rowdata.fechaCertificado;
            var d=new Date(dateVar);
            
            if(dateVar != null){
            
                if(d.getDate() < 10){
                    var dia = '0' + d.getDate();
                }else{
                    var dia = d.getDate();
                }
                
                if((d.getMonth()+1) < 10){
                    var mes = '0' + (d.getMonth() + 1);
                }else{
                    var mes = d.getMonth() + 1;
                }
                
                var fecha = dia + '-' + mes + '-' + d.getFullYear();
                
            }else{
                
                var fecha = ''
            }
            return fecha;             
        }
    });

    //Estado
    jQuery.extend($.fn.fmatter, {
        fmtEstado: function(cellvalue, options, rowdata) {
           var sel = rowdata.estado;
            var tex ='';
            
            if(sel.toUpperCase()=='P')
                tex='PROGRAMADO';
            if(sel.toUpperCase()=='R')
                tex='REPROGRAMADO<span"></span>';
            if(sel.toUpperCase()=='C')
                tex='CANCELADO<span style="margin-left: 25px;"></span>';
            if(sel.toUpperCase()=='E')
                tex='EN REGISTRO<span style="margin-left: 19px;"></span>';
            if(sel.toUpperCase()=='F')
                tex='FINALIZADO';
                        
//            if( sel.toUpperCase() != 'P' && sel.toUpperCase() !='F')
//                tex = tex +"<img src=\"" + baseURL + "/../images/info2.png\" data-toggle='modal' data-target='#modalInfo' class='Informe' id='"+ rowdata.idSolicitudPruebaReprueba +"'style=\"cursor: pointer; width: 16px; text-align: right;\" title=\"Informe\"/>" ;

            return tex;
        }
    });

    jQuery.extend($.fn.fmatter, {
        fmtEstadoOP: function(cellvalue, options, rowdata) {
            var sel = rowdata.resultadoPrueba;
            var tex ='';
            if (sel !== null){
                if(sel.toUpperCase()=='A')
                            tex='APROBADO' ;
                if(sel.toUpperCase()=='R')
                            tex='RECHAZADO';
                if(sel.toUpperCase()=='C')
                            tex='CONDENADO';
            }
        
            return tex;
            //+"<img src=\"" + baseURL + "/../images/info2.png\" class='Informe' id='"+ rowdata.idSolicitudPruebaReprueba +"'style=\"cursor: pointer; width: 16px; text-align: right;\" title=\"Informe\"/>" ;
        }
    });
}

function abrirFrmReprogramacionCancelacion(id, tipoOp, fechaProgramacion){  
    var title = ""
    if(tipoOp == "R")
        title= "REPROGRAMAR SOLICITUD"
    if(tipoOp == "C")
        title= "CANCELAR SOLICITUD"
    $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/abrirFrmReprogramacionCancelacion", 
        type:'get',
        async:false,
        beforeSend:muestraLoading,
        success:function(data){
        ocultaLoading();
        
        //$('.modal-title').html(title);
		$("#titulo_modal_ReprogramacionCancelacion_GNV").text(title);
        $("#dialogFrmReprogramacionCancelacion").html(data);      
        verificarDatos(id, tipoOp, fechaProgramacion);
            
        // $("#dialogFrmReprogramacionCancelacion").dialog({
        //     resizable: false,
        //     draggable: true,
        //     autoOpen: true,
        //     height:"auto",
        //     width: "500",
        //     position: ['center', 'top+30'],
        //     modal: true,
        //     dialogClass: 'dialog',
        //     title: title,
        //     closeText: "Cerrar",
        //     open: function( event, ui ) {
        //         verificarDatos(id, tipoOp);
        //     },
        // });
                
        },
            
        error:errorAjax
    });
} //

function abrirFrmRegistroSolicitudRepruebaGNV(idSolicitudPruebaReprueba, idEmpresaAcreditada, modulo, cilindro, fechaSolicitud){  
    var title = "";  
    if ( idSolicitudPruebaReprueba == "" )
        title= "REGISTRO SOLICITUD DE REPRUEBA CILINDRO GNV-C";
    if ( idSolicitudPruebaReprueba !== "" && idSolicitudPruebaReprueba !== undefined)
        title= "CONSULTA SOLICITUD DE REPRUEBA CILINDRO GNV";
    $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/abrirFrmRegistroSolicitudRepruebaGNV", 
        type:'get',
        async:false,
        data:{
            idUnidadSupervisada: idunidadSupervisadaAux
        },
        beforeSend:muestraLoading,
        success:function(data){
        ocultaLoading();
        
        //$('.modal-title').html(title);
	    $("#titulo_modal_NuevaReprueba_GNV").text(title);
        $("#dialogNuevaReprueba").html(data);
        verificarDatosSolicitud(idSolicitudPruebaReprueba, idEmpresaAcreditada, codigoOsinergminAux, idunidadSupervisadaAux, modulo, cilindro, fechaSolicitud);
               
        // $("#dialogNuevaReprueba").dialog({
            // resizable: false,
            // draggable: true,
            // autoOpen: true,
            // height:"auto",
            // width: "600",
            // position: ['center', 'top+30'],
            // modal: true,
            // dialogClass: 'dialog',
            // title: title,
            // closeText: "Cerrar",
        //     open: function( event, ui ) {
        //         verificarDatosSolicitud(idSolicitudPruebaReprueba, idEmpresaAcreditada, codigoOsinergminAux, idunidadSupervisadaAux, modulo, cilindro, fechaSolicitud);
        //     },
        // });
                
        },
            
        error:errorAjax
    });
}

function abrirFrmReprueba(idUnidadSupervisada, idEmpresaAcreditada, numero){
	var title = "";
	 if(numero == 1)
		 title = "REPRUEBA DE CILINDROS DE GNV-C - REGISTRO DE RESULTADOS";
	 if(numero == 0)
		 title = "REPRUEBA DE CILINDROS DE GNV-C - CONSULTA DE RESULTADOS";
		 
	 $.ajax({
	        url:baseURL + "pages/repruebasCilindroGNV/abrirFrmRepruebaCilindrosGNV", 
	        type:'get',
	        async:false,
	        data:{
	          idUnidadSupervisada: idUnidadSupervisada,
            },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
                
                //$('.modal-title').html(title);
				$("#titulo_modal_Reprueba_GNV").text(title);
	            $("#dialogFrmReprueba").html(data);
	        
	            // $("#dialogFrmReprueba").dialog({
	            //     resizable: false,
	            //     draggable: true,
	            //     autoOpen: true,
	            //     height:"auto",
	            //     width: "950",
	            //     position: ['center', 'top+30'],
	            //     modal: true,
	            //     dialogClass: 'dialog',
	            //     title: title,
	            //     closeText: "Cerrar"
	            // });
	            
	        },
	        
	        error:errorAjax
	    });
}