document.addEventListener('DOMContentLoaded', () => {
    const contactForm = document.querySelector('#contact form');
    const bookingForm = document.querySelector('#booking-form-element');

    if (contactForm) {
        contactForm.addEventListener('submit', async (event) => {
            event.preventDefault();

            const formData = new FormData(contactForm);
            const response = await fetch('/contact', {
                method: 'POST',
                body: new URLSearchParams(formData)
            });

            if (response.ok) {
                const message = await response.text();
                alert(message);
                contactForm.reset();
            } else {
                alert('There was an error sending your message. Please try again later.');
            }
        });
    }

    if (bookingForm) {
        bookingForm.addEventListener('submit', async (event) => {
            event.preventDefault();

            const formData = new FormData(bookingForm);
            const response = await fetch('/book-appointment', {
                method: 'POST',
                body: new URLSearchParams(formData)
            });

            if (response.ok) {
                const message = await response.text();
                alert(message);
                bookingForm.reset();
            } else {
                alert('There was an error booking your appointment. Please try again later.');
            }
        });
    }
});
