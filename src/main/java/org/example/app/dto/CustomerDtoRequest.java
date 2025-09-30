package org.example.app.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CustomerDtoRequest(Long id, String firstName,
                                 String lastName, String location,
                                 String nickname, String phone) {
}
