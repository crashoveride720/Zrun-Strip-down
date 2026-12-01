package com.baidu.p055ar;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.baidu.ar.kx */
/* JADX INFO: loaded from: classes.dex */
public class C3282kx {
    /* JADX INFO: renamed from: a */
    private static void m14554a(ZipInputStream zipInputStream, File file) throws Throwable {
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                return;
            }
            String name = nextEntry.getName();
            if (name == null || !name.contains("../")) {
                File file2 = new File(file, name);
                C3271km.m14484e(file2);
                if (nextEntry.isDirectory()) {
                    file2.mkdirs();
                } else {
                    C3273ko.m14500a(zipInputStream, file2);
                }
                zipInputStream.closeEntry();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14555b(File file, File file2) throws Throwable {
        Throwable th2;
        IOException e10;
        ZipInputStream zipInputStream = null;
        try {
            ZipInputStream zipInputStream2 = new ZipInputStream(new CheckedInputStream(new FileInputStream(file), new CRC32()));
            try {
                m14554a(zipInputStream2, file2);
                C3273ko.closeQuietly(zipInputStream2);
                return true;
            } catch (IOException e11) {
                e10 = e11;
                zipInputStream = zipInputStream2;
                try {
                    e10.printStackTrace();
                    C3273ko.closeQuietly(zipInputStream);
                    return false;
                } catch (Throwable th3) {
                    th2 = th3;
                    C3273ko.closeQuietly(zipInputStream);
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
                zipInputStream = zipInputStream2;
                C3273ko.closeQuietly(zipInputStream);
                throw th2;
            }
        } catch (IOException e12) {
            e10 = e12;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    /* JADX INFO: renamed from: cr */
    public static boolean m14556cr(String str) {
        try {
            try {
                m14553a(new ZipFile(str));
                return true;
            } catch (IOException e10) {
                e10.printStackTrace();
                m14553a(null);
                return false;
            }
        } catch (Throwable th2) {
            m14553a(null);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14553a(ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }
}
