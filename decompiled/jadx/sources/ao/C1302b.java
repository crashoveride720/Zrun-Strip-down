package ao;

import java.util.Comparator;

/* JADX INFO: renamed from: ao.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C1302b implements Comparator<Comparable<? super Object>> {

    /* JADX INFO: renamed from: a */
    public static final C1302b f6139a = new C1302b();

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C1303c.f6140a;
    }
}
