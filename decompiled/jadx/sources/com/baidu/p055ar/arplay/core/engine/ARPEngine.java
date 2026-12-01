package com.baidu.p055ar.arplay.core.engine;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import com.baidu.p055ar.C2941ar;
import com.baidu.p055ar.InterfaceC2936am;
import com.baidu.p055ar.arplay.core.engine.engine3d.AbstractARPEngine3D;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPEngine3D;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene;
import com.baidu.p055ar.arplay.core.engine3d.ARPEngine3D;
import com.baidu.p055ar.arplay.core.message.ARPMessage;
import com.baidu.p055ar.arplay.core.renderer.ARPFilter;
import com.baidu.p055ar.arplay.core.renderer.ARPRenderer;
import com.baidu.p055ar.arplay.core.renderer.IARPRenderer;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARPEngine implements InterfaceC2936am {
    private static final String ENGINE_3D_CLASS_NAME = "com.baidu.ar.arplay.core.engine3d.ARPEngine3D";
    private static final String LOWEST_VERSION_KEY = "compatible_version";
    private static final String TAG = "ARPEngine";
    private static ARPEngine self;
    private ARPDataInteraction mARPDataInteraction;
    private AbstractARPEngine3D mARPEngine3D;
    private ARPEngineParams mARPEngineParams;
    private InterfaceC2949a mListener;
    boolean mScenePausedByUser;
    private boolean mIsInitNative = false;
    private volatile boolean mIsEngineCreated = false;
    private boolean mIsPaused = false;
    private ARPContent mARPContent = new ARPContent();
    private ARPFilter mARPFilter = new ARPFilter();
    private ARPRenderer mARPRenderer = new ARPRenderer();

    /* JADX INFO: renamed from: com.baidu.ar.arplay.core.engine.ARPEngine$a */
    public interface InterfaceC2949a {
        /* JADX INFO: renamed from: aQ */
        void m12999aQ();
    }

    private ARPEngine() {
        ARPDataInteraction aRPDataInteraction = new ARPDataInteraction();
        this.mARPDataInteraction = aRPDataInteraction;
        this.mARPContent.registerCaseLoadListener(aRPDataInteraction);
        initEngine3DInstance();
    }

    private boolean createApp(int i10, int i11, int i12, int i13, float f10, String str) {
        C2941ar.m12995b(TAG, "createApp [width*height]: [" + i10 + "*" + i11 + "]");
        boolean zNativeCreateApp = nativeCreateApp(i10, i11, i12, i13, f10, str);
        this.mIsEngineCreated = true;
        ARPContent aRPContent = this.mARPContent;
        if (aRPContent != null) {
            aRPContent.setEngineCreated(this.mIsEngineCreated);
        }
        return zNativeCreateApp;
    }

    public static synchronized ARPEngine getInstance() {
        try {
            if (self == null) {
                self = new ARPEngine();
                C2941ar.m12995b(TAG, "create instance : " + self);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return self;
    }

    private void initEngine3DInstance() {
        try {
            Object objNewInstance = ARPEngine3D.class.newInstance();
            if (objNewInstance instanceof IARPEngine3D) {
                this.mARPEngine3D = (AbstractARPEngine3D) objNewInstance;
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            e10.printStackTrace();
        }
    }

    public static synchronized boolean isEngineCreated() {
        boolean z10;
        try {
            StringBuilder sb2 = new StringBuilder("isEngineCreated : ");
            sb2.append(self);
            sb2.append(" ：");
            ARPEngine aRPEngine = self;
            z10 = false;
            sb2.append(aRPEngine != null && aRPEngine.mIsEngineCreated);
            C2941ar.m12995b(TAG, sb2.toString());
            ARPEngine aRPEngine2 = self;
            if (aRPEngine2 != null && aRPEngine2.mIsEngineCreated) {
                z10 = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return z10;
    }

    private native boolean nativeSetup(Object obj, String str);

    public static synchronized void releaseInstance() {
        try {
            ARPEngine aRPEngine = self;
            if (aRPEngine != null) {
                aRPEngine.destroy();
            }
            C2941ar.m12995b(TAG, "release instance : " + self);
            self = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void addAlgoType(int[] iArr, int i10) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.addAlgoType(iArr, i10);
        }
    }

    public String adjustFilterWithCasePathParam(String str) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter == null) {
            return null;
        }
        aRPFilter.adjustFilterWithCasePathParam(str);
        return null;
    }

    public void adjustFilterWithFloatArrayParam(String str, String str2, float[] fArr, long j10) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            aRPFilter.adjustFilterWithFloatArrayParam(str, str2, fArr, j10);
        }
    }

    public void adjustFilterWithFloatParam(String str, String str2, float f10, long j10) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            aRPFilter.adjustFilterWithFloatParam(str, str2, f10, j10);
        }
    }

    public void adjustFilterWithIntParam(String str, String str2, int i10, long j10) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            aRPFilter.adjustFilterWithIntParam(str, str2, i10, j10);
        }
    }

    public String adjustFilterWithJsonPathParam(String str) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            return aRPFilter.adjustFilterWithJsonPathParam(str);
        }
        return null;
    }

    public void adjustFilterWithStringParam(String str, String str2, String str3, long j10) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            aRPFilter.adjustFilterWithStringParam(str, str2, str3, j10);
        }
    }

    public void clearARMemory() {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.clearARMemory();
        }
    }

    public void clearAlgoCache() {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.clearAlgoCache();
        }
    }

    public boolean createEngine(ARPEngineParams aRPEngineParams) throws Throwable {
        Throwable th2;
        ARPEngine aRPEngine;
        synchronized (this) {
            boolean zCreateApp = false;
            try {
                try {
                    if (aRPEngineParams == null) {
                        return false;
                    }
                    try {
                        this.mARPEngineParams = aRPEngineParams;
                        if (!this.mIsInitNative) {
                            zCreateApp = nativeSetup(new WeakReference(this), "6.0.0");
                            this.mIsInitNative = true;
                        }
                        if (this.mIsEngineCreated) {
                            aRPEngine = this;
                        } else {
                            aRPEngine = this;
                            zCreateApp = aRPEngine.createApp(this.mARPEngineParams.getInputWidth(), this.mARPEngineParams.getInputHeight(), this.mARPEngineParams.getOutputWidth(), this.mARPEngineParams.getOutputHeight(), this.mARPEngineParams.getDensity(), this.mARPEngineParams.getShaderDBPath());
                            ARPDataInteraction aRPDataInteraction = aRPEngine.mARPDataInteraction;
                            if (aRPDataInteraction != null) {
                                aRPDataInteraction.setup();
                            }
                        }
                        AbstractARPEngine3D abstractARPEngine3D = aRPEngine.mARPEngine3D;
                        if (abstractARPEngine3D != null) {
                            abstractARPEngine3D.setIsActiveByARPlayVersionCase(isDriverdByARPVersion());
                        }
                        aRPEngine.mARPContent.setIsFrontCamera(aRPEngine.mARPEngineParams.isIsFrontCamera());
                        return zCreateApp;
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th2 = th5;
                throw th2;
            }
        }
    }

    @Override // com.baidu.p055ar.InterfaceC2937an
    public synchronized void destroy() {
        C2941ar.m12995b(TAG, "destroy");
        ARPRenderer aRPRenderer = this.mARPRenderer;
        if (aRPRenderer != null) {
            aRPRenderer.destroy();
        }
    }

    public synchronized void destroyEngine() {
        try {
            C2941ar.m12995b(TAG, "destroyEngine");
            this.mIsEngineCreated = false;
            ARPFilter aRPFilter = this.mARPFilter;
            if (aRPFilter != null) {
                aRPFilter.destroy();
            }
            ARPContent aRPContent = this.mARPContent;
            if (aRPContent != null) {
                aRPContent.setEngineCreated(this.mIsEngineCreated);
                this.mARPContent.destroy();
            }
            AbstractARPEngine3D abstractARPEngine3D = this.mARPEngine3D;
            if (abstractARPEngine3D != null) {
                abstractARPEngine3D.destroy();
            }
            nativeSetEngineBlendState(0);
            ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
            if (aRPDataInteraction != null) {
                aRPDataInteraction.destroy();
            }
            ARPMessage.getInstance().receiveMsgFromEngine(7, 0, null, 0);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void destroyMockAlgoHandle(long j10) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.destroyMockAlgoHandle(j10);
        }
    }

    public void disableCaseLutTexture() {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            aRPFilter.disableCaseLutTexture();
        }
    }

    public void disableFilterByAuthCode(int i10) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            aRPFilter.disableFilterByAuthCode(i10);
        }
    }

    public IARPRenderer getARPRenderer() {
        return this.mARPRenderer;
    }

    public IARPScene getCurrentScene() {
        AbstractARPEngine3D abstractARPEngine3D;
        if (isEngineCanAccess() && (abstractARPEngine3D = this.mARPEngine3D) != null) {
            return abstractARPEngine3D.getCurrentScene();
        }
        return null;
    }

    public float[] getPreviewSize() {
        ARPContent aRPContent = this.mARPContent;
        if (aRPContent != null) {
            return aRPContent.getPreviewSize();
        }
        return null;
    }

    public float[] getWindowSize() {
        ARPContent aRPContent = this.mARPContent;
        return aRPContent != null ? aRPContent.getWindowSize() : new float[0];
    }

    public void initDataStore(SharedPreferences sharedPreferences) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.initDataStore(sharedPreferences);
        }
    }

    public void initWorldAxis() {
        AbstractARPEngine3D abstractARPEngine3D = this.mARPEngine3D;
        if (abstractARPEngine3D != null) {
            abstractARPEngine3D.initWorldAxis();
        }
    }

    public boolean isAppControllerInterrupt() {
        return nativeIsAppControllerInterrupt();
    }

    public boolean isDriverdByARPVersion() {
        String str;
        Object sharedEnvironmentValue = ARPScriptEnvironment.getInstance().getSharedEnvironmentValue("caseinfo");
        if (sharedEnvironmentValue != null && (sharedEnvironmentValue instanceof HashMap)) {
            HashMap map = (HashMap) sharedEnvironmentValue;
            return (map.get(LOWEST_VERSION_KEY) instanceof String) && (str = (String) map.get(LOWEST_VERSION_KEY)) != "" && str.compareTo("2.0.0") >= 0;
        }
        return false;
    }

    public boolean isEngineCanAccess() {
        return this.mIsEngineCreated && this.mARPContent.isCaseCreated();
    }

    public boolean isPaused() {
        return this.mIsPaused;
    }

    public synchronized int loadCaseWithResPath(String str) {
        ARPRenderer aRPRenderer;
        ARPContent aRPContent = this.mARPContent;
        if (aRPContent == null || (aRPRenderer = this.mARPRenderer) == null) {
            return -1;
        }
        return aRPContent.loadCaseWithResPath(str, aRPRenderer.getCameraPreviewWidth(), this.mARPRenderer.getCameraPreviewHeight());
    }

    public long mockFaceAlgoHandle(long j10, float[] fArr) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            return aRPDataInteraction.mockFaceAlgoHandle(j10, fArr);
        }
        return -1L;
    }

    public native boolean nativeCreateApp(int i10, int i11, int i12, int i13, float f10, String str);

    public native void nativeDestroyEngine();

    public native boolean nativeIsAppControllerInterrupt();

    public native void nativeOnPause();

    public native void nativeOnResume();

    public native void nativeSetConfig(String str, String str2);

    public native void nativeSetEngineBlendState(int i10);

    public native void nativeSetLocalDeviceGrade(int i10);

    public synchronized void onCaseLoadCompleted(Map map) {
        if (map == null) {
            return;
        }
        try {
            AbstractARPEngine3D abstractARPEngine3D = this.mARPEngine3D;
            if (abstractARPEngine3D != null) {
                abstractARPEngine3D.setIsActiveByARPlayVersionCase(isDriverdByARPVersion());
            }
            ARPContent aRPContent = this.mARPContent;
            if (aRPContent != null && aRPContent.checkValid(ARPContent.EnumC2944b.OnCaseLoaded)) {
                ARPRenderer aRPRenderer = this.mARPRenderer;
                if (aRPRenderer != null) {
                    aRPRenderer.clearAllAsyncRenderTask();
                }
                this.mARPContent.onCaseLoadCompleted(map);
                InterfaceC2949a interfaceC2949a = this.mListener;
                if (interfaceC2949a != null) {
                    interfaceC2949a.m12999aQ();
                }
            }
            if (this.mIsPaused) {
                nativeOnPause();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void onCaseUnloadCompleted() {
        ARPContent aRPContent = this.mARPContent;
        if (aRPContent != null) {
            aRPContent.onCaseUnloadCompleted();
        }
    }

    public void onGestureUpdate(int i10, long j10, int i11, float f10, float f11, float f12, float f13, int i12, float f14, float f15, float f16, float f17, int i13, float f18) {
        ARPDataInteraction aRPDataInteraction;
        if (isEngineCanAccess() && (aRPDataInteraction = this.mARPDataInteraction) != null) {
            aRPDataInteraction.onGestureUpdate(i10, j10, i11, f10, f11, f12, f13, i12, f14, f15, f16, f17, i13, f18);
        }
    }

    public void onGestureUpdateWithScaleFinish(int i10, long j10, int i11, float f10, float f11, float f12, float f13, int i12, float f14, float f15, float f16, float f17, int i13, float f18, boolean z10) {
        ARPDataInteraction aRPDataInteraction;
        if (isEngineCanAccess() && (aRPDataInteraction = this.mARPDataInteraction) != null) {
            aRPDataInteraction.onGestureUpdateWithScaleFinish(i10, j10, i11, f10, f11, f12, f13, i12, f14, f15, f16, f17, i13, f18, z10);
        }
    }

    public void onTouchUpdate(int i10, float f10, float f11, float f12, float f13, long j10, int i11, float f14) {
        ARPDataInteraction aRPDataInteraction;
        if (isEngineCanAccess() && (aRPDataInteraction = this.mARPDataInteraction) != null) {
            aRPDataInteraction.onTouchUpdate(i10, f10, f11, f12, f13, j10, i11, f14);
        }
    }

    public synchronized void pause() {
        try {
            this.mIsPaused = true;
            if (isEngineCanAccess()) {
                nativeOnPause();
            }
            ARPRenderer aRPRenderer = this.mARPRenderer;
            if (aRPRenderer != null) {
                aRPRenderer.pause();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void pauseScene() {
        try {
            this.mIsPaused = true;
            if (isEngineCanAccess()) {
                nativeOnPause();
            }
            this.mScenePausedByUser = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void removeAlgoType(int[] iArr) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.removeAlgoType(iArr);
        }
    }

    public synchronized void resume() {
        try {
            if (!this.mScenePausedByUser) {
                resumeScene();
            }
            ARPRenderer aRPRenderer = this.mARPRenderer;
            if (aRPRenderer != null) {
                aRPRenderer.resume();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void resumeScene() {
        try {
            this.mIsPaused = false;
            if (isEngineCanAccess()) {
                nativeOnResume();
            }
            this.mScenePausedByUser = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void sceneRotateToCamera() {
        AbstractARPEngine3D abstractARPEngine3D = this.mARPEngine3D;
        if (abstractARPEngine3D != null) {
            abstractARPEngine3D.sceneRotateToCamera();
        }
    }

    public void sceneWorldPositionToOrigin() {
        AbstractARPEngine3D abstractARPEngine3D = this.mARPEngine3D;
        if (abstractARPEngine3D != null) {
            abstractARPEngine3D.sceneWorldPositionToOrigin();
        }
    }

    public synchronized void setAlgoDataHandle(long j10) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.setAlgoDataHandle(j10);
        }
    }

    public void setAuthPic(Bitmap bitmap, float[] fArr) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            aRPFilter.setAuthPic(bitmap, fArr);
        }
    }

    public void setAvatarGestureConfig() {
        HashMap map = new HashMap();
        map.put("gesture_scroll", "interaction_rotate");
        HashMap map2 = new HashMap();
        map2.put("continuous_mapping", map);
        ARPScriptEnvironment.getInstance().setSharedEnvironmentKV("interactioninfo", map2);
    }

    public void setBlendShape(HashMap<String, Double> map) {
        AbstractARPEngine3D abstractARPEngine3D = this.mARPEngine3D;
        if (abstractARPEngine3D != null) {
            abstractARPEngine3D.setBlendShape(map);
        }
    }

    public void setCompletedListener(InterfaceC2949a interfaceC2949a) {
        this.mListener = interfaceC2949a;
    }

    public void setConfig(String str, String str2) {
        C2941ar.m12995b(TAG, "syncServerConfig :" + str2);
        nativeSetConfig(str, str2);
    }

    public void setContext(SoftReference<Context> softReference) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            aRPFilter.setContext(softReference);
        }
    }

    public void setEngineBlendState(int i10) {
        nativeSetEngineBlendState(i10);
    }

    public void setFaceLandMarkFrameAcheMode(int i10) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.setFaceLandMarkFrameAcheMode(i10);
        }
    }

    public synchronized void setHtmlUpdateCallback(ARPDataInteraction.InterfaceC2946a interfaceC2946a) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.setHtmlUpdateCallback(interfaceC2946a);
        }
    }

    public void setInteraction(ARPDataInteraction.InterfaceC2947b interfaceC2947b) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.setInteraction(interfaceC2947b);
        }
    }

    public void setIsFrontCamera(boolean z10) {
        this.mARPContent.setIsFrontCamera(z10);
    }

    public void setLocalDeviceGrade(int i10) {
        C2941ar.m12995b(TAG, "setLocalDeviceGrade :" + i10);
        nativeSetLocalDeviceGrade(i10);
    }

    public void setPreviewSize(int i10, int i11) {
        ARPContent aRPContent = this.mARPContent;
        if (aRPContent != null) {
            aRPContent.setPreviewSize(i10, i11);
        }
    }

    public void setSkeletionData(HashMap<String, List<Double>> map) {
        AbstractARPEngine3D abstractARPEngine3D = this.mARPEngine3D;
        if (abstractARPEngine3D != null) {
            abstractARPEngine3D.setSkeletionData(map);
        }
    }

    public synchronized void setVideoUpdateCallback(ARPDataInteraction.InterfaceC2948c interfaceC2948c) {
        ARPDataInteraction aRPDataInteraction = this.mARPDataInteraction;
        if (aRPDataInteraction != null) {
            aRPDataInteraction.setVideoUpdateCallback(interfaceC2948c);
        }
    }

    public void setWatermark(String str, Bitmap bitmap, float[] fArr) {
        ARPFilter aRPFilter = this.mARPFilter;
        if (aRPFilter != null) {
            aRPFilter.setWatermark(str, bitmap, fArr);
        }
    }

    public void setWindowSize(int i10, int i11) {
        ARPContent aRPContent = this.mARPContent;
        if (aRPContent != null) {
            aRPContent.setWindowSize(i10, i11);
        }
    }

    public synchronized void unloadCase() {
        try {
            ARPContent aRPContent = this.mARPContent;
            if (aRPContent != null && aRPContent.checkValid(ARPContent.EnumC2944b.UnloadCase)) {
                ARPRenderer aRPRenderer = this.mARPRenderer;
                if (aRPRenderer != null) {
                    aRPRenderer.clearAllAsyncRenderTask();
                }
                this.mARPContent.unloadCase();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void updateAlgoDataToNode(int i10, int i11, byte[] bArr) {
        ARPDataInteraction aRPDataInteraction;
        C2941ar.m12996c(TAG, "updateAlgoDataToNode");
        if (isEngineCanAccess() && (aRPDataInteraction = this.mARPDataInteraction) != null) {
            aRPDataInteraction.updateAlgoDataToNode(i10, i11, bArr);
        }
    }

    public void updateNodeUniform(String str, HashMap<String, Object> map) {
        AbstractARPEngine3D abstractARPEngine3D;
        if (!isEngineCanAccess() || isAppControllerInterrupt() || (abstractARPEngine3D = this.mARPEngine3D) == null) {
            return;
        }
        abstractARPEngine3D.updateNodeUniform(str, map);
    }
}
