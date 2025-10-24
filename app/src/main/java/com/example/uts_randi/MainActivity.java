package com.example.uts_randi;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    EditText editTextData;
    Button btnSimpan;
    TextView txtOutput;
    SharedPreferences sharedPreferences;

    public static final String PREF_NAME = "DataSaya";
    public static final String KEY_DATA = "data";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextData = findViewById(R.id.editTextData);
        btnSimpan = findViewById(R.id.btnSimpan);
        txtOutput = findViewById(R.id.txtOutput);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        // Tampilkan data terakhir jika ada
        String savedData = sharedPreferences.getString(KEY_DATA, "");
        if (!savedData.isEmpty()) {
            txtOutput.setText("Output Data : " + savedData);
        }

        // Simpan data ke SharedPreferences
        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = editTextData.getText().toString();

                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(KEY_DATA, data);
                editor.apply();

                txtOutput.setText("Output Data : " + data);
            }
        });
    }
}
