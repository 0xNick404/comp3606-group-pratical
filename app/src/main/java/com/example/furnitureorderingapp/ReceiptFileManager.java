package com.example.furnitureorderingapp;

import android.content.Context;
import android.util.Log;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class ReceiptFileManager {
    private static final String FILENAME = "receipt.obj"; // Use a different extension for object files
    private static final String TAG = "ReceiptFileManager";

    /**
     * Saves a Receipt object to the file, overwriting any existing file.
     * Uses ObjectOutputStream.
     */
    public static boolean saveReceipt(Context context, Receipt receipt) {
        try (FileOutputStream fos = context.openFileOutput(FILENAME, Context.MODE_PRIVATE);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(receipt); // Write the entire object
            Log.d(TAG, "Receipt object saved successfully.");
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Failed to save receipt object", e);
            return false;
        }
    }

    /**
     * Reads a Receipt object from the file.
     * Uses ObjectInputStream.
     * @return The saved Receipt object, or null if the file doesn't exist or an error occurs.
     */
    public static Receipt readReceipt(Context context) {
        try (FileInputStream fis = context.openFileInput(FILENAME);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            Receipt receipt = (Receipt) ois.readObject(); // Read the object and cast it
            Log.d(TAG, "Receipt object read successfully.");
            return receipt;
        } catch (Exception e) {
            Log.e(TAG, "Failed to read receipt object", e);
            return null; // Return null to indicate failure or non-existence
        }
    }
}
