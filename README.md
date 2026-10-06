# ChocAn Data Processing System

A console-based Java application that simulates the **Chocoholics Anonymous (ChocAn)** data processing system. It lets providers bill for services, operators manage member and provider records, and managers run the weekly accounting procedure that produces member, provider, and summary reports.

## Features

- **Provider Terminal**
  - Log in with a provider ID
  - Bill ChocAn: validate a member card, enter the service date and code, confirm the service, add comments, and record the fee
  - Request the Provider Directory (written to `ProviderDirectory.txt`)
- **Manager Interface**
  - Run the main accounting procedure to generate weekly reports
- **Operator Interface**
  - Add, edit, and delete members
  - Add, edit, and delete providers
- **Main Accounting Procedure**
  - One report file per serviced member
  - One report file per active provider (with total consultations and total fee)
  - An accounts payable `SummaryReport.txt` for the manager
- **Persistence**
  - Members and providers are saved to `members.csv` and `providers.csv` on exit and reloaded at startup

## Project Structure

| File | Description | Author |
|------|-------------|--------|
| `Main.java` | Entry point; role selection and menu navigation (Provider, Manager, Operator); saves data on exit | Reagan Kyle |
| `ChocAnDataCenter.java` | Central controller: ID validation, member/provider management, service records, CSV persistence, report delegation | Usaid Siddiqui |
| `Member.java` | Member model (name, ID, address, suspension status) with CSV conversion | Adam Rakestraw |
| `Provider.java` | Provider model (name, ID, address) with CSV conversion | Ishit Bansal |
| `Service.java` | Service directory entry (code, name, fee) | Arya Arun |
| `ServiceRecord.java` | A single billed service (timestamps, provider/member IDs, code, fee, comments) | Jason Liu |
| `ReportGenerator.java` | Generates member, provider, and summary reports | Advaith Teegalapalli |

## Requirements

- Java Development Kit (JDK) 8 or newer (uses `java.time` and try-with-resources)

## Build and Run

From the project folder:

```bash
javac *.java
java Main
```

## Usage

On launch, the main menu appears:

```
--- ChocAn System Terminal ---
1. Provider Terminal
2. Manager Interface
3. Operator Interface
4. Run Main Accounting Procedure
5. Exit
```

### Typical workflow

1. Choose **3 (Operator Interface)** and add at least one member and one provider (IDs are 9 digits).
2. Choose **1 (Provider Terminal)**, log in with the provider ID, and select **Bill ChocAn**.
3. Enter the member ID, date of service (`MM-DD-YYYY`), and a valid service code, then confirm.
4. Choose **4** (or the Manager Interface) to generate the weekly reports.
5. Choose **5** to save data and exit.

### Default Service Directory

| Code | Service | Fee |
|------|---------|-----|
| `598470` | Dietitian | $100.00 |
| `883948` | Aerobics | $50.00 |
| `111111` | General Checkup | $75.00 |

## Generated Files

| File | Contents |
|------|----------|
| `members.csv` | Saved members (`name,id,address,city,state,zip,isSuspended`) |
| `providers.csv` | Saved providers (`name,id,address,city,state,zip`) |
| `ProviderDirectory.txt` | Service names, codes, and fees |
| `<MemberName>_<date>.txt` | Member's weekly report |
| `<ProviderName>_<date>.txt` | Provider's weekly report with totals |
| `SummaryReport.txt` | Providers paid, total consultations, total fees |

## Architecture Overview

```
Main (UI / menus)
  └── ChocAnDataCenter (controller)
        ├── List<Member>
        ├── List<Provider>
        ├── List<Service>        (service directory)
        ├── List<ServiceRecord>  (billing log)
        └── ReportGenerator      (weekly reports)
```

## Known Limitations

- **Service records are not persisted.** Only members and providers are saved, so billed services are lost on exit.
- **CSV parsing uses `split(",")`.** Commas inside names or addresses will corrupt saved data.
- **No input validation** for ID length (9 digits), service date format, or duplicate IDs.
- **Reports may throw `NullPointerException`** if a member or provider referenced by a service record has been deleted.
- **Report filenames are based on names**, so two people with the same name will overwrite each other's report.
- **Suspension status** can be loaded from CSV but there is no menu option to suspend a member.
- The provider directory "email" is simulated by writing a file.
- The Operator "edit" options only update the name.

## Possible Improvements

- Persist service records to CSV
- Add a suspend/reactivate option in the Operator menu
- Validate IDs, dates, and service codes
- Use a CSV library or quoted fields for robust persistence
- Name report files by ID rather than name
- Add unit tests for `ChocAnDataCenter` and `ReportGenerator`
