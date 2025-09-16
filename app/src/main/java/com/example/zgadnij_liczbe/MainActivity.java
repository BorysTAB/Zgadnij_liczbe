package com.example.zgadnij_liczbe;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText input_uzytkownika;
    private TextView tekst_ilosc_prob;
    private TextView wynik;
    Random random = new Random();

    int ilosc_prob = 0;
    int rekord = 10;
    int ukrytaLiczba = random.nextInt(100) + 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    public void sprawdzanie(View view) {
        ilosc_prob += 1;
        input_uzytkownika = findViewById(R.id.wpisz);
        tekst_ilosc_prob = findViewById(R.id.ilosc_prob);

        String tekst = input_uzytkownika.getText().toString();

        wynik = findViewById(R.id.wynik_gry);
        int liczba = Integer.parseInt(tekst);

        //Uzytkownik nic nie wpisal
        if(tekst.isEmpty()) {
            Toast.makeText(this, "Podaj liczbe!", Toast.LENGTH_SHORT).show();
            ilosc_prob -=1;
        }

        //Zmiana koloru w zaleznosci czy jestes blisko/daleko

        if(liczba > ukrytaLiczba) {
            if(liczba - ukrytaLiczba <= 20) {
                wynik.setTextColor(Color.YELLOW);
                Toast.makeText(this, "Jestes blisko!", Toast.LENGTH_SHORT).show();
            }
            else {
                wynik.setTextColor(Color.RED);
                Toast.makeText(this, "Jestes daleko!", Toast.LENGTH_SHORT).show();
            }
        }

        if(liczba < ukrytaLiczba) {
            if(ukrytaLiczba - liczba <= 20) {
                wynik.setTextColor(Color.YELLOW);
                Toast.makeText(this, "Jestes blisko!", Toast.LENGTH_SHORT).show();
            }
            else {
                wynik.setTextColor(Color.RED);
                Toast.makeText(this, "Jestes daleko!", Toast.LENGTH_SHORT).show();
            }
        }

        //Zgadywanie liczby
        if(liczba < 1 || liczba > 100) {
            wynik.setText("Podana liczba nie jest w zakresie (1-100)");
            ilosc_prob -= 1;
        }
        else if(liczba < ukrytaLiczba) {
            wynik.setText("Podana liczba jest za mała");
        }
        else if(liczba > ukrytaLiczba) {
            wynik.setText("Podana liczba jest za duża");
        }
        else if(liczba == ukrytaLiczba) {
            wynik.setText("Wygrałeś!");
            if(ilosc_prob < rekord) {
                wynik.setText("Wygrałeś! " + "Nowy rekord: " + ilosc_prob +"!");
                rekord = ilosc_prob;

            }
        }
        tekst_ilosc_prob.setText("Ilość prób: " + ilosc_prob);

        //Przekroczenie ilosci prob
        if (ilosc_prob > 10) {
            tekst_ilosc_prob.setText("Przekroczyłeś ilość prób!");
            wynik.setText("Przegrałeś!");
        }

    }
    public void reset(View view) {
        ilosc_prob = 0;
        tekst_ilosc_prob.setText("Ilość prób: " + ilosc_prob);
        wynik.setText("");
        ukrytaLiczba = random.nextInt(100) + 1;
    }
}