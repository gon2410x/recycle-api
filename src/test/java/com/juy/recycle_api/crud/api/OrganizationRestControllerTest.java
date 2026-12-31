package com.juy.recycle_api.crud.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.juy.recycle_api.SecurityConfig;
import com.juy.recycle_api.domain.Organization;
import com.juy.recycle_api.service.JwtService;
import com.juy.recycle_api.service.OrganizationService;
import com.juy.recycle_api.service.UserDetailsServiceImpl;
import com.juy.recycle_api.web.controllers.OrganizationController;
import com.juy.recycle_api.web.dto.UpdateOrganizationRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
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

    @MockBean private OrganizationService organizationService;

    @MockBean private UserDetailsServiceImpl userDetailsService;

    @MockBean JwtService jwtService;

    private Organization existingOrganization;
    private UpdateOrganizationRequest organizationUpdate;

    @BeforeEach
    void setUp(){
        existingOrganization = new Organization();
        existingOrganization.setId_organization(1L);
        existingOrganization.setOrganization_name("organizationOrigin");
        existingOrganization.setEmail("organizationOrigin@gmail.com");

        organizationUpdate = new UpdateOrganizationRequest(
                null, null, "organizationUpdate@gmail.com", null, null
        );
    }

    @Test
    //@WithMockUser(roles = "ADMIN")
    void editOrganization_ReturnUpdateOrganization() throws Exception {

        Long id = 1L;

        when(organizationService.editOrganization(eq(id), any(UpdateOrganizationRequest.class)))
                .thenAnswer(invocation -> {
                    UpdateOrganizationRequest update = invocation.getArgument(1);
                    existingOrganization.setEmail(update.email());
                    return existingOrganization;
                });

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