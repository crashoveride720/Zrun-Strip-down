package com.jieli.jl_bt_ota.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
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
    private static final String f64777a = "ota:";

    /* JADX INFO: renamed from: b */
    private static final String f64778b = "logcat";

    /* JADX INFO: renamed from: c */
    private static boolean f64779c = true;

    /* JADX INFO: renamed from: d */
    private static boolean f64780d = false;

    /* JADX INFO: renamed from: e */
    private static String f64781e = null;

    /* JADX INFO: renamed from: f */
    @SuppressLint({"ConstantLocale"})
    private static final SimpleDateFormat f64782f = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.getDefault());

    /* JADX INFO: renamed from: g */
    @SuppressLint({"StaticFieldLeak"})
    private static SaveLogFileThread f64783g = null;

    /* JADX INFO: renamed from: h */
    @SuppressLint({"StaticFieldLeak"})
    private static Context f64784h = null;

    /* JADX INFO: renamed from: i */
    private static ILogOutput f64785i = null;
    public static boolean isTest = false;

    public interface ILogOutput {
        void output(String str);
    }

    /* JADX INFO: renamed from: a */
    private static void m62324a(int i10, String str, String str2) {
        String strM62328b = m62328b(str);
        if (f64779c) {
            if (isTest) {
                m62329b(i10, strM62328b, str2);
            } else if (i10 == 1) {
                Log.v(strM62328b, str2);
            } else if (i10 == 2) {
                Log.d(strM62328b, str2);
            } else if (i10 == 3) {
                Log.i(strM62328b, str2);
            } else if (i10 == 4) {
                Log.w(strM62328b, str2);
            } else if (i10 != 5) {
                return;
            } else {
                Log.e(strM62328b, str2);
            }
        }
        m62331c(i10, strM62328b, str2);
    }

    public static void addLogOutput(String str) {
        if (f64780d) {
            if (f64783g == null) {
                m62325a(f64784h);
                SystemClock.sleep(20L);
            }
            SaveLogFileThread saveLogFileThread = f64783g;
            if (saveLogFileThread != null) {
                saveLogFileThread.addLog(str.getBytes());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m62327b(Context context, String... strArr) {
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
                m62342w("jieli", "createFilePath", "create dir failed. filePath = " + ((Object) sb2));
                break;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    private static void m62331c(int i10, String str, String str2) {
        String strM62323a = m62323a(m62319a(i10), str, str2);
        ILogOutput iLogOutput = f64785i;
        if (iLogOutput != null) {
            iLogOutput.output(strM62323a);
        } else {
            if (i10 < SAVE_LOG_LEVEL) {
                return;
            }
            addLogOutput(strM62323a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static String m62332d() {
        return f64782f.format(Calendar.getInstance().getTime());
    }

    /* JADX INFO: renamed from: e */
    public static void m62336e(String str, String str2, String str3) {
        m62335e(str, m62322a(str2, str3));
    }

    public static boolean getSaveLogFile() {
        return f64780d;
    }

    public static String getSaveLogPath(Context context) {
        return m62327b(context, "logcat");
    }

    /* JADX INFO: renamed from: i */
    public static void m62338i(String str, String str2, String str3) {
        m62337i(str, m62322a(str2, str3));
    }

    public static boolean isIsLog() {
        return f64779c;
    }

    public static void setIsSaveLogFile(Context context, boolean z10) {
        f64780d = z10;
        if (z10) {
            m62325a(context);
        } else {
            m62330c();
        }
    }

    public static void setIsTest(boolean z10) {
        isTest = z10;
    }

    public static void setLog(boolean z10) {
        f64779c = z10;
    }

    public static void setLogOutput(ILogOutput iLogOutput) {
        f64785i = iLogOutput;
    }

    /* JADX INFO: renamed from: v */
    public static void m62340v(String str, String str2, String str3) {
        m62339v(str, m62322a(str2, str3));
    }

    /* JADX INFO: renamed from: w */
    public static void m62342w(String str, String str2, String str3) {
        m62341w(str, m62322a(str2, str3));
    }

    /* JADX INFO: renamed from: e */
    public static void m62335e(String str, String str2) {
        m62324a(5, str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m62337i(String str, String str2) {
        m62324a(3, str, str2);
    }

    /* JADX INFO: renamed from: v */
    public static void m62339v(String str, String str2) {
        m62324a(1, str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m62341w(String str, String str2) {
        m62324a(4, str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m62334d(String str, String str2, String str3) {
        m62333d(str, m62322a(str2, str3));
    }

    /* JADX INFO: renamed from: d */
    public static void m62333d(String str, String str2) {
        m62324a(2, str, str2);
    }

    /* JADX INFO: renamed from: c */
    private static void m62330c() {
        SaveLogFileThread saveLogFileThread = f64783g;
        if (saveLogFileThread != null) {
            saveLogFileThread.closeSaveFile();
            f64783g = null;
        }
        f64784h = null;
    }

    /* JADX INFO: renamed from: a */
    private static String m62323a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m62332d());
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
    private static String m62322a(String str, String str2) {
        return String.format(Locale.ENGLISH, "[%s]\t%s", str, str2);
    }

    /* JADX INFO: renamed from: a */
    private static String m62319a(int i10) {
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
    private static void m62325a(Context context) {
        SaveLogFileThread saveLogFileThread = f64783g;
        if (saveLogFileThread == null || !saveLogFileThread.f64789d) {
            if (f64784h == null) {
                if (context == null) {
                    context = CommonUtil.getMainContext();
                }
                f64784h = context;
            }
            SaveLogFileThread saveLogFileThread2 = new SaveLogFileThread(f64784h);
            f64783g = saveLogFileThread2;
            saveLogFileThread2.start();
        }
    }

    public static class SaveLogFileThread extends Thread {

        /* JADX INFO: renamed from: a */
        private final LinkedBlockingQueue<byte[]> f64786a;

        /* JADX INFO: renamed from: b */
        private final Context f64787b;

        /* JADX INFO: renamed from: c */
        private volatile boolean f64788c;

        /* JADX INFO: renamed from: d */
        private volatile boolean f64789d;

        /* JADX INFO: renamed from: e */
        private long f64790e;

        /* JADX INFO: renamed from: f */
        private FileOutputStream f64791f;

        public SaveLogFileThread(Context context) {
            super("SaveLogFileThread");
            this.f64786a = new LinkedBlockingQueue<>();
            this.f64787b = context;
        }

        /* JADX INFO: renamed from: a */
        private boolean m62344a(Context context) {
            if (context == null) {
                return false;
            }
            if (TextUtils.isEmpty(JL_Log.f64781e)) {
                String unused = JL_Log.f64781e = JL_Log.m62327b(context, "logcat");
            }
            try {
                this.f64791f = new FileOutputStream(JL_Log.f64781e + "/ota_log_app_" + JL_Log.m62332d() + ".txt", true);
                this.f64790e = 0L;
                return true;
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        public void addLog(byte[] bArr) {
            if (bArr != null) {
                try {
                    this.f64786a.put(bArr);
                    m62343a();
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
        }

        public synchronized void closeSaveFile() {
            this.f64789d = false;
            m62343a();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            this.f64789d = m62344a(this.f64787b);
            synchronized (this.f64786a) {
                while (this.f64789d) {
                    try {
                        if (this.f64786a.isEmpty()) {
                            this.f64788c = true;
                            try {
                                this.f64786a.wait();
                            } catch (InterruptedException e10) {
                                e10.printStackTrace();
                            }
                        } else {
                            this.f64788c = false;
                            byte[] bArrPoll = this.f64786a.poll();
                            if (bArrPoll != null && (fileOutputStream = this.f64791f) != null) {
                                try {
                                    fileOutputStream.write(bArrPoll);
                                    this.f64790e += (long) bArrPoll.length;
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                                if (this.f64790e >= JL_Log.FILE_SIZE_LIMIT) {
                                    try {
                                        this.f64791f.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                    this.f64789d = m62344a(this.f64787b);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f64789d = false;
            this.f64788c = false;
            this.f64786a.clear();
            FileOutputStream fileOutputStream2 = this.f64791f;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            SaveLogFileThread unused = JL_Log.f64783g = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f64790e = 0L;
            this.f64789d = this.f64787b != null;
            super.start();
        }

        /* JADX INFO: renamed from: a */
        private void m62343a() {
            if (this.f64788c) {
                synchronized (this.f64786a) {
                    this.f64786a.notify();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m62328b(String str) {
        return f64777a + str;
    }

    /* JADX INFO: renamed from: b */
    private static void m62329b(int i10, String str, String str2) {
        System.out.printf(Locale.ENGLISH, "%s\t%s\t%s%n", m62319a(i10), str, str2);
    }
}
