import database.dao.ReplicacaoProcessoDAO;
import database.model.TB_REPLICACAO_PROCESSO;

import java.sql.SQLException;

public class Main {

    static void main(String[] args) throws SQLException {
        TB_REPLICACAO_PROCESSO tbReplicacaoProcesso = new TB_REPLICACAO_PROCESSO();
        tbReplicacaoProcesso.setId(1);
        tbReplicacaoProcesso.setProcesso("Completo");
        tbReplicacaoProcesso.setDescricao("Processa todas as tabelas");
        tbReplicacaoProcesso.setHabilitado(true);

        System.out.println(tbReplicacaoProcesso);

    }

}