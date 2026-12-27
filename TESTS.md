# Test Cases

## Test 1: Valid Patient Registration
- Register a patient with ID 101, name Ilayda Soydan and urgency 4.
- Expected result: Patient registered successfully.

## Test 2: Duplicate Patient ID
- Register another patient using ID 101.
- Expected result: Patient ID already exists.

## Test 3: Invalid Urgency Level
- Register a patient with urgency outside the range 1-5.
- Expected result: The system rejects the invalid urgency.

## Test 4: Priority-Based Treatment
- Register patients with different urgency levels.
- Select Treat Next Patient.
- Expected result: The most urgent patient is treated first.

## Test 5: Search Existing Patient
- Search for a registered patient by ID.
- Expected result: Patient information and status are displayed.

## Test 6: Search Unknown Patient
- Search for an unregistered patient ID.
- Expected result: Patient not found.

## Test 7: Empty Waiting Queue
- Select Treat Next Patient when the waiting queue is empty.
- Expected result: No patients waiting.

## Performance Testing
- Select option 9 from the main menu.
- Run simulations with 100, 1000 and 10000 patients.
- Compare Priority Queue and FIFO Queue.
- Record execution times, average waiting times and maximum waiting times.

## Test Evidence
Test screenshots and performance results are included in the technical report.