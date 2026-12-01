package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class tm0 {

    /* JADX INFO: renamed from: a */
    public final z64 f57070a;

    /* JADX INFO: renamed from: b */
    public final Handler f57071b;

    /* JADX INFO: renamed from: c */
    public ul0 f57072c;

    /* JADX INFO: renamed from: d */
    public ja1 f57073d;

    /* JADX INFO: renamed from: f */
    public int f57075f;

    /* JADX INFO: renamed from: h */
    public pq0 f57077h;

    /* JADX INFO: renamed from: g */
    public float f57076g = 1.0f;

    /* JADX INFO: renamed from: e */
    public int f57074e = 0;

    public tm0(final Context context, Looper looper, ul0 ul0Var) {
        this.f57070a = c74.m47670a(new z64() { // from class: com.google.android.gms.internal.ads.xk0
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                return rs0.m55291a(context);
            }
        });
        this.f57072c = ul0Var;
        this.f57071b = new Handler(looper);
    }

    /* JADX INFO: renamed from: a */
    public final float m56174a() {
        return this.f57076g;
    }

    /* JADX INFO: renamed from: b */
    public final void m56175b(ja1 ja1Var) {
        if (Objects.equals(this.f57073d, ja1Var)) {
            return;
        }
        this.f57073d = ja1Var;
        this.f57075f = ja1Var == null ? 0 : 1;
    }

    /* JADX INFO: renamed from: c */
    public final int m56176c(boolean z10, int i10) {
        if (i10 == 1 || this.f57075f != 1) {
            m56179f();
            m56180g(0);
            return 1;
        }
        int i11 = this.f57074e;
        if (!z10) {
            if (i11 != 1) {
                return i11 != 3 ? 1 : 0;
            }
            return -1;
        }
        if (i11 == 2) {
            return 1;
        }
        if (this.f57077h == null) {
            sn0 sn0Var = new sn0(1);
            ja1 ja1Var = this.f57073d;
            ja1Var.getClass();
            sn0Var.m55748b(ja1Var);
            sn0Var.m55749c(true);
            sn0Var.m55747a(new AudioManager.OnAudioFocusChangeListener() { // from class: com.google.android.gms.internal.ads.xj0
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final /* synthetic */ void onAudioFocusChange(int i12) {
                    this.f59752a.m56178e(i12);
                }
            }, this.f57071b);
            this.f57077h = sn0Var.m55750d();
        }
        int iRequestAudioFocus = ((AudioManager) this.f57070a.mo46013k()).requestAudioFocus(this.f57077h.m54362a());
        if (iRequestAudioFocus == 1 || iRequestAudioFocus == 2) {
            m56180g(2);
            return 1;
        }
        m56180g(1);
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m56177d() {
        this.f57072c = null;
        m56179f();
        m56180g(0);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m56178e(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2) {
                m56180g(4);
                return;
            } else {
                m56181h(0);
                m56180g(3);
                return;
            }
        }
        if (i10 == -1) {
            m56181h(-1);
            m56179f();
            m56180g(1);
        } else if (i10 == 1) {
            m56180g(2);
            m56181h(1);
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 27);
            sb2.append("Unknown focus change type: ");
            sb2.append(i10);
            t82.m56035c("AudioFocusManager", sb2.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m56179f() {
        int i10 = this.f57074e;
        if (i10 == 1 || i10 == 0 || this.f57077h == null) {
            return;
        }
        ((AudioManager) this.f57070a.mo46013k()).abandonAudioFocusRequest(this.f57077h.m54362a());
    }

    /* JADX INFO: renamed from: g */
    public final void m56180g(int i10) {
        if (this.f57074e == i10) {
            return;
        }
        this.f57074e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f57076g != f10) {
            this.f57076g = f10;
            ul0 ul0Var = this.f57072c;
            if (ul0Var != null) {
                ul0Var.mo47111a(f10);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m56181h(int i10) {
        ul0 ul0Var = this.f57072c;
        if (ul0Var != null) {
            ul0Var.mo47113b(i10);
        }
    }
}
