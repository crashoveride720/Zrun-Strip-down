package p528op;

import p739xn.C20221e0;
import p765yn.C20786i;

/* JADX INFO: renamed from: op.f */
/* JADX INFO: loaded from: classes5.dex */
public class C17014f {

    /* JADX INFO: renamed from: a */
    public final C20786i<char[]> f87597a = new C20786i<>();

    /* JADX INFO: renamed from: b */
    public int f87598b;

    /* JADX INFO: renamed from: a */
    public final void m84545a(char[] cArr) {
        cArr.getClass();
        synchronized (this) {
            try {
                if (this.f87598b + cArr.length < C17010d.f87588a) {
                    this.f87598b += cArr.length;
                    this.f87597a.addLast(cArr);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final char[] m84546b(int i10) {
        char[] cArrM97609x;
        synchronized (this) {
            cArrM97609x = this.f87597a.m97609x();
            if (cArrM97609x != null) {
                this.f87598b -= cArrM97609x.length;
            } else {
                cArrM97609x = null;
            }
        }
        return cArrM97609x == null ? new char[i10] : cArrM97609x;
    }
}
