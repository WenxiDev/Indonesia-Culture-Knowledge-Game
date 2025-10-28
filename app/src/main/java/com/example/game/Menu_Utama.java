package com.example.game;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Menu_Utama extends AppCompatActivity {

    private static final long DOUBLE_BACK_PRESS_DURATION = 2000; // Durasi Klik Tombol Back di Hp
    private long backPressedTime;// Mendeteksi Tombol Back di Hp Ditekan Pada Durasi yang Ditentukan
    ImageView level1, level2, level3, level4, level5;
    ImageView logOut;
    TextView jumlahPoint;
    LottieAnimationView resetAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_utama);

        //Hide Toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        String Username = currentUser.getUid();

        //Menu Toolbar
        logOut = findViewById(R.id.log_Out);
        logOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(Menu_Utama.this);
                builder.setCancelable(false);
                builder.setTitle("KONFIRMASI !!!");
                builder.setMessage("ANDA YAKIN INGIN LOG OUT");

                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });

                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        FirebaseAuth.getInstance().signOut();
                        startActivity(new Intent(Menu_Utama.this, MainActivity.class));
                        finish();
                    }
                });
                builder.show();
            }
        });

        //Reset Database;
        resetAll = findViewById(R.id.reset_All);
        resetAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll.playAnimation();
                AlertDialog.Builder builder = new AlertDialog.Builder(Menu_Utama.this);
                builder.setCancelable(false);
                builder.setTitle("KONFIRMASI !!!");
                builder.setMessage("ANDA YAKIN INGIN RESET SEMUA DATA PERMAINAN");

                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });

                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        //Create Realtime Database
                        DatabaseReference dbUser = FirebaseDatabase.getInstance().getReference(Username);
                        //Level
                        dbUser.child("Level").child("Level1").setValue("WIN");
                        for (int Level = 2; Level <= 5; Level++) {
                            dbUser.child("Level").child("Level"+Level).setValue("LOSE");
                        }
                        //Point Per Level
                        dbUser.child("Point").child("Level1").setValue(0);
                        for (int Level = 2; Level <= 5; Level++) {
                            dbUser.child("Point").child("Level"+Level).setValue(0);
                        }
                        recreate();
                    }
                });
                builder.show();
            }
        });

        //Level-Level
        level1 = findViewById(R.id.level1);
        level2 = findViewById(R.id.level2);
        level3 = findViewById(R.id.level3);
        level4 = findViewById(R.id.level4);
        level5 = findViewById(R.id.level5);

        //Read Realtime Database
        DatabaseReference dbUser = FirebaseDatabase.getInstance().getReference(Username);
        dbUser.child("Level").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String tampungLevel = new String();
                String tampungValue = new String();
                if (snapshot.exists()) {
                    for (DataSnapshot levelSnapshot : snapshot.getChildren()) {
                        String level = levelSnapshot.getKey();
                        String value = levelSnapshot.getValue(String.class);
                        tampungLevel = level;
                        tampungValue = value;
                        if (("Level2").equals(tampungLevel)) {
                            if (("WIN").equals(tampungValue)) {
                                level2.setImageResource(R.drawable.level_2);
                            } else {
                                level2.setImageResource(R.drawable.lock_2);
                            }
                        } else if (("Level3").equals(tampungLevel)) {
                            if (("WIN").equals(tampungValue)) {
                                level3.setImageResource(R.drawable.level_3);
                            } else
                                level3.setImageResource(R.drawable.lock_3);
                        } else if (("Level4").equals(tampungLevel)) {
                            if (("WIN").equals(tampungValue)) {
                                level4.setImageResource(R.drawable.level_4);
                            } else {
                                level4.setImageResource(R.drawable.lock_4);
                            }
                        } else if (("Level5").equals(tampungLevel)) {
                            if (("WIN").equals(tampungValue)) {
                                level5.setImageResource(R.drawable.level_5);
                            } else {
                                level5.setImageResource(R.drawable.lock_5);
                            }
                        }
                        //Level1
                        level1.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Intent intent = new Intent(Menu_Utama.this, Menu_Soal.class);
                                intent.putExtra("Keterangan", "Level1");
                                startActivity(intent);
                                finish();
                            }
                        });

                        //Level2
                        if (("Level2").equals(tampungLevel) && ("WIN").equals(tampungValue)) {
                            level2.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Menu_Utama.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }

                        //Level3
                        if (("Level3").equals(tampungLevel) && ("WIN").equals(tampungValue)) {
                            level3.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Menu_Utama.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level3");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }

                        //Level4
                        if (("Level4").equals(tampungLevel) && ("WIN").equals(tampungValue)) {
                            level4.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Menu_Utama.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level4");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }

                        //Level5
                        if (("Level5").equals(tampungLevel) && ("WIN").equals(tampungValue)) {
                            level5.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Menu_Utama.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level5");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    }
                } else {
                    //Create Realtime Database
                    DatabaseReference dbUser = FirebaseDatabase.getInstance().getReference(Username);
                    //Level
                    dbUser.child("Level").child("Level1").setValue("WIN");
                    for (int Level = 2; Level <= 5; Level++) {
                        dbUser.child("Level").child("Level"+Level).setValue("LOSE");
                    }
                    //Point Per Level
                    dbUser.child("Point").child("Level1").setValue(0);
                    for (int Level = 2; Level <= 5; Level++) {
                        dbUser.child("Point").child("Level"+Level).setValue(0);
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(Menu_Utama.this, "Gagal Akses Database", Toast.LENGTH_SHORT).show();
            }
        });

        //Jumlah Point
        jumlahPoint = findViewById(R.id.jumlah_Point);
        dbUser.child("Point").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                int hitungTotal = 0;
                for (DataSnapshot childSnapshot : snapshot.getChildren()) {
                    Integer pointLevel = childSnapshot.getValue(Integer.class);
                    Integer total = hitungTotal += pointLevel;
                    if (total != null) {
                        //Set Ke Textview
                        jumlahPoint.setText(total.toString()+"/25");
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(Menu_Utama.this, "Gagal Akses Database", Toast.LENGTH_SHORT).show();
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