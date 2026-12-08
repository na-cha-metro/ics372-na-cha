# Assignment 3: Na Cha

## Part 1: Who Else Can Change It?
### 1a: The Starter's Collections
| Collection | Owner | How another class gets it | Every class, other than the owner, that can change it |
| - | - | - | - |
| every reservation | `ReservationBook` | `getReservations()` | `ArrivalsReport`, `BookingDesk`, `StayDesk` |
| every room | `RoomCatalog` | `getRooms()` | `BookingDesk` |
| a reservation's booked rates | `Reservation` | `getBookedRates()` | `ArrivalsReport`, `BookingDesk`, `ReservationBook`, `StayDesk` |

### 1b: What ArrivalsCheck Printed
```
Arrivals on Nov 12:
  Ana Okafor, room 201
Rooms for Nov 20 to Nov 22, 3 guests:
  Room 201 (Deluxe)
  Room 301 (Suite)
```

### 1c: Your Collections
| Collection | Owner | What another class gets | Every class, other than the owner, that can change it |
| - | - | - | - |
| every reservation | `ReservationBook` | a copy | none |
| every room | `RoomCatalog` | a copy | none |
| a reservation's booked rates | `Reservation` | a copy | none |

## Part 2: Who Needs to Know?
### 2a: The Calls Table

### 2b: What the Room Board Costs in the Starter

### 2c: What Another Screen Costs in Yours

## Part 3: Rate Plans
### 3a: The Long Stay Commit

### 3b: Check-Out

## Part 4: The Front Desk Screen
### 4a: Who the Clerk Talks To

### 4b: The MVC Diagram

### 4c: Packages

### 4d: A Check-In, Start to Finish
