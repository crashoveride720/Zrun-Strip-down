package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zr0 {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f61240a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public static final AtomicInteger f61241b = new AtomicInteger(0);

    /* JADX INFO: renamed from: G */
    public static int m58781G() {
        return f61240a.get();
    }

    /* JADX INFO: renamed from: H */
    public static int m58782H() {
        return f61241b.get();
    }

    /* JADX INFO: renamed from: I */
    public static AtomicInteger m58783I() {
        return f61240a;
    }

    /* JADX INFO: renamed from: J */
    public static AtomicInteger m58784J() {
        return f61241b;
    }

    /* JADX INFO: renamed from: A */
    public abstract long mo46591A();

    /* JADX INFO: renamed from: B */
    public abstract long mo46592B();

    /* JADX INFO: renamed from: C */
    public abstract int mo46593C();

    /* JADX INFO: renamed from: D */
    public abstract void mo46594D(boolean z10);

    /* JADX INFO: renamed from: E */
    public abstract long mo46595E();

    /* JADX INFO: renamed from: F */
    public abstract long mo46596F();

    /* JADX INFO: renamed from: K */
    public abstract Integer mo46597K();

    /* JADX INFO: renamed from: L */
    public abstract void mo46598L(Integer num);

    /* JADX INFO: renamed from: M */
    public abstract void mo46599M(Uri[] uriArr, String str);

    /* JADX INFO: renamed from: N */
    public abstract void mo46600N(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z10);

    /* JADX INFO: renamed from: O */
    public abstract void mo46601O(yr0 yr0Var);

    /* JADX INFO: renamed from: P */
    public abstract void mo46602P();

    /* JADX INFO: renamed from: Q */
    public abstract void mo46603Q(Surface surface, boolean z10) throws IOException;

    /* JADX INFO: renamed from: R */
    public abstract void mo46604R(float f10, boolean z10) throws IOException;

    /* JADX INFO: renamed from: S */
    public abstract void mo46605S();

    /* JADX INFO: renamed from: T */
    public abstract void mo46606T(long j10);

    /* JADX INFO: renamed from: U */
    public abstract void mo46607U(int i10);

    /* JADX INFO: renamed from: V */
    public abstract void mo46608V(int i10);

    /* JADX INFO: renamed from: r */
    public abstract void mo46629r(int i10);

    /* JADX INFO: renamed from: s */
    public abstract boolean mo46630s();

    /* JADX INFO: renamed from: t */
    public abstract int mo46631t();

    /* JADX INFO: renamed from: u */
    public abstract long mo46632u();

    /* JADX INFO: renamed from: v */
    public abstract void mo46633v(boolean z10);

    /* JADX INFO: renamed from: w */
    public abstract void mo46634w(int i10);

    /* JADX INFO: renamed from: x */
    public abstract void mo46635x(int i10);

    /* JADX INFO: renamed from: y */
    public abstract long mo46636y();

    /* JADX INFO: renamed from: z */
    public abstract long mo46637z();
}
