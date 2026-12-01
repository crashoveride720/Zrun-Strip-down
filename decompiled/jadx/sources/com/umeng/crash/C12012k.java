package com.umeng.crash;

import android.content.Context;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.umeng.crash.k */
/* JADX INFO: loaded from: classes5.dex */
final class C12012k {

    /* JADX INFO: renamed from: a */
    private static final byte[] f68627a = "\n--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes();

    /* JADX INFO: renamed from: a */
    public static void m65971a(String str) {
        long j10;
        long length;
        BufferedReader bufferedReader;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                return;
            }
            long length2 = file.length();
            long length3 = 0;
            Closeable closeable = null;
            if (length2 > PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED) {
                File file2 = new File(file.getParent(), "tmp_" + file.getName());
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file2, false));
                    try {
                        bufferedReader = new BufferedReader(new FileReader(file));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                length3 += (long) (line.length() + 1);
                                if (length3 >= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED) {
                                    break;
                                }
                                bufferedWriter.write(line);
                                bufferedWriter.write(10);
                            } catch (Throwable th2) {
                                th = th2;
                                closeable = bufferedWriter;
                                m65968a(closeable);
                                m65968a(bufferedReader);
                                throw th;
                            }
                        }
                        bufferedWriter.flush();
                        m65968a(bufferedWriter);
                        m65968a(bufferedReader);
                        length = file2.length();
                        j10 = length2 - length;
                        file.delete();
                        file2.renameTo(file);
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                }
            } else {
                j10 = 0;
                length = length2;
            }
            String str2 = String.format(Locale.US, "Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\nlog end: %s", Long.valueOf(length2), Long.valueOf(length), Long.valueOf(PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED), Long.valueOf(j10), new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())));
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                try {
                    fileOutputStream.write(f68627a);
                    m65970a(fileOutputStream, str2);
                    m65968a((Closeable) fileOutputStream);
                } catch (Throwable th5) {
                    th = th5;
                    closeable = fileOutputStream;
                    m65968a(closeable);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            UCrash.m65937a().mo65952a("UCrash.Tombstone", "writeEnd failed", th7);
        }
    }

    /* JADX INFO: renamed from: b */
    public static File[] m65975b() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add("_exception.log.gz");
        return m65973a(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static void m65976c() {
        File[] fileArrListFiles;
        String str = C12004c.m65944a().f68577c;
        if (str == null || (fileArrListFiles = new File(str).listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.lastModified() < System.currentTimeMillis() - 604800000) {
                file.delete();
                UCrash.m65937a().mo65953b("UCrash.Tombstone", "delete old file over one week:" + file.getName());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m65978d(String str) {
        return str != null && str.endsWith("_anr.log.gz");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m65979e(String str) {
        return str != null && str.endsWith("_exception.log.gz");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m65974b(String str) {
        return str != null && str.endsWith("_java.log.gz");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m65977c(String str) {
        return str != null && str.endsWith("_jni.log.gz");
    }

    /* JADX INFO: renamed from: a */
    public static File[] m65972a() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add("_jni.log.gz");
        arrayList.add("_anr.log");
        arrayList.add("_anr.log.gz");
        arrayList.add("_java.log.gz");
        return m65973a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private static File[] m65973a(final List<String> list) {
        String str = C12004c.m65944a().f68577c;
        if (str == null) {
            return new File[0];
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.umeng.crash.k.1
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str2) {
                    if (!str2.startsWith(C12004c.m65944a().f68576b)) {
                        return false;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (str2.endsWith((String) it.next())) {
                            return true;
                        }
                    }
                    return false;
                }
            });
            if (fileArrListFiles == null) {
                return new File[0];
            }
            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.umeng.crash.k.2
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file2, File file3) {
                    return Long.signum(file2.lastModified() - file3.lastModified());
                }
            });
            return fileArrListFiles;
        }
        return new File[0];
    }

    /* JADX INFO: renamed from: a */
    public static void m65969a(OutputStream outputStream) throws IOException {
        outputStream.write(f68627a);
    }

    /* JADX INFO: renamed from: a */
    public static void m65970a(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes("UTF-8"));
    }

    /* JADX INFO: renamed from: a */
    public static void m65968a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static File m65966a(Context context) {
        File file = new File(context.getFilesDir().getParent(), "crashsdk/ucrash");
        if (file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static String m65967a(long j10, String str) {
        C12004c c12004cM65944a = C12004c.m65944a();
        return String.format(Locale.US, "%s_%s_%s_%s_%d_%d_%d%s", c12004cM65944a.f68576b, c12004cM65944a.f68580f.replace(SystemInfoUtil.COLON, JNISearchConst.LAYER_ID_DIVIDER), c12004cM65944a.f68581g, Build.MODEL.replaceAll(" ", ""), Integer.valueOf(Build.VERSION.SDK_INT), Long.valueOf(c12004cM65944a.f68585k), Long.valueOf(j10), str);
    }
}
