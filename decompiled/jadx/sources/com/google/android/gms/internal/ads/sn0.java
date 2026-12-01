package com.google.android.gms.internal.ads;

import android.media.AudioManager;
import android.os.Handler;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class sn0 {

    /* JADX INFO: renamed from: a */
    public AudioManager.OnAudioFocusChangeListener f56515a;

    /* JADX INFO: renamed from: b */
    public Handler f56516b;

    /* JADX INFO: renamed from: c */
    public ja1 f56517c = ja1.f50690b;

    /* JADX INFO: renamed from: d */
    public boolean f56518d;

    public sn0(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final sn0 m55747a(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        this.f56515a = onAudioFocusChangeListener;
        this.f56516b = handler;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final sn0 m55748b(ja1 ja1Var) {
        this.f56517c = ja1Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final sn0 m55749c(boolean z10) {
        this.f56518d = true;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final pq0 m55750d() {
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f56515a;
        if (onAudioFocusChangeListener == null) {
            C18248r0.m88772a("Can't build an AudioFocusRequestCompat instance without a listener");
            return null;
        }
        Handler handler = this.f56516b;
        handler.getClass();
        return new pq0(1, onAudioFocusChangeListener, handler, this.f56517c, false, this.f56518d);
    }
}
