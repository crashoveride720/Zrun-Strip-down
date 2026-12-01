package vg;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Vibrator;
import android.util.Log;
import com.google.zxing.client.android.R$raw;
import java.io.IOException;

/* JADX INFO: renamed from: vg.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C19506e {

    /* JADX INFO: renamed from: d */
    public static final String f97949d = "e";

    /* JADX INFO: renamed from: a */
    public final Context f97950a;

    /* JADX INFO: renamed from: b */
    public boolean f97951b = true;

    /* JADX INFO: renamed from: c */
    public boolean f97952c = false;

    public C19506e(Activity activity) {
        activity.setVolumeControlStream(3);
        this.f97950a = activity.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m93689a(MediaPlayer mediaPlayer) {
        mediaPlayer.stop();
        mediaPlayer.reset();
        mediaPlayer.release();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m93690b(MediaPlayer mediaPlayer, int i10, int i11) {
        Log.w(f97949d, "Failed to beep " + i10 + ", " + i11);
        mediaPlayer.stop();
        mediaPlayer.reset();
        mediaPlayer.release();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public MediaPlayer m93691c() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: vg.c
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                C19506e.m93689a(mediaPlayer2);
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: vg.d
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i10, int i11) {
                return C19506e.m93690b(mediaPlayer2, i10, i11);
            }
        });
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f97950a.getResources().openRawResourceFd(R$raw.zxing_beep);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                mediaPlayer.setVolume(0.1f, 0.1f);
                mediaPlayer.prepare();
                mediaPlayer.start();
                return mediaPlayer;
            } catch (Throwable th2) {
                assetFileDescriptorOpenRawResourceFd.close();
                throw th2;
            }
        } catch (IOException e10) {
            Log.w(f97949d, e10);
            mediaPlayer.reset();
            mediaPlayer.release();
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: d */
    public synchronized void m93692d() {
        Vibrator vibrator;
        try {
            if (this.f97951b) {
                m93691c();
            }
            if (this.f97952c && (vibrator = (Vibrator) this.f97950a.getSystemService("vibrator")) != null) {
                vibrator.vibrate(200L);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m93693e(boolean z10) {
        this.f97951b = z10;
    }
}
