/**
 * Resumen
 * Objeto                 : dialogExportarExcel.js
 * Descripción            : JavaScript que maneja las opciones del dialog exportar excel.
 * Fecha de Creación      : 05/11/2017.
 * PR de Creación         : REQF-007 - BITMINDS.
 * Autor                  : BITMINDS CONSULTORS SAC.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */
 var listaPruebas = [];
 var tipoRevisionSolicitud = "";

var exportarExcel = {
    tipo: function () {
        var vartipo = 0;
        var datosGenerales = $('#datosGenerales').is(":checked") ? 1 : 0;
        var componentesAlmacenamiento = $('#componentesAlmacenamiento').is(":checked") ? 1 : 0;
        
        if (datosGenerales === 1 && componentesAlmacenamiento === 1) {
            //exportarExcel.busqueda(3);
            vartipo = 3;
        } else if (datosGenerales === 0 && componentesAlmacenamiento === 1) {
            // exportarExcel.busqueda(2);
            vartipo = 2;
        } else if (datosGenerales === 1 && componentesAlmacenamiento === 0) {
            // exportarExcel.busqueda(1);
            vartipo = 1;
        }

        //if (datosGenerales === 0 || componentesAlmacenamiento === 0) {
            exportarExcel.busqueda(vartipo);
        //}
    },
    busqueda: function (tipo) {
        var path="pages/unidadSupervisada";

        var codigoOsinerg=$("#txtCodigoOsinerg").val();
        var nroPlaca=$("#txtPlaca").val();
        var registroHidrocarburos=$("#txtRho").val();
        var razonSocial=$("#txtRazonSocialPropietario").val();
        var direccionOperativa=$("#txtFullDireccion").val();
        var idDepartamento=$("#cmbDepartamento").val();
        var idProvincia=$("#cmbProvincia").val();
        var idDistrito=$("#cmbDistrito").val();
        var ruc=$("#txtRuc").val();
        var idSector = ""
        var idSubSector = ""
        var idActividad = ""
        var idAgenteInstalacion = $("#txtIdActivP1").val();
        var idComponenteAlmacenamiento = $("#cmbComponenteAlmacenamiento").val();
        var numeroSerie = $("#txtNumSerie").val();
        var idProducto = $("#idProductoSel").val();
        var departamento = "";
        var provincia = "";
        var distrito = "";
        var descripcion = "";
        var estado = "";
        var fecha = new Date();
        var suma = parseInt('20');
        var producto = $("#txtProducto").val();
        fecha.setFullYear(fecha.getFullYear() + suma);

        if($("#cmbDepartamento").val() !== null && $("#cmbDepartamento").val() !== "" && $("#cmbDepartamento").val() !== undefined) 
            departamento = $("#cmbDepartamento option:selected").text();
        if($("#cmbProvincia").val() !== null && $("#cmbProvincia").val() !== "" && $("#cmbProvincia").val() !== undefined) 
            provincia = $("#cmbProvincia option:selected").text();
        if($("#cmbDistrito").val() !== null && $("#cmbDistrito").val() !== "" && $("#cmbDistrito").val() !== undefined) 
            distrito = $("#cmbDistrito option:selected").text();
        if($("#cmbComponenteAlmacenamiento").val() !== null && $("#cmbComponenteAlmacenamiento").val() !== "" && $("#cmbComponenteAlmacenamiento").val() !== undefined) 
            descripcion = $("#cmbComponenteAlmacenamiento option:selected").text();
        if($("#cmbEstadoRevSol").val() !== '0' && $("#cmbEstadoRevSol").val() !== undefined) 
            estado = $("#cmbEstadoRevSol option:selected").val();
        if($("#cmbEstado").val() !== 0 && $("#cmbEstado").val() !== undefined){
            if($("#cmbEstado").val() == 'FP')
                fecha = new Date()            
        }

        var url = baseURL + path + "/busquedaExportarExcel";
        window.location.href=
            url + "?exportarExcel=" + tipo + "&codigoOsinerg=" + codigoOsinerg + "&nroPlaca=" + nroPlaca +
            "&registroHidrocarburos=" + registroHidrocarburos + "&direccionOperativa=" + direccionOperativa +
            "&idDepartamento=" + idDepartamento + "&idProvincia=" + idProvincia + "&idDistrito=" + idDistrito +
            "&nombreUnidad=" + razonSocial + "&ruc=" + ruc + "&idSector=" + idSector + "&idSubSector=" + idSubSector +
            "&idActividad=" + idActividad + "&idAgenteInstalacion=" + idAgenteInstalacion + "&idComponenteAlmacenamiento=" + idComponenteAlmacenamiento +
            "&numeroSerie=" + numeroSerie + "&idProducto=" + idProducto + "&ListaExportaciones=" + listaPruebas + "&departamento=" + departamento +
            "&provincia=" + provincia + "&distrito=" + distrito + "&estado=" + estado + "&fecha=" + formattedDate(fecha) + "&tipoRevisionSolicitud=" + tipoRevisionSolicitud +
            "&producto=" + producto;
        $("#dialogExportarExcel").dialog('close');

    }
}

$(function(){

    $("#datosGenerales,#componentesAlmacenamiento,#InspMantLimp,#PruebaHermeticidad,#RepruebaGNV,#RepruebaGNC,#FichaTecnicaCL,#PruebaGLP,#InspeccionTanqueGnl,#fichaTecnicaTanqueGlp").change(function () {
        if ($('#datosGenerales').is(":checked") || $('#componentesAlmacenamiento').is(":checked") || 
            $('#InspMantLimp').is(":checked") || $('#PruebaHermeticidad').is(":checked") || 
            $('#RepruebaGNV').is(":checked")  || $('#PruebaGLP').is(":checked")||
			$('#RepruebaGNC').is(":checked")  || $('#InspeccionTanqueGnl').is(":checked") ||
			$('#FichaTecnicaCL').is(":checked") || $('#fichaTecnicaTanqueGlp').is(":checked")) {

            $("#btnExportarExcel").prop("disabled", false);
            $("#btnExportarExcel").removeClass("btn_disable");

        } else {
            $("#btnExportarExcel").prop("disabled", true);
            $("#btnExportarExcel").addClass("btn_disable");
        }
    });

    $('body').on('click', '#InspMantLimp,#PruebaHermeticidad,#RepruebaGNV,#RepruebaGNC,#PruebaGLP,#FichaTecnicaCL,#InspeccionTanqueGnl,#fichaTecnicaTanqueGlp',function(){
        
        var cadena= $(this).attr("value");
        if(this.checked == true){       
            $("#datosGenerales").prop("disabled", true);
            $("#componentesAlmacenamiento").prop("disabled", true);     

            if( !listaPruebas.includes(cadena) ){
            listaPruebas.push(cadena);
            }

        }else if(this.checked == false){
            if(validaCheckBox() == true){
                $("#datosGenerales").prop("disabled", false);
                $("#componentesAlmacenamiento").prop("disabled", false); 
            } 
            var index = listaPruebas.indexOf(cadena);
            listaPruebas.splice(index, 1);
        }

        console.log(listaPruebas);
    });

    $('body').on('click', '#datosGenerales,#componentesAlmacenamiento',function(){
        
        if(this.checked == true){       
            $("#InspMantLimp").prop("disabled", true);
            $("#PruebaHermeticidad").prop("disabled", true);   
            $("#RepruebaGNV").prop("disabled", true);
			$("#RepruebaGNC").prop("disabled", true);
			$('#PruebaGLP').prop("disabled", true);
			$("#InspeccionTanqueGnl").prop("disabled", true);   
			$("#FichaTecnicaCL").prop("disabled", true);
        }else if(this.checked == false){
            if(validaCheckBox2() == true){
                $("#InspMantLimp").prop("disabled", false);
                $("#PruebaHermeticidad").prop("disabled", false);   
                $("#RepruebaGNV").prop("disabled", false); 
				$("#RepruebaGNC").prop("disabled", false);
                $('#PruebaGLP').prop("disabled", false);
				$("#InspeccionTanqueGnl").prop("disabled", false);
				$("#FichaTecnicaCL").prop("disabled", false);

            } 
        }
    });

    $("#btnExportarExcel").click(function(){
        exportarExcel.tipo();
        console.log(listaPruebas);
        listaPruebas = [];
    });
    $("#btnCancelarExportarExcel").click(function(){
        $("#dialogExportarExcel").dialog('close');
    });
});

function validaCheckBox(){
    var InspMantLimp = $('#InspMantLimp').is(":checked") ? 1 : 0;
    var PruebaHermeticidad = $('#PruebaHermeticidad').is(":checked") ? 1 : 0;
    var RepruebaGNV = $('#RepruebaGNV').is(":checked") ? 1 : 0;
	var RepruebaGNC = $('#RepruebaGNC').is(":checked") ? 1 : 0;
    var PruebaGLP = $('#PruebaGLP').is(":checked") ? 1 : 0;
	var InspeccionTanqueGnl = $('#InspeccionTanqueGnl').is(":checked") ? 1 : 0;
	var FichaTecnicaCL = $('#FichaTecnicaCL').is(":checked") ? 1 : 0;

    if(InspMantLimp === 1)
        return false;
    if(PruebaHermeticidad === 1)
        return false;
    if(RepruebaGNV === 1)
        return false;
    if(RepruebaGNC === 1)
        return false;
    if(PruebaGLP === 1)
        return false;
    if(FichaTecnicaCL === 1)
        return false;
    if(InspeccionTanqueGnl === 1)
        return false;
    return true;
}

function validaCheckBox2(){
    var datosGenerales = $('#datosGenerales').is(":checked") ? 1 : 0;
    var componentesAlmacenamiento = $('#componentesAlmacenamiento').is(":checked") ? 1 : 0;

    if(datosGenerales === 1)
        return false;
    if(componentesAlmacenamiento === 1)
        return false;
    return true;
}

function pasarDato(dato, fechaD){
    tipoRevisionSolicitud = dato;
    
	if(fechaD === 1 && $("#cmbEstado").val() == 'FP'){
        tipoRevisionSolicitud = 2;
    }
	
    if(fechaD === 1 && $("#cmbEstado").val() == 'SSA'){
        tipoRevisionSolicitud = 5;
    }
	
	if(fechaD === 2 && $("#cmbEstado").val() == 'FP'){
        tipoRevisionSolicitud = 3;
    }
	
    if(fechaD === 2 && $("#cmbEstado").val() == 'SSA'){
        tipoRevisionSolicitud = 6;
    }
    // if(dato == 3){
    //     $("#InspMantLimp").prop("disabled", true);
    //     $("#PruebaHermeticidad").prop("disabled", true); 
    //     $("#PruebaGLP").prop("disabled", true);
    // }
    // if(dato == 4){
    //     $("#InspMantLimp").prop("disabled", true);
    //     $("#PruebaHermeticidad").prop("disabled", true); 
    //     $("#RepruebaGNV").prop("disabled", true);
    // }
}

function formattedDate(d = new Date) {
    let day = String(d.getDate());
    let month = String(d.getMonth() + 1);
    const year = String(d.getFullYear());

    if (day.length < 2) day = '0' + day;
    if (month.length < 2) month = '0' + month;

    return `${day}/${month}/${year}`;
}