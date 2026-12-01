package com.baidu.navisdk.module.ugc;

import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.ugc.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5359a {
    /* JADX INFO: renamed from: a */
    public static int m25691a(int i10) {
        switch (i10) {
            case 3104:
                return 85;
            case 3105:
                return 86;
            case 3106:
                return 87;
            case 3107:
                return 88;
            case 3108:
                return 89;
            case 3109:
                return 90;
            case 3110:
                return 91;
            case 3111:
                return 92;
            case 3112:
                return 93;
            case 3113:
                return 94;
            case 3114:
                return 95;
            case 3115:
                return 96;
            default:
                return i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25692b(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("UgcEventType", "isTruckUgcEvent: " + i10);
        }
        switch (i10) {
            case 3104:
            case 3105:
            case 3106:
            case 3107:
            case 3108:
            case 3109:
            case 3110:
            case 3111:
            case 3112:
            case 3113:
            case 3114:
            case 3115:
                return true;
            default:
                return false;
        }
    }
}
