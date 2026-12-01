package com.baidu.mshield.p114x6.p117d;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p092d.C4135a;
import com.baidu.mshield.p088b.p092d.C4137c;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.p114x6.p119f.C4225h;
import com.baidu.mshield.utility.C4164c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x6.d.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4208a extends C4135a {

    /* JADX INFO: renamed from: c */
    public C4209b f20875c;

    public C4208a(Context context, Handler handler) {
        super(context, handler);
        this.f20665b = context;
        this.f20875c = C4209b.m18567a(context);
    }

    /* JADX INFO: renamed from: a */
    public String m18564a(String str) {
        try {
            C4204b c4204b = new C4204b(this.f20665b);
            try {
                try {
                    try {
                        String strM18655a = C4225h.m18655a(16);
                        String strM18571c = this.f20875c.m18571c(strM18655a);
                        if (TextUtils.isEmpty(strM18571c)) {
                            return "";
                        }
                        String strM17970a = m17970a(strM18571c, C4225h.m18657b(AbstractC4128c.m17942a(str.getBytes()), strM18655a.getBytes()));
                        C4134a.m17965a("getCheckZipResponse:" + strM17970a);
                        if (TextUtils.isEmpty(strM17970a)) {
                            return "";
                        }
                        c4204b.m18496j("");
                        c4204b.m18454a(0);
                        c4204b.m18525w("");
                        c4204b.m18492i(0);
                        c4204b.m18527x("");
                        c4204b.m18504m(1);
                        try {
                            JSONObject jSONObject = new JSONObject(strM17970a);
                            String string = jSONObject.getString("data");
                            C4134a.m17965a("dataStr:" + string);
                            String string2 = jSONObject.getString("skey");
                            if (string != null && string2 != null) {
                                String str2 = new String(C4225h.m18656a(Base64.decode(string, 0), C4225h.m18658c(Base64.decode(string2.getBytes(), 0), C4146e.m18016a(C4164c.m18212b(this.f20665b)).getBytes())));
                                C4134a.m17965a("dataDecrypt:".concat(str2));
                                return str2;
                            }
                            return "";
                        } catch (Throwable th2) {
                            C4223f.m18642b(th2);
                            if (c4204b.m18441F() == 0) {
                                c4204b.m18472d(-3);
                            }
                            return "";
                        }
                    } catch (C4137c unused) {
                        C4134a.m17965a("getCheckZipResponse:NetworkErrorWrongResponseCodeException");
                        if (c4204b.m18441F() == 0) {
                            c4204b.m18472d(-3);
                        }
                        return "";
                    }
                } catch (Throwable th3) {
                    C4223f.m18642b(th3);
                    return "";
                }
            } catch (InterruptedException e10) {
                c4204b.m18504m(0);
                C4223f.m18642b(e10);
                return "";
            }
        } catch (Throwable th4) {
            C4223f.m18642b(th4);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m18565b(String str) {
        try {
            try {
                String strM18655a = C4225h.m18655a(16);
                String strM18569a = this.f20875c.m18569a(strM18655a);
                if (TextUtils.isEmpty(strM18569a)) {
                    return "";
                }
                String strM17970a = m17970a(strM18569a, C4225h.m18657b(AbstractC4128c.m17942a(str.getBytes()), strM18655a.getBytes()));
                C4134a.m17965a("getBdid:" + strM17970a);
                if (TextUtils.isEmpty(strM17970a)) {
                    return "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(strM17970a);
                    String string = jSONObject.getString("data");
                    C4134a.m17965a("dataStr:" + string);
                    String string2 = jSONObject.getString("skey");
                    if (string != null && string2 != null) {
                        String str2 = new String(C4225h.m18656a(Base64.decode(string, 0), C4225h.m18658c(Base64.decode(string2.getBytes(), 0), C4146e.m18016a(C4164c.m18212b(this.f20665b)).getBytes())));
                        C4134a.m17965a("dataDecrypt:".concat(str2));
                        return str2;
                    }
                } catch (Throwable th2) {
                    C4223f.m18642b(th2);
                    return "";
                }
                return "";
            } catch (Throwable th3) {
                C4223f.m18642b(th3);
                return "";
            }
        } catch (Throwable th4) {
            C4223f.m18642b(th4);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m18566c(String str) {
        String strM17970a;
        try {
            try {
                String strM18655a = C4225h.m18655a(16);
                String strM18570b = this.f20875c.m18570b(strM18655a);
                if (TextUtils.isEmpty(strM18570b)) {
                    return "";
                }
                byte[] bArrM18657b = C4225h.m18657b(AbstractC4128c.m17942a(str.getBytes()), strM18655a.getBytes());
                C4134a.m17965a("getCharacter:" + strM18570b);
                strM17970a = m17970a(strM18570b, bArrM18657b);
                C4134a.m17965a("getCharacter resp:" + strM17970a);
                if (TextUtils.isEmpty(strM17970a)) {
                    return "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(strM17970a);
                    String strOptString = jSONObject.optString("skey");
                    String str2 = new String(C4225h.m18656a(Base64.decode(jSONObject.optString("data").getBytes(), 0), C4225h.m18658c(Base64.decode(strOptString.getBytes(), 0), C4146e.m18016a(C4164c.m18212b(this.f20665b)).getBytes())));
                    if (TextUtils.isEmpty(str2)) {
                        return "";
                    }
                    C4134a.m17965a("getCharacter sdata:".concat(str2));
                    return str2;
                } catch (Throwable th2) {
                    C4223f.m18642b(th2);
                    return "";
                }
            } catch (Throwable th3) {
                C4223f.m18642b(th3);
                strM17970a = "";
            }
        } catch (Throwable th4) {
            C4223f.m18642b(th4);
            return "";
        }
    }
}
