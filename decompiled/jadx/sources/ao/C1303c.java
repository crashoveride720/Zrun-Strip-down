package ao;

import java.util.Comparator;

/* JADX INFO: renamed from: ao.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C1303c implements Comparator<Comparable<? super Object>> {

    /* JADX INFO: renamed from: a */
    public static final C1303c f6140a = new C1303c();

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
        comparable.getClass();
        comparable2.getClass();
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C1302b.f6139a;
    }
}
