package com.practice.productcatalogservice.controller;

import com.practice.productcatalogservice.dto.CategoryDto;
import com.practice.productcatalogservice.dto.MeaningHitDto;
import com.practice.productcatalogservice.dto.ProductDto;
import com.practice.productcatalogservice.dto.SearchRequestDto;
import com.practice.productcatalogservice.model.Product;
import com.practice.productcatalogservice.service.MeaningSearchService;
import com.practice.productcatalogservice.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/search")
public class SearchController {
    private final MeaningSearchService meaningSearchService;
    private final SearchService searchService;

    @GetMapping("/meaning")
    public List<MeaningHitDto> meaning(@RequestParam String query) {
        return meaningSearchService.search(query, 5);
    }

    @GetMapping
    public PagedModel<ProductDto> getSearch(SearchRequestDto searchRequestDto) {
        return new PagedModel<>(searchService.search(searchRequestDto)
                .map(this::toDto));
    }

    private ProductDto toDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());

        if (product.getCategory() != null) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setName(product.getCategory().getName());
            categoryDto.setDescription(product.getCategory().getDescription());
            dto.setCategoryDto(categoryDto);
        }
        return dto;
    }
}
