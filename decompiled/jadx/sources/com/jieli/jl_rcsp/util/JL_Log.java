package com.jieli.jl_rcsp.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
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
    public static long FILE_SIZE_LIMIT = 314572800;
    public static final int LEVEL_DEBUG = 2;
    public static final int LEVEL_ERROR = 5;
    public static final int LEVEL_INFO = 3;
    public static final int LEVEL_VERBOSE = 1;
    public static final int LEVEL_WARN = 4;
    public static int SAVE_LOG_LEVEL = 1;

    /* JADX INFO: renamed from: a */
    public static String f65638a = "JL";

    /* JADX INFO: renamed from: b */
    public static final String f65639b = "logcat";

    /* JADX INFO: renamed from: c */
    public static boolean f65640c = true;

    /* JADX INFO: renamed from: d */
    public static boolean f65641d = false;

    /* JADX INFO: renamed from: e */
    public static boolean f65642e = false;

    /* JADX INFO: renamed from: f */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f65643f = null;

    /* JADX INFO: renamed from: g */
    public static String f65644g = null;

    /* JADX INFO: renamed from: h */
    @SuppressLint({"ConstantLocale"})
    public static final SimpleDateFormat f65645h = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.ENGLISH);

    /* JADX INFO: renamed from: i */
    @SuppressLint({"StaticFieldLeak"})
    public static SaveLogFileThread f65646i = null;
    public static boolean isLogCrash = true;

    /* JADX INFO: renamed from: j */
    public static ILogOutput f65647j;

    public interface ILogOutput {
        void output(String str);
    }

    /* JADX INFO: renamed from: a */
    public static String m62972a(Context context, String... strArr) {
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
                m62994w("jieli", "createFilePath", "create dir failed. filePath = " + ((Object) sb2));
                break;
            }
        }
        return sb2.toString();
    }

    public static void addLogOutput(String str) {
        if (!f65642e || str == null) {
            return;
        }
        if (f65646i == null) {
            m62977a(f65643f);
            SystemClock.sleep(20L);
        }
        f65646i.addLog(str.getBytes());
    }

    /* JADX INFO: renamed from: b */
    public static void m62980b(int i10, String str, String str2) {
        String strM62975a = m62975a(m62971a(i10), str, str2);
        ILogOutput iLogOutput = f65647j;
        if (iLogOutput != null) {
            iLogOutput.output(strM62975a);
        } else {
            if (i10 < SAVE_LOG_LEVEL) {
                return;
            }
            addLogOutput(strM62975a);
        }
    }

    public static void configureLog(Context context, boolean z10, boolean z11) {
        f65640c = z10;
        f65642e = z11;
        if (!z11) {
            f65643f = null;
            m62982d();
            return;
        }
        f65643f = context;
        if (isLogCrash && context != null) {
            try {
                CrashHandler.getInstance().init(f65643f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        m62977a(context);
    }

    /* JADX INFO: renamed from: d */
    public static void m62982d() {
        SaveLogFileThread saveLogFileThread = f65646i;
        if (saveLogFileThread != null) {
            saveLogFileThread.closeSaveFile();
            f65646i = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m62985e() {
        return f65645h.format(Calendar.getInstance().getTime());
    }

    /* JADX INFO: renamed from: f */
    public static String m62988f() {
        if (TextUtils.isEmpty(f65638a)) {
            return "app_log_";
        }
        return f65638a + "_log_";
    }

    public static boolean getSaveLogFile() {
        return f65642e;
    }

    public static String getSaveLogPath(Context context) {
        return m62972a(context, "logcat");
    }

    /* JADX INFO: renamed from: i */
    public static void m62990i(String str, String str2, String str3) {
        m62989i(str, m62974a(str2, str3));
    }

    public static boolean isLog() {
        return f65640c;
    }

    public static void setLogOutput(ILogOutput iLogOutput) {
        f65647j = iLogOutput;
    }

    public static void setTagPrefix(String str) {
        f65638a = str;
    }

    public static void setUseTest(boolean z10) {
        f65641d = z10;
    }

    /* JADX INFO: renamed from: v */
    public static void m62992v(String str, String str2, String str3) {
        m62991v(str, m62974a(str2, str3));
    }

    /* JADX INFO: renamed from: w */
    public static void m62994w(String str, String str2, String str3) {
        m62993w(str, m62974a(str2, str3));
    }

    /* JADX INFO: renamed from: i */
    public static void m62989i(String str, String str2) {
        m62976a(3, str, str2);
    }

    /* JADX INFO: renamed from: v */
    public static void m62991v(String str, String str2) {
        m62976a(1, str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m62993w(String str, String str2) {
        m62976a(4, str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m62984d(String str, String str2, String str3) {
        m62983d(str, m62974a(str2, str3));
    }

    /* JADX INFO: renamed from: d */
    public static void m62983d(String str, String str2) {
        m62976a(2, str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m62987e(String str, String str2, String str3) {
        m62986e(str, m62974a(str2, str3));
    }

    /* JADX INFO: renamed from: e */
    public static void m62986e(String str, String str2) {
        m62976a(5, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static String m62979b(String str) {
        return f65638a + SystemInfoUtil.COLON + str;
    }

    public static class SaveLogFileThread extends Thread {

        /* JADX INFO: renamed from: a */
        public final LinkedBlockingQueue<byte[]> f65648a;

        /* JADX INFO: renamed from: b */
        public final Context f65649b;

        /* JADX INFO: renamed from: c */
        public volatile boolean f65650c;

        /* JADX INFO: renamed from: d */
        public volatile boolean f65651d;

        /* JADX INFO: renamed from: e */
        public long f65652e;

        /* JADX INFO: renamed from: f */
        public FileOutputStream f65653f;

        public SaveLogFileThread(Context context) {
            super("SaveLogFileThread");
            this.f65648a = new LinkedBlockingQueue<>();
            this.f65649b = context;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m62997a(Context context) {
            if (context == null) {
                return false;
            }
            if (TextUtils.isEmpty(JL_Log.f65644g)) {
                String unused = JL_Log.f65644g = JL_Log.getSaveLogPath(context);
            }
            try {
                this.f65653f = new FileOutputStream(JL_Log.f65644g + WatchConstant.FAT_FS_ROOT + JL_Log.m62988f() + JL_Log.m62985e() + ".txt", true);
                this.f65652e = 0L;
                return true;
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        public void addLog(byte[] bArr) {
            if (bArr != null) {
                try {
                    this.f65648a.put(bArr);
                    m62996a();
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
        }

        public synchronized void closeSaveFile() {
            this.f65651d = false;
            m62996a();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            this.f65651d = m62997a(this.f65649b);
            synchronized (this.f65648a) {
                while (this.f65651d) {
                    try {
                        if (this.f65648a.isEmpty()) {
                            this.f65650c = true;
                            try {
                                this.f65648a.wait();
                            } catch (InterruptedException e10) {
                                e10.printStackTrace();
                            }
                        } else {
                            this.f65650c = false;
                            byte[] bArrPoll = this.f65648a.poll();
                            if (bArrPoll != null && (fileOutputStream = this.f65653f) != null) {
                                try {
                                    fileOutputStream.write(bArrPoll);
                                    this.f65652e += (long) bArrPoll.length;
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                                if (this.f65652e >= JL_Log.FILE_SIZE_LIMIT) {
                                    try {
                                        this.f65653f.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                    this.f65651d = m62997a(this.f65649b);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f65651d = false;
            this.f65650c = false;
            this.f65648a.clear();
            FileOutputStream fileOutputStream2 = this.f65653f;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            SaveLogFileThread unused = JL_Log.f65646i = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f65652e = 0L;
            this.f65651d = this.f65649b != null;
            super.start();
        }

        /* JADX INFO: renamed from: a */
        public final void m62996a() {
            if (this.f65650c) {
                synchronized (this.f65648a) {
                    this.f65648a.notify();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m62977a(Context context) {
        SaveLogFileThread saveLogFileThread = f65646i;
        if (saveLogFileThread == null || !saveLogFileThread.f65651d) {
            SaveLogFileThread saveLogFileThread2 = new SaveLogFileThread(context);
            f65646i = saveLogFileThread2;
            saveLogFileThread2.start();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m62975a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m62985e());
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

    /* JADX INFO: renamed from: a */
    public static String m62974a(String str, String str2) {
        return String.format(Locale.ENGLISH, "[%s]  %s", str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static String m62971a(int i10) {
        if (i10 == 1) {
            return C11807bt.f67027aK;
        }
        if (i10 == 2) {
            return "d";
        }
        if (i10 == 3) {
            return C11807bt.f67025aI;
        }
        if (i10 == 4) {
            return "w";
        }
        if (i10 != 5) {
            return "";
        }
        return "e";
    }

    /* JADX INFO: renamed from: a */
    public static void m62976a(int i10, String str, String str2) {
        String strM62979b = m62979b(str);
        if (f65640c) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return;
                            }
                            if (f65641d) {
                                TestLog.m63000e(strM62979b, str2);
                            } else {
                                Log.e(strM62979b, str2);
                            }
                        } else if (f65641d) {
                            TestLog.m63003w(strM62979b, str2);
                        } else {
                            Log.w(strM62979b, str2);
                        }
                    } else if (f65641d) {
                        TestLog.m63001i(strM62979b, str2);
                    } else {
                        Log.i(strM62979b, str2);
                    }
                } else if (f65641d) {
                    TestLog.m62999d(strM62979b, str2);
                } else {
                    Log.d(strM62979b, str2);
                }
            } else if (f65641d) {
                TestLog.m63002v(strM62979b, str2);
            } else {
                Log.v(strM62979b, str2);
            }
        }
        m62980b(i10, strM62979b, str2);
    }
}
