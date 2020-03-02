package com.example.Kouvee.utils;

import com.blibli.oss.common.paging.Paging;
import org.springframework.data.domain.Page;

public class PagingHelper {
    private PagingHelper(){}
    public static Paging of(int limit, Page<?> page){
        return Paging.builder()
                .itemPerPage(limit)
                .page(page.getPageable().getPageNumber() + 1)
                .totalItem((int)page.getTotalElements())
                .totalPage(page.getTotalPages())
                .build();
    }
}
