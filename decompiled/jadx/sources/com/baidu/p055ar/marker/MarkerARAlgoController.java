package com.baidu.p055ar.marker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.p055ar.C3149ga;
import com.baidu.p055ar.C3515x;
import com.baidu.p055ar.algo.FrameType;
import com.baidu.p055ar.marker.model.TranslationPrior;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class MarkerARAlgoController implements IMarkerTracker {
    private IMarkerDataProvider iMarkerDataProvider;
    private boolean mActiveIsRunning;
    private boolean mAlgoIsRunning;
    private String mConfigFilePath;
    private TrackerType mCurrentTrackerType;
    private int mFrameFps;
    private int mInputHeight;
    private int mInputWidth;
    private HandlerC3317a mMarkerARAlgoHandler;
    private MarkerARAlgoJniClient mMarkerARAlgoJniClient;
    private HandlerThread mMarkerThread;
    private float[] mNativeCameraIntrinsic;
    private C3515x mPreviewInfo;
    private float[] mRemoteCameraIntrinsic;
    private TranslationPrior mTranslationPrior;
    private float[] mDefaultCameraIntrinsic = {1095.9f, LlmConfig.TEMPERATURE_MIN, 719.122f, LlmConfig.TEMPERATURE_MIN, 1095.8f, 548.474f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
    private float[] mCameraIntrinsicForOdometry = {1200.0f, LlmConfig.TEMPERATURE_MIN, 640.0f, LlmConfig.TEMPERATURE_MIN, 1200.0f, 360.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
    private float[] mCameraDistort = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
    private double[] mMagnets = {-1.0d, -1.0d, -1.0d};
    private int mTrackerState = 0;
    private String mConfigFileName = "config.txt";
    private String mConfigFileDir = "algoDir";

    /* JADX INFO: renamed from: com.baidu.ar.marker.MarkerARAlgoController$a */
    public static class HandlerC3317a extends Handler {

        /* JADX INFO: renamed from: tN */
        private WeakReference<MarkerARAlgoController> f15686tN;

        public HandlerC3317a(MarkerARAlgoController markerARAlgoController, Looper looper) {
            super(looper);
            this.f15686tN = new WeakReference<>(markerARAlgoController);
        }

        /* JADX INFO: renamed from: el */
        public void m14678el() {
            if (this.f15686tN.get() != null) {
                this.f15686tN.clear();
                this.f15686tN = null;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<MarkerARAlgoController> weakReference = this.f15686tN;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            super.handleMessage(message);
            int i10 = message.what;
            if (i10 == 0) {
                this.f15686tN.get().updateFrameToAlgo((C3149ga) message.obj);
                return;
            }
            if (i10 == 1) {
                this.f15686tN.get().getAlgoClient().receivProtoBuf((byte[]) message.obj);
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f15686tN.get().release();
            } else {
                TranslationPrior translationPrior = (TranslationPrior) message.obj;
                this.f15686tN.get().mTranslationPrior = new TranslationPrior(translationPrior);
            }
        }
    }

    public MarkerARAlgoController(int i10, int i11, float[] fArr, String str, int i12, String str2) throws Throwable {
        this.mFrameFps = 30;
        if (fArr != null && fArr.length > 0) {
            this.mRemoteCameraIntrinsic = fArr;
        }
        this.mFrameFps = i12;
        this.mInputWidth = i10;
        this.mInputHeight = i11;
        this.mPreviewInfo = C3515x.m15236d(i10, i11);
        writerAlgoConfigFile(str2, str);
        initHandleLooper();
    }

    private int createQuerierSystem(String str, TrackerType trackerType, int i10) {
        int iCreateQuerierSystem = getAlgoClient().createQuerierSystem(this.mInputWidth, this.mInputHeight, this.mDefaultCameraIntrinsic, this.mPreviewInfo.m15238ax(), WorkType.WORK_NAVIGATION.getValue(), trackerType, str, i10);
        setAlgoState(iCreateQuerierSystem == 0);
        return iCreateQuerierSystem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MarkerARAlgoJniClient getAlgoClient() {
        if (this.mMarkerARAlgoJniClient == null) {
            this.mMarkerARAlgoJniClient = new MarkerARAlgoJniClient();
        }
        return this.mMarkerARAlgoJniClient;
    }

    private void initHandleLooper() {
        if (this.mMarkerThread == null) {
            HandlerThread handlerThread = new HandlerThread("MarkerARAlgoController");
            this.mMarkerThread = handlerThread;
            handlerThread.start();
        }
        this.mMarkerARAlgoHandler = new HandlerC3317a(this, this.mMarkerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        HandlerC3317a handlerC3317a = this.mMarkerARAlgoHandler;
        if (handlerC3317a != null) {
            handlerC3317a.m14678el();
            this.mMarkerARAlgoHandler.getLooper().quit();
            this.mMarkerThread.quit();
            this.mMarkerARAlgoHandler = null;
            this.mMarkerThread = null;
            getAlgoClient().release();
        }
        JniTransDataCalback.setMarkerDataProvider(null);
    }

    private void setActiveIsRunning(boolean z10) {
        this.mActiveIsRunning = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateFrameToAlgo(C3149ga c3149ga) {
        queryFrame(c3149ga.getImage(), c3149ga);
        double[] dArr = new double[14];
        int locationPoint = getLocationPoint(dArr);
        IMarkerDataProvider iMarkerDataProvider = this.iMarkerDataProvider;
        if (iMarkerDataProvider != null) {
            iMarkerDataProvider.setLocationPoints(locationPoint, dArr);
            this.iMarkerDataProvider.setVpasState(getAlgoClient().getVpasSuccessCount(), getAlgoClient().getFinalStepCount(), getAlgoClient().getStepLength());
        }
        c3149ga.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.io.Writer] */
    private void writerAlgoConfigFile(String str, String str2) throws Throwable {
        Throwable th2;
        FileWriter fileWriter;
        IOException e10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(this.mConfigFileDir);
        this.mConfigFilePath = sb2.toString();
        File file = new File(this.mConfigFilePath + str3 + this.mConfigFileName);
        File parentFile = file.getParentFile();
        ?? Exists = parentFile.exists();
        if (Exists == 0) {
            parentFile.mkdirs();
        }
        ?? r10 = 0;
        try {
            try {
                try {
                    if (file.exists()) {
                        file.delete();
                    }
                    file.createNewFile();
                    fileWriter = new FileWriter(file);
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "1";
                        }
                        fileWriter.write(str2);
                        fileWriter.flush();
                        fileWriter.close();
                    } catch (IOException e11) {
                        e10 = e11;
                        e10.printStackTrace();
                        Exists = fileWriter;
                        if (fileWriter != null) {
                            fileWriter.close();
                            Exists = fileWriter;
                        }
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                    Exists = Exists;
                }
            } catch (IOException e13) {
                fileWriter = null;
                e10 = e13;
            } catch (Throwable th3) {
                th2 = th3;
                if (r10 == 0) {
                    throw th2;
                }
                try {
                    r10.close();
                    throw th2;
                } catch (IOException e14) {
                    e14.printStackTrace();
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            r10 = Exists;
        }
    }

    public boolean algoIsReady() {
        return this.mAlgoIsRunning;
    }

    public int chooseFloor(int i10) {
        return getAlgoClient().chooseMap(i10);
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void chooseMap(int i10) {
        getAlgoClient().chooseMap(i10);
    }

    public String getAlgoSoVersion() {
        getAlgoClient();
        return MarkerARAlgoJniClient.getVersion();
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public boolean getAlgoState() {
        return algoIsReady();
    }

    public int getLocationPoint(double[] dArr) {
        if (isActive()) {
            return getAlgoClient().getLocationPoint(dArr);
        }
        return -1;
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public int init(TrackerType trackerType) {
        this.mCurrentTrackerType = trackerType;
        onActiveResume();
        return createQuerierSystem(this.mConfigFilePath, trackerType, this.mFrameFps);
    }

    public boolean isActive() {
        return this.mActiveIsRunning;
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void loadAlgoSo(MarkerARAlgoJniClient.InterfaceC3318a interfaceC3318a) {
        getAlgoClient().setOnAlgoSoLoadedComplteCallback(interfaceC3318a);
        getAlgoClient().loadSoLibs();
    }

    public void onActivePause() {
        setActiveIsRunning(false);
    }

    public void onActiveResume() {
        setActiveIsRunning(true);
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void onTrack(byte[] bArr, int i10, int i11, float[] fArr, float[] fArr2) {
        if (fArr == null || fArr.length <= 0 || this.mMarkerARAlgoHandler == null) {
            return;
        }
        TrackerType trackerType = this.mCurrentTrackerType;
        TrackerType trackerType2 = TrackerType.STEP_ODOMETRY_ANDROID;
        if (trackerType == trackerType2) {
            fArr = new float[]{fArr[0], fArr[1], fArr[2], fArr[4], fArr[5], fArr[6], fArr[8], fArr[9], fArr[10], LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
        }
        C3149ga c3149ga = new C3149ga();
        c3149ga.setImage(bArr);
        c3149ga.setWidth(this.mInputWidth);
        c3149ga.setHeight(this.mInputHeight);
        c3149ga.m13813e(fArr2);
        c3149ga.m13808E(1);
        c3149ga.m13821f(fArr);
        c3149ga.setPose(fArr);
        c3149ga.m13810a(FrameType.TYPE_YUV);
        c3149ga.m13809a(System.currentTimeMillis());
        c3149ga.m13811a(this.mTrackerState == 0 ? TrackerStatus.TRACKING_STATUS_NORMAL : TrackerStatus.TRACKING_STATUS_LIMITED_UNKNOWN);
        float[] fArr3 = this.mRemoteCameraIntrinsic;
        if (fArr3 == null || this.mNativeCameraIntrinsic != null) {
            c3149ga.setIntrinsics(this.mNativeCameraIntrinsic);
        } else {
            c3149ga.setIntrinsics(fArr3);
        }
        if (this.mCurrentTrackerType == trackerType2) {
            c3149ga.setIntrinsics(this.mCameraIntrinsicForOdometry);
        }
        c3149ga.setDistort(this.mCameraDistort);
        c3149ga.setMagnet(this.mMagnets);
        c3149ga.m13812a(this.mTranslationPrior);
        Message message = new Message();
        message.what = 0;
        message.obj = c3149ga;
        this.mMarkerARAlgoHandler.sendMessage(message);
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void onTrackPause() {
        onActivePause();
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void onTrackRelease() {
        if (this.mMarkerARAlgoHandler != null) {
            Message message = new Message();
            message.what = 3;
            this.mMarkerARAlgoHandler.sendMessage(message);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void onTrackReset() {
        getAlgoClient().reset();
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void onTrackResume() {
        onActiveResume();
    }

    public boolean queryFrame(byte[] bArr, C3149ga c3149ga) {
        return getAlgoClient().trackFrameBytes(bArr, c3149ga);
    }

    public void setAlgoState(boolean z10) {
        this.mAlgoIsRunning = z10;
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void setCameraParams(float[] fArr, float[] fArr2, int i10, double[] dArr) {
        this.mNativeCameraIntrinsic = fArr;
        this.mCameraDistort = fArr2;
        this.mTrackerState = i10;
        if (dArr != null) {
            this.mMagnets = dArr;
        }
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void setDataProvider(IMarkerDataProvider iMarkerDataProvider) {
        this.iMarkerDataProvider = iMarkerDataProvider;
        JniTransDataCalback.setMarkerDataProvider(iMarkerDataProvider);
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void transProtoDataJNIFromServer(byte[] bArr) {
        if (this.mMarkerARAlgoHandler != null) {
            Message message = new Message();
            message.what = 1;
            message.obj = bArr;
            this.mMarkerARAlgoHandler.sendMessage(message);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarkerTracker
    public void updateTranslationPrior(TranslationPrior translationPrior) {
        this.mTranslationPrior = new TranslationPrior(translationPrior);
    }
}
