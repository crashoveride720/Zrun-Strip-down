package p774z5;

import android.os.Handler;
import android.os.Looper;
import p566q1.C17540j;
import p748y5.InterfaceC20548p;

/* JADX INFO: renamed from: z5.a */
/* JADX INFO: loaded from: classes.dex */
public class C21073a implements InterfaceC20548p {

    /* JADX INFO: renamed from: a */
    public final Handler f102410a = C17540j.m85579a(Looper.getMainLooper());

    @Override // p748y5.InterfaceC20548p
    /* JADX INFO: renamed from: a */
    public void mo96950a(Runnable runnable) {
        this.f102410a.removeCallbacks(runnable);
    }

    @Override // p748y5.InterfaceC20548p
    /* JADX INFO: renamed from: b */
    public void mo96951b(long j10, Runnable runnable) {
        this.f102410a.postDelayed(runnable, j10);
    }
}
