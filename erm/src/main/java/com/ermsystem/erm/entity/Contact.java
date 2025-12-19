package com.ermsystem.erm.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contact {
    private String contactName;
    private String relationship;
    private String phone;
    private String addressLine;
}
