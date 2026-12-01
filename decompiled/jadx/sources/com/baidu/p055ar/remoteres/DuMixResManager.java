package com.baidu.p055ar.remoteres;

import android.content.Context;
import com.baidu.p055ar.ARType;
import com.baidu.p055ar.C3135fn;
import com.baidu.p055ar.C3137fp;
import com.baidu.p055ar.C3201hz;
import com.baidu.p055ar.C3206id;
import com.baidu.p055ar.C3207ie;
import com.baidu.p055ar.C3208if;
import com.baidu.p055ar.C3265kg;
import com.baidu.p055ar.C3271km;
import com.baidu.p055ar.C3280kv;
import com.baidu.p055ar.DuMixController;
import com.baidu.p055ar.InterfaceC3204ib;
import com.baidu.p055ar.bean.DuMixARConfig;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DuMixResManager extends C3201hz implements InterfaceC3204ib {
    private static final String TAG = "DuMixResManager";
    private static final boolean USE_LOCAL_LIB = false;
    private static boolean sAREngienDownload;
    private static final Map<ARType, String> sProcessorMap;
    private File mLibDir;
    private C3206id mMainResProc;
    private File mModelDir;
    private final Map<ARType, IDuMixResProcessor> mProcessorInstances = new HashMap();
    private boolean mIsCheckError = false;

    static {
        HashMap map = new HashMap();
        sProcessorMap = map;
        sAREngienDownload = false;
        map.put(ARType.ON_DEVICE_IR, OnDeviceIRResProcessor.class.getName());
        map.put(ARType.CLOUD_IR, CloudIRResProcessor.class.getName());
        map.put(ARType.FACE, FaceResProcessor.class.getName());
    }

    public DuMixResManager(Context context) {
        this.mContext = context.getApplicationContext();
        this.mLibDir = new File(DuMixController.getSoDownLoadDir(context));
        this.mModelDir = new File(this.mLibDir, "res");
        if (!C3135fn.isRegistered()) {
            C3135fn.m13729a(new C3137fp(this.mLibDir.getAbsolutePath()));
        }
        checkResSdkVersion(context);
        C3271km.m14483d(this.mLibDir);
        C3271km.m14483d(this.mModelDir);
        this.mDownloader = new C3207ie(context.getApplicationContext(), this.mLibDir);
        checkNewVersion();
    }

    private void checkNewVersion() {
        Map<ARType, String> map = sProcessorMap;
        int i10 = 1;
        String[] strArr = new String[map.size() + 1];
        strArr[0] = getMainResProcessor().getBusinessTag();
        Iterator<Map.Entry<ARType, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            strArr[i10] = getResProcessor(it.next().getKey()).getBusinessTag();
            i10++;
        }
        this.mIsCheckError = false;
        this.mDownloader.setErrorCallback(new ICallbackWith<String>() { // from class: com.baidu.ar.remoteres.DuMixResManager.5
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public void run(String str) {
                DuMixResManager.this.mIsCheckError = true;
                DuMixResManager duMixResManager = DuMixResManager.this;
                ICallbackWith<IDuMixResLoadTask> iCallbackWith = duMixResManager.mErrorCallback;
                if (iCallbackWith != null) {
                    iCallbackWith.run(duMixResManager.makeErrorObj(str));
                }
            }
        });
        this.mDownloader.m14116a(strArr, new ICallbackWith<Map<String, String>>() { // from class: com.baidu.ar.remoteres.DuMixResManager.6
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void run(Map<String, String> map2) {
                DuMixResManager.this.mIsCheckError = false;
                if (map2 != null) {
                    DuMixResManager.this.mBusinessResUrls.putAll(map2);
                }
                DuMixResManager duMixResManager = DuMixResManager.this;
                duMixResManager.mIsChecked = true;
                duMixResManager.executeReadyTask();
            }
        });
    }

    private void checkResSdkVersion(Context context) {
        C3208if c3208ifM14122i = C3208if.m14122i(context);
        if (c3208ifM14122i == null || c3208ifM14122i.m14124fQ() == C3265kg.getVersionCode()) {
            if (c3208ifM14122i == null) {
                c3208ifM14122i = C3208if.m14121fP();
            }
            this.mResVersion = c3208ifM14122i;
        } else {
            C3271km.m14477a(this.mLibDir, true);
            C3271km.m14477a(this.mModelDir, true);
            this.mResVersion = C3208if.m14121fP();
        }
    }

    private C3206id getMainResProcessor() {
        if (this.mMainResProc == null) {
            this.mMainResProc = new C3206id();
        }
        return this.mMainResProc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadRes(final IDuMixResProcessor iDuMixResProcessor, final DuMixController duMixController, final ICallback iCallback) {
        if (this.mContext == null) {
            return;
        }
        if (iDuMixResProcessor != null && !this.mIsChecked) {
            onReady(new Runnable() { // from class: com.baidu.ar.remoteres.DuMixResManager.2
                @Override // java.lang.Runnable
                public void run() {
                    DuMixResManager.this.loadRes(iDuMixResProcessor, duMixController, iCallback);
                }
            });
            if (this.mIsCheckError) {
                checkNewVersion();
                return;
            }
            return;
        }
        if (iDuMixResProcessor == null || iDuMixResProcessor.isLoaded() || (!isModHasNewVersion(iDuMixResProcessor.getBusinessTag()) && iDuMixResProcessor.isReady(this.mLibDir, this.mModelDir) && iDuMixResProcessor.load(duMixController, this.mLibDir, this.mModelDir))) {
            notifySuccess(iCallback);
        } else {
            doDownloadRes(iDuMixResProcessor.getBusinessTag(), new ICallback() { // from class: com.baidu.ar.remoteres.DuMixResManager.3
                @Override // com.baidu.p055ar.callback.ICallback
                public void run() {
                    DuMixResManager.this.updateModResVersion(iDuMixResProcessor);
                    boolean zLoad = iDuMixResProcessor.load(duMixController, DuMixResManager.this.mLibDir, DuMixResManager.this.mModelDir);
                    DuMixResManager duMixResManager = DuMixResManager.this;
                    if (zLoad) {
                        duMixResManager.notifySuccess(iCallback);
                        return;
                    }
                    ICallbackWith<IDuMixResLoadTask> iCallbackWith = duMixResManager.mErrorCallback;
                    if (iCallbackWith != null) {
                        iCallbackWith.run(duMixResManager.makeErrorObj("load case res fail"));
                    }
                }
            }, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifySuccess(final ICallback iCallback) {
        if (iCallback == null || this.mContext == null) {
            return;
        }
        C3280kv.runOnUiThread(new Runnable() { // from class: com.baidu.ar.remoteres.DuMixResManager.4
            @Override // java.lang.Runnable
            public void run() {
                ICallback iCallback2 = iCallback;
                if (iCallback2 == null || DuMixResManager.this.mContext == null) {
                    return;
                }
                iCallback2.run();
            }
        });
    }

    public static void setAREngienDownload(boolean z10) {
        sAREngienDownload = z10;
    }

    @Override // com.baidu.p055ar.InterfaceC3204ib
    public void downloadARRes(ARType aRType, final ICallback iCallback) {
        final IDuMixResProcessor resProcessor = getResProcessor(aRType);
        if (resProcessor != null) {
            onReady(new Runnable() { // from class: com.baidu.ar.remoteres.DuMixResManager.1
                @Override // java.lang.Runnable
                public void run() {
                    if (DuMixResManager.this.isModHasNewVersion(resProcessor.getBusinessTag()) || !resProcessor.isReady(DuMixResManager.this.mLibDir, DuMixResManager.this.mModelDir)) {
                        DuMixResManager.this.doDownloadRes(resProcessor.getBusinessTag(), new ICallback() { // from class: com.baidu.ar.remoteres.DuMixResManager.1.1
                            @Override // com.baidu.p055ar.callback.ICallback
                            public void run() {
                                RunnableC34651 runnableC34651 = RunnableC34651.this;
                                DuMixResManager.this.updateModResVersion(resProcessor);
                                ICallback iCallback2 = iCallback;
                                if (iCallback2 != null) {
                                    iCallback2.run();
                                }
                            }
                        }, null);
                        return;
                    }
                    ICallback iCallback2 = iCallback;
                    if (iCallback2 != null) {
                        iCallback2.run();
                    }
                }
            });
        } else if (iCallback != null) {
            iCallback.run();
        }
    }

    public String getLibRoot() {
        return this.mLibDir.getAbsolutePath();
    }

    public String getModelRoot() {
        return this.mModelDir.getAbsolutePath();
    }

    public IDuMixResProcessor getResProcessor(ARType aRType) {
        if (aRType == null) {
            aRType = DuMixARConfig.getAipAppId().equals("6") ? ARType.IMU : ARType.FACE;
        }
        if (this.mProcessorInstances.containsKey(aRType)) {
            return this.mProcessorInstances.get(aRType);
        }
        Map<ARType, String> map = sProcessorMap;
        if (map.containsKey(aRType)) {
            try {
                IDuMixResProcessor iDuMixResProcessor = (IDuMixResProcessor) Class.forName(map.get(aRType)).newInstance();
                this.mProcessorInstances.put(aRType, iDuMixResProcessor);
                return iDuMixResProcessor;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean isARResReady(ARType aRType) {
        IDuMixResProcessor resProcessor = getResProcessor(aRType);
        if (resProcessor != null) {
            return !isModHasNewVersion(resProcessor.getBusinessTag()) && resProcessor.isReady(this.mLibDir, this.mModelDir);
        }
        return true;
    }

    public boolean load(ARType aRType) {
        if (!isARResReady(aRType)) {
            return false;
        }
        String modelRoot = getModelRoot();
        String libRoot = getLibRoot();
        return getResProcessor(aRType).load(null, new File(libRoot), new File(modelRoot));
    }

    public void loadARRes(ARType aRType, DuMixController duMixController, ICallback iCallback) {
        loadRes(getResProcessor(aRType), duMixController, iCallback);
    }

    public void loadMainLib(ICallback iCallback) {
        C3206id mainResProcessor = getMainResProcessor();
        mainResProcessor.m14106P(sAREngienDownload);
        loadRes(mainResProcessor, null, iCallback);
    }

    public void prepareMainRes(DuMixController duMixController) {
        getMainResProcessor().m14107b(duMixController, this.mModelDir);
    }

    public void release() {
        onRelease();
    }

    @Override // com.baidu.p055ar.InterfaceC3204ib
    public void setErrorCallback(ICallbackWith<IDuMixResLoadTask> iCallbackWith) {
        this.mErrorCallback = iCallbackWith;
    }
}
