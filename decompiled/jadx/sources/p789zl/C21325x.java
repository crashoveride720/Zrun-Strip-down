package p789zl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Vibrator;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.jieli.component.audio.AudioConfig;
import java.io.IOException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: zl.x */
/* JADX INFO: loaded from: classes5.dex */
public class C21325x {

    /* JADX INFO: renamed from: h */
    public static C21325x f103265h;

    /* JADX INFO: renamed from: i */
    public static final long[] f103266i = {500, 500};

    /* JADX INFO: renamed from: a */
    public MediaPlayer f103267a = null;

    /* JADX INFO: renamed from: b */
    public Vibrator f103268b = null;

    /* JADX INFO: renamed from: c */
    public boolean f103269c = false;

    /* JADX INFO: renamed from: d */
    public AssetFileDescriptor f103270d = null;

    /* JADX INFO: renamed from: e */
    public AudioManager.OnAudioFocusChangeListener f103271e = new a();

    /* JADX INFO: renamed from: f */
    public TelephonyManager f103272f;

    /* JADX INFO: renamed from: g */
    public AudioManager f103273g;

    /* JADX INFO: renamed from: zl.x$a */
    public class a implements AudioManager.OnAudioFocusChangeListener {
        public a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
            Log.d("FindPhoneAndCall", "onAudioFocusChange:" + i10);
            if (i10 == -2 || i10 == -1) {
                C21325x.this.m99398k();
                return;
            }
            if (i10 != 0) {
                if (i10 == 1) {
                    C21325x.this.m99399l();
                    return;
                } else if (i10 != 2) {
                    return;
                }
            }
            C21325x.this.m99402o();
        }
    }

    /* JADX INFO: renamed from: zl.x$b */
    public class b implements MediaPlayer.OnCompletionListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            C21325x.this.m99402o();
        }
    }

    /* JADX INFO: renamed from: zl.x$c */
    public class c implements MediaPlayer.OnErrorListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            Log.d("FindPhoneAndCall", "Media Player onError:" + i10);
            C21325x.this.m99402o();
            return false;
        }
    }

    public C21325x(Context context) {
        m99395h(context);
    }

    /* JADX INFO: renamed from: g */
    public static C21325x m99392g(Context context) {
        if (f103265h == null) {
            synchronized (C21325x.class) {
                try {
                    if (f103265h == null) {
                        f103265h = new C21325x(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f103265h;
    }

    /* JADX INFO: renamed from: e */
    public void m99393e() {
        m99402o();
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f103267a = mediaPlayer;
        try {
            mediaPlayer.setDataSource(this.f103270d.getFileDescriptor(), this.f103270d.getStartOffset(), this.f103270d.getLength());
            this.f103267a.setLooping(true);
            this.f103267a.setOnCompletionListener(new b());
            AudioManager audioManager = this.f103273g;
            audioManager.setStreamVolume(4, 10, 0);
            this.f103267a.setAudioStreamType(4);
            this.f103267a.setOnErrorListener(new c());
            this.f103269c = this.f103273g.isSpeakerphoneOn();
            this.f103273g.setSpeakerphoneOn(true);
            this.f103267a.prepare();
            audioManager.requestAudioFocus(this.f103271e, 4, 2);
            this.f103267a.start();
            m99400m();
        } catch (IOException e10) {
            Log.e("FindPhoneAndCall", "Media Player IOException");
            e10.printStackTrace();
        } catch (IllegalStateException e11) {
            Log.e("FindPhoneAndCall", "Media Player IllegalStateException");
            e11.printStackTrace();
        }
        Vibrator vibrator = (Vibrator) C21328y0.f103277a.m99414j().getSystemService("vibrator");
        this.f103268b = vibrator;
        vibrator.vibrate(f103266i, 0);
    }

    /* JADX INFO: renamed from: f */
    public void m99394f() {
        try {
            this.f103270d.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: h */
    public final void m99395h(Context context) {
        this.f103272f = (TelephonyManager) context.getSystemService("phone");
        this.f103273g = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
    }

    /* JADX INFO: renamed from: i */
    public void m99396i(Context context) {
        try {
            this.f103270d = context.getAssets().openFd("music/Alarm_Beep_03.ogg");
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m99397j(ScheduledExecutorService scheduledExecutorService) {
        m99402o();
        scheduledExecutorService.shutdown();
    }

    /* JADX INFO: renamed from: k */
    public final void m99398k() {
        Log.d("FindPhoneAndCall", "pauseRingAndVib");
        MediaPlayer mediaPlayer = this.f103267a;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        Vibrator vibrator = this.f103268b;
        if (vibrator != null) {
            vibrator.cancel();
            this.f103268b = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m99399l() {
        Log.d("FindPhoneAndCall", "replayRingAndVib");
        MediaPlayer mediaPlayer = this.f103267a;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
        Vibrator vibrator = (Vibrator) C21328y0.f103277a.m99414j().getSystemService("vibrator");
        this.f103268b = vibrator;
        vibrator.vibrate(f103266i, 0);
    }

    /* JADX INFO: renamed from: m */
    public final void m99400m() {
        final ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new Runnable() { // from class: zl.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f103263a.m99397j(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
            }
        }, 10L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: n */
    public void m99401n() {
        m99402o();
    }

    /* JADX INFO: renamed from: o */
    public final void m99402o() {
        Log.d("FindPhoneAndCall", "stopRingAndVib");
        MediaPlayer mediaPlayer = this.f103267a;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f103273g.abandonAudioFocus(this.f103271e);
            this.f103267a.release();
            this.f103267a = null;
        }
        this.f103273g.setSpeakerphoneOn(this.f103269c);
        Vibrator vibrator = this.f103268b;
        if (vibrator != null) {
            vibrator.cancel();
            this.f103268b = null;
        }
    }
}
