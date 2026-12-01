package p278d8;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: d8.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13036m {
    /* JADX INFO: renamed from: a */
    public static String m70204a(String str) {
        return m70205b(str, 4);
    }

    /* JADX INFO: renamed from: b */
    public static String m70205b(String str, int i10) {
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
