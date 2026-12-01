package com.qix.library.utils;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.os.SystemClock;
import android.view.KeyEvent;
import com.jieli.component.audio.AudioConfig;
import okhttp3.internal.p524ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes3.dex */
public class MusicPlayControl {
    private static MusicPlayControl instance;
    private AudioManager audioManager;
    private long eventtime = 0;

    private MusicPlayControl(Context context) {
        init(context);
    }

    public static MusicPlayControl getInstance(Context context) {
        if (instance == null) {
            synchronized (MusicPlayControl.class) {
                try {
                    if (instance == null) {
                        instance = new MusicPlayControl(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private void init(Context context) {
        this.eventtime = SystemClock.uptimeMillis();
        this.audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
    }

    public void closeMusic(Context context) {
        if (this.eventtime > 0 && !this.audioManager.isMusicActive()) {
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
            long j10 = this.eventtime;
            intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j10, j10, 0, 128, 0));
            context.sendOrderedBroadcast(intent, null);
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
            long j11 = this.eventtime;
            intent2.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j11, j11, 1, 128, 0));
            context.sendOrderedBroadcast(intent2, null);
        }
    }

    public void lastMusic(Context context) {
        if (this.eventtime <= 0) {
            return;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
        long j10 = this.eventtime;
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j10, j10, 0, 88, 0));
        context.sendOrderedBroadcast(intent, null);
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
        long j11 = this.eventtime;
        intent2.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j11, j11, 1, 88, 0));
        context.sendOrderedBroadcast(intent2, null);
    }

    public void nextMusic(Context context) {
        if (this.eventtime <= 0) {
            return;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
        long j10 = this.eventtime;
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j10, j10, 0, 87, 0));
        context.sendOrderedBroadcast(intent, null);
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
        long j11 = this.eventtime;
        intent2.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j11, j11, 1, 87, 0));
        context.sendOrderedBroadcast(intent2, null);
    }

    public void playPauseMusic(Context context) {
        if (this.eventtime <= 0) {
            return;
        }
        if (this.audioManager.isMusicActive()) {
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
            long j10 = this.eventtime;
            intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j10, j10, 0, 127, 0));
            context.sendOrderedBroadcast(intent, null);
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
            long j11 = this.eventtime;
            intent2.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j11, j11, 1, 127, 0));
            context.sendOrderedBroadcast(intent2, null);
            return;
        }
        Intent intent3 = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
        long j12 = this.eventtime;
        intent3.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j12, j12, 0, WebSocketProtocol.PAYLOAD_SHORT, 0));
        context.sendOrderedBroadcast(intent3, null);
        Intent intent4 = new Intent("android.intent.action.MEDIA_BUTTON", (Uri) null);
        long j13 = this.eventtime;
        intent4.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(j13, j13, 1, WebSocketProtocol.PAYLOAD_SHORT, 0));
        context.sendOrderedBroadcast(intent4, null);
    }

    public void volumeDown() {
        this.audioManager.adjustStreamVolume(3, -1, 1);
    }

    public void volumeUp() {
        this.audioManager.adjustStreamVolume(3, 1, 1);
    }
}
