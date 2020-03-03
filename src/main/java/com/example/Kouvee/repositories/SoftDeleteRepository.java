package com.example.Kouvee.repositories;

import antlr.collections.impl.LList;
import com.example.Kouvee.models.base.BaseEntity;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;
import java.util.List;

@NoRepositoryBean
public interface SoftDeleteRepository<T extends BaseEntity, ID extends Serializable> extends JpaRepository<T, ID> {


    List<T> findByDeletedAtIsNull();

    List<T> findByDeletedAtIsNull(Sort sort);

    Page<T> findByDeletedAtIsNull(Pageable pageable);

    T findByIdAndDeletedAtIsNull(Long id);

    List<T> findByIdInAndDeletedAtIsNull(List<Long> ids);

//     List<T> findAllByDeletedAtIsNull(Sort sort, Example<T> example);
//
//    <S extends T> List<S> findByDeletedAtIsNull(Sort sort, Example<S> example);
//
//     Page<T> findAllByDeletedAtIsNull(Example<T> example, Pageable pageable);

    long countByDeletedAtIsNotNull();

    List<T> findByDeletedAtIsNotNull();

    List<T> findByDeletedAtIsNotNull(Sort sort);

    Page<T> findByDeletedAtIsNotNull(Pageable pageable);

    T findByIdAndDeletedAtIsNotNull(Long id);


//    <S extends T> List<S> findByDeletedAtIsNotNull(Example<S> example);
//
//    <S extends T> List<S> findByDeletedAtIsNotNull(Sort sort, Example<S> example);
//
//    <S extends T> Page<S> findByDeletedAtIsNotNull(Pageable pageable, Example<S> example);

    long countByDeletedAtIsNull();

}