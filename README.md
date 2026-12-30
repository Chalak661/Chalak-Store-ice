# CHALAK STORE PRO

Android offline inventory and store-management starter project.

## Included
- Sorani Kurdish interface, black/gold theme, IQD display
- Dashboard
- Product records (name, stock quantity, purchase price, selling price)
- Sales records and basic sales totals
- Purchases, customers, suppliers, favorites, expenses and payments records
- Basic report screen
- Local storage with Android SharedPreferences
- GitHub Actions workflow to build a debug APK

## Build on GitHub
1. Create a new repository and upload the contents of this folder (not the ZIP file itself).
2. Keep the default branch named `main`.
3. Open **Actions** and run **Build CHALAK STORE APK**.
4. Open the successful run, find **Artifacts**, and download `CHALAK-STORE-APK`.
5. Extract the artifact ZIP to get `app-debug.apk`.

## Important
This is a clean starter rebuild, not a migration of data from an older installed app.
The app stores data locally on the device. Uninstalling the app or clearing its data may erase records.
Test with sample records before using it for real store accounting. The sales and purchase screens are basic record-entry modules; they do not yet implement a full invoice, barcode, customer-ledger, or stock-audit workflow.
