package com.baidu.p055ar;

import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: com.baidu.ar.ix */
/* JADX INFO: loaded from: classes.dex */
public class C3228ix implements InterfaceC3219io {

    /* JADX INFO: renamed from: zq */
    private InterfaceC3219io f15290zq;

    public C3228ix() {
        Constructor<?> constructorM14518a = C3276kr.m14518a("com.baidu.ar.statistic.performance.PerformanceStatisticApi", (Class<?>[]) new Class[0]);
        if (constructorM14518a != null) {
            this.f15290zq = (InterfaceC3219io) C3276kr.m14517a(constructorM14518a, new Object[0]);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3219io
    public void onFrameIn() {
        InterfaceC3219io interfaceC3219io = this.f15290zq;
        if (interfaceC3219io != null) {
            interfaceC3219io.onFrameIn();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3219io
    public void onFrameOut() {
        InterfaceC3219io interfaceC3219io = this.f15290zq;
        if (interfaceC3219io != null) {
            interfaceC3219io.onFrameOut();
        }
    }
}
