package com.baidu.p055ar.remoteres;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.ARType;
import com.baidu.p055ar.C3138fq;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3280kv;
import com.baidu.p055ar.DuMixController;
import com.baidu.p055ar.DuMixErrorType;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.ICancellable;
import com.baidu.p055ar.content.IARCaseInfo;
import com.baidu.p055ar.content.IRequestCallback;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.libloader.ILibLoaderPlugin;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RemoteResLoader implements ILibLoader {

    /* JADX INFO: renamed from: tB */
    private C3138fq f16084tB;

    /* JADX INFO: renamed from: tC */
    private String f16085tC;

    /* JADX INFO: renamed from: xW */
    private DuMixResManager f16086xW;

    /* JADX INFO: renamed from: xX */
    private DuMixController f16087xX;

    /* JADX INFO: renamed from: xY */
    private boolean f16088xY = false;

    /* JADX INFO: renamed from: xZ */
    private final Map<String, Integer> f16089xZ;

    /* JADX INFO: renamed from: ya */
    private ILibLoaderPlugin f16090ya;

    /* JADX INFO: renamed from: yb */
    private ICancellable f16091yb;

    public RemoteResLoader(DuMixController duMixController, String str) {
        HashMap map = new HashMap();
        this.f16089xZ = map;
        this.f16085tC = str;
        map.clear();
        this.f16084tB = new C3138fq();
        this.f16087xX = duMixController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15140a(ILibLoader.InterfaceC3296b interfaceC3296b) {
        DuMixResManager duMixResManager = this.f16086xW;
        if (duMixResManager == null) {
            return;
        }
        this.f16088xY = true;
        duMixResManager.setErrorCallback(null);
        try {
            require("dumixar");
            DuMixController duMixController = this.f16087xX;
            if (duMixController != null) {
                this.f16086xW.prepareMainRes(duMixController);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            if (interfaceC3296b != null) {
                interfaceC3296b.mo13805a(DuMixErrorType.LibraryError, new Exception(th2.getMessage()));
            }
        }
    }

    /* JADX INFO: renamed from: bw */
    private void m15144bw(final String str) {
        C3280kv.runOnUiThread(new Runnable() { // from class: com.baidu.ar.remoteres.RemoteResLoader.4
            @Override // java.lang.Runnable
            public void run() {
                RemoteResLoader.this.f16084tB.m13738aJ(str);
                RemoteResLoader.this.f16084tB.m13737aI(str);
            }
        });
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void load(final Context context, final ILibLoader.InterfaceC3296b interfaceC3296b) {
        ILibLoaderPlugin iLibLoaderPlugin = this.f16090ya;
        if (iLibLoaderPlugin != null) {
            iLibLoaderPlugin.onBeforeLoad(new ICallback() { // from class: com.baidu.ar.remoteres.RemoteResLoader.1
                @Override // com.baidu.p055ar.callback.ICallback
                public void run() {
                    RemoteResLoader.this.m15139a(context, interfaceC3296b);
                }
            });
        } else {
            m15139a(context, interfaceC3296b);
        }
    }

    public void loadCaseAndRes(final ARType aRType, final String str, final ILibLoader.InterfaceC3295a interfaceC3295a) {
        DuMixController duMixController = this.f16087xX;
        if (duMixController == null || duMixController.getContentPlatform() == null) {
            interfaceC3295a.mo13281a(aRType, null, str);
            return;
        }
        ICancellable iCancellable = this.f16091yb;
        if (iCancellable != null) {
            iCancellable.cancel();
        }
        final int[] iArr = {2, 0};
        final String[] strArr = new String[1];
        this.f16091yb = this.f16087xX.getContentPlatform().downloadCase(str, new IRequestCallback<IARCaseInfo>() { // from class: com.baidu.ar.remoteres.RemoteResLoader.6
            @Override // com.baidu.p055ar.content.IRequestCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResponse(IARCaseInfo iARCaseInfo) {
                ILibLoader.InterfaceC3295a interfaceC3295a2;
                RemoteResLoader.this.f16091yb = null;
                if (iARCaseInfo == null || iARCaseInfo.getCaseBundleInfo() == null) {
                    return;
                }
                int[] iArr2 = iArr;
                iArr2[1] = iArr2[1] + 1;
                strArr[0] = new File(iARCaseInfo.getCaseBundleInfo().caseDir).getParent();
                int[] iArr3 = iArr;
                if (iArr3[1] < iArr3[0] || (interfaceC3295a2 = interfaceC3295a) == null) {
                    return;
                }
                interfaceC3295a2.mo13281a(aRType, strArr[0], str);
            }

            @Override // com.baidu.p055ar.content.IRequestCallback
            public void onFail(int i10, String str2) {
                RemoteResLoader.this.f16091yb = null;
                ILibLoader.InterfaceC3295a interfaceC3295a2 = interfaceC3295a;
                if (interfaceC3295a2 != null) {
                    interfaceC3295a2.mo13282a(DuMixErrorType.LoadCaseError, str2);
                }
            }
        }, null);
        this.f16086xW.loadARRes(aRType, this.f16087xX, new ICallback() { // from class: com.baidu.ar.remoteres.RemoteResLoader.7
            @Override // com.baidu.p055ar.callback.ICallback
            public void run() {
                ILibLoader.InterfaceC3295a interfaceC3295a2;
                int[] iArr2 = iArr;
                int i10 = iArr2[1] + 1;
                iArr2[1] = i10;
                if (i10 < iArr2[0] || (interfaceC3295a2 = interfaceC3295a) == null) {
                    return;
                }
                interfaceC3295a2.mo13281a(aRType, strArr[0], str);
            }
        });
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void prepareCaseRes(final ARType aRType, final String str, final String str2, final ILibLoader.InterfaceC3295a interfaceC3295a) {
        if (this.f16087xX == null) {
            return;
        }
        if (!TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || aRType == ARType.CLOUD_IR || aRType == ARType.ON_DEVICE_IR) {
            this.f16086xW.loadARRes(aRType, this.f16087xX, new ICallback() { // from class: com.baidu.ar.remoteres.RemoteResLoader.5
                @Override // com.baidu.p055ar.callback.ICallback
                public void run() {
                    ILibLoader.InterfaceC3295a interfaceC3295a2 = interfaceC3295a;
                    if (interfaceC3295a2 != null) {
                        interfaceC3295a2.mo13281a(aRType, str, str2);
                    }
                }
            });
        } else {
            loadCaseAndRes(aRType, str2, interfaceC3295a);
        }
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void release() {
        this.f16090ya = null;
        this.f16091yb = null;
        this.f16087xX = null;
        DuMixResManager duMixResManager = this.f16086xW;
        if (duMixResManager != null) {
            duMixResManager.release();
            this.f16086xW = null;
        }
        this.f16089xZ.clear();
        C3138fq c3138fq = this.f16084tB;
        if (c3138fq != null) {
            c3138fq.clearAll();
        }
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void require(String str) {
        C3264kf.m14466u("RemoteResLoader", "require libName = " + str);
        if (this.f16089xZ.containsKey(str) && this.f16089xZ.get(str).intValue() == 1) {
            return;
        }
        this.f16089xZ.put(str, 0);
        if (TextUtils.isEmpty(this.f16085tC)) {
            return;
        }
        File file = new File(this.f16085tC, "lib" + str + ".so");
        if (file.exists()) {
            try {
                System.load(file.getAbsolutePath());
                this.f16089xZ.put(str, 1);
                m15144bw(str);
            } catch (Throwable th2) {
                C3264kf.m14461cj(th2.getMessage());
            }
        }
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void setLibLoadPlugin(ILibLoaderPlugin iLibLoaderPlugin) {
        this.f16090ya = iLibLoaderPlugin;
    }

    @Override // com.baidu.p055ar.libloader.ILibLoader
    public void setLibReadyListener(String str, ILibLoader.InterfaceC3297c interfaceC3297c) {
        if (interfaceC3297c != null) {
            this.f16084tB.m13736a(str, interfaceC3297c);
            if (this.f16089xZ.containsKey(str) && this.f16089xZ.get(str).intValue() == 1) {
                m15144bw(str);
            } else {
                interfaceC3297c.onError();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15139a(final Context context, final ILibLoader.InterfaceC3296b interfaceC3296b) {
        if (this.f16086xW == null) {
            this.f16086xW = new DuMixResManager(context);
        }
        this.f16086xW.setErrorCallback(new ICallbackWith<IDuMixResLoadTask>() { // from class: com.baidu.ar.remoteres.RemoteResLoader.2
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void run(IDuMixResLoadTask iDuMixResLoadTask) {
                ILibLoader.InterfaceC3296b interfaceC3296b2;
                if ((RemoteResLoader.this.f16090ya != null ? RemoteResLoader.this.f16090ya.processLoadError(new ICallback() { // from class: com.baidu.ar.remoteres.RemoteResLoader.2.1
                    @Override // com.baidu.p055ar.callback.ICallback
                    public void run() {
                        if (RemoteResLoader.this.f16086xW != null) {
                            C34752 c34752 = C34752.this;
                            RemoteResLoader.this.m15139a(context, interfaceC3296b);
                        }
                    }
                }) : false) || (interfaceC3296b2 = interfaceC3296b) == null) {
                    return;
                }
                interfaceC3296b2.mo13805a(DuMixErrorType.LibraryError, new Exception(iDuMixResLoadTask.getError()));
            }
        });
        this.f16086xW.loadMainLib(new ICallback() { // from class: com.baidu.ar.remoteres.RemoteResLoader.3
            @Override // com.baidu.p055ar.callback.ICallback
            public void run() {
                RemoteResLoader.this.m15140a(interfaceC3296b);
            }
        });
    }
}
