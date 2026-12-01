package com.baidu.navisdk.module.plate;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.plate.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5212d {
    /* JADX INFO: renamed from: a */
    public static String m24699a(int i10, String str) {
        int length;
        EnumC7268i enumC7268i = EnumC7268i.CAR_PLATE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNServiceMultiFlagUtil", "getMultiFlagByIndex: " + i10 + ", " + str);
        }
        if (i10 >= 0) {
            return (!TextUtils.isEmpty(str) && (length = (str.length() - i10) + (-1)) >= 0) ? String.valueOf(str.charAt(length)) : "0";
        }
        C16412h0.m82600a("getMultiFlagByIndex bitIndex can not < 0");
        return null;
    }
}
