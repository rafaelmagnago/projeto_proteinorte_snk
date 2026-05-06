package com.br.sankhya.eventos;

import java.math.BigDecimal;

import br.com.sankhya.jape.EntityFacade;
import br.com.sankhya.jape.vo.DynamicVO;
import br.com.sankhya.modelcore.comercial.ContextoRegra;
import br.com.sankhya.modelcore.comercial.Regra;
import br.com.sankhya.modelcore.util.EntityFacadeFactory;

public class ValidaPesoFracionado implements Regra {

	@Override
	public void afterDelete(ContextoRegra arg0) throws Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void afterInsert(ContextoRegra arg0) throws Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void afterUpdate(ContextoRegra arg0) throws Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void beforeDelete(ContextoRegra arg0) throws Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void beforeInsert(ContextoRegra ctx) throws Exception {
		String entityName = ctx.getPrePersistEntityState().getDao().getEntityName();

		if(entityName.equals("ItemNota")) {

			DynamicVO iteVO = (DynamicVO) ctx.getPrePersistEntityState().getNewVO();
			BigDecimal codProd = iteVO.asBigDecimal("CODPROD");
			BigDecimal quant = iteVO.asBigDecimal("QTDNEG");
			BigDecimal nota = iteVO.asBigDecimal("NUNOTA");

			EntityFacade dwfEntity = EntityFacadeFactory.getDWFFacade();
			DynamicVO prodVO = (DynamicVO) dwfEntity.findEntityByPrimaryKeyAsVO("Produto",codProd );
			DynamicVO cabVO = (DynamicVO) dwfEntity.findEntityByPrimaryKeyAsVO("CabecalhoNota",nota );

			if(cabVO.asBigDecimal("CODTIPOPER").compareTo(new BigDecimal(1008)) == 0) {

				BigDecimal resto = quant.remainder(prodVO.asBigDecimal("AGRUPMIN"));

				if (!(resto.compareTo(BigDecimal.ZERO) == 0)) {

					ctx.getBarramentoRegra().addMensagem("⚠️⚠️⚠️ ATENÇÃO ⚠️⚠️⚠️");
					ctx.getBarramentoRegra().addMensagem("PRODUTO VENDIDO FRACIONADO!");
					ctx.getBarramentoRegra().addMensagem("O produto " + codProd + 
							" é vendido em múltiplos de " + prodVO.asBigDecimal("AGRUPMIN")	+ 
							". A quantidade informada " + quant + ", caracteriza venda fracionada.");
				}
			}
		}
	}

	@Override
	public void beforeUpdate(ContextoRegra ctx) throws Exception {
		beforeInsert(ctx);
	}

}