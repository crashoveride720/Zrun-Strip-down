package com.baidu.p057b.p067f;

import java.io.CharArrayWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.b.f.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3579c {
    /* JADX INFO: renamed from: a */
    public static String m15485a(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    char[] cArr = new char[8192];
                    CharArrayWriter charArrayWriter = new CharArrayWriter();
                    while (true) {
                        int i10 = fileReader.read(cArr);
                        if (i10 <= 0) {
                            String string = charArrayWriter.toString();
                            try {
                                fileReader.close();
                                return string;
                            } catch (Exception e10) {
                                m15487a(e10);
                                return string;
                            }
                        }
                        charArrayWriter.write(cArr, 0, i10);
                        th = th;
                        fileReader2 = fileReader;
                        if (fileReader2 != null) {
                            try {
                                fileReader2.close();
                            } catch (Exception e11) {
                                m15487a(e11);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                    m15487a(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e13) {
                            m15487a(e13);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileReader2 = fileReader;
            }
        } catch (Exception e14) {
            e = e14;
            fileReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m15486a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                m15487a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m15487a(Throwable th2) {
    }
}
