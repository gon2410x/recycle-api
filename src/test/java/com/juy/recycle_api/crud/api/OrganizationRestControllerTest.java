package com.juy.recycle_api.crud.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.juy.recycle_api.SecurityConfig;
import com.juy.recycle_api.domain.Organization;
import com.juy.recycle_api.repository.LocationRepository;
import com.juy.recycle_api.repository.OrganizationRepository;
import com.juy.recycle_api.service.JwtService;
import com.juy.recycle_api.service.UserDetailsServiceImpl;
import com.juy.recycle_api.web.controllers.OrganizationController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrganizationController.class)
@Import(SecurityConfig.class)
public class OrganizationRestControllerTest {

    @Autowired private MockMvc mockMvc;

    @Autowired private ObjectMapper objectMapper;

    @MockBean private OrganizationRepository organizationRepository;

    @MockBean private LocationRepository locationRepository;

    @MockBean private UserDetailsServiceImpl userDetailsService;

    @MockBean JwtService jwtService;

    private Organization existingOrganization;
    private Organization organizationUpdate;

    @BeforeEach
    void setUp(){
        existingOrganization = new Organization();
        existingOrganization.setId_organization(1L);
        existingOrganization.setOrganization_name("organizationOrigin");
        existingOrganization.setEmail("organizationOrigin@gmail.com");

        organizationUpdate = new Organization();
        organizationUpdate.setEmail("organizationUpdate@gmail.com");
    }

    @Test
    //@WithMockUser(roles = "ADMIN")
    void editOrganization_ReturnUpdateOrganization() throws Exception {

        Long id = 1L;

        when(organizationRepository.findById(id)).thenReturn(Optional.of(existingOrganization));
        when(organizationRepository.save(any(Organization.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
//        existingOrganization.setOrganization_name(organizationUpdate.getOrganization_name());
//        when(organizationRepository.save(any(Organization.class))).thenReturn(existingOrganization);

        mockMvc.perform(patch("/organizations/{id}", id)
//                        .with(jwt().authorities(new SimpleGrantedAuthority("ROLE_ADMIN")))
                        .with(user("adminUser").roles("ADMIN"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(organizationUpdate)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("organizationUpdate@gmail.com"))
        ;
    }


    @Test
    @WithMockUser(roles = "USER")
    void endpointAdmin_WithRoleUser_ShouldReturnForbidden() throws Exception {
        Long id = 1L;
        mockMvc.perform(patch("/organizations/{id}", id)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(organizationUpdate))
                )
                .andExpect(status().isForbidden())
        ;
    }

}