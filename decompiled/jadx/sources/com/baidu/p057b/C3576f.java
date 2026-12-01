package com.baidu.p057b;

import android.text.TextUtils;
import com.baidu.android.common.util.DeviceId;
import com.baidu.p057b.p060c.p061a.C3545c;
import com.baidu.p057b.p060c.p061a.C3549g;
import com.baidu.p057b.p065d.C3570a;
import com.baidu.p057b.p067f.C3579c;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.b.f */
/* JADX INFO: loaded from: classes.dex */
public class C3576f {

    /* JADX INFO: renamed from: a */
    public String f16435a;

    /* JADX INFO: renamed from: b */
    public String f16436b;

    /* JADX INFO: renamed from: c */
    public int f16437c = 2;

    /* JADX INFO: renamed from: d */
    private int f16438d = 0;

    /* JADX INFO: renamed from: a */
    public static C3576f m15473a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C3576f c3576f = new C3576f();
        c3576f.f16435a = str;
        int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
        c3576f.f16438d = length;
        if (length < 14) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            c3576f.f16436b = str2;
        }
        return c3576f;
    }

    /* JADX INFO: renamed from: b */
    public static C3576f m15476b(String str) {
        return m15477c(m15479e(str));
    }

    /* JADX INFO: renamed from: c */
    private static C3576f m15477c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            String str2 = "0";
            String strOptString = "0";
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!m15478d("ZGV2aWNlaWQ=").equals(next) && !m15478d("dmVy").equals(next)) {
                    strOptString = jSONObject.optString(next, "0");
                }
            }
            String string = jSONObject.getString(m15478d("ZGV2aWNlaWQ="));
            int i10 = jSONObject.getInt(m15478d("dmVy"));
            int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
            if (!TextUtils.isEmpty(string)) {
                C3576f c3576f = new C3576f();
                c3576f.f16435a = string;
                c3576f.f16437c = i10;
                c3576f.f16438d = length;
                if (length < 14) {
                    if (!TextUtils.isEmpty(strOptString)) {
                        str2 = strOptString;
                    }
                    c3576f.f16436b = str2;
                }
                c3576f.m15482c();
                return c3576f;
            }
        } catch (JSONException e10) {
            C3579c.m15487a(e10);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static String m15478d(String str) {
        return new String(C3570a.m15451a(str.getBytes()));
    }

    /* JADX INFO: renamed from: e */
    private static String m15479e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrM15392a = C3549g.m15392a();
            return new String(C3545c.m15376a(bArrM15392a, bArrM15392a, C3570a.m15451a(str.getBytes())));
        } catch (Exception e10) {
            C3579c.m15487a(e10);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m15481b() {
        return m15474a(this.f16438d);
    }

    /* JADX INFO: renamed from: a */
    public boolean m15480a() {
        return m15475a(this.f16436b);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m15474a(int i10) {
        return i10 >= 14;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m15475a(String str) {
        return TextUtils.isEmpty(str);
    }

    /* JADX INFO: renamed from: c */
    public boolean m15482c() {
        String str;
        if (m15481b()) {
            str = DeviceId.CUIDInfo.I_FIXED;
        } else {
            if (!m15480a()) {
                return false;
            }
            str = "0";
        }
        this.f16436b = str;
        return true;
    }
}
