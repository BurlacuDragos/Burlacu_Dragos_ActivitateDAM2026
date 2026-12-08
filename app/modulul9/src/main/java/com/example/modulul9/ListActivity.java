package com.example.modulul9;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ListView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListActivity extends AppCompatActivity {

    private ListView listViewDispozitive;
    private DispozitivAdapter adapter;
    private final List<DispozitivAudio> listaDispozitive = new ArrayList<>();

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    private final ActivityResultLauncher<Intent> editLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    DispozitivAudio dispozitivModificat = result.getData().getParcelableExtra("DISPOZITIV_KEY");
                    int pozitie = result.getData().getIntExtra("POZITIE_KEY", -1);

                    if (dispozitivModificat != null && pozitie != -1) {
                        listaDispozitive.set(pozitie, dispozitivModificat);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(ListActivity.this, "Obiect modificat în Room!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        listViewDispozitive = findViewById(R.id.listViewDispozitive);

        adapter = new DispozitivAdapter(this, R.layout.item_dispozitiv, listaDispozitive);
        listViewDispozitive.setAdapter(adapter);

        incarcaDateDinRoom();

        listViewDispozitive.setOnItemClickListener((parent, view, position, id) -> {
            DispozitivAudio selectat = listaDispozitive.get(position);

            Intent intent = new Intent(ListActivity.this, AddActivity.class);
            intent.putExtra("EDIT_DISPOZITIV", selectat);
            intent.putExtra("EDIT_POZITIE", position);

            editLauncher.launch(intent);
        });

        listViewDispozitive.setOnItemLongClickListener((parent, view, position, id) -> {
            DispozitivAudio deSters = listaDispozitive.get(position);

            executor.execute(() -> {
                AppDatabase.getInstance(this).dispozitivDao().delete(deSters);

                handler.post(() -> {
                    listaDispozitive.remove(position);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(ListActivity.this, "Element șters din Room!", Toast.LENGTH_SHORT).show();
                });
            });
            return true;
        });
    }

    private void incarcaDateDinRoom() {
        executor.execute(() -> {
            DispozitivDao dao = AppDatabase.getInstance(this).dispozitivDao();

            List<DispozitivAudio> dinDb = dao.getAll();
            DispozitivAudio gasitDupaCriteriu = dao.getByMarca("Sony");
            dao.deleteByPretMaiMare(999999f);

            handler.post(() -> {
                listaDispozitive.clear();
                listaDispozitive.addAll(dinDb);
                adapter.notifyDataSetChanged();

                if (gasitDupaCriteriu != null) {
                    Toast.makeText(this, "Criteriu Sony găsit: " + gasitDupaCriteriu.getDenumire(), Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}