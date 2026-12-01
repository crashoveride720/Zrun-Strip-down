package com.luck.picture.lib;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.yalantis.ucrop.R$string;
import dj.C13119e;
import fi.AbstractActivityC13690c;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PicturePlayAudioActivity extends AbstractActivityC13690c implements View.OnClickListener {

    /* JADX INFO: renamed from: m */
    public String f65931m;

    /* JADX INFO: renamed from: n */
    public MediaPlayer f65932n;

    /* JADX INFO: renamed from: o */
    public SeekBar f65933o;

    /* JADX INFO: renamed from: q */
    public TextView f65935q;

    /* JADX INFO: renamed from: r */
    public TextView f65936r;

    /* JADX INFO: renamed from: s */
    public TextView f65937s;

    /* JADX INFO: renamed from: t */
    public TextView f65938t;

    /* JADX INFO: renamed from: u */
    public TextView f65939u;

    /* JADX INFO: renamed from: v */
    public TextView f65940v;

    /* JADX INFO: renamed from: p */
    public boolean f65934p = false;

    /* JADX INFO: renamed from: w */
    public Handler f65941w = new Handler();

    /* JADX INFO: renamed from: x */
    public Runnable f65942x = new RunnableC11582b();

    /* JADX INFO: renamed from: com.luck.picture.lib.PicturePlayAudioActivity$a */
    public class C11581a implements SeekBar.OnSeekBarChangeListener {
        public C11581a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                PicturePlayAudioActivity.this.f65932n.seekTo(i10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PicturePlayAudioActivity$b */
    public class RunnableC11582b implements Runnable {
        public RunnableC11582b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (PicturePlayAudioActivity.this.f65932n != null) {
                    PicturePlayAudioActivity.this.f65940v.setText(C13119e.m70500b(PicturePlayAudioActivity.this.f65932n.getCurrentPosition()));
                    PicturePlayAudioActivity.this.f65933o.setProgress(PicturePlayAudioActivity.this.f65932n.getCurrentPosition());
                    PicturePlayAudioActivity.this.f65933o.setMax(PicturePlayAudioActivity.this.f65932n.getDuration());
                    PicturePlayAudioActivity.this.f65939u.setText(C13119e.m70500b(PicturePlayAudioActivity.this.f65932n.getDuration()));
                    PicturePlayAudioActivity picturePlayAudioActivity = PicturePlayAudioActivity.this;
                    picturePlayAudioActivity.f65941w.postDelayed(picturePlayAudioActivity.f65942x, 200L);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: I */
    public int mo63307I() {
        return R$layout.picture_play_audio;
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: P */
    public void mo63309P() {
        super.mo63309P();
        this.f65931m = getIntent().getStringExtra("audioPath");
        this.f65938t = (TextView) findViewById(R$id.tv_musicStatus);
        this.f65940v = (TextView) findViewById(R$id.tv_musicTime);
        this.f65933o = (SeekBar) findViewById(R$id.musicSeekBar);
        this.f65939u = (TextView) findViewById(R$id.tv_musicTotal);
        this.f65935q = (TextView) findViewById(R$id.tv_PlayPause);
        this.f65936r = (TextView) findViewById(R$id.tv_Stop);
        this.f65937s = (TextView) findViewById(R$id.tv_Quit);
        this.f65941w.postDelayed(new Runnable() { // from class: fi.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f76557a.m63343l0();
            }
        }, 30L);
        this.f65935q.setOnClickListener(this);
        this.f65936r.setOnClickListener(this);
        this.f65937s.setOnClickListener(this);
        this.f65933o.setOnSeekBarChangeListener(new C11581a());
    }

    /* JADX INFO: renamed from: k0 */
    public final void m63342k0(String str) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f65932n = mediaPlayer;
        try {
            mediaPlayer.setDataSource(str);
            this.f65932n.prepare();
            this.f65932n.setLooping(true);
            m63345n0();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m63343l0() {
        m63342k0(this.f65931m);
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m63344m0() {
        m63347p0(this.f65931m);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m63345n0() {
        MediaPlayer mediaPlayer = this.f65932n;
        if (mediaPlayer != null) {
            this.f65933o.setProgress(mediaPlayer.getCurrentPosition());
            this.f65933o.setMax(this.f65932n.getDuration());
        }
        boolean zEquals = this.f65935q.getText().toString().equals(getString(R$string.picture_play_audio));
        TextView textView = this.f65935q;
        if (zEquals) {
            textView.setText(getString(R$string.picture_pause_audio));
            this.f65938t.setText(getString(R$string.picture_play_audio));
            m63346o0();
        } else {
            textView.setText(getString(R$string.picture_play_audio));
            this.f65938t.setText(getString(R$string.picture_pause_audio));
            m63346o0();
        }
        if (this.f65934p) {
            return;
        }
        this.f65941w.post(this.f65942x);
        this.f65934p = true;
    }

    /* JADX INFO: renamed from: o0 */
    public void m63346o0() {
        try {
            MediaPlayer mediaPlayer = this.f65932n;
            if (mediaPlayer != null) {
                boolean zIsPlaying = mediaPlayer.isPlaying();
                MediaPlayer mediaPlayer2 = this.f65932n;
                if (zIsPlaying) {
                    mediaPlayer2.pause();
                } else {
                    mediaPlayer2.start();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        super.m63284t0();
        m73035E();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R$id.tv_PlayPause) {
            m63345n0();
        }
        if (id2 == R$id.tv_Stop) {
            this.f65938t.setText(getString(R$string.picture_stop_audio));
            this.f65935q.setText(getString(R$string.picture_play_audio));
            m63347p0(this.f65931m);
        }
        if (id2 == R$id.tv_Quit) {
            this.f65941w.removeCallbacks(this.f65942x);
            new Handler().postDelayed(new Runnable() { // from class: fi.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76558a.m63344m0();
                }
            }, 30L);
            try {
                m73035E();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().setFlags(1024, 1024);
        super.onCreate(bundle);
    }

    @Override // fi.AbstractActivityC13690c, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Handler handler;
        super.onDestroy();
        if (this.f65932n == null || (handler = this.f65941w) == null) {
            return;
        }
        handler.removeCallbacks(this.f65942x);
        this.f65932n.release();
        this.f65932n = null;
    }

    /* JADX INFO: renamed from: p0 */
    public void m63347p0(String str) {
        MediaPlayer mediaPlayer = this.f65932n;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                this.f65932n.reset();
                this.f65932n.setDataSource(str);
                this.f65932n.prepare();
                this.f65932n.seekTo(0);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }
}
