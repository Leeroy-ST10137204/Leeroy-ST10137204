# Diamond Boutique Website

A professional website for a nail and makeup technician.

## Features
- Fully responsive design with a boutique aesthetic.
- Services section for Nails and Makeup.
- Image gallery showcasing work.
- Functional contact form with backend integration.
- Built with Node.js, Express, and Nodemailer.

## Setup

1.  **Install dependencies:**
    ```bash
    npm install
    ```

2.  **Configure environment variables:**
    Copy `.env.example` to a new file named `.env` and fill in your email credentials.
    ```bash
    cp .env.example .env
    ```

3.  **Run the server:**
    To run with real email functionality (requires `.env` setup):
    ```bash
    node server.js
    ```
    To run with a mock email service (for testing/preview):
    ```bash
    node server_mock.js
    ```

4.  **View the website:**
    Open your browser and navigate to `http://localhost:3000`.

## Technologies Used
- **Frontend:** HTML5, CSS3 (Grid/Flexbox), JavaScript (Fetch API).
- **Backend:** Node.js, Express.
- **Email:** Nodemailer.
- **Fonts:** Dancing Script & Montserrat (Google Fonts).
