package com.baidu.xclient.gdid.p238j;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.artillery.wechat.model.ResultKt;
import com.baidu.mshield.p088b.p090b.C4133a;
import com.baidu.mshield.p088b.p093e.C4140b;
import com.baidu.mshield.p088b.p093e.C4141c;
import com.baidu.sec.privacy.p230e.C7967a;
import com.baidu.sec.privacy.p232f.C7977g;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.C8161d;
import com.baidu.xclient.gdid.C8165f;
import java.io.File;
import java.io.FileFilter;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.j.d */
/* JADX INFO: loaded from: classes3.dex */
public class C8173d {

    /* JADX INFO: renamed from: a */
    public static String f39579a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* JADX INFO: renamed from: com.baidu.xclient.gdid.j.d$a */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().matches("^cpu\\d+");
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m43261a(Context context, JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("1", m43269d(context));
            jSONObject2.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, C8161d.m43120a().m43123a(context));
            jSONObject2.put("3", m43266b(context));
            jSONObject2.put("4", C4133a.m17961a(context));
            jSONObject2.put("5", str);
            jSONObject2.put("6", System.currentTimeMillis());
            jSONObject2.put("7", "");
            jSONObject2.put(ResultKt.QUERY_DEVICE_TYPE, C8161d.f39545c);
            jSONObject2.put("9", C8165f.f39566b);
            jSONObject2.put("10", C8165f.f39567c);
            jSONObject2.put("11", "");
            jSONObject2.put("12", "");
            jSONObject2.put("13", 1);
            jSONObject2.put("14", C8161d.m43120a().m43138c("ws"));
            jSONObject2.put("20", C4133a.m17963c(context));
            jSONObject2.put("21", C4133a.m17962b(context));
            jSONObject2.put("22", "");
            jSONObject2.put("23", "");
            jSONObject2.put("30", "");
            jSONObject2.put("module_section", jSONArray);
            return jSONObject2;
        } catch (Throwable th2) {
            m43262a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m43266b(Context context) {
        String str = "";
        try {
            PackageInfo packageInfoM17999a = C4141c.m17999a(context, C8161d.m43120a().m43123a(context), 0);
            String str2 = packageInfoM17999a != null ? packageInfoM17999a.versionName : "";
            try {
                return TextUtils.isEmpty(str2) ? "" : str2;
            } catch (Throwable th2) {
                str = str2;
                th = th2;
                m43262a(th);
                return str;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m43267c() {
        try {
            File file = new File("/sys/devices/system/cpu");
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles(new a());
                if (fileArrListFiles == null) {
                    return 0;
                }
                return fileArrListFiles.length;
            }
            return -1;
        } catch (Throwable th2) {
            m43262a(th2);
            return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m43269d(Context context) {
        try {
            return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
        } catch (Throwable th2) {
            m43262a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m43265b() {
        try {
            return C7977g.m42817a("ro.build.fingerprint", "");
        } catch (Throwable th2) {
            m43262a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static Pair<String, String> m43268c(Context context) {
        Pair<String, String> pairM42727c = C7967a.m42712a(context).m42727c();
        return pairM42727c == null ? new Pair<>("", "") : pairM42727c;
    }

    /* JADX INFO: renamed from: a */
    public static void m43262a(Throwable th2) {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m43263a(Context context) {
        try {
            NetworkInfo networkInfoM17998a = C4140b.m17998a(context);
            if (networkInfoM17998a == null) {
                return false;
            }
            return networkInfoM17998a.isConnected();
        } catch (Throwable th2) {
            m43262a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m43264a() {
        char[] cArr = new char[16];
        try {
            char[] charArray = f39579a.toCharArray();
            for (int i10 = 0; i10 < 16; i10++) {
                int iNextInt = new Random().nextInt(62);
                if (iNextInt >= 0 && iNextInt < charArray.length) {
                    cArr[i10] = charArray[iNextInt];
                }
            }
        } catch (Throwable th2) {
            m43262a(th2);
        }
        return new String(cArr).getBytes();
    }
}
