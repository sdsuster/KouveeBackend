package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_size.AnimalSizeRequest;
import com.example.Kouvee.models.animal_size.AnimalSizeResponse;
import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.procurement.ProcurementRequest;
import com.example.Kouvee.models.procurement.ProcurementResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.ProcurementServiceImpl;
import com.example.Kouvee.utils.PageableHelper;
import com.example.Kouvee.utils.PagingHelper;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Api
@RestController
@RequestMapping(APIConstant.PROCUREMENT)
public class ProcurementController implements BaseController<ProcurementRequest, ProcurementResponse> {

    @Autowired
    ProcurementServiceImpl procurementService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ProcurementResponse> find(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(procurementService.find(id).toResponseWithDetail());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<ProcurementResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(procurementService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<ProcurementResponse> store(@RequestBody ProcurementRequest obj, @Customer User user) {
        return ResponseHelper.ok(procurementService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<ProcurementResponse> update(@PathVariable Long id, @RequestBody ProcurementRequest obj,@Customer User user) {
        return ResponseHelper.ok(procurementService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<ProcurementResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<ProcurementResponse> responses = new ArrayList<>();
        procurementService.searchByKeyword(keyword).forEach(animalSize -> responses.add(animalSize.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping
    public Response<List<ProcurementResponse>> all(@Customer User user) {
        List<ProcurementResponse> responses = new ArrayList<>();
        procurementService.all().stream().filter(animalSize -> animalSize.getDeletedAt() ==null).forEach(animalSize -> responses.add(animalSize.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<ProcurementResponse>> all(@RequestParam(required = false) String sortBy,
                                                  @RequestParam(required = false) String orderBy,
                                                  @RequestParam(defaultValue = "1") int offset,
                                                  @RequestParam(defaultValue = "25") int limit,
                                                  @RequestParam(required = false) String keyword,
                                                  @Customer User user) {

        Page<Procurement> page = procurementService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<ProcurementResponse> responseList = new ArrayList<>();
        page.filter(animalSize -> animalSize.getDeletedAt() == null).forEach(o -> responseList.add(o.toResponse()));

        Response<List<ProcurementResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }

    @PutMapping(APIConstant.BASE_CONFIRM)
    public Response<ProcurementResponse> confirm(@PathVariable Long id, HttpServletResponse servletResponse, @Customer User user){
        Procurement procurement = procurementService.confirm(id);
        if(procurement == null){
            servletResponse.setStatus(HttpServletResponse.SC_NOT_MODIFIED);
            return ResponseHelper.status(HttpStatus.NOT_MODIFIED);
        }
        return ResponseHelper.ok(procurement.toResponseWithDetail());
    }
    @PutMapping(APIConstant.BASE_SET_DONE)
    public Response<ProcurementResponse> setDone(@PathVariable Long id, HttpServletResponse servletResponse, @Customer User user){
        Procurement procurement = procurementService.setDone(id);
        if(procurement == null){
            servletResponse.setStatus(HttpServletResponse.SC_NOT_MODIFIED);
            return ResponseHelper.status(HttpStatus.NOT_MODIFIED);
        }
        return ResponseHelper.ok(procurement.toResponseWithDetail());
    }
}
