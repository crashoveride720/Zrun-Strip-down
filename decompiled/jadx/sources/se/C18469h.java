package se;

import android.os.SystemClock;

/* JADX INFO: renamed from: se.h */
/* JADX INFO: loaded from: classes3.dex */
public class C18469h implements InterfaceC18466e {

    /* JADX INFO: renamed from: a */
    public static final C18469h f94163a = new C18469h();

    /* JADX INFO: renamed from: c */
    public static InterfaceC18466e m89636c() {
        return f94163a;
    }

    @Override // se.InterfaceC18466e
    /* JADX INFO: renamed from: a */
    public final long mo89627a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // se.InterfaceC18466e
    /* JADX INFO: renamed from: b */
    public final long mo89628b() {
        return System.currentTimeMillis();
    }

    @Override // se.InterfaceC18466e
    public final long nanoTime() {
        return System.nanoTime();
    }
}
