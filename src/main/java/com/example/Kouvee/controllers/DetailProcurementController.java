package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import com.example.Kouvee.models.detail_producrement.DetailProcurementRequest;
import com.example.Kouvee.models.detail_producrement.DetailProcurementResponse;
import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.procurement.ProcurementRequest;
import com.example.Kouvee.models.procurement.ProcurementResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.DetailProcurementServiceImpl;
import com.example.Kouvee.utils.PageableHelper;
import com.example.Kouvee.utils.PagingHelper;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api
@RestController
@RequestMapping(APIConstant.DETAIL_PROCUREMENT)
public class DetailProcurementController implements BaseController<DetailProcurementRequest, DetailProcurementResponse> {

    @Autowired
    DetailProcurementServiceImpl detailProcurementService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<DetailProcurementResponse> find(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(detailProcurementService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<DetailProcurementResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(detailProcurementService.delete(id).toResponse());
    }

    @DeleteMapping(APIConstant.BASE_ALL_DELETE)
    public Response<DetailProcurementResponse> deleteAll(@PathVariable Long id, @Customer User user) {
        detailProcurementService.deleteAll(id);
        return ResponseHelper.ok(null);
    }

    @Override
    @PostMapping
    public Response<DetailProcurementResponse> store(@RequestBody DetailProcurementRequest obj, @Customer User user) {
        return ResponseHelper.ok(detailProcurementService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<DetailProcurementResponse> update(@PathVariable Long id, @RequestBody DetailProcurementRequest obj,@Customer User user) {
        return ResponseHelper.ok(detailProcurementService.update(id, obj).toResponse());
    }


    @Override
//    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<DetailProcurementResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<DetailProcurementResponse> responses = new ArrayList<>();
        detailProcurementService.searchByKeyword(keyword).forEach(animalSize -> responses.add(animalSize.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
//    @GetMapping
    public Response<List<DetailProcurementResponse>> all(@Customer User user) {
        List<DetailProcurementResponse> responses = new ArrayList<>();
        detailProcurementService.all().stream().filter(animalSize -> animalSize.getDeletedAt() ==null).forEach(animalSize -> responses.add(animalSize.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
//    @GetMapping(APIConstant.PAGINATION)
    public Response<List<DetailProcurementResponse>> all(@RequestParam(required = false) String sortBy,
                                                  @RequestParam(required = false) String orderBy,
                                                  @RequestParam(defaultValue = "1") int offset,
                                                  @RequestParam(defaultValue = "25") int limit,
                                                  @RequestParam(required = false) String keyword,
                                                  @Customer User user) {

        Page<DetailProcurement> page = detailProcurementService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<DetailProcurementResponse> responseList = new ArrayList<>();
        page.filter(procurement -> procurement.getDeletedAt() == null).forEach(o -> responseList.add(o.toResponse()));

        Response<List<DetailProcurementResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
}
