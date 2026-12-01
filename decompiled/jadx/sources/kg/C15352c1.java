package kg;

import java.io.Serializable;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.c1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15352c1 extends AbstractC15400v0<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final C15352c1 f82945a = new C15352c1();

    @Override // kg.AbstractC15400v0
    /* JADX INFO: renamed from: g */
    public <S extends Comparable<?>> AbstractC15400v0<S> mo79372g() {
        return AbstractC15400v0.m79694d();
    }

    @Override // kg.AbstractC15400v0, java.util.Comparator
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        C14892o.m77294l(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
