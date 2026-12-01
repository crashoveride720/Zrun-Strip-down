package p416jg;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: jg.q */
/* JADX INFO: loaded from: classes4.dex */
public final class C14894q {

    /* JADX INFO: renamed from: jg.q$b */
    public static class b<T> implements InterfaceC14893p<T>, Serializable {

        /* JADX INFO: renamed from: a */
        public final List<? extends InterfaceC14893p<? super T>> f81066a;

        public b(List<? extends InterfaceC14893p<? super T>> list) {
            this.f81066a = list;
        }

        @Override // p416jg.InterfaceC14893p
        public boolean apply(T t10) {
            for (int i10 = 0; i10 < this.f81066a.size(); i10++) {
                if (!this.f81066a.get(i10).apply(t10)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f81066a.equals(((b) obj).f81066a);
            }
            return false;
        }

        public int hashCode() {
            return this.f81066a.hashCode() + 306654252;
        }

        public String toString() {
            return C14894q.m77305d("and", this.f81066a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static <T> InterfaceC14893p<T> m77303b(InterfaceC14893p<? super T> interfaceC14893p, InterfaceC14893p<? super T> interfaceC14893p2) {
        return new b(m77304c((InterfaceC14893p) C14892o.m77294l(interfaceC14893p), (InterfaceC14893p) C14892o.m77294l(interfaceC14893p2)));
    }

    /* JADX INFO: renamed from: c */
    public static <T> List<InterfaceC14893p<? super T>> m77304c(InterfaceC14893p<? super T> interfaceC14893p, InterfaceC14893p<? super T> interfaceC14893p2) {
        return Arrays.asList(interfaceC14893p, interfaceC14893p2);
    }

    /* JADX INFO: renamed from: d */
    public static String m77305d(String str, Iterable<?> iterable) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}
