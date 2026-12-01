package com.gowtham.library.utils;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class FileCacheHandler {
    public static void CopyStream(InputStream inputStream, OutputStream outputStream) {
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStream.read(bArr, 0, 1024);
                if (i10 == -1) {
                    return;
                }
                outputStream.write(bArr, 0, i10);
                outputStream.flush();
            }
        } catch (Exception e10) {
            LogMessage.m61697e(Log.getStackTraceString(e10));
        }
    }

    public static String putFileInCache(Context context, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(context.getCacheDir(), "temp_video_file");
                if (file.exists()) {
                    file.delete();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    CopyStream(inputStream, fileOutputStream2);
                    String absolutePath = file.getAbsolutePath();
                    try {
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        return absolutePath;
                    } catch (Exception e10) {
                        LogMessage.m61697e(Log.getStackTraceString(e10));
                        return absolutePath;
                    }
                } catch (Exception e11) {
                    fileOutputStream = fileOutputStream2;
                    e = e11;
                    LogMessage.m61697e(Log.getStackTraceString(e));
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception e12) {
                        LogMessage.m61697e(Log.getStackTraceString(e12));
                    }
                    return "";
                } catch (Throwable th2) {
                    fileOutputStream = fileOutputStream2;
                    th = th2;
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception e13) {
                        LogMessage.m61697e(Log.getStackTraceString(e13));
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e14) {
            e = e14;
        }
    }
}
