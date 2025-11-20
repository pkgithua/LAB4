# Rent Management App

A simple Android application demonstrating navigation between activities and data passing using Intents.

## Features

### Phase 1 - Navigation Between Activities
- **MainActivity**: Entry point with welcome screen and navigation button
- **RentDetailsActivity**: Displays rent details screen
- Explicit Intent navigation implemented

### Phase 2 - Passing Data Between Screens
- Input fields for tenant name and rent amount
- Data passed using `putExtra()` and retrieved using `getStringExtra()`
- Data validation before navigation

### Phase 3 - Bonus Feature
- **PaymentHistoryFragment**: Fragment showing dummy payment history data
- Demonstrates Fragment usage within an Activity

## Project Structure

```
RentManagementApp/
├── src/
│   └── main/
│       ├── java/com/example/rentmanagementapp/
│       │   ├── MainActivity.kt
│       │   ├── RentDetailsActivity.kt
│       │   └── PaymentHistoryFragment.kt
│       ├── res/
│       │   ├── layout/
│       │   │   ├── activity_main.xml
│       │   │   ├── activity_rent_details.xml
│       │   │   └── fragment_payment_history.xml
│       │   └── values/
│       │       └── strings.xml
│       └── AndroidManifest.xml
├── build.gradle
├── app/build.gradle
└── settings.gradle
```

## Implementation Details

### MainActivity
- Uses `findViewById()` for UI components
- Validates input before navigation
- Passes data using Intent extras:
  - `TENANT_NAME`
  - `RENT_AMOUNT`

### RentDetailsActivity
- Receives data using `getStringExtra()`
- Displays tenant information
- Contains PaymentHistoryFragment as bonus feature

### PaymentHistoryFragment
- Simple ListView with dummy payment history data
- Demonstrates Fragment lifecycle and usage

## Requirements Met

✅ Activity creation (MainActivity, RentDetailsActivity)  
✅ Navigation using explicit intents  
✅ Data passing using putExtra() and getStringExtra()  
✅ Input validation  
✅ Bonus feature (Fragment implementation)  

## How to Run

1. Open the project in Android Studio
2. Sync Gradle files
3. Run on an emulator or physical device
4. Enter tenant name and rent amount
5. Click "View Rent Details" button
6. See the details displayed with payment history

## Key Code Snippets

### Navigation with Data Passing
```kotlin
val intent = Intent(this, RentDetailsActivity::class.java)
intent.putExtra("TENANT_NAME", tenantName)
intent.putExtra("RENT_AMOUNT", rentAmount)
startActivity(intent)
```

### Receiving Data
```kotlin
val tenantName = intent.getStringExtra("TENANT_NAME")
val rentAmount = intent.getStringExtra("RENT_AMOUNT")
```
