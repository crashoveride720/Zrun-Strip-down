package p743y0;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import p765yn.C20792l;
import p769z0.C20932a;

/* JADX INFO: renamed from: y0.m */
/* JADX INFO: loaded from: classes.dex */
public class C20375m<E> implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f100403a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ int[] f100404b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object[] f100405c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ int f100406d;

    public C20375m(int i10) {
        if (i10 == 0) {
            this.f100404b = C20932a.f102151a;
            this.f100405c = C20932a.f102153c;
        } else {
            int iM98107e = C20932a.m98107e(i10);
            this.f100404b = new int[iM98107e];
            this.f100405c = new Object[iM98107e];
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96048a(int i10, E e10) {
        int i11 = this.f100406d;
        if (i11 != 0 && i10 <= this.f100404b[i11 - 1]) {
            m96054h(i10, e10);
            return;
        }
        if (this.f100403a && i11 >= this.f100404b.length) {
            C20376n.m96060d(this);
        }
        int i12 = this.f100406d;
        if (i12 >= this.f100404b.length) {
            int iM98107e = C20932a.m98107e(i12 + 1);
            this.f100404b = Arrays.copyOf(this.f100404b, iM98107e);
            this.f100405c = Arrays.copyOf(this.f100405c, iM98107e);
        }
        this.f100404b[i12] = i10;
        this.f100405c[i12] = e10;
        this.f100406d = i12 + 1;
    }

    /* JADX INFO: renamed from: b */
    public void m96049b() {
        int i10 = this.f100406d;
        Object[] objArr = this.f100405c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f100406d = 0;
        this.f100403a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C20375m<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        C20375m<E> c20375m = (C20375m) objClone;
        c20375m.f100404b = (int[]) this.f100404b.clone();
        c20375m.f100405c = (Object[]) this.f100405c.clone();
        return c20375m;
    }

    /* JADX INFO: renamed from: d */
    public E m96051d(int i10) {
        return (E) C20376n.m96059c(this, i10);
    }

    /* JADX INFO: renamed from: f */
    public int m96052f(E e10) {
        if (this.f100403a) {
            C20376n.m96060d(this);
        }
        int i10 = this.f100406d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f100405c[i11] == e10) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public int m96053g(int i10) {
        if (this.f100403a) {
            C20376n.m96060d(this);
        }
        return this.f100404b[i10];
    }

    /* JADX INFO: renamed from: h */
    public void m96054h(int i10, E e10) {
        int iM98103a = C20932a.m98103a(this.f100404b, this.f100406d, i10);
        if (iM98103a >= 0) {
            this.f100405c[iM98103a] = e10;
            return;
        }
        int i11 = ~iM98103a;
        if (i11 < this.f100406d && this.f100405c[i11] == C20376n.f100407a) {
            this.f100404b[i11] = i10;
            this.f100405c[i11] = e10;
            return;
        }
        if (this.f100403a && this.f100406d >= this.f100404b.length) {
            C20376n.m96060d(this);
            i11 = ~C20932a.m98103a(this.f100404b, this.f100406d, i10);
        }
        int i12 = this.f100406d;
        if (i12 >= this.f100404b.length) {
            int iM98107e = C20932a.m98107e(i12 + 1);
            this.f100404b = Arrays.copyOf(this.f100404b, iM98107e);
            this.f100405c = Arrays.copyOf(this.f100405c, iM98107e);
        }
        int i13 = this.f100406d;
        if (i13 - i11 != 0) {
            int[] iArr = this.f100404b;
            int i14 = i11 + 1;
            C20792l.m97618e(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.f100405c;
            C20792l.m97620g(objArr, objArr, i14, i11, this.f100406d);
        }
        this.f100404b[i11] = i10;
        this.f100405c[i11] = e10;
        this.f100406d++;
    }

    /* JADX INFO: renamed from: i */
    public int m96055i() {
        if (this.f100403a) {
            C20376n.m96060d(this);
        }
        return this.f100406d;
    }

    /* JADX INFO: renamed from: j */
    public E m96056j(int i10) {
        if (this.f100403a) {
            C20376n.m96060d(this);
        }
        Object[] objArr = this.f100405c;
        if (i10 < objArr.length) {
            return (E) objArr[i10];
        }
        C20369g c20369g = C20369g.f100382a;
        throw new ArrayIndexOutOfBoundsException();
    }

    public String toString() {
        if (m96055i() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f100406d * 28);
        sb2.append('{');
        int i10 = this.f100406d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m96053g(i11));
            sb2.append('=');
            E eM96056j = m96056j(i11);
            if (eM96056j != this) {
                sb2.append(eM96056j);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public C20375m() {
        this(0, 1, null);
    }

    public /* synthetic */ C20375m(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
