package com.ttsoftware.productservice;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApplicationIT {
    @DynamicPropertySource
    static void isolate(DynamicPropertyRegistry props) {
        String fixture = UUID.randomUUID().toString();
        props.add("server.address", () -> "127.0.0.1");
        props.add("spring.datasource.url", () -> "jdbc:h2:mem:isolated;MODE=MySQL;DB_CLOSE_DELAY=-1");
        props.add("spring.datasource.driver-class-name", () -> "org.h2.Driver");
        props.add("spring.datasource.username", () -> "sa");
        props.add("spring.datasource.password", () -> fixture);
        props.add("spring.mail.host", () -> "localhost");
        props.add("spring.mail.port", () -> "1");
        props.add("feign.communication.url", () -> "http://127.0.0.1:1");
    }

    @Test
    void bootsWithIsolatedDatabaseAndPreservesRoutes(
            @Autowired DataSource db,
            @Autowired @Qualifier("requestMappingHandlerMapping") RequestMappingHandlerMapping handlers)
            throws Exception {
        try (var conn = db.getConnection(); var query = conn.createStatement()) {
            assertTrue(conn.getMetaData().getURL().startsWith("jdbc:h2:mem:"));
            try (var result = query.executeQuery("SELECT 1")) {
                assertTrue(result.next());
                assertEquals(1, result.getInt(1));
            }
        }
        Set<String> routes = new HashSet<>();
        handlers.getHandlerMethods().forEach((info, handler) ->
            info.getMethodsCondition().getMethods().forEach(method ->
                info.getPatternValues().forEach(path -> routes.add(method + " " + path))));
        for (String contract : Set.of(
                "DELETE /api/banner/deleteBanner",
                "DELETE /api/category/deleteCategory",
                "DELETE /api/order/deleteOrder",
                "DELETE /api/product/deleteProduct",
                "DELETE /api/subcategory/deleteSubcategory",
                "GET /api/banner/getAllBanners",
                "GET /api/banner/getBannerById",
                "GET /api/category/getAllCategory",
                "GET /api/category/getCategoryById",
                "GET /api/order/getAllOrders",
                "GET /api/order/getOrderByEmail",
                "GET /api/order/getOrderById",
                "GET /api/product/getAllProducts",
                "GET /api/product/getProductById",
                "GET /api/subcategory/getAllSubcategory",
                "GET /api/subcategory/getSubcategoryById",
                "POST /api/banner/createBanner",
                "POST /api/category/createCategory",
                "POST /api/order/createOrder",
                "POST /api/product/createProduct",
                "POST /api/subcategory/createSubcategory",
                "PUT /api/category/updateCategory",
                "PUT /api/order/updateOrder",
                "PUT /api/product/updateProduct",
                "PUT /api/product/updateProductActive",
                "PUT /api/subcategory/updateSubcategory")) {
            assertTrue(routes.contains(contract), contract);
        }
    }
}
