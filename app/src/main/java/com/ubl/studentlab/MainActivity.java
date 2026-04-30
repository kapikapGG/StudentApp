package com.ubl.studentlab;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnRegister = findViewById(R.id.btn_register);
        EditText txtFullName = findViewById(R.id.txt_fullname);
        EditText txtEmail = findViewById(R.id.txt_email);
        EditText txtPW = findViewById(R.id.txt_password);
        EditText txtAddress = findViewById(R.id.txt_address);
        Spinner spJurusan = findViewById(R.id.spJurusan);
        RadioGroup rgSemester = findViewById(R.id.rgSemester);
        CheckBox cbAgree = findViewById(R.id.cbAgree);
        TextView txtResult = findViewById(R.id.txt_result);

        String[] jurusan = {"-- Pilih Jurusan --", "Teknik Informatika", "Sistem Informasi", "Ilmu Komputer"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                jurusan
        );
        spJurusan.setAdapter(adapter);

        btnRegister.setOnClickListener(v -> {

            String fullName = txtFullName.getText().toString().trim();
            String email = txtEmail.getText().toString().trim();
            String password = txtPW.getText().toString().trim();
            String address = txtAddress.getText().toString().trim();

            String selectedJurusan = spJurusan.getSelectedItem().toString();
            int jurusanPosition = spJurusan.getSelectedItemPosition();

            int selectedSemesterId = rgSemester.getCheckedRadioButtonId();
            RadioButton rbSelected = findViewById(selectedSemesterId);


            if (fullName.isEmpty() || email.isEmpty() || password.isEmpty() || address.isEmpty()) {
                Toast.makeText(this, "Semua kolom teks wajib diisi!", Toast.LENGTH_SHORT).show();
            }
            else if (jurusanPosition == 0) {
                Toast.makeText(this, "Silakan pilih Jurusan!", Toast.LENGTH_SHORT).show();
            }
            else if (selectedSemesterId == -1) {
                Toast.makeText(this, "Silakan pilih Semester!", Toast.LENGTH_SHORT).show();
            }
            else if (!cbAgree.isChecked()) {
                Toast.makeText(this, "Anda harus menyetujui syarat & ketentuan!", Toast.LENGTH_SHORT).show();
            }
            else {

                String semester = rbSelected.getText().toString();

                String result = "Nama: " + fullName +
                        "\nEmail: " + email +
                        "\nAlamat: " + address +
                        "\nJurusan: " + selectedJurusan +
                        "\nSemester: " + semester;

                txtResult.setText(result);
                Toast.makeText(this, "Registrasi Berhasil!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
