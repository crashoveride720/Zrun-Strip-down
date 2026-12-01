package com.artillery.wechat.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;
import p687vo.C19614g0;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Urls {
    private static long endpointRevision;
    public static final Urls INSTANCE = new Urls();
    private static String BASE_URL = "http://q.lizheng.design:8072";
    private static final Object endpointLock = new Object();
    private static volatile String DYNAMICS_HOST_URL = "http://q.lizheng.design:8072";
    public static final String MLC_RELEASE_HTTPS_URL = "https://api.lizheng.design";
    private static String BASE_MLC_URL = MLC_RELEASE_HTTPS_URL;
    public static final String MLC_DEBUG_HTTPS_URL = "https://test-api.lizheng.design";
    private static String BASE_MLC_DEBUG_URL = MLC_DEBUG_HTTPS_URL;

    private Urls() {
    }

    public final long endpointVersion$WeChat_release() {
        long j10;
        synchronized (endpointLock) {
            j10 = endpointRevision;
        }
        return j10;
    }

    public final String getBASE_MLC_DEBUG_URL() {
        return BASE_MLC_DEBUG_URL;
    }

    public final String getBASE_MLC_URL() {
        return BASE_MLC_URL;
    }

    public final String getBASE_URL() {
        return BASE_URL;
    }

    public final String getDYNAMICS_HOST_URL() {
        return DYNAMICS_HOST_URL;
    }

    public final void setBASE_MLC_DEBUG_URL(String str) {
        str.getClass();
        BASE_MLC_DEBUG_URL = str;
    }

    public final void setBASE_MLC_URL(String str) {
        str.getClass();
        BASE_MLC_URL = str;
    }

    public final void setBASE_URL(String str) {
        str.getClass();
        BASE_URL = str;
    }

    public final void setDYNAMICS_HOST_URL(String str) {
        str.getClass();
        synchronized (endpointLock) {
            try {
                if (!C15526s.m79938b(DYNAMICS_HOST_URL, str)) {
                    DYNAMICS_HOST_URL = str;
                    endpointRevision++;
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void updateDynamicsHost(String... strArr) {
        String str;
        String strM93922n1;
        String string;
        strArr.getClass();
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                str = strArr[i10];
                if (str != null && !C19614g0.m93923o0(str)) {
                    break;
                } else {
                    i10++;
                }
            } else {
                str = null;
                break;
            }
        }
        if (str == null || (string = C19614g0.m93920m1(str).toString()) == null || (strM93922n1 = C19614g0.m93922n1(string, '/')) == null) {
            strM93922n1 = C19614g0.m93922n1(BASE_URL, '/');
        }
        setDYNAMICS_HOST_URL(strM93922n1);
    }
}
