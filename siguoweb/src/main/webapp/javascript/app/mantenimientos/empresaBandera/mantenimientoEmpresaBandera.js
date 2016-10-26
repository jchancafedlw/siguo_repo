var mantEmpresaBandera = (function(){ 
	 function inicio(){
		$("#txtRUCEB").alphanum(constant.valida.alphanum.numeros);
		 $("#txtRazonSocialEB").alphanum(constant.valida.alphanum.alfanumerico);
			
		$('#btnBuscarEmpresaBandera').click(function() {
			mantEmpresaBandera.procesarMantGridEmpresaBandera($('#tipoMantEmpresaBandera').val(), null);
		});
		
		$('#cmbDepartamentoEB').change(function() { 
			mantEmpresaBandera.cargarProvincias();
		});
		
		$('#cmbProvinciaEB').change(function() { 
			mantEmpresaBandera.cargarDistritos();
		});
		
		$(document).ready(function() {
			mantEmpresaBandera.cargarProvincias();
			$('#cmbProvinciaEB').val($('#idProvinciaEmpresaBandera').val());
			mantEmpresaBandera.cargarDistritos();
			$('#cmbDistritoEB').val($('#idDistritoEmpresaBandera').val());
			
			var idEmpresaBandera=null;
			if($('#tipoMantEmpresaBandera').val()!='insertar'){
				idEmpresaBandera=$('#idEmpresaBanderaMant').val();
			}
			mantEmpresaBandera.procesarMantGridEmpresaBandera($('#tipoMantEmpresaBandera').val(), idEmpresaBandera);
		});	
	 }
	
	function validarMantActualizarEmpresaBandera (rowid){
		confirmer.open("¿Ud. est&aacute; seguro de asociar Empresa Bandera?","mantEmpresaBandera.procesarMantActualizarEmpresaBandera('"+rowid+"')");
	}
	
	function procesarMantActualizarEmpresaBandera (rowid){
		var idUnidSupEmprBanderaMant=null; 
		var row=$('#gridMantEmpresaBandera').jqGrid("getRowData",rowid);
		var idEmpresaBandera=row.idEmpresaBandera;
		var idUnidadSupervisada=$('#idUnidadSupervisadaMantEmpresaBandera').val();
		var estado=constant.estado.activo;		
		if($('#tipoMantEmpresaBandera').val()=='modificar'){
			idUnidSupEmprBanderaMant=$('#idUnidSupEmprBanderaMant').val();
		}
		
	    $.ajax({
	        url:baseURL + "pages/empresaBandera/actualizarEmpresaBandera",
	        type:'post',
	        async:false,
	        data:{
	        	"idEmpresaBandera.idEmpresaBandera": idEmpresaBandera,	        	
	        	idUnidadSupervisada: idUnidadSupervisada,
	        	idUnidSupEmprBandera: idUnidSupEmprBanderaMant,
	        	estado: estado
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                empresaBandera.procesarGridEmpresaBandera();
	                $('#dialogMantenimientoEmpresaBandera').dialog('close');
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    }); 
	}
	
	function procesarMantGridEmpresaBandera(accion, idEmpresaBandera){				
	    var nombres = ['idEmpresaBandera', 'idUnidadSupervisada','Raz&oacute;n Social','R.U.C.','Direcci&oacute;n','Representante Legal','Tel&eacute;fono'];
	    var columnas = [
	        { name : "idEmpresaBandera", width : 20, sortable : false, hidden: true, align : "center" },
		    { name : "idUnidadSupervisada", width : 20, sortable : false, hidden: true, align : "center" },
	        { name : "rzonScial", width : 250, sortable : false, hidden: false, align : "left"},
	        { name : "ruc", width : 80, sortable : false, hidden: false, align : "left"},
	        { name : "direccion", width : 360, sortable : false, hidden: false, align : "left"},
	        { name : "rprsntnteLgalNombre", width : 250, sortable : false, hidden: false, align : "left" },
	        { name : "telefono", width : 70, sortable : false, hidden: false, align : "left" }
	  	];
	    
	    var nombreGrid="MantEmpresaBandera";
	    var url = "/siguoweb/pages/empresaBandera/listarEmpresaBandera";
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
            	idUnidadSupervisada: $('#idUnidadSupervisadaMantEmpresaBandera').val(),
            	idEmpresaBandera: idEmpresaBandera,
            	rzonScial: $('#txtRazonSocialEB').val(),
            	ruc: $('#txtRUCEB').val(),
            	'departamento.idDepartamento': $('#cmbDepartamentoEB').val(),
            	'provincia.idProvincia':$('#cmbProvinciaEB').val(),
            	'distrito.idDistrito':$('#cmbDistritoEB').val(),
            	accion: accion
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
            caption: "Listado de Empresas Banderas",
            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "idEmpresaBandera" },
            onSelectRow: function(rowid, status) {
                //grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkSeleccionMantEmpresaBandera').attr('onClick', 'mantEmpresaBandera.validarMantActualizarEmpresaBandera("'+rowid+'")');
                
                if($('#divEnlaceTagSeleccionMantEmpresaBandera input').html()!=null){
                    $('#contextMantMenuEmpresaBandera li a[value="MO-MANTEMPRESABANDERA"]').html($('#divEnlaceTagSeleccionMantEmpresaBandera').html());
                } else {  
                    $('#contextMantMenuEmpresaBandera li a[value="MO-MANTEMPRESABANDERA"]').remove();
                }
            },
            loadComplete: function(data){
            	if(accion!='consultar'){
	            	$('#contextMantMenuEmpresaBandera').parent().css('opacity',1);
	            	$('#contextMantMenuEmpresaBandera').parent().remove();
	            	if($('#tipo').val()!='CO'){
		                $('#divContextMantMenuEmpresaBandera').html("<ul id='contextMantMenuEmpresaBandera'>"
		                		+"<li><a value='MO-MANTEMPRESABANDERA'></a></li>"            			
		                    + "</ul>");
	            	}
	                $('#contextMantMenuEmpresaBandera').puicontextmenu({
	                    target: $('#grid'+nombreGrid)
	                });
            	}
            }
        });
	} 
	
	function cargarProvincias(){
		$.ajax({
            url:baseURL+"pages/empresaBandera/findProvincias", 
            type:'get',
            async:false,
            data:{
            	idDepartamento : $('#cmbDepartamentoEB').val()
            },
            beforeSend:muestraLoading,
            success:function(data){  
            	ocultaLoading();
            	var html = '<option value="">--Seleccione--</option>';
    			var len = data.length;				
    			for (var i=0;i<len;i++) {
    				html += '<option value="' + data[i].idProvincia + '">' + data[i].nombre + '</option>';
    			}
    			html += '</option>';
    			$('#cmbProvinciaEB').html(html);
    			html = '<option value="">--Seleccione--</option>';
    			$('#cmbDistritoEB').html(html);
            },
	        error:errorAjax
		});	
	}
	
	function cargarDistritos(){
		$.ajax({
            url:baseURL+"pages/empresaBandera/findDistritos", 
            type:'get',
            async:false,
            data:{
            	idDepartamento : $("#cmbDepartamentoEB").val(),
    			idProvincia : $("#cmbProvinciaEB").val()
            },
            beforeSend:muestraLoading,
            success:function(data){  
            	ocultaLoading();
            	var html = '<option value="">--Seleccione--</option>';
    			var len = data.length;
    			for ( var i = 0; i < len; i++) {
    				html += '<option value="' + data[i].idDistrito + '">'
    						+ data[i].nombre + '</option>';
    			}
    			html += '</option>';
    			$('#cmbDistritoEB').html(html);
            },
	        error:errorAjax
		});	
	}
	return {
		inicio:inicio,
		validarMantActualizarEmpresaBandera:validarMantActualizarEmpresaBandera,
		procesarMantActualizarEmpresaBandera:procesarMantActualizarEmpresaBandera,
		procesarMantGridEmpresaBandera:procesarMantGridEmpresaBandera,
		cargarProvincias:cargarProvincias,
		cargarDistritos:cargarDistritos
	};		
})();
$(function(){	
	confirmer.start();
	boton.closeDialog();
	mantEmpresaBandera.inicio();
});