package com.baidu.navisdk.util.common;

import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.v */
/* JADX INFO: loaded from: classes3.dex */
public class C7294v {
    /* JADX INFO: renamed from: a */
    public static boolean m38313a(String str, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("moveFileToOtherDirectory: " + str + "->" + str2);
        }
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return false;
        }
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                File file2 = new File(str2 + WatchConstant.FAT_FS_ROOT + file.getName());
                if (!file2.exists()) {
                    file2.mkdir();
                }
                m38313a(file.getAbsolutePath(), file2.getAbsolutePath());
            } else {
                file.renameTo(new File(str2 + WatchConstant.FAT_FS_ROOT + file.getName()));
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static void m38314b(String str, String str2) {
        FileWriter fileWriter;
        Exception e10;
        File file = new File(str);
        FileWriter fileWriter2 = null;
        try {
            try {
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                if (!file.exists()) {
                    file.createNewFile();
                }
                fileWriter = new FileWriter(file);
                try {
                    try {
                        fileWriter.write(str2);
                        fileWriter.flush();
                        fileWriter.close();
                        fileWriter.close();
                    } catch (Exception e11) {
                        e10 = e11;
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("Common", "" + e10.getCause());
                            e10.printStackTrace();
                        }
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter2 = fileWriter;
                    if (fileWriter2 != null) {
                        throw th;
                    }
                    try {
                        fileWriter2.close();
                        throw th;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        throw th;
                    }
                }
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        } catch (Exception e14) {
            fileWriter = null;
            e10 = e14;
        } catch (Throwable th3) {
            th = th3;
            if (fileWriter2 != null) {
                throw th;
            }
            fileWriter2.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m38316c(String str) {
        return new File(str).exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX INFO: renamed from: d */
    public static String m38317d(String str) throws Throwable {
        StringBuffer stringBuffer = new StringBuffer();
        File file = new File(str);
        char[] cArr = new char[1024];
        ?? r10 = 0;
        r10 = 0;
        r10 = 0;
        try {
            try {
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file));
                    while (true) {
                        try {
                            int i10 = inputStreamReader.read(cArr);
                            r10 = -1;
                            if (i10 == -1) {
                                break;
                            }
                            stringBuffer.append(cArr, 0, i10);
                        } catch (Exception e10) {
                            e = e10;
                            r10 = inputStreamReader;
                            LogUtil.m37974e("Common", e.toString());
                            if (r10 != 0) {
                                r10.close();
                                r10 = r10;
                            }
                            return stringBuffer.toString();
                        } catch (Throwable th2) {
                            th = th2;
                            r10 = inputStreamReader;
                            if (r10 != 0) {
                                try {
                                    r10.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    inputStreamReader.close();
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38315b(String str) throws IOException {
        return m38311a(new File(str));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38311a(File file) throws IOException {
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                if (file.listFiles().length == 0) {
                    return file.delete();
                }
                File[] fileArrListFiles = file.listFiles();
                int length = file.listFiles().length;
                boolean z10 = true;
                for (int i10 = 0; i10 < length; i10++) {
                    if (fileArrListFiles[i10].isDirectory()) {
                        z10 = z10 && m38311a(fileArrListFiles[i10]);
                    }
                    z10 = z10 && fileArrListFiles[i10].delete();
                }
                return file.delete();
            }
            if (file.isFile()) {
                return file.delete();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38312a(String str) throws IOException {
        File file = new File(str);
        if (file.exists()) {
            if (file.isDirectory()) {
                if (file.listFiles().length == 0) {
                    return file.delete();
                }
                File[] fileArrListFiles = file.listFiles();
                int length = file.listFiles().length;
                boolean z10 = true;
                for (int i10 = 0; i10 < length; i10++) {
                    if (fileArrListFiles[i10].isDirectory()) {
                        z10 = z10 && m38312a(fileArrListFiles[i10].getAbsolutePath());
                    }
                    z10 = z10 && fileArrListFiles[i10].delete();
                }
                return z10;
            }
            if (file.isFile()) {
                return file.delete();
            }
        }
        return false;
    }
}
