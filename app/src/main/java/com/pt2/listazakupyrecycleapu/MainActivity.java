package com.pt2.listazakupyrecycleapu;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private ZakuoyAdaptrer zakuoyAdaptrer;
    private ArrayList<Produkt> arraylistListazakopow = new ArrayList<>();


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
        recyclerView = findViewById(R.id.recyklinger);

        arraylistListazakopow.add(new Produkt("monka"));
        arraylistListazakopow.add(new Produkt("dhoszcz"));
        arraylistListazakopow.add(new Produkt("suger"));
        arraylistListazakopow.add(new Produkt("kleko"));
        arraylistListazakopow.add(new Produkt("jaja"));

        zakuoyAdaptrer = new ZakuoyAdaptrer(MainActivity.this,arraylistListazakopow);
        recyclerView.setAdapter(zakuoyAdaptrer);
        recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));
    }
}