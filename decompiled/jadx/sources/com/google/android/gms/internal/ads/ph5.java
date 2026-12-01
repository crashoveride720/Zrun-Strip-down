package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ph5 {
    /* JADX INFO: renamed from: a */
    public static List m54280a(int i10) {
        return i10 == 0 ? Collections.EMPTY_LIST : new ArrayList(i10);
    }

    /* JADX INFO: renamed from: b */
    public static HashSet m54281b(int i10) {
        return new HashSet(m54283d(i10));
    }

    /* JADX INFO: renamed from: c */
    public static LinkedHashMap m54282c(int i10) {
        return new LinkedHashMap(m54283d(i10));
    }

    /* JADX INFO: renamed from: d */
    public static int m54283d(int i10) {
        if (i10 < 3) {
            return i10 + 1;
        }
        if (i10 < 1073741824) {
            return (int) ((i10 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }
}
