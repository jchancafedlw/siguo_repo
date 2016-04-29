package gob.osinergmin.common.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.springframework.jdbc.core.CallableStatementCreatorFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlParameter;
import javax.sql.DataSource;
import org.springframework.stereotype.Repository;

@Repository("procedureCall")
public final class ProcedureCall {

    private Map<String, Object> params;
    private CallableStatementCreatorFactory csFactory;
    private JdbcTemplate jdbcTemplate;

    @Inject
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    private ProcedureCall(String callString) {
        csFactory = new CallableStatementCreatorFactory(callString);
        params = new HashMap<String, Object>();
    }

    public static ProcedureCall setString(String callString) {
        return new ProcedureCall(callString);
    }

    public ProcedureCall setParams(Map<String, Object> params) {
        this.params = params;
        return this;
    }

    public Map<String, Object> executeProcedure(List<SqlParameter> declaredParams) {
        return jdbcTemplate.call(csFactory.newCallableStatementCreator(params), declaredParams);
    }
}
