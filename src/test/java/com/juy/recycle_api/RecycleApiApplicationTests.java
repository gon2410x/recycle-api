package com.juy.recycle_api;

import static org.assertj.core.api.Assertions.assertThat;
import com.juy.recycle_api.web.controllers.OrganizationController;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class RecycleApiApplicationTests {

	@Autowired
	private OrganizationController controller;

	@Test
	@DisplayName("OrganizationController test case")
	void contextLoads() {
		assertThat(controller).isNotNull();
	}

}
