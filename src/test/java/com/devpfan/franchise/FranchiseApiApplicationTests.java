package com.devpfan.franchise;

import com.devpfan.franchise.infrastructure.adapter.out.persistence.repository.BranchR2dbcRepository;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.repository.FranchiseR2dbcRepository;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.repository.ProductR2dbcRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
@ActiveProfiles("test")
class FranchiseApiApplicationTests {

	@MockitoBean
	private FranchiseR2dbcRepository franchiseR2dbcRepository;

	@MockitoBean
	private BranchR2dbcRepository branchR2dbcRepository;

	@MockitoBean
	private ProductR2dbcRepository productR2dbcRepository;

	@Test
	void contextLoads() {
	}

}
