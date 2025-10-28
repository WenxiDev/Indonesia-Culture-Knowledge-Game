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
import android.widget.ImageView;
import android.widget.Toast;

import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.SignInMethodQueryResult;

public class Reset_Password extends AppCompatActivity {

    private static final long DOUBLE_BACK_PRESS_DURATION = 2000; // Durasi Klik Tombol Back di Hp
    private long backPressedTime;// Mendeteksi Tombol Back di Hp Ditekan Pada Durasi yang Ditentukan
    EditText email;
    Button konfirmasi, menuLogin;
    LottieAnimationView emailBerhasil;
    ImageView logoApk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        email = findViewById(R.id.Email);

        //Hide Toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        //Konfirmasi
        konfirmasi = findViewById(R.id.Konfirmasi);
        konfirmasi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Email = email.getText().toString();

                if (Email.isEmpty()) {
                    email.setError("Wajib Isi Email");
                    email.requestFocus();
                } else if (Email.contains(" ")) {
                    email.setError("Email Tidak Boleh Spasi");
                    email.requestFocus();
                } else {
                    FirebaseAuth.getInstance().fetchSignInMethodsForEmail(Email).addOnCompleteListener(new OnCompleteListener<SignInMethodQueryResult>() {
                        @Override
                        public void onComplete(@NonNull Task<SignInMethodQueryResult> task) {
                            if (task.isSuccessful() && task.getResult() != null && task.getResult().getSignInMethods() != null) {
                                if (task.getResult().getSignInMethods().isEmpty()) {
                                    email.setError("Email Tidak Terdaftar");
                                } else {
                                    FirebaseAuth.getInstance().sendPasswordResetEmail(Email).addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            if (task.isSuccessful()) {
                                                //LogoApk
                                                logoApk = findViewById(R.id.logoApk);
                                                logoApk.setVisibility(View.GONE);
                                                //Animasi
                                                emailBerhasil = findViewById(R.id.emailBerhasil);
                                                emailBerhasil.setVisibility(View.VISIBLE);
                                                Toast.makeText(Reset_Password.this, "Link Ubah Password Berhasil Dikirim", Toast.LENGTH_SHORT).show();
                                            } else {
                                                Toast.makeText(Reset_Password.this, "Link Ubah Password Gagal Dikirim", Toast.LENGTH_SHORT).show();
                                            }
                                        }
                                    });
                                }
                            } else {
                                Toast.makeText(Reset_Password.this, "Coba Kembali", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                }
            }
        });

        //MenuLogin
        menuLogin = findViewById(R.id.menuLogin);
        menuLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Reset_Password.this, MainActivity.class));
                finish();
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