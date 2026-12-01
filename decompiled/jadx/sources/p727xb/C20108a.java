package p727xb;

import com.baidu.p055ar.util.SystemInfoUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: xb.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C20108a {
    /* JADX INFO: renamed from: a */
    public static byte[] m95330a(byte[] bArr) {
        return C15703m0.f83822a >= 27 ? bArr : C15703m0.m80631h0(m95332c(C15703m0.m80575A(bArr)));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m95331b(byte[] bArr) {
        if (C15703m0.f83822a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C15703m0.m80575A(bArr));
            StringBuilder sb2 = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (i10 != 0) {
                    sb2.append(SystemInfoUtil.COMMA);
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                sb2.append("{\"k\":\"");
                sb2.append(m95333d(jSONObject2.getString("k")));
                sb2.append("\",\"kid\":\"");
                sb2.append(m95333d(jSONObject2.getString("kid")));
                sb2.append("\",\"kty\":\"");
                sb2.append(jSONObject2.getString("kty"));
                sb2.append("\"}");
            }
            sb2.append("]}");
            return C15703m0.m80631h0(sb2.toString());
        } catch (JSONException e10) {
            String strValueOf = String.valueOf(C15703m0.m80575A(bArr));
            C15710s.m80712d("ClearKeyUtil", strValueOf.length() != 0 ? "Failed to adjust response data: ".concat(strValueOf) : new String("Failed to adjust response data: "), e10);
            return bArr;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m95332c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* JADX INFO: renamed from: d */
    public static String m95333d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
