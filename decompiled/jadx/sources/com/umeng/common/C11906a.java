package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: renamed from: com.umeng.common.a */
/* JADX INFO: loaded from: classes4.dex */
public class C11906a {

    /* JADX INFO: renamed from: a */
    private static String f67897a = null;

    /* JADX INFO: renamed from: b */
    private static final String f67898b = "umeng+";

    /* JADX INFO: renamed from: c */
    private static final String f67899c = "ek__id";

    /* JADX INFO: renamed from: d */
    private static final String f67900d = "ek_key";

    /* JADX INFO: renamed from: e */
    private static String f67901e = "";

    /* JADX INFO: renamed from: f */
    private static final String f67902f = C11791bd.m64668b().m64671b(C11791bd.f66941n);

    /* JADX INFO: renamed from: g */
    private static String f67903g = "";

    /* JADX INFO: renamed from: h */
    private static C11906a f67904h;

    private C11906a() {
    }

    /* JADX INFO: renamed from: c */
    private String m65323c(String str) {
        String string = "";
        try {
            String strSubstring = str.substring(1, 9);
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < strSubstring.length(); i10++) {
                char cCharAt = strSubstring.charAt(i10);
                if (!Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                } else if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                    sb2.append(0);
                } else {
                    sb2.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                }
            }
            string = sb2.toString();
            return string + new StringBuilder(string).reverse().toString();
        } catch (Throwable unused) {
            return string;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65325a(Context context) {
        try {
            if (TextUtils.isEmpty(f67897a)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(context, f67899c);
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    f67901e = m65323c(multiProcessSP);
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>> primaryKey: " + f67901e);
                }
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f67902f, 0);
                if (sharedPreferences != null) {
                    f67903g = sharedPreferences.getString(f67899c, null);
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 子进程备份秘钥：主进程key: " + f67903g);
                }
                f67897a = m65323c(UMUtils.genId());
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>> 正式秘钥：key: " + f67897a);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public String m65326b(String str) {
        try {
            return TextUtils.isEmpty(f67897a) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f67897a.getBytes()));
        } catch (Exception unused) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败!");
            String str2 = null;
            if (TextUtils.isEmpty(f67901e)) {
                return null;
            }
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试");
            try {
                String str3 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f67901e.getBytes()));
                try {
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试成功。");
                    return str3;
                } catch (Exception unused2) {
                    str2 = str3;
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试失败。换子进程备份key重试。");
                    try {
                        String str4 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f67903g.getBytes()));
                        try {
                            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试成功。");
                            return str4;
                        } catch (Throwable unused3) {
                            str2 = str4;
                            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试失败。");
                            return str2;
                        }
                    } catch (Throwable unused4) {
                    }
                }
            } catch (Exception unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11906a m65322a() {
        if (f67904h == null) {
            synchronized (C11906a.class) {
                try {
                    if (f67904h == null) {
                        f67904h = new C11906a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f67904h;
    }

    /* JADX INFO: renamed from: a */
    public String m65324a(String str) {
        try {
            return TextUtils.isEmpty(f67897a) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f67897a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }
}
