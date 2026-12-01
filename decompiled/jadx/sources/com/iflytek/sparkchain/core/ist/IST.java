package com.iflytek.sparkchain.core.ist;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class IST {
    private static final String TAG = "IST";
    private ISTCallbacks cbs;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    public class ISTError {
        private int code;
        private String errMsg;
        private String key;
        private String sid;

        public ISTError() {
        }

        public int getCode() {
            return this.code;
        }

        public String getErrMsg() {
            return this.errMsg;
        }

        public String getKey() {
            return this.key;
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

        public void setKey(String str) {
            this.key = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    public class ISTResult {
        private int code;
        private String key;
        private String rawResult;
        private String result;
        private String sid;
        private String taskId;
        private String taskStatus;
        private String taskType;
        private String url;

        public ISTResult() {
        }

        public int getCode() {
            return this.code;
        }

        public String getKey() {
            return this.key;
        }

        public String getRawResult() {
            return this.rawResult;
        }

        public String getResult() {
            return this.result;
        }

        public String getSid() {
            return this.sid;
        }

        public String getTaskId() {
            return this.taskId;
        }

        public String getTaskStatus() {
            return this.taskStatus;
        }

        public String getTaskType() {
            return this.taskType;
        }

        public String getUrl() {
            return this.url;
        }

        public void setCode(int i10) {
            this.code = i10;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setRawResult(String str) {
            this.rawResult = str;
        }

        public void setResult(String str) {
            this.result = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setTaskId(String str) {
            this.taskId = str;
        }

        public void setTaskStatus(String str) {
            this.taskStatus = str;
        }

        public void setTaskType(String str) {
            this.taskType = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.ist.IST$a */
    public class RunnableC10782a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f64164a;

        public RunnableC10782a(int i10) {
            this.f64164a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.v(IST.TAG, "raasrDestroy:index:" + this.f64164a);
            IST.this.istDestroy(this.f64164a);
        }
    }

    public IST() {
        this.sid = 0;
        this.sid = create();
    }

    private native int istCreate();

    private native int istCreateTask(int i10, String str, String str2, String str3, String str4, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void istDestroy(int i10);

    private native int istMpUpload(int i10, String str, String str2, int i11, int i12);

    private native int istQueryTask(int i10, String str, int i11);

    private native int istStop(int i10);

    private native int istUpload(int i10, String str, String str2, int i11);

    private native void setISTAccent(int i10, String str);

    private native void setISTCallbackUrl(int i10, String str);

    private native void setISTColloqproc(int i10, boolean z10);

    private native void setISTDhw(int i10, String str);

    private native void setISTDomain(int i10, String str);

    private native void setISTDuration(int i10, int i11);

    private native void setISTEnableSubtitle(int i10, int i11);

    private native void setISTLanguage(int i10, String str);

    private native void setISTLanguageType(int i10, int i11);

    private native void setISTOutputType(int i10, int i11);

    private native void setISTParamsBool(int i10, String str, boolean z10);

    private native void setISTParamsInt(int i10, String str, int i11);

    private native void setISTParamsStr(int i10, String str, String str2);

    private native void setISTPd(int i10, String str);

    private native void setISTPostprocON(int i10, int i11);

    private native void setISTRequestId(int i10, String str);

    private native void setISTSmoothproc(int i10, boolean z10);

    private native void setISTSpeakerNum(int i10, int i11);

    private native void setISTVsppOn(int i10, int i11);

    private native void setISTVto(int i10, int i11);

    public void accent(String str) {
        setISTAccent(this.sid, str);
    }

    public void callbackUrl(String str) {
        setISTCallbackUrl(this.sid, str);
    }

    public void colloqproc(boolean z10) {
        setISTColloqproc(this.sid, z10);
    }

    public int create() {
        return istCreate();
    }

    public int createTask(String str, String str2, String str3, String str4, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istCreateTask(this.sid, str, str2, str3, str4, iIncrementAndGet);
    }

    public void dhw(String str) {
        setISTDhw(this.sid, str);
    }

    public void domain(String str) {
        setISTDomain(this.sid, str);
    }

    public void duration(int i10) {
        setISTDuration(this.sid, i10);
    }

    public void enableSubtitle(int i10) {
        setISTEnableSubtitle(this.sid, i10);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new RunnableC10782a(this.sid), 1000L);
    }

    public void istErrorCallback(ISTError iSTError, int i10) {
        Log.i(TAG, "Java istErrorCallback");
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onError(iSTError, this.contextMap.get(Integer.valueOf(i10)));
        }
        this.contextMap.remove(Integer.valueOf(i10));
    }

    public void istProcessCallback(String str, int i10) {
        Log.i(TAG, "Java istProcessCallback");
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onProcess(str, this.contextMap.get(Integer.valueOf(i10)));
        }
    }

    public void istResultCallback(ISTResult iSTResult, int i10) {
        Log.i(TAG, "Java itsResultCallback");
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onResult(iSTResult, this.contextMap.get(Integer.valueOf(i10)));
        }
        if (iSTResult.getKey().equals("initUpload") || iSTResult.getKey().equals("uploadChunk")) {
            return;
        }
        this.contextMap.remove(Integer.valueOf(i10));
    }

    public void language(String str) {
        setISTLanguage(this.sid, str);
    }

    public void languageType(int i10) {
        setISTLanguageType(this.sid, i10);
    }

    public int mpUpload(String str, String str2, int i10, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istMpUpload(this.sid, str, str2, i10, iIncrementAndGet);
    }

    public void outputType(int i10) {
        setISTOutputType(this.sid, i10);
    }

    /* JADX INFO: renamed from: pd */
    public void m61760pd(String str) {
        setISTPd(this.sid, str);
    }

    public void postprocON(int i10) {
        setISTPostprocON(this.sid, i10);
    }

    public int queryTask(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istQueryTask(this.sid, str, iIncrementAndGet);
    }

    public void registerCallbacks(ISTCallbacks iSTCallbacks) {
        this.cbs = iSTCallbacks;
    }

    public void requestId(String str) {
        setISTRequestId(this.sid, str);
    }

    public void setParams(String str, int i10) {
        setISTParamsInt(this.sid, str, i10);
    }

    public void smoothproc(boolean z10) {
        setISTSmoothproc(this.sid, z10);
    }

    public void speakerNum(int i10) {
        setISTSpeakerNum(this.sid, i10);
    }

    public int stop() {
        return istStop(this.sid);
    }

    public int upload(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istUpload(this.sid, str, str2, iIncrementAndGet);
    }

    public void vsppOn(int i10) {
        setISTVsppOn(this.sid, i10);
    }

    public void vto(int i10) {
        setISTVto(this.sid, i10);
    }

    public void setParams(String str, String str2) {
        setISTParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z10) {
        setISTParamsBool(this.sid, str, z10);
    }
}
