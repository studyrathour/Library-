// Vercel Serverless Function to simulate the Java backend API
module.exports = async (req, res) => {
    // Simulate network latency (1.5 seconds) to show off the loading icon
    await new Promise(resolve => setTimeout(resolve, 1500));

    const books = [
        { id: 1, title: "The Old Man and the Sea", author: "Ernest Hemingway", genre: "Classic" },
        { id: 2, title: "Meditations", author: "Marcus Aurelius", genre: "Philosophy" },
        { id: 3, title: "Moby Dick", author: "Herman Melville", genre: "Adventure" },
        { id: 4, title: "The Art of War", author: "Sun Tzu", genre: "Strategy" },
        { id: 5, title: "Sherlock Holmes: Complete Novels", author: "Arthur Conan Doyle", genre: "Mystery" },
        { id: 6, title: "1984", author: "George Orwell", genre: "Dystopian" },
        { id: 7, title: "The Great Gatsby", author: "F. Scott Fitzgerald", genre: "Classic" },
        { id: 8, title: "Crime and Punishment", author: "Fyodor Dostoevsky", genre: "Classic" },
        { id: 9, title: "Into the Wild", author: "Jon Krakauer", genre: "Non-fiction" },
        { id: 10, title: "Fight Club", author: "Chuck Palahniuk", genre: "Fiction" }
    ];

    res.status(200).json(books);
};
