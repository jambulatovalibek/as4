
package com.example.excuseapi.model;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Excuse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String excuseText;
    private String situation;
    private int believabilityScore;
    private int timesUsed;
    private String createdBy;
}
