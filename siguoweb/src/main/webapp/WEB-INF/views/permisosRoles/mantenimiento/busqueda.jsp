<%@ page contentType="text/html; charset=UTF-8" %>
<%@ include file="/common/taglibs.jsp" %>

<t:templateMantenimientosNew pageTitle="Inicio"
    scrollPanelTitle="Mantenimiento de permisos brindados al EVP">

    <jsp:attribute name="headArea">
        <script type="text/javascript" src="/siguoweb/javascript/app/permisosRoles/mantenimiento/busqueda.js" charset="utf-8"></script>
        <style>
        

            .form-table {
                width: 80%;
                max-width: 900px;
                margin: 20px auto;
                padding: 10px;
                background-color: #fff;
                border-radius: 8px;
                box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
            }

            .titulo-principal {
                color: #0039AA;
                font-size: 26px;
                font-weight: bold;
                text-align: center;
                margin-bottom: 20px;
                text-transform: uppercase;
                letter-spacing: 1px;
            }

            .titulo-seccion {
                color: #0039AA;
                font-size: 20px;
                font-weight: bold;
                text-align: left;
                margin-bottom: 10px;
            }

            .alineacion-grid {
                display: grid;
                grid-template-columns: 280px 200px;
                gap: 20px 60px;
                justify-content: center;
                align-items: end;
                background-color: #f9f9f9;
                padding: 20px 30px;
                border-radius: 12px;
                box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
                margin-bottom: 25px;
            }

            .campo {
                display: flex;
                flex-direction: column;
            }

            .campos {
                font-size: 14px;
                font-weight: bold;
                color: #333;
                margin-bottom: 5px;
            }

            .InputText {
                width: 100%;
                padding: 8px 10px;
                border: 1px solid #ccc;
                border-radius: 6px;
                font-size: 13px;
            }

            .botones-contenedor {
			    grid-column: 1 / -1; /* Ocupa todo el ancho del grid */
			    display: flex;
			    justify-content: center;
			    gap: 20px; /* Espacio entre botones */
			    margin-top: 10px;
			}
			
			.botones {
			    padding: 8px 14px;
			    font-size: 13px;
			    font-weight: bold;
			    color: white;
			    background-color: #337ab7;
			    border: none;
			    border-radius: 6px;
			    cursor: pointer;
			    transition: background-color 0.3s ease;
			    min-width: 140px;
			}
			
			.botones:hover {
			    background-color: #286090;
			}

            .message {
                margin-top: 15px;
                font-size: 14px;
                font-weight: bold;
                color: #28a745;
                text-align: center;
            }

            /* === TABLA DE PERMISOS === */
            .tabla-permisos {
                width: 100%;
                border-collapse: collapse;
                font-size: 13px;
                margin-top: 10px;
            }

            .tabla-permisos th,
            .tabla-permisos td {
                padding: 10px 12px;
                border: none;
                vertical-align: middle;
            }

            .tabla-permisos th {
                background-color: #f2f2f2;
                color: #0039AA;
                font-weight: bold;
                text-align: center;
                font-size: 16px;
                
            }

            .tabla-permisos td:nth-child(1),
            .tabla-permisos td:nth-child(2) {
                text-align: left;
            }

            .tabla-permisos td:nth-child(3),
            .tabla-permisos td:nth-child(4) {
                text-align: center;
            }

            .tabla-permisos tr:nth-child(even) {
                background-color: #fafafa;
            }

            .tabla-permisos tr:hover {
                background-color: #f1f1f1;
            }

            input[type="radio"] {
                width: 16px;
                height: 16px;
                margin: 0 auto;
                display: block;
                vertical-align: middle;
                accent-color: #004488;
            }
            .modulo-nombre {
			    font-size: 12px; 
			    text-align: left; 
			}
        </style>
    </jsp:attribute>

    <jsp:attribute name="bodyArea">
        <div class="form-table">
            <h1 class="titulo-principal">Roles y Permisos en SIGUO</h1>

            <div class="alineacion-grid">
                <div class="campo">
                    <label class="campos">Usuario:</label>
				<select id="cmbUsuarios" name="usuario" class="InputText">
				    <option value="">--Seleccione--</option>
				    <c:forEach var="p" items="${listPersonal}">
				        <option value="${p.idPersonal}" data-idrol="${p.rol.idRol}" >${p.apellidoPaterno} ${p.apellidoMaterno} ${p.nombre} - ${p.nombreUsuarioSiged}</option>
				    </c:forEach>
				</select>
                </div>
                <div class="campo">
                    <label class="campos">Rol:</label>
                    <select id="cmbRoles" name="rol" class="InputText">
                        <option value="">--Seleccione--</option>
                         <c:forEach var="r" items="${rolesList}">
				        <option value="${r.idRol}">${r.nombreRol}</option>
				    </c:forEach>
                    </select>
                </div>
                
               <div class="botones-contenedor">
			        <button type="button" id="btnMostrar" class="botones">Mostrar Permisos</button>
			        <button type="button" id="btnActualizar" class="botones">Actualizar Rol</button>
		    	</div>
                
            </div>
            

            <fieldset class="busqueda">
                <legend class="titulo-seccion">Permisos del usuario</legend>

                <table class="tabla-permisos">
                    <thead>
                        <tr class="campos">
                            <th>Módulo</th>
                            <th>Sección</th>
                            <th>Lectura</th>
                            <th>Actualizar/Eliminar</th>
                        </tr>
                    </thead>
                    <tbody>
                       
                    </tbody>
                </table>
                <div class="message">Seleccione los permisos y actualice según sea necesario.</div>
            </fieldset>
        </div>
    </jsp:attribute>
</t:templateMantenimientosNew>

