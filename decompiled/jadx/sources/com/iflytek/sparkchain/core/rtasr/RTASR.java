package com.iflytek.sparkchain.core.rtasr;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.core.asr.RegionType;
import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class RTASR {
    private static final String TAG = "RTASR";
    private RTASRCallbacks cbs;
    private int sessionId;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();
    private AtomicBoolean isWrite = new AtomicBoolean(false);

    public class RtAsrError {
        private String OstContextId;
        private int code;
        private String errMsg;
        private String sid;

        public RtAsrError() {
        }

        public int getCode() {
            return this.code;
        }

        public String getErrMsg() {
            return this.errMsg;
        }

        public String getOstContextId() {
            return this.OstContextId;
        }

        public String getSid() {
            return this.sid;
        }

        public void setCode(int i10) {
            this.code = i10;
        }

        public void setErrMsg(String str) {
            this.errMsg = str;
        }

        public void setOstContextId(String str) {
            this.OstContextId = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    public class RtAsrResult {
        private String OstContextId;
        private String data;
        private String rawResult;
        private String sid;
        private int status;
        private RtTransResult transResult;

        public RtAsrResult() {
        }

        public String getData() {
            return this.data;
        }

        public String getOstContextId() {
            return this.OstContextId;
        }

        public String getRawResult() {
            return this.rawResult;
        }

        public String getSid() {
            return this.sid;
        }

        public int getStatus() {
            return this.status;
        }

        public RtTransResult getTransResult() {
            return this.transResult;
        }

        public void setData(String str) {
            this.data = str;
        }

        public void setOstContextId(String str) {
            this.OstContextId = str;
        }

        public void setRawResult(String str) {
            this.rawResult = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }

        public void setTransResult(RtTransResult rtTransResult) {
            this.transResult = rtTransResult;
        }
    }

    public class RtTransResult {
        private String dst;
        private String src;
        private int status;

        public RtTransResult() {
        }

        public String getDst() {
            return this.dst;
        }

        public String getSrc() {
            return this.src;
        }

        public int getStatus() {
            return this.status;
        }

        public void setDst(String str) {
            this.dst = str;
        }

        public void setSrc(String str) {
            this.src = str;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.rtasr.RTASR$a */
    public class RunnableC10786a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f64173a;

        public RunnableC10786a(int i10) {
            this.f64173a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.v(RTASR.TAG, "rtasrDestroy:index:" + this.f64173a);
            RTASR.this.rtasrDestroy(this.f64173a);
        }
    }

    public RTASR(String str, RegionType regionType) {
        this.sid = 0;
        this.sid = create(str == null ? "" : str, regionType);
    }

    private native int rtasrCreate(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void rtasrDestroy(int i10);

    private native int rtasrRegionCreate(String str, int i10);

    private native int rtasrStart(int i10, int i11);

    private native int rtasrStop(int i10, boolean z10);

    private native int rtasrWrite(int i10, byte[] bArr);

    private native void setRTASREngLangType(int i10, int i11);

    private native void setRTASRLang(int i10, String str);

    private native void setRTASROstAccent(int i10, String str);

    private native void setRTASROstAppVer(int i10, String str);

    private native void setRTASROstContextId(int i10, String str);

    private native void setRTASROstDeviceId(int i10, String str);

    private native void setRTASROstDeviceImei(int i10, String str);

    private native void setRTASROstDeviceImsi(int i10, String str);

    private native void setRTASROstDeviceMac(int i10, String str);

    private native void setRTASROstDeviceOther(int i10, String str);

    private native void setRTASROstDhw(int i10, String str);

    private native void setRTASROstDhwMod(int i10, int i11);

    private native void setRTASROstDid(int i10, String str);

    private native void setRTASROstDomain(int i10, String str);

    private native void setRTASROstDwa(int i10, String str);

    private native void setRTASROstDyhotws(int i10, int i11);

    private native void setRTASROstEncoding(int i10, String str);

    private native void setRTASROstEos(int i10, int i11);

    private native void setRTASROstFeatureList(int i10, Vector<String> vector);

    private native void setRTASROstFormat(int i10, String str);

    private native void setRTASROstFrameId(int i10, int i11);

    private native void setRTASROstLanguageType(int i10, int i11);

    private native void setRTASROstNetIsp(int i10, String str);

    private native void setRTASROstNetType(int i10, String str);

    private native void setRTASROstNunum(int i10, int i11);

    private native void setRTASROstPersonalization(int i10, String str, String str2);

    private native void setRTASROstPgsFlashFreq(int i10, int i11);

    private native void setRTASROstPgsnum(int i10, int i11);

    private native void setRTASROstPptaw(int i10, int i11);

    private native void setRTASROstRequestId(int i10, String str);

    private native void setRTASROstResId(int i10, String str);

    private native void setRTASROstRf(int i10, String str);

    private native void setRTASROstRlang(int i10, int i11);

    private native void setRTASROstRsgid(int i10, int i11);

    private native void setRTASROstSegMax(int i10, int i11);

    private native void setRTASROstSegMin(int i10, int i11);

    private native void setRTASROstSegWeight(int i10, float f10);

    private native void setRTASROstSpeexSize(int i10, int i11);

    private native void setRTASROstSpkdia(int i10, int i11);

    private native void setRTASROstUid(int i10, String str);

    private native void setRTASROstVto(int i10, int i11);

    private native void setRTASRParamsBool(int i10, String str, boolean z10);

    private native void setRTASRParamsInt(int i10, String str, int i11);

    private native void setRTASRParamsStr(int i10, String str, String str2);

    private native void setRTASRPd(int i10, String str);

    private native void setRTASRPunc(int i10, String str);

    private native void setRTASRRoleType(int i10, int i11);

    private native void setRTASRTargetLang(int i10, String str);

    private native void setRTASRTransStrategy(int i10, int i11);

    private native void setRTASRTransType(int i10, String str);

    private native void setRTASRVadMdn(int i10, int i11);

    public void OstAccent(String str) {
        setRTASROstAccent(this.sid, str);
    }

    public void OstAppVer(String str) {
        setRTASROstAppVer(this.sid, str);
    }

    public void OstContextId(String str) {
        setRTASROstContextId(this.sid, str);
    }

    public void OstDeviceId(String str) {
        setRTASROstDeviceId(this.sid, str);
    }

    public void OstDeviceImei(String str) {
        setRTASROstDeviceImei(this.sid, str);
    }

    public void OstDeviceImsi(String str) {
        setRTASROstDeviceImsi(this.sid, str);
    }

    public void OstDeviceMac(String str) {
        setRTASROstDeviceMac(this.sid, str);
    }

    public void OstDeviceOther(String str) {
        setRTASROstDeviceOther(this.sid, str);
    }

    public void OstDhw(String str) {
        setRTASROstDhw(this.sid, str);
    }

    public void OstDhwMod(int i10) {
        setRTASROstDhwMod(this.sid, i10);
    }

    public void OstDid(String str) {
        setRTASROstDid(this.sid, str);
    }

    public void OstDomain(String str) {
        setRTASROstDomain(this.sid, str);
    }

    public void OstDwa(String str) {
        setRTASROstDwa(this.sid, str);
    }

    public void OstDyhotws(int i10) {
        setRTASROstDyhotws(this.sid, i10);
    }

    public void OstEncoding(String str) {
        setRTASROstEncoding(this.sid, str);
    }

    public void OstEos(int i10) {
        setRTASROstEos(this.sid, i10);
    }

    public void OstFeatureList(Vector<String> vector) {
        setRTASROstFeatureList(this.sid, vector);
    }

    public void OstFormat(String str) {
        setRTASROstFormat(this.sid, str);
    }

    public void OstFrameId(int i10) {
        setRTASROstFrameId(this.sid, i10);
    }

    public void OstLanguageType(int i10) {
        setRTASROstLanguageType(this.sid, i10);
    }

    public void OstNetIsp(String str) {
        setRTASROstNetIsp(this.sid, str);
    }

    public void OstNetType(String str) {
        setRTASROstNetType(this.sid, str);
    }

    public void OstNunum(int i10) {
        setRTASROstNunum(this.sid, i10);
    }

    public void OstPersonalization(String str, String str2) {
        setRTASROstPersonalization(this.sid, str, str2);
    }

    public void OstPgsFlashFreq(int i10) {
        setRTASROstPgsFlashFreq(this.sid, i10);
    }

    public void OstPgsnum(int i10) {
        setRTASROstPgsnum(this.sid, i10);
    }

    public void OstPptaw(int i10) {
        setRTASROstPptaw(this.sid, i10);
    }

    public void OstRequestId(String str) {
        setRTASROstRequestId(this.sid, str);
    }

    public void OstResId(String str) {
        setRTASROstResId(this.sid, str);
    }

    public void OstRf(String str) {
        setRTASROstRf(this.sid, str);
    }

    public void OstRlang(int i10) {
        setRTASROstRlang(this.sid, i10);
    }

    public void OstRsgid(int i10) {
        setRTASROstRsgid(this.sid, i10);
    }

    public void OstSegMax(int i10) {
        setRTASROstSegMax(this.sid, i10);
    }

    public void OstSegMin(int i10) {
        setRTASROstSegMin(this.sid, i10);
    }

    public void OstSegWeight(float f10) {
        setRTASROstSegWeight(this.sid, f10);
    }

    public void OstSpeexSize(int i10) {
        setRTASROstSpeexSize(this.sid, i10);
    }

    public void OstSpkdia(int i10) {
        setRTASROstSpkdia(this.sid, i10);
    }

    public void OstUid(String str) {
        setRTASROstUid(this.sid, str);
    }

    public void OstVto(int i10) {
        setRTASROstVto(this.sid, i10);
    }

    public int create(String str, RegionType regionType) {
        return rtasrRegionCreate(str, regionType.getValue());
    }

    public void engLangType(int i10) {
        setRTASREngLangType(this.sid, i10);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new RunnableC10786a(this.sid), 1000L);
    }

    public void lang(String str) {
        setRTASRLang(this.sid, str);
    }

    /* JADX INFO: renamed from: pd */
    public void m61762pd(String str) {
        setRTASRPd(this.sid, str);
    }

    public void punc(String str) {
        setRTASRPunc(this.sid, str);
    }

    public void registerCallbacks(RTASRCallbacks rTASRCallbacks) {
        this.cbs = rTASRCallbacks;
    }

    public void roleType(int i10) {
        setRTASRRoleType(this.sid, i10);
    }

    public void rtasrErrorCallback(RtAsrError rtAsrError, int i10) {
        Log.i(TAG, "Java rtasrErrorCallback");
        RTASRCallbacks rTASRCallbacks = this.cbs;
        if (rTASRCallbacks != null) {
            rTASRCallbacks.onError(rtAsrError, this.contextMap.get(Integer.valueOf(i10)));
        }
        this.sessionId = i10;
        this.contextMap.remove(Integer.valueOf(i10));
    }

    public void rtasrResultCallback(RtAsrResult rtAsrResult, int i10) {
        Log.i(TAG, "Java rtasrResultCallback");
        if (rtAsrResult == null) {
            return;
        }
        this.sessionId = i10;
        RTASRCallbacks rTASRCallbacks = this.cbs;
        if (rTASRCallbacks != null) {
            rTASRCallbacks.onResult(rtAsrResult, this.contextMap.get(Integer.valueOf(i10)));
        }
        if (rtAsrResult.getStatus() == 3) {
            this.contextMap.remove(Integer.valueOf(i10));
        }
    }

    public void setParams(String str, int i10) {
        setRTASRParamsInt(this.sid, str, i10);
    }

    public int start(Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return rtasrStart(this.sid, iIncrementAndGet);
    }

    public int stop() {
        return rtasrStop(this.sid, false);
    }

    public void targetLang(String str) {
        setRTASRTargetLang(this.sid, str);
    }

    public void transStrategy(int i10) {
        setRTASRTransStrategy(this.sid, i10);
    }

    public void transType(String str) {
        setRTASRTransType(this.sid, str);
    }

    public void vadMdn(int i10) {
        setRTASRVadMdn(this.sid, i10);
    }

    public int write(byte[] bArr) {
        return rtasrWrite(this.sid, bArr);
    }

    public void setParams(String str, String str2) {
        setRTASRParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z10) {
        setRTASRParamsBool(this.sid, str, z10);
    }

    public int stop(boolean z10) {
        return rtasrStop(this.sid, z10);
    }

    public int create(String str) {
        return rtasrCreate(str);
    }

    public RTASR(String str) {
        this.sid = 0;
        this.sid = create(str);
    }
}
