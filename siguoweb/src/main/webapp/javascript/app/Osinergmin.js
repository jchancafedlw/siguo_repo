if(!window.Osinergmin) {
    window.Osinergmin = {};
} 

var index1 = window.location.href.indexOf('//', 1);
var index2 = window.location.href.substring(index1 + 2).indexOf('/', 1);
Osinergmin.baseUrl = window.location.href.substring(0, index1) + '//' + window.location.href.substring(index1 + 2, index1 + 2 + index2);
Osinergmin.contextPath = window.location.pathname.substring(0, window.location.pathname.indexOf('/', 1));

var formDescargaFicha = 0;

function abrirFormDescargaFichaProyecto(windowForm){
	formDescargaFicha = windowForm;
}

function cerrarFormDescargaFichaProyecto(){
	formDescargaFicha.close();
}

function formDescargaFichaProyectoEstaCerrado(){
	if(formDescargaFicha){
  		if(formDescargaFicha.closed){
  			return true;
  		}else{
  			return false;
  		}
	}else{
		return true;
	}
}