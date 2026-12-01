package kg;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: kg.q */
/* JADX INFO: loaded from: classes4.dex */
public final class C15389q<T> extends AbstractC15400v0<T> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Comparator<? super T>[] f83090a;

    public C15389q(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.f83090a = new Comparator[]{comparator, comparator2};
    }

    @Override // kg.AbstractC15400v0, java.util.Comparator
    public int compare(T t10, T t11) {
        int i10 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f83090a;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i10].compare(t10, t11);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C15389q) {
            return Arrays.equals(this.f83090a, ((C15389q) obj).f83090a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f83090a);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f83090a) + ")";
    }
}
