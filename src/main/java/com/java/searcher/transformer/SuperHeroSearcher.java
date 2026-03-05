package com.java.searcher.transformer;

import com.java.searcher.dto.SuperHero;
import org.springframework.stereotype.Component;

@Component
public class SuperHeroSearcher {

	public SuperHero search() {
		return SuperHero.find();
	}

}