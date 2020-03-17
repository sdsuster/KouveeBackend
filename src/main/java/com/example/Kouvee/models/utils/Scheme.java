package com.example.Kouvee.models.utils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Scheme {
    @Id
    Long id;

    @Column
    @Builder.Default
    Long PO_Increment = 1L;
    @Column
    @Builder.Default
    Long PO_Transaction = 1L;
}
