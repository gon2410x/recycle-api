package com.juy.recycle_api.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateContainerRequest(
        @JsonProperty("container_type_id") Long containerTypeId,
        @JsonProperty("location_id") Long locationId,
        @JsonProperty("organization_id") Long organizationId,
        String longitude,
        String latitude,
        @JsonProperty("street_description") String streetDescription
) {
}

