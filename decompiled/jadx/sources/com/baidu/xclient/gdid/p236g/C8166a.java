package com.baidu.xclient.gdid.p236g;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p090b.C4133a;
import com.baidu.mshield.p088b.p092d.C4135a;
import com.baidu.mshield.p088b.p094f.C4145d;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.C8164e;
import com.baidu.xclient.gdid.p238j.C8173d;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.g.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8166a extends C4135a {

    /* JADX INFO: renamed from: c */
    public C8167b f39568c;

    public C8166a(Context context, Handler handler) {
        super(context, handler);
        this.f20665b = context;
        this.f39568c = C8167b.m43226a(context);
    }

    /* JADX INFO: renamed from: a */
    public String m43222a(String str, String str2, boolean z10) {
        String strM43228a;
        String strOptString = "";
        try {
            byte[] bArrM43264a = C8173d.m43264a();
            try {
                strM43228a = this.f39568c.m43228a(str, URLEncoder.encode(Base64.encodeToString(C4145d.m18013d(bArrM43264a, C4146e.m18016a(C4133a.m17961a(this.f20665b)).getBytes()), 0)));
            } catch (Throwable th2) {
                C8173d.m43262a(th2);
                strM43228a = "";
            }
            if (TextUtils.isEmpty(strM43228a)) {
                return null;
            }
            try {
                String strM17970a = m17970a(strM43228a, this.f39568c.m43230a(bArrM43264a, str2));
                if (TextUtils.isEmpty(strM17970a)) {
                    return null;
                }
                if (!z10) {
                    return strM17970a;
                }
                try {
                    JSONObject jSONObject = new JSONObject(strM17970a);
                    jSONObject.optString("request_id");
                    String strOptString2 = jSONObject.optString("skey");
                    strOptString = jSONObject.optString("data");
                    return new String(C4145d.m18010a(Base64.decode(strOptString.getBytes(), 0), C4145d.m18012c(Base64.decode(strOptString2.getBytes(), 0), C4146e.m18016a(C4133a.m17961a(this.f20665b)).getBytes())));
                } catch (Throwable th3) {
                    C8173d.m43262a(th3);
                    return strOptString;
                }
            } catch (Throwable th4) {
                C8173d.m43262a(th4);
                return null;
            }
        } catch (Throwable th5) {
            C8173d.m43262a(th5);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m43225b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, C8164e.m43150e().m43201j());
            jSONObject.put("1", 2);
            return m43222a("s/3/gd/", jSONObject.toString(), true);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m43223a(JSONObject jSONObject) {
        try {
            String strM43222a = m43222a("gd/2/pin/", jSONObject.toString(), true);
            if (TextUtils.isEmpty(strM43222a)) {
                return null;
            }
            return new JSONObject(strM43222a);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m43224a(String str) {
        try {
            String strM43222a = m43222a("f/2/ejc/", str, false);
            if (TextUtils.isEmpty(strM43222a)) {
                return false;
            }
            try {
                return !new JSONObject(strM43222a).has("err_code");
            } catch (Throwable th2) {
                C8173d.m43262a(th2);
            }
        } catch (Throwable th3) {
            C8173d.m43262a(th3);
        }
        return false;
    }
}
