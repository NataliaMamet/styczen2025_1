package com.example.styczen2025_1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

class Foto {
int id;
String alt;
String filename;
int category; // 1=kwiaty, 2=zwierzeta, 3=samochody
int downloads;

Foto(int id, String alt, String filename, int category, int downloads) {
this.id = id;
this.alt = alt;
this.filename = filename;
this.category = category;
this.downloads = downloads;
}
}

// 🔹 Zmieniona tablica — 11 zdjęć o nazwach obraz1...obraz11
Foto[] dane = {
new Foto(1, "Kwiat czerwony", "obraz1", 1, 0),
new Foto(2, "kwiaty", "obraz2", 1, 0),
new Foto(3, "pies", "obraz3", 2, 0),
new Foto(4, "swinki", "obraz4", 2, 0),
new Foto(5, "pies", "obraz5", 2, 0),
new Foto(6, "samochod", "obraz6", 3, 0),
new Foto(7, "koty", "obraz7", 2, 0),
new Foto(8, "Roze", "obraz8", 1, 0),
new Foto(9, "Swinka", "obraz9", 2, 0),
new Foto(10, "Pies", "obraz10", 2, 0),
new Foto(11, "Pies", "obraz11", 2, 0)
};

Switch swKwiaty, swZwierzeta, swSamochody;
LinearLayout container;

@Override
protected void onCreate(Bundle savedInstanceState) {
super.onCreate(savedInstanceState);
setContentView(R.layout.activity_main);

swKwiaty = findViewById(R.id.swKwiaty);
swZwierzeta = findViewById(R.id.swZwierzeta);
swSamochody = findViewById(R.id.swSamochody);
container = findViewById(R.id.container);

swKwiaty.setOnCheckedChangeListener((buttonView, isChecked) -> wyswietlZdjecia());
swZwierzeta.setOnCheckedChangeListener((buttonView, isChecked) -> wyswietlZdjecia());
swSamochody.setOnCheckedChangeListener((buttonView, isChecked) -> wyswietlZdjecia());

wyswietlZdjecia();
}

private void wyswietlZdjecia() {
container.removeAllViews();

for (Foto f : dane) {
boolean pokaz = false;

if (f.category == 1 && swKwiaty.isChecked()) pokaz = true;
if (f.category == 2 && swZwierzeta.isChecked()) pokaz = true;
if (f.category == 3 && swSamochody.isChecked()) pokaz = true;

if (!pokaz) continue;

LinearLayout blok = new LinearLayout(this);
blok.setOrientation(LinearLayout.VERTICAL);
blok.setPadding(10, 10, 10, 10);

ImageView img = new ImageView(this);
int resId = getResources().getIdentifier(f.filename, "drawable", getPackageName());
img.setImageResource(resId);
img.setAdjustViewBounds(true);
img.setPadding(0, 0, 0, 8);

TextView txt = new TextView(this);
txt.setText("Pobrań: " + f.downloads);

Button btn = new Button(this);
btn.setText("Pobierz");
btn.setOnClickListener(v -> {
f.downloads++;
txt.setText("Pobrań: " + f.downloads);
});

blok.addView(img);
blok.addView(txt);
blok.addView(btn);

container.addView(blok);
}
}
}