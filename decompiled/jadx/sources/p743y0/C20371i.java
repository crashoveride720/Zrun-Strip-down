package p743y0;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import p765yn.C20792l;
import p769z0.C20932a;
import p769z0.C20935d;

/* JADX INFO: renamed from: y0.i */
/* JADX INFO: loaded from: classes.dex */
public class C20371i<E> implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f100386a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ long[] f100387b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object[] f100388c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ int f100389d;

    public C20371i(int i10) {
        if (i10 == 0) {
            this.f100387b = C20932a.f102152b;
            this.f100388c = C20932a.f102153c;
        } else {
            int iM98108f = C20932a.m98108f(i10);
            this.f100387b = new long[iM98108f];
            this.f100388c = new Object[iM98108f];
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96021a() {
        int i10 = this.f100389d;
        Object[] objArr = this.f100388c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f100389d = 0;
        this.f100386a = false;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C20371i<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        C20371i<E> c20371i = (C20371i) objClone;
        c20371i.f100387b = (long[]) this.f100387b.clone();
        c20371i.f100388c = (Object[]) this.f100388c.clone();
        return c20371i;
    }

    /* JADX INFO: renamed from: c */
    public boolean m96023c(long j10) {
        return m96025f(j10) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public E m96024d(long j10) {
        int iM98104b = C20932a.m98104b(this.f100387b, this.f100389d, j10);
        if (iM98104b < 0 || this.f100388c[iM98104b] == C20372j.f100390a) {
            return null;
        }
        return (E) this.f100388c[iM98104b];
    }

    /* JADX INFO: renamed from: f */
    public int m96025f(long j10) {
        if (this.f100386a) {
            int i10 = this.f100389d;
            long[] jArr = this.f100387b;
            Object[] objArr = this.f100388c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C20372j.f100390a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f100386a = false;
            this.f100389d = i11;
        }
        return C20932a.m98104b(this.f100387b, this.f100389d, j10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m96026g() {
        return m96031l() == 0;
    }

    /* JADX INFO: renamed from: h */
    public long m96027h(int i10) {
        if (!(i10 >= 0 && i10 < this.f100389d)) {
            C20935d.m98114a("Expected index to be within 0..size()-1, but was " + i10);
        }
        if (this.f100386a) {
            int i11 = this.f100389d;
            long[] jArr = this.f100387b;
            Object[] objArr = this.f100388c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != C20372j.f100390a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f100386a = false;
            this.f100389d = i12;
        }
        return this.f100387b[i10];
    }

    /* JADX INFO: renamed from: i */
    public void m96028i(long j10, E e10) {
        int iM98104b = C20932a.m98104b(this.f100387b, this.f100389d, j10);
        if (iM98104b >= 0) {
            this.f100388c[iM98104b] = e10;
            return;
        }
        int i10 = ~iM98104b;
        if (i10 < this.f100389d && this.f100388c[i10] == C20372j.f100390a) {
            this.f100387b[i10] = j10;
            this.f100388c[i10] = e10;
            return;
        }
        if (this.f100386a) {
            int i11 = this.f100389d;
            long[] jArr = this.f100387b;
            if (i11 >= jArr.length) {
                Object[] objArr = this.f100388c;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr[i13];
                    if (obj != C20372j.f100390a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f100386a = false;
                this.f100389d = i12;
                i10 = ~C20932a.m98104b(this.f100387b, i12, j10);
            }
        }
        int i14 = this.f100389d;
        if (i14 >= this.f100387b.length) {
            int iM98108f = C20932a.m98108f(i14 + 1);
            this.f100387b = Arrays.copyOf(this.f100387b, iM98108f);
            this.f100388c = Arrays.copyOf(this.f100388c, iM98108f);
        }
        int i15 = this.f100389d;
        if (i15 - i10 != 0) {
            long[] jArr2 = this.f100387b;
            int i16 = i10 + 1;
            C20792l.m97619f(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = this.f100388c;
            C20792l.m97620g(objArr2, objArr2, i16, i10, this.f100389d);
        }
        this.f100387b[i10] = j10;
        this.f100388c[i10] = e10;
        this.f100389d++;
    }

    /* JADX INFO: renamed from: j */
    public void m96029j(long j10) {
        int iM98104b = C20932a.m98104b(this.f100387b, this.f100389d, j10);
        if (iM98104b < 0 || this.f100388c[iM98104b] == C20372j.f100390a) {
            return;
        }
        this.f100388c[iM98104b] = C20372j.f100390a;
        this.f100386a = true;
    }

    /* JADX INFO: renamed from: k */
    public void m96030k(int i10) {
        if (this.f100388c[i10] != C20372j.f100390a) {
            this.f100388c[i10] = C20372j.f100390a;
            this.f100386a = true;
        }
    }

    /* JADX INFO: renamed from: l */
    public int m96031l() {
        if (this.f100386a) {
            int i10 = this.f100389d;
            long[] jArr = this.f100387b;
            Object[] objArr = this.f100388c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C20372j.f100390a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f100386a = false;
            this.f100389d = i11;
        }
        return this.f100389d;
    }

    /* JADX INFO: renamed from: m */
    public E m96032m(int i10) {
        if (!(i10 >= 0 && i10 < this.f100389d)) {
            C20935d.m98114a("Expected index to be within 0..size()-1, but was " + i10);
        }
        if (this.f100386a) {
            int i11 = this.f100389d;
            long[] jArr = this.f100387b;
            Object[] objArr = this.f100388c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != C20372j.f100390a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f100386a = false;
            this.f100389d = i12;
        }
        return (E) this.f100388c[i10];
    }

    public String toString() {
        if (m96031l() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f100389d * 28);
        sb2.append('{');
        int i10 = this.f100389d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m96027h(i11));
            sb2.append('=');
            E eM96032m = m96032m(i11);
            if (eM96032m != sb2) {
                sb2.append(eM96032m);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public C20371i() {
        this(0, 1, null);
    }

    public /* synthetic */ C20371i(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
