package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.umeng.ccg.C11902a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import p657ud.C19070s;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class g40 {

    /* JADX INFO: renamed from: d */
    public String f48119d;

    /* JADX INFO: renamed from: e */
    public Context f48120e;

    /* JADX INFO: renamed from: f */
    public String f48121f;

    /* JADX INFO: renamed from: h */
    public AtomicBoolean f48123h;

    /* JADX INFO: renamed from: i */
    public File f48124i;

    /* JADX INFO: renamed from: a */
    public final BlockingQueue f48116a = new ArrayBlockingQueue(100);

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f48117b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final Map f48118c = new HashMap();

    /* JADX INFO: renamed from: g */
    public final HashSet f48122g = new HashSet(Arrays.asList("noop", "activeViewPingSent", "viewabilityChanged", "visibilityChanged"));

    /* JADX INFO: renamed from: a */
    public final void m49585a(Context context, String str, String str2, Map map) {
        File externalStorageDirectory;
        this.f48120e = context;
        this.f48121f = str;
        this.f48119d = str2;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f48123h = atomicBoolean;
        atomicBoolean.set(((Boolean) z50.f60809c.m53280e()).booleanValue());
        if (this.f48123h.get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            this.f48124i = new File(xl3.m57895a().m58281b(externalStorageDirectory, "sdk_csi_data.txt"));
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f48117b.put((String) entry.getKey(), (String) entry.getValue());
        }
        kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.f40
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws Throwable {
                this.f47319a.m49590f();
            }
        });
        Map map2 = this.f48118c;
        n40 n40Var = n40.f53105b;
        map2.put(C11902a.f67838w, n40Var);
        map2.put("ad_format", n40Var);
        map2.put("e", n40.f53106c);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m49586b(r40 r40Var) {
        return this.f48116a.offer(r40Var);
    }

    /* JADX INFO: renamed from: c */
    public final Map m49587c(Map map, Map map2) {
        LinkedHashMap linkedHashMap;
        synchronized (map) {
            linkedHashMap = new LinkedHashMap(map);
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            linkedHashMap.put(str, m49588d(str).mo51100a((String) linkedHashMap.get(str), str2));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    public final n40 m49588d(String str) {
        n40 n40Var = (n40) this.f48118c.get(str);
        return n40Var != null ? n40Var : n40.f53104a;
    }

    /* JADX INFO: renamed from: e */
    public final void m49589e(String str) throws Throwable {
        if (this.f48122g.contains(str)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sdkVersion", this.f48121f);
        linkedHashMap.put("ue", str);
        m49591g(m49587c(this.f48117b, linkedHashMap), null);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m49590f() throws Throwable {
        while (true) {
            try {
                r40 r40Var = (r40) this.f48116a.take();
                q40 q40VarM54947c = r40Var.m54947c();
                if (!TextUtils.isEmpty(q40VarM54947c.m54581a())) {
                    m49591g(m49587c(this.f48117b, r40Var.m54949e()), q40VarM54947c);
                }
            } catch (InterruptedException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m908g("CsiReporter:reporter interrupted", e10);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m49591g(Map map, q40 q40Var) throws Throwable {
        Uri.Builder builderBuildUpon = Uri.parse(this.f48119d).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        if (q40Var != null) {
            StringBuilder sb2 = new StringBuilder(string);
            if (!TextUtils.isEmpty(q40Var.m54581a())) {
                sb2.append("&it=");
                sb2.append(q40Var.m54581a());
            }
            if (!TextUtils.isEmpty(q40Var.m54582b())) {
                sb2.append("&blat=");
                sb2.append(q40Var.m54582b());
            }
            string = sb2.toString();
        }
        if (!this.f48123h.get()) {
            C19070s.m92441g();
            C21148d2.m98837o(this.f48120e, this.f48121f, string);
            return;
        }
        File file = this.f48124i;
        if (file == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("CsiReporter: File doesn't exist. Cannot write CSI data to file.");
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, true);
                try {
                    fileOutputStream2.write(string.getBytes());
                    fileOutputStream2.write(10);
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e10) {
                        int i11 = C21183m1.f102850b;
                        C0195o.m908g("CsiReporter: Cannot close file: sdk_csi_data.txt.", e10);
                    }
                } catch (IOException e11) {
                    e = e11;
                    fileOutputStream = fileOutputStream2;
                    int i12 = C21183m1.f102850b;
                    C0195o.m908g("CsiReporter: Cannot write to file: sdk_csi_data.txt.", e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e12) {
                            C0195o.m908g("CsiReporter: Cannot close file: sdk_csi_data.txt.", e12);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e13) {
                            int i13 = C21183m1.f102850b;
                            C0195o.m908g("CsiReporter: Cannot close file: sdk_csi_data.txt.", e13);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e14) {
            e = e14;
        }
    }
}
