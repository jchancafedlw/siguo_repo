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
cantidad_direcc_unid_sup number(10);
id_deprtamento char(2);
id_provncia char(2);
id_distrto char(2);
id_direcc_unid_supervisada number(10);
cantidad_direcc_unid_sup_legal number(10);
id_deprtamento_legal char(2);
id_provncia_legal char(2);
id_distrto_legal char(2);
id_direcc_unid_sup_legal number(10);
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
  
  
  
  --Direccion de instalación
  select substr(lpad(:new.ubigeo_id,6,'0'),1,2) into id_deprtamento from dual;
  select substr(lpad(:new.ubigeo_id,6,'0'),3,2) into id_provncia from dual;
  select substr(lpad(:new.ubigeo_id,6,'0'),5,2) into id_distrto from dual;  
  
  select count(*) into cantidad_direcc_unid_sup from mdi_dirccion_unidad_suprvisada@dbl_sfh_nps_integrado.us.oracle.com u where u.id_unidad_supervisada = id_unidad_encontrada and u.id_tipo_direccion = 1127 and u.direccion_completa = :old.direccion and estado = '1';
  
  if cantidad_direcc_unid_sup > 0 then
    select u.id_dirccion_unidad_suprvisada into id_direcc_unid_supervisada from mdi_dirccion_unidad_suprvisada@dbl_sfh_nps_integrado.us.oracle.com u where u.id_unidad_supervisada = id_unidad_encontrada and u.id_tipo_direccion = 1127 and u.direccion_completa = :old.direccion and estado = '1' and rownum = 1;

    update mdi_dirccion_unidad_suprvisada@dbl_sfh_nps_integrado.us.oracle.com d
    set 
    d.direccion_completa = :new.direccion,
    d.id_departamento = id_deprtamento,
    d.id_provincia = id_provncia,
    d.id_distrito = id_distrto,
    d.usuario_actualizacion = 'SFHDESA02',
    d.fecha_actualizacion = sysdate,
    d.terminal_actualizacion = '11.160.125.15'
    where
    d.id_dirccion_unidad_suprvisada = id_direcc_unid_supervisada;
    
  end if;
  
  --Dirección Legal
  select substr(lpad(:new.ubigeo_idlugar,6,'0'),1,2) into id_deprtamento_legal from dual;
  select substr(lpad(:new.ubigeo_idlugar,6,'0'),3,2) into id_provncia_legal from dual;
  select substr(lpad(:new.ubigeo_idlugar,6,'0'),5,2) into id_distrto_legal from dual;  
  
  select count(*) into cantidad_direcc_unid_sup_legal from mdi_dirccion_unidad_suprvisada@dbl_sfh_nps_integrado.us.oracle.com u where u.id_unidad_supervisada = id_unidad_encontrada and u.id_tipo_direccion = 1126 and estado = '1';
  
  if cantidad_direcc_unid_sup_legal > 0 then
    select u.id_dirccion_unidad_suprvisada into id_direcc_unid_sup_legal from mdi_dirccion_unidad_suprvisada@dbl_sfh_nps_integrado.us.oracle.com u where u.id_unidad_supervisada = id_unidad_encontrada and u.id_tipo_direccion = 1126 and estado = '1' and rownum = 1;

    update mdi_dirccion_unidad_suprvisada@dbl_sfh_nps_integrado.us.oracle.com d
    set 
    d.direccion_completa = :new.dmclio_lgal,
    d.id_departamento = id_deprtamento_legal,
    d.id_provincia = id_provncia_legal,
    d.id_distrito = id_distrto_legal,
    d.usuario_actualizacion = 'SFHDESA02',
    d.fecha_actualizacion = sysdate,
    d.terminal_actualizacion = '11.160.125.15'
    where
    d.id_dirccion_unidad_suprvisada = id_direcc_unid_sup_legal;
    
  end if;
  
EXCEPTION 
  WHEN OTHERS  
    THEN dbms_output.put_line('ERROR AL ACTUALIZAR LOS DATOS');
  
END;

/
--------------------------------------------------------------------------------------------------------------------

CREATE OR REPLACE TRIGGER SFH_INS_UNDDES_OPRTVAS_NPS_TRG
AFTER INSERT
   ON SFH_UNDDES_OPRTVAS
   FOR EACH ROW

DECLARE
id_unidad_generada number(10);
id_deprtamento char(2);
id_provncia char(2);
id_distrto char(2);
id_deprtamento_legal char(2);
id_provncia_legal char(2);
id_distrto_legal char(2);
BEGIN
  
  select mdi_unidad_supervisada_seq.nextval@dbl_sfh_nps_integrado.us.oracle.com into id_unidad_generada from dual;

  insert into mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com
  (codigo_osinergmin, nombre_unidad, fecha_actualizacion, fecha_creacion, id_unidad_supervisada, id_actividad, usuario_actualizacion, usuario_creacion, id_empresa_supervisada, terminal_actualizacion, terminal_creacion, id_tipo_unidad, estado, direccion, zona, utm, resolucion_directoral, id_tipo_actividad, observacion, id_zona, id_tipo_direccion_actividad, id_etapa, ruc, nombre_comercial, tipo_establecimiento)
  values
  (:new.codigo_osinerg, :new.NMBRE_UNDAD, null, sysdate, id_unidad_generada , null, null, 'SFHDESA02', null, null, '11.160.125.15', '', '1', null, null, null, null, null, :new.obsrvcnes, null, null, null, :new.ruc, null, null);

  --Direccion de instalación
  select substr(lpad(:new.ubigeo_id,6,'0'),1,2) into id_deprtamento from dual;
  select substr(lpad(:new.ubigeo_id,6,'0'),3,2) into id_provncia from dual;
  select substr(lpad(:new.ubigeo_id,6,'0'),5,2) into id_distrto from dual;
  
  insert into mdi_dirccion_unidad_suprvisada@dbl_sfh_nps_integrado.us.oracle.com
  (id_unidad_supervisada, descripcion_via, numero_via, numero_departamento, interior, manzana, lote, kilometro, block_challet, etapa, urbanizacion, referencia, usuario_creacion, fecha_actualizacion, fecha_creacion, terminal_actualizacion, terminal_creacion, usuario_actualizacion, id_departamento, id_provincia, id_distrito, id_dirccion_unidad_suprvisada, direccion_completa, estado, id_tipo_via, id_tipo_direccion)
  values
  (id_unidad_generada, ' ', null, null, null, null, null, null, null, null, null, null, 'SYSTEM', null, sysdate, null, '11.160.125.15', null, id_deprtamento, id_provncia, id_distrto, mdi_dire_unid_supervisada_seq.nextval@dbl_sfh_nps_integrado.us.oracle.com , :new.direccion, '1', null, 1127);
         
  --Dirección Legal
  select substr(lpad(:new.ubigeo_idlugar,6,'0'),1,2) into id_deprtamento_legal from dual;
  select substr(lpad(:new.ubigeo_idlugar,6,'0'),3,2) into id_provncia_legal from dual;
  select substr(lpad(:new.ubigeo_idlugar,6,'0'),5,2) into id_distrto_legal from dual;  
  
  insert into mdi_dirccion_unidad_suprvisada@dbl_sfh_nps_integrado.us.oracle.com
  (id_unidad_supervisada, descripcion_via, numero_via, numero_departamento, interior, manzana, lote, kilometro, block_challet, etapa, urbanizacion, referencia, usuario_creacion, fecha_actualizacion, fecha_creacion, terminal_actualizacion, terminal_creacion, usuario_actualizacion, id_departamento, id_provincia, id_distrito, id_dirccion_unidad_suprvisada, direccion_completa, estado, id_tipo_via, id_tipo_direccion)
  values
  (id_unidad_generada, ' ', null, null, null, null, null, null, null, null, null, null, 'SYSTEM', null, sysdate, null, '11.160.125.15', null, id_deprtamento_legal, id_provncia_legal, id_distrto_legal, mdi_dire_unid_supervisada_seq.nextval@dbl_sfh_nps_integrado.us.oracle.com , :new.dmclio_lgal , '1', null, 1126);
        
EXCEPTION 
  WHEN OTHERS  
    THEN dbms_output.put_line('ERROR AL INSERTAR LOS DATOS');
  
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
  
  select count(*) into cantidad_unidad_supervisada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.codigo_osinergmin = cod_osinerg and us.estado = '1';

  if cantidad_unidad_supervisada > 0 then
     select us.id_unidad_supervisada into id_unidad_encontrada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.codigo_osinergmin = cod_osinerg and us.estado = '1' and rownum = 1;
  else
     id_unidad_encontrada := 0;
  end if;
  
  if id_unidad_encontrada > 0 and :new.estado = 'HA' then
    update mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com set 
       id_actividad = :new.activi_id,
       usuario_actualizacion = 'SFHDESA02',
       terminal_actualizacion = '11.160.125.15',
       fecha_actualizacion = sysdate
       where 
       id_unidad_supervisada = id_unidad_encontrada;
  end if;
  
EXCEPTION 
  WHEN OTHERS  
    THEN dbms_output.put_line('ERROR AL INSERTAR LOS DATOS');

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
  
  select count(*) into cantidad_unidad_supervisada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.codigo_osinergmin = cod_osinerg and us.estado = '1';

  if cantidad_unidad_supervisada > 0 then
     select us.id_unidad_supervisada into id_unidad_encontrada from mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com us where us.codigo_osinergmin = cod_osinerg and us.estado = '1' and rownum = 1;
  else
     id_unidad_encontrada := 0;
  end if;
  
  if id_unidad_encontrada > 0 and :new.estado = 'HA' then
    update mdi_unidad_supervisada@dbl_sfh_nps_integrado.us.oracle.com set 
       id_actividad = :new.activi_id,
       usuario_actualizacion = 'SFHDESA02',
       terminal_actualizacion = '11.160.125.15',
       fecha_actualizacion = sysdate
       where 
       id_unidad_supervisada = id_unidad_encontrada;
  end if;

EXCEPTION 
  WHEN OTHERS  
    THEN dbms_output.put_line('ERROR AL ACTUALIZAR LOS DATOS');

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
cant_reg_rho number(10);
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
  
  select count(*) into cant_reg_rho from mdi_registro_hidrocarburo@dbl_sfh_nps_integrado.us.oracle.com rh where rh.id_unidad_supervisada = id_unidad_encontrada and rh.estado = '1'; 
  
  if cant_reg_rho > 0 then
    --si hay registros es porque ya fue registrado y no se puede tener doble registros de hidrocarburos en el nps_integrado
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
  else
      --si no hay registros 
      if id_unidad_encontrada > 0 then
         insert into mdi_registro_hidrocarburo@dbl_sfh_nps_integrado.us.oracle.com
         (id_registro_hidrocarburo, numero_registro_hidrocarburo, fecha_emision, id_unidad_supervisada, usuario_actualizacion, usuario_creacion, fecha_creacion, fecha_actualizacion, fecha_aprobacion, terminal_actualizacion, terminal_creacion, fecha_inicio_suspencion, fecha_fin_suspencion, estado_proceso, estado, nro_expediente_siged, id_estado_proceso)
         values
         (mdi_registro_hidrocarburo_seq.nextval@dbl_sfh_nps_integrado.us.oracle.com, :new.cdgo_dgh, null, id_unidad_encontrada, null, 'SFHDESA02', sysdate, null, null, null, '11.160.125.15', null, null, id_estado_rho, '1', null, null);
      end if;
  end if;
  
EXCEPTION 
  WHEN OTHERS  
    THEN dbms_output.put_line('ERROR AL INSERTAR LOS DATOS');
  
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
  
EXCEPTION 
  WHEN OTHERS  
    THEN dbms_output.put_line('ERROR AL ACTUALIZAR LOS DATOS');

END;


--------------------------------------------------------------------------------------------------------------------------------------------------------------
