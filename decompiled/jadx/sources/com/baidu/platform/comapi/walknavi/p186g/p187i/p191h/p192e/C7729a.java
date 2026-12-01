package com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.e.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7729a {
    /* JADX INFO: renamed from: a */
    public static void m41382a(File file, boolean z10) {
        if (file == null || !file.isDirectory()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m41382a(file2, z10);
                } else {
                    file2.delete();
                }
            }
        }
        if (z10) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m41383b(File file) {
        if (file != null && file.exists()) {
            return file.delete();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m41384c(File file) {
        File parentFile;
        if (file == null || (parentFile = file.getParentFile()) == null || parentFile.exists()) {
            return;
        }
        parentFile.mkdirs();
    }

    /* JADX INFO: renamed from: d */
    public static FileOutputStream m41385d(File file) throws IOException {
        m41383b(file);
        m41384c(file);
        file.createNewFile();
        return new FileOutputStream(file);
    }

    /* JADX INFO: renamed from: a */
    public static void m41381a(File file) {
        m41382a(file, true);
    }
}
