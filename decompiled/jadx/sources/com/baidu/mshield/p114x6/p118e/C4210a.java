package com.baidu.mshield.p114x6.p118e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.tts.client.SpeechSynthesizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x6.e.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4210a {
    /* JADX INFO: renamed from: a */
    public static boolean m18577a(Context context, String str, boolean z10) {
        try {
            String strM18453a = new C4204b(context).m18453a(str);
            if (TextUtils.isEmpty(strM18453a)) {
                return z10;
            }
            return new JSONObject(strM18453a).getInt("1") != 0;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return z10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m18578b(Context context, String str) {
        try {
            return new JSONObject(new C4204b(context).m18453a(str)).optJSONObject(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18579b(Context context, String str, boolean z10) {
        try {
            return m18577a(context, str, z10);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18575a(Context context, String str) {
        return m18579b(context, str, true);
    }

    /* JADX INFO: renamed from: a */
    public static int m18574a(Context context) {
        try {
            int iM18508o = new C4204b(context).m18508o();
            if (iM18508o <= 0) {
                iM18508o = 60;
            }
            return iM18508o / 60;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18576a(Context context, String str, String str2, boolean z10) {
        try {
            JSONObject jSONObjectM18578b = m18578b(context, str);
            if (jSONObjectM18578b.has(str2)) {
                return jSONObjectM18578b.optInt(str2, z10 ? 1 : 0) == 1;
            }
            return z10;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return z10;
        }
    }
}
