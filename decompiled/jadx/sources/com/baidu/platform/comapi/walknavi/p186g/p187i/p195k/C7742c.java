package com.baidu.platform.comapi.walknavi.p186g.p187i.p195k;

import java.io.File;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C7742c {
    /* JADX INFO: renamed from: a */
    public static boolean m41420a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return true;
        }
        try {
            file.mkdirs();
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
