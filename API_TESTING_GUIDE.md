# TenderTrack - API Testing Guide

## 🧪 Quick API Testing with cURL

### Prerequisites

- Backend running on `http://localhost:8080/api`
- cURL installed or use Postman

## 📌 Tender Management API

### 1. Create a Tender

```bash
curl -X POST http://localhost:8080/api/v1/tenders \
  -H "Content-Type: application/json" \
  -d '{
    "tenderNumber": "TENDER-2024-001",
    "title": "Office Supplies Procurement",
    "description": "Procurement of various office supplies including stationery, furniture, and equipment",
    "category": "Supplies",
    "createdDate": "2024-01-01T10:00:00",
    "closingDate": "2024-02-01T17:00:00",
    "status": "Open"
  }'
```

**Expected Response** (201 Created):
```json
{
  "id": 1,
  "tenderNumber": "TENDER-2024-001",
  "title": "Office Supplies Procurement",
  ...
}
```

### 2. Get All Tenders

```bash
curl -X GET http://localhost:8080/api/v1/tenders
```

**Expected Response** (200 OK):
```json
[
  {
    "id": 1,
    "tenderNumber": "TENDER-2024-001",
    "title": "Office Supplies Procurement",
    ...
  }
]
```

### 3. Get Tender by ID

```bash
curl -X GET http://localhost:8080/api/v1/tenders/1
```

### 4. Update a Tender

```bash
curl -X PUT http://localhost:8080/api/v1/tenders/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Office Supplies",
    "status": "Closed",
    "closingDate": "2024-02-15T17:00:00",
    "description": "Updated description",
    "category": "Supplies"
  }'
```

### 5. Delete a Tender

```bash
curl -X DELETE http://localhost:8080/api/v1/tenders/1
```

**Expected Response** (204 No Content)

### 6. Search Tenders by Keyword

```bash
curl -X GET "http://localhost:8080/api/v1/tenders/search/keyword?keyword=office"
```

### 7. Find Tenders by Category

```bash
curl -X GET http://localhost:8080/api/v1/tenders/category/Supplies
```

### 8. Find Tenders by Status

```bash
curl -X GET http://localhost:8080/api/v1/tenders/status/Open
```

## 📌 Tender Items API

### 1. Create a Tender Item

First, create a tender (ID: 1) using the above endpoint.

```bash
curl -X POST http://localhost:8080/api/v1/tender-items \
  -H "Content-Type: application/json" \
  -d '{
    "tenderId": 1,
    "itemCode": "ITEM-001",
    "itemName": "A4 Paper - 500 sheets",
    "description": "White A4 paper for office use",
    "unit": "Ream",
    "quantity": 100,
    "rate": 250.00,
    "specification": "80 GSM, White, 500 sheets per ream",
    "category": "Supplies"
  }'
```

**Expected Response** (201 Created):
```json
{
  "id": 1,
  "tenderId": 1,
  "itemCode": "ITEM-001",
  "itemName": "A4 Paper - 500 sheets",
  "rate": 250.00,
  "totalAmount": 25000.00,
  ...
}
```

### 2. Get Items for a Tender

```bash
curl -X GET http://localhost:8080/api/v1/tender-items/tender/1
```

### 3. Get Item by ID

```bash
curl -X GET http://localhost:8080/api/v1/tender-items/1
```

### 4. Update a Tender Item

```bash
curl -X PUT http://localhost:8080/api/v1/tender-items/1 \
  -H "Content-Type: application/json" \
  -d '{
    "tenderId": 1,
    "itemName": "A4 Paper - 500 sheets - Updated",
    "unit": "Ream",
    "quantity": 150,
    "rate": 240.00,
    "specification": "80 GSM, White, 500 sheets per ream",
    "category": "Supplies"
  }'
```

### 5. Delete a Tender Item

```bash
curl -X DELETE http://localhost:8080/api/v1/tender-items/1
```

### 6. Search Items by Keyword

```bash
curl -X GET "http://localhost:8080/api/v1/tender-items/search/keyword?keyword=paper"
```

### 7. Find Items by Category

```bash
curl -X GET http://localhost:8080/api/v1/tender-items/category/Supplies
```

### 8. Find Items by Category Sorted by Rate

```bash
curl -X GET http://localhost:8080/api/v1/tender-items/category/Supplies/sorted-by-rate
```

**Response**: Items sorted from lowest to highest rate (best for rate comparison)

### 9. Find Items in Rate Range

```bash
curl -X GET "http://localhost:8080/api/v1/tender-items/rate-range?minRate=100&maxRate=500"
```

**Response**: All items with rates between 100 and 500

## 📊 Complete Test Workflow

### Scenario: Adding Multiple Items for Rate Comparison

#### Step 1: Create a Tender
```bash
curl -X POST http://localhost:8080/api/v1/tenders \
  -H "Content-Type: application/json" \
  -d '{
    "tenderNumber": "TENDER-2024-PAPER",
    "title": "Paper Products Procurement",
    "description": "Procurement of paper products",
    "category": "Office",
    "createdDate": "2024-01-01T10:00:00",
    "closingDate": "2024-02-01T17:00:00",
    "status": "Open"
  }'
```
Note the returned `id` (e.g., 2)

#### Step 2: Add First Item (Vendor A)
```bash
curl -X POST http://localhost:8080/api/v1/tender-items \
  -H "Content-Type: application/json" \
  -d '{
    "tenderId": 2,
    "itemCode": "PAPER-A",
    "itemName": "A4 Paper Premium",
    "unit": "Ream",
    "quantity": 100,
    "rate": 280.00,
    "specification": "100 GSM, Premium White",
    "category": "Paper"
  }'
```

#### Step 3: Add Second Item (Vendor B)
```bash
curl -X POST http://localhost:8080/api/v1/tender-items \
  -H "Content-Type: application/json" \
  -d '{
    "tenderId": 2,
    "itemCode": "PAPER-B",
    "itemName": "A4 Paper Standard",
    "unit": "Ream",
    "quantity": 100,
    "rate": 240.00,
    "specification": "80 GSM, Standard White",
    "category": "Paper"
  }'
```

#### Step 4: Add Third Item (Vendor C)
```bash
curl -X POST http://localhost:8080/api/v1/tender-items \
  -H "Content-Type: application/json" \
  -d '{
    "tenderId": 2,
    "itemCode": "PAPER-C",
    "itemName": "A4 Paper Economy",
    "unit": "Ream",
    "quantity": 100,
    "rate": 220.00,
    "specification": "75 GSM, Economy White",
    "category": "Paper"
  }'
```

#### Step 5: Get Sorted Rate Comparison
```bash
curl -X GET http://localhost:8080/api/v1/tender-items/category/Paper/sorted-by-rate
```

**Response**: All papers sorted by rate (lowest first)
- PAPER-C: ₹220 (best rate)
- PAPER-B: ₹240
- PAPER-A: ₹280 (premium)

## 🛠️ Testing with Postman

### Alternative: Use Postman for GUI Testing

1. **Download Postman** from https://www.postman.com/downloads/
2. **Create New Request**:
   - URL: `http://localhost:8080/api/v1/tenders`
   - Method: `POST`
   - Headers: `Content-Type: application/json`
   - Body: JSON data

### Postman Collection

Save as `TenderTrack.postman_collection.json`:

```json
{
  "info": {
    "name": "TenderTrack API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Tenders",
      "item": [
        {
          "name": "Get All Tenders",
          "request": {
            "method": "GET",
            "url": "http://localhost:8080/api/v1/tenders"
          }
        },
        {
          "name": "Create Tender",
          "request": {
            "method": "POST",
            "url": "http://localhost:8080/api/v1/tenders",
            "body": {
              "mode": "raw",
              "raw": "{\"tenderNumber\": \"TENDER-2024-001\", ...}"
            }
          }
        }
      ]
    }
  ]
}
```

## 🧪 Error Scenarios

### 1. Tender Not Found

```bash
curl -X GET http://localhost:8080/api/v1/tenders/999
```

**Response** (500 or 404):
```json
{
  "error": "Tender not found with ID: 999"
}
```

### 2. Invalid Request Data

```bash
curl -X POST http://localhost:8080/api/v1/tenders \
  -H "Content-Type: application/json" \
  -d '{
    "tenderNumber": "TENDER-001"
    // Missing required fields
  }'
```

**Response** (400 Bad Request):
```json
{
  "error": "Validation error"
}
```

### 3. Duplicate Tender Number

```bash
# Create first tender
curl -X POST ... (with tenderNumber: "TENDER-001")

# Try to create duplicate
curl -X POST ... (with same tenderNumber: "TENDER-001")
```

**Response** (400/409 Conflict):
```json
{
  "error": "Tender number already exists"
}
```

## 📈 Performance Testing

### Test Response Times

```bash
# Measure response time
curl -w "Response time: %{time_total}s\n" \
  -X GET http://localhost:8080/api/v1/tenders

# Get detailed timing
curl -w "@curl-format.txt" \
  -X GET http://localhost:8080/api/v1/tenders
```

### Load Testing with Apache Bench

```bash
# Test with 100 requests, 10 concurrent
ab -n 100 -c 10 http://localhost:8080/api/v1/tenders
```

## 🔍 Debugging Tips

### 1. View Response Headers

```bash
curl -i -X GET http://localhost:8080/api/v1/tenders
```

### 2. Pretty Print JSON

```bash
curl -X GET http://localhost:8080/api/v1/tenders | json_pp
# or
curl -X GET http://localhost:8080/api/v1/tenders | jq
```

### 3. Save Response to File

```bash
curl -X GET http://localhost:8080/api/v1/tenders > tenders.json
```

### 4. Use Verbose Mode

```bash
curl -v -X GET http://localhost:8080/api/v1/tenders
```

## 📝 Sample Test Data

Ready-to-use test data for creating tenders and items:

### Tender 1: Office Supplies
```json
{
  "tenderNumber": "TENDER-2024-OFFICE",
  "title": "Office Supplies",
  "category": "Supplies",
  "createdDate": "2024-01-01T10:00:00",
  "closingDate": "2024-02-01T17:00:00",
  "status": "Open"
}
```

### Item Data
```json
{
  "itemCode": "STAP-001",
  "itemName": "Stapler Heavy Duty",
  "unit": "Piece",
  "quantity": 50,
  "rate": 450.00,
  "specification": "Metal body, 50 sheet capacity",
  "category": "Equipment"
}
```

## 🎯 Testing Checklist

- [ ] Backend server is running
- [ ] Can create a tender
- [ ] Can retrieve all tenders
- [ ] Can get tender by ID
- [ ] Can update a tender
- [ ] Can delete a tender
- [ ] Can search tenders
- [ ] Can filter by category
- [ ] Can filter by status
- [ ] Can create tender items
- [ ] Can retrieve items
- [ ] Can compare rates (sorted by rate)
- [ ] Can filter by rate range
- [ ] Error handling works properly

---

**API Testing Status**: Ready ✅
**Documentation Version**: 1.0.0

For API documentation with all request/response models, see `backend/README.md`

