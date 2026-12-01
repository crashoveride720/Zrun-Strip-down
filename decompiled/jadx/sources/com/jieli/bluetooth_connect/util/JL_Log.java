package com.jieli.bluetooth_connect.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class JL_Log {
    private static final String DIR_LOG = "logcat";
    public static final int LEVEL_DEBUG = 3;
    public static final int LEVEL_ERROR = 6;
    public static final int LEVEL_INFO = 4;
    public static final int LEVEL_VERBOSE = 2;
    public static final int LEVEL_WARN = 5;
    private static String TAG_PREFIX = "bt";
    private static String logFilePath;
    private static ILogOutput logOutput;

    @SuppressLint({"StaticFieldLeak"})
    private static SaveLogFileThread mSaveLogFileThread;

    @SuppressLint({"ConstantLocale"})
    private static final SimpleDateFormat yyyyMMdd_HHmmssSSS = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.ENGLISH);
    private static boolean isLog = true;
    private static boolean isSaveLogFile = false;
    public static int LOG_FILE_SIZE_LIMIT = 62914560;
    public static int LOG_FILE_LEVEL = 3;

    public interface ILogOutput {
        void output(String str);
    }

    public static class SaveLogFileThread extends Thread {
        private long fileSize;
        private volatile boolean isLocked;
        private volatile boolean isSaving;
        private final Context mContext;
        private FileOutputStream mLogFileOutputStream;
        private final LinkedBlockingQueue<byte[]> mQueue;

        public SaveLogFileThread(Context context) {
            super("SaveLogFileThread");
            this.mQueue = new LinkedBlockingQueue<>();
            this.mContext = context;
        }

        private void closeLogFile() {
            FileOutputStream fileOutputStream = this.mLogFileOutputStream;
            if (fileOutputStream == null) {
                return;
            }
            try {
                fileOutputStream.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            } finally {
                this.mLogFileOutputStream = null;
            }
        }

        private boolean createFile(Context context) {
            if (context == null) {
                return false;
            }
            if (TextUtils.isEmpty(JL_Log.logFilePath)) {
                String unused = JL_Log.logFilePath = JL_Log.getSaveLogPath(context);
            }
            try {
                this.mLogFileOutputStream = new FileOutputStream(JL_Log.logFilePath + "/bluetooth_log_app_" + JL_Log.currentTimeString() + ".txt", true);
                this.fileSize = 0L;
                return true;
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        private void lock() {
            if (this.isLocked) {
                return;
            }
            synchronized (this.mQueue) {
                try {
                    this.isLocked = true;
                    this.mQueue.wait();
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
                this.isLocked = false;
            }
        }

        private void unLock() {
            if (this.isLocked) {
                synchronized (this.mQueue) {
                    try {
                        this.mQueue.notifyAll();
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        this.isLocked = false;
                        JL_Log.m61894w("SaveLogFileThread", "unlock", "occurred exception : " + e10.getMessage());
                    }
                }
            }
        }

        private boolean writeLogData(byte[] bArr) {
            FileOutputStream fileOutputStream;
            if (bArr != null && (fileOutputStream = this.mLogFileOutputStream) != null) {
                try {
                    fileOutputStream.write(bArr);
                    this.fileSize += (long) bArr.length;
                    return true;
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            return false;
        }

        public void addLog(byte[] bArr) {
            if (!this.isSaving || bArr == null || bArr.length == 0) {
                return;
            }
            try {
                this.mQueue.put(bArr);
                unLock();
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }

        public synchronized void closeSaveFile() {
            this.isSaving = false;
            unLock();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.fileSize = 0L;
            this.isSaving = createFile(this.mContext);
            synchronized (this.mQueue) {
                while (this.isSaving) {
                    try {
                        if (this.mQueue.isEmpty()) {
                            lock();
                        } else if (writeLogData(this.mQueue.poll()) && this.fileSize >= JL_Log.LOG_FILE_SIZE_LIMIT) {
                            closeLogFile();
                            this.isSaving = createFile(this.mContext);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.isSaving = false;
            this.isLocked = false;
            this.fileSize = 0L;
            this.mQueue.clear();
            closeLogFile();
        }
    }

    public static void addLogOutput(String str) {
        SaveLogFileThread saveLogFileThread;
        if (!isSaveLogFile || (saveLogFileThread = mSaveLogFileThread) == null || str == null) {
            return;
        }
        saveLogFileThread.addLog(str.getBytes());
    }

    private static void closeLogFile() {
        SaveLogFileThread saveLogFileThread = mSaveLogFileThread;
        if (saveLogFileThread != null) {
            saveLogFileThread.closeSaveFile();
            mSaveLogFileThread = null;
        }
    }

    private static String createFilePath(Context context, String... strArr) {
        File externalFilesDir;
        if (context == null || strArr == null || strArr.length == 0 || (externalFilesDir = context.getExternalFilesDir(null)) == null || !externalFilesDir.exists()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(externalFilesDir.getPath());
        if (sb2.toString().endsWith(WatchConstant.FAT_FS_ROOT)) {
            sb2 = new StringBuilder(sb2.substring(0, sb2.lastIndexOf(WatchConstant.FAT_FS_ROOT)));
        }
        for (String str : strArr) {
            sb2.append(WatchConstant.FAT_FS_ROOT);
            sb2.append(str);
            File file = new File(sb2.toString());
            if ((!file.exists() || file.isFile()) && !file.mkdir()) {
                m61893w("JL_Log", "create dir failed. filePath = " + ((Object) sb2));
                break;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String currentTimeString() {
        return yyyyMMdd_HHmmssSSS.format(Calendar.getInstance().getTime());
    }

    /* JADX INFO: renamed from: d */
    public static void m61886d(String str, String str2, String str3) {
        m61885d(str, formatContent(str2, str3));
    }

    /* JADX INFO: renamed from: e */
    public static void m61888e(String str, String str2, String str3) {
        m61887e(str, formatContent(str2, str3));
    }

    private static String formatContent(String str, String str2) {
        return String.format(Locale.ENGLISH, "[%s]  %s", str, str2);
    }

    private static String formatLog(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(currentTimeString());
        sb2.append("   ");
        sb2.append(str);
        sb2.append("   ");
        if (str2 == null) {
            str2 = "null";
        }
        sb2.append(str2);
        sb2.append(" :  ");
        if (str3 == null) {
            str3 = "null";
        }
        sb2.append(str3);
        sb2.append("\n");
        return sb2.toString();
    }

    private static String formatTag(String str) {
        return TAG_PREFIX + SystemInfoUtil.COLON + str;
    }

    private static String getLogLevel(int i10) {
        if (i10 == 2) {
            return C11807bt.f67027aK;
        }
        if (i10 == 3) {
            return "d";
        }
        if (i10 == 4) {
            return C11807bt.f67025aI;
        }
        if (i10 != 5) {
            return i10 != 6 ? "" : "e";
        }
        return "w";
    }

    public static boolean getSaveLogFile() {
        return isSaveLogFile;
    }

    public static String getSaveLogPath(Context context) {
        return createFilePath(context, "logcat");
    }

    /* JADX INFO: renamed from: i */
    public static void m61890i(String str, String str2, String str3) {
        m61889i(str, formatContent(str2, str3));
    }

    public static boolean isLog() {
        return isLog;
    }

    private static void openLogFileStream(Context context) {
        SaveLogFileThread saveLogFileThread = mSaveLogFileThread;
        if (saveLogFileThread == null || !saveLogFileThread.isSaving) {
            SaveLogFileThread saveLogFileThread2 = new SaveLogFileThread(context);
            mSaveLogFileThread = saveLogFileThread2;
            saveLogFileThread2.start();
        }
    }

    private static void printLog(int i10, String str, String str2) {
        String tag = formatTag(str);
        if (isLog) {
            if (i10 == 2) {
                Log.v(tag, str2);
            } else if (i10 == 3) {
                Log.d(tag, str2);
            } else if (i10 == 4) {
                Log.i(tag, str2);
            } else if (i10 == 5) {
                Log.w(tag, str2);
            } else if (i10 == 6) {
                Log.e(tag, str2);
            }
        }
        saveLogInFile(i10, tag, str2);
    }

    private static void saveLogInFile(int i10, String str, String str2) {
        String log = formatLog(getLogLevel(i10), str, str2);
        ILogOutput iLogOutput = logOutput;
        if (iLogOutput != null) {
            iLogOutput.output(log);
        } else {
            if (!isSaveLogFile || i10 < LOG_FILE_LEVEL) {
                return;
            }
            addLogOutput(log);
        }
    }

    public static void setIsSaveLogFile(boolean z10, Context context) {
        isSaveLogFile = z10;
        if (z10) {
            openLogFileStream(context);
        } else {
            closeLogFile();
        }
    }

    public static void setLog(boolean z10) {
        isLog = z10;
    }

    public static void setLogOutput(ILogOutput iLogOutput) {
        logOutput = iLogOutput;
    }

    public static void setTagPrefix(String str) {
        TAG_PREFIX = str;
    }

    /* JADX INFO: renamed from: v */
    public static void m61892v(String str, String str2, String str3) {
        m61891v(str, formatContent(str2, str3));
    }

    /* JADX INFO: renamed from: w */
    public static void m61894w(String str, String str2, String str3) {
        m61893w(str, formatContent(str2, str3));
    }

    /* JADX INFO: renamed from: d */
    public static void m61885d(String str, String str2) {
        printLog(3, str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m61887e(String str, String str2) {
        printLog(6, str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m61889i(String str, String str2) {
        printLog(4, str, str2);
    }

    /* JADX INFO: renamed from: v */
    public static void m61891v(String str, String str2) {
        printLog(2, str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m61893w(String str, String str2) {
        printLog(5, str, str2);
    }
}
