package sb;

import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;
import sb.C18450f.a;

/* JADX INFO: renamed from: sb.f */
/* JADX INFO: loaded from: classes3.dex */
public class C18450f<T extends a> {

    /* JADX INFO: renamed from: g */
    public static int f94080g;

    /* JADX INFO: renamed from: a */
    public int f94081a;

    /* JADX INFO: renamed from: b */
    public int f94082b;

    /* JADX INFO: renamed from: c */
    public Object[] f94083c;

    /* JADX INFO: renamed from: d */
    public int f94084d;

    /* JADX INFO: renamed from: e */
    public T f94085e;

    /* JADX INFO: renamed from: f */
    public float f94086f;

    /* JADX INFO: renamed from: sb.f$a */
    public static abstract class a {

        /* JADX INFO: renamed from: b */
        public static int f94087b = -1;

        /* JADX INFO: renamed from: a */
        public int f94088a = f94087b;

        /* JADX INFO: renamed from: a */
        public abstract a mo89486a();
    }

    public C18450f(int i10, T t10) {
        if (i10 <= 0) {
            C16412h0.m82600a("Object Pool must be instantiated with a capacity greater than 0!");
            throw null;
        }
        this.f94082b = i10;
        this.f94083c = new Object[i10];
        this.f94084d = 0;
        this.f94085e = t10;
        this.f94086f = 1.0f;
        m89499d();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] sb.f.class) */
    /* JADX INFO: renamed from: a */
    public static synchronized C18450f m89496a(int i10, a aVar) {
        C18450f c18450f;
        synchronized (C18450f.class) {
            c18450f = new C18450f(i10, aVar);
            int i11 = f94080g;
            c18450f.f94081a = i11;
            f94080g = i11 + 1;
        }
        return c18450f;
    }

    /* JADX INFO: renamed from: b */
    public synchronized T m89497b() {
        T t10;
        try {
            if (this.f94084d == -1 && this.f94086f > LlmConfig.TEMPERATURE_MIN) {
                m89499d();
            }
            Object[] objArr = this.f94083c;
            int i10 = this.f94084d;
            t10 = (T) objArr[i10];
            t10.f94088a = a.f94087b;
            this.f94084d = i10 - 1;
        } catch (Throwable th2) {
            throw th2;
        }
        return t10;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m89498c(T t10) {
        try {
            int i10 = t10.f94088a;
            if (i10 != a.f94087b) {
                if (i10 == this.f94081a) {
                    throw new IllegalArgumentException("The object passed is already stored in this pool!");
                }
                throw new IllegalArgumentException("The object to recycle already belongs to poolId " + t10.f94088a + ".  Object cannot belong to two different pool instances simultaneously!");
            }
            int i11 = this.f94084d + 1;
            this.f94084d = i11;
            if (i11 >= this.f94083c.length) {
                m89501f();
            }
            t10.f94088a = this.f94081a;
            this.f94083c[this.f94084d] = t10;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m89499d() {
        m89500e(this.f94086f);
    }

    /* JADX INFO: renamed from: e */
    public final void m89500e(float f10) {
        int i10 = this.f94082b;
        int i11 = (int) (i10 * f10);
        if (i11 < 1) {
            i10 = 1;
        } else if (i11 <= i10) {
            i10 = i11;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            this.f94083c[i12] = this.f94085e.mo89486a();
        }
        this.f94084d = i10 - 1;
    }

    /* JADX INFO: renamed from: f */
    public final void m89501f() {
        int i10 = this.f94082b;
        int i11 = i10 * 2;
        this.f94082b = i11;
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i10; i12++) {
            objArr[i12] = this.f94083c[i12];
        }
        this.f94083c = objArr;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006 A[PHI: r0
      0x0006: PHI (r0v2 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: g */
    public void m89502g(float f10) {
        float f11 = 1.0f;
        if (f10 > 1.0f) {
            f10 = f11;
        } else {
            f11 = LlmConfig.TEMPERATURE_MIN;
            if (f10 < LlmConfig.TEMPERATURE_MIN) {
                f10 = f11;
            }
        }
        this.f94086f = f10;
    }
}
