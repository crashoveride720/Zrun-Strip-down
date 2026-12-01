package com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.e.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7732d {
    /* JADX INFO: renamed from: a */
    public static boolean m41395a(File file, File file2) throws Throwable {
        Throwable th2;
        ZipInputStream zipInputStream = null;
        try {
            ZipInputStream zipInputStream2 = new ZipInputStream(new CheckedInputStream(new FileInputStream(file), new CRC32()));
            try {
                m41394a(zipInputStream2, file2);
                C7731c.m41388a(zipInputStream2);
                return true;
            } catch (IOException unused) {
                zipInputStream = zipInputStream2;
                C7731c.m41388a(zipInputStream);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                zipInputStream = zipInputStream2;
                C7731c.m41388a(zipInputStream);
                throw th2;
            }
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m41394a(ZipInputStream zipInputStream, File file) throws Throwable {
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                return;
            }
            File file2 = new File(file, nextEntry.getName());
            C7729a.m41384c(file2);
            if (nextEntry.isDirectory()) {
                file2.mkdirs();
            } else {
                C7731c.m41389a(zipInputStream, file2);
            }
            zipInputStream.closeEntry();
        }
    }
}
