package com.juy.recycle_api;

import static org.assertj.core.api.Assertions.assertThat;

import com.juy.recycle_api.domain.Organization;
import com.juy.recycle_api.repository.OrganizationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.repository.query.Param;

@DataJpaTest
public class OrganizationRepositoryTest {

    @Autowired
    private OrganizationRepository repository;

    @Test
    void saveOrganization(){
        Organization organization = new Organization("TerraCycle","+1 (866) 846-7786","customercare@terracycle.com","S.A.",null);
        Organization organizationSave = repository.save(organization);
        assertThat(repository.findById(organizationSave.getId_organization()).isPresent()).isTrue();
    }

    @Test
    void deleteOrganization(){
        Organization organization = new Organization("Doublet","626035138","doublet@doublet.es","S.A.",null);
        Organization organizationSave = repository.save(organization);
        repository.deleteById(organizationSave.getId_organization());
        assertThat(repository.findById(organizationSave.getId_organization()).isPresent()).isFalse();
    }
}
