package com.example.Kouvee.models.base;

import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.util.Date;

import static com.example.Kouvee.models.base.BaseEntityConstant.MARK_FOR_DELETE;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Data
public abstract class BaseEntity<S> {
    @Id
    @Column(name = BaseEntityConstant.ID)
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    protected Long id;

    @CreatedDate
    @Column(name = BaseEntityConstant.CREATED_DATE)
    protected Date created;

    @CreatedBy
    @Column(name = BaseEntityConstant.CREATED_BY)
    protected String createdBy;

    @LastModifiedDate
    @Column(name = BaseEntityConstant.UPDATED_DATE)
    protected Date updated;

    @LastModifiedBy
    @Column(name = BaseEntityConstant.UPDATED_BY)
    protected String updatedBy;

    @Column(name = MARK_FOR_DELETE)
    protected Date deletedAt;

    public abstract S toResponse();

}
