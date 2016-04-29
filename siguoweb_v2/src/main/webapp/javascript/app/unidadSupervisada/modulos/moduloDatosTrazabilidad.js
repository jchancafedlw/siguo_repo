var moduloDatosTrazabilidad = (function() {
	// Private variables / properties
	
	function limpiarDatosTrazabilidad(condicion)
	{		
		//LimpiaDatosLocalVenta
		if(condicion=="LOCAL DE VENTA")
		{
			var arrayCheck = $("input:checkbox[name=chkTraza]");
			for(var x = 0; x < arrayCheck.length; x++){
				if (arrayCheck[x].id == "chkTraza1" && arrayCheck[x].checked) {
					eliminarEmpresaTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza2" && arrayCheck[x].checked) {
						eliminarUnidadSupervisadaTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza3" && arrayCheck[x].checked) {
					eliminarDatosTecnicosTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza4" && arrayCheck[x].checked) {
					eliminarRegistroHidrocaburosTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza5" && arrayCheck[x].checked) {
					eliminarPolizaTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza6" && arrayCheck[x].checked) {
					eliminarFotoTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza7" && arrayCheck[x].checked) {
					eliminarDocumentoTrazabilidad(this.id);
				}
				arrayCheck[x].checked = false;
			}
		}
		//LimpiaDatosTransporte
		if(condicion=="TRANSPORTE")
		{
								
			var arrayCheck = $("input:checkbox[name=chkTraza]");
			for(var x = 0; x < arrayCheck.length; x++){
				if (arrayCheck[x].id == "chkTraza1" && arrayCheck[x].checked) {
					eliminarEmpresaTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza2" && arrayCheck[x].checked) {
					eliminarUnidadSupervisadaTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza3" && arrayCheck[x].checked) {
					eliminarDatosTecnicosTransporteTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza4" && arrayCheck[x].checked) {
					eliminarAlmacenamientoTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza5" && arrayCheck[x].checked) {
					eliminarPlacaTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza6" && arrayCheck[x].checked) {
					eliminarRegistroHidrocaburosTrazabilidad(this.id);
				}

				if (arrayCheck[x].id == "chkTraza7" && arrayCheck[x].checked) {
					eliminarPolizaTrazabilidad(this.id);
				}
				if (arrayCheck[x].id == "chkTraza8" && arrayCheck[x].checked) {
					eliminarFotoTrazabilidad(this.id);
				}
				if (arrayCheck[x].id == "chkTraza9" && arrayCheck[x].checked) {
					eliminarDocumentoTrazabilidad(this.id);
				}
				arrayCheck[x].checked = false;
			}
		}
	}
	
	function chkUnidadSupervisadaLocal(){
		
			$("input:checkbox[name=chkTraza]").click(function() {
				if (this.id == "chkTraza1") {
					if(modo == 0){
						if (this.checked) {
							insertarEmpresaTrazabilidad(this.id);
						} else {
							eliminarEmpresaTrazabilidad(this.id);
						}	
					}else if(modo == 1){
						if (this.checked) {
							insertarUnidadSupervisadaTrazabilidad(this.id);
						} else {
							eliminarUnidadSupervisadaTrazabilidad(this.id);
						}
					}else if(modo == 2){
						if (this.checked) {
							insertarUnidadSupervisadaTrazabilidad(this.id);
						} else {
							eliminarUnidadSupervisadaTrazabilidad(this.id);
						}
					}
					
				}
	
				if (this.id == "chkTraza2") {
					if(modo == 0){
						if (this.checked) {
							insertarUnidadSupervisadaTrazabilidad(this.id);
						} else {
							eliminarUnidadSupervisadaTrazabilidad(this.id);
						}	
					}else if(modo == 1){
						if (this.checked) {
							insertarEmpresaTrazabilidad(this.id);
						} else {
							eliminarEmpresaTrazabilidad(this.id);
						}
					}else if(modo == 2){
						if (this.checked) {
							insertarEmpresaTrazabilidad(this.id);
						} else {
							eliminarEmpresaTrazabilidad(this.id);
						}
					}
					
				}
	
				if (this.id == "chkTraza3") {
					if (this.checked) {
						insertarDatosTecnicosTrazabilidad(this.id);
					} else {
						eliminarDatosTecnicosTrazabilidad(this.id);
					}
				}
	
				if (this.id == "chkTraza4") {
					if (this.checked) {
						insertarRegistroHidrocaburosTrazabilidad(this.id);
					} else {
						eliminarRegistroHidrocaburosTrazabilidad(this.id);
					}
				}
	
				if (this.id == "chkTraza5") {
					if (this.checked) {
						insertarPolizaTrazabilidad(this.id);
					} else {
						eliminarPolizaTrazabilidad(this.id);
					}
				}
	
				if (this.id == "chkTraza6") {
					if (this.checked) {
						insertarFotoTrazabilidad(this.id);
					} else {
						eliminarFotoTrazabilidad(this.id);
					}
				}
	
				if (this.id == "chkTraza7") {
					if (this.checked) {
						insertarDocumentoTrazabilidad(this.id);
					} else {
						eliminarDocumentoTrazabilidad(this.id);
					}
				}
			});		    
			$("input:checkbox[name=chkTrazaTodos]").click(function() {
				if (this.checked) {
										
										
					var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-plusthick').parent().parent();
					tabs.puifieldset('toggle');
					
					var div = $('#divTrazabilidad');
					var arrayCheck = $("input:checkbox[name=chkTraza]");
					limpiarDatosTrazabilidad("LOCAL DE VENTA");
					for(var x = 0; x < arrayCheck.length; x++){
						var id = arrayCheck[x].id;
						if (id == "chkTraza1") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/empresaSupervisadaTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza2") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/unidadSupervisadaTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza3") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/datosTecnicosLocalTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza4") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/registroHidrocarburosTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza5") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/polizaTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza6") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/fotosTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza7") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/documentosTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
					}
					
					
				} else {
					eliminarEmpresaTrazabilidad(this.id);
					eliminarUnidadSupervisadaTrazabilidad(this.id);
					eliminarDatosTecnicosTrazabilidad(this.id);
					eliminarRegistroHidrocaburosTrazabilidad(this.id);
					eliminarPolizaTrazabilidad(this.id);
					eliminarFotoTrazabilidad(this.id);
					eliminarDocumentoTrazabilidad(this.id);
					
					var arrayCheck = $("input:checkbox[name=chkTraza]");
					for(var x = 0; x < arrayCheck.length; x++){
						arrayCheck[x].checked = false;
					}
	//			}
			}
		});
	}
	
	function chkUnidadSupervisadaTransporte(){
		$("input:checkbox[name=chkTraza]").click(function() {
			if (this.id == "chkTraza1") {
				if(modo == 0){
					if (this.checked) {
						insertarEmpresaTrazabilidad(this.id);
					} else {
						eliminarEmpresaTrazabilidad(this.id);
					}	
				}else if(modo == 1){
					if (this.checked) {
						insertarUnidadSupervisadaTrazabilidad(this.id);
					} else {
						eliminarUnidadSupervisadaTrazabilidad(this.id);
					}
				}
				else if(modo == 2){
					if (this.checked) {
						insertarUnidadSupervisadaTrazabilidad(this.id);
					} else {
						eliminarUnidadSupervisadaTrazabilidad(this.id);
					}
				}
				
			}

			if (this.id == "chkTraza2") {
				if(modo == 0){
					if (this.checked) {
						insertarUnidadSupervisadaTrazabilidad(this.id);
					} else {
						eliminarUnidadSupervisadaTrazabilidad(this.id);
					}	
				}else if(modo == 1){
					if (this.checked) {
						insertarEmpresaTrazabilidad(this.id);
					} else {
						eliminarEmpresaTrazabilidad(this.id);
					}
				}else if(modo == 2){
					if (this.checked) {
						insertarEmpresaTrazabilidad(this.id);
					} else {
						eliminarEmpresaTrazabilidad(this.id);
					}
				}
				
			}

			if (this.id == "chkTraza3") {
				if (this.checked) {
					insertarDatosTecnicosTransporteTrazabilidad(this.id);
				} else {
					eliminarDatosTecnicosTransporteTrazabilidad(this.id);
				}
			}
			
			if (this.id == "chkTraza4") {
				if (this.checked) {
					insertarAlmacenamientoTrazabilidad(this.id);
				} else {
					eliminarAlmacenamientoTrazabilidad(this.id);
				}
			}
			
			if (this.id == "chkTraza5") {
				if (this.checked) {
					insertarPlacaTrazabilidad(this.id);
				} else {
					eliminarPlacaTrazabilidad(this.id);
				}
			}

			if (this.id == "chkTraza6") {
				if (this.checked) {
					insertarRegistroHidrocaburosTrazabilidad(this.id);
				} else {
					eliminarRegistroHidrocaburosTrazabilidad(this.id);
				}
			}

			if (this.id == "chkTraza7") {
				if (this.checked) {
					insertarPolizaTrazabilidad(this.id);
				} else {
					eliminarPolizaTrazabilidad(this.id);
				}
			}

			if (this.id == "chkTraza8") {
				if (this.checked) {
					insertarFotoTrazabilidad(this.id);
				} else {
					eliminarFotoTrazabilidad(this.id);
				}
			}

			if (this.id == "chkTraza9") {
				if (this.checked) {
					insertarDocumentoTrazabilidad(this.id);
				} else {
					eliminarDocumentoTrazabilidad(this.id);
				}
			}
		});
		
		$("input:checkbox[name=chkTrazaTodos]").click(function() {
				if (this.checked) {
					var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-plusthick').parent().parent();
					tabs.puifieldset('toggle');
					
					var div = $('#divTrazabilidad');
					var arrayCheck = $("input:checkbox[name=chkTraza]");
					limpiarDatosTrazabilidad("TRANSPORTE");
					for(var x = 0; x < arrayCheck.length; x++){
						var id = arrayCheck[x].id;
						if (id == "chkTraza1") {
							if (!arrayCheck[x].checked) {
								if(modo == 0){
									var URL = baseURL + "pages/empresaSupervisadaTrazabilidad/initFieldSet";
									var resultado = consultaAjax(URL, null, "html", false);
									div.append(resultado);
									arrayCheck[x].checked = true;	
								}else if(modo == 1){
									var URL = baseURL + "pages/unidadSupervisadaTrazabilidad/initFieldSet";
									var resultado = consultaAjax(URL, null, "html", false);
									div.append(resultado);
									arrayCheck[x].checked = true;
								}
								
							} 
						}
						if (id == "chkTraza2") {
							if (!arrayCheck[x].checked) {
								if(modo == 0){
									var URL = baseURL + "pages/unidadSupervisadaTrazabilidad/initFieldSet";
									var resultado = consultaAjax(URL, null, "html", false);
									div.append(resultado);
									arrayCheck[x].checked = true;	
								}else if(modo == 1){
									var URL = baseURL + "pages/empresaSupervisadaTrazabilidad/initFieldSet";
									var resultado = consultaAjax(URL, null, "html", false);
									div.append(resultado);
								}
								
							} 
						}
						if (id == "chkTraza3") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/datosTecnicosTransporteTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza4") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/almacenamientoTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza5") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/placaTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza6") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/registroHidrocarburosTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza7") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/polizaTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza8") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/fotosTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
						if (id == "chkTraza9") {
							if (!arrayCheck[x].checked) {
								var URL = baseURL + "pages/documentosTrazabilidad/initFieldSet";
								var resultado = consultaAjax(URL, null, "html", false);
								div.append(resultado);
								arrayCheck[x].checked = true;
							} 
						}
					}
					
					
				} else {
		//				alert('Comprimir Todos');
					eliminarEmpresaTrazabilidad(this.id);
					eliminarUnidadSupervisadaTrazabilidad(this.id);
					eliminarDatosTecnicosTransporteTrazabilidad(this.id);
					eliminarAlmacenamientoTrazabilidad(this.id);
					eliminarPlacaTrazabilidad(this.id);
					eliminarRegistroHidrocaburosTrazabilidad(this.id);
					eliminarPolizaTrazabilidad(this.id);
					eliminarFotoTrazabilidad(this.id);
					eliminarDocumentoTrazabilidad(this.id);
					
					var arrayCheck = $("input:checkbox[name=chkTraza]");
					for(var x = 0; x < arrayCheck.length; x++){
						arrayCheck[x].checked = false;
					}
		//			}
			}
		});
		
	}
	
	function chkTrazabilidad() {
		$("input:checkbox[name=chkTraza]").prop('disabled', false);
		$("#chkTrazaTodos").prop('disabled', false);
		if(actividadConfiguracion.tipoActividad == 'LOCAL'){
			chkUnidadSupervisadaLocal();
		}else if(actividadConfiguracion.tipoActividad == 'TRANSPORTE' ){
			chkUnidadSupervisadaTransporte();
		}

		
	}
	// //////////////////////////////////////////////////////////////////////////////////////////////
	function insertarEmpresaTrazabilidad(name) {
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick').parent().parent();
		tabs.puifieldset('toggle');

		var URL = baseURL + "pages/empresaSupervisadaTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
	}

	function eliminarEmpresaTrazabilidad(name) {
		
			moduloDatosEmpresaTrazabilidad.eliminarDatosEmpresaHistorico();

	}

	// ///////////////////////////////////////////////////////////////////////////////////////////////
	function insertarUnidadSupervisadaTrazabilidad(name) {
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick')
				.parent().parent();
		tabs.puifieldset('toggle');

		var URL = baseURL + "pages/unidadSupervisadaTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
	}

	function eliminarUnidadSupervisadaTrazabilidad(name) {
		moduloDatosUnidadSupervidadTrazabilidad
				.eliminarDatosUnidadSupervisadaHistorico();
	}

	// ///////////////////////////////////////////////////////////////////////////////////////////////
	function insertarDatosTecnicosTrazabilidad(name) {
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick')
				.parent().parent();
		tabs.puifieldset('toggle');

		var URL = baseURL + "pages/datosTecnicosLocalTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
	}

	function eliminarDatosTecnicosTrazabilidad(name) {
		moduloDatosTecnicosTrazabilidad.eliminarDatosTecnicosHistorico();
	}
	
	// ///////////////////////////////////////////////////////////////////////////////////////////////
	function insertarDatosTecnicosTransporteTrazabilidad(name) {
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick').parent().parent();
		tabs.puifieldset('toggle');

		var URL = baseURL + "pages/datosTecnicosTransporteTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
	}

	function eliminarDatosTecnicosTransporteTrazabilidad(name) {
		moduloDatosTecnicosTransporteTrazabilidad.eliminarDatosTecnicosTransporteHistorico();
	}

	// ///////////////////////////////////////////////////////////////////////////////////////////////
	function insertarRegistroHidrocaburosTrazabilidad(name) {
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick')
				.parent().parent();
		tabs.puifieldset('toggle');

		var URL = baseURL
				+ "pages/registroHidrocarburosTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
	}

	function eliminarRegistroHidrocaburosTrazabilidad(name) {
		moduloRegistroHidrocaburosTrazabilidad
				.eliminarRegistroHidrocarburosHistorico();
	}

	// ///////////////////////////////////////////////////////////////////////////////////////////////
	function insertarPolizaTrazabilidad(name) {
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick')
				.parent().parent();
		tabs.puifieldset('toggle');

		var URL = baseURL + "pages/polizaTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
	}

	function eliminarPolizaTrazabilidad(name) {
		moduloPolizaTrazabilidad.eliminarPolizaHistorico();
	}

	// ///////////////////////////////////////////////////////////////////////////////////////////////
	function insertarFotoTrazabilidad(name) {
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick')
				.parent().parent();
		tabs.puifieldset('toggle');

		var URL = baseURL + "pages/fotosTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
	}

	function eliminarFotoTrazabilidad(name) {
		moduloFotoTrazabilidad.eliminarFotoHistorico();
	}
	// ///////////////////////////////////////////////////////////////////////////////////////////////
	function insertarDocumentoTrazabilidad(name) {
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick')
				.parent().parent();
		tabs.puifieldset('toggle');

		var URL = baseURL + "pages/documentosTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
	}

	function eliminarDocumentoTrazabilidad(name) {
		moduloDocumentoTrazabilidad.eliminarDocumentoHistorico();
	}
	
	// ///////////////////////////////////////////////////////////////////////////////////////////////
	function insertarAlmacenamientoTrazabilidad(name){
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick').parent().parent();
		tabs.puifieldset('toggle');
		
		var URL = baseURL + "pages/almacenamientoTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
		}
		
	function eliminarAlmacenamientoTrazabilidad(name) {
		moduloAlmacenamientoTrazabilidad.eliminarAlmacenamientoHistorico();
	}
	// ///////////////////////////////////////////////////////////////////////////////////////////////
	
	function insertarPlacaTrazabilidad(name){
		var tabs = $('.classExpand .pui-fieldset-legend .ui-icon-minusthick').parent().parent();
		tabs.puifieldset('toggle');
		
		var URL = baseURL + "pages/placaTrazabilidad/initFieldSet";
		$.get(URL, function(data) {
			var div = $('#divTrazabilidad');
			div.prepend(data);
		});
		}
		
	function eliminarPlacaTrazabilidad(name) {
		moduloPlacaTrazabilidad.eliminarPlacaHistorico();
	}
	// ///////////////////////////////////////////////////////////////////////////////////////////////

	// Public API
	return {
		chkTrazabilidad : chkTrazabilidad
	};

})();

$(function() {
	moduloDatosTrazabilidad.chkTrazabilidad();
});