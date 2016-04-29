var mantDatosEmpresa = ( function(){
	/******************Datos empresa**********************************/
	function iniciarTabs(){
		$("#menuCircular").circularTab();				
		$("#menuCircular li").click(function() {							
			//funcion personalizada
			idTab = $(this).attr("data-step");
			if(idTab=="mcircula_panel2"){				
				direccionEmpresa.procesarGrid();
			}
			if(idTab=="mcircula_panel3"){				
				representanteLegal.procesarGrid();
			}						
		});
	}		
	function btnImportarSunat(){
		$("#new_de_btnImportarSunat").click(function(){
			importarDeSunat();
		});
	}
	function importarDeSunat(){
		var URL = baseURL + "pages/mantenimiento/empresaSupervisada/dialogBusquedaSunat";
		$.get(URL,{ index: 0 },function(data){
		    $("#impotarSunatContainer").html(data);
		});
	}		
	return {
		iniciarTabs: iniciarTabs,
		btnImportarSunat: btnImportarSunat
	};		
})();

var direccionEmpresa = ( function(){
//	var listaDirecciones = [ {tipoDireccion: "tipoDireccion", direccion: "direccion", telefono: "telefono", fax: "fax"}];	
	function procesarGrid(){			
		$("#new_dd_gridContenedor").html("");
		var grid = $("<table>", { "id" : "gridDireccionesEmpresa" });
//	    var pager = $("<div>", {"id" : "paginacionSunat" });
	    $("#new_dd_gridContenedor").append(grid); //.append(pager);    
	    var nombres = [ 'Tipo Dirección','Dirección', 'Departamento', 'Provincia', 'Distrito'];
	    var columnas = [ 
	      {
	        name : "descripcionTipoDireccion",
	        width : 100,
	        sortable : false,
	        hidden: false,
	        align : "center"
//	        formatter: formaterRuc
	      },
	      {
		    name : "direccionCompleta",
		    width : 200,
		    sortable : false,
		    align : "left"
		  },
		  {
	    	name : "nombreDepartamento",
	        width : 100,
	        sortable : false,
	        align : "center"
		  }, 
		  {
	    	name : "nombreProvincia",
	        width : 100,
	        sortable : false,
	        align : "center"
		  },
		  {
	    	name : "nombreDistrito",
	        width : 100,
	        sortable : false,
	        align : "center"
		  }
	    ];
	    
//	    postData = $("#siguoUniMedSearch_form").serialize();
//	    postData = {
//	    	nombre: $("#snt_txtCampo").val()	    	
//	    };
	    
	    grid.jqGrid({    	
	        url: baseURL + "pages/mantenimiento/empresaSupervisada/findNewDireccionesEmpresa",
			datatype: "json",
//			data: listaDirecciones,
//			postData: postData,
			rownumbers : true,
	        hidegrid : false,
//	        rowNum : 10,
//	        pager : "#paginacionSunat",
//	        toppager: true,
//	        toppagerOnly: true,	        
	        emptyrecords : "No se encontraron resultados",
	        loadtext : "Cargando",
	        colNames : nombres,
	        colModel : columnas,
	        height: "auto",
	        width: "900",
	        scrollOffset: 0,
	        viewrecords : true,
	        caption : "Direcciones Empresa",
//	        autowidth: true,
	        rowattr: function (row) {
	            if (row.activo === "NO") {
	            	return {"class": "disabled-row"};
	            } 
	        },
	        onSelectRow: function(rowid, status) {
	            grid.resetSelection();
	        },
	        onRightClickRow: function(rowid, iRow, iCol, e){
	        	$('#linkVerDireccion').attr('onClick', "direccionEmpresa.verDireccionEmpresa("+rowid+")");
	        	$("#linkEditarDireccion").attr('onClick', "direccionEmpresa.editarDireccionEmpresa("+rowid+")");
	        },
	        jsonReader : {
	            root : "filas", //la lista de registros a mostrar en el grid
	            page : "pagina", //la pagina actual
	            total : "total", //total de paginas
	            records : "registros", //numero total de registros
	            repeatitems : false,
	            id : "id"
	        },        
			loadComplete: function(data){
				$('#contextMenuDireccionEmpresa').parent().remove();
				$('#new_dd_divContextMenu').html(
					 "<ul id='contextMenuDireccionEmpresa'>"
						+"<li> <a id='linkVerDireccion' data-icon='ui-icon-search' title='Ver Dirección'>Ver</a> </li>"
	        			+"<li> <a id='linkEditarDireccion' data-icon='ui-icon-pencil' title='Editar Dirección'>Editar</a></li>"        			
	        		 +"</ul>");
				$('#contextMenuDireccionEmpresa').puicontextmenu({  
			    	   target:$('#gridDireccionesEmpresa')  
			    });
			}          
	    });	
	}	
	function btnAgregarDireccion(){
		$("#new_dd_btnAgregarDireccion").click(function(){
			$data = $("#formNuevaDireccionEmpresaSupervisada").serialize();
			$.post(baseURL  + "pages/mantenimiento/empresaSupervisada/newAgregarDireccion", $data , function(data) {
				if (data.resultado === 0) {
//					mensajeGrowl("info", "Registro ingresado correctamente", "");
					procesarGrid();
					limpiar();						
				} else {
//					mensajeGrowl("error", "Error", data.mensaje);
				}
			});
		});		
	}
	function btnEditarDireccion(){
		$("#new_dd_btnEditarAgencia").click(function(){
			$data = $("#formNuevaDireccionEmpresaSupervisada").serialize();
			$.post(baseURL  + "pages/mantenimiento/empresaSupervisada/edtEditarDireccion", $data , function(data) {
				if (data.resultado === 0) {
//					mensajeGrowl("info", "Registro ingresado correctamente", "");
					procesarGrid();
					limpiar();
					botonesBusqueda();
				} else {
//					mensajeGrowl("error", "Error", data.mensaje);
				}
			});
		});		
	}
	function btnLimpiarDireccion(){
		$("#new_dd_btnLimpiarAgencia").click(function(){
			limpiar();
		});
	}
	function combosDirecciones(){
		$("#new_dd_cmbDepartamentos").change(function(){
			$("#new_dd_cmbDepartamentos option:selected" ).each(function() {		      
		      $("#new_dd_departamento").val($( this ).text()); 
		    });
		});
		$("#new_dd_cmbProvincias").change(function(){
			$("#new_dd_cmbProvincias option:selected" ).each(function() {		      
		      $("#new_dd_provincia").val($( this ).text()); 
		    });
		});
		$("#new_dd_cmbDistritos").change(function(){
			$("#new_dd_cmbDistritos option:selected" ).each(function() {		      
		      $("#new_dd_distrito").val($( this ).text()); 
		    });
		});
		$("#new_dd_cmbTipoAgencia").change(function(){
			$("#new_dd_cmbTipoAgencia option:selected" ).each(function() {		      
		      $("#new_dd_descripcionTipoDireccion").val($( this ).text()); 
		    });
		});
		$("#new_dd_cmbTipoVia").change(function(){
			$("#new_dd_cmbTipoVia option:selected" ).each(function() {		      
		      $("#new_dd_tipoVia").val($( this ).text()); 
		    });
		});
	}
	function verDireccionEmpresa(indexDireccion){
		$data = { indexDireccion: indexDireccion };
		$.post(baseURL  + "pages/mantenimiento/empresaSupervisada/verCargarEdicionDireccion", $data , function(data) {
			if (data.resultado === 0) {
//				mensajeGrowl("info", "Registro ingresado correctamente", "");
				$("#view_dd_indexDireccion").val(1);
				cargarDireccion(data.direccion);
				botonesVer();
				deshabilitarCampos();
			} else {
//				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	function editarDireccionEmpresa(indexDireccion){
		$data = { indexDireccion: indexDireccion };
		$.post(baseURL  + "pages/mantenimiento/empresaSupervisada/edtCargarEdicionDireccion", $data , function(data) {
			if (data.resultado === 0) {
//				mensajeGrowl("info", "Registro ingresado correctamente", "");
				$("#edit_dd_indexDireccion").val(1);
				cargarDireccion(data.direccion);
				botonesEditar();				
			} else {
//				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	function botonesVer(){
		$("#new_dd_btnAgregarDireccion").hide();
		$("#new_dd_btnEditarAgencia").hide();		
	}
	function botonesEditar(){
		$("#new_dd_btnAgregarDireccion").hide();
		$("#new_dd_btnEditarAgencia").show();		
	}
	function botonesBusqueda(){
		$("#new_dd_btnAgregarDireccion").show();
		$("#new_dd_btnEditarAgencia").hide();		
	}
	function cargarDireccion(direccion){		
		$("#new_dd_descripcionTipoDireccion").val(direccion.descripcionTipoDireccion);
		$("#new_dd_cmbTipoAgencia").val(direccion.codigoTipoDireccion);
//		$("#new_dd_cmbTipoAgencia").trigger("change");
		$("#new_dd_departamento").val(direccion.nombreDepartamento);
		$("#new_dd_cmbDepartamentos").val(direccion.idDepartamento);
		$("#new_dd_provincia").val(direccion.nombreProvincia);
		$("#new_dd_cmbProvincias").val(direccion.idProvincia);
		$("#new_dd_departamento").val(direccion.nombreDepartamento);
		$("#new_dd_distrito").val(direccion.nombreDistrito);
		$("#new_dd_cmbDistritos").val(direccion.idDistrito);
		$("#new_dd_tipoVia").val(direccion.descripcionTipoVia);
		$("#new_dd_cmbTipoVia").val(direccion.tipoVia);
		$("#new_dd_txtDescripcionVia").val(direccion.nombreVia);
		$("#new_dd_txtNumeroVia").val(direccion.numeroVia);
		$("#new_dd_txtInterior").val(direccion.interior);
		$("#new_dd_txtManzana").val(direccion.manzana);
		$("#new_dd_txtLote").val(direccion.lote);
		$("#new_dd_txtKilometro").val(direccion.kilometro);
		$("#new_dd_txtBlockChalet").val(direccion.blockChalet);
		$("#new_dd_txtEtapa").val(direccion.etapa);
		$("#new_dd_txtUrbanizacion").val(direccion.urbanizacion);
		$("#new_dd_txtReferencia").val(direccion.referencia);
		$("#new_dd_txtDireccionCompleta").val(direccion.direccionCompleta);
		$("#new_dd_txtTelefonoAgencia").val("");
		$("#new_dd_txtFaxAgencia").val("");		
	}
	function deshabilitarCampos(){
		$("#formNuevaDireccionEmpresaSupervisada input[type=text]").each(function( index ) {
			  $(this).attr('disabled','disabled');
		});
		$("#formNuevaDireccionEmpresaSupervisada select").each(function( index ) {
			  $(this).attr('disabled','disabled');
		});		
	}
	function habilitarCampos(){
		$("#formNuevaDireccionEmpresaSupervisada input[type=text]").each(function( index ) {
			  $(this).removeAttr('disabled');
		});
		$("#formNuevaDireccionEmpresaSupervisada select").each(function( index ) {
			  $(this).removeAttr('disabled');
		});		
	}
	
	function limpiar(){
		$editar = $("#edit_dd_indexDireccion").val();
		$ver = $("#view_dd_indexDireccion").val();
		//editando
		if($editar!=""){
			$("#edit_dd_indexDireccion").val("");
			limpiarCampos();
			botonesBusqueda();
		}else{
			//viendo detalle
			if($ver!=""){
				$("#view_dd_indexDireccion").val("");
				limpiarCampos();
				botonesBusqueda();
				habilitarCampos();
			}else{
				//buscando
				limpiarCampos();
			}
		}		
	}
	function limpiarCampos(){
		$("#formNuevaDireccionEmpresaSupervisada input[type=text]").each(function( index ) {
			  $(this).val("");
		});
		$("#formNuevaDireccionEmpresaSupervisada select").each(function( index ) {
			  $(this).val("");
			  $(this).trigger("change");
		});
		$("#edit_dd_indexDireccion").val("");
		$("#view_dd_indexDireccion").val("");
	}
	return {	
		procesarGrid: procesarGrid,
		btnAgregarDireccion: btnAgregarDireccion,
		btnEditarDireccion: btnEditarDireccion,
		combosDirecciones: combosDirecciones,
		verDireccionEmpresa: verDireccionEmpresa,
		editarDireccionEmpresa: editarDireccionEmpresa,
		btnLimpiarDireccion: btnLimpiarDireccion
	};		
})();


var representanteLegal = ( function(){
	function procesarGrid(){			
		$("#new_drl_gridContenedor").html("");
		var grid = $("<table>", { "id" : "gridRepresentante" });
//	    var pager = $("<div>", {"id" : "paginacionSunat" });
	    $("#new_drl_gridContenedor").append(grid); //.append(pager);    
	    var nombres = [ 'Nombre Completo','Correo', 'Telefono', 'Tipo Documento', 'Numero Documento'];
	    var columnas = [ 
	      {
	        name : "nombreCompleto",
	        width : 100,
	        sortable : false,
	        hidden: false,
	        align : "center"
//	        formatter: formaterRuc
	      },
	      {
		    name : "representante.correo",
		    width : 200,
		    sortable : false,
		    align : "left"
		  },
		  {
	    	name : "representante.telefono",
	        width : 100,
	        sortable : false,
	        align : "center"
		  }, 
		  {
	    	name : "descripcionTipoIdentificacion",
	        width : 100,
	        sortable : false,
	        align : "center"
		  },
		  {
	    	name : "representante.numeroIdentificacion",
	        width : 100,
	        sortable : false,
	        align : "center"
		  }
	    ];
	    
//	    postData = $("#siguoUniMedSearch_form").serialize();
//	    postData = {
//	    	nombre: $("#snt_txtCampo").val()	    	
//	    };
	    
	    grid.jqGrid({    	
	        url: baseURL + "pages/mantenimiento/empresaSupervisada/findNewRepresentantesEmpresa",
			datatype: "json",
//			data: listaDirecciones,
//			postData: postData,
			rownumbers : true,
	        hidegrid : false,
//	        rowNum : 10,
//	        pager : "#paginacionSunat",
//	        toppager: true,
//	        toppagerOnly: true,	        
	        emptyrecords : "No se encontraron resultados",
	        loadtext : "Cargando",
	        colNames : nombres,
	        colModel : columnas,
	        height: "auto",
	        width: "900",
	        scrollOffset: 0,
	        viewrecords : true,
	        caption : "Representantes Legales",
//	        autowidth: true,
	        rowattr: function (row) {
	            if (row.activo === "NO") {
	            	return {"class": "disabled-row"};
	            } 
	        },
	        onSelectRow: function(rowid, status) {
	            grid.resetSelection();
	        },
	        onRightClickRow: function(rowid, iRow, iCol, e){
	        	$('#linkVerRepresentante').attr('onClick', "representanteLegal.verRepresentante("+rowid+")");
	        	$("#linkEditarRepresentante").attr('onClick', "representanteLegal.editarRepresentante("+rowid+")");
	        },
	        jsonReader : {
	            root : "filas", //la lista de registros a mostrar en el grid
	            page : "pagina", //la pagina actual
	            total : "total", //total de paginas
	            records : "registros", //numero total de registros
	            repeatitems : false,
	            id : "id"
	        },        
			loadComplete: function(data){
				$('#contextMenuRepresentantes').parent().remove();
				$('#new_drl_divContextMenu').html(
					 "<ul id='contextMenuRepresentantes'>"
						+"<li> <a id='linkVerRepresentante' data-icon='ui-icon-search' title='Ver Representante'>Ver</a> </li>"
	        			+"<li> <a id='linkEditarRepresentante' data-icon='ui-icon-pencil' title='Editar Representante'>Editar</a></li>"        			
	        		 +"</ul>");
				$('#contextMenuRepresentantes').puicontextmenu({  
			    	   target:$('#gridRepresentante')  
			    });
			}          
	    });	
	}
	function btnLimpiarRepresentante(){
		$("#new_drl_btnLimpiarRepresentante").click(function(){
			limpiar();
		});
	}
	function limpiar(){
		$editar = $("#edit_drl_indexRepresentante").val();
		$ver = $("#view_drl_indexRepresentante").val();
		//editando
		if($editar!=""){
			$("#edit_drl_indexRepresentante").val("");
			limpiarCampos();
			botonesBusqueda();
		}else{
			//viendo detalle
			if($ver!=""){
				$("#view_drl_indexRepresentante").val("");
				limpiarCampos();
				botonesBusqueda();
				habilitarCampos();
			}else{
				//buscando
				limpiarCampos();
			}
		}	
	}
	function limpiarCampos(){
		$("#formNuevoRepresentanteEmpresaSupervisada input[type=text]").each(function( index ) {
			  $(this).val("");
		});
		$("#formNuevoRepresentanteEmpresaSupervisada select").each(function( index ) {
			  $(this).val("");
			  $(this).trigger("change");
		});
		$("#edit_drl_indexRepresentante").val("");
		$("#view_drl_indexRepresentante").val("");
	}	
	function habilitarCampos(){
		$("#formNuevoRepresentanteEmpresaSupervisada input[type=text]").each(function( index ) {
			  $(this).removeAttr('disabled');
		});
		$("#formNuevoRepresentanteEmpresaSupervisada select").each(function( index ) {
			  $(this).removeAttr('disabled');
		});
	}
	function deshabilitarCampos(){
		$("#formNuevoRepresentanteEmpresaSupervisada input[type=text]").each(function( index ) {
			  $(this).attr('disabled','disabled');
		});
		$("#formNuevoRepresentanteEmpresaSupervisada select").each(function( index ) {
			  $(this).attr('disabled','disabled');
		});
	}
	function btnAgregarRepresentante(){
		$("#new_drl_btnAgregarRepresentante").click(function(){
			$data = $("#formNuevoRepresentanteEmpresaSupervisada").serialize();
			$.post(baseURL  + "pages/mantenimiento/empresaSupervisada/newAgregarRepresentante", $data , function(data) {
				if (data.resultado === 0) {
//					mensajeGrowl("info", "Registro ingresado correctamente", "");
					procesarGrid();
					limpiar();						
				} else {
//					mensajeGrowl("error", "Error", data.mensaje);
				}
			});			
		});		
	}
	function btnEditarRepresentante(){
		$("#new_drl_btnEditarRepresentante").click(function(){
			$data = $("#formNuevoRepresentanteEmpresaSupervisada").serialize();
			$.post(baseURL  + "pages/mantenimiento/empresaSupervisada/edtEditarRepresentante", $data , function(data) {
				if (data.resultado === 0) {
//					mensajeGrowl("info", "Registro ingresado correctamente", "");
					procesarGrid();
					limpiar();
					botonesBusqueda();
				} else {
//					mensajeGrowl("error", "Error", data.mensaje);
				}
			});
		});		
	}	
	function combosRepresentante(){
		$("#new_drl_cmbTipoDocumento").change(function(){
			$("#new_drl_cmbTipoDocumento option:selected" ).each(function() {		      
		      $("#new_drl_descripcionTipoDocumento").val($( this ).text()); 
		    });
		});		
	}
	
	function verRepresentante(indexRepresentante){
		$data = { indexRepresentante: indexRepresentante };
		$.ajax({
		  type: "POST",
		  url: baseURL  + "pages/mantenimiento/empresaSupervisada/verCargarEdicionRepresentante",
		  data: $data,
		  success:  function(data) {
						if (data.resultado === 0) {
		//					mensajeGrowl("info", "Registro ingresado correctamente", "");
							$("#view_drl_indexRepresentante").val(1);
							cargarRepresentante(data.representante);
							botonesVer();
							deshabilitarCampos();
						} else {
		//					mensajeGrowl("error", "Error", data.mensaje);
						}
					}
//		,
//		 global: false
					
//		,
//		  dataType: dataType
		});
//		$.post(baseURL  + "pages/mantenimiento/empresaSupervisada/verCargarEdicionRepresentante", $data , );
	}
	
	function editarRepresentante(indexRepresentante){
		$data = { indexRepresentante: indexRepresentante };
		$.post(baseURL  + "pages/mantenimiento/empresaSupervisada/edtCargarEdicionRepresentante", $data , function(data) {
			if (data.resultado === 0) {
//				mensajeGrowl("info", "Registro ingresado correctamente", "");
				$("#edit_drl_indexRepresentante").val(1);
				cargarRepresentante(data.representante);
				botonesEditar();				
			} else {
//				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	
	function cargarRepresentante(rep){
		$("#new_drl_descripcionTipoDocumento").val(rep.descripcionTipoIdentificacion);
		$("#new_drl_cmbTipoDocumento").val(rep.codigoTipoIdentificacion);
		$("#new_drl_txtNumeroDocumento").val(rep.representante.numeroIdentificacion);
		$("#new_drl_txtApellidoPaterno").val(rep.representante.apellidoPaterno);
		$("#new_drl_txtApellidoMaterno").val(rep.representante.apellidoMaterno);
		$("#new_drl_txtNombres").val(rep.representante.nombre);
		$("#new_drl_txtCorreo").val(rep.representante.correo);
		$("#new_drl_txtTelefono").val(rep.representante.telefono);
		$("#new_drl_txtCargo").val(rep.representante.cargo);
		$("#new_drl_txtNacionalidad").val(rep.representante.nacionalidad);		
	}
	
	function botonesEditar(){
		$("#new_drl_btnAgregarRepresentante").hide();
		$("#new_drl_btnEditarRepresentante").show();		
	}
	
	function botonesBusqueda(){
		$("#new_drl_btnAgregarRepresentante").show();
		$("#new_drl_btnEditarRepresentante").hide();		
	}
	
	function botonesVer(){
		$("#new_drl_btnAgregarRepresentante").hide();
		$("#new_drl_btnEditarRepresentante").hide();		
	}
	
//	function bloqueo(){
//		$(document).ajaxStop(function(){
//			$.unblockUI();
//		});
//		$(document).ajaxStart(function(){
//			$.blockUI();
//		});		
//	}
		
	return {	
		procesarGrid: procesarGrid,
		btnLimpiarRepresentante: btnLimpiarRepresentante,
		btnAgregarRepresentante: btnAgregarRepresentante,
		btnEditarRepresentante: btnEditarRepresentante,
		combosRepresentante: combosRepresentante,
		verRepresentante: verRepresentante,
		editarRepresentante: editarRepresentante
//		bloqueo: bloqueo
	};		
})();

$(function(){
	mantDatosEmpresa.iniciarTabs();	
	mantDatosEmpresa.btnImportarSunat();
	direccionEmpresa.procesarGrid();
	direccionEmpresa.btnAgregarDireccion();
	direccionEmpresa.btnEditarDireccion();
	direccionEmpresa.btnLimpiarDireccion();
	direccionEmpresa.combosDirecciones();		
	representanteLegal.procesarGrid();
	representanteLegal.btnLimpiarRepresentante();
	representanteLegal.btnAgregarRepresentante();
	representanteLegal.btnEditarRepresentante();
	representanteLegal.combosRepresentante();
//	representanteLegal.bloqueo();
});
