# Consultant Service

A Spring Boot application that handles customer queries, stores them in a PostgreSQL database, and sends notifications via WhatsApp using Twilio.

## Prerequisites

- Java 17 or higher
- Maven
- PostgreSQL
- Twilio account with WhatsApp Sandbox access

## Setup

1. **Database Setup**
   ```sql
   CREATE DATABASE consultant_db;
   CREATE USER postgres WITH PASSWORD 'postgres';
   GRANT ALL PRIVILEGES ON DATABASE consultant_db TO postgres;
   ```

2. **Twilio Setup**
   - Create a Twilio account at https://www.twilio.com/
   - Get your Account SID and Auth Token from the Twilio Console
   - Set up WhatsApp Sandbox: https://www.twilio.com/console/sms/whatsapp/sandbox

3. **Environment Variables**
   Create a `.env` file in the project root:
   ```
   export TWILIO_ACCOUNT_SID=your_account_sid
   export TWILIO_AUTH_TOKEN=your_auth_token
   export TWILIO_WHATSAPP_NUMBER=+14155238886  # Twilio's WhatsApp Sandbox number
   ```

4. **Build and Run**
   ```bash
   # Source environment variables
   source .env
   
   # Build the application
   mvn clean install
   
   # Run the application
   mvn spring-boot:run
   ```

## API Endpoints

### Submit a Query
- **URL**: `POST /api/queries`
- **Request Body**:
  ```json
  {
    "name": "John Doe",
    "email": "john@example.com",
    "phoneNumber": "+1234567890",
    "query": "I have a question about your services.",
    "preferredContactMethod": "WHATSAPP"
  }
  ```
- **Success Response**: 201 Created
  ```json
  {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "phoneNumber": "+1234567890",
    "query": "I have a question about your services.",
    "preferredContactMethod": "WHATSAPP",
    "createdAt": "2025-08-10T09:30:00",
    "status": "NOTIFIED"
  }
  ```

## Testing WhatsApp

1. Send a message to your Twilio WhatsApp Sandbox number with the join code provided in the Twilio Console
2. Submit a query using the API
3. You should receive a WhatsApp message with the query details

## Configuration

Update the following in `src/main/resources/application.properties` as needed:
- Database connection details
- Server port
- Logging levels

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
