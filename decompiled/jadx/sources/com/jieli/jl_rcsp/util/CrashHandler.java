package com.jieli.jl_rcsp.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    public static final String TAG = "CrashHandler";

    /* JADX INFO: renamed from: e */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile CrashHandler f65633e;

    /* JADX INFO: renamed from: a */
    public Thread.UncaughtExceptionHandler f65634a;

    /* JADX INFO: renamed from: b */
    public Context f65635b;

    /* JADX INFO: renamed from: c */
    public final Map<String, String> f65636c = new HashMap();

    /* JADX INFO: renamed from: d */
    public OnExceptionListener f65637d;

    public interface OnExceptionListener {
        void onException(Throwable th2);
    }

    public static CrashHandler getInstance() {
        if (f65633e == null) {
            synchronized (CrashHandler.class) {
                try {
                    if (f65633e == null) {
                        f65633e = new CrashHandler();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f65633e;
    }

    /* JADX INFO: renamed from: a */
    public final void m62966a(Context context) {
        if (context == null) {
            return;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                String str = packageInfo.versionName;
                if (str == null) {
                    str = "null";
                }
                String str2 = packageInfo.versionCode + "";
                this.f65636c.put("versionName", str);
                this.f65636c.put("versionCode", str2);
            }
        } catch (PackageManager.NameNotFoundException e10) {
            JL_Log.m62987e(TAG, "collectDeviceInfo", "an error occured when collect package info : " + m62965a((Exception) e10));
        }
        for (Field field : Build.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                if (field.get(null) != null) {
                    this.f65636c.put(field.getName(), field.get(null).toString());
                    JL_Log.m62984d(TAG, field.getName(), "" + field.get(null));
                }
            } catch (Exception e11) {
                JL_Log.m62987e(TAG, "collectDeviceInfo", "an error occured when collect crash info : " + m62965a(e11));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m62968b(Throwable th2) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : this.f65636c.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb2.append(key);
            sb2.append("=");
            sb2.append(value);
            sb2.append("\n");
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        for (Throwable cause = th2.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        printWriter.close();
        sb2.append(stringWriter.toString());
        JL_Log.m62987e(TAG, "saveCrashInfo2File", sb2.toString());
        return null;
    }

    public void init(Context context) {
        this.f65635b = context;
        if (this.f65634a == null) {
            this.f65634a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public void setOnExceptionListener(OnExceptionListener onExceptionListener) {
        this.f65637d = onExceptionListener;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (thread == null || th2 == null) {
            return;
        }
        if (!m62967a(th2) && (uncaughtExceptionHandler = this.f65634a) != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
            return;
        }
        try {
            Thread.sleep(3000L);
        } catch (InterruptedException e10) {
            JL_Log.m62987e(TAG, "uncaughtException", "InterruptedException error : " + m62965a((Exception) e10));
        }
        this.f65634a = null;
        this.f65635b = null;
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m62967a(Throwable th2) {
        if (th2 == null) {
            return false;
        }
        OnExceptionListener onExceptionListener = this.f65637d;
        if (onExceptionListener != null) {
            onExceptionListener.onException(th2);
        }
        m62966a(this.f65635b);
        m62968b(th2);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final String m62965a(Exception exc) {
        if (exc == null) {
            return null;
        }
        return exc.toString();
    }
}
