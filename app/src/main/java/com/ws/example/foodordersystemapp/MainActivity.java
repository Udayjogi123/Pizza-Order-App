package         com.ws.example.foodordersystemapp; // IMPORTANT: Replace with your actual package name

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // UI Elements
    private RadioGroup pattyRadioGroup;
    private CheckBox checkLettuce, checkTomato, checkOnion, checkPickles, checkCheese, checkBacon;
    private RadioGroup sauceRadioGroup;
    private TextInputEditText specialInstructionsEditText;
    private Button addToOrderButton;
    private TextView orderSummaryTextView;

    // Prices (you can store these in a database or external configuration in a real app)
    private static final double BASE_BURGER_PRICE = 150.00;
    private static final double LETTUCE_PRICE = 10.00;
    private static final double TOMATO_PRICE = 10.00;
    private static final double ONION_PRICE = 10.00;
    private static final double PICKLES_PRICE = 15.00;
    private static final double CHEESE_PRICE = 20.00;
    private static final double BACON_PRICE = 30.00;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Inflates your XML layout

        // Initialize UI elements
        pattyRadioGroup = findViewById(R.id.pattyRadioGroup);
        checkLettuce = findViewById(R.id.checkLettuce);
        checkTomato = findViewById(R.id.checkTomato);
        checkOnion = findViewById(R.id.checkOnion);
        checkPickles = findViewById(R.id.checkPickles);
        checkCheese = findViewById(R.id.checkCheese);
        checkBacon = findViewById(R.id.checkBacon);
        sauceRadioGroup = findViewById(R.id.sauceRadioGroup);
        specialInstructionsEditText = findViewById(R.id.specialInstructionsEditText);
        addToOrderButton = findViewById(R.id.addToOrderButton);
        orderSummaryTextView = findViewById(R.id.orderSummaryTextView);

        // Set click listener for the "Add to Order" button
        addToOrderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAndDisplayOrder();
            }
        });
    }

    private void calculateAndDisplayOrder() {
        double currentTotal = BASE_BURGER_PRICE;
        StringBuilder orderDetails = new StringBuilder();

        // 1. Get Patty Type
        int selectedPattyId = pattyRadioGroup.getCheckedRadioButtonId();
        String pattyType = "";
        if (selectedPattyId != -1) {
            RadioButton selectedPattyRadio = findViewById(selectedPattyId);
            pattyType = selectedPattyRadio.getText().toString();
        } else {
            Toast.makeText(this, "Please select a patty type.", Toast.LENGTH_SHORT).show();
            return;
        }
        orderDetails.append("Item: Custom Burger\n");
        orderDetails.append("Patty: ").append(pattyType).append("\n");

        // 2. Get Toppings
        List<String> selectedToppings = new ArrayList<>();
        if (checkLettuce.isChecked()) {
            selectedToppings.add(getString(R.string.topping_lettuce));
            currentTotal += LETTUCE_PRICE;
        }
        if (checkTomato.isChecked()) {
            selectedToppings.add(getString(R.string.topping_tomato));
            currentTotal += TOMATO_PRICE;
        }
        if (checkOnion.isChecked()) {
            selectedToppings.add(getString(R.string.topping_onion));
            currentTotal += ONION_PRICE;
        }
        if (checkPickles.isChecked()) {
            selectedToppings.add(getString(R.string.topping_pickles));
            currentTotal += PICKLES_PRICE;
        }
        if (checkCheese.isChecked()) {
            selectedToppings.add(getString(R.string.topping_cheese));
            currentTotal += CHEESE_PRICE;
        }
        if (checkBacon.isChecked()) {
            selectedToppings.add(getString(R.string.topping_bacon));
            currentTotal += BACON_PRICE;
        }

        if (!selectedToppings.isEmpty()) {
            orderDetails.append("Toppings: ").append(TextUtils.join(", ", selectedToppings)).append("\n");
        } else {
            orderDetails.append("Toppings: None\n");
        }

        // 3. Get Sauce
        int selectedSauceId = sauceRadioGroup.getCheckedRadioButtonId();
        String sauceType = "";
        if (selectedSauceId != -1) {
            RadioButton selectedSauceRadio = findViewById(selectedSauceId);
            sauceType = selectedSauceRadio.getText().toString();
        } else {
            Toast.makeText(this, "Please select a sauce.", Toast.LENGTH_SHORT).show();
            return;
        }
        orderDetails.append("Sauce: ").append(sauceType).append("\n");

        // 4. Get Special Instructions
        String specialInstructions = specialInstructionsEditText.getText().toString().trim();
        if (!TextUtils.isEmpty(specialInstructions)) {
            orderDetails.append("Instructions: ").append(specialInstructions).append("\n");
        } else {
            orderDetails.append("Instructions: None\n");
        }

        // 5. Display Total Price
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "IN")); // For Indian Rupee
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);

        orderDetails.append("\nTotal Price: ").append(currencyFormat.format(currentTotal));

        // Update the summary TextView
        orderSummaryTextView.setText(orderDetails.toString());
        Toast.makeText(this, "Order updated!", Toast.LENGTH_SHORT).show();
    }
}