package com.laurentiuspilca.springframeworke10.controllers;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.Map;

/**
 * REST Controller demonstrating various Spring Web annotations and features.
 * This controller shows examples of:
 * - Path variables
 * - Request headers
 * - Request body
 * - HTTP response manipulation
 * - Different content types
 */
@RestController
public class HelloController {

    /**
     * POST endpoint demonstrating multiple parameter binding techniques.
     * 
     * @PostMapping(path = "/test/{name}"):
     *                   - Maps POST requests to "/test/{name}"
     * 
     *                   Parameters:
     * @PathVariable String name - Extracts {name} from URL path
     * @RequestHeader String a/b/c - Extracts specific headers by name
     * @RequestBody String body - Extracts the entire request body as String
     *              HttpServletResponse response - Allows direct manipulation of
     *              HTTP response
     * 
     *              Example request:
     *              POST /test/john
     *              Headers: a=value1, b=value2, c=value3
     *              Body: "Hello World"
     * 
     *              Response: "john value1 value2 value3 Hello World"
     *              Response Header: test=good
     */
    @PostMapping(path = "/test/{name}")
    public String test(@PathVariable String name,
            @RequestHeader String a,
            @RequestHeader String b,
            @RequestHeader String c,
            @RequestBody String body,
            HttpServletResponse response) {
        // Add custom header to response
        response.addHeader("test", "good");
        // Return concatenated string of all parameters
        return name + " " + a + " " + b + " " + c + " " + body;
    }

    /**
     * GET endpoint that returns all request headers as a Map.
     * 
     * @GetMapping(path = "/all"):
     *                  - Maps GET requests to "/all"
     * 
     * @RequestHeader Map<String, String> map:
     *                - Automatically captures ALL request headers into a Map
     *                - Key: header name, Value: header value
     * 
     *                Example request: GET /all
     *                Headers: Content-Type=application/json, Authorization=Bearer
     *                token
     *                Response: {"Content-Type": "application/json",
     *                "Authorization": "Bearer token"}
     */
    @GetMapping(path = "/all")
    public Map<String, String> all(@RequestHeader Map<String, String> map) {
        return map;
    }

    /**
     * GET endpoint that returns binary data (PDF file).
     * 
     * @GetMapping(path = "/pdf", produces = MediaType.APPLICATION_PDF_VALUE):
     *                  - Maps GET requests to "/pdf"
     *                  - produces = MediaType.APPLICATION_PDF_VALUE sets
     *                  Content-Type header to "application/pdf"
     *                  - Tells client that response contains PDF data
     * 
     *                  Returns:
     *                  byte[] - Binary data representing a PDF file
     * 
     *                  Note: This example creates a dummy 100-byte array.
     *                  In real applications, this would read actual PDF file
     *                  content.
     */
    @GetMapping(path = "/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] file() {
        // Create dummy PDF data (in real app, read from file or generate PDF)
        byte[] file = new byte[100];
        return file;
    }
}
