package com.iflytek.sparkchain.utils;

import android.content.Context;
import android.os.Environment;
import android.os.MemoryFile;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.iflytek.sparkchain.media.record.C10798c;
import com.iflytek.sparkchain.utils.log.LogUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes4.dex */
public class FileUtil {
    private static final String CHILD_FOLDER_NAME = "res";
    private static final String FOLDER_NAME = "msc";
    private static final String FORMAT_PCM = "pcm";
    private static final String FORMAT_WAV = "wav";
    public static final String RES_SUFFIX = ".jet";
    private static String userPath = "";

    public static boolean checkFileMD5(String str, String str2) {
        if (str.equals(Encrypter.getFileMd5(new File(str2)))) {
            return true;
        }
        deleteFile(str2);
        return false;
    }

    public static String codeString(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            int i10 = (bufferedInputStream.read() << 8) + bufferedInputStream.read();
            if (i10 == 4094) {
                return "Unicode";
            }
            if (i10 != 61371) {
                return i10 != 65279 ? "GBK" : "YTF-16BE";
            }
            return "UTF-8";
        } catch (FileNotFoundException | IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void copyAssetsFile(Context context, String str, String str2) throws Throwable {
        Throwable th2;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                makeDir(str2);
                FileOutputStream fileOutputStream2 = new FileOutputStream(str2, false);
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i10 = inputStreamOpen.read(bArr);
                        if (i10 <= 0) {
                            inputStreamOpen.close();
                            fileOutputStream2.close();
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, i10);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    fileOutputStream = fileOutputStream2;
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    if (fileOutputStream == null) {
                        throw th2;
                    }
                    fileOutputStream.close();
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
            inputStreamOpen = null;
        }
    }

    public static void deleteFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean formatPcm(String str, String str2, int i10) {
        if (TextUtils.isEmpty(str) || FORMAT_PCM.equals(str)) {
            return true;
        }
        if (FORMAT_WAV.equals(str)) {
            return pcm2Wav(str2, i10);
        }
        LogUtil.m61789e("format not supported");
        return false;
    }

    public static String getResFilePath(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = System.currentTimeMillis() + "";
        }
        String absolutePath = ("mounted".equals(Environment.getExternalStorageState()) ? Environment.getExternalStorageDirectory() : context.getFilesDir()).getAbsolutePath();
        if (!absolutePath.endsWith(WatchConstant.FAT_FS_ROOT)) {
            absolutePath = absolutePath.concat(WatchConstant.FAT_FS_ROOT);
        }
        String strConcat = absolutePath.concat("msc/").concat("res/");
        File file = new File(strConcat);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str2 = strConcat + str;
        return !str2.endsWith(RES_SUFFIX) ? str2.concat(RES_SUFFIX) : str2;
    }

    public static String getUserPath(Context context) {
        if (!TextUtils.isEmpty(userPath)) {
            return userPath;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (!absolutePath.endsWith(WatchConstant.FAT_FS_ROOT)) {
            absolutePath = absolutePath.concat(WatchConstant.FAT_FS_ROOT);
        }
        String strConcat = absolutePath.concat("msclib/");
        File file = new File(strConcat);
        if (!file.exists()) {
            file.mkdirs();
        }
        userPath = strConcat;
        return strConcat;
    }

    public static void makeDir(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!str.endsWith(WatchConstant.FAT_FS_ROOT)) {
            file = file.getParentFile();
        }
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static boolean pcm2Wav(String str, int i10) {
        try {
            C10798c c10798c = new C10798c(new File(str), i10);
            c10798c.m61771c();
            c10798c.m61766a();
            return true;
        } catch (IOException e10) {
            LogUtil.m61789e(e10);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static byte[] readFile(String str) throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        byte[] bArr;
        IOException e10;
        FileInputStream fileInputStream2 = null;
        byte[] bArr2 = null;
        fileInputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    return null;
                }
                fileInputStream = new FileInputStream(file);
                try {
                    bArr2 = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr2);
                    try {
                        fileInputStream.close();
                        return bArr2;
                    } catch (IOException e11) {
                        e10 = e11;
                        LogUtil.m61789e(e10);
                        return bArr2;
                    }
                } catch (Exception e12) {
                    e = e12;
                    byte[] bArr3 = bArr2;
                    fileInputStream2 = fileInputStream;
                    bArr = bArr3;
                    LogUtil.m61789e(e);
                    if (fileInputStream2 != null) {
                        return bArr;
                    }
                    try {
                        fileInputStream2.close();
                        return bArr;
                    } catch (IOException e13) {
                        bArr2 = bArr;
                        e10 = e13;
                        LogUtil.m61789e(e10);
                        return bArr2;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e14) {
                            LogUtil.m61789e(e14);
                        }
                    }
                    throw th2;
                }
            } catch (Exception e15) {
                e = e15;
                bArr = null;
            }
        } catch (Throwable th4) {
            FileInputStream fileInputStream3 = fileInputStream2;
            th2 = th4;
            fileInputStream = fileInputStream3;
        }
        LogUtil.m61789e(e);
        if (fileInputStream2 != null) {
            return bArr;
        }
        fileInputStream2.close();
        return bArr;
    }

    public static byte[] readFileFromAssets(Context context, String str) throws Throwable {
        byte[] bArr;
        IOException e10;
        InputStream inputStream = null;
        byte[] bArr2 = null;
        inputStream = null;
        try {
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                try {
                    bArr2 = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr2);
                    try {
                        inputStreamOpen.close();
                        return bArr2;
                    } catch (IOException e11) {
                        e10 = e11;
                        LogUtil.m61789e(e10);
                        return bArr2;
                    }
                } catch (Exception e12) {
                    e = e12;
                    byte[] bArr3 = bArr2;
                    inputStream = inputStreamOpen;
                    bArr = bArr3;
                    LogUtil.m61789e(e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e13) {
                            bArr2 = bArr;
                            e10 = e13;
                            LogUtil.m61789e(e10);
                            return bArr2;
                        }
                    }
                    return bArr;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e14) {
                            LogUtil.m61789e(e14);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e15) {
            e = e15;
            bArr = null;
        }
    }

    public static boolean saveFile(MemoryFile memoryFile, long j10, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (memoryFile == null || TextUtils.isEmpty(str)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    deleteFile(str);
                    makeDir(str);
                    fileOutputStream = new FileOutputStream(str);
                    try {
                        byte[] bArr = new byte[65536];
                        int i10 = 0;
                        while (true) {
                            long j11 = i10;
                            if (j11 >= j10) {
                                fileOutputStream.close();
                                return true;
                            }
                            long j12 = j10 - j11;
                            if (j12 > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                                j12 = 65536;
                            }
                            int i11 = (int) j12;
                            memoryFile.readBytes(bArr, i10, 0, i11);
                            fileOutputStream.write(bArr, 0, i11);
                            i10 += i11;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        fileOutputStream2 = fileOutputStream;
                        LogUtil.m61789e(e);
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Exception unused2) {
        }
    }

    public static boolean saveFile(ConcurrentLinkedQueue<byte[]> concurrentLinkedQueue, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                makeDir(str);
                fileOutputStream = new FileOutputStream(str);
                try {
                    Iterator<byte[]> it = concurrentLinkedQueue.iterator();
                    while (it.hasNext()) {
                        fileOutputStream.write(it.next());
                    }
                    fileOutputStream.close();
                    return true;
                } catch (Exception e10) {
                    e = e10;
                    fileOutputStream2 = fileOutputStream;
                    LogUtil.m61789e(e);
                    if (fileOutputStream2 == null) {
                        return false;
                    }
                    try {
                        fileOutputStream2.close();
                        return false;
                    } catch (Exception e11) {
                        LogUtil.m61789e(e11);
                        return false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e12) {
                            LogUtil.m61789e(e12);
                        }
                    }
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = fileOutputStream2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003b A[Catch: Exception -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x003e, blocks: (B:23:0x0030, B:29:0x003b), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static boolean saveFile(byte[] bArr, String str, boolean z10, int i10) throws Throwable {
        Throwable th2;
        RandomAccessFile randomAccessFile;
        Exception e10;
        RandomAccessFile randomAccessFile2 = null;
        try {
            if (!z10) {
                try {
                    try {
                        deleteFile(str);
                    } catch (Exception e11) {
                        e10 = e11;
                        LogUtil.m61789e(e10);
                        bArr = 0;
                        bArr = 0;
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                        }
                        return bArr;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th2;
                }
            }
            makeDir(str);
            randomAccessFile = new RandomAccessFile(str, "rw");
            try {
                if (z10) {
                    randomAccessFile.seek(i10 < 0 ? randomAccessFile.length() : i10);
                } else {
                    randomAccessFile.setLength(0L);
                }
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                return true;
            } catch (Exception e12) {
                e10 = e12;
                randomAccessFile2 = randomAccessFile;
                LogUtil.m61789e(e10);
                bArr = 0;
                bArr = 0;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                return bArr;
            } catch (Throwable th4) {
                th2 = th4;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th2;
            }
        } catch (Exception unused2) {
        }
    }
}
