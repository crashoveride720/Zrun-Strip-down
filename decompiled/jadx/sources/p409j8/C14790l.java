package p409j8;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: j8.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C14790l {
    /* JADX INFO: renamed from: a */
    public static String m76658a(String str) {
        return m76659b(str, 4);
    }

    /* JADX INFO: renamed from: b */
    public static String m76659b(String str, int i10) {
        try {
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt == '{') {
                    return new JSONObject(str).toString(i10);
                }
                if (cCharAt == '[') {
                    return new JSONArray(str).toString(i10);
                }
                if (!Character.isWhitespace(cCharAt)) {
                    return str;
                }
            }
            return str;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return str;
        }
    }
}
