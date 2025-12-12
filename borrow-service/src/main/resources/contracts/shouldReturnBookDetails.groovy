package contracts

import org.springframework.cloud.contract.spec.Contract

Contract.make {
    description "Should return book details when book exists"

    request {
        method GET()
        url("/api/books/1")
    }

    response {
        status 200
        body([
                id: 1,
                title: "Test Book",
                author: "Test Author",
                availableCopies: 5,
                available: true
        ])
        headers {
            contentType(applicationJson())
        }
    }
}