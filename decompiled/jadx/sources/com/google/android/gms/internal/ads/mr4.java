package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class mr4 {

    /* JADX INFO: renamed from: b */
    public static final a65 f52806b = a65.m46047a(new byte[0]);

    /* JADX INFO: renamed from: a */
    public final Map f52807a;

    /* JADX INFO: renamed from: a */
    public final Iterable m53086a(byte[] bArr) {
        Map map = this.f52807a;
        List list = (List) map.get(f52806b);
        List list2 = bArr.length >= 5 ? (List) map.get(a65.m46048b(bArr, 0, 5)) : null;
        if (list == null && list2 == null) {
            return new ArrayList();
        }
        if (list == null) {
            return list2;
        }
        return list2 == null ? list : new jr4(this, list2, list);
    }
}
