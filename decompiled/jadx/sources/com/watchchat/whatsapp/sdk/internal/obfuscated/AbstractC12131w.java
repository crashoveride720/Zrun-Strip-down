package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Locale;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.w */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12131w {
    /* JADX INFO: renamed from: a */
    public static String m66567a(String str) {
        String str2;
        if (str != null) {
            String upperCase = str.replace(SystemInfoUtil.COLON, "").replace("-", "").toUpperCase(Locale.ROOT);
            if (upperCase.matches("[0-9A-F]{12}")) {
                return upperCase;
            }
            str2 = "watch MAC must be 12 hexadecimal characters";
        } else {
            str2 = "watch MAC is required";
        }
        C16412h0.m82600a(str2);
        return null;
    }
}
