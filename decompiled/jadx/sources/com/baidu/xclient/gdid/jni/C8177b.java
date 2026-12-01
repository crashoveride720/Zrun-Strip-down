package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.baidu.mshield.p088b.p093e.C4141c;
import com.baidu.mshield.p088b.p094f.C4144c;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.C8161d;
import com.baidu.xclient.gdid.C8164e;
import com.baidu.xclient.gdid.p238j.C8173d;
import com.umeng.analytics.pro.C11807bt;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.jni.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8177b {

    /* JADX INFO: renamed from: a */
    public static volatile C8177b f39596a;

    /* JADX INFO: renamed from: b */
    public C8178c f39597b;

    /* JADX INFO: renamed from: c */
    public Context f39598c;

    public C8177b(Context context) {
        this.f39598c = context;
        this.f39597b = C8178c.m43295a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m43292a(JSONObject jSONObject, boolean z10) {
        boolean zM43281a;
        String strM43214s;
        int iOptInt;
        int iM43152a;
        int i10;
        try {
            JSONObject jSONObject2 = new JSONObject(C8164e.m43150e().m43204k());
            int iOptInt2 = jSONObject2.optInt("4", 0);
            Context context = this.f39598c;
            int i11 = 20;
            if (z10) {
                zM43281a = C8176a.m43281a(context, jSONObject2, "", 0, 1, iOptInt2);
                strM43214s = jSONObject2.optString("10");
                iOptInt = jSONObject2.optInt(C11807bt.f67030aN, 20);
                iM43152a = C8164e.m43150e().m43161b();
                i10 = 59;
            } else {
                zM43281a = C8176a.m43281a(context, jSONObject2, "", 0, 1, iOptInt2);
                strM43214s = C8164e.m43150e().m43214s();
                iOptInt = jSONObject2.optInt("z", 20);
                iM43152a = C8164e.m43150e().m43152a();
                i10 = 56;
            }
            if (iOptInt <= 20 && iOptInt != 0) {
                i11 = iOptInt;
            }
            if (zM43281a) {
                if (!TextUtils.isEmpty(strM43214s)) {
                    strM43214s = this.f39597b.m43305d(strM43214s);
                }
                if (TextUtils.isEmpty(strM43214s)) {
                    jSONObject.put(String.valueOf(i10), new JSONObject());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strM43214s);
                int length = jSONObject3.length();
                Pair<Integer, Integer> pairM43279a = C8176a.m43279a(iM43152a, length, i11);
                int iIntValue = ((Integer) pairM43279a.first).intValue();
                int iIntValue2 = ((Integer) pairM43279a.second).intValue();
                jSONObject.put(String.valueOf(i10), m43286a(jSONObject3, iIntValue, iIntValue2));
                int i12 = iIntValue + iIntValue2;
                if (i12 <= length) {
                    length = i12;
                }
                if (z10) {
                    C8164e.m43150e().m43202j(length);
                } else {
                    C8164e.m43150e().m43199i(length);
                }
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m43293b(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (C8176a.m43281a(this.f39598c, jSONObject2, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, 0, 1, jSONObject2.optInt("4", 0))) {
                String[] strArrSplit = this.f39597b.m43307e(Environment.getDataDirectory().getAbsolutePath()).split("\\|");
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    jSONObject.put(String.valueOf(12), 0);
                } else {
                    jSONObject.put(String.valueOf(12), Long.valueOf(strArrSplit[0]));
                }
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    jSONObject.put(String.valueOf(13), Long.valueOf(strArrSplit[1]));
                    return;
                }
            } else {
                jSONObject.put(String.valueOf(12), 0);
            }
            jSONObject.put(String.valueOf(13), 0);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m43294c(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (C8176a.m43281a(this.f39598c, jSONObject2, "s", 1, 1, jSONObject2.optInt("4", 0))) {
                String strM43138c = C8161d.m43120a().m43138c("sl");
                if (TextUtils.isEmpty(strM43138c)) {
                    jSONObject.put(String.valueOf(57), 0);
                } else if (TextUtils.isEmpty(strM43138c)) {
                    jSONObject.put(String.valueOf(57), 0);
                } else {
                    jSONObject.put(String.valueOf(57), C4144c.m18009a(strM43138c));
                }
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m43284a() {
        try {
            JSONObject jSONObject = new JSONObject(C8164e.m43150e().m43204k());
            JSONObject jSONObject2 = new JSONObject();
            m43289a(jSONObject2);
            m43291a(jSONObject2, jSONObject);
            m43293b(jSONObject2, jSONObject);
            m43287a(this.f39598c, jSONObject2, jSONObject);
            m43294c(jSONObject2, jSONObject);
            m43288a(this.f39598c, jSONObject2, true);
            m43288a(this.f39598c, jSONObject2, false);
            m43292a(jSONObject2, true);
            m43292a(jSONObject2, false);
            byte[] bArrM43299a = this.f39597b.m43299a(jSONObject2.toString().getBytes());
            return bArrM43299a == null ? "" : Base64.encodeToString(bArrM43299a, 10);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m43285a(Context context, JSONObject jSONObject, int i10, int i11) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            int i12 = 1;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (i12 < i10) {
                    i12++;
                } else {
                    if (i12 >= i10 + i11) {
                        break;
                    }
                    i12++;
                    String strOptString = jSONObject.optString(next);
                    if (!TextUtils.isEmpty(strOptString)) {
                        PackageInfo packageInfoM17999a = C4141c.m17999a(context, strOptString, 0);
                        JSONObject jSONObject3 = new JSONObject();
                        if (packageInfoM17999a == null) {
                            jSONObject3.put("0", -1);
                            jSONObject3.put("1", "");
                            jSONObject3.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, 0);
                            jSONObject3.put("3", 0);
                        } else {
                            jSONObject3.put("0", 0);
                            jSONObject3.put("1", packageInfoM17999a.versionName);
                            jSONObject3.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, packageInfoM17999a.firstInstallTime);
                            jSONObject3.put("3", packageInfoM17999a.lastUpdateTime);
                        }
                        jSONObject2.put(next, jSONObject3);
                    }
                }
            }
            return jSONObject2;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return jSONObject2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m43286a(JSONObject jSONObject, int i10, int i11) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            int i12 = 1;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (i12 < i10) {
                    i12++;
                } else {
                    if (i12 >= i10 + i11) {
                        break;
                    }
                    i12++;
                    String strOptString = jSONObject.optString(next);
                    if (!TextUtils.isEmpty(strOptString)) {
                        jSONObject2.put(next, new JSONObject(this.f39597b.m43298a(strOptString)));
                    }
                }
            }
            return jSONObject2;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return jSONObject2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43287a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        PackageInfo packageInfoM17999a;
        try {
            if (!C8176a.m43281a(this.f39598c, jSONObject2, "1", 0, 1, jSONObject2.optInt("4", 0)) || (packageInfoM17999a = C4141c.m17999a(context, C8161d.m43120a().m43123a(context), 0)) == null) {
                jSONObject.put(String.valueOf(20), 0);
            } else {
                jSONObject.put(String.valueOf(20), packageInfoM17999a.firstInstallTime);
            }
            m43290a(jSONObject, 52, this.f39597b.m43304d());
            jSONObject.put(String.valueOf(54), this.f39597b.m43302c());
            m43290a(jSONObject, 58, this.f39597b.m43300b());
            String[] strArrM43282a = C8176a.m43282a(this.f39597b.m43301b("/proc/cpuinfo"));
            m43290a(jSONObject, 60, strArrM43282a[0]);
            m43290a(jSONObject, 61, strArrM43282a[1]);
            jSONObject.put(String.valueOf(62), C8173d.m43267c());
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43288a(Context context, JSONObject jSONObject, boolean z10) {
        String strM43213r;
        int iOptInt;
        int iM43221z;
        int i10;
        try {
            JSONObject jSONObject2 = new JSONObject(C8164e.m43150e().m43204k());
            int i11 = 20;
            if (z10) {
                strM43213r = jSONObject2.optString("9");
                iOptInt = jSONObject2.optInt("x", 20);
                iM43221z = C8164e.m43150e().m43151A();
                i10 = 22;
            } else {
                strM43213r = C8164e.m43150e().m43213r();
                iOptInt = jSONObject2.optInt("y", 20);
                iM43221z = C8164e.m43150e().m43221z();
                i10 = 21;
            }
            String strM43305d = strM43213r;
            int i12 = iM43221z;
            int i13 = i10;
            if (iOptInt <= 20 && iOptInt != 0) {
                i11 = iOptInt;
            }
            if (C8176a.m43281a(this.f39598c, jSONObject2, "", 0, 1, jSONObject2.optInt("4", 0))) {
                if (!TextUtils.isEmpty(strM43305d)) {
                    strM43305d = this.f39597b.m43305d(strM43305d);
                }
                if (TextUtils.isEmpty(strM43305d)) {
                    jSONObject.put(String.valueOf(i13), new JSONObject());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strM43305d);
                int length = jSONObject3.length();
                Pair<Integer, Integer> pairM43279a = C8176a.m43279a(i12, length, i11);
                int iIntValue = ((Integer) pairM43279a.first).intValue();
                int iIntValue2 = ((Integer) pairM43279a.second).intValue();
                jSONObject.put(String.valueOf(i13), m43285a(context, jSONObject3, iIntValue, iIntValue2));
                int i14 = iIntValue + iIntValue2;
                if (i14 <= length) {
                    length = i14;
                }
                if (z10) {
                    C8164e.m43150e().m43195h(length);
                } else {
                    C8164e.m43150e().m43190g(length);
                }
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43289a(JSONObject jSONObject) {
        try {
            m43290a(jSONObject, 3, this.f39597b.m43308f());
            m43290a(jSONObject, 4, C8161d.m43120a().m43138c("mod"));
            m43290a(jSONObject, 5, this.f39597b.m43313k());
            m43290a(jSONObject, 6, this.f39597b.m43312j());
            m43290a(jSONObject, 7, this.f39597b.m43311i());
            m43290a(jSONObject, 8, this.f39597b.m43310h());
            m43290a(jSONObject, 9, this.f39597b.m43309g());
            m43290a(jSONObject, 50, this.f39597b.m43303c("ro.build.fingerprint"));
            m43290a(jSONObject, 53, C8161d.m43120a().m43138c("arv"));
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43290a(JSONObject jSONObject, int i10, String str) {
        try {
            String strValueOf = String.valueOf(i10);
            if (str == null) {
                str = "";
            }
            jSONObject.put(strValueOf, str);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43291a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (C8176a.m43281a(this.f39598c, jSONObject2, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, 0, 1, jSONObject2.optInt("4", 0))) {
                String[] strArrSplit = this.f39597b.m43307e(Environment.getExternalStorageDirectory().getAbsolutePath()).split("\\|");
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    jSONObject.put(String.valueOf(10), 0);
                } else {
                    jSONObject.put(String.valueOf(10), Long.valueOf(strArrSplit[0]));
                }
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    jSONObject.put(String.valueOf(11), Long.valueOf(strArrSplit[1]));
                    return;
                }
            } else {
                jSONObject.put(String.valueOf(10), 0);
            }
            jSONObject.put(String.valueOf(11), 0);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8177b m43283a(Context context) {
        if (f39596a == null) {
            synchronized (C8177b.class) {
                try {
                    if (f39596a == null) {
                        f39596a = new C8177b(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39596a;
    }
}
