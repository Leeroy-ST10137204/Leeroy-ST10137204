require('dotenv').config();
const express = require('express');

const app = express();
const PORT = process.env.PORT || 8080;

app.use(express.static('public'));
app.use(express.json());

app.post('/send-email', async (req, res) => {
    const { name, email, message } = req.body;

    console.log('--- MOCK EMAIL START ---');
    console.log(`To: ${process.env.EMAIL_USER || 'admin@diamondboutique.com'}`);
    console.log(`From: ${email}`);
    console.log(`Reply-To: ${email}`);
    console.log(`Subject: New contact form submission from ${name}`);
    console.log(`Message: ${message}`);
    console.log('--- MOCK EMAIL END ---');

    res.status(200).send('Email sent successfully');
});

app.listen(PORT, '0.0.0.0', () => {
    console.log(`Mock server is running on http://0.0.0.0:${PORT}`);
});
