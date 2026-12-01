package com.iflytek.sparkchain.core.its;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.utils.log.LogUtil;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class ITS {
    private static final String TAG = "ITS";
    private ITSCallbacks cbs;
    private HashMap<Integer, Object> contextMap;
    private TransType mType;
    protected int sid;
    private AtomicInteger usrTagId;

    public static class ITSError {
        private int code;
        private String errMsg;
        private String sid;

        public int getCode() {
            return this.code;
        }

        public String getErrMsg() {
            return this.errMsg;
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

        public void setSid(String str) {
            this.sid = str;
        }
    }

    public static class ITSResult {
        private String from;
        private String sid;
        private int status;

        /* JADX INFO: renamed from: to */
        private String f64166to;
        private TransResult transResult;

        public String getFrom() {
            return this.from;
        }

        public String getSid() {
            return this.sid;
        }

        public int getStatus() {
            return this.status;
        }

        public String getTo() {
            return this.f64166to;
        }

        public TransResult getTransResult() {
            return this.transResult;
        }

        public void setFrom(String str) {
            this.from = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }

        public void setTo(String str) {
            this.f64166to = str;
        }

        public void setTransResult(TransResult transResult) {
            this.transResult = transResult;
        }
    }

    public static class TransResult {
        private String dst;
        private String src;

        public String getDst() {
            return this.dst;
        }

        public String getSrc() {
            return this.src;
        }

        public void setDst(String str) {
            this.dst = str;
        }

        public void setSrc(String str) {
            this.src = str;
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.its.ITS$a */
    public class RunnableC10783a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f64167a;

        public RunnableC10783a(int i10) {
            this.f64167a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            LogUtil.m61796v(ITS.TAG, "rtasrDestroy:index:" + this.f64167a);
            ITS.this.itsDestroy(this.f64167a);
        }
    }

    public ITS() {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        TransType transType = TransType.ITRANS;
        this.mType = transType;
        this.sid = create(transType);
    }

    private native int itsArun(int i10, String str, int i11);

    private native int itsCreate(String str, String str2, int i10);

    private native int itsCreateType(int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public native void itsDestroy(int i10);

    private native void setITSFromlanguage(int i10, String str);

    private native void setITSResId(int i10, String str);

    private native void setITSTolanguage(int i10, String str);

    public int arun(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return itsArun(this.sid, str, iIncrementAndGet);
    }

    public int create(TransType transType) {
        return itsCreateType(transType.ordinal());
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new RunnableC10783a(this.sid), 1000L);
    }

    public void fromlanguage(String str) {
        setITSFromlanguage(this.sid, str);
    }

    public void itsErrorCallback(ITSError iTSError, int i10) {
        Log.i(TAG, "Java itsErrorCallback");
        ITSCallbacks iTSCallbacks = this.cbs;
        if (iTSCallbacks != null) {
            iTSCallbacks.onError(iTSError, this.contextMap.get(Integer.valueOf(i10)));
        }
        this.contextMap.remove(Integer.valueOf(i10));
    }

    public void itsResultCallback(ITSResult iTSResult, int i10) {
        Log.i(TAG, "Java itsResultCallback");
        ITSCallbacks iTSCallbacks = this.cbs;
        if (iTSCallbacks != null) {
            iTSCallbacks.onResult(iTSResult, this.contextMap.get(Integer.valueOf(i10)));
        }
        if (iTSResult.getStatus() == 3) {
            this.contextMap.remove(Integer.valueOf(i10));
        }
    }

    public void registerCallbacks(ITSCallbacks iTSCallbacks) {
        this.cbs = iTSCallbacks;
    }

    public void resId(String str) {
        setITSResId(this.sid, str);
    }

    public void tolanguage(String str) {
        setITSTolanguage(this.sid, str);
    }

    public int create(String str, String str2, TransType transType) {
        return itsCreate(str, str2, transType.ordinal());
    }

    public ITS(TransType transType) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.mType = TransType.ITRANS;
        this.sid = create(transType);
    }

    public ITS(String str, String str2, TransType transType) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.mType = TransType.ITRANS;
        this.sid = create(str, str2, transType);
    }
}
