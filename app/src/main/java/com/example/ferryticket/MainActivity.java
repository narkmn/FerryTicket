package com.example.ferryticket;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;

public class MainActivity extends AppCompatActivity {
    private EditText editTxtTicket;
    private Spinner spinnerCity;
    private TextView txvCost;
    int numTickets;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        editTxtTicket = findViewById(R.id.editTxtTicket);
        spinnerCity =findViewById(R.id.spinnerCity);
        txvCost = findViewById(R.id.txvCost);
    }

    public void calcCost(View view) {
        try {
            numTickets = Integer.parseInt(editTxtTicket.getText().toString());
        }
        catch (NumberFormatException e){
            txvCost.setText("Please enter the number of tickets you need");
            return;
        }
        NumberFormat currency = NumberFormat.getCurrencyInstance();

        int city = (int) spinnerCity.getSelectedItemId();
        if(city == 0){
            txvCost.setText("One Way Trip to Cataline island for " + numTickets + " passengers: " + currency.format(34.00*numTickets));
        }
        else {
            txvCost.setText("One Way Trip to Long Beach for " + numTickets + " passengers: " + currency.format(40.00*numTickets));
        }
    }
}