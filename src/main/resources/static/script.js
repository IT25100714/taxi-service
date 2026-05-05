document.addEventListener('DOMContentLoaded', function() {
    const stars = document.querySelectorAll('.star-rating label');
    const commentBox = document.getElementById('comment');

    // 1. Add a fun hover effect to stars
    stars.forEach(star => {
        star.addEventListener('mouseover', () => {
            star.style.transform = 'rotate(15deg) scale(1.2)';
        });
        star.addEventListener('mouseout', () => {
            star.style.transform = 'rotate(0deg) scale(1)';
        });
    });

    // 2. Client-side validation: Don't allow empty "terrible" reviews
    const form = document.querySelector('form');
    form.addEventListener('submit', function(e) {
        const rating = document.querySelector('input[name="rating"]:checked');
        if (!rating) {
            e.preventDefault();
            alert("Please select a star rating before submitting!");
        }
    });
});