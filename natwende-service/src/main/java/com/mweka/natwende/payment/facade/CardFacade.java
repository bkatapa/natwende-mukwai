package com.mweka.natwende.payment.facade;

import jakarta.transaction.Transactional;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import com.mweka.natwende.facade.AbstractFacade;
import com.mweka.natwende.payment.vo.CardVO;

@ApplicationScoped
@Transactional

public class CardFacade extends AbstractFacade<CardVO> {

	public CardFacade() {
		super(CardVO.class);
	}
	
	public void updateCards(List<CardVO> cardList, boolean primaryFlag) {
		for (CardVO card : cardList) {
			card.setPrimary(primaryFlag);
			serviceLocator.getCardDataFacade().update(card);
		}
	}
}
