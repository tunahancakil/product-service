package com.ttsoftware.productservice;

import com.ttsoftware.productservice.application.mapper.ProductMapper;
import com.ttsoftware.productservice.model.entity.*;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import static org.junit.jupiter.api.Assertions.*;

class CatalogTest {
    @Test
    void categoryNamesRemainFlatInCatalogResponse() {
        var item = new Product();
        var category = new Category();
        var sub = new SubCategory();
        category.setName("parent");
        sub.setName("child");
        item.setCategory(category);
        item.setSubCategory(sub);
        var dto = Mappers.getMapper(ProductMapper.class).toProductDto(item);
        assertEquals("parent", dto.getCategory());
        assertEquals("child", dto.getSubCategory());
    }
}
