package com.baidu.navisdk.apm.cpu;

import android.os.Process;
import com.baidu.navisdk.module.cpu.C5050a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.io.File;
import java.io.FileFilter;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.baidu.navisdk.apm.cpu.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4332a {

    /* JADX INFO: renamed from: a */
    private static String f21265a;

    /* JADX INFO: renamed from: com.baidu.navisdk.apm.cpu.a$a */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    static {
        new a();
        f21265a = null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0041: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:15:0x0040 */
    /* JADX INFO: renamed from: a */
    public static C5050a m19167a(String str) throws Throwable {
        Throwable th2;
        Exception exc;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        String strSubstring;
        RandomAccessFile randomAccessFile3 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(str, "r");
                try {
                    String line = randomAccessFile.readLine();
                    int iIndexOf = line.indexOf("(");
                    int iIndexOf2 = line.indexOf(")");
                    if (iIndexOf <= 0 || iIndexOf2 <= 0) {
                        strSubstring = null;
                    } else {
                        strSubstring = line.substring(iIndexOf, iIndexOf2 + 1);
                        if (strSubstring.contains(" ")) {
                            String strReplaceAll = strSubstring.replaceAll("\\s+", "-");
                            if (strSubstring.equals(strReplaceAll)) {
                                strSubstring = null;
                            } else {
                                line = line.replace(strSubstring, strReplaceAll);
                            }
                        } else {
                            strSubstring = null;
                        }
                    }
                    String[] strArrSplit = line.split("\\s+");
                    long j10 = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16]);
                    if (strArrSplit.length < 39) {
                        int i10 = Integer.parseInt(strArrSplit[0]);
                        if (strSubstring == null) {
                            strSubstring = strArrSplit[1];
                        }
                        C5050a c5050a = new C5050a(i10, strSubstring, j10);
                        try {
                            randomAccessFile.close();
                            return c5050a;
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            return c5050a;
                        }
                    }
                    int i11 = Integer.parseInt(strArrSplit[38]);
                    int i12 = Integer.parseInt(strArrSplit[0]);
                    if (strSubstring == null) {
                        strSubstring = strArrSplit[1];
                    }
                    C5050a c5050a2 = new C5050a(i12, strSubstring, j10, i11);
                    try {
                        randomAccessFile.close();
                        return c5050a2;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return c5050a2;
                    }
                } catch (Exception e12) {
                    exc = e12;
                    exc.printStackTrace();
                    EnumC7268i enumC7268i = EnumC7268i.APM;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("BNDeviceTools", "RandomAccessFile(App Stat) reader fail, error: " + exc);
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
                randomAccessFile3 = randomAccessFile2;
                if (randomAccessFile3 != null) {
                    throw th2;
                }
                try {
                    randomAccessFile3.close();
                    throw th2;
                } catch (Exception e14) {
                    e14.printStackTrace();
                    throw th2;
                }
            }
        } catch (Exception e15) {
            exc = e15;
            randomAccessFile = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (randomAccessFile3 != null) {
                throw th2;
            }
            randomAccessFile3.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m19169b() {
        return Process.myPid();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static long m19170c() throws Throwable {
        RandomAccessFile randomAccessFile;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f21265a == null) {
            f21265a = m19171d();
        }
        RandomAccessFile randomAccessFile2 = null;
        line = null;
        String line = null;
        try {
            randomAccessFile = new RandomAccessFile(f21265a, "r");
            try {
                try {
                    line = randomAccessFile.readLine();
                    String[] strArrSplit = line.split("\\s+");
                    long j10 = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16]);
                    EnumC7268i enumC7268i = EnumC7268i.APM;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("BNDeviceTools", "getAppJiffies() cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                    try {
                        randomAccessFile.close();
                        return j10;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        return j10;
                    }
                } catch (Exception e11) {
                    e = e11;
                    e.printStackTrace();
                    EnumC7268i enumC7268i2 = EnumC7268i.APM;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e("BNDeviceTools", "RandomAccessFile(App Stat) reader fail, error: " + line);
                    }
                    if (randomAccessFile == null) {
                        return -1L;
                    }
                    try {
                        randomAccessFile.close();
                        return -1L;
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        return -1L;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m19171d() {
        return "/proc/" + m19169b() + "/stat";
    }

    /* JADX INFO: renamed from: a */
    public static List<C5050a> m19168a() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File("/proc/" + m19169b() + "/task").listFiles();
        for (int i10 = 0; fileArrListFiles != null && i10 < fileArrListFiles.length; i10++) {
            C5050a c5050aM19167a = m19167a(fileArrListFiles[i10].getAbsolutePath() + "/stat");
            if (c5050aM19167a != null) {
                arrayList.add(c5050aM19167a);
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.APM;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNDeviceTools", "getAllThreadJiffies() cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        return arrayList;
    }
}
