package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import com.jieli.component.audio.AudioConfig;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class ms0 implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final AudioManager f52814a;

    /* JADX INFO: renamed from: b */
    public final ls0 f52815b;

    /* JADX INFO: renamed from: c */
    public boolean f52816c;

    /* JADX INFO: renamed from: d */
    public boolean f52817d;

    /* JADX INFO: renamed from: e */
    public boolean f52818e;

    /* JADX INFO: renamed from: f */
    public float f52819f = 1.0f;

    public ms0(Context context, ls0 ls0Var) {
        this.f52814a = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        this.f52815b = ls0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m53100a(boolean z10) {
        this.f52818e = z10;
        m53105f();
    }

    /* JADX INFO: renamed from: b */
    public final void m53101b(float f10) {
        this.f52819f = f10;
        m53105f();
    }

    /* JADX INFO: renamed from: c */
    public final float m53102c() {
        return this.f52816c ? this.f52818e ? 0.0f : this.f52819f : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: d */
    public final void m53103d() {
        this.f52817d = true;
        m53105f();
    }

    /* JADX INFO: renamed from: e */
    public final void m53104e() {
        this.f52817d = false;
        m53105f();
    }

    /* JADX INFO: renamed from: f */
    public final void m53105f() {
        if (!this.f52817d || this.f52818e || this.f52819f <= LlmConfig.TEMPERATURE_MIN) {
            if (this.f52816c) {
                AudioManager audioManager = this.f52814a;
                if (audioManager != null) {
                    this.f52816c = audioManager.abandonAudioFocus(this) == 0;
                }
                this.f52815b.mo47293N0();
                return;
            }
            return;
        }
        if (this.f52816c) {
            return;
        }
        AudioManager audioManager2 = this.f52814a;
        if (audioManager2 != null) {
            this.f52816c = audioManager2.requestAudioFocus(this, 3, 2) == 1;
        }
        this.f52815b.mo47293N0();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i10) {
        this.f52816c = i10 > 0;
        this.f52815b.mo47293N0();
    }
}
