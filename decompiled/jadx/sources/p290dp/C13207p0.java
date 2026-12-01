package p290dp;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p290dp.InterfaceC13209q0;

/* JADX INFO: renamed from: dp.p0 */
/* JADX INFO: loaded from: classes5.dex */
public class C13207p0<T extends InterfaceC13209q0 & Comparable<? super T>> {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f74318b = AtomicIntegerFieldUpdater.newUpdater(C13207p0.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a */
    public T[] f74319a;

    /* JADX INFO: renamed from: a */
    public final void m70924a(T t10) {
        t10.mo70943d(this);
        InterfaceC13209q0[] interfaceC13209q0ArrM70929g = m70929g();
        int iM70926c = m70926c();
        m70933k(iM70926c + 1);
        interfaceC13209q0ArrM70929g[iM70926c] = t10;
        t10.setIndex(iM70926c);
        m70935m(iM70926c);
    }

    /* JADX INFO: renamed from: b */
    public final T m70925b() {
        T[] tArr = this.f74319a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m70926c() {
        return f74318b.get(this);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m70927e() {
        return m70926c() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final T m70928f() {
        T t10;
        synchronized (this) {
            t10 = (T) m70925b();
        }
        return t10;
    }

    /* JADX INFO: renamed from: g */
    public final T[] m70929g() {
        T[] tArr = this.f74319a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new InterfaceC13209q0[4];
            this.f74319a = tArr2;
            return tArr2;
        }
        if (m70926c() < tArr.length) {
            return tArr;
        }
        T[] tArr3 = (T[]) ((InterfaceC13209q0[]) Arrays.copyOf(tArr, m70926c() * 2));
        this.f74319a = tArr3;
        return tArr3;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m70930h(T t10) {
        boolean z10;
        synchronized (this) {
            if (t10.mo70942b() == null) {
                z10 = false;
            } else {
                m70931i(t10.getIndex());
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    /* JADX INFO: renamed from: i */
    public final T m70931i(int i10) {
        T[] tArr = this.f74319a;
        tArr.getClass();
        m70933k(m70926c() - 1);
        if (i10 < m70926c()) {
            m70936n(i10, m70926c());
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                T t10 = tArr[i10];
                t10.getClass();
                T t11 = tArr[i11];
                t11.getClass();
                if (((Comparable) t10).compareTo(t11) < 0) {
                    m70936n(i10, i11);
                    m70935m(i11);
                } else {
                    m70934l(i10);
                }
            } else {
                m70934l(i10);
            }
        }
        T t12 = tArr[m70926c()];
        t12.getClass();
        t12.mo70943d(null);
        t12.setIndex(-1);
        tArr[m70926c()] = null;
        return t12;
    }

    /* JADX INFO: renamed from: j */
    public final T m70932j() {
        T t10;
        synchronized (this) {
            t10 = m70926c() > 0 ? (T) m70931i(0) : null;
        }
        return t10;
    }

    /* JADX INFO: renamed from: k */
    public final void m70933k(int i10) {
        f74318b.set(this, i10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX INFO: renamed from: l */
    public final void m70934l(int i10) {
        while (true) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            if (i12 >= m70926c()) {
                return;
            }
            T[] tArr = this.f74319a;
            tArr.getClass();
            int i13 = i11 + 2;
            if (i13 < m70926c()) {
                T t10 = tArr[i13];
                t10.getClass();
                T t11 = tArr[i12];
                t11.getClass();
                if (((Comparable) t10).compareTo(t11) >= 0) {
                    i13 = i12;
                }
            } else {
                i13 = i12;
            }
            T t12 = tArr[i10];
            t12.getClass();
            T t13 = tArr[i13];
            t13.getClass();
            if (((Comparable) t12).compareTo(t13) <= 0) {
                return;
            }
            m70936n(i10, i13);
            i10 = i13;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m70935m(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f74319a;
            tArr.getClass();
            int i11 = (i10 - 1) / 2;
            T t10 = tArr[i11];
            t10.getClass();
            T t11 = tArr[i10];
            t11.getClass();
            if (((Comparable) t10).compareTo(t11) <= 0) {
                return;
            }
            m70936n(i10, i11);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m70936n(int i10, int i11) {
        T[] tArr = this.f74319a;
        tArr.getClass();
        T t10 = tArr[i11];
        t10.getClass();
        T t11 = tArr[i10];
        t11.getClass();
        tArr[i10] = t10;
        tArr[i11] = t11;
        t10.setIndex(i10);
        t11.setIndex(i11);
    }
}
