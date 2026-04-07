document.getElementById('year').textContent = new Date().getFullYear();

document.getElementById('contact-form').addEventListener('submit', async (e) => {
    e.preventDefault();

    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;
    const message = document.getElementById('message').value;
    const responseDiv = document.getElementById('form-response');

    responseDiv.innerHTML = 'Sending message...';

    try {
        const response = await fetch('/send-email', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ name, email, message })
        });

        if (response.ok) {
            responseDiv.innerHTML = 'Message sent successfully! We will get back to you soon.';
            responseDiv.style.color = 'green';
            document.getElementById('contact-form').reset();
        } else {
            responseDiv.innerHTML = 'Failed to send message. Please try again later.';
            responseDiv.style.color = 'red';
        }
    } catch (error) {
        console.error('Error sending form:', error);
        responseDiv.innerHTML = 'Error sending message. Please check your internet connection and try again.';
        responseDiv.style.color = 'red';
    }
});
