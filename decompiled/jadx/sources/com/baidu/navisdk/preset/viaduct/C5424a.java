package com.baidu.navisdk.preset.viaduct;

import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.preset.viaduct.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5424a {
    /* JADX INFO: renamed from: a */
    public static int[] m26114a() {
        int[] iArrM21090u = C4666b.m21090u();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("HwViaductManager", "getNavigationContextState state:" + Arrays.toString(iArrM21090u));
        }
        return iArrM21090u;
    }
}
