package p765yn;

import ao.C1301a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bouncycastle.crypto.generators.C17173b;
import p687vo.C19608d0;
import to.C18910f;

/* JADX INFO: renamed from: yn.r */
/* JADX INFO: loaded from: classes5.dex */
public class C20803r extends C20802q {
    /* JADX INFO: renamed from: g */
    public static <T> ArrayList<T> m97720g(T... tArr) {
        tArr.getClass();
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(m97721h(tArr, true));
    }

    /* JADX INFO: renamed from: h */
    public static final <T> Collection<T> m97721h(T[] tArr, boolean z10) {
        tArr.getClass();
        return new C20784h(tArr, z10);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Collection m97722i(Object[] objArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m97721h(objArr, z10);
    }

    /* JADX INFO: renamed from: j */
    public static final <T extends Comparable<? super T>> int m97723j(List<? extends T> list, T t10, int i10, int i11) {
        list.getClass();
        m97732s(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iM6936a = C1301a.m6936a(list.get(i13), t10);
            if (iM6936a < 0) {
                i10 = i13 + 1;
            } else {
                if (iM6936a <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ int m97724k(List list, Comparable comparable, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = list.size();
        }
        return m97723j(list, comparable, i10, i11);
    }

    /* JADX INFO: renamed from: l */
    public static <T> List<T> m97725l() {
        return C20775c0.f101993a;
    }

    /* JADX INFO: renamed from: m */
    public static C18910f m97726m(Collection<?> collection) {
        collection.getClass();
        return new C18910f(0, collection.size() - 1);
    }

    /* JADX INFO: renamed from: n */
    public static <T> int m97727n(List<? extends T> list) {
        list.getClass();
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: o */
    public static <T> List<T> m97728o(T... tArr) {
        tArr.getClass();
        return tArr.length > 0 ? C20792l.m97616c(tArr) : m97725l();
    }

    /* JADX INFO: renamed from: p */
    public static <T> List<T> m97729p(T... tArr) {
        tArr.getClass();
        return C20796n.m97663E(tArr);
    }

    /* JADX INFO: renamed from: q */
    public static <T> List<T> m97730q(T... tArr) {
        tArr.getClass();
        return tArr.length == 0 ? new ArrayList() : new ArrayList(m97721h(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public static final <T> List<T> m97731r(List<? extends T> list) {
        list.getClass();
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : C20802q.m97718e(list.get(0));
        }
        return m97725l();
    }

    /* JADX INFO: renamed from: s */
    public static final void m97732s(int i10, int i11, int i12) {
        if (i11 > i12) {
            C17173b.m84765a("fromIndex (", i11, ") is greater than toIndex (", i12, ").");
            return;
        }
        if (i11 >= 0) {
            if (i12 <= i10) {
                return;
            }
            C19608d0.m93836a("toIndex (", i12, ") is greater than size (", i10);
        } else {
            throw new IndexOutOfBoundsException("fromIndex (" + i11 + ") is less than zero.");
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m97733t() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: u */
    public static void m97734u() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
