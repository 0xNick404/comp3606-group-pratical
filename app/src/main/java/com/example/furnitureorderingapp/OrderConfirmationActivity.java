package com.example.furnitureorderingapp;

import android.content.Intent;
import android.os.Bundle;import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class OrderConfirmationActivity extends AppCompatActivity {
    // Views
    private Button btnCreateReceipt, btnOpenReceipt, btnUpdateShopping, btnUpdateReceipt;
    private TextView tvOrderContent;

    // Data - We hold the latest data in a Receipt object
    private Receipt currentReceipt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_confirmation);

        // Find views
        btnCreateReceipt = findViewById(R.id.btnCreateReceipt);
        btnOpenReceipt = findViewById(R.id.btnOpenReceipt);
        btnUpdateShopping = findViewById(R.id.btnUpdateShopping);
        btnUpdateReceipt = findViewById(R.id.btnUpdateReceipt);
        tvOrderContent = findViewById(R.id.tvOrderContent);

        // --- NEW OBJECT-ORIENTED LOGIC ---
        // Get the latest data from the Intent and create a Receipt object from it.
        Intent intent = getIntent();
        String customerName = intent.getStringExtra("USER_FULL_NAME");
        String shippingDate = intent.getStringExtra("SHIP_DATE");
        int total = intent.getIntExtra("TOTAL", 0);
        ArrayList<String> items = intent.getStringArrayListExtra("ITEMS");
        // Create a Receipt object to hold the current order state.
        currentReceipt = new Receipt(customerName, shippingDate, total, items);

        // --- Logic to set initial button states ---
        if (Cart.getInstance().hasInitialOrderBeenSaved()) {
            // An order was saved before, so we are in "update" mode.
            tvOrderContent.setText("Previous receipt is saved. \n\nNew order data is ready. Click 'Update Receipt' to save the changes.");
            btnCreateReceipt.setVisibility(View.GONE);
            btnUpdateReceipt.setVisibility(View.VISIBLE);
            btnOpenReceipt.setEnabled(true);
            btnUpdateShopping.setEnabled(true);
        } else {
            // This is a new order.
            tvOrderContent.setText("Your new order is ready to be saved.");
            btnCreateReceipt.setVisibility(View.VISIBLE);
            btnUpdateReceipt.setVisibility(View.GONE);
            btnOpenReceipt.setEnabled(false);
            btnUpdateShopping.setEnabled(false);
        }
    }

    public void onCreateReceiptClick(View view) {
        saveOrUpdateFile();
    }

    public void onUpdateReceiptClick(View view) {
        // Read the old receipt object from the file
        Receipt oldReceipt = ReceiptFileManager.readReceipt(this);
        if (oldReceipt != null && currentReceipt != null) {
            // Update the old object with data from the new cart
            oldReceipt.updateOrder(currentReceipt.getItems(), currentReceipt.getTotalCost());
            // Now save the MODIFIED old object back to the file
            if (ReceiptFileManager.saveReceipt(this, oldReceipt)) {
                Toast.makeText(this, "Receipt object updated successfully!", Toast.LENGTH_LONG).show();
                Cart.getInstance().markOrderAsSaved();
                onOpenReceiptClick(null); // Show the updated content
            } else {
                Toast.makeText(this, "Error: Could not update the receipt.", Toast.LENGTH_LONG).show();
            }
        }
    }

    private void saveOrUpdateFile() {
        if (ReceiptFileManager.saveReceipt(this, currentReceipt)) {
            Toast.makeText(this, "Receipt object saved to receipt.obj!", Toast.LENGTH_LONG).show();
            Cart.getInstance().markOrderAsSaved(); // Mark state in singleton
            // Update UI
            btnCreateReceipt.setVisibility(View.GONE);
            btnUpdateReceipt.setVisibility(View.VISIBLE);
            btnOpenReceipt.setEnabled(true);
            btnUpdateShopping.setEnabled(true);
        } else {
            Toast.makeText(this, "Error: Could not save the receipt object.", Toast.LENGTH_LONG).show();
        }
    }

    public void onOpenReceiptClick(View view) {
        Receipt savedReceipt = ReceiptFileManager.readReceipt(this);
        if (savedReceipt != null) {
            tvOrderContent.setText(savedReceipt.toString()); // Use the object's toString() method
            Toast.makeText(this, "Displaying content from receipt.obj", Toast.LENGTH_SHORT).show();
        } else {
            tvOrderContent.setText("Could not read receipt file. It may not exist yet.");
        }
    }

    public void onUpdateShoppingClick(View view) {
        Toast.makeText(this, "Returning to shop to modify your order...", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, HomepageActivity.class);
        intent.putExtra("USER_FULL_NAME", currentReceipt.getCustomerName());
        startActivity(intent);
        finish();
    }
}
