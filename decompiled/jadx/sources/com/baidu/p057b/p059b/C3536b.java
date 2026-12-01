package com.baidu.p057b.p059b;

import java.util.Comparator;

/* JADX INFO: renamed from: com.baidu.b.b.b */
/* JADX INFO: loaded from: classes.dex */
class C3536b implements Comparator {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(AbstractC3535a abstractC3535a, AbstractC3535a abstractC3535a2) {
        long jM15307b = abstractC3535a.m15307b() - abstractC3535a2.m15307b();
        if (jM15307b != 0) {
            return jM15307b > 0 ? -1 : 1;
        }
        return abstractC3535a.m15304a().compareTo(abstractC3535a2.m15304a());
    }
}
