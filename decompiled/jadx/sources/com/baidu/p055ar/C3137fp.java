package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.libloader.ILibLoaderPlugin;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.fp */
/* JADX INFO: loaded from: classes.dex */
public class C3137fp extends C3136fo {

    /* JADX INFO: renamed from: tC */
    private String f14918tC;

    /* JADX INFO: renamed from: tD */
    private List<String> f14919tD = new ArrayList();

    /* JADX INFO: renamed from: tE */
    private a f14920tE;

    /* JADX INFO: renamed from: com.baidu.ar.fp$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo13734a(String str, String str2);
    }

    public C3137fp(String str) {
        this.f14918tC = str;
    }

    /* JADX INFO: renamed from: aH */
    private void m13732aH(String str) {
        try {
            System.load(str);
        } catch (Throwable th2) {
            if (this.f14920tE != null) {
                this.f14920tE.mo13734a(str, th2.getMessage());
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13733a(a aVar) {
        this.f14920tE = aVar;
    }

    @Override // com.baidu.p055ar.C3136fo, com.baidu.p055ar.libloader.ILibLoader
    public /* bridge */ /* synthetic */ void load(Context context, ILibLoader.InterfaceC3296b interfaceC3296b) {
        super.load(context, interfaceC3296b);
    }

    @Override // com.baidu.p055ar.C3136fo, com.baidu.p055ar.libloader.ILibLoader
    public /* bridge */ /* synthetic */ void prepareCaseRes(ARType aRType, String str, String str2, ILibLoader.InterfaceC3295a interfaceC3295a) {
        super.prepareCaseRes(aRType, str, str2, interfaceC3295a);
    }

    @Override // com.baidu.p055ar.C3136fo, com.baidu.p055ar.libloader.ILibLoader
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.baidu.p055ar.C3136fo, com.baidu.p055ar.libloader.ILibLoader
    public void require(String str) {
        C3264kf.m14466u("LocalWithPathLibLoader", "require libName = " + str);
        try {
            super.require(str);
            if (this.f14919tD.contains(str)) {
                return;
            }
            this.f14919tD.add(str);
        } catch (Throwable th2) {
            if (!TextUtils.isEmpty(this.f14918tC)) {
                File file = new File(this.f14918tC, "lib" + str + ".so");
                if (file.exists()) {
                    m13732aH(file.getAbsolutePath());
                    if (this.f14919tD.contains(str)) {
                        return;
                    }
                    this.f14919tD.add(str);
                    return;
                }
            }
            throw th2;
        }
    }

    @Override // com.baidu.p055ar.C3136fo, com.baidu.p055ar.libloader.ILibLoader
    public /* bridge */ /* synthetic */ void setLibLoadPlugin(ILibLoaderPlugin iLibLoaderPlugin) {
        super.setLibLoadPlugin(iLibLoaderPlugin);
    }

    @Override // com.baidu.p055ar.C3136fo, com.baidu.p055ar.libloader.ILibLoader
    public void setLibReadyListener(String str, ILibLoader.InterfaceC3297c interfaceC3297c) {
        if (interfaceC3297c == null || !this.f14919tD.contains(str)) {
            super.setLibReadyListener(str, interfaceC3297c);
        } else {
            interfaceC3297c.onReady();
        }
    }
}
