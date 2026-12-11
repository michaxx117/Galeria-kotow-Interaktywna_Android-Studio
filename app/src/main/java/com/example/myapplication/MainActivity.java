package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.TextWatcher;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    protected static ArrayList<Integer> imageViewsArray;
    private Button button1, button2;
    private ImageView imageView;
    private int ktoreZdjecie = 0;
    private Layout layout;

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

        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        imageView = findViewById(R.id.imageView);
        EditText editText = findViewById(R.id.editTextNumber);
        Switch switch1 = findViewById(R.id.switch1);
        SeekBar seekBar = findViewById(R.id.seekBar);
        TextView textView = findViewById(R.id.textView);
        LinearLayout layout1 = findViewById(R.id.main);

        listakotow();
        pokazZdjecie(ktoreZdjecie);

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String numerTekstowo = editText.getText().toString();
//                int numer = Integer.parseInt(numerTekstowo);
                String zaznaczenie;
                if (switch1.isChecked()){
                    zaznaczenie = "Niezaznaczony";

                }
                else {
                    zaznaczenie = "Niezaznaczony";

                }
                int pozycje = seekBar.getProgress();
//                textView.setText(
//                        numerTekstowo+" "+zaznaczenie
//                );

                ktoreZdjecie++;
                if (ktoreZdjecie >= imageViewsArray.size()) {
                    ktoreZdjecie = 0;
                }
                pokazZdjecie(ktoreZdjecie);
            }
        });

        switch1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                if (b){
                    textView.setText("Zaznaczony");
                    layout1.setBackgroundColor(Color.BLUE);
                }
                else {
                    textView.setText("Nieznaznaczony");
                    layout1.setBackgroundColor(Color.GRAY);
                }
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ktoreZdjecie--;
                if (ktoreZdjecie < 0) {
                    ktoreZdjecie = imageViewsArray.size() - 1;
                }
                pokazZdjecie(ktoreZdjecie);
            }
        });

        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                        textView.setText(i+"");
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );
        textView.addTextChangedListener(
                new TextWatcher() {
                    @Override
                    public void afterTextChanged(Editable editable) {

                    }

                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//                        textView.setText(charSequence.toString());
                    }
                }
        );

    }

    private void pokazZdjecie(int ktore) {
        imageView.setImageResource(imageViewsArray.get(ktore));
    }

    private void listakotow() {
        imageViewsArray = new ArrayList<>();
        imageViewsArray.add(R.drawable.kot1);
        imageViewsArray.add(R.drawable.kot2);
        imageViewsArray.add(R.drawable.kot3);
        imageViewsArray.add(R.drawable.kot4);
    }
}
