package com.example.maydajet;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextDatum, editTextKilaza;
    private RadioGroup radioGroupPrehrana;
    private Spinner spinnerDioPrograma;
    private TextView textViewRezultat;
    private ImageView imageViewDijeta;
    private Button buttonPokreni;

    // Čuvanje prethodnog rezultata
    private String prijasnjiRezultat = "";
    private int prijasnjaSlika = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDatum = findViewById(R.id.editTextDatum);
        editTextKilaza = findViewById(R.id.editTextKilaza);
        radioGroupPrehrana = findViewById(R.id.radioGroupPrehrana);
        spinnerDioPrograma = findViewById(R.id.spinnerDioPrograma);
        textViewRezultat = findViewById(R.id.textViewRezultat);
        imageViewDijeta = findViewById(R.id.imageViewDijeta);
        buttonPokreni = findViewById(R.id.buttonPokreni);

        // Spinner
        spinnerDioPrograma.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view, int position, long id) {

                        switch (position) {

                            case 0: // POČETAK

                                editTextDatum.setText("");
                                editTextKilaza.setText("");
                                radioGroupPrehrana.clearCheck();

                                prijasnjiRezultat = "";
                                prijasnjaSlika = 0;

                                textViewRezultat.setText(
                                        "Dobrodošli! Molimo unesite podatke."
                                );

                                imageViewDijeta.setImageDrawable(null);

                                break;

                            case 1: // UNOS PODATAKA

                                editTextDatum.setText("");
                                editTextKilaza.setText("");
                                radioGroupPrehrana.clearCheck();

                                textViewRezultat.setText("");
                                imageViewDijeta.setImageDrawable(null);

                                break;

                            case 2: // REZULTAT

                                if (!prijasnjiRezultat.isEmpty()) {

                                    textViewRezultat.setText(prijasnjiRezultat);

                                    if (prijasnjaSlika != 0) {
                                        imageViewDijeta.setImageResource(
                                                prijasnjaSlika
                                        );
                                    } else {
                                        imageViewDijeta.setImageDrawable(null);
                                    }

                                } else {

                                    textViewRezultat.setText(
                                            "Još nemate izračunat rezultat. Unesite podatke."
                                    );

                                    imageViewDijeta.setImageDrawable(null);
                                }

                                break;
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

        // Gumb za pokretanje izračuna
        buttonPokreni.setOnClickListener(v -> doIzracunajDijetu());
    }

    private void doIzracunajDijetu() {

        String datum = editTextDatum.getText().toString().trim();
        String kilazaStr = editTextKilaza.getText().toString().trim();

        // Provjera unosa
        if (datum.isEmpty() || kilazaStr.isEmpty()) {

            textViewRezultat.setText(
                    "Molimo unesite datum rođenja i kilažu."
            );

            imageViewDijeta.setImageDrawable(null);
            return;
        }

        float kila;

        try {
            kila = Float.parseFloat(kilazaStr);

            if (kila <= 0) {
                textViewRezultat.setText(
                        "Kilaža mora biti veća od 0."
                );
                imageViewDijeta.setImageDrawable(null);
                return;
            }

        } catch (NumberFormatException e) {

            textViewRezultat.setText(
                    "Neispravan unos kilaže."
            );

            imageViewDijeta.setImageDrawable(null);
            return;
        }

        // Provjera odabrane prehrane
        int selectedId =
                radioGroupPrehrana.getCheckedRadioButtonId();

        if (selectedId == -1) {

            textViewRezultat.setText(
                    "Odaberite način prehrane."
            );

            imageViewDijeta.setImageDrawable(null);
            return;
        }

        RadioButton selectedRadio = findViewById(selectedId);

        String prehrana =
                selectedRadio.getText().toString();

        // Izrada preporuke
        String preporuka = "Preporučena dijeta za vas:\n";

        if (kila < 50) {

            preporuka +=
                    "- Fokus na uravnotežen unos proteina i kalcija.\n";

        } else if (kila <= 80) {

            preporuka +=
                    "- Uravnotežena prehrana s puno povrća i voća.\n";

        } else {

            preporuka +=
                    "- Preporučuje se uravnotežen unos svih hranjivih tvari.\n";
        }

        // Odabir prehrane i slike
        switch (prehrana) {

            case "Svejed":

                preporuka +=
                        "Mediteranska prehrana s ribom, mesom i povrćem.";

                prijasnjaSlika = R.drawable.svejed;

                break;

            case "Vegetarijanac":

                preporuka +=
                        "Prehrana s povrćem, voćem, jajima i mliječnim proizvodima.";

                prijasnjaSlika = R.drawable.vegetarijanac;

                break;

            case "Vegan":

                preporuka +=
                        "Biljna prehrana s mahunarkama, orašastim plodovima i sjemenkama.";

                prijasnjaSlika = R.drawable.vegan;

                break;

            case "Pescetarijanac":

                preporuka +=
                        "Prehrana koja uključuje ribu, povrće i voće.";

                prijasnjaSlika = R.drawable.pescetarijanac;

                break;

            default:

                preporuka += "Izaberite način prehrane.";

                prijasnjaSlika = 0;

                break;
        }

        // Prikaz i spremanje rezultata
        textViewRezultat.setText(preporuka);

        prijasnjiRezultat = preporuka;

        if (prijasnjaSlika != 0) {

            imageViewDijeta.setImageResource(prijasnjaSlika);

        } else {

            imageViewDijeta.setImageDrawable(null);
        }
    }
}
