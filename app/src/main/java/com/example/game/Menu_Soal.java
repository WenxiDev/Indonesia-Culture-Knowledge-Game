package com.example.game;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import com.airbnb.lottie.LottieAnimationView;

public class Menu_Soal extends AppCompatActivity {

    private static final long DOUBLE_BACK_PRESS_DURATION = 2000; // Durasi Klik Tombol Back di Hp
    private long backPressedTime;// Mendeteksi Tombol Back di Hp Ditekan Pada Durasi yang Ditentukan
    LinearLayout soalImage, soalVideo, soalMusic, pilihan;
    RadioButton pgA, pgB, pgC, pgD;
    Button next, mainMenu, resume;
    TextView teksSoal, nomorSoal;
    VideoView videoView;
    ImageView imageView, playPause;
    static MediaPlayer mediaPlayer;
    SeekBar seekBar;
    LottieAnimationView setting;
    Dialog pauseDialog;
    Integer point = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_soal);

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
                startActivity(new Intent(Menu_Soal.this, Menu_Utama.class));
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

        //Linear
        soalImage = findViewById(R.id.imageSoal);
        soalVideo = findViewById(R.id.videoSoal);
        soalMusic = findViewById(R.id.soalMusic);
        pilihan = findViewById(R.id.radioGrup);

        //Button
        next = findViewById(R.id.next);
        playPause = findViewById(R.id.playpause);

        //Video
        videoView = findViewById(R.id.video);

        //Image
        imageView = findViewById(R.id.image);

        //Teks Soal
        teksSoal = findViewById(R.id.Soal);

        //Seekbar
        seekBar = findViewById(R.id.seekbarTime);

        Intent intent = getIntent();
        String Keterangan = intent.getStringExtra("Keterangan");

        if (Keterangan != null) {
            switch (Keterangan) {
                case "Level1":
                    //Set Nomor Soal
                    nomorSoal.setText("1/5");
                    soalImage.setVisibility(View.VISIBLE);
                    imageView.setImageResource(R.drawable.wayang);
                    teksSoal.setText(R.string.soal1_1);
                    //Pilihan Ganda
                    pgA.setText("Wayang");
                    pgB.setText("Reog");
                    pgC.setText("Kuda Lumping");
                    pgD.setText("Jaranan");
                    pgA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgA.setBackgroundResource(R.drawable.radiobutton_true);
                            pgB.setEnabled(false);
                            pgC.setEnabled(false);
                            pgD.setEnabled(false);
                            next.setEnabled(true);
                            next.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "1.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "1.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "1.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "1.2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "Level2":
                    //Set Nomor Soal
                    nomorSoal.setText("1/5");
                    //Get Lagu
                    mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.apuse_papua);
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
                    soalMusic.setVisibility(View.VISIBLE);
                    teksSoal.setText(R.string.soal2_1);
                    //Pilihan Ganda
                    pgA.setText("NTT");
                    pgB.setText("Papua");
                    pgC.setText("Maluku");
                    pgD.setText("Bali");
                    pgB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgB.setBackgroundResource(R.drawable.radiobutton_true);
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "2.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "2.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "2.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "2.2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "Level3":
                    //Set Nomor Soal
                    nomorSoal.setText("1/5");
                    soalImage.setVisibility(View.VISIBLE);
                    imageView.setImageResource(R.drawable.radakng);
                    teksSoal.setText(R.string.soal3_1);
                    //Pilihan Ganda
                    pgA.setText("Kalimantan Utara");
                    pgB.setText("Kalimantan Timur");
                    pgC.setText("Kalimantan Barat");
                    pgD.setText("Sulawesi Utara");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "3.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "3.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "3.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "3.2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "Level4":
                    //Set Nomor Soal
                    nomorSoal.setText("1/5");
                    //Get Lagu
                    mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.tokecang);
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
                    soalMusic.setVisibility(View.VISIBLE);
                    teksSoal.setText(R.string.soal4_1);
                    //Pilihan Ganda
                    pgA.setText("Soleram");
                    pgB.setText("Tokecang");
                    pgC.setText("Sajojo");
                    pgD.setText("Cik Cik Periuk");
                    pgB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            pgB.setBackgroundResource(R.drawable.radiobutton_true);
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "4.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "4.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "4.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Image.class);
                                    intent.putExtra("Keterangan", "4.2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
                case "Level5":
                    //Set Nomor Soal
                    nomorSoal.setText("1/5");
                    teksSoal.setText(R.string.soal5_1);
                    //Pilihan Ganda
                    pgA.setText("Inggris");
                    pgB.setText("Belanda");
                    pgC.setText("Portugis");
                    pgD.setText("Jepang");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "5.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "5.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "5.2");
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
                                    Intent intent = new Intent(Menu_Soal.this, Soal_Music.class);
                                    intent.putExtra("Keterangan", "5.2");
                                    startActivity(intent);
                                    finish();
                                }
                            });
                        }
                    });
                    break;
            }
        } else {
            Toast.makeText(this, "Level Tidak Ditemukan", Toast.LENGTH_SHORT).show();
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