package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.libloader.ILibLoaderPlugin;

/* JADX INFO: renamed from: com.baidu.ar.fo */
/* JADX INFO: loaded from: classes.dex */
class C3136fo implements ILibLoader {

    /* JADX INFO: renamed from: tA */
    private boolean f14916tA = false;

    /* JADX INFO: renamed from: tB */
    private C3138fq f14917tB = new C3138fq();

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void load(Context context, ILibLoader.InterfaceC3296b interfaceC3296b) {
        this.f14916tA = true;
        this.f14917tB.m13739eh();
        this.f14917tB.clearAll();
        if (interfaceC3296b != null) {
            interfaceC3296b.onSuccess();
        }
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void prepareCaseRes(ARType aRType, String str, String str2, ILibLoader.InterfaceC3295a interfaceC3295a) {
        if (interfaceC3295a != null) {
            interfaceC3295a.mo13281a(aRType, str, str2);
        }
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void release() {
        C3138fq c3138fq = this.f14917tB;
        if (c3138fq != null) {
            c3138fq.clearAll();
        }
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void require(String str) {
        System.loadLibrary(str);
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void setLibLoadPlugin(ILibLoaderPlugin iLibLoaderPlugin) {
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void setLibReadyListener(String str, ILibLoader.InterfaceC3297c interfaceC3297c) {
        if (interfaceC3297c != null) {
            if (this.f14916tA) {
                interfaceC3297c.onReady();
            } else {
                this.f14917tB.m13736a(str, interfaceC3297c);
            }
        }
    }
}
