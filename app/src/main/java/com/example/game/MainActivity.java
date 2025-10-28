package com.example.game;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.SignInMethodQueryResult;

public class MainActivity extends AppCompatActivity {

    private static final long DOUBLE_BACK_PRESS_DURATION = 2000; // Durasi Klik Tombol Back di Hp
    private long backPressedTime;// Mendeteksi Tombol Back di Hp Ditekan Pada Durasi yang Ditentukan
    Handler handler = new Handler();
    Button login, buatAkun;
    EditText email, password;
    TextView lupaPsw;
    Dialog loadingDialog;
    FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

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

        buatAkun = findViewById(R.id.BuatAkun);
        buatAkun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, Register.class));
                finish();
            }
        });

        lupaPsw = findViewById(R.id.Lupa);
        lupaPsw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lupaPsw.setTextColor(getResources().getColor(R.color.warna1));
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        lupaPsw.setTextColor(getResources().getColor(R.color.black));
                    }
                }, 100);
                startActivity(new Intent(MainActivity.this, Reset_Password.class));
                finish();
            }
        });

        login = findViewById(R.id.Login);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                email = findViewById(R.id.Email);
                password = findViewById(R.id.Password);

                String Email = email.getText().toString();
                String Password = password.getText().toString();

                if (Email.isEmpty()) {
                    email.setError("Wajib Isi Email");
                    email.requestFocus();
                } else if (Password.isEmpty()) {
                    password.setError("Wajib Isi Password");
                    password.requestFocus();
                } else if (Email.contains(" ")) {
                    email.setError("Email Tidak Boleh Spasi");
                    email.requestFocus();
                } else {
                    loadingDialog.show();

                    //Cek Username
                    firebaseAuth.fetchSignInMethodsForEmail(Email).addOnCompleteListener(new OnCompleteListener<SignInMethodQueryResult>() {
                        @Override
                        public void onComplete(@NonNull Task<SignInMethodQueryResult> task) {
                            if (task.isSuccessful() && task.getResult() != null && task.getResult().getSignInMethods() != null) {
                                if (task.getResult().getSignInMethods().isEmpty()) {
                                    Toast.makeText(MainActivity.this, "Akun Tidak Terdaftar", Toast.LENGTH_SHORT).show();
                                    loadingDialog.dismiss();
                                } else {
                                    //Login
                                    firebaseAuth.signInWithEmailAndPassword(Email, Password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                                        @Override
                                        public void onComplete(@NonNull Task<AuthResult> task) {
                                            if (task.isSuccessful() && task.getResult() != null && task.getResult().getUser() != null) {
                                                Toast.makeText(MainActivity.this, "Login Berhasil", Toast.LENGTH_SHORT).show();
                                                startActivity(new Intent(MainActivity.this, Menu_Utama.class));
                                                finish();
                                                loadingDialog.dismiss();
                                            } else {
                                                password.setError("Password Salah");
                                                loadingDialog.dismiss();
                                            }
                                        }
                                    });
                                }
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

    @Override
    protected void onStart() {
        super.onStart();
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        if (currentUser != null) {
            startActivity(new Intent(MainActivity.this, Menu_Utama.class));
            finish();
        }
    }
}