package com.br.sankhya.regra_negocio;

import java.math.BigDecimal;

import br.com.sankhya.extensions.regrasnegocio.ContextoRegra;
import br.com.sankhya.extensions.regrasnegocio.RegraNegocioJava;
import br.com.sankhya.jape.EntityFacade;
import br.com.sankhya.jape.vo.DynamicVO;
import br.com.sankhya.modelcore.util.EntityFacadeFactory;

public class LiberacaoDeLimites implements RegraNegocioJava {

	@Override
	public void executa(ContextoRegra contexto) throws Exception {
		BigDecimal nunota = contexto.getNunota();
		
		EntityFacade dwfEntity = EntityFacadeFactory.getDWFFacade();
		DynamicVO cabVO = (DynamicVO) dwfEntity.findEntityByPrimaryKeyAsVO("CabecalhoNota", nunota);
		
		if(cabVO.asBigDecimal("CODTIPOPER").compareTo(new BigDecimal(1008)) == 0) {
			contexto.setSucesso(false);
			contexto.setMensagem("Preço fora de tabela!");
		}
		
	}
	
}