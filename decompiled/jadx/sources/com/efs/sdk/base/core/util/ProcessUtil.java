package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ProcessUtil {

    /* JADX INFO: renamed from: a */
    private static String f40230a = null;

    /* JADX INFO: renamed from: b */
    private static List<Integer> f40231b = null;

    /* JADX INFO: renamed from: c */
    private static long f40232c = -1;

    public static String getCurrentProcessName() {
        String str = f40230a;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String processName = getProcessName(Process.myPid());
        f40230a = processName;
        return processName;
    }

    public static String getProcessName(int i10) {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + i10 + "/cmdline")));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i11 = bufferedReader2.read();
                    if (i11 <= 0) {
                        sb2.trimToSize();
                        String string = sb2.toString();
                        try {
                            bufferedReader2.close();
                            return string;
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            return string;
                        }
                    }
                    sb2.append((char) i11);
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = bufferedReader2;
                try {
                    Log.m44026e("efs.base", "get process name error", th);
                    return "";
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static boolean isProcessExist(Context context, String str) {
        try {
            int i10 = Integer.parseInt(str);
            List<Integer> list = f40231b;
            if (list == null || list.isEmpty() || f40232c <= 0 || System.currentTimeMillis() - f40232c > 600000) {
                List<Integer> list2 = f40231b;
                if (list2 != null) {
                    list2.clear();
                } else {
                    f40231b = new ArrayList();
                }
                if (!TextUtils.isEmpty(getProcessName(Process.myPid()))) {
                    f40231b.add(Integer.valueOf(Process.myPid()));
                }
                if (!TextUtils.isEmpty(getProcessName(i10))) {
                    f40231b.add(Integer.valueOf(i10));
                }
                f40232c = System.currentTimeMillis();
            }
            return f40231b.contains(Integer.valueOf(i10));
        } catch (Throwable th2) {
            Log.m44026e("efs.base", "Process exist judge error", th2);
            return true;
        }
    }

    public static int myPid() {
        return Process.myPid();
    }
}
