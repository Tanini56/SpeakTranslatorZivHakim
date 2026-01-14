package com.example.speaktranslator;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextToSpeech textToSpeech;
    private Locale currentLanguage = Locale.ENGLISH;

    private TextView tvPhrase;
    private Button btnSpeak;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvPhrase = findViewById(R.id.tvPhrase);
        btnSpeak = findViewById(R.id.btnSpeak);

        // אתחול טקסט לדיבור
        textToSpeech = new TextToSpeech(this, new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status == TextToSpeech.SUCCESS) {
                    textToSpeech.setLanguage(currentLanguage);
                }
            }
        });

        btnSpeak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                speakPhrase();
            }
        });
    }

    // יצירת תפריט
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.language_menu, menu);
        return true;
    }

    // טיפול בבחירת שפה
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.menu_hebrew) {
            tvPhrase.setText("שלום, האם גיל ליסק איש בוץ?");
            currentLanguage = new Locale("he");

        } else if (item.getItemId() == R.id.menu_english) {
            tvPhrase.setText("Hello, is Gil Lissack a mud man?");
            currentLanguage = Locale.ENGLISH;

        } else if (item.getItemId() == R.id.menu_spanish) {
            tvPhrase.setText("Hola, ¿cómo estás?");
            currentLanguage = new Locale("es");

        } else if (item.getItemId() == R.id.menu_french) {
            tvPhrase.setText("Bonjour, comment allez-vous?");
            currentLanguage = Locale.FRENCH;

        } else {
            return super.onOptionsItemSelected(item);
        }

        // עדכון השפה של TTS
        if (textToSpeech != null) {
            textToSpeech.setLanguage(currentLanguage);
        }

        return true;
    }

    // הקראת המשפט
    private void speakPhrase() {
        String text = tvPhrase.getText().toString();
        textToSpeech.setLanguage(currentLanguage);
        textToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
    }

    // שחרור משאבים
    @Override
    protected void onDestroy() {
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        super.onDestroy();
    }
}
