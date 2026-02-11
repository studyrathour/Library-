document.addEventListener('DOMContentLoaded', () => {
    const loadingContainer = document.getElementById('loading');
    const booksGrid = document.getElementById('books-grid');

    // Fetch books from the API
    fetch('/api/books')
        .then(response => {
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            return response.json();
        })
        .then(books => {
            // Hide loading icon
            loadingContainer.classList.add('hidden');

            // Show books grid
            booksGrid.classList.remove('hidden');

            // Render books
            books.forEach(book => {
                const card = createBookCard(book);
                booksGrid.appendChild(card);
            });
        })
        .catch(error => {
            console.error('Error fetching books:', error);
            loadingContainer.innerHTML = '<p style="color: red;">Failed to retrieve the library archives. Please try again later.</p>';
        });
});

function createBookCard(book) {
    const card = document.createElement('div');
    card.className = 'book-card';

    const title = document.createElement('h2');
    title.className = 'book-title';
    title.textContent = book.title;

    const author = document.createElement('p');
    author.className = 'book-author';
    author.textContent = book.author;

    const genre = document.createElement('p');
    genre.className = 'book-genre';
    genre.textContent = book.genre;

    card.appendChild(title);
    card.appendChild(author);
    card.appendChild(genre);

    return card;
}
