package cm;

import java.util.Collection;
import java.util.List;
import p765yn.C20803r;

/* JADX INFO: renamed from: cm.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C2295u {
    /* JADX INFO: renamed from: a */
    public static final int m9592a(List<C2293t> list) {
        list.getClass();
        List<C2293t> list2 = list;
        int i10 = 0;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return 0;
        }
        for (C2293t c2293t : list2) {
            if (c2293t.m9588o() == EnumC2305z.AI || c2293t.m9588o() == EnumC2305z.VIDEO || c2293t.m9588o() == EnumC2305z.MASSIVE) {
                i10++;
                if (i10 < 0) {
                    C20803r.m97733t();
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static final int m9593b(List<C2293t> list, int i10) {
        list.getClass();
        return i10 - m9592a(list);
    }
}
