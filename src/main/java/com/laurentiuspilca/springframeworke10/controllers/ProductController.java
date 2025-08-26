package com.laurentiuspilca.springframeworke10.controllers;

import com.laurentiuspilca.springframeworke10.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for handling product-related HTTP requests.
 * 
 * @RestController annotation:
 *                 - Combines @Controller and @ResponseBody
 *                 - All methods return data directly to HTTP response body (not
 *                 view names)
 *                 - Automatically serializes return values to JSON/XML
 * 
 * @RequestMapping(path = "/product"):
 *                      - Maps all requests starting with "/product" to this
 *                      controller
 *                      - Base URL for all endpoints in this controller
 */
@RestController
@RequestMapping(path = "/product")
public class ProductController {

    /**
     * Service dependency for business logic operations.
     * 
     * @Autowired annotation injects the ProductService bean.
     */
    @Autowired
    private ProductService productService;

    /**
     * HTTP POST endpoint to add a new product.
     * 
     * @PostMapping(path = "/add/{name}"):
     *                   - Maps POST requests to "/product/add/{name}"
     *                   - {name} is a path variable placeholder
     * 
     * @PathVariable String name:
     *               - Extracts the {name} value from the URL path
     *               - Automatically converts to String parameter
     * 
     *               Example request: POST /product/add/laptop
     *               This will add a product with name "laptop" to the database.
     */
    @PostMapping(path = "/add/{name}")
    public void addProduct(@PathVariable String name) {
        productService.addProduct(name);
    }
}
