package gob.osinergmin.sisseg.service.impl;

import gob.osinergmin.sisseg.service.AutoLoginService;
import gob.osinergmin.sisseg.service.CrudServiceSisseg;

import java.sql.CallableStatement;
import java.sql.Connection;
import org.hibernate.internal.SessionImpl;

import javax.inject.Inject;
import oracle.jdbc.OracleTypes;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("autoLoginService")
public class AutoLoginServiceImpl implements AutoLoginService {

    private static Logger LOG = LoggerFactory.getLogger(AutoLoginServiceImpl.class);

    @Inject
    private CrudServiceSisseg crudServiceSisseg;

    @Value("${application.id}")
    private String applicationId;

    @Value("${security.enc.key}")
    private String securityEncKey;
//  PARA PRUEBAS   
//  @Value("${funcion.seguridad}")
//  private String funcionSeguridad;
//  PARA PRODUCCION      
    private final String funcionSeguridad="";
    
    @SuppressWarnings("unchecked")
    @Override
    @Transactional
    public String getKeyAplicationSec() {
        String Valor = "";
        Long idAplicacion = new Long(applicationId.trim());
        String funcionesSeguridad = funcionSeguridad;
        LOG.info("idAplicacionProperties:" + idAplicacion);
        CallableStatement callableStatement = null;
        Connection con = null;
        try {
            con = ((SessionImpl) crudServiceSisseg.getEm().getDelegate()).connection();
            callableStatement = con.prepareCall("{? = call " + funcionesSeguridad + "GETKEYAPLC_SEC(?)}");
            callableStatement.registerOutParameter(1, OracleTypes.CLOB);
            callableStatement.setLong(2, idAplicacion);
            callableStatement.executeUpdate();
            Valor = callableStatement.getString(1);
        } catch (Exception e) {
            LOG.error(e.getMessage(), e);
            e.printStackTrace();
        }
        return Valor;
    }

    @SuppressWarnings("unchecked")
    @Override
    @Transactional
    public Long getIdUsuarioSec(String username) throws Exception {
        Long Valor = null;
        String funcionesSeguridad = funcionSeguridad;
        CallableStatement callableStatement = null;
        Connection con = null;
        try {
            con = ((SessionImpl) crudServiceSisseg.getEm().getDelegate()).connection();
            callableStatement = con.prepareCall("{? = call " + funcionesSeguridad + "GETIDUSUARIO_SEC(?)}");
            callableStatement.registerOutParameter(1, OracleTypes.INTEGER);
            callableStatement.setString(2, username);
            callableStatement.executeUpdate();
            Valor = callableStatement.getLong(1);
        } catch (Exception e) {
            LOG.error(e.getMessage(), e);
            e.printStackTrace();
        }
        return Valor;
    }

    @SuppressWarnings("unchecked")
    @Override
    @Transactional
    public Long verificarAccesosSec(Long idUsuario, Long idAplicacion, Long idPagina) throws Exception {
        Long Valor = null;
        String funcionesSeguridad = funcionSeguridad;
        CallableStatement callableStatement = null;
        Connection con = null;
        try {
            con = ((SessionImpl) crudServiceSisseg.getEm().getDelegate()).connection();
            callableStatement = con.prepareCall("{? = call " + funcionesSeguridad + "VERIFICARACCESOS_SEC(?,?,?)}");
            callableStatement.registerOutParameter(1, OracleTypes.INTEGER);
            callableStatement.setLong(2, idUsuario);
            callableStatement.setLong(3, idAplicacion);
            callableStatement.setLong(4, idPagina);
            callableStatement.executeUpdate();
            Valor = callableStatement.getLong(1);
        } catch (Exception e) {
            LOG.error(e.getMessage(), e);
            e.printStackTrace();
        }
        return Valor;
    }

    @SuppressWarnings("unchecked")
    @Override
    @Transactional
    public Long verificarPasswordSec(String username, String password) throws Exception {
        Long Valor = null;
        String funcionesSeguridad = funcionSeguridad;
        CallableStatement callableStatement = null;
        Connection con = null;
        try {
            con = ((SessionImpl) crudServiceSisseg.getEm().getDelegate()).connection();
            callableStatement = con.prepareCall("{? = call " + funcionesSeguridad + "VERIFICARCONTRASENA_SEC(?,?)}");
            callableStatement.registerOutParameter(1, OracleTypes.INTEGER);
            callableStatement.setString(2, username);
            callableStatement.setString(3, password);
            callableStatement.executeUpdate();
            Valor = callableStatement.getLong(1);
        } catch (Exception e) {
            LOG.error(e.getMessage(), e);
            e.printStackTrace();
        }
        return Valor;
    }

    @Override
    public String getSecurityTotalKey(String applicationKey) {
        String key = securityEncKey + applicationKey;
        return key;
    }

    @Override
    public boolean isEqualsAplicationId(Long idAplicacion) {
        Long idAplicacionProperties = new Long(applicationId.trim());
        return idAplicacion.equals(idAplicacionProperties);
    }

}
