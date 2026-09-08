package com.eazybytes.cards.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Author: john
 * Date: 9/4/26
 */
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@ToString
@Getter
@Setter
public class BaseEntity {

    @CreatedDate
    @Column(updatable = false)
    @Schema(description = "Timestamp the record was created at", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime createdAt;

    @CreatedBy
    @Column(updatable = false)
    @Schema(description = "Auditor that created the record", accessMode = Schema.AccessMode.READ_ONLY)
    private String createdBy;

    @LastModifiedDate
    @Column(insertable = false)
    @Schema(description = "Timestamp the record was last updated at", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime updatedAt;

    @LastModifiedBy
    @Column(insertable = false)
    @Schema(description = "Auditor that last updated the record", accessMode = Schema.AccessMode.READ_ONLY)
    private String updatedBy;

}
