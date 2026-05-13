CREATE TABLE IF NOT EXISTS books (
id SERIAL PRIMARY KEY,

    title VARCHAR(200) NOT NULL,

    author VARCHAR(200) NOT NULL,

    category VARCHAR(100) NOT NULL,

    quantity INT NOT NULL,

    price DOUBLE NOT NULL
);

-- {
--     "id": 1,
--     "title": "The Great Gatsby",
--     "author": "F. Scott Fitzgerald",
--     "category": "Classic",
--     "quantity": 10,
--     "price": 15.99
-- }
-- {
--     "id": 2,
--     "title": "To Kill a Mockingbird",
--     "author": "Harper Lee",
--     "category": "Fiction",
--     "quantity": 15,
--     "price": 12.99
-- }
-- {
--     "id": 3,
--     "title": "1984",
--     "author": "George Orwell",
--     "category": "Dystopian",
--     "quantity": 12,
--     "price": 14.99
-- }
-- {
--     "id": 4,
--     "title": "Pride and Prejudice",
--     "author": "Jane Austen",
--     "category": "Romance",
--     "quantity": 8,
--     "price": 9.99
-- }
-- {
--     "id": 5,
--     "title": "The Hobbit",
--     "author": "J.R.R. Tolkien",
--     "category": "Fantasy",
--     "quantity": 20,
--     "price": 18.99
-- }