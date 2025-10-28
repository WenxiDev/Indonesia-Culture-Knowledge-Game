package com.example.game;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Soal_Video extends AppCompatActivity {

    private static final long DOUBLE_BACK_PRESS_DURATION = 2000; // Durasi Klik Tombol Back di Hp
    private long backPressedTime;// Mendeteksi Tombol Back di Hp Ditekan Pada Durasi yang Ditentukan
    RadioButton pgA, pgB, pgC, pgD;
    Button next, mainMenu, resume;
    TextView teksSoal, nomorSoal, winPoint;
    VideoView videoView;
    LottieAnimationView setting;
    Dialog pauseDialog, winDialog;
    ImageView home, retry;
    Integer point;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soal_video);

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
                videoView = null;
                pauseDialog.dismiss();
                startActivity(new Intent(Soal_Video.this, Menu_Utama.class));
                finish();
            }
        });
        //Btn resume
        resume = pauseDialog.findViewById(R.id.resume);
        resume.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pauseDialog.dismiss();
                if (videoView != null) {
                    videoView.start();
                }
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
                startActivity(new Intent(Soal_Video.this, Menu_Utama.class));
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
                if (videoView != null && videoView.isPlaying()) {
                    videoView.pause();
                }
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

        //Video
        videoView = findViewById(R.id.video);

        //Teks Soal
        teksSoal = findViewById(R.id.Soal);

        Intent intent = getIntent();
        String Keterangan = intent.getStringExtra("Keterangan");

        //Hitung Point
        point = intent.getIntExtra("Point", 0);

        if (Keterangan != null) {
            switch (Keterangan) {
                case "1.4":
                    //Set Nomor Soal
                    nomorSoal.setText("4/5");
                    //Video
                    String video1 = "android.resource://" + getPackageName() + "/" + R.raw.gotong_royong;
                    Uri uri1 = Uri.parse(video1);
                    videoView.setVideoURI(uri1);
                    videoView.start();
                    videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            videoView.start();
                        }
                    });
                    teksSoal.setText(R.string.soal1_4);
                    //Pilihan Ganda
                    pgA.setText("Gotong-Royong (Sila Ke 5)");
                    pgB.setText("Beribadah (Sila Ke 1)");
                    pgC.setText("Pengakuan derajat (Sila Ke 2)");
                    pgD.setText("Musyawarah (Sila Ke 4)");
                    pgA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgA.setBackgroundResource(R.drawable.radiobutton_true);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Video.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "1.5");
                                    point++;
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
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Video.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "1.5");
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
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Video.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "1.5");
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
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Video.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "1.5");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "2.5":
                    //Set Nomor Soal
                    nomorSoal.setText("5/5");
                    //Video
                    String video2 = "android.resource://" + getPackageName() + "/" + R.raw.reog_ponogoro;
                    Uri uri2 = Uri.parse(video2);
                    videoView.setVideoURI(uri2);
                    videoView.start();
                    videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            videoView.start();
                        }
                    });
                    teksSoal.setText(R.string.soal2_5);
                    //Pilihan Ganda
                    pgA.setText("Tari Reog Ponogoro");
                    pgB.setText("Tari Kecak");
                    pgC.setText("Tari Saman");
                    pgD.setText("Tari Pendet");
                    //Hilangkan Btn Next
                    next.setVisibility(View.GONE);
                    pgA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgA.setBackgroundResource(R.drawable.radiobutton_true);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            point++;
                            //Soal Terakhir
                            winDialog.show();
                            winPoint.setText("POINT : "+point +"/5");
                            //Update Point Ke Database
                            DatabaseReference dbPoint = FirebaseDatabase.getInstance().getReference(Username);
                            dbPoint.child("Point").child("Level2").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level3").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level2").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level3").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Video.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                        }
                    });
                    pgB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgB.setBackgroundResource(R.drawable.radiobutton_false);
                            pgA.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            //Soal Terakhir
                            winDialog.show();
                            winPoint.setText("POINT : "+point +"/5");
                            //Update Point Ke Database
                            DatabaseReference dbPoint = FirebaseDatabase.getInstance().getReference(Username);
                            dbPoint.child("Point").child("Level2").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level3").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level2").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level3").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Video.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                            //Pause Video
                            videoView.pause();
                            videoView = null;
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
                            dbPoint.child("Point").child("Level2").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level3").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level2").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level3").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Video.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                            //Pause Video
                            videoView.pause();
                            videoView = null;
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
                            dbPoint.child("Point").child("Level2").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level3").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level2").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level3").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Video.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                        }
                    });
                    break;
                case "4.5":
                    //Set Nomor Soal
                    nomorSoal.setText("5/5");
                    //Video
                    String video3 = "android.resource://" + getPackageName() + "/" + R.raw.kecak;
                    Uri uri3 = Uri.parse(video3);
                    videoView.setVideoURI(uri3);
                    videoView.start();
                    videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            videoView.start();
                        }
                    });
                    teksSoal.setText(R.string.soal4_5);
                    //Pilihan Ganda
                    pgA.setText("Tari Tor-Tor");
                    pgB.setText("Tari Kecak");
                    pgC.setText("Tari Jaipong");
                    pgD.setText("Tari Pendet");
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
                            dbPoint.child("Point").child("Level4").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level5").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level4").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level5").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Video.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level4");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                            //Pause Video
                            videoView.pause();
                            videoView = null;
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
                            dbPoint.child("Point").child("Level4").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level5").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level4").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level5").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Video.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level4");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                            //Pause Video
                            videoView.pause();
                            videoView = null;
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
                            dbPoint.child("Point").child("Level4").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level5").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level4").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level5").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Video.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level4");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                            //Pause Video
                            videoView.pause();
                            videoView = null;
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
                            dbPoint.child("Point").child("Level4").setValue(point);
                            //Unlock Level
                            DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                            dbLevel.child("Level").child("Level5").setValue("WIN");
                            //Btn Retry
                            retry = winDialog.findViewById(R.id.retry);
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //Update Point Ke Database
                                    dbPoint.child("Point").child("Level4").setValue(0);
                                    //Unlock Level
                                    DatabaseReference dbLevel = FirebaseDatabase.getInstance().getReference(Username);
                                    dbLevel.child("Level").child("Level5").setValue("LOSE");
                                    winDialog.dismiss();
                                    Intent intent = new Intent(Soal_Video.this, Menu_Soal.class);
                                    intent.putExtra("Keterangan", "Level4");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                        }
                    });
                    break;
                case "5.4":
                    //Set Nomor Soal
                    nomorSoal.setText("4/5");
                    //Video
                    String video4 = "android.resource://" + getPackageName() + "/" + R.raw.barongsai;
                    Uri uri4 = Uri.parse(video4);
                    videoView.setVideoURI(uri4);
                    videoView.start();
                    videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            videoView.start();
                        }
                    });
                    teksSoal.setText(R.string.soal5_4);
                    //Pilihan Ganda
                    pgA.setText("Suku Dayak");
                    pgB.setText("Suku Jawa");
                    pgC.setText("Suku Melayu");
                    pgD.setText("Suku Tionghoa");
                    pgD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgD.setBackgroundResource(R.drawable.radiobutton_true);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Video.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "5.5");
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
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Video.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "5.5");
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
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Video.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "5.5");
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
                            //Pause Video
                            videoView.pause();
                            videoView = null;
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Video.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "5.5");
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