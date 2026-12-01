package com.iflytek.sparkchain.core.raasr;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.core.asr.RegionType;
import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class RAASR {
    private static final String TAG = "RAASR";
    private RAASRCallbacks cbs;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    public class RaAsrError {
        private String OstSid;
        private String OstTaskId;
        private String OstTaskStatus;
        private String OstTaskType;
        private int code;
        private String errMsg;
        private int failType;
        private String orderId;

        public RaAsrError() {
        }

        public int getCode() {
            return this.code;
        }

        public String getErrMsg() {
            return this.errMsg;
        }

        public int getFailType() {
            return this.failType;
        }

        public String getOrderId() {
            return this.orderId;
        }

        public String getOstSid() {
            return this.OstSid;
        }

        public String getOstTaskId() {
            return this.OstTaskId;
        }

        public String getOstTaskStatus() {
            return this.OstTaskStatus;
        }

        public String getOstTaskType() {
            return this.OstTaskType;
        }

        public void setCode(int i10) {
            this.code = i10;
        }

        public void setErrMsg(String str) {
            this.errMsg = str;
        }

        public void setFailType(int i10) {
            this.failType = i10;
        }

        public void setOrderId(String str) {
            this.orderId = str;
        }

        public void setOstSid(String str) {
            this.OstSid = str;
        }

        public void setOstTaskId(String str) {
            this.OstTaskId = str;
        }

        public void setOstTaskStatus(String str) {
            this.OstTaskStatus = str;
        }

        public void setOstTaskType(String str) {
            this.OstTaskType = str;
        }
    }

    public class RaAsrResult {
        private String OstSid;
        private String OstTaskId;
        private String OstTaskStatus;
        private String OstTaskType;
        private int code;
        private long expireTime;
        private String orderId;
        private String orderResult;
        private long originalDuration;
        private long realDuration;
        private int status;
        private int taskEstimateTime;
        private RaAsrTransResult[] transResult;

        public RaAsrResult() {
        }

        public int getCode() {
            return this.code;
        }

        public long getExpireTime() {
            return this.expireTime;
        }

        public String getOrderId() {
            return this.orderId;
        }

        public String getOrderResult() {
            return this.orderResult;
        }

        public long getOriginalDuration() {
            return this.originalDuration;
        }

        public String getOstSid() {
            return this.OstSid;
        }

        public String getOstTaskId() {
            return this.OstTaskId;
        }

        public String getOstTaskStatus() {
            return this.OstTaskStatus;
        }

        public String getOstTaskType() {
            return this.OstTaskType;
        }

        public long getRealDuration() {
            return this.realDuration;
        }

        public int getStatus() {
            return this.status;
        }

        public int getTaskEstimateTime() {
            return this.taskEstimateTime;
        }

        public RaAsrTransResult[] getTransResult() {
            return this.transResult;
        }

        public void setCode(int i10) {
            this.code = i10;
        }

        public void setExpireTime(long j10) {
            this.expireTime = j10;
        }

        public void setOrderId(String str) {
            this.orderId = str;
        }

        public void setOrderResult(String str) {
            this.orderResult = str;
        }

        public void setOriginalDuration(long j10) {
            this.originalDuration = j10;
        }

        public void setOstSid(String str) {
            this.OstSid = str;
        }

        public void setOstTaskId(String str) {
            this.OstTaskId = str;
        }

        public void setOstTaskStatus(String str) {
            this.OstTaskStatus = str;
        }

        public void setOstTaskType(String str) {
            this.OstTaskType = str;
        }

        public void setRealDuration(long j10) {
            this.realDuration = j10;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }

        public void setTaskEstimateTime(int i10) {
            this.taskEstimateTime = i10;
        }

        public void setTransResult(RaAsrTransResult[] raAsrTransResultArr) {
            this.transResult = raAsrTransResultArr;
        }
    }

    public class RaAsrTransResult {

        /* JADX INFO: renamed from: bg */
        private int f64169bg;
        private String dst;

        /* JADX INFO: renamed from: ed */
        private int f64170ed;
        private String[] roles;
        private String segId;
        private String[] tags;

        public RaAsrTransResult() {
        }

        public int getBg() {
            return this.f64169bg;
        }

        public String getDst() {
            return this.dst;
        }

        public int getEd() {
            return this.f64170ed;
        }

        public String[] getRoles() {
            return this.roles;
        }

        public String getSegId() {
            return this.segId;
        }

        public String[] getTags() {
            return this.tags;
        }

        public void setBg(int i10) {
            this.f64169bg = i10;
        }

        public void setDst(String str) {
            this.dst = str;
        }

        public void setEd(int i10) {
            this.f64170ed = i10;
        }

        public void setRoles(String[] strArr) {
            this.roles = strArr;
        }

        public void setSegId(String str) {
            this.segId = str;
        }

        public void setTags(String[] strArr) {
            this.tags = strArr;
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.raasr.RAASR$a */
    public class RunnableC10785a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f64171a;

        public RunnableC10785a(int i10) {
            this.f64171a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.v(RAASR.TAG, "raasrDestroy:index:" + this.f64171a);
            RAASR.this.raasrDestroy(this.f64171a);
        }
    }

    public RAASR(String str, RegionType regionType) {
        this.sid = 0;
        this.sid = create(str == null ? "" : str, regionType);
    }

    private native int raasrCreate(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void raasrDestroy(int i10);

    private native int raasrGetResultOnceAsync(int i10, String str, int i11);

    private native int raasrOstCancelTask(int i10, String str, String str2, int i11);

    private native int raasrOstDeleteTask(int i10, String str, String str2, int i11);

    private native int raasrOstRetryTask(int i10, String str, int i11);

    private native int raasrRegionCreate(String str, int i10);

    private native int raasrStop(int i10);

    private native int raasrUploadAsync(int i10, String str, String str2, int i11);

    private native void setRAASRAudioMode(int i10, String str);

    private native void setRAASRAudioUrl(int i10, String str);

    private native void setRAASRCallbackUrl(int i10, String str);

    private native void setRAASRCandidate(int i10, int i11);

    private native void setRAASREngColloqproc(int i10, boolean z10);

    private native void setRAASREngRlang(int i10, int i11);

    private native void setRAASREngSegMax(int i10, int i11);

    private native void setRAASREngSegMin(int i10, int i11);

    private native void setRAASREngSegWeight(int i10, float f10);

    private native void setRAASREngSmoothproc(int i10, boolean z10);

    private native void setRAASREngVadMargin(int i10, int i11);

    private native void setRAASREngVadMdn(int i10, int i11);

    private native void setRAASRHotWord(int i10, String str);

    private native void setRAASRLanguage(int i10, String str);

    private native void setRAASRLanguageType(int i10, int i11);

    private native void setRAASROstAppVer(int i10, String str);

    private native void setRAASROstAudioSize(int i10, int i11);

    private native void setRAASROstAudioSrc(int i10, String str);

    private native void setRAASROstCallbackKey(int i10, String str);

    private native void setRAASROstCallbackSecret(int i10, String str);

    private native void setRAASROstCombineMax(int i10, int i11);

    private native void setRAASROstDeviceId(int i10, String str);

    private native void setRAASROstDeviceImei(int i10, String str);

    private native void setRAASROstDeviceImsi(int i10, String str);

    private native void setRAASROstDeviceMac(int i10, String str);

    private native void setRAASROstDeviceOther(int i10, String str);

    private native void setRAASROstDhw(int i10, String str);

    private native void setRAASROstDuration(int i10, int i11);

    private native void setRAASROstEnableSubtitle(int i10, int i11);

    private native void setRAASROstEncoding(int i10, String str);

    private native void setRAASROstFeatureList(int i10, Vector<String> vector);

    private native void setRAASROstFormat(int i10, String str);

    private native void setRAASROstNbest(int i10, int i11);

    private native void setRAASROstNetIsp(int i10, String str);

    private native void setRAASROstNetType(int i10, String str);

    private native void setRAASROstNunum(int i10, int i11);

    private native void setRAASROstOutputType(int i10, int i11);

    private native void setRAASROstPersonalization(int i10, String str, String str2);

    private native void setRAASROstPostprocOn(int i10, int i11);

    private native void setRAASROstProcinfoOn(int i10, int i11);

    private native void setRAASROstResId(int i10, String str);

    private native void setRAASROstResUrl(int i10, String str);

    private native void setRAASROstResegment(int i10, int i11);

    private native void setRAASROstSpeakerNum(int i10, int i11);

    private native void setRAASROstTaskType(int i10, String str);

    private native void setRAASROstUid(int i10, String str);

    private native void setRAASROstVsppOn(int i10, int i11);

    private native void setRAASROstVto(int i10, int i11);

    private native void setRAASRParamsBool(int i10, String str, boolean z10);

    private native void setRAASRParamsInt(int i10, String str, int i11);

    private native void setRAASRParamsStr(int i10, String str, String str2);

    private native void setRAASRPd(int i10, String str);

    private native void setRAASRResultType(int i10, String str);

    private native void setRAASRRoleNum(int i10, int i11);

    private native void setRAASRRoleType(int i10, int i11);

    private native void setRAASRStandardWav(int i10, int i11);

    private native void setRAASRTrackMode(int i10, int i11);

    private native void setRAASRTransLanguage(int i10, String str);

    private native void setRAASRTransMode(int i10, int i11);

    public void OstAppVer(String str) {
        setRAASROstAppVer(this.sid, str);
    }

    public void OstAudioSize(int i10) {
        setRAASROstAudioSize(this.sid, i10);
    }

    public void OstAudioSrc(String str) {
        setRAASROstAudioSrc(this.sid, str);
    }

    public void OstCallbackKey(String str) {
        setRAASROstCallbackKey(this.sid, str);
    }

    public void OstCallbackSecret(String str) {
        setRAASROstCallbackSecret(this.sid, str);
    }

    public int OstCancelTask(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrOstCancelTask(this.sid, str, str2, iIncrementAndGet);
    }

    public void OstCombineMax(int i10) {
        setRAASROstCombineMax(this.sid, i10);
    }

    public int OstDeleteTask(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrOstDeleteTask(this.sid, str, str2, iIncrementAndGet);
    }

    public void OstDeviceId(String str) {
        setRAASROstDeviceId(this.sid, str);
    }

    public void OstDeviceImei(String str) {
        setRAASROstDeviceImei(this.sid, str);
    }

    public void OstDeviceImsi(String str) {
        setRAASROstDeviceImsi(this.sid, str);
    }

    public void OstDeviceMac(String str) {
        setRAASROstDeviceMac(this.sid, str);
    }

    public void OstDeviceOther(String str) {
        setRAASROstDeviceOther(this.sid, str);
    }

    public void OstDhw(String str) {
        setRAASROstDhw(this.sid, str);
    }

    public void OstDuration(int i10) {
        setRAASROstDuration(this.sid, i10);
    }

    public void OstEnableSubtitle(int i10) {
        setRAASROstEnableSubtitle(this.sid, i10);
    }

    public void OstEncoding(String str) {
        setRAASROstEncoding(this.sid, str);
    }

    public void OstFeatureList(Vector<String> vector) {
        setRAASROstFeatureList(this.sid, vector);
    }

    public void OstFormat(String str) {
        setRAASROstFormat(this.sid, str);
    }

    public void OstNbest(int i10) {
        setRAASROstNbest(this.sid, i10);
    }

    public void OstNetIsp(String str) {
        setRAASROstNetIsp(this.sid, str);
    }

    public void OstNetType(String str) {
        setRAASROstNetType(this.sid, str);
    }

    public void OstNunum(int i10) {
        setRAASROstNunum(this.sid, i10);
    }

    public void OstOutputType(int i10) {
        setRAASROstOutputType(this.sid, i10);
    }

    public void OstPersonalization(String str, String str2) {
        setRAASROstPersonalization(this.sid, str, str2);
    }

    public void OstPostprocOn(int i10) {
        setRAASROstPostprocOn(this.sid, i10);
    }

    public void OstProcinfoOn(int i10) {
        setRAASROstProcinfoOn(this.sid, i10);
    }

    public void OstResId(String str) {
        setRAASROstResId(this.sid, str);
    }

    public void OstResUrl(String str) {
        setRAASROstResUrl(this.sid, str);
    }

    public void OstResegment(int i10) {
        setRAASROstResegment(this.sid, i10);
    }

    public int OstRetryTask(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrOstRetryTask(this.sid, str, iIncrementAndGet);
    }

    public void OstSpeakerNum(int i10) {
        setRAASROstSpeakerNum(this.sid, i10);
    }

    public void OstTaskType(String str) {
        setRAASROstTaskType(this.sid, str);
    }

    public void OstUid(String str) {
        setRAASROstUid(this.sid, str);
    }

    public void OstVsppOn(int i10) {
        setRAASROstVsppOn(this.sid, i10);
    }

    public void OstVto(int i10) {
        setRAASROstVto(this.sid, i10);
    }

    public void audioMode(String str) {
        setRAASRAudioMode(this.sid, str);
    }

    public void audioUrl(String str) {
        setRAASRAudioUrl(this.sid, str);
    }

    public void callbackUrl(String str) {
        setRAASRCallbackUrl(this.sid, str);
    }

    public void candidate(int i10) {
        setRAASRCandidate(this.sid, i10);
    }

    public int create(String str, RegionType regionType) {
        return raasrRegionCreate(str, regionType.getValue());
    }

    public void engColloqproc(boolean z10) {
        setRAASREngColloqproc(this.sid, z10);
    }

    public void engRlang(int i10) {
        setRAASREngRlang(this.sid, i10);
    }

    public void engSegMax(int i10) {
        setRAASREngSegMax(this.sid, i10);
    }

    public void engSegMin(int i10) {
        setRAASREngSegMin(this.sid, i10);
    }

    public void engSegWeight(float f10) {
        setRAASREngSegWeight(this.sid, f10);
    }

    public void engSmoothproc(boolean z10) {
        setRAASREngSmoothproc(this.sid, z10);
    }

    public void engVadMargin(int i10) {
        setRAASREngVadMargin(this.sid, i10);
    }

    public void engVadMdn(int i10) {
        setRAASREngVadMdn(this.sid, i10);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new RunnableC10785a(this.sid), 1000L);
    }

    public int getResultOnceAsync(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrGetResultOnceAsync(this.sid, str, iIncrementAndGet);
    }

    public void hotWord(String str) {
        setRAASRHotWord(this.sid, str);
    }

    public void language(String str) {
        setRAASRLanguage(this.sid, str);
    }

    public void languageType(int i10) {
        setRAASRLanguageType(this.sid, i10);
    }

    /* JADX INFO: renamed from: pd */
    public void m61761pd(String str) {
        setRAASRPd(this.sid, str);
    }

    public void raasrErrorCallback(RaAsrError raAsrError, int i10) {
        Log.i(TAG, "Java raasrErrorCallback");
        RAASRCallbacks rAASRCallbacks = this.cbs;
        if (rAASRCallbacks != null) {
            rAASRCallbacks.onError(raAsrError, this.contextMap.get(Integer.valueOf(i10)));
        }
        this.contextMap.remove(Integer.valueOf(i10));
    }

    public void raasrProcessCallback(double d10, double d11, double d12, double d13, int i10) {
        RAASRCallbacks rAASRCallbacks = this.cbs;
        if (rAASRCallbacks != null) {
            rAASRCallbacks.onProcess(d10, d11, d12, d13, this.contextMap.get(Integer.valueOf(i10)));
        }
    }

    public void raasrResultCallback(RaAsrResult raAsrResult, int i10) {
        Log.i(TAG, "Java raasrResultCallback");
        RAASRCallbacks rAASRCallbacks = this.cbs;
        if (rAASRCallbacks != null) {
            rAASRCallbacks.onResult(raAsrResult, this.contextMap.get(Integer.valueOf(i10)));
        }
        this.contextMap.remove(Integer.valueOf(i10));
    }

    public void registerCallbacks(RAASRCallbacks rAASRCallbacks) {
        this.cbs = rAASRCallbacks;
    }

    public void resultType(String str) {
        setRAASRResultType(this.sid, str);
    }

    public void roleNum(int i10) {
        setRAASRRoleNum(this.sid, i10);
    }

    public void roleType(int i10) {
        setRAASRRoleType(this.sid, i10);
    }

    public void setParams(String str, int i10) {
        setRAASRParamsInt(this.sid, str, i10);
    }

    public void standardWav(int i10) {
        setRAASRStandardWav(this.sid, i10);
    }

    public int stop() {
        return raasrStop(this.sid);
    }

    public void trackMode(int i10) {
        setRAASRTrackMode(this.sid, i10);
    }

    public void transLanguage(String str) {
        setRAASRTransLanguage(this.sid, str);
    }

    public void transMode(int i10) {
        setRAASRTransMode(this.sid, i10);
    }

    public int uploadAsync(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrUploadAsync(this.sid, str, str2, iIncrementAndGet);
    }

    public void setParams(String str, String str2) {
        setRAASRParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z10) {
        setRAASRParamsBool(this.sid, str, z10);
    }

    public int create(String str) {
        return raasrCreate(str);
    }

    public RAASR(String str) {
        this.sid = 0;
        this.sid = create(str);
    }
}
