# Airline Ticket Reservation System
## Business Context
Airlines require a system to manage flight schedules, seat booking, cancellations, and pricing.
## Design Objective
Create a system to:
•	Register passengers 

•	Manage flights and seat inventory 

•	Book/cancel tickets 

•	Handle dynamic pricing 

•	Generate booking reports 
## Main Flows
•	Flight management 
•	Seat availability tracking 
•	Ticket booking and cancellation 
•	Payment simulation 
•	Reporting 
## Business Rules
•	Each seat can be booked only once per flight 

•	Overbooking is not allowed 

•	Cancellation rules depend on time before flight 

## Constraints
•	Seat locking during booking 

•	Date/time validation required 

•	Price varies based on demand 

## Storage
•	In-memory seat matrix per flight 
## SQL Use Case
Find most profitable flights :

```sql
SELECT 
    f.flight_id,
    f.flight_number,
    SUM(b.price) AS total_revenue
FROM flight f
JOIN booking b ON f.flight_id = b.flight_id
WHERE b.status = 'BOOKED'
GROUP BY f.flight_id, f.flight_number
ORDER BY total_revenue DESC;
```

### output
<img width="1920" height="1080" alt="Screenshot 2026-05-19 160750" src="https://github.com/user-attachments/assets/de6ba419-2159-4343-996f-6b60d981e6cf" />

To Find highest booking routes :

```sql
SELECT 
    f.source,
    f.destination,
    COUNT(b.booking_id) AS total_bookings
FROM flight f
JOIN booking b ON f.flight_id = b.flight_id
WHERE b.status = 'BOOKED'
GROUP BY f.source, f.destination
ORDER BY total_bookings DESC;

```

### output

<img width="1920" height="1080" alt="Screenshot 2026-05-19 160835" src="https://github.com/user-attachments/assets/e3c5a28d-8ef8-48b0-835b-48e2c8be9d76" />


## Command line output

<img width="1920" height="1080" alt="Screenshot 2026-05-20 102326" src="https://github.com/user-attachments/assets/eeedac67-68f3-49ef-a307-6630d2497fe6" />



<img width="1920" height="1080" alt="Screenshot 2026-05-20 102342" src="https://github.com/user-attachments/assets/10524e84-b688-42b7-8d65-c526a452056d" />

