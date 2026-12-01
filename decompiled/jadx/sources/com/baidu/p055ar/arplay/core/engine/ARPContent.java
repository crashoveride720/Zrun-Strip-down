package com.baidu.p055ar.arplay.core.engine;

import com.baidu.p055ar.C2924aa;
import com.baidu.p055ar.C2928ae;
import com.baidu.p055ar.C2941ar;
import com.baidu.p055ar.C2956as;
import com.baidu.p055ar.C2963aw;
import com.baidu.p055ar.camera.CameraManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARPContent {
    private EnumC2945c mCaseState = EnumC2945c.EUninit;
    private volatile boolean mIsEngineCreated = false;
    private volatile boolean mIsTempleteCreating = false;
    private volatile boolean mIsTempleteCreated = false;
    private volatile boolean mIsTempleteDestoring = true;
    private volatile boolean mIsTempleteDestoryed = false;
    private long mStartTime = 0;
    private boolean mIsFrontCamera = true;
    private int mPreviewWidth = 0;
    private int mPreviewHeight = 0;
    private int mWindowWidth = CameraManager.DEFAULTHEIGHT;
    private int mWindowHeight = 1280;
    private List<InterfaceC2943a> mCaseLoadListenerList = new ArrayList();

    /* JADX INFO: renamed from: com.baidu.ar.arplay.core.engine.ARPContent$1 */
    public static /* synthetic */ class C29421 {

        /* JADX INFO: renamed from: gv */
        static final /* synthetic */ int[] f14088gv;

        static {
            int[] iArr = new int[EnumC2944b.values().length];
            f14088gv = iArr;
            try {
                iArr[EnumC2944b.LoadCase.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14088gv[EnumC2944b.UnloadCase.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14088gv[EnumC2944b.OnCaseLoaded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14088gv[EnumC2944b.OnCaseUnloaded.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.arplay.core.engine.ARPContent$a */
    public interface InterfaceC2943a {
        void onCaseLoaded(boolean z10);
    }

    /* JADX INFO: renamed from: com.baidu.ar.arplay.core.engine.ARPContent$b */
    public enum EnumC2944b {
        LoadCase,
        UnloadCase,
        OnCaseLoaded,
        OnCaseUnloaded
    }

    /* JADX INFO: renamed from: com.baidu.ar.arplay.core.engine.ARPContent$c */
    public enum EnumC2945c {
        EUninit,
        ECreating,
        ECreated,
        EDestroying
    }

    private void releaseComponents() {
        C2924aa.m12827aA().m12844aB();
        C2928ae.m12871aK().release();
        C2963aw.m13047bi().release();
        ARPScriptEnvironment.getInstance().release();
    }

    public boolean checkValid(EnumC2944b enumC2944b) {
        EnumC2945c enumC2945c;
        int i10 = C29421.f14088gv[enumC2944b.ordinal()];
        if (i10 == 2) {
            return (!this.mIsEngineCreated || (enumC2945c = this.mCaseState) == EnumC2945c.EDestroying || enumC2945c == EnumC2945c.EUninit) ? false : true;
        }
        if (i10 != 3) {
            return true;
        }
        return this.mIsEngineCreated && this.mCaseState == EnumC2945c.ECreating;
    }

    public void clearAllCaseLoadListener() {
        this.mCaseLoadListenerList.clear();
    }

    public void destroy() {
        this.mCaseState = EnumC2945c.EUninit;
        notifyCaseLoadListener();
        clearAllCaseLoadListener();
        this.mIsEngineCreated = false;
        this.mIsTempleteCreating = false;
        this.mIsTempleteCreated = false;
        this.mIsTempleteDestoring = false;
        this.mIsTempleteDestoryed = false;
        releaseComponents();
    }

    public float[] getPreviewSize() {
        return new float[]{this.mPreviewWidth, this.mPreviewHeight};
    }

    public float[] getWindowSize() {
        return new float[]{this.mWindowWidth, this.mWindowHeight};
    }

    public boolean isCaseCreated() {
        return this.mCaseState == EnumC2945c.ECreated;
    }

    public boolean isEngineCanAccess() {
        return this.mIsEngineCreated && this.mCaseState == EnumC2945c.ECreated;
    }

    public int loadCaseWithResPath(String str, int i10, int i11) {
        int i12;
        if (!this.mIsEngineCreated) {
            return -1;
        }
        EnumC2945c enumC2945c = this.mCaseState;
        EnumC2945c enumC2945c2 = EnumC2945c.ECreating;
        if (enumC2945c == enumC2945c2) {
            return -1;
        }
        this.mCaseState = enumC2945c2;
        notifyCaseLoadListener();
        ARPScriptEnvironment.getInstance().setDataPipKV(ARPScriptEnvironment.KEY_DATA_CAMERA_POSITION, Integer.valueOf(this.mIsFrontCamera ? 1 : 0));
        this.mStartTime = System.currentTimeMillis();
        int i13 = this.mPreviewWidth;
        if (i13 > 0) {
            i10 = i13;
        }
        this.mPreviewWidth = i10;
        int i14 = this.mPreviewHeight;
        if (i14 > 0) {
            i11 = i14;
        }
        this.mPreviewHeight = i11;
        int i15 = this.mWindowWidth;
        if (i15 > 0 && (i12 = this.mWindowHeight) > 0) {
            nativeSetWindowSize(i15, i12);
        }
        nativeLoadCase(str, this.mPreviewWidth, this.mPreviewHeight);
        return 0;
    }

    public native void nativeLoadCase(String str, int i10, int i11);

    public native void nativeSetPreviewSize(int i10, int i11);

    public native void nativeSetWindowSize(int i10, int i11);

    public native void nativeUnloadCase();

    public void notifyCaseLoadListener() {
        for (int i10 = 0; i10 < this.mCaseLoadListenerList.size(); i10++) {
            this.mCaseLoadListenerList.get(i10).onCaseLoaded(isCaseCreated());
        }
    }

    public void onCaseLoadCompleted(Map map) {
        if (this.mIsEngineCreated && this.mCaseState == EnumC2945c.ECreating && map != null) {
            int iM13014a = C2956as.m13014a(map.get("case_id"), 0);
            C2941ar.m12995b("ARPEngine", "caseId : " + iM13014a);
            C2941ar.m12995b("ARPEngine", "caseId : " + iM13014a + " cost: " + (System.currentTimeMillis() - this.mStartTime));
            this.mCaseState = EnumC2945c.ECreated;
            notifyCaseLoadListener();
        }
    }

    public void onCaseUnloadCompleted() {
        if (this.mIsEngineCreated && this.mCaseState == EnumC2945c.EDestroying) {
            this.mCaseState = EnumC2945c.EUninit;
        }
    }

    public void registerCaseLoadListener(InterfaceC2943a interfaceC2943a) {
        this.mCaseLoadListenerList.add(interfaceC2943a);
    }

    public void setEngineCreated(boolean z10) {
        this.mIsEngineCreated = z10;
    }

    public void setIsFrontCamera(boolean z10) {
        this.mIsFrontCamera = z10;
    }

    public void setPreviewSize(int i10, int i11) {
        this.mPreviewWidth = i10;
        this.mPreviewHeight = i11;
        if (isEngineCanAccess()) {
            nativeSetPreviewSize(i10, i11);
        }
    }

    public void setWindowSize(int i10, int i11) {
        this.mWindowWidth = i10;
        this.mWindowHeight = i11;
        if (isEngineCanAccess()) {
            nativeSetWindowSize(i10, i11);
        }
    }

    public void unloadCase() {
        EnumC2945c enumC2945c;
        EnumC2945c enumC2945c2;
        if (!this.mIsEngineCreated || (enumC2945c = this.mCaseState) == (enumC2945c2 = EnumC2945c.EDestroying) || enumC2945c == EnumC2945c.EUninit) {
            return;
        }
        C2941ar.m12995b("ARPEngine", "unloadCase");
        this.mCaseState = enumC2945c2;
        notifyCaseLoadListener();
        this.mPreviewWidth = 0;
        this.mPreviewHeight = 0;
        nativeUnloadCase();
        releaseComponents();
        C2941ar.m12995b("ARPEngine", "unloadCase finished");
    }

    public void unregisterCaseLoadListener(InterfaceC2943a interfaceC2943a) {
        this.mCaseLoadListenerList.remove(interfaceC2943a);
    }
}
