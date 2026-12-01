package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9001gc {
    /* JADX INFO: renamed from: a */
    public static String m49687a(List list) {
        Iterator it = list.iterator();
        String str = null;
        boolean z10 = false;
        while (it.hasNext()) {
            String str2 = ((C8778ad) it.next()).f42694a.f59683g.f52281p;
            if (C9676yh.m58224b(str2)) {
                return "video/mp4";
            }
            if (C9676yh.m58223a(str2)) {
                z10 = true;
            } else if (C9676yh.m58225c(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z10) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }
}
