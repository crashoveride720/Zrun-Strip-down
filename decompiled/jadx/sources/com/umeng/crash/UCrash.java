package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class UCrash {

    /* JADX INFO: renamed from: a */
    private static boolean f68559a;

    /* JADX INFO: renamed from: b */
    private static final C12009h f68560b = new C12009h();

    /* JADX INFO: renamed from: a */
    public static InterfaceC12008g m65937a() {
        return f68560b;
    }

    public static void addHeader(String str, String str2) {
        C12004c c12004cM65944a = C12004c.m65944a();
        synchronized (c12004cM65944a.f68591q) {
            c12004cM65944a.f68591q.put(str, str2);
        }
    }

    public static void generateCustomLog(final String str, final boolean z10) {
        if (f68559a) {
            C12003b.m65942a(new Runnable() { // from class: com.umeng.crash.UCrash.3
                /* JADX WARN: Code duplicated, block: B:39:0x00f1 A[Catch: all -> 0x0035, Exception -> 0x0140, TRY_LEAVE, TryCatch #0 {Exception -> 0x0140, blocks: (B:37:0x00ce, B:39:0x00f1, B:44:0x0103, B:46:0x0119, B:47:0x011a, B:43:0x00fe), top: B:57:0x00ce }] */
                /* JADX WARN: Code duplicated, block: B:46:0x0119 A[Catch: all -> 0x0035, Exception -> 0x0140, TryCatch #0 {Exception -> 0x0140, blocks: (B:37:0x00ce, B:39:0x00f1, B:44:0x0103, B:46:0x0119, B:47:0x011a, B:43:0x00fe), top: B:57:0x00ce }] */
                /* JADX WARN: Code duplicated, block: B:61:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                public final void run() {
                    BufferedOutputStream bufferedOutputStream;
                    String string;
                    JSONObject jSONObject;
                    try {
                        Application application = C12004c.m65944a().f68575a;
                        if (!C12011j.m65963a(application)) {
                            Log.e("UCrash", "generate custom log over limit. config:" + C12004c.m65944a().f68589o);
                            return;
                        }
                        C12002a c12002aM65940a = C12002a.m65940a();
                        String str2 = str;
                        boolean z11 = z10;
                        try {
                            try {
                                C12007f.b bVar = c12002aM65940a.f68570a;
                                try {
                                    if (bVar == null) {
                                        UCrash.m65937a().mo65955d("UCrash.Custom", "config null.");
                                    } else {
                                        C12007f.a aVar = bVar.f68603a;
                                        if (aVar != null) {
                                            try {
                                                if (bVar.f68619q) {
                                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                                    C12004c c12004cM65944a = C12004c.m65944a();
                                                    String strM65967a = C12012k.m65967a(jCurrentTimeMillis, "_exception.log");
                                                    File file = new File(c12004cM65944a.f68577c, strM65967a);
                                                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, false));
                                                    try {
                                                        C12012k.m65970a(bufferedOutputStream, C12014m.m65987a("exception", jCurrentTimeMillis, strM65967a));
                                                        C12012k.m65969a((OutputStream) bufferedOutputStream);
                                                        C12012k.m65970a(bufferedOutputStream, C12014m.m66004i());
                                                        C12012k.m65969a((OutputStream) bufferedOutputStream);
                                                        C12012k.m65970a(bufferedOutputStream, str2 + "\n");
                                                        if (z11) {
                                                            C12012k.m65969a((OutputStream) bufferedOutputStream);
                                                            C12012k.m65970a(bufferedOutputStream, C12014m.m65994c());
                                                        }
                                                        aVar.mo65938a("exception", bufferedOutputStream);
                                                        bufferedOutputStream.flush();
                                                        aVar.mo65939a("exception", file.getPath());
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        UCrash.m65937a().mo65952a("UCrash.Custom", "custom log failed", th);
                                                    }
                                                    C12012k.m65968a((Closeable) bufferedOutputStream);
                                                    SharedPreferences sharedPreferences = application.getSharedPreferences("um_crash_cfg", 0);
                                                    string = sharedPreferences.getString("k_generate", null);
                                                    UCrash.m65937a().mo65951a("UCrash", "get generate cfg: ".concat(String.valueOf(string)));
                                                    if (TextUtils.isEmpty(string)) {
                                                        jSONObject = new JSONObject();
                                                    } else {
                                                        try {
                                                            jSONObject = new JSONObject(string);
                                                        } catch (Exception unused) {
                                                            jSONObject = new JSONObject();
                                                        }
                                                    }
                                                    long jOptLong = jSONObject.optLong("ts", 0L);
                                                    int iOptInt = jSONObject.optInt("cnt", 0);
                                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                    int i10 = C12011j.m65962a(jCurrentTimeMillis2, jOptLong) ? 1 + iOptInt : 1;
                                                    jSONObject.put("ts", jCurrentTimeMillis2);
                                                    jSONObject.put("cnt", i10);
                                                    sharedPreferences.edit().putString("k_generate", jSONObject.toString()).apply();
                                                    UCrash.m65937a().mo65951a("UCrash", "save generate cfg: ".concat(String.valueOf(jSONObject)));
                                                }
                                                UCrash.m65937a().mo65955d("UCrash.Custom", "custom disabled");
                                                UCrash.m65937a().mo65952a("UCrash.Custom", "custom log failed", th);
                                                C12012k.m65968a((Closeable) bufferedOutputStream);
                                                SharedPreferences sharedPreferences2 = application.getSharedPreferences("um_crash_cfg", 0);
                                                string = sharedPreferences2.getString("k_generate", null);
                                                UCrash.m65937a().mo65951a("UCrash", "get generate cfg: ".concat(String.valueOf(string)));
                                                if (TextUtils.isEmpty(string)) {
                                                    jSONObject = new JSONObject();
                                                } else {
                                                    jSONObject = new JSONObject(string);
                                                }
                                                long jOptLong2 = jSONObject.optLong("ts", 0L);
                                                int iOptInt2 = jSONObject.optInt("cnt", 0);
                                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                                if (C12011j.m65962a(jCurrentTimeMillis3, jOptLong2)) {
                                                }
                                                jSONObject.put("ts", jCurrentTimeMillis3);
                                                jSONObject.put("cnt", i10);
                                                sharedPreferences2.edit().putString("k_generate", jSONObject.toString()).apply();
                                                UCrash.m65937a().mo65951a("UCrash", "save generate cfg: ".concat(String.valueOf(jSONObject)));
                                            } catch (Throwable th3) {
                                                C12012k.m65968a((Closeable) bufferedOutputStream);
                                                throw th3;
                                            }
                                        }
                                        UCrash.m65937a().mo65955d("UCrash.Custom", "callback null.");
                                    }
                                    C12012k.m65968a((Closeable) null);
                                } catch (Throwable th4) {
                                    th = th4;
                                    bufferedOutputStream = null;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                bufferedOutputStream = null;
                            }
                            SharedPreferences sharedPreferences3 = application.getSharedPreferences("um_crash_cfg", 0);
                            string = sharedPreferences3.getString("k_generate", null);
                            UCrash.m65937a().mo65951a("UCrash", "get generate cfg: ".concat(String.valueOf(string)));
                            if (TextUtils.isEmpty(string)) {
                                jSONObject = new JSONObject();
                            } else {
                                jSONObject = new JSONObject(string);
                            }
                            long jOptLong3 = jSONObject.optLong("ts", 0L);
                            int iOptInt3 = jSONObject.optInt("cnt", 0);
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            if (C12011j.m65962a(jCurrentTimeMillis4, jOptLong3)) {
                            }
                            jSONObject.put("ts", jCurrentTimeMillis4);
                            jSONObject.put("cnt", i10);
                            sharedPreferences3.edit().putString("k_generate", jSONObject.toString()).apply();
                            UCrash.m65937a().mo65951a("UCrash", "save generate cfg: ".concat(String.valueOf(jSONObject)));
                        } catch (Exception unused2) {
                        }
                    } catch (Throwable th6) {
                        UCrash.m65937a().mo65952a("UCrash", "generate custom log failed", th6);
                    }
                }
            });
        } else {
            Log.e("UCrash", "please call init first.");
        }
    }

    public static synchronized void init(final Context context, final UCrashConfig uCrashConfig) {
        if (f68559a) {
            f68560b.mo65954c("UCrash", "init: skipped. already initialized.");
            return;
        }
        if (context == null || uCrashConfig == null) {
            return;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        C12007f.a aVar = new C12007f.a() { // from class: com.umeng.crash.UCrash.1
            @Override // com.umeng.crash.C12007f.a
            /* JADX INFO: renamed from: a */
            public final void mo65939a(String str, String str2) {
                UCrash.m65937a().mo65953b("UCrash", "type: " + str + ", path: " + str2);
                File file = new File(str2);
                final File fileM65980a = C12013l.m65980a(file);
                UCrashConfig uCrashConfig2 = uCrashConfig;
                if (!uCrashConfig2.backupEnable || TextUtils.isEmpty(uCrashConfig2.backupDir)) {
                    file.delete();
                } else {
                    File file2 = new File(uCrashConfig.backupDir);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    file.renameTo(new File(file2, file.getName()));
                }
                if ("exception".equals(str) && !uCrashConfig.customUploadImmediately) {
                    UCrash.m65937a().mo65953b("UCrash", "custom log upload now: false");
                    return;
                }
                Runnable runnable = new Runnable() { // from class: com.umeng.crash.UCrash.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C119991 c119991 = C119991.this;
                        C12013l.m65982a(context, uCrashConfig.url, fileM65980a, true);
                    }
                };
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    runnable.run();
                    return;
                }
                try {
                    Thread thread = new Thread(runnable);
                    thread.start();
                    thread.join();
                } catch (Throwable th2) {
                    UCrash.m65937a().mo65952a("UCrash", "upload log failed", th2);
                }
            }

            @Override // com.umeng.crash.C12007f.a
            /* JADX INFO: renamed from: a */
            public final void mo65938a(String str, OutputStream outputStream) throws IOException {
                Map<String, String> extras;
                UCrashCallback uCrashCallback = uCrashConfig.callback;
                if (uCrashCallback == null || (extras = uCrashCallback.getExtras(str)) == null || extras.isEmpty()) {
                    return;
                }
                for (String str2 : extras.keySet()) {
                    if (!TextUtils.isEmpty(str2)) {
                        String str3 = extras.get(str2);
                        if (!TextUtils.isEmpty(str3)) {
                            C12012k.m65969a(outputStream);
                            C12012k.m65970a(outputStream, str2 + "\n" + str3 + "\n");
                        }
                    }
                }
            }
        };
        boolean z10 = false;
        C12009h.f68620a = uCrashConfig.logEnable || C12014m.m65998d();
        C12007f.b bVar = new C12007f.b();
        bVar.f68603a = aVar;
        if (uCrashConfig.anrEnable && UMUtils.isMainProgress(context)) {
            z10 = true;
        }
        bVar.f68614l = z10;
        bVar.f68617o = true;
        bVar.f68616n = true;
        bVar.f68615m = uCrashConfig.anrTraceHkEnable;
        bVar.f68609g = uCrashConfig.nativeCrashEnable;
        bVar.f68612j = uCrashConfig.nativeDumpAllThreads;
        bVar.f68610h = uCrashConfig.nativeCrashRethrow;
        bVar.f68604b = uCrashConfig.javaCrashEnable;
        bVar.f68605c = uCrashConfig.javaCrashRethrow;
        bVar.f68606d = true;
        bVar.f68607e = uCrashConfig.javaDumpAllThreads;
        bVar.f68619q = uCrashConfig.customEnable;
        C12004c.m65945a(context);
        C12004c c12004cM65944a = C12004c.m65944a();
        c12004cM65944a.f68589o = uCrashConfig.customFileSaveLimit;
        c12004cM65944a.f68590p = uCrashConfig.customFileUploadLimit;
        int iM65950a = C12007f.m65950a(context, bVar);
        C12003b.m65943b(new Runnable() { // from class: com.umeng.crash.UCrash.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Context context2 = context;
                    String str = uCrashConfig.url;
                    File[] fileArrM65972a = C12012k.m65972a();
                    if (fileArrM65972a.length != 0) {
                        int length = fileArrM65972a.length - 15;
                        if (length > 0) {
                            for (int i10 = 0; i10 < length; i10++) {
                                fileArrM65972a[i10].delete();
                                UCrash.m65937a().mo65953b("UCrash.Upload", "file over limit. delete old file: " + fileArrM65972a[i10].getName());
                            }
                        } else {
                            length = 0;
                        }
                        while (length < fileArrM65972a.length) {
                            if (fileArrM65972a[length].getName().endsWith("_anr.log")) {
                                File file = fileArrM65972a[length];
                                fileArrM65972a[length] = C12013l.m65980a(file);
                                file.delete();
                            }
                            C12013l.m65982a(context2, str, fileArrM65972a[length], false);
                            length++;
                        }
                    }
                    C12013l.m65981a(context, uCrashConfig.url);
                    C12012k.m65976c();
                } catch (Throwable th2) {
                    UCrash.m65937a().mo65952a("UCrash", "upload cache failed", th2);
                }
            }
        });
        f68560b.mo65953b("UCrash", "init version: 1.0.0, code: ".concat(String.valueOf(iM65950a)));
        f68559a = true;
    }

    public static void reRegisterAnrHandler() {
        if (f68559a) {
            try {
                C12007f.b bVar = C12010i.m65956a().f68622a;
                if (bVar.f68614l) {
                    UCrashJNI.registerAnr(bVar.f68615m);
                }
            } catch (Throwable th2) {
                f68560b.mo65952a("UCrash.Native", "register anr failed", th2);
            }
        }
    }

    public static void updateCustomLogLimit(int i10, int i11) {
        C12004c.m65944a().f68589o = i10;
        C12004c.m65944a().f68590p = i11;
    }
}
