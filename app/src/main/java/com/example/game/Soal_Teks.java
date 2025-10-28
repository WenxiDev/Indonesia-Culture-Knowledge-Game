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
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Soal_Teks extends AppCompatActivity {

    private static final long DOUBLE_BACK_PRESS_DURATION = 2000; // Durasi Klik Tombol Back di Hp
    private long backPressedTime;// Mendeteksi Tombol Back di Hp Ditekan Pada Durasi yang Ditentukan
    RadioButton pgA, pgB, pgC, pgD;
    Button next, mainMenu, resume;
    TextView teksSoal, nomorSoal, winPoint;
    LottieAnimationView setting;
    Dialog pauseDialog, winDialog;
    ImageView home, retry;
    Integer point;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soal_teks);

        //Hide Toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        //Database Per User
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        String Username = currentUser.getUid();

        //Dialog Pause
        pauseDialog = new Dialog(this);
        pauseDialog.setContentView(R.layout.pause_dialog);
        pauseDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        pauseDialog.setCanceledOnTouchOutside(false);
        //Btn MainMenu
        mainMenu = pauseDialog.findViewById(R.id.main_Menu);
        mainMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pauseDialog.dismiss();
                startActivity(new Intent(Soal_Teks.this, Menu_Utama.class));
                finish();
            }
        });
        //Btn resume
        resume = pauseDialog.findViewById(R.id.resume);
        resume.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pauseDialog.dismiss();
            }
        });

        //Dialog Win
        winDialog = new Dialog(this);
        winDialog.setContentView(R.layout.win_dialog);
        winDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        winDialog.setCanceledOnTouchOutside(false);
        winPoint = winDialog.findViewById(R.id.point_Win);
        //Btn Home
        home = winDialog.findViewById(R.id.home);
        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                winDialog.dismiss();
                startActivity(new Intent(Soal_Teks.this, Menu_Utama.class));
                finish();
            }
        });

        //Nomor Soal
        nomorSoal = findViewById(R.id.nomor_Soal);

        //Setting
        setting = findViewById(R.id.Setting);
        setting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pauseDialog.show();
            }
        });

        //Radiobutton
        pgA = findViewById(R.id.A);
        pgB = findViewById(R.id.B);
        pgC = findViewById(R.id.C);
        pgD = findViewById(R.id.D);

        //Button
        next = findViewById(R.id.next);

        //Teks Soal
        teksSoal = findViewById(R.id.Soal);

        Intent intent = getIntent();
        String Keterangan = intent.getStringExtra("Keterangan");

        //Hitung Point
        point = intent.getIntExtra("Point", 0);

        if (Keterangan != null) {
            switch (Keterangan) {
                case "1.3":
                    //Set Nomor Soal
                    nomorSoal.setText("3/5");
                    teksSoal.setText(R.string.soal1_3);
                    //Pilihan Ganda
                    pgA.setText("Lombok");
                    pgB.setText("Bali");
                    pgC.setText("Jawa");
                    pgD.setText("Jakarta");
                    pgB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgB.setBackgroundResource(R.drawable.radiobutton_true);
                            pgA.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Video.class);
                                    intent.putExtra("Keterangan", "1.4");
                                    point++;
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgA.setBackgroundResource(R.drawable.radiobutton_false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Video.class);
                                    intent.putExtra("Keterangan", "1.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgC.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgC.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Video.class);
                                    intent.putExtra("Keterangan", "1.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgD.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Video.class);
                                    intent.putExtra("Keterangan", "1.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "2.3":
                    //Set Nomor Soal
                    nomorSoal.setText("3/5");
                    teksSoal.setText(R.string.soal2_3);
                    //Pilihan Ganda
                    pgA.setText("Merauke");
                    pgB.setText("Sabang");
                    pgC.setText("Barat");
                    pgD.setText("Aceh");
                    pgB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgB.setBackgroundResource(R.drawable.radiobutton_true);
                            pgA.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "2.4");
                                    point++;
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgA.setBackgroundResource(R.drawable.radiobutton_false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "2.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgC.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgC.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "2.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgD.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "2.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "3.3":
                    //Set Nomor Soal
                    nomorSoal.setText("3/5");
                    teksSoal.setText(R.string.soal3_3);
                    //Pilihan Ganda
                    pgA.setText("17 September 1945");
                    pgB.setText("17 Januari 1945");
                    pgC.setText("17 Agustus 1945");
                    pgD.setText("17 Desember 1945");
                    pgC.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgC.setBackgroundResource(R.drawable.radiobutton_true);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "3.4");
                                    point++;
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgA.setBackgroundResource(R.drawable.radiobutton_false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "3.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgB.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "3.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgD.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "3.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "3.5":
                    //Set Nomor Soal
                    nomorSoal.setText("5/5");
                    teksSoal.setText(R.string.soal3_5);
                    //Pilihan Ganda
                    pgA.setText("Mohammad Hatta");
                    pgB.setText("Ir. Soekarno");
                    pgC.setText("Mohammad Yamin");
                    pgD.setText("Sayuti Melik");
                    //Hilangkan Btn Next
                    next.setVisibility(View.GONE);
                    pgB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgB.setBackgroundResource(R.drawable.radiobutton_true);
                            pgA.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            point++;
                            //Soal Terakhir
                            winDialog.show();
                            winPoint.setText("POINT : "+point +"/5");
                            //Update Point Ke Database
                            DatabaseReference dbPoint = FirebaseDatabase.getInstance().getReference(Username);
                            dbPoint.child("Point").child("Level3").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level4").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level3").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level4").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Teks.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level3");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgA.setBackgroundResource(R.drawable.radiobutton_false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            //Soal Terakhir
                            winDialog.show();
                            winPoint.setText("POINT : "+point +"/5");
                            //Update Point Ke Database
                            DatabaseReference dbPoint = FirebaseDatabase.getInstance().getReference(Username);
                            dbPoint.child("Point").child("Level3").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level4").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level3").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level4").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Teks.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level3");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgC.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgC.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgD.setEnabled(false);
                            //Soal Terakhir
                            winDialog.show();
                            winPoint.setText("POINT : "+point +"/5");
                            //Update Point Ke Database
                            DatabaseReference dbPoint = FirebaseDatabase.getInstance().getReference(Username);
                            dbPoint.child("Point").child("Level3").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level4").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level3").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level4").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Teks.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level3");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgD.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            //Soal Terakhir
                            winDialog.show();
                            winPoint.setText("POINT : "+point +"/5");
                            //Update Point Ke Database
                            DatabaseReference dbPoint = FirebaseDatabase.getInstance().getReference(Username);
                            dbPoint.child("Point").child("Level3").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level4").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level3").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level4").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Teks.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level3");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "4.3":
                    //Set Nomor Soal
                    nomorSoal.setText("3/5");
                    teksSoal.setText(R.string.soal4_3);
                    //Pilihan Ganda
                    pgA.setText("Romusha");
                    pgB.setText("Devide Et Impera");
                    pgC.setText("Kerja Rodi");
                    pgD.setText("PETA");
                    pgC.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgC.setBackgroundResource(R.drawable.radiobutton_true);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "4.4");
                                    point++;
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgA.setBackgroundResource(R.drawable.radiobutton_false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "4.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgB.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "4.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    pgD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgD.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Teks.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "4.4");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
            }
        }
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