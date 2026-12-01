package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.zip.Deflater;

/* JADX INFO: renamed from: com.umeng.commonsdk.stateless.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11956d {

    /* JADX INFO: renamed from: a */
    public static int f68219a;

    /* JADX INFO: renamed from: b */
    private static Object f68220b = new Object();

    /* JADX INFO: renamed from: a */
    public static void m65525a(Context context, String str, int i10) {
        try {
            if (str == null) {
                ULog.m65606i("AmapLBS", "[lbs-build] fileDir not exist, thread is " + Thread.currentThread());
                return;
            }
            File file = new File(str);
            if (!file.isDirectory()) {
                ULog.m65606i("AmapLBS", "[lbs-build] fileDir not exist, thread is " + Thread.currentThread());
                return;
            }
            synchronized (f68220b) {
                try {
                    File[] fileArrListFiles = file.listFiles();
                    ULog.m65606i("AmapLBS", "[lbs-build] delete file begin " + fileArrListFiles.length + ", thread is " + Thread.currentThread());
                    if (fileArrListFiles.length >= i10) {
                        ULog.m65606i("AmapLBS", "[lbs-build] file size >= max");
                        ArrayList arrayList = new ArrayList();
                        for (File file2 : fileArrListFiles) {
                            if (file2 != null) {
                                arrayList.add(file2);
                            }
                        }
                        if (arrayList.size() >= i10) {
                            Collections.sort(arrayList, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.4
                                @Override // java.util.Comparator
                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                public int compare(File file3, File file4) {
                                    if (file3 == null || file4 == null || file3.lastModified() >= file4.lastModified()) {
                                        return (file3 == null || file4 == null || file3.lastModified() != file4.lastModified()) ? 1 : 0;
                                    }
                                    return -1;
                                }
                            });
                            if (ULog.DEBUG) {
                                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                                    ULog.m65606i("AmapLBS", "[lbs-build] overrun native file is " + ((File) arrayList.get(i11)).getPath());
                                }
                            }
                            for (int i12 = 0; i12 <= arrayList.size() - i10; i12++) {
                                if (arrayList.get(i12) != null) {
                                    ULog.m65606i("AmapLBS", "[lbs-build] overrun remove file is " + ((File) arrayList.get(i12)).getPath());
                                    try {
                                        ((File) arrayList.get(i12)).delete();
                                        arrayList.remove(i12);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                        }
                    } else {
                        ULog.m65606i("AmapLBS", "[lbs-build] file size < max");
                    }
                    ULog.m65606i("AmapLBS", "[lbs-build] delete file end " + fileArrListFiles.length + ", thread is " + Thread.currentThread());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(context, th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d2 A[EXC_TOP_SPLITTER, PHI: r2
      0x00d2: PHI (r2v2 java.io.FileOutputStream) = (r2v1 java.io.FileOutputStream), (r2v3 java.io.FileOutputStream) binds: [B:38:0x00f9, B:32:0x00d0] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static boolean m65534b(Context context, String str, String str2, byte[] bArr) {
        if (context == null) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    synchronized (f68220b) {
                        try {
                            ULog.m65606i("walle", "[stateless] begin write envelope, thread is " + Thread.currentThread());
                            File file = new File(context.getFilesDir() + WatchConstant.FAT_FS_ROOT + C11953a.f68197e);
                            if (!file.isDirectory()) {
                                file.mkdir();
                            }
                            File file2 = new File(file.getPath() + WatchConstant.FAT_FS_ROOT + str);
                            if (!file2.isDirectory()) {
                                file2.mkdir();
                            }
                            File file3 = new File(file2.getPath() + WatchConstant.FAT_FS_ROOT + str2);
                            if (!file3.exists()) {
                                file3.createNewFile();
                            }
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                            try {
                                fileOutputStream2.write(bArr);
                                fileOutputStream2.close();
                                return true;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (Throwable th4) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th4;
                }
            } catch (Throwable th5) {
                ULog.m65606i("walle", "[stateless] write envelope, e is " + th5.getMessage());
                UMCrashManager.reportCrash(context, th5);
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                return false;
            }
        } catch (IOException e10) {
            ULog.m65606i("walle", "[stateless] write envelope, e is " + e10.getMessage());
            UMCrashManager.reportCrash(context, e10);
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static File[] m65536c(Context context) {
        if (context == null) {
            return null;
        }
        try {
            synchronized (f68220b) {
                try {
                    String str = context.getApplicationContext().getFilesDir() + File.separator + C11953a.f68198f;
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    File file = new File(str);
                    synchronized (f68220b) {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.3
                                @Override // java.util.Comparator
                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                public int compare(File file2, File file3) {
                                    long jLastModified = file2.lastModified() - file3.lastModified();
                                    if (jLastModified > 0) {
                                        return 1;
                                    }
                                    return jLastModified == 0 ? 0 : -1;
                                }
                            });
                            return fileArrListFiles;
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(context, th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m65537d(String str) {
        int iLastIndexOf;
        int iLastIndexOf2;
        return (!TextUtils.isEmpty(str) && str.indexOf("envelope") < 0 && (iLastIndexOf = str.lastIndexOf(JNISearchConst.LAYER_ID_DIVIDER)) >= 0 && (iLastIndexOf2 = str.lastIndexOf(".")) >= 0) ? str.substring(iLastIndexOf + 1, iLastIndexOf2) : "";
    }

    /* JADX INFO: renamed from: c */
    public static String m65535c(String str) {
        try {
            return new String(Base64.decode(str, 0));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static File m65531b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            synchronized (f68220b) {
                try {
                    String str = context.getApplicationContext().getFilesDir() + File.separator + C11953a.f68198f;
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    File file = new File(str);
                    synchronized (f68220b) {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.2
                                @Override // java.util.Comparator
                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                public int compare(File file2, File file3) {
                                    long jLastModified = file2.lastModified() - file3.lastModified();
                                    if (jLastModified > 0) {
                                        return 1;
                                    }
                                    return jLastModified == 0 ? 0 : -1;
                                }
                            });
                            return fileArrListFiles[0];
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(context, th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m65533b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b10 : bArr) {
            stringBuffer.append(String.format("%02X", Byte.valueOf(b10)));
        }
        return stringBuffer.toString().toLowerCase(Locale.US);
    }

    /* JADX INFO: renamed from: b */
    public static String m65532b(String str) {
        try {
            return Base64.encodeToString(str.getBytes(), 0);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65528a(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            for (String str : file.list()) {
                if (!m65528a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0067 A[EXC_TOP_SPLITTER, PHI: r1
      0x0067: PHI (r1v2 java.io.FileOutputStream) = (r1v1 java.io.FileOutputStream), (r1v3 java.io.FileOutputStream) binds: [B:26:0x0065, B:32:0x0070] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static int m65522a(Context context, String str, String str2, byte[] bArr) {
        if (context == null) {
            return 101;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    synchronized (f68220b) {
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(context.getFilesDir());
                            String str3 = File.separator;
                            sb2.append(str3);
                            sb2.append(str);
                            File file = new File(sb2.toString());
                            if (!file.isDirectory()) {
                                file.mkdir();
                            }
                            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file.getPath() + str3 + str2));
                            try {
                                fileOutputStream2.write(bArr);
                                fileOutputStream2.close();
                                return 0;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (IOException e10) {
                    UMCrashManager.reportCrash(context, e10);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return 101;
                }
            } catch (Throwable th4) {
                UMCrashManager.reportCrash(context, th4);
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                return 101;
            }
        } catch (Throwable th5) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
            }
            throw th5;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m65529a(String str) throws IOException {
        Throwable th2;
        IOException iOException;
        byte[] bArr;
        synchronized (f68220b) {
            FileChannel fileChannel = null;
            try {
                try {
                    try {
                        FileChannel channel = new RandomAccessFile(str, "r").getChannel();
                        try {
                            MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size()).load();
                            bArr = new byte[(int) channel.size()];
                            if (mappedByteBufferLoad.remaining() > 0) {
                                mappedByteBufferLoad.get(bArr, 0, mappedByteBufferLoad.remaining());
                            }
                            try {
                                channel.close();
                            } catch (Throwable unused) {
                            }
                        } catch (IOException e10) {
                            iOException = e10;
                            fileChannel = channel;
                            ULog.m65606i("walle", "[stateless] write envelope, e is " + iOException.getMessage());
                            throw iOException;
                        } catch (Throwable th3) {
                            th2 = th3;
                            fileChannel = channel;
                            if (fileChannel != null) {
                                try {
                                    fileChannel.close();
                                    throw th2;
                                } catch (Throwable unused2) {
                                    throw th2;
                                }
                            }
                            throw th2;
                        }
                    } catch (IOException e11) {
                        iOException = e11;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static File m65523a(Context context) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        File file = null;
        try {
            synchronized (f68220b) {
                try {
                    ULog.m65606i("walle", "get last envelope begin, thread is " + Thread.currentThread());
                    if (context != null && context.getApplicationContext() != null) {
                        String str = context.getApplicationContext().getFilesDir() + File.separator + C11953a.f68197e;
                        if (!TextUtils.isEmpty(str)) {
                            File file2 = new File(str);
                            if (file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length > 0) {
                                for (File file3 : fileArrListFiles) {
                                    if (file3 != null && file3.isDirectory() && (fileArrListFiles2 = file3.listFiles()) != null && fileArrListFiles2.length > 0) {
                                        Arrays.sort(fileArrListFiles2, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.1
                                            @Override // java.util.Comparator
                                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                            public int compare(File file4, File file5) {
                                                long jLastModified = file4.lastModified() - file5.lastModified();
                                                if (jLastModified > 0) {
                                                    return 1;
                                                }
                                                return jLastModified == 0 ? 0 : -1;
                                            }
                                        });
                                        File file4 = fileArrListFiles2[0];
                                        if (file4 != null && (file == null || file.lastModified() > file4.lastModified())) {
                                            file = file4;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ULog.m65606i("walle", "get last envelope end, thread is " + Thread.currentThread());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return file;
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(context, th3);
            return file;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m65524a(Context context, boolean z10) {
        if (context == null) {
            return null;
        }
        try {
            if (z10) {
                return context.getApplicationContext().getFilesDir() + File.separator + C11953a.f68197e;
            }
            return context.getApplicationContext().getFilesDir() + File.separator + C11953a.f68198f;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65527a(long j10, long j11) {
        return j10 > j11;
    }

    /* JADX INFO: renamed from: a */
    public static void m65526a(Context context, String str, final String str2, int i10) {
        if (str == null) {
            return;
        }
        try {
            File file = new File(str);
            if (file.isDirectory()) {
                synchronized (f68220b) {
                    try {
                        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.umeng.commonsdk.stateless.d.5
                            @Override // java.io.FilenameFilter
                            public boolean accept(File file2, String str3) {
                                return str3.startsWith(str2);
                            }
                        });
                        if (fileArrListFiles != null && fileArrListFiles.length >= i10) {
                            ULog.m65606i("AmapLBS", "[lbs-build] file size >= max");
                            ArrayList arrayList = new ArrayList();
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null) {
                                    arrayList.add(file2);
                                }
                            }
                            if (arrayList.size() >= i10) {
                                Collections.sort(arrayList, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.6
                                    @Override // java.util.Comparator
                                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                    public int compare(File file3, File file4) {
                                        if (file3 == null || file4 == null || file3.lastModified() >= file4.lastModified()) {
                                            return (file3 == null || file4 == null || file3.lastModified() != file4.lastModified()) ? 1 : 0;
                                        }
                                        return -1;
                                    }
                                });
                                if (ULog.DEBUG) {
                                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                                        ULog.m65606i("AmapLBS", "[lbs-build] overrun native file is " + ((File) arrayList.get(i11)).getPath());
                                    }
                                }
                                for (int i12 = 0; i12 <= arrayList.size() - i10; i12++) {
                                    if (arrayList.get(i12) != null) {
                                        ULog.m65606i("AmapLBS", "[lbs-build] overrun remove file is " + ((File) arrayList.get(i12)).getPath());
                                        try {
                                            ((File) arrayList.get(i12)).delete();
                                            arrayList.remove(i12);
                                        } catch (Exception unused) {
                                        }
                                    }
                                }
                            }
                        } else {
                            ULog.m65606i("AmapLBS", "[lbs-build] file size < max");
                        }
                        ULog.m65606i("AmapLBS", "[lbs-build] delete file end " + fileArrListFiles.length + ", thread is " + Thread.currentThread());
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(context, th3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m65530a(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        f68219a = 0;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            while (!deflater.finished()) {
                try {
                    int iDeflate = deflater.deflate(bArr2);
                    f68219a += iDeflate;
                    byteArrayOutputStream2.write(bArr2, 0, iDeflate);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th;
                }
            }
            deflater.end();
            byteArrayOutputStream2.close();
            return byteArrayOutputStream2.toByteArray();
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
