# Request Method Behaviour

POST → forward()      → POST
GET  → forward()      → GET

POST → sendRedirect() → GET (normal browser behaviour)
GET  → sendRedirect() → GET

## Recommended Usage in CRUD Operations

# Operation	          Recommended method

Add Product	         ->          sendRedirect()
Update Product	     ->          sendRedirect()
Delete Product	     ->          sendRedirect()

Display Products using JSP	     ->   forward()
Display Edit Form using JSP	  ->    forward()
Pass data from Servlet to JSP	->  forward()

Redirect to external website ->	sendRedirect()