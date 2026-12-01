package com.baidu.p055ar.vps.marker;

import android.content.Context;
import android.opengl.Matrix;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.ARType;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3265kg;
import com.baidu.p055ar.C3269kk;
import com.baidu.p055ar.C3276kr;
import com.baidu.p055ar.C3328mj;
import com.baidu.p055ar.C3340mv;
import com.baidu.p055ar.C3348nc;
import com.baidu.p055ar.C3355nj;
import com.baidu.p055ar.C3361np;
import com.baidu.p055ar.InterfaceC3145fx;
import com.baidu.p055ar.InterfaceC3204ib;
import com.baidu.p055ar.InterfaceC3347nb;
import com.baidu.p055ar.arplay.representation.Vector4f;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.marker.IMarkerDataProvider;
import com.baidu.p055ar.marker.IMarkerLocationTimeCallBack;
import com.baidu.p055ar.marker.IMarkerStateListener;
import com.baidu.p055ar.marker.IMarkerTracker;
import com.baidu.p055ar.marker.MarkerARAlgoController;
import com.baidu.p055ar.marker.MarkerARAlgoJniClient;
import com.baidu.p055ar.marker.MarkerErrorCode;
import com.baidu.p055ar.marker.OnTrackerSessionCallback;
import com.baidu.p055ar.marker.TrackerType;
import com.baidu.p055ar.marker.model.LocationMarkerData;
import com.baidu.p055ar.marker.model.TranslationPrior;
import com.baidu.p055ar.remoteres.IDuMixResLoadTask;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VisualManager implements C3355nj.b {
    private static final int CAMERA_FPS_COUNT = 30;
    private static final String MANAGER_CLASS_NAME = "com.baidu.ar.remoteres.DuMixResManager";
    private static final String QA_TAG = "QA_DEBUG";
    private static final String TAG = "VisualManager";
    private IMarkerLocationTimeCallBack iMarkerLocationTimeCallBack;
    private InterfaceC3145fx iMarkerPositionCallback;
    private IMarkerStateListener iMarkerStateListener;
    private IMarkerTracker iMarkerTracker;
    private boolean mAlgoIsCreate;
    private String mBuildingId;
    private Context mContext;
    private InterfaceC3204ib mDuMixResManager;
    private int mExtractFrameIndex;
    private float[] mGrative;
    private boolean mIsTrackingResult;
    private double[] mLocationLocGpsData;
    private long mLocationSdkCreateTime;
    private long mLocationSingleSuccessTime;
    private double[] mMagnet;
    private C3513a mMarkerAlgoDataTrans;
    private C3355nj mMarkerRequestController;
    private int mNavigationVersion;
    private OnTrackerSessionCallback mOnTrackerSessionCallback;
    private boolean mPreTrackingResult;
    private boolean mPreTrackingStatisticsIntercept;
    private int mPreviewHeight;
    private int mPreviewWidth;
    private String mSession;
    private TrackerType mTrackerType;
    private InterfaceC3347nb mVisualLocatingServiceLocatingListener;
    private MarkerARAlgoJniClient.InterfaceC3318a onAlgoSoLoadedComplteCallback;
    private int mGetLocationResultCode = 0;
    private float[] mLocationTransforms = null;
    private int qaFrameCnt = 1;
    private StringBuffer mQATimeStr = new StringBuffer();
    private int mQACreateSessionCnt = 0;
    private int mQALocateFrameCnt = 0;

    /* JADX INFO: renamed from: com.baidu.ar.vps.marker.VisualManager$a */
    public class C3513a implements IMarkerDataProvider {

        /* JADX INFO: renamed from: Hd */
        private final WeakReference<VisualManager> f16257Hd;

        public C3513a(VisualManager visualManager) {
            this.f16257Hd = new WeakReference<>(visualManager);
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public float[] getGPS() {
            return new float[]{(float) VisualManager.this.mLocationLocGpsData[0], (float) VisualManager.this.mLocationLocGpsData[1], LlmConfig.TEMPERATURE_MIN};
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public float[] getGravityDirection() {
            return this.f16257Hd.get().getGrative();
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public String getSessionId() {
            return this.f16257Hd.get().getSession();
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public String getUserId() {
            String strM14731iB = C3340mv.m14731iB();
            if (TextUtils.isEmpty(strM14731iB)) {
                return new C3269kk(VisualManager.this.mContext).m14471hg().toString();
            }
            C3340mv.m14730cz(strM14731iB);
            return strM14731iB;
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public String getVersion() {
            return String.valueOf(C3265kg.getVersionName());
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public void queryFrameResult(int i10, String str) {
            if (VisualManager.this.iMarkerStateListener != null) {
                VisualManager.this.iMarkerStateListener.onError(i10, str);
            }
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public void setLocationData(boolean z10, Object obj) {
            if (VisualManager.this.iMarkerPositionCallback != null && z10) {
                VisualManager.this.iMarkerPositionCallback.onVpasLocationSuccess();
            }
            if (!VisualManager.this.mIsTrackingResult) {
                VisualManager.this.mQATimeStr.append("positionFromJNI " + VisualManager.this.mQALocateFrameCnt + " " + z10 + " " + System.currentTimeMillis());
                VisualManager.this.mQATimeStr.append("\n");
            }
            if (this.f16257Hd.get() != null && !VisualManager.this.mIsTrackingResult && z10) {
                List<LocationMarkerData> list = (List) obj;
                if (VisualManager.this.mVisualLocatingServiceLocatingListener != null) {
                    VisualManager.this.mVisualLocatingServiceLocatingListener.mo14761a(z10, VisualManager.this.mSession, list);
                }
                this.f16257Hd.get().setLocationData(z10, list);
                HashMap map = new HashMap();
                map.put(StatisticConstants.VPS_SERVICE_TYPE, String.valueOf(VisualManager.this.mNavigationVersion));
                map.put("building_id", VisualManager.this.mBuildingId);
                map.put(StatisticConstants.VPS_SUCCESS_NUM, String.valueOf(list.size()));
                StatisticApi.onEvent(StatisticConstants.VPS_INDOOR_SUCCESS_RESULT, map);
                C3348nc.m14767iJ();
                C3264kf.m14458b(VisualManager.TAG, "pre positioning success");
                if (VisualManager.this.iMarkerLocationTimeCallBack != null) {
                    VisualManager.this.iMarkerLocationTimeCallBack.onQaRecordTimeInfo(VisualManager.this.mQATimeStr);
                }
                VisualManager.this.mQATimeStr.setLength(0);
            }
            if (VisualManager.this.mIsTrackingResult || !z10) {
                return;
            }
            VisualManager.this.mIsTrackingResult = true;
            VisualManager.this.mPreTrackingResult = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            VisualManager.this.mLocationSingleSuccessTime = jCurrentTimeMillis;
            long jAbs = Math.abs(jCurrentTimeMillis - VisualManager.this.mLocationSdkCreateTime);
            HashMap map2 = new HashMap();
            map2.put(StatisticConstants.VPS_SERVICE_TYPE, String.valueOf(VisualManager.this.mNavigationVersion));
            double d10 = jAbs / 1000.0d;
            map2.put(StatisticConstants.VPS_GET_LOC_DURATION, String.valueOf(d10));
            map2.put("session_id", String.valueOf(VisualManager.this.mSession));
            map2.put("building_id", VisualManager.this.mBuildingId);
            StatisticApi.onEvent(StatisticConstants.VPS_INDOOR_GET_LOC_DURATION, map2);
            C3264kf.m14458b(VisualManager.TAG, "pre positioning duration：" + d10);
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public void setLocationPoints(int i10, double[] dArr) {
            VisualManager.this.mGetLocationResultCode = i10;
            if (VisualManager.this.iMarkerPositionCallback != null) {
                VisualManager.this.iMarkerPositionCallback.onVpasTrackingState(i10);
            }
            boolean z10 = VisualManager.this.mIsTrackingResult;
            VisualManager visualManager = VisualManager.this;
            if (z10) {
                if (visualManager.iMarkerStateListener != null) {
                    VisualManager.this.iMarkerStateListener.onCoordinateResult(i10, dArr);
                }
            } else if (visualManager.extractCoordinate() && i10 == -86) {
                VisualManager.this.mLocationSdkCreateTime = System.currentTimeMillis();
                if (VisualManager.this.iMarkerTracker != null) {
                    VisualManager.this.iMarkerTracker.onTrackReset();
                }
            } else if (!VisualManager.this.mPreTrackingStatisticsIntercept) {
                C3264kf.m14458b(VisualManager.TAG, "pre positioning");
                VisualManager.this.mPreTrackingStatisticsIntercept = true;
                VisualManager.this.mLocationSdkCreateTime = System.currentTimeMillis();
            }
            if (dArr == null) {
                return;
            }
            if (i10 == 0 && VisualManager.this.mVisualLocatingServiceLocatingListener != null) {
                C3328mj c3328mj = new C3328mj();
                c3328mj.f15733FG = (float) dArr[12];
                c3328mj.f15734FH = (float) dArr[13];
                VisualManager.this.mVisualLocatingServiceLocatingListener.mo14760a(VisualManager.this.mSession, c3328mj);
            }
            float f10 = (float) dArr[9];
            float f11 = (float) dArr[10];
            float f12 = (float) dArr[11];
            float[] fArr = {(float) dArr[0], (float) dArr[1], (float) dArr[2], LlmConfig.TEMPERATURE_MIN, (float) dArr[3], (float) dArr[4], (float) dArr[5], LlmConfig.TEMPERATURE_MIN, (float) dArr[6], (float) dArr[7], (float) dArr[8], LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
            float[] fArr2 = new float[16];
            System.arraycopy(fArr, 0, fArr2, 0, 16);
            float[] fArr3 = new float[16];
            Matrix.setIdentityM(fArr3, 0);
            Matrix.rotateM(fArr3, 0, 90.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
            float[] fArr4 = new float[16];
            Matrix.multiplyMM(fArr4, 0, fArr, 0, fArr3, 0);
            float[] fArr5 = new float[16];
            Matrix.setIdentityM(fArr5, 0);
            Matrix.scaleM(fArr5, 0, -1.0f, 1.0f, 1.0f);
            float[] fArr6 = new float[16];
            Matrix.multiplyMM(fArr6, 0, fArr4, 0, fArr5, 0);
            float[] fArr7 = new float[16];
            Matrix.setIdentityM(fArr7, 0);
            Matrix.scaleM(fArr7, 0, 1.0f, 1.0f, -1.0f);
            float[] fArr8 = new float[16];
            Matrix.multiplyMM(fArr8, 0, fArr6, 0, fArr7, 0);
            float[] fArr9 = {fArr8[0], fArr8[1], fArr8[2], LlmConfig.TEMPERATURE_MIN, fArr8[4], fArr8[5], fArr8[6], LlmConfig.TEMPERATURE_MIN, fArr8[8], fArr8[9], fArr8[10], LlmConfig.TEMPERATURE_MIN, f10, f11, f12, 1.0f};
            if (VisualManager.this.mVisualLocatingServiceLocatingListener != null) {
                VisualManager.this.mVisualLocatingServiceLocatingListener.mo14759a(VisualManager.this.mSession, VisualManager.this.getCompass(fArr2));
                VisualManager.this.mVisualLocatingServiceLocatingListener.mo14757B(fArr9);
                C3264kf.m14458b("invertFloats", "" + Arrays.toString(fArr9));
            }
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public void setLocationTransforms(float[] fArr) {
            this.f16257Hd.get().setLocationTransforms(fArr);
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public void setVpasState(int i10, int i11, float f10) {
            if (VisualManager.this.iMarkerPositionCallback != null) {
                VisualManager.this.iMarkerPositionCallback.onVpasAlgoStatePrint(i10, i11, f10);
            }
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public void setVpsLocation(float f10, float f11) {
        }

        @Override // com.baidu.p055ar.marker.IMarkerDataProvider
        public void transDataFromJNI(byte[] bArr) {
            if (VisualManager.this.iMarkerPositionCallback != null) {
                VisualManager.this.iMarkerPositionCallback.onVpasSendFrame();
            }
            Log.d(VisualManager.QA_TAG, "start send frame " + VisualManager.this.qaFrameCnt + " to server");
            if (this.f16257Hd.get() == null || this.f16257Hd.get().mMarkerRequestController == null) {
                return;
            }
            if (VisualManager.this.mIsTrackingResult) {
                this.f16257Hd.get().mMarkerRequestController.m14798b(bArr, this.f16257Hd.get());
                return;
            }
            VisualManager.access$1808(VisualManager.this);
            VisualManager.this.mQATimeStr.append("positionToServer " + VisualManager.this.mQALocateFrameCnt + " start " + System.currentTimeMillis());
            VisualManager.this.mQATimeStr.append("\n");
            this.f16257Hd.get().mMarkerRequestController.m14796a(bArr, this.f16257Hd.get());
        }
    }

    public VisualManager(Context context, int i10, int i11, int i12) {
        this.mContext = context;
        this.mNavigationVersion = i12;
        this.mPreviewWidth = i10;
        this.mPreviewHeight = i11;
    }

    public static /* synthetic */ int access$1808(VisualManager visualManager) {
        int i10 = visualManager.mQALocateFrameCnt;
        visualManager.mQALocateFrameCnt = i10 + 1;
        return i10;
    }

    private void beMiddleEndTime() {
        if (this.mLocationSingleSuccessTime > 0) {
            long jAbs = Math.abs(System.currentTimeMillis() - this.mLocationSingleSuccessTime);
            HashMap map = new HashMap();
            map.put(StatisticConstants.VPS_SERVICE_TYPE, String.valueOf(this.mNavigationVersion));
            double d10 = jAbs / 1000.0d;
            map.put(StatisticConstants.VPS_NAVIGATE_DURATION, String.valueOf(d10));
            map.put("session_id", String.valueOf(this.mSession));
            map.put("building_id", this.mBuildingId);
            StatisticApi.onEvent(StatisticConstants.VPS_INDOOR_NAVIGATE_DURATION, map);
            this.mLocationSingleSuccessTime = 0L;
            C3264kf.m14458b(TAG, "pre positioning ->tracking end：" + d10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MarkerARAlgoJniClient.InterfaceC3318a createSoLoadedCallback(final TrackerType trackerType) {
        return new MarkerARAlgoJniClient.InterfaceC3318a() { // from class: com.baidu.ar.vps.marker.VisualManager.4
            @Override // com.baidu.p055ar.marker.MarkerARAlgoJniClient.InterfaceC3318a
            /* JADX INFO: renamed from: em */
            public void mo14679em() {
                VisualManager.this.initMarkerByTrackerType(trackerType);
            }

            @Override // com.baidu.p055ar.marker.MarkerARAlgoJniClient.InterfaceC3318a
            /* JADX INFO: renamed from: en */
            public void mo14680en() {
                if (VisualManager.this.iMarkerPositionCallback != null) {
                    VisualManager.this.iMarkerPositionCallback.onCreateVpasAlgoFail();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean extractCoordinate() {
        int i10 = this.mExtractFrameIndex + 1;
        this.mExtractFrameIndex = i10;
        if (i10 != 30) {
            return false;
        }
        this.mExtractFrameIndex = 0;
        return true;
    }

    private void fromBeginToEndTime() {
        if (this.mLocationSdkCreateTime <= 0 || !this.mPreTrackingResult) {
            return;
        }
        long jAbs = Math.abs(System.currentTimeMillis() - this.mLocationSdkCreateTime);
        HashMap map = new HashMap();
        map.put(StatisticConstants.VPS_SERVICE_TYPE, String.valueOf(this.mNavigationVersion));
        double d10 = jAbs / 1000.0d;
        map.put(StatisticConstants.VPS_SUB_INDOOR_SERVICE_DURATION, String.valueOf(d10));
        map.put("session_id", String.valueOf(this.mSession));
        map.put("building_id", this.mBuildingId);
        StatisticApi.onEvent(StatisticConstants.VPS_INDOOR_SERVICE_DURATION, map);
        C3264kf.m14458b(TAG, "positioning end：" + d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double getCompass(float[] fArr) {
        float[] locationTransforms;
        if (getLocationTransforms() == null || (locationTransforms = getLocationTransforms()) == null) {
            return 0.0d;
        }
        float[] fArr2 = {locationTransforms[0], locationTransforms[1], locationTransforms[2], LlmConfig.TEMPERATURE_MIN, locationTransforms[3], locationTransforms[4], locationTransforms[5], LlmConfig.TEMPERATURE_MIN, locationTransforms[6], locationTransforms[7], locationTransforms[8], LlmConfig.TEMPERATURE_MIN, locationTransforms[9], locationTransforms[10], locationTransforms[11], 1.0f};
        Vector4f vector4f = new Vector4f(110.0f, 40.0f, LlmConfig.TEMPERATURE_MIN, 1.0f);
        Vector4f vector4f2 = new Vector4f(110.0f, 41.0f, LlmConfig.TEMPERATURE_MIN, 1.0f);
        float[] fArr3 = new float[4];
        Matrix.multiplyMV(fArr3, 0, fArr2, 0, vector4f.toArray(), 0);
        float[] fArr4 = new float[4];
        Matrix.multiplyMV(fArr4, 0, fArr2, 0, vector4f2.toArray(), 0);
        double dM14816a = 0.0d - (C3361np.m14816a(fArr4[1] - fArr3[1], fArr4[0] - fArr3[0]) - 180.0d);
        float[] fArr5 = new float[4];
        Matrix.multiplyMV(fArr5, 0, fArr, 0, new Vector4f(LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f).toArray(), 0);
        double dM14816a2 = (C3361np.m14816a(fArr5[0], fArr5[1]) - 180.0d) + dM14816a;
        if (dM14816a2 < 0.0d) {
            return dM14816a2 + 360.0d;
        }
        return dM14816a2 > 360.0d ? dM14816a2 - 360.0d : dM14816a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float[] getGrative() {
        return this.mGrative;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSession() {
        return this.mSession;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocationData(boolean z10, List<LocationMarkerData> list) {
        OnTrackerSessionCallback onTrackerSessionCallback;
        IMarkerStateListener iMarkerStateListener = this.iMarkerStateListener;
        if (iMarkerStateListener != null) {
            iMarkerStateListener.onLocationResult(z10, list);
        }
        if (z10 && list.size() == 1 && (onTrackerSessionCallback = this.mOnTrackerSessionCallback) != null) {
            onTrackerSessionCallback.onSessionCallback(list.get(0).session);
        }
        InterfaceC3145fx interfaceC3145fx = this.iMarkerPositionCallback;
        if (interfaceC3145fx != null) {
            interfaceC3145fx.onPositionSuccess(list.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocationTransforms(float[] fArr) {
        this.mLocationTransforms = fArr;
        float[] fArr2 = {fArr[0], fArr[1], fArr[2], LlmConfig.TEMPERATURE_MIN, fArr[3], fArr[4], fArr[5], LlmConfig.TEMPERATURE_MIN, fArr[6], fArr[7], fArr[8], LlmConfig.TEMPERATURE_MIN, fArr[9], fArr[10], fArr[11], 1.0f};
        InterfaceC3347nb interfaceC3347nb = this.mVisualLocatingServiceLocatingListener;
        if (interfaceC3347nb != null) {
            interfaceC3347nb.mo14758C(fArr2);
        }
    }

    private void setSession(String str) {
        this.mSession = str;
    }

    public void algoClose() {
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker != null) {
            iMarkerTracker.onTrackPause();
        }
    }

    public boolean algoIsReady() {
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker == null) {
            return false;
        }
        return iMarkerTracker.getAlgoState();
    }

    public void algoOpen() {
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker != null) {
            iMarkerTracker.onTrackResume();
        }
    }

    public void choiceOneCoordinate(LocationMarkerData locationMarkerData) {
        if (this.iMarkerTracker == null || locationMarkerData == null) {
            return;
        }
        OnTrackerSessionCallback onTrackerSessionCallback = this.mOnTrackerSessionCallback;
        if (onTrackerSessionCallback != null) {
            onTrackerSessionCallback.onSessionCallback(locationMarkerData.session);
        }
        this.iMarkerTracker.chooseMap(locationMarkerData.position);
    }

    public void createSession(final TrackerType trackerType) {
        C3348nc.m14764iG();
        this.mQACreateSessionCnt++;
        if (this.mMarkerRequestController == null) {
            this.mMarkerRequestController = new C3355nj();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d(QA_TAG, "create session at " + jCurrentTimeMillis);
        this.mMarkerRequestController.m14797a(this.mLocationLocGpsData, this.mBuildingId, this.mPreviewWidth, this.mPreviewHeight, new C3355nj.a() { // from class: com.baidu.ar.vps.marker.VisualManager.3
            @Override // com.baidu.p055ar.C3355nj.a
            /* JADX INFO: renamed from: a */
            public void mo14800a(boolean z10, String str, String str2, float[] fArr, String str3) {
                if (z10 && !TextUtils.isEmpty(str2)) {
                    VisualManager.this.mSession = str2;
                    C3348nc.m14765iH();
                    Log.d(VisualManager.QA_TAG, "start server session successfully at " + System.currentTimeMillis());
                    if (VisualManager.this.iMarkerTracker == null) {
                        VisualManager visualManager = VisualManager.this;
                        visualManager.iMarkerTracker = new MarkerARAlgoController(visualManager.mPreviewWidth, VisualManager.this.mPreviewHeight, fArr, str3, 30, VisualManager.this.mContext.getFilesDir().getAbsolutePath());
                        VisualManager visualManager2 = VisualManager.this;
                        visualManager2.onAlgoSoLoadedComplteCallback = visualManager2.createSoLoadedCallback(trackerType);
                    }
                    VisualManager.this.iMarkerTracker.loadAlgoSo(VisualManager.this.onAlgoSoLoadedComplteCallback);
                    if (VisualManager.this.mMarkerAlgoDataTrans == null) {
                        VisualManager visualManager3 = VisualManager.this;
                        visualManager3.mMarkerAlgoDataTrans = visualManager3.new C3513a(visualManager3);
                    }
                    VisualManager.this.iMarkerTracker.setDataProvider(VisualManager.this.mMarkerAlgoDataTrans);
                }
                if (VisualManager.this.iMarkerPositionCallback != null && !z10) {
                    VisualManager.this.iMarkerPositionCallback.onCreateSessionFail();
                }
                if (VisualManager.this.iMarkerStateListener != null) {
                    VisualManager.this.iMarkerStateListener.onSessionCreated(z10, str);
                    VisualManager.this.mQATimeStr.append("createsession " + VisualManager.this.mQACreateSessionCnt + " start " + jCurrentTimeMillis);
                    VisualManager.this.mQATimeStr.append("\n");
                    StringBuffer stringBuffer = VisualManager.this.mQATimeStr;
                    StringBuilder sb2 = new StringBuilder("createsession ");
                    sb2.append(VisualManager.this.mQACreateSessionCnt);
                    sb2.append(" ");
                    sb2.append(z10 ? "success" : "failed");
                    sb2.append(" ");
                    sb2.append(System.currentTimeMillis());
                    stringBuffer.append(sb2.toString());
                    VisualManager.this.mQATimeStr.append("\n");
                    Log.d(VisualManager.QA_TAG, "start client session successfully at " + System.currentTimeMillis());
                }
            }
        });
    }

    public float[] getLocationTransforms() {
        return this.mLocationTransforms;
    }

    public void initMarkerByTrackerType(TrackerType trackerType) {
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker == null) {
            return;
        }
        try {
            this.mTrackerType = trackerType;
            boolean z10 = iMarkerTracker.init(trackerType) == 0;
            this.mAlgoIsCreate = z10;
            if (z10) {
                C3348nc.m14766iI();
            }
            InterfaceC3145fx interfaceC3145fx = this.iMarkerPositionCallback;
            if (interfaceC3145fx == null || this.mAlgoIsCreate) {
                return;
            }
            interfaceC3145fx.onCreateVpasAlgoFail();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void loadMarkerSO(final TrackerType trackerType) {
        if (this.mDuMixResManager == null) {
            this.mDuMixResManager = (InterfaceC3204ib) C3276kr.m14516a(MANAGER_CLASS_NAME, new Class[]{Context.class}, new Object[]{this.mContext});
        }
        InterfaceC3204ib interfaceC3204ib = this.mDuMixResManager;
        if (interfaceC3204ib == null) {
            createSession(trackerType);
        } else {
            interfaceC3204ib.downloadARRes(ARType.MARKER, new ICallback() { // from class: com.baidu.ar.vps.marker.VisualManager.1
                @Override // com.baidu.p055ar.callback.ICallback
                public void run() {
                    VisualManager.this.createSession(trackerType);
                }
            });
            this.mDuMixResManager.setErrorCallback(new ICallbackWith<IDuMixResLoadTask>() { // from class: com.baidu.ar.vps.marker.VisualManager.2
                @Override // com.baidu.p055ar.callback.ICallbackWith
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void run(IDuMixResLoadTask iDuMixResLoadTask) {
                    Log.e(VisualManager.TAG, "ErrorCallback:" + iDuMixResLoadTask.getError());
                    if (VisualManager.this.iMarkerStateListener != null) {
                        VisualManager.this.iMarkerStateListener.onError(MarkerErrorCode.ERROR_DOWNLOAD_SO, "download so error!!!");
                    }
                }
            });
        }
    }

    public void onPause() {
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker != null) {
            iMarkerTracker.onTrackPause();
        }
        beMiddleEndTime();
    }

    public void onResume() {
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker != null) {
            iMarkerTracker.onTrackResume();
        }
    }

    @Override // com.baidu.p055ar.C3355nj.b
    public void onUploadProtobufResult(byte[] bArr, boolean z10) {
        Log.d(QA_TAG, "get server frame " + this.qaFrameCnt + " to server");
        this.qaFrameCnt = this.qaFrameCnt + 1;
        if (this.mGetLocationResultCode == -86) {
            Log.e(TAG, "current result is invalid");
            return;
        }
        if (bArr == null || bArr.length <= 0) {
            IMarkerStateListener iMarkerStateListener = this.iMarkerStateListener;
            if (iMarkerStateListener != null) {
                iMarkerStateListener.onError(MarkerErrorCode.ERROR_UPLOAD_PROTOBUF, "Server Inner Algo Error !!!");
                return;
            }
            return;
        }
        boolean z11 = this.mIsTrackingResult;
        if (!z11 && !z11) {
            this.mQATimeStr.append("positionFromServer " + this.mQALocateFrameCnt + " end " + System.currentTimeMillis());
            this.mQATimeStr.append("\n");
        }
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker != null) {
            if (!z10 && !this.mPreTrackingResult) {
                iMarkerTracker.transProtoDataJNIFromServer(null);
                return;
            }
            if (!this.mIsTrackingResult) {
                this.mQATimeStr.append("positionToJNI " + this.mQALocateFrameCnt + " start " + System.currentTimeMillis());
                this.mQATimeStr.append("\n");
            }
            this.iMarkerTracker.transProtoDataJNIFromServer(bArr);
        }
    }

    public void release() {
        beMiddleEndTime();
        fromBeginToEndTime();
        this.mMarkerAlgoDataTrans = null;
        if (this.mIsTrackingResult) {
            this.mPreTrackingStatisticsIntercept = false;
        }
        this.mIsTrackingResult = false;
        this.mPreTrackingResult = false;
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker != null) {
            iMarkerTracker.onTrackRelease();
            this.iMarkerTracker = null;
        }
        C3355nj c3355nj = this.mMarkerRequestController;
        if (c3355nj != null) {
            c3355nj.m14799iQ();
            this.mMarkerRequestController = null;
        }
    }

    public void releaseAlgo() {
        release();
    }

    public void resetAlgo() {
        if (this.mIsTrackingResult) {
            this.mPreTrackingStatisticsIntercept = false;
        }
        this.mIsTrackingResult = false;
        this.mPreTrackingResult = false;
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker != null) {
            iMarkerTracker.onTrackReset();
        }
    }

    public void setBaiduMapCuid(String str) {
        C3340mv.m14730cz(str);
    }

    public void setCameraParams(float[] fArr, float[] fArr2, int i10, double[] dArr) {
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker != null) {
            iMarkerTracker.setCameraParams(fArr, fArr2, i10, dArr);
        }
    }

    public void setMapIndoorParams(double[] dArr, String str) {
        if (dArr != null) {
            this.mLocationLocGpsData = new double[]{dArr[0], dArr[1]};
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mBuildingId = str;
    }

    public void setMarkerLocationTimeCallBack(IMarkerLocationTimeCallBack iMarkerLocationTimeCallBack) {
        this.iMarkerLocationTimeCallBack = iMarkerLocationTimeCallBack;
    }

    public void setMarkerStateListener(IMarkerStateListener iMarkerStateListener) {
        this.iMarkerStateListener = iMarkerStateListener;
    }

    public void setTrackerSessionCallback(OnTrackerSessionCallback onTrackerSessionCallback) {
        this.mOnTrackerSessionCallback = onTrackerSessionCallback;
    }

    public void setVisualLocatingServiceLocatingListener(InterfaceC3347nb interfaceC3347nb) {
        this.mVisualLocatingServiceLocatingListener = interfaceC3347nb;
    }

    public void setYUVFile(byte[] bArr, int i10, int i11, float[] fArr, float[] fArr2) {
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker == null || fArr == null || !this.mAlgoIsCreate || bArr == null || i10 < 0 || bArr.length <= 0) {
            return;
        }
        iMarkerTracker.onTrack(bArr, i10, i11, fArr, fArr2);
    }

    public void setiMarkerPositionCallback(InterfaceC3145fx interfaceC3145fx) {
        this.iMarkerPositionCallback = interfaceC3145fx;
    }

    public void updateGrative(float[] fArr) {
        this.mGrative = fArr;
    }

    public void updateTranslationPrior(TranslationPrior translationPrior) {
        IMarkerTracker iMarkerTracker = this.iMarkerTracker;
        if (iMarkerTracker != null) {
            iMarkerTracker.updateTranslationPrior(translationPrior);
        }
    }
}
