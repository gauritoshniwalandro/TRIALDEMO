package com.example.art_gallery;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EntertainmentActivity extends AppCompatActivity {

    TextView tvSongName,tvStartTime,tvEndTime;
    ImageView ivSongCover,ivPrevious,ivBackward,ivPause,ivPlay,ivForward,ivNext,ivShuffle;
    SeekBar sbSongProgress;
    CardView cvBandeya,cvHasi,cvKaiseHua,cvMereSohneya,cvQaafirana,cvRaabta,cvSochnaSake,cvTeraFitoor,cvTuzeKitnaChahneLageHum,cvGehraHua;

    MediaPlayer mediaPlayer;

    private static int currentIndex = 0;

    boolean isShuffle = false;

    Handler handler = new Handler();

    private final int songs[] ={
            R.raw.gehrahua,
            R.raw.bandeya,
            R.raw.hasi,
            R.raw.kaisehua,
            R.raw.meresohneya,
            R.raw.qaafirana,
            R.raw.raabta,
            R.raw.sochnasake,
            R.raw.terafitoor,
            R.raw.tuzekitnachahnelagehum
    };

    private final String songNames[] = {
            "Gehra Hua",
            "Bandeya",
            "Hasi",
            "Kaise Hua",
            "Mere Sohneya",
            "Qaafirana",
            "Raabta",
            "Soch na Sake",
            "Tera Fitoor",
            "Tuze Kitna Chahne Lage Hum"
    };

    private final int[] songImages ={
            R.drawable.gehrahua,
            R.drawable.bandeya,
            R.drawable.hasi,
            R.drawable.kaisehua,
            R.drawable.meresohniya,
            R.drawable.qaafirana,
            R.drawable.raabta,
            R.drawable.sochnasake,
            R.drawable.terafitoor,
            R.drawable.tuzekitnachahnelagehum
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entertainment);

        tvSongName = findViewById(R.id.tvEntertainmentSongName);
        tvStartTime = findViewById(R.id.tvEntertainmentStartTime);
        tvEndTime = findViewById(R.id.tvEntertainmentEndTime);
        ivSongCover = findViewById(R.id.ivEntertainmentSongCoverPage);
        ivPrevious = findViewById(R.id.ivEntertainmentPrevious);
        ivBackward = findViewById(R.id.ivEntertainmentBackward);
        ivPlay = findViewById(R.id.ivEntertainmentPlay);
        ivForward = findViewById(R.id.ivEntertainmentForward);
        ivNext = findViewById(R.id.ivEntertainmentNext);
        sbSongProgress = findViewById(R.id.sbEntertainmentSong);
        ivShuffle = findViewById(R.id.ivEntertainmentShuffle);
        cvBandeya = findViewById(R.id.cvBandeya);
        cvHasi = findViewById(R.id.cvHasi);
        cvKaiseHua = findViewById(R.id.cvKaiseHua);
        cvQaafirana = findViewById(R.id.cvQaafirana);
        cvRaabta = findViewById(R.id.cvRaabta);
        cvMereSohneya = findViewById(R.id.cvMereSohneya);
        cvSochnaSake = findViewById(R.id.cvSochnaSake);
        cvTeraFitoor = findViewById(R.id.cvTeraFitoor);
        cvTuzeKitnaChahneLageHum = findViewById(R.id.cvTuzeKitnaChahneLageHum);
        cvGehraHua = findViewById(R.id.cvGehraHua);

        loadsong();

        ivPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mediaPlayer.isPlaying())
                {
                    mediaPlayer.pause();
                    ivPlay.setImageResource(R.drawable.play);
                }
                else
                {
                    mediaPlayer.start();
                    ivPlay.setImageResource(R.drawable.pause);
                    handler.post(updateProgress);
                }
            }
        });

        ivNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if (isShuffle)
                {
                    int newIndex;
                    do
                    {
                        newIndex = (int) (Math.random() * songs.length);
                    }
                    while (newIndex == currentIndex);
                    currentIndex = newIndex;
                }
                else
                {
                    currentIndex++;
                    if (currentIndex >= songs.length)
                    {
                        currentIndex = 0;
                    }
                    playSong(currentIndex);
                }
            }
        });

        ivPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex--;
                if(currentIndex <= 0)
                {
                    currentIndex = songs.length - 1;
                }
                playSong(currentIndex);
            }
        });

        ivForward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = mediaPlayer.getCurrentPosition() + 5000;
                if(position < mediaPlayer.getDuration())
                {
                    mediaPlayer.seekTo(position);
                }
                else {
                    Toast.makeText(EntertainmentActivity.this, "Song cannot jump Forward", Toast.LENGTH_SHORT).show();
                }
            }
        });

        ivBackward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = mediaPlayer.getCurrentPosition() - 5000;
                if(position > 0)
                {
                    mediaPlayer.seekTo(position);
                }
                else {
                    Toast.makeText(EntertainmentActivity.this, "Song cannot jump Backward", Toast.LENGTH_SHORT).show();
                }
            }
        });

        sbSongProgress.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if(fromUser)
                {
                    mediaPlayer.seekTo(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        cvBandeya.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(1);
            }
        });

        cvHasi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(2);
            }
        });

        cvKaiseHua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(3);
            }
        });

        cvMereSohneya.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(4);
            }
        });

        cvQaafirana.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(5);
            }
        });

        cvRaabta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(6);
            }
        });

        cvSochnaSake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(7);
            }
        });

        cvTeraFitoor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(8);
            }
        });

        cvTuzeKitnaChahneLageHum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(9);
            }
        });

        cvGehraHua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSong(0);
            }
        });

        ivShuffle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isShuffle =! isShuffle;

                Toast.makeText(EntertainmentActivity.this,"Shuffle ON",Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadsong()
    {
        if(mediaPlayer != null)
        {
            if(mediaPlayer.isPlaying()) {
                mediaPlayer.release();
            }
        }
        mediaPlayer = MediaPlayer.create(EntertainmentActivity.this, songs[currentIndex]);
        tvSongName.setText(songNames[currentIndex]);
        ivSongCover.setImageResource(songImages[currentIndex]);

        sbSongProgress.setMax(mediaPlayer.getDuration());
        tvStartTime.setText("0:00");
        tvEndTime.setText(formatTime(mediaPlayer.getDuration()));

        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                if(isShuffle)
                {
                    currentIndex=(int) (Math.random()*songs.length);
                    playSong(currentIndex);
                }
                else
                {
                    currentIndex++;
                    if(currentIndex >= songs.length)
                    {
                        currentIndex=0;
                    }
                    playSong(currentIndex);
                }
            }
        });
    }

    private String formatTime(int time)
    {
        int minute = (time / 1000) / 60;
        int second = (time / 1000) % 60;

        return  minute +":"+String.format("%02d",second);
    }

    public final Runnable updateProgress = new Runnable() {
        @Override
        public void run() {
            int current = mediaPlayer.getCurrentPosition();

            sbSongProgress.setProgress(current);
            tvStartTime.setText(formatTime(current));

            handler.postDelayed(this,1000);
        }
    };

    public void onDestroy()
    {
        super.onDestroy();

        if(mediaPlayer != null)
        {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
    private void playSong(int index)
    {
        currentIndex = index;
        loadsong();;

        mediaPlayer.start();


        handler.removeCallbacks(updateProgress);
        handler.post(updateProgress);
    }
}