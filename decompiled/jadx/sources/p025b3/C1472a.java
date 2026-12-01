package p025b3;

import android.os.Build;
import com.baidu.p055ar.util.SystemInfoUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: b3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1472a {
    /* JADX INFO: renamed from: a */
    public static byte[] m7811a(byte[] bArr) {
        return Build.VERSION.SDK_INT >= 27 ? bArr : C18643w0.m90439o0(m7813c(C18643w0.m90360F(bArr)));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m7812b(byte[] bArr) {
        if (Build.VERSION.SDK_INT >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C18643w0.m90360F(bArr));
            StringBuilder sb2 = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (i10 != 0) {
                    sb2.append(SystemInfoUtil.COMMA);
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                sb2.append("{\"k\":\"");
                sb2.append(m7814d(jSONObject2.getString("k")));
                sb2.append("\",\"kid\":\"");
                sb2.append(m7814d(jSONObject2.getString("kid")));
                sb2.append("\",\"kty\":\"");
                sb2.append(jSONObject2.getString("kty"));
                sb2.append("\"}");
            }
            sb2.append("]}");
            return C18643w0.m90439o0(sb2.toString());
        } catch (JSONException e10) {
            C18642w.m90340e("ClearKeyUtil", "Failed to adjust response data: " + C18643w0.m90360F(bArr), e10);
            return bArr;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m7813c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* JADX INFO: renamed from: d */
    public static String m7814d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
