package com.ermsystem.erm.DrugInteractionAllergyCheck.dto;



import lombok.*;

import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckResultDto {
    private boolean safe;
    private List<AlertDto> alerts = new ArrayList<>();
}
