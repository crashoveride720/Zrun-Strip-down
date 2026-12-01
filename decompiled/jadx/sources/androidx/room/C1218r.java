package androidx.room;

import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.concurrent.locks.ReentrantLock;
import p739xn.C20221e0;
import p765yn.C20792l;

/* JADX INFO: renamed from: androidx.room.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1218r {

    /* JADX INFO: renamed from: b */
    public final long[] f5671b;

    /* JADX INFO: renamed from: c */
    public final boolean[] f5672c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f5673d;

    /* JADX INFO: renamed from: f */
    public volatile boolean f5675f;

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f5670a = new ReentrantLock();

    /* JADX INFO: renamed from: e */
    public final ReentrantLock f5674e = new ReentrantLock();

    /* JADX INFO: renamed from: androidx.room.r$a */
    public enum a {
        NO_OP,
        ADD,
        REMOVE;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f5680e = C13782b.m73170a(m6602a());
    }

    public C1218r(int i10) {
        this.f5671b = new long[i10];
        this.f5672c = new boolean[i10];
    }

    /* JADX INFO: renamed from: h */
    public final void m6598h() {
        ReentrantLock reentrantLock = this.f5670a;
        reentrantLock.lock();
        try {
            this.f5673d = true;
            C20221e0 c20221e0 = C20221e0.f100007a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m6599i(int[] iArr) {
        iArr.getClass();
        ReentrantLock reentrantLock = this.f5670a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : iArr) {
                long[] jArr = this.f5671b;
                long j10 = jArr[i10];
                jArr[i10] = 1 + j10;
                if (j10 == 0) {
                    this.f5673d = true;
                    z10 = true;
                }
            }
            return z10 || this.f5673d || this.f5675f;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m6600j(int[] iArr) {
        iArr.getClass();
        ReentrantLock reentrantLock = this.f5670a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : iArr) {
                long[] jArr = this.f5671b;
                long j10 = jArr[i10];
                jArr[i10] = j10 - 1;
                if (j10 == 1) {
                    this.f5673d = true;
                    z10 = true;
                }
            }
            return z10 || this.f5673d || this.f5675f;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6601k() {
        ReentrantLock reentrantLock = this.f5670a;
        reentrantLock.lock();
        try {
            C20792l.m97632s(this.f5672c, false, 0, 0, 6, null);
            this.f5673d = true;
            C20221e0 c20221e0 = C20221e0.f100007a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
