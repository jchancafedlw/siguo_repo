--IMPORTANTE : En este script se esta usando un database link "dbl_sfh_nps_integrado.us.oracle.com", 
--que realiza la conexión desde el SFH hacia el NPS_INTEGRADO,
--reemplazar el database link por uno  que ya tengan creado, caso contrario crear uno nuevo y reemplazarlo en el script,
--ya que se usa muchas veces.
--Asegurarse de que el esquema del SFH tenga permisos para poder insertar,actualizar  o eliminar registros en el esquema del NPS_INTEGRADO.


CREATE OR REPLACE TRIGGER SFH_UPD_UNDDES_OPRTVAS_NPS_TRG
AFTER UPDATE
   ON SFH_UNDDES_OPRTVAS
   FOR EACH ROW

DECLARE
id_unidad_encontrada number(10);
cantidad_unidad_supervisada number(10);
c_actividades sys_refcursor;
id_actvdad number(10);
BEGIN         
   open c_actividades 
   FOR 
   select ua.activi_id from sfh_unddes_actvddes ua where ua.uniope_id = :old.id;

   LOOP
    FETCH c_actividades INTO id_actvdad;
    EXIT WHEN c_actividades%NOTFOUND;
    
    --Buscando en NPS_INTEGRADO por el codigo osinergmin y actividad
    select count(*) into cantidad_unidad_supervisada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.id_actividad = id_actvdad and us.codigo_osinergmin = :old.codigo_osinerg and us.estado = '1';
    
    if cantidad_unidad_supervisada > 0 then
       select us.id_unidad_supervisada into id_unidad_encontrada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.id_actividad = id_actvdad and us.codigo_osinergmin = :old.codigo_osinerg and us.estado = '1' and rownum = 1;
    else
      id_unidad_encontrada := 0;
    end if;
    
    if id_unidad_encontrada != 0 then
       update mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com set 
       codigo_osinergmin = :new.codigo_osinerg,
       nombre_unidad = :new.nmbre_undad,
       fecha_actualizacion = sysdate,
       usuario_actualizacion = 'SFHDESA02',
       terminal_actualizacion = '11.160.125.15',
       observacion = :new.obsrvcnes,
       ruc = :new.ruc
       where 
       id_unidad_supervisada = id_unidad_encontrada;
    end if;
    
  END LOOP;

END;


/
--------------------------------------------------------------------------------------------------------------------

CREATE OR REPLACE TRIGGER SFH_INS_UNDDES_OPRTVAS_NPS_TRG
AFTER INSERT
   ON SFH_UNDDES_OPRTVAS
   FOR EACH ROW

DECLARE
BEGIN         
   
insert into mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com
  (codigo_osinergmin, nombre_unidad, fecha_actualizacion, fecha_creacion, id_unidad_supervisada, id_actividad, usuario_actualizacion, usuario_creacion, id_empresa_supervisada, terminal_actualizacion, terminal_creacion, id_tipo_unidad, estado, direccion, zona, utm, resolucion_directoral, id_tipo_actividad, observacion, id_zona, id_tipo_direccion_actividad, id_etapa, ruc, nombre_comercial, tipo_establecimiento)
values
  (:new.codigo_osinerg, :new.NMBRE_UNDAD, null, sysdate, mdi_unidad_supervisada_seq.nextval@dbl_sfh_nps_integrado.us.oracle.com, null, null, 'SFHDESA02', null, null, '11.160.125.15', '', '1', null, null, null, null, null, :new.obsrvcnes, null, null, null, :new.ruc, null, null);


END;

/
--------------------------------------------------------------------------------------------------------------------

CREATE OR REPLACE TRIGGER SFH_INS_ACTVDDES_NPS_TRG
AFTER INSERT
   ON SFH_UNDDES_ACTVDDES
   FOR EACH ROW

DECLARE
id_undad_operativa number(10);
cod_osinerg varchar2(15);
cantidad_unidad_supervisada number(10);
id_unidad_encontrada number(10);
BEGIN
  
  select uo.codigo_osinerg into cod_osinerg from sfh_unddes_oprtvas uo where uo.id = :new.uniope_id;
  
  select count(*) into cantidad_unidad_supervisada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.id_actividad is null and us.codigo_osinergmin = cod_osinerg and us.estado = '1';

  if cantidad_unidad_supervisada > 0 then
     select us.id_unidad_supervisada into id_unidad_encontrada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.ID_ACTIVIDAD is null and us.codigo_osinergmin = cod_osinerg and us.estado = '1' and rownum = 1;
  else
     id_unidad_encontrada := 0;
  end if;
  
  if id_unidad_encontrada > 0 then
    update mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com set 
       id_actividad = :new.activi_id,
       usuario_actualizacion = 'SFHDESA02',
       terminal_actualizacion = '11.160.125.15',
       fecha_actualizacion = sysdate
       where 
       id_unidad_supervisada = id_unidad_encontrada;
  end if;

END;

/
--------------------------------------------------------------------------------------------------------------------

CREATE OR REPLACE TRIGGER SFH_UPD_ACTVDDES_NPS_TRG
AFTER UPDATE
   ON SFH_UNDDES_ACTVDDES
   FOR EACH ROW

DECLARE
id_undad_operativa number(10);
cod_osinerg varchar2(15);
cantidad_unidad_supervisada number(10);
id_unidad_encontrada number(10);
BEGIN
  
  select uo.codigo_osinerg into cod_osinerg from sfh_unddes_oprtvas uo where uo.id = :old.uniope_id;
  
  select count(*) into cantidad_unidad_supervisada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.id_actividad = :old.activi_id and us.codigo_osinergmin = cod_osinerg and us.estado = '1';

  if cantidad_unidad_supervisada > 0 then
     select us.id_unidad_supervisada into id_unidad_encontrada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.id_actividad = :old.activi_id and us.codigo_osinergmin = cod_osinerg and us.estado = '1' and rownum = 1;
  else
     id_unidad_encontrada := 0;
  end if;
  
  if id_unidad_encontrada > 0 then
    update mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com set 
       id_actividad = :new.activi_id,
       usuario_actualizacion = 'SFHDESA02',
       terminal_actualizacion = '11.160.125.15',
       fecha_actualizacion = sysdate
       where 
       id_unidad_supervisada = id_unidad_encontrada;
  end if;

END;


/
--------------------------------------------------------------------------------------------------------------------

CREATE OR REPLACE TRIGGER SFH_INS_CFGOS_DGH_NPS_TRG
AFTER INSERT
   ON SFH_CDGOS_DGH
   FOR EACH ROW

DECLARE
id_undad_operativa number(10);
id_actvdad number(10);
cod_osinerg varchar2(15);
cantidad_unidad_supervisada number(10);
id_unidad_encontrada number(10);
id_estado_rho number(10);
cantidad_rho number(10);
BEGIN
  
  select ua.uniope_id,ua.activi_id into id_undad_operativa,id_actvdad from sfh_unddes_actvddes ua where ua.id = :new.uniact_id;
  
  select uo.codigo_osinerg into cod_osinerg from sfh_unddes_oprtvas uo where uo.id = id_undad_operativa;
  
  select count(*) into cantidad_unidad_supervisada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.id_actividad = id_actvdad and us.codigo_osinergmin = cod_osinerg and us.estado = '1';

  if cantidad_unidad_supervisada > 0 then
     select us.id_unidad_supervisada into id_unidad_encontrada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.id_actividad = id_actvdad and us.codigo_osinergmin = cod_osinerg and us.estado = '1' and rownum = 1;
  else
     id_unidad_encontrada := 0;
  end if;
  
  select count(*) into cantidad_rho from mdi_maestro_columna@dbl_sfh_nps_integrado.us.oracle.com mc where mc.codigo = :new.estado and mc.dominio = 'ESTADO_RHO' and mc.estado = '1';
  
  if cantidad_rho > 0 then 
    select mc.id_maestro_columna into id_estado_rho from mdi_maestro_columna@dbl_sfh_nps_integrado.us.oracle.com mc where mc.codigo = :new.estado and mc.dominio = 'ESTADO_RHO' and mc.estado = '1'  and rownum = 1;
  else
    id_estado_rho := null;
  end if;
  
  if id_unidad_encontrada > 0 then
    insert into mdi_registro_hidrocarburo@dbl_sfh_nps_integrado.us.oracle.com
    (id_registro_hidrocarburo, numero_registro_hidrocarburo, fecha_emision, id_unidad_supervisada, usuario_actualizacion, usuario_creacion, fecha_creacion, fecha_actualizacion, fecha_aprobacion, terminal_actualizacion, terminal_creacion, fecha_inicio_suspencion, fecha_fin_suspencion, estado_proceso, estado, nro_expediente_siged, id_estado_proceso)
    values
    (mdi_registro_hidrocarburo_seq.nextval@dbl_sfh_nps_integrado.us.oracle.com, :new.cdgo_dgh, null, id_unidad_encontrada, null, 'SFHDESA02', sysdate, null, null, null, '11.160.125.15', null, null, id_estado_rho, '1', null, null);
  end if;

END;


/
--------------------------------------------------------------------------------------------------------------------


CREATE OR REPLACE TRIGGER SFH_UPD_CFGOS_DGH_NPS_TRG
AFTER UPDATE
   ON SFH_CDGOS_DGH
   FOR EACH ROW

DECLARE
id_undad_operativa number(10);
id_actvdad number(10);
cod_osinerg varchar2(15);
cantidad_unidad_supervisada number(10);
id_unidad_encontrada number(10);
id_estado_rho number(10);
cantidad_rho number(10);
BEGIN
  
  select ua.uniope_id,ua.activi_id into id_undad_operativa,id_actvdad from sfh_unddes_actvddes ua where ua.id = :new.uniact_id;
  
  select uo.codigo_osinerg into cod_osinerg from sfh_unddes_oprtvas uo where uo.id = id_undad_operativa;
  
  select count(*) into cantidad_unidad_supervisada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.id_actividad = id_actvdad and us.codigo_osinergmin = cod_osinerg and us.estado = '1';

  if cantidad_unidad_supervisada > 0 then
     select us.id_unidad_supervisada into id_unidad_encontrada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.id_actividad = id_actvdad and us.codigo_osinergmin = cod_osinerg and us.estado = '1' and rownum = 1;
  else
     id_unidad_encontrada := 0;
  end if;
  
  select count(*) into cantidad_rho from mdi_maestro_columna@dbl_sfh_nps_integrado.us.oracle.com mc where mc.codigo = :new.estado and mc.dominio = 'ESTADO_RHO' and mc.estado = '1';
  
  if cantidad_rho > 0 then 
    select mc.id_maestro_columna into id_estado_rho from mdi_maestro_columna@dbl_sfh_nps_integrado.us.oracle.com mc where mc.codigo = :new.estado and mc.dominio = 'ESTADO_RHO' and mc.estado = '1' and rownum = 1;
  else
    id_estado_rho := null;
  end if;    
  
  if id_unidad_encontrada > 0 then
    update mdi_registro_hidrocarburo@dbl_sfh_nps_integrado.us.oracle.com rh
    set
    rh.numero_registro_hidrocarburo = :new.cdgo_dgh,
    rh.estado_proceso = id_estado_rho,
    rh.usuario_actualizacion = 'SFHDESA02',
    rh.fecha_actualizacion = sysdate
    where
    rh.id_unidad_supervisada = id_unidad_encontrada and
    rh.estado = '1';
    
  end if;

END;


--------------------------------------------------------------------------------------------------------------------------------------------------------------
