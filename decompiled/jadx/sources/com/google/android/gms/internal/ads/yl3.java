package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public interface yl3 {
    /* JADX INFO: renamed from: a */
    static String m58280a(File file, String str, cm3 cm3Var) {
        return new File(file, str).getPath();
    }

    /* JADX INFO: renamed from: b */
    default String m58281b(File file, String str) {
        return m58280a(file, str, cm3.f45422a);
    }
}
