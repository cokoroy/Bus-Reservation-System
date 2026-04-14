# Matdan's Bus Reservation System

A Java console-based bus ticket reservation system that allows users to book bus tickets, select seats, and generate receipts.

## Features

- **User Authentication** — Login with username and password before booking
- **Date Selection** — Choose a departure date within the current month
- **Destination Selection** — Pick from 5 available routes with fixed prices and departure times
- **Passenger Category & Pricing** — Automatic price calculation based on passenger type
- **Seat Selection** — Visual seat map with available/booked seat display
- **Multiple Ticket Booking** — Book multiple seats in a single session
- **Ticket Generation** — Unique ticket number generated per booking
- **Receipt Export** — Receipt saved to `receipt.txt` with total price and ticket numbers

## Available Destinations

| Destination   | Price (RM) | Departure Time |
|---------------|------------|----------------|
| Kuantan       | 19.60      | 08:30 AM       |
| Kuala Lumpur  | 43.50      | 12:00 PM       |
| Seremban      | 49.00      | 03:00 PM       |
| Ipoh          | 63.70      | 07:00 PM       |
| Alor Setar    | 60.50      | 11:00 PM       |

## Pricing by Category

| Category | Discount   |
|----------|------------|
| Adults   | No discount (full price) |
| Kids     | 70% off    |
| Senior   | 50% off    |

## Seat Layout

The bus has 10 rows × 3 seats per row:
- Columns **A** and **B** — double seats (side by side)
- Column **C** — single seat (across the aisle)
- Booked seats are shown as `XX`

## Login Credentials

| Field    | Value  |
|----------|--------|
| Username | matdan |
| Password | 123    |

## Requirements

- Java JDK 8 or higher
- NetBeans IDE (project includes `build.xml` and `nbproject/` configuration)

## Running the Project

### Using NetBeans

1. Open NetBeans IDE
2. Go to **File > Open Project** and select the `busreservationsystem` folder
3. Right-click the project and choose **Run**

### Using the Command Line

```bash
# Compile
javac -d build/classes src/busreservationsystem/busv4.java

# Run
java -cp build/classes busreservationsystem.busv4
```

## Project Structure

```
busreservationsystem/
├── src/
│   └── busreservationsystem/
│       ├── Busreservationsystem.java   # Entry point (stub)
│       ├── busv1.java                  # Version 1 — basic booking flow
│       ├── busv2.java                  # Version 2 — multi-ticket, receipt export
│       ├── busv3.java                  # Version 3 — per-category seat tracking
│       └── busv4.java                  # Version 4 — final version (unified seat map)
├── build.xml
├── manifest.mf
└── nbproject/
```

The source files (`busv1` through `busv4`) represent incremental development iterations. **`busv4.java`** is the latest and most complete version.

## Output

After booking, a `receipt.txt` file is generated in the working directory containing:
- All ticket numbers
- Date and time of purchase
- Total price paid
