package com.baidu.location.p071c;

import com.efs.sdk.base.core.util.NetworkUtil;

/* JADX INFO: renamed from: com.baidu.location.c.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3712b {
    /* JADX INFO: renamed from: a */
    public static String m16220a(int i10) {
        if (C3718f.m16318a().m16362l()) {
            return "WIFI";
        }
        switch (i10) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
    }
}
