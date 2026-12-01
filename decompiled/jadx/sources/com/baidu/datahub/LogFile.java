package com.baidu.datahub;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class LogFile {
    private static final char DEBUG = 'd';
    private static final char ERROR = 'e';
    private static final char INFO = 'i';
    private static String TAG = "LogFile";
    private static final char VERBOSE = 'v';
    private static final char WARN = 'w';
    private static SimpleDateFormat dataFormat2;
    private static SimpleDateFormat dateFormat;
    private static String logPath;

    static {
        Locale locale = Locale.CHINA;
        dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", locale);
        dataFormat2 = new SimpleDateFormat("yyyy-MM-dd", locale);
    }

    /* JADX INFO: renamed from: d */
    public static void m15584d(String str, String str2) throws Throwable {
        writeToFile(DEBUG, str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m15585e(String str, String str2) throws Throwable {
        writeToFile(ERROR, str, str2);
    }

    private static String getFilePath(Context context) {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return context.getFilesDir().getPath();
        }
        File externalFilesDir = context.getExternalFilesDir(null);
        return externalFilesDir == null ? "" : externalFilesDir.getPath();
    }

    /* JADX INFO: renamed from: i */
    public static void m15586i(String str, String str2) throws Throwable {
        writeToFile(INFO, str, str2);
    }

    public static void init(Context context) {
        String str = getFilePath(context) + "/Logs";
        logPath = str;
        Log.e(TAG, str);
    }

    /* JADX INFO: renamed from: v */
    public static void m15587v(String str, String str2) throws Throwable {
        writeToFile(VERBOSE, str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m15588w(String str, String str2) throws Throwable {
        writeToFile(WARN, str, str2);
    }

    private static void writeToFile(char c10, String str, String str2) throws Throwable {
        if (logPath == null) {
            Log.e(TAG, "logPath == null ，未初始化LogFile");
            return;
        }
        String str3 = logPath + "/log_" + dataFormat2.format(new Date()) + ".log";
        String str4 = dateFormat.format(new Date()) + " " + c10 + " " + str + " " + str2 + "\n";
        File file = new File(logPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str3, true)));
                    try {
                        bufferedWriter2.write(str4);
                        bufferedWriter2.close();
                    } catch (FileNotFoundException e10) {
                        e = e10;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                    } catch (IOException e11) {
                        e = e11;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (FileNotFoundException e13) {
                e = e13;
            } catch (IOException e14) {
                e = e14;
            }
        } catch (IOException e15) {
            e15.printStackTrace();
        }
    }
}
