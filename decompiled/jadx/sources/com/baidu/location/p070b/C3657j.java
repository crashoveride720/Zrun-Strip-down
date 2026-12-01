package com.baidu.location.p070b;

import com.baidu.location.p075e.C3745g;
import com.baidu.location.p075e.C3746h;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.baidu.location.b.j */
/* JADX INFO: loaded from: classes2.dex */
public class C3657j {

    /* JADX INFO: renamed from: a */
    private static C3657j f17159a = null;

    /* JADX INFO: renamed from: b */
    private static String f17160b = "Temp_in.dat";

    /* JADX INFO: renamed from: c */
    private static File f17161c = new File(C3745g.f17792a, f17160b);

    /* JADX INFO: renamed from: d */
    private static StringBuffer f17162d = null;

    /* JADX INFO: renamed from: e */
    private static boolean f17163e = true;

    /* JADX INFO: renamed from: f */
    private static int f17164f = 0;

    /* JADX INFO: renamed from: g */
    private static int f17165g = 0;

    /* JADX INFO: renamed from: h */
    private static long f17166h = 0;

    /* JADX INFO: renamed from: i */
    private static long f17167i = 0;

    /* JADX INFO: renamed from: j */
    private static long f17168j = 0;

    /* JADX INFO: renamed from: k */
    private static double f17169k = 0.0d;

    /* JADX INFO: renamed from: l */
    private static double f17170l = 0.0d;

    /* JADX INFO: renamed from: m */
    private static int f17171m = 0;

    /* JADX INFO: renamed from: n */
    private static int f17172n = 0;

    /* JADX INFO: renamed from: o */
    private static int f17173o = 0;

    /* JADX INFO: renamed from: a */
    public static String m15912a() {
        int i10;
        File file = f17161c;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(f17161c, "rw");
            randomAccessFile.seek(0L);
            int i11 = randomAccessFile.readInt();
            int i12 = randomAccessFile.readInt();
            int i13 = randomAccessFile.readInt();
            if (!m15913a(i11, i12, i13)) {
                randomAccessFile.close();
                m15915c();
                return null;
            }
            if (i12 != 0 && i12 != i13) {
                long j10 = ((i12 - 1) * 1024) + 12;
                randomAccessFile.seek(j10);
                int i14 = randomAccessFile.readInt();
                byte[] bArr = new byte[i14];
                randomAccessFile.seek(j10 + 4);
                for (int i15 = 0; i15 < i14; i15++) {
                    bArr[i15] = randomAccessFile.readByte();
                }
                String str = new String(bArr);
                int i16 = C3746h.f17851ae;
                int i17 = 1;
                if (i11 < i16) {
                    i10 = i12 + 1;
                } else {
                    if (i12 != i16) {
                        i17 = 1 + i12;
                    }
                    i10 = i17;
                }
                randomAccessFile.seek(4L);
                randomAccessFile.writeInt(i10);
                randomAccessFile.close();
                return str;
            }
            randomAccessFile.close();
            return null;
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m15914b() {
        f17163e = true;
        f17162d = null;
        f17164f = 0;
        f17165g = 0;
        f17166h = 0L;
        f17167i = 0L;
        f17168j = 0L;
        f17169k = 0.0d;
        f17170l = 0.0d;
        f17171m = 0;
        f17172n = 0;
        f17173o = 0;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m15915c() {
        if (f17161c.exists()) {
            f17161c.delete();
        }
        if (!f17161c.getParentFile().exists()) {
            f17161c.getParentFile().mkdirs();
        }
        try {
            f17161c.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(f17161c, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(1);
            randomAccessFile.close();
            m15914b();
            return f17161c.exists();
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m15913a(int i10, int i11, int i12) {
        int i13;
        int i14;
        return i10 >= 0 && i10 <= (i13 = C3746h.f17851ae) && i11 >= 0 && i11 <= (i14 = i10 + 1) && i12 >= 1 && i12 <= i14 && i12 <= i13;
    }
}
