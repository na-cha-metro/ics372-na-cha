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
| Called from | Class it calls | What for | Part of the job? |
| - | - | - | - |
| `StayDesk.checkIn` | `Reservation` | checks in the room and returns the room number | yes |
| `StayDesk.checkOut` | `Reservation`, `Bill` | checks out the room and returns a bill | yes |
| `RoomCatalog.takeOutOfService` | `Room` | mark room out for maintenance repair | yes |

### 2b: What the Room Board Costs in the Starter
```
Files that change: 6
-src\main\java\edu\metrostate\oodi\hotel\model\OccupiedListener.java

-src\main\java\edu\metrostate\oodi\hotel\model\RoomCatalog.java

-src\main\java\edu\metrostate\oodi\hotel\model\StayDesk.java

-src\main\java\edu\metrostate\oodi\hotel\model\HousekeepingListener.java

-src\main\java\edu\metrostate\oodi\hotel\model\MaintenaceListener.java

-src\main\java\edu\metrostate\oodi\hotel\view\RoomBoard.java

Import lines in model that name a class from view, before and after: 2
and 0
```

### 2c: What Another Screen Costs in Yours
```
Files that change: 2
-src\main\java\edu\metrostate\oodi\hotel\model\StayDesk.java

-src\main\java\edu\metrostate\oodi\hotel\view\HousekeepingList.java

Model files that change: 1
```
I just want to also comment that technically we can implement the same `HousekeepingListener`, but for the new screen instead.

## Part 3: Rate Plans
### 3a: The Long Stay Commit
```
$ git show --stat
commit de3314faaea5bd55fe4678a41579c68b537972a0 (HEAD -> main, origin/main, origin/HEAD)
Author: Na Cha <na.cha@my.metrostate.edu>
Date:   Wed Dec 9 00:43:35 2026 -0600

    assignment-3: long stay rate plan

 .../oodi/hotel/model/PlanRateLongStay.java         | 29 ++++++++++++++++++++++
 1 file changed, 29 insertions(+)

```

### 3b: Check-Out
```
- **Changed so check-out charges the plan's rates:** PlanRateLongStay.java
- **Why:** Added/changed to adjust for long stay, based on the hotel rate plans. Clerk picks the plan, and if the plan can be used for rate calculations.
```

## Part 4: The Front Desk Screen
### 4a: Who the Clerk Talks To
| Job | Class that does it in the starter | Class the clerk calls in yours |
| - | - | - |
| find rooms | `BookingDesk` | `FrontDesk` |
| reserve | `BookingDesk` | `FrontDesk` |
| cancel | `BookingDesk` | `FrontDesk` |
| see today's arrivals | `ArrivalsReport` | `FrontDesk` |
| check in | `StayDesk` | `FrontDesk` |
| check out | `StayDesk` | `FrontDesk` |
| report a repair | `RoomCatalog` | `FrontDesk` |

### 4b: The MVC Diagram
```mermaid

classDiagram
  class FrontDeskController {
    +findRooms(checkIn : localDate, checkOut : LocalDate, numberOfGuests : int): List~Room~
    +reserve(roomNumber : int, checkIn : LocalDate, checkOut : LocalDate, numberOfGuests : int, name : String, email : String, phone : String, today : LocalDate, plan : PlanRate): Reservation
    +cancel(confirmationNumber : int): Reservation
    +todaysArrivals(today : LocalDate): List~Reservation~
    +checkIn(confirmationNumber : int, now : LocalDateTime): int
    +checkOut(roomNumber : int, now : LocalDateTime): Bill
    +reportRepair(roomNumber : int): Room
  }

  class FrontDesk {
    -BookingDesk bookingDesk 
    -ArrivalsReport arrivalsReport 
    -StayDesk stayDesk 
    -RoomCatalog roomCatalog

    +findRooms(checkIn : localDate, checkOut : LocalDate, numberOfGuests : int): List~Room~
    +reserve(roomNumber : int, checkIn : LocalDate, checkOut : LocalDate, numberOfGuests : int, name : String, email : String, phone : String, today : LocalDate, plan : PlanRate): Reservation
    +cancel(confirmationNumber : int): Reservation
    +todaysArrivals(today : LocalDate): List~Reservation~
    +checkIn(confirmationNumber : int, now : LocalDateTime): int
    +checkOut(roomNumber : int, now : LocalDateTime): Bill
    +reportRepair(roomNumber : int): Room
  }

  class RoomBoard {
    +onOccupancyUpdated(room : Room): void
    +onHouseKeepingUpdated(room : Room): void
    +onMaintenanceUpdated(room : Room): void
  }

  class OccupiedListener {
    <<interface>>
    +onOccupancyUpdated(room : Room): void
  }

  class HousekeepingListener {
    <<interface>>
    +onHouseKeepingUpdated(room : Room): void
  }

  class MaintenanceListener {
    <<interface>>
    +onMaintenanceUpdated(room : Room): void
  }

  FrontDeskController --> FrontDesk
  OccupiedListener <|.. RoomBoard
  HousekeepingListener <|.. RoomBoard
  MaintenanceListener <|.. RoomBoard
```

### 4c: Packages
| Class | Package |
| - | - |
| `FrontDeskController` | controller |
| `FrontDesk` | model |
| `OccupiedListener` | model |
| `HousekeepingListener` | model |
| `MaintenanceListener` | model |
| `RoomBoard` | model |

### 4d: A Check-In, Start to Finish
1. `FrontDeskController.checkIn`
2. `FrontDesk.checkIn`
3. `StayDesk.checkIn`
4. `Reservation.find`
5. `Reservation.checkIn`
6. `StayDesk.notfiyListenersOccupancy`
7. `OccupiedListener.onOccupancyUpdated`
8. `RoomBoard.onOccupancyUpdated`