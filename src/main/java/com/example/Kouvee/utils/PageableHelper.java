package com.example.Kouvee.utils;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public class PageableHelper {
    private PageableHelper(){

    }
    public static Pageable of(String sortBy, String orderBy, int offset, int limit){

        if(sortBy == null){
            return PageRequest.of(offset-1, limit);
        }

        if(orderBy != null && "desc".compareToIgnoreCase(orderBy) == 0){

            return PageRequest.of(offset-1, limit, Sort.by(sortBy).descending());
        }else {
            return PageRequest.of(offset-1, limit, Sort.by(sortBy).ascending());
        }
    }
}
