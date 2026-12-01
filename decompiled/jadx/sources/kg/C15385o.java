package kg;

import java.io.Serializable;
import java.util.Comparator;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.o */
/* JADX INFO: loaded from: classes4.dex */
public final class C15385o<T> extends AbstractC15400v0<T> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Comparator<T> f83080a;

    public C15385o(Comparator<T> comparator) {
        this.f83080a = (Comparator) C14892o.m77294l(comparator);
    }

    @Override // kg.AbstractC15400v0, java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f83080a.compare(t10, t11);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C15385o) {
            return this.f83080a.equals(((C15385o) obj).f83080a);
        }
        return false;
    }

    public int hashCode() {
        return this.f83080a.hashCode();
    }

    public String toString() {
        return this.f83080a.toString();
    }
}
