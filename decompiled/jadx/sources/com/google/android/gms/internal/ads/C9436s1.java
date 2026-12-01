package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.s1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9436s1 {

    /* JADX INFO: renamed from: d */
    public static final C9212m1 f56092d = new C9212m1(2, -9223372036854775807L, null);

    /* JADX INFO: renamed from: e */
    public static final C9212m1 f56093e = new C9212m1(3, -9223372036854775807L, null);

    /* JADX INFO: renamed from: a */
    public final InterfaceExecutorC9660y1 f56094a = InterfaceExecutorC9660y1.m58054Z(m93.m52686G("ExoPlayer:Loader:ProgressiveMediaPeriod"), new ev1() { // from class: com.google.android.gms.internal.ads.l1
        @Override // com.google.android.gms.internal.ads.ev1
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo48188a(Object obj) {
            ((ExecutorService) obj).shutdown();
        }
    });

    /* JADX INFO: renamed from: b */
    public HandlerC9249n1 f56095b;

    /* JADX INFO: renamed from: c */
    public IOException f56096c;

    public C9436s1(String str) {
    }

    /* JADX INFO: renamed from: a */
    public static C9212m1 m55387a(boolean z10, long j10) {
        return new C9212m1(z10 ? 1 : 0, j10, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m55388b() {
        this.f56096c = null;
    }

    /* JADX INFO: renamed from: c */
    public final long m55389c(InterfaceC9287o1 interfaceC9287o1, InterfaceC9137k1 interfaceC9137k1, int i10) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.f56096c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC9249n1(this, looperMyLooper, interfaceC9287o1, interfaceC9137k1, i10, jElapsedRealtime).m53229b(0L);
        return jElapsedRealtime;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m55390d() {
        return this.f56095b != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m55391e() {
        HandlerC9249n1 handlerC9249n1 = this.f56095b;
        handlerC9249n1.getClass();
        handlerC9249n1.m53230c(false);
    }

    /* JADX INFO: renamed from: f */
    public final void m55392f(InterfaceC9324p1 interfaceC9324p1) {
        HandlerC9249n1 handlerC9249n1 = this.f56095b;
        if (handlerC9249n1 != null) {
            handlerC9249n1.m53230c(true);
        }
        InterfaceExecutorC9660y1 interfaceExecutorC9660y1 = this.f56094a;
        interfaceExecutorC9660y1.execute(new RunnableC9362q1(interfaceC9324p1));
        interfaceExecutorC9660y1.mo57675k();
    }

    /* JADX INFO: renamed from: g */
    public final void m55393g(int i10) throws IOException {
        IOException iOException = this.f56096c;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC9249n1 handlerC9249n1 = this.f56095b;
        if (handlerC9249n1 != null) {
            handlerC9249n1.m53228a(i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceExecutorC9660y1 m55394h() {
        return this.f56094a;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ HandlerC9249n1 m55395i() {
        return this.f56095b;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m55396j(HandlerC9249n1 handlerC9249n1) {
        this.f56095b = handlerC9249n1;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m55397k(IOException iOException) {
        this.f56096c = iOException;
    }
}
