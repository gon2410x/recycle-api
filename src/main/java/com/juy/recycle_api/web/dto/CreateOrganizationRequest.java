package com.juy.recycle_api.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateOrganizationRequest(
        @JsonProperty("organization_name") String organizationName,
        String phone,
        String email,
        @JsonProperty("organization_type") String organizationType,
        @JsonProperty("location_id") Long locationId
) {
}

