package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.k */
/* JADX INFO: loaded from: classes3.dex */
public class C6967k {
    /* JADX INFO: renamed from: a */
    public static long m36989a(long j10, int i10, String str) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            j10 = m36988a(j10, i10 + i11, str.charAt((length + (-1)) - i11) == '0' ? 0 : 1);
        }
        return j10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m36992b(long j10, int i10, String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = length - 1; i11 >= 0; i11--) {
            sb2.append((((int) j10) >> (i10 + i11)) & 1);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeak", "isCmdSelected cmdStartPos = " + i10 + ", cmdValue = " + str + ", uiModeValue = " + j10);
        }
        return sb2.toString().equals(str);
    }

    /* JADX INFO: renamed from: c */
    public static long m36993c(long j10, int i10) {
        return j10 | ((long) (1 << i10));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36990a(long j10, int i10) {
        return ((j10 >> i10) & 1) == 0;
    }

    /* JADX INFO: renamed from: a */
    public static long m36988a(long j10, int i10, int i11) {
        if (i11 == 0) {
            return m36991b(j10, i10);
        }
        return m36993c(j10, i10);
    }

    /* JADX INFO: renamed from: b */
    public static long m36991b(long j10, int i10) {
        return j10 & ((long) (~(1 << i10)));
    }
}
