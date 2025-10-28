package com.example.game;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Register extends AppCompatActivity {
    private static final long DOUBLE_BACK_PRESS_DURATION = 2000; // Durasi Klik Tombol Back di Hp
    private long backPressedTime;// Mendeteksi Tombol Back di Hp Ditekan Pada Durasi yang Ditentukan
    Button register, cancel;
    EditText email, password, confirmPassword;
    Dialog loadingDialog;
    private FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        loadingDialog = new Dialog(this);
        loadingDialog.setContentView(R.layout.loading_bar);
        loadingDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        loadingDialog.setCanceledOnTouchOutside(false);

        //Hide Toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        //Authentifikasi
        firebaseAuth = FirebaseAuth.getInstance();

        cancel = findViewById(R.id.Cancel);
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Register.this, MainActivity.class));
                finish();
            }
        });

        register = findViewById(R.id.Register);
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                email = findViewById(R.id.Email);
                password = findViewById(R.id.Password);
                confirmPassword = findViewById(R.id.Confirm);

                String Email = email.getText().toString();
                String Password = password.getText().toString();
                String ConfirmPassword = confirmPassword.getText().toString();

                if (Email.isEmpty()) {
                    email.setError("Wajib Isi Email");
                    email.requestFocus();
                } else if (Password.isEmpty()) {
                    password.setError("Wajib Isi");
                } else if (ConfirmPassword.isEmpty()) {
                    confirmPassword.setError("Wajib Isi");
                } else if (Email.contains(" ")) {
                    email.setError("Email Tidak Boleh Spasi");
                } else if (!ConfirmPassword.equals(Password)) {
                    confirmPassword.setError("Password Tidak Sama");
                } else if (Password.length() < 6) {
                    password.setError("Minimal 6 Karakter");
                } else {
                    //Tambah User
                    loadingDialog.show();
                    firebaseAuth.createUserWithEmailAndPassword(Email, Password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful() && task.getResult() != null) {
                                FirebaseUser firebaseUser = task.getResult().getUser();
                                if (firebaseUser != null) {
                                    UserProfileChangeRequest request = new UserProfileChangeRequest.Builder()
                                            .setDisplayName(Email)
                                            .build();
                                    firebaseUser.updateProfile(request).addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            Toast.makeText(Register.this, "Berhasil Registrasi Akun", Toast.LENGTH_SHORT).show();
                                            startActivity(new Intent(Register.this, MainActivity.class));
                                            finish();
                                            loadingDialog.dismiss();
                                        }
                                    });
                                } else {
                                    Toast.makeText(Register.this, "Gagal Registrasi Akun", Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                Toast.makeText(Register.this, "Alamat Email Sudah Terdaftar", Toast.LENGTH_SHORT).show();
                                loadingDialog.dismiss();
                            }
                        }
                    });
                }
            }
        });
    }

    @Override
    public void onBackPressed() {
        if (backPressedTime + DOUBLE_BACK_PRESS_DURATION > System.currentTimeMillis()) {
            super.onBackPressed();
            finish();
        } else {
            Toast.makeText(this, "Ketuk Lagi Untuk Keluar", Toast.LENGTH_SHORT).show();
        }
        backPressedTime = System.currentTimeMillis();//Mendeteksi Tombol Back Apakah Ditekan Kembali Pada Waktu yang Telah Ditentukan
    }
}