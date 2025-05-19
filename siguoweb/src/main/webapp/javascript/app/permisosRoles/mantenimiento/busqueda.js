

document.addEventListener('DOMContentLoaded', function () {
    const cmbUsuarios = document.getElementById('cmbUsuarios');
    const cmbRoles = document.getElementById('cmbRoles');

    cmbUsuarios.addEventListener('change', function () {
        const selectedOption = cmbUsuarios.options[cmbUsuarios.selectedIndex];
        const idRol = selectedOption.getAttribute('data-idrol');
        // Cambiar la selección del combo de roles
        for (let i = 0; i < cmbRoles.options.length; i++) {
            if (cmbRoles.options[i].value === idRol) {
                cmbRoles.selectedIndex = i;
                break;
            }
        }
    });
});
$(document).ready(function() {
    $('#btnMostrar').click(function() {
        var idPersonal = $('#cmbUsuarios').val();
        var idRol = $('#cmbRoles').val();

        if (idPersonal === "") {
            alert("Debe seleccionar un usuario.");
            return;
        }

        var data = {
            idPersonal: idPersonal,
            idRol : idRol,
        };

        $.ajax({
            url: baseURL + "pages/permisoSiguo/obtenerModuloSeccion",
            type: 'POST',
            async: false,
            data: data,
            beforeSend: function() {
                loading.open(); // Asegúrate de tener esta función definida
            },
            success: function(data) {
            	  loading.close();

            	    if (data.resultado === 'SUCCESS') {
            	        generarTablaPermisos(data.filas, data.filasPermisos);
            	    } else {
            	        alert("Ocurrió un error al obtener los permisos.");
            	    }
            },
            error: function() {
                loading.close();
                alert("Error al obtener los permisos del usuario.");
            }
        });
    });
    
    
    $('#btnActualizar').click(function() {
        var idPersonal = $('#cmbUsuarios').val();
        var idRol = $('#cmbRoles').val();

        if (idPersonal === "" || idRol === "") {
            alert("Debe seleccionar un usuario y un rol.");
            return;
        }

        var data = {
            idPersonal: idPersonal,
            idRol: idRol
        };

        $.ajax({
            url: baseURL + "pages/permisoSiguo/actualizarRolUsuario", // Cambia esto por tu endpoint real
            type: 'POST',
            data: data,
            beforeSend: function() {
                loading.open(); // Si usas algún loader
            },
            success: function(response) {
                loading.close();
                if (response.resultado === 'SUCCESS') {
                    alert("Rol actualizado correctamente.");
                } else {
                    alert("No se pudo actualizar el rol.");
                }
            },
            error: function() {
                loading.close();
                alert("Error en la comunicación con el servidor.");
            }
        });
    });
    
    $(document).on('change', '.tabla-permisos input[type="radio"]', function () {
        const tipoPermiso = $(this).val();
        const idPersonal = $(this).data('idpersonal');
        const idModulo = $(this).data('idmodulo');
        const idSeccion = $(this).data('idseccion');
        const idRol = $(this).data('idrol');
        
        const tipoTexto = tipoPermiso === 'lectura' ? 'R' : 'W';
        
        // Crear objeto a enviar al backend
        const data = {
            idPersonal: idPersonal,
            idModulo: idModulo,
            idSeccion: idSeccion,
            tipoPermiso: tipoTexto,
            idRol: idRol,
        };
        // Enviar al backend
        $.ajax({
            url: baseURL + "pages/permisoSiguo/grabarPermisos",
            type: "POST",
            data: data,
            beforeSend: function () {
                loading.open();
            },
            success: function (response) {
                loading.close();
                if (response.resultado === 'SUCCESS') {
                    alert(response.mensaje);
                } else {
                    alert("Error al guardar el permiso.");
                }
            },
            error: function () {
                loading.close();
                alert("Error en la llamada al servidor.");
            }
        });
    });

    $(document).on('dblclick', '.tabla-permisos input[type="radio"]', function () {
    	
        const $this = $(this);

        // Desmarcar el radio
        $this.prop('checked', false);
        
        const idPersonal = $(this).data('idpersonal');
        const idModulo = $(this).data('idmodulo');
        const idSeccion = $(this).data('idseccion');
        const idRol = $(this).data('idrol');
                
        // Crear objeto a enviar al backend
        const data = {
            idPersonal: idPersonal,
            idModulo: idModulo,
            idSeccion: idSeccion,
            tipoPermiso: "",
            idRol: idRol,
        };
        // Enviar al backend
        $.ajax({
            url: baseURL + "pages/permisoSiguo/grabarPermisos",
            type: "POST",
            data: data,
            beforeSend: function () {
                loading.open();
            },
            success: function (response) {
                loading.close();
                if (response.resultado === 'SUCCESS') {
                    alert(response.mensaje);
                } else {
                    alert("Error al guardar el permiso.");
                }
            },
            error: function () {
                loading.close();
                alert("Error en la llamada al servidor.");
            }
        });
    });

    
});


function generarTablaPermisos(data, permisos) { 
    const $tbody = $(".tabla-permisos tbody");
    $tbody.empty();
    var idPersonal = $('#cmbUsuarios').val();
    var idRol = $('#cmbRoles').val();

    const deshabilitado = (idRol == 18) ? 'disabled' : '';
    
    let grouped = {};
    let permIndex = 1;

    // Agrupar secciones por módulo
    data.forEach(item => {
        if (!grouped[item.descripcionModulo]) {
            grouped[item.descripcionModulo] = [];
        }
        grouped[item.descripcionModulo].push(item);
    });

    // Construir filas
    for (let modulo in grouped) {
        let secciones = grouped[modulo];
        secciones.forEach((item, idx) => {
            let row = "<tr>";

            // Solo la primera vez insertamos el módulo con rowspan
            //if (idx === 0) {
                row += `<td class="modulo-nombre">${modulo}</td>`;
           // }

            // Buscar permiso coincidente
            const permiso = permisos.find(p => 
                p.idModulo === item.idModulo &&
                p.idSeccion === item.idSeccion
            );
            const checkedLectura = permiso && permiso.tipoPermiso === 'R' ? 'checked' : '';
            const checkedActualizar = permiso && permiso.tipoPermiso === 'W' ? 'checked' : '';

            row += `<td>${item.descripcionSeccion}</td>`;
            row += `<td><input type="radio" name="perm_${permIndex}" value="lectura" ${checkedLectura}
                data-idpersonal="${idPersonal}" 
                data-idmodulo="${item.idModulo}" 
                data-idseccion="${item.idSeccion}" 
                data-idrol="${idRol || ''}"></td>`;

            row += `<td><input type="radio" name="perm_${permIndex}" value="actualizar" ${checkedActualizar} ${deshabilitado}
                data-idpersonal="${idPersonal}" 
                data-idmodulo="${item.idModulo}" 
                data-idseccion="${item.idSeccion}" 
                data-idrol="${idRol || ''}"></td>`;

            row += "</tr>";

            $tbody.append(row);
            permIndex++;
        });
    }
}

