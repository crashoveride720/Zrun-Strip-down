package com.google.android.gms.internal.ads;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class pq0 {

    /* JADX INFO: renamed from: b */
    public final AudioManager.OnAudioFocusChangeListener f54599b;

    /* JADX INFO: renamed from: c */
    public final Handler f54600c;

    /* JADX INFO: renamed from: d */
    public final ja1 f54601d;

    /* JADX INFO: renamed from: f */
    public final Object f54603f;

    /* JADX INFO: renamed from: a */
    public final int f54598a = 1;

    /* JADX INFO: renamed from: e */
    public final boolean f54602e = false;

    public pq0(int i10, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, ja1 ja1Var, boolean z10, boolean z11) {
        this.f54600c = handler;
        this.f54601d = ja1Var;
        this.f54599b = onAudioFocusChangeListener;
        this.f54603f = new AudioFocusRequest.Builder(1).setAudioAttributes(ja1Var.m51205a()).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z11).build();
    }

    /* JADX INFO: renamed from: a */
    public final AudioFocusRequest m54362a() {
        Object obj = this.f54603f;
        obj.getClass();
        return (AudioFocusRequest) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq0)) {
            return false;
        }
        pq0 pq0Var = (pq0) obj;
        return Objects.equals(this.f54599b, pq0Var.f54599b) && Objects.equals(this.f54600c, pq0Var.f54600c) && Objects.equals(this.f54601d, pq0Var.f54601d);
    }

    public final int hashCode() {
        return Objects.hash(1, this.f54599b, this.f54600c, this.f54601d, Boolean.FALSE);
    }
}
