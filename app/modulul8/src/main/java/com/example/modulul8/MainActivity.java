package com.example.modulul8;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private Button btnDeschideVreme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbarMain);
        setSupportActionBar(toolbar);

        btnDeschideVreme = findViewById(R.id.btnDeschideVreme);
        btnDeschideVreme.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, VremeActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_vreme) {
            startActivity(new Intent(MainActivity.this, VremeActivity.class));
            return true;
        } else if (id == R.id.menu_iesire) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}