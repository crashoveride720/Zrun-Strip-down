package com.baidu.navisdk.util.statistic;

import com.baidu.navisdk.module.statistics.InterfaceC5338b;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.l */
/* JADX INFO: loaded from: classes3.dex */
public class C7399l implements InterfaceC5338b {

    /* JADX INFO: renamed from: c */
    private static final String f35458c = "l";

    /* JADX INFO: renamed from: a */
    private float f35459a;

    /* JADX INFO: renamed from: b */
    private boolean f35460b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public float m38992a(int i10, int i11) {
        if (i11 != 0) {
            return (i10 * 100) / i11;
        }
        return 100.0f;
    }
}
