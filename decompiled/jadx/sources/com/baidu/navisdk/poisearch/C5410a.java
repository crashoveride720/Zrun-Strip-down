package com.baidu.navisdk.poisearch;

import com.baidu.navisdk.util.common.C7291t0;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.poisearch.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5410a {

    /* JADX INFO: renamed from: b */
    private static final String f26397b = "a";

    /* JADX INFO: renamed from: a */
    private C7291t0 f26398a;

    /* JADX INFO: renamed from: a */
    public void m26004a(C7291t0.b bVar) {
        LogUtil.m37974e(f26397b, "startNewTimer: --> ");
        m26003a();
        C7291t0 c7291t0 = new C7291t0();
        this.f26398a = c7291t0;
        if (bVar != null) {
            c7291t0.m38304a(bVar);
        }
        this.f26398a.m38302a(40);
    }

    /* JADX INFO: renamed from: a */
    public void m26003a() {
        LogUtil.m37974e(f26397b, "cancelTimer: --> ");
        C7291t0 c7291t0 = this.f26398a;
        if (c7291t0 != null) {
            c7291t0.m38301a();
        }
    }
}
