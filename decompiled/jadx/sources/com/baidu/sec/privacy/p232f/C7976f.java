package com.baidu.sec.privacy.p232f;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.sec.privacy.p229d.C7965a;
import com.baidu.sec.privacy.p230e.p231d.InterfaceC7970a;

/* JADX INFO: renamed from: com.baidu.sec.privacy.f.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7976f {
    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    /* JADX INFO: renamed from: a */
    public static String m42811a(Context context, int i10, String str, boolean z10, InterfaceC7970a<String> interfaceC7970a, Object... objArr) {
        boolean z11;
        if (i10 == 64) {
            try {
                if (C7965a.m42701b()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            } catch (Throwable th2) {
                C7973c.m42769a(th2);
                return "";
            }
        } else {
            z11 = true;
        }
        if (z11 && !C7965a.m42702b(i10)) {
            return "";
        }
        String str2 = i10 + "";
        if (!TextUtils.isEmpty(str)) {
            str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
        }
        if (m42815a(str2)) {
            if (!(z11 ? m42816b(context, i10) : true)) {
                if (!C7965a.m42697a(str2)) {
                    return m42813a(context, z10);
                }
                String strM42694a = C7965a.m42694a(str2, "");
                return TextUtils.isEmpty(strM42694a) ? m42813a(context, z10) : strM42694a;
            }
            String strMo42739a = interfaceC7970a.mo42739a(str, objArr);
            if (TextUtils.isEmpty(strMo42739a)) {
                return C7965a.m42697a(str2) ? C7965a.m42694a(str2, "") : "";
            }
            C7965a.m42700b(str2, strMo42739a);
            return strMo42739a;
        }
        if (C7965a.m42697a(str2)) {
            String strM42694a2 = C7965a.m42694a(str2, "");
            if (!TextUtils.isEmpty(strM42694a2)) {
                return strM42694a2;
            }
        }
        if (!(z11 ? m42816b(context, i10) : true)) {
            return m42813a(context, z10);
        }
        String strMo42739a2 = interfaceC7970a.mo42739a(str, objArr);
        if (!TextUtils.isEmpty(strMo42739a2)) {
            C7965a.m42700b(str2, strMo42739a2);
        }
        return strMo42739a2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m42816b(Context context, int i10) {
        if (C7965a.m42696a(i10)) {
            return true;
        }
        return C7973c.m42774d(context);
    }

    /* JADX INFO: renamed from: a */
    public static int m42809a(Context context, int i10, String str, int i11, boolean z10, InterfaceC7970a<Integer> interfaceC7970a, Object... objArr) {
        int iM42692a;
        try {
            if (C7965a.m42702b(i10)) {
                String str2 = i10 + "";
                if (!TextUtils.isEmpty(str)) {
                    str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
                }
                if (!m42815a(str2)) {
                    if (C7965a.m42697a(str2) && (iM42692a = C7965a.m42692a(str2, i11)) != i11) {
                        return iM42692a;
                    }
                    if (m42816b(context, i10)) {
                        int iIntValue = interfaceC7970a.mo42739a(str, objArr).intValue();
                        if (iIntValue != i11) {
                            C7965a.m42699b(str2, iIntValue);
                        }
                        return iIntValue;
                    }
                    return m42810a(context, i11, z10);
                }
                if (m42816b(context, i10)) {
                    int iIntValue2 = interfaceC7970a.mo42739a(str, objArr).intValue();
                    if (iIntValue2 == i11) {
                        if (C7965a.m42697a(str2)) {
                            return C7965a.m42692a(str2, i11);
                        }
                    } else {
                        C7965a.m42699b(str2, iIntValue2);
                        return iIntValue2;
                    }
                } else {
                    if (C7965a.m42697a(str2)) {
                        int iM42692a2 = C7965a.m42692a(str2, i11);
                        return iM42692a2 == i11 ? m42810a(context, i11, z10) : iM42692a2;
                    }
                    return m42810a(context, i11, z10);
                }
            }
            return i11;
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return i11;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42814a(Context context, int i10) {
        if (C7965a.m42702b(i10)) {
            return m42816b(context, i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m42812a(Context context, int i10, boolean z10, InterfaceC7970a<String> interfaceC7970a, Object... objArr) {
        return m42811a(context, i10, null, z10, interfaceC7970a, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42815a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("la_in");
        return System.currentTimeMillis() - C7965a.m42693a(sb2.toString(), 0L) >= 86400000;
    }

    /* JADX INFO: renamed from: a */
    public static String m42813a(Context context, boolean z10) {
        if (z10) {
            return !C7973c.m42773c(context) ? "-1000" : "-1001";
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static int m42810a(Context context, int i10, boolean z10) {
        if (z10) {
            return !C7973c.m42773c(context) ? -1000 : -1001;
        }
        return i10;
    }
}
