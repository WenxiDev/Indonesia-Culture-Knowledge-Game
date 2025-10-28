package com.example.game;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.airbnb.lottie.LottieAnimationView;

public class Soal_Music extends AppCompatActivity {

    private static final long DOUBLE_BACK_PRESS_DURATION = 2000; // Durasi Klik Tombol Back di Hp
    private long backPressedTime;// Mendeteksi Tombol Back di Hp Ditekan Pada Durasi yang Ditentukan
    RadioButton pgA, pgB, pgC, pgD;
    Button next, mainMenu, resume;
    ImageView playPause;
    TextView teksSoal, nomorSoal;
    SeekBar seekBar;
    static MediaPlayer mediaPlayer;
    LottieAnimationView setting;
    Dialog pauseDialog;
    Integer point;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soal_music);

        //Hide Toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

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
                mediaPlayer = null;
                startActivity(new Intent(Soal_Music.this, Menu_Utama.class));
                finish();
            }
        });
        //Btn resume
        resume = pauseDialog.findViewById(R.id.resume);
        resume.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pauseDialog.dismiss();
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                    playPause.setImageResource(R.drawable.btn_pause);
                }
            }
        });

        //Nomor Soal
        nomorSoal = findViewById(R.id.nomor_Soal);

        //Setting
        setting = findViewById(R.id.Setting);
        setting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null) {
                    mediaPlayer.pause();
                    playPause.setImageResource(R.drawable.btn_play);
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
        playPause = findViewById(R.id.playpause);

        //Teks Soal
        teksSoal = findViewById(R.id.Soal);

        //Seekbar
        seekBar = findViewById(R.id.seekbarTime);

        Intent intent = getIntent();
        String Keterangan = intent.getStringExtra("Keterangan");

        //Hitung Point
        point = intent.getIntExtra("Point", 0);

        if (Keterangan != null) {
            switch (Keterangan) {
                case "1.2":
                    //Set Nomor Soal
                    nomorSoal.setText("2/5");
                    //Get Lagu
                    mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.amparpisang);
                    mediaPlayer.start();
                    SeekbarDuration();
                    mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            mediaPlayer.start();
                            seekBar.setProgress(0);
                        }
                    });
                    playPause.setImageResource(R.drawable.btn_pause);
                    playPause.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                                mediaPlayer.pause();
                                playPause.setImageResource(R.drawable.btn_play);
                            } else {
                                mediaPlayer.start();
                                playPause.setImageResource(R.drawable.btn_pause);
                            }
                            SeekbarDuration();
                        }
                    });
                    teksSoal.setText(R.string.soal1_2);
                    //Pilihan Ganda
                    pgA.setText("Ampar-Ampar Pisang");
                    pgB.setText("Apuse");
                    pgC.setText("Ayo Mama");
                    pgD.setText("Garuda Pancasila");
                    pgA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgA.setBackgroundResource(R.drawable.radiobutton_true);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Teks.class);
                                    intent.putExtra("Keterangan", "1.3");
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
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Teks.class);
                                    intent.putExtra("Keterangan", "1.3");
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
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Teks.class);
                                    intent.putExtra("Keterangan", "1.3");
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
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Teks.class);
                                    intent.putExtra("Keterangan", "1.3");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "3.2":
                    //Set Nomor Soal
                    nomorSoal.setText("2/5");
                    //Get Lagu
                    mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.yamko_rambe_yamko);
                    mediaPlayer.start();
                    SeekbarDuration();
                    mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            mediaPlayer.start();
                            seekBar.setProgress(0);
                        }
                    });
                    playPause.setImageResource(R.drawable.btn_pause);
                    playPause.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                                mediaPlayer.pause();
                                playPause.setImageResource(R.drawable.btn_play);
                            } else {
                                mediaPlayer.start();
                                playPause.setImageResource(R.drawable.btn_pause);
                            }
                            SeekbarDuration();
                        }
                    });
                    teksSoal.setText(R.string.soal3_2);
                    //Pilihan Ganda
                    pgA.setText("Sajojo");
                    pgB.setText("Soleram");
                    pgC.setText("Tokecang");
                    pgD.setText("Yamko Rambe Yamko");
                    pgD.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgD.setBackgroundResource(R.drawable.radiobutton_true);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Teks.class);
                                    intent.putExtra("Keterangan", "3.3");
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
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Teks.class);
                                    intent.putExtra("Keterangan", "3.3");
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
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Teks.class);
                                    intent.putExtra("Keterangan", "3.3");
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
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Teks.class);
                                    intent.putExtra("Keterangan", "3.3");
                                    intent.putExtra("Point", point);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "5.2":
                    //Set Nomor Soal
                    nomorSoal.setText("2/5");
                    //Get Lagu
                    mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.garuda_pancasila);
                    mediaPlayer.start();
                    SeekbarDuration();
                    mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            mediaPlayer.start();
                            seekBar.setProgress(0);
                        }
                    });
                    playPause.setImageResource(R.drawable.btn_pause);
                    playPause.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                                mediaPlayer.pause();
                                playPause.setImageResource(R.drawable.btn_play);
                            } else {
                                mediaPlayer.start();
                                playPause.setImageResource(R.drawable.btn_pause);
                            }
                            SeekbarDuration();
                        }
                    });
                    teksSoal.setText(R.string.soal5_2);
                    //Pilihan Ganda
                    pgA.setText("Indonesia Raya");
                    pgB.setText("Indonesia Pusaka");
                    pgC.setText("Garuda Pancasila");
                    pgD.setText("Bagimu Negeri");
                    pgC.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgC.setBackgroundResource(R.drawable.radiobutton_true);
                            pgA.setEnabled(false);
                            pgB.setEnabled(false);
                            pgD.setEnabled(false);
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "5.3");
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
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "5.3");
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
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "5.3");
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
                            //Hentikan Lagu
                            mediaPlayer.stop();
                            playPause.setImageResource(R.drawable.btn_play);
                            mediaPlayer = null;
                            playPause.setEnabled(false);
                            seekBar.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Soal_Music.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "5.3");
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

    private void SeekbarDuration() {
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            @Override
            public void onPrepared(MediaPlayer mp) {
                seekBar.setMax(mediaPlayer.getDuration());
                mediaPlayer.start();
            }
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    mediaPlayer.seekTo(progress);
                    seekBar.setProgress(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        new Thread(new Runnable() {
            @Override
            public void run() {
                while (mediaPlayer != null) {
                    try {
                        if (mediaPlayer.isPlaying()) {
                            Message message = new Message();
                            message.what = mediaPlayer.getCurrentPosition();
                            handler.sendMessage(message);
                            Thread.sleep(1000);
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }

    @SuppressLint("Handler Leak")
    Handler handler = new Handler() {
        @Override
        public void handleMessage(Message message) {
            seekBar.setProgress(message.what);
        }
    };

    @Override
    public void onBackPressed() {
        if (backPressedTime + DOUBLE_BACK_PRESS_DURATION > System.currentTimeMillis()) {
            super.onBackPressed();
            finish();
        } else {
            Toast.makeText(this, "Ketuk Lagi Untuk Keluar", Toast.LENGTH_SHORT).show();
        }
        backPressedTime = System.currentTimeMillis();//Mendeteksi Tombol Back Apakah Ditekan Kembali Pada Waktu yang Telah Ditentukan
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            playPause.setImageResource(R.drawable.btn_play);
        }
    }
}