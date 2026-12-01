package com.baidu.mshield.p114x6.p119f;

import android.text.TextUtils;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4221d {
    /* JADX INFO: renamed from: a */
    public static int m18621a(int i10, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return -1;
            }
            if (jSONArray.length() == 1) {
                return jSONArray.optInt(0);
            }
            if (i10 == 1) {
                return m18622a(jSONArray);
            }
            if (i10 == 2) {
                return m18625d(jSONArray);
            }
            if (i10 == 3) {
                return m18626e(jSONArray);
            }
            if (i10 == 4) {
                return m18623b(jSONArray);
            }
            if (i10 != 5) {
                return -1;
            }
            return m18624c(jSONArray);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m18623b(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i10 = 1; i10 < jSONArray.length(); i10++) {
                        iOptInt <<= jSONArray.optInt(i10);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m18624c(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i10 = 1; i10 < jSONArray.length(); i10++) {
                        iOptInt >>= jSONArray.optInt(i10);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static int m18625d(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i10 = 1; i10 < jSONArray.length(); i10++) {
                        iOptInt |= jSONArray.optInt(i10);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m18626e(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i10 = 1; i10 < jSONArray.length(); i10++) {
                        iOptInt ^= jSONArray.optInt(i10);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m18622a(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i10 = 1; i10 < jSONArray.length(); i10++) {
                        iOptInt &= jSONArray.optInt(i10);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return 0;
    }
}
