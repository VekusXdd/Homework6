package com.example.homework6;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private final String[] categories = {"Фрукты", "Овощи", "Напитки"};

    private final String[] fruits = {"Яблоко", "Банан", "Апельсин", "Виноград", "Манго"};
    private final String[] vegetables = {"Морковь", "Картофель", "Огурец", "Помидор", "Капуста"};
    private final String[] drinks = {"Вода", "Чай", "Кофе", "Сок", "Молоко"};

    private ListView listViewItems;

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

        Spinner spinnerCategory = findViewById(R.id.spinnerCategory);
        listViewItems = findViewById(R.id.listViewItems);

        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, categories);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String[] items;
                switch (position) {
                    case 1:
                        items = vegetables;
                        break;
                    case 2:
                        items = drinks;
                        break;
                    default:
                        items = fruits;
                        break;
                }
                ArrayAdapter<String> itemsAdapter = new ArrayAdapter<>(
                        MainActivity.this, android.R.layout.simple_list_item_1, items);
                listViewItems.setAdapter(itemsAdapter);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        listViewItems.setOnItemClickListener((parent, view, position, id) -> {
            String selectedItem = (String) parent.getItemAtPosition(position);
            Toast.makeText(MainActivity.this, selectedItem, Toast.LENGTH_SHORT).show();
        });
    }
}
