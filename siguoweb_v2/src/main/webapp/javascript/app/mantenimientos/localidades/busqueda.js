//var baseURL="/siguoweb/";

$(function(){
	$('#btnMostrarBusquedaAvanzada').click(function() {  
    	$('#dlgBusquedaAvanzada').dialog('open');
    });
    $('#btnBuscarLocalidadesSimple').click(function(){ 
    	var postData = {
			nombreLocalidad: $("#txtNombreLocalidadSimple").val(),
			guardarFiltro: true
    	};
		procesarGrid(postData);
    });
    $('#btnRegresar').click(function() {
		window.location.href = baseURL + 'pages/principalController/principal1';
	});
    dialogBusquedaAvanzada();
    busquedaPorFiltroAnterior();
});

function busquedaPorFiltroAnterior(){
	$.get(baseURL  + "pages/mantenimiento/localidad/obtenerFiltro", null, function(data) {
		if (data.resultado === 0) {
			var postData = {
				nombreLocalidad: data.filtro.nombre,
				codigoDepartamento: data.filtro.idDepartamento,
				codigoProvincia: data.filtro.idProvincia,
				codigoDistrito: data.filtro.idDistrito,
				guardarFiltro: false
	    	};
			procesarGrid(postData);
		} 
	});
}

function dialogBusquedaAvanzada(){
	$('#dlgBusquedaAvanzada').dialog({ 
		resizable: false,
		draggable: false,
		autoOpen: false,
		height: "auto",
		dialogClass: 'dialog',
        modal: true,
        open: function( event, ui ) { 
        	$('#cmbDepartamentos').val("");
        	var html = '<option value="">--Seleccione--</option>';
			$('#cmbProvincias').html(html);
			$('#cmbDistritos').html(html);
			$("#txtNombreLocalidadAvanzada").val('');
        } 
    });
	
	$('#btnBuscarLocalidadesAvanzada').click(function(){ 
    	var postData = {
			nombreLocalidad: $("#txtNombreLocalidadAvanzada").val(),
			codigoDepartamento: $('#cmbDepartamentos').val(),
			codigoProvincia: $('#cmbProvincias').val(),
			codigoDistrito: $('#cmbDistritos').val(),
			guardarFiltro: true
    	};
		procesarGrid(postData);
		$('#dlgBusquedaAvanzada').dialog('close');
    });
	
	$('#btnCerrarBusquedaAvanzada').click(function() { 
		$('#dlgBusquedaAvanzada').dialog('close');
    });
	
	$('#cmbDepartamentos').change(
		function() {
			$.getJSON(baseURL + "pages/mantenimiento/localidad/findProvincias", {
				codigoDepartamento : $(this).val(),
				ajax : 'true'
			}, function(data) {
				var html = '<option value="">--Seleccione--</option>';
				var len = data.length;
				for ( var i = 0; i < len; i++) {
					html += '<option value="' + data[i].codigoProvincia + '">'
							+ data[i].descripcion + '</option>';
				}
				html += '</option>';
				$('#cmbProvincias').html(html);
				html = '<option value="">--Seleccione--</option>';
				$('#cmbDistritos').html(html);
			});
	});
	$('#cmbProvincias').change(
		function() {
			$.getJSON(baseURL + "pages/mantenimiento/localidad/findDistritos", {
				codigoDepartamento : $("#cmbDepartamentos").val(),
				codigoProvincia : $(this).val(),
				ajax : 'true'
			}, function(data) {
				var html = '<option value="">--Seleccione--</option>';
				var len = data.length;
				for ( var i = 0; i < len; i++) {
					html += '<option value="' + data[i].codigoDistrito + '">'
							+ data[i].descripcion + '</option>';
				}
				html += '</option>';
				$('#cmbDistritos').html(html);
			});
	});
}

function procesarGrid(postData){
	$("#gridContenedor").html("");
	var grid = $("<table>", {
        "id" : "grid"
    });
    var pager = $("<div>", {
        "id" : "paginacion"
    });
    $("#gridContenedor").append(grid).append(pager);
    var nombres = ['DEPARTAMENTO','PROVINCIA','DISTRITO','LOCALIDAD','ACTIVO'];
    var columnas = [ 
	    {
	    	name : "nombreDepartamento",
	    	width : 150,
	    	sortable : false,
	    	hidden: false,
	    	align : "center"
	    },
        {
			name : "nombreProvincia",
			width : 150,
			sortable : false,
			hidden: false,
			align : "center"
        },
        {
        	name : "nombreDistrito",
        	width : 150,
        	sortable : false,
        	hidden: false,
        	align : "center"
        },
        {
        	name : "nombre",
        	width : 150,
        	sortable : false,
        	hidden: false,
        	align : "center"
  	  	},
  	  	{
        	name : "activo",
        	width : 100,
        	sortable : false,
        	hidden: true,
        	align : "center"
  	  	}
  	];
    grid.jqGrid({
        url: baseURL + "pages/mantenimiento/localidad/find",
		datatype: "json",
		postData: postData,
		rownumbers : true,
        hidegrid : false,
        rowNum : 10,
        pager : "#paginacion",
        toppager: true,
        toppagerOnly: true,
        emptyrecords : "No se encontraron resultados",
        loadtext : "Cargando",
        colNames : nombres,
        colModel : columnas,
        height: 261,//10*26+1
        scrollOffset: 0,
        viewrecords : true,
        caption : "",
        autowidth: true,
        rowattr: function (row) {
            if (row.activo === "NO") {
            	return {"class": "disabled-row"};
            } 
        },
        onSelectRow: function(rowid, status) {
            grid.resetSelection();
        },
        onRightClickRow: function(rowid, iRow, iCol, e){
        	$('#linkVerLocalidad').attr('href', baseURL + 'pages/mantenimiento/localidad/viewLocalidad?idLocalidad='+rowid);
        	$('#linkEditarLocalidad').attr('href', baseURL + 'pages/mantenimiento/localidad/editLocalidad?idLocalidad='+rowid);
        },
        jsonReader : {
            root : "filas", //la lista de registros a mostrar en el grid
            page : "pagina", //la pagina actual
            total : "total", //total de paginas
            records : "registros", //numero total de registros
            repeatitems : false,
            id : "idLocalidad"
        },        
		loadComplete: function(data){
			$('#contextMenu').parent().remove();
			$('#divContextMenu').html("<ul id='contextMenu'>"
					+"<li> <a id='linkVerLocalidad' data-icon='ui-icon-search' title='Ver Localidad'></a> </li>"
        			+"<li> <a id='linkEditarLocalidad' data-icon='ui-icon-pencil' title='Editar Localidad'></a></li>"
        		+"</ul>");
			$('#contextMenu').puicontextmenu({  
		    	   target:$('#grid')  
		    });
		}          
    });	
}
