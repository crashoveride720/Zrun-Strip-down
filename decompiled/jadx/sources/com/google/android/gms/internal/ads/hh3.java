package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.jieli.component.audio.AudioConfig;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class hh3 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final Handler f49277a;

    /* JADX INFO: renamed from: b */
    public final Context f49278b;

    /* JADX INFO: renamed from: c */
    public final AudioManager f49279c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference f49280d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f49281e;

    /* JADX INFO: renamed from: f */
    public final ExecutorService f49282f;

    /* JADX INFO: renamed from: g */
    public final th3 f49283g;

    public hh3(Handler handler, Context context, dh3 dh3Var, th3 th3Var) {
        super(handler);
        this.f49280d = new AtomicReference(Float.valueOf(-1.0f));
        this.f49281e = new AtomicBoolean(false);
        this.f49282f = Executors.newSingleThreadExecutor();
        this.f49277a = handler;
        this.f49278b = context;
        this.f49279c = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        this.f49283g = th3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m50334a() {
        m50341h();
        this.f49278b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* JADX INFO: renamed from: b */
    public final void m50335b() {
        this.f49278b.getContentResolver().unregisterContentObserver(this);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float m50336c() {
        AudioManager audioManager = this.f49279c;
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        float f10 = LlmConfig.TEMPERATURE_MIN;
        if (streamMaxVolume > 0) {
            if (streamVolume <= 0) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            f10 = streamVolume / streamMaxVolume;
            if (f10 > 1.0f) {
                return 1.0f;
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Handler m50337d() {
        return this.f49277a;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AtomicReference m50338e() {
        return this.f49280d;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicBoolean m50339f() {
        return this.f49281e;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ th3 m50340g() {
        return this.f49283g;
    }

    /* JADX INFO: renamed from: h */
    public final void m50341h() {
        this.f49282f.submit(new gh3(this));
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        if (this.f49281e.getAndSet(true)) {
            return;
        }
        m50341h();
    }
}
