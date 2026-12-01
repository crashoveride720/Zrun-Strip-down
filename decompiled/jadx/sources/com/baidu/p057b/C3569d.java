package com.baidu.p057b;

import java.util.Comparator;

/* JADX INFO: renamed from: com.baidu.b.d */
/* JADX INFO: loaded from: classes.dex */
class C3569d implements Comparator {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C3542c f16426a;

    public C3569d(C3542c c3542c) {
        this.f16426a = c3542c;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(C3534b c3534b, C3534b c3534b2) {
        int i10 = c3534b2.f16290b - c3534b.f16290b;
        if (i10 == 0) {
            boolean z10 = c3534b.f16292d;
            if (z10 && c3534b2.f16292d) {
                return 0;
            }
            if (z10) {
                return -1;
            }
            if (c3534b2.f16292d) {
                return 1;
            }
        }
        return i10;
    }
}
