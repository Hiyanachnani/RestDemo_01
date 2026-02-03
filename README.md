# Project README

File: `README.md`

## Overview
Spring Boot service exposing product management endpoints under the base path `\`/products\``. Controller class: `com.hsbc.controller.ProductController`. Service used: `com.hsbc.service.ProductService`. Entity: `com.hsbc.entity.Product`.

## REST Endpoints

- `GET /products`
    - Description: Retrieve all products.
    - Controller method: `findAllProducts()`
    - Response: `200 OK` with JSON array of `Product`.
    - Notes: controller declares `throws InvalidIdException` (verify service behavior).

- `POST /products`
    - Description: Create a new product.
    - Controller method: `saveProduct(@RequestBody Product product)`
    - Request: JSON body representing a `Product`.
    - Response: `200 OK` (current implementation returns the saved `Product` object). Consider returning `201 Created` with `Location` header in future.

## Example Requests

- Fetch all products
