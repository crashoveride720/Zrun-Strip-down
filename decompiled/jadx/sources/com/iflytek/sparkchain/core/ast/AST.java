package com.iflytek.sparkchain.core.ast;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.core.asr.RegionType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class AST {
    private static final String TAG = "AST";
    private ASTCallbacks cbs;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    public class ASTError {
        private String code;
        private String desc;
        private String detail;
        private String fnType;
        private String normal;
        private String resType;
        private String sid;

        public ASTError() {
        }

        public String getCode() {
            return this.code;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getDetail() {
            return this.detail;
        }

        public String getFnType() {
            return this.fnType;
        }

        public String getNormal() {
            return this.normal;
        }

        public String getResType() {
            return this.resType;
        }

        public String getSid() {
            return this.sid;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setDesc(String str) {
            this.desc = str;
        }

        public void setDetail(String str) {
            this.detail = str;
        }

        public void setFnType(String str) {
            this.fnType = str;
        }

        public void setNormal(String str) {
            this.normal = str;
        }

        public void setResType(String str) {
            this.resType = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    public class ASTHotwordsResult {
        private String engineUid;
        private String hotWord;
        private int hotWordId;
        private String lang;
        private String resId;
        private String sid;

        public ASTHotwordsResult() {
        }

        public String getEngineUid() {
            return this.engineUid;
        }

        public String getHotWord() {
            return this.hotWord;
        }

        public int getHotWordId() {
            return this.hotWordId;
        }

        public String getLang() {
            return this.lang;
        }

        public String getResId() {
            return this.resId;
        }

        public String getSid() {
            return this.sid;
        }

        public void setEngineUid(String str) {
            this.engineUid = str;
        }

        public void setHotWord(String str) {
            this.hotWord = str;
        }

        public void setHotWordId(int i10) {
            this.hotWordId = i10;
        }

        public void setLang(String str) {
            this.lang = str;
        }

        public void setResId(String str) {
            this.resId = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    public class ASTResult {
        private String contextId;
        private String data;
        private ASTHotwordsResult hotwordsResult;
        private int isEnd;
        private String rawResult;
        private String replaceListId;
        private String replaceListSid;
        private String resType;
        private String sessionId;
        private int status;
        private String transReplaceWordId;
        private ASTTransResult transResult;
        private ASTTtsResult ttsResult;
        private ASTVoicePrintResult voicePrintResult;

        public ASTResult() {
        }

        public String getContextId() {
            return this.contextId;
        }

        public String getData() {
            return this.data;
        }

        public ASTHotwordsResult getHotwordsResult() {
            return this.hotwordsResult;
        }

        public int getIsEnd() {
            return this.isEnd;
        }

        public String getRawResult() {
            return this.rawResult;
        }

        public String getReplaceListId() {
            return this.replaceListId;
        }

        public String getReplaceListSid() {
            return this.replaceListSid;
        }

        public String getResType() {
            return this.resType;
        }

        public String getSessionId() {
            return this.sessionId;
        }

        public int getStatus() {
            return this.status;
        }

        public String getTransReplaceWordId() {
            return this.transReplaceWordId;
        }

        public ASTTransResult getTransResult() {
            return this.transResult;
        }

        public ASTTtsResult getTtsResult() {
            return this.ttsResult;
        }

        public ASTVoicePrintResult getVoicePrintResult() {
            return this.voicePrintResult;
        }

        public void setContextId(String str) {
            this.contextId = str;
        }

        public void setData(String str) {
            this.data = str;
        }

        public void setHotwordsResult(ASTHotwordsResult aSTHotwordsResult) {
            this.hotwordsResult = aSTHotwordsResult;
        }

        public void setIsEnd(int i10) {
            this.isEnd = i10;
        }

        public void setRawResult(String str) {
            this.rawResult = str;
        }

        public void setReplaceListId(String str) {
            this.replaceListId = str;
        }

        public void setReplaceListSid(String str) {
            this.replaceListSid = str;
        }

        public void setResType(String str) {
            this.resType = str;
        }

        public void setSessionId(String str) {
            this.sessionId = str;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }

        public void setTransReplaceWordId(String str) {
            this.transReplaceWordId = str;
        }

        public void setTransResult(ASTTransResult aSTTransResult) {
            this.transResult = aSTTransResult;
        }

        public void setTtsResult(ASTTtsResult aSTTtsResult) {
            this.ttsResult = aSTTtsResult;
        }

        public void setVoicePrintResult(ASTVoicePrintResult aSTVoicePrintResult) {
            this.voicePrintResult = aSTVoicePrintResult;
        }
    }

    public class ASTTransResult {
        private String dst;
        private String dst_fixed_part;
        private boolean end;
        private String from;
        private String isFinal;
        private String isOver;
        private String src;

        /* JADX INFO: renamed from: to */
        private String f64139to;
        private int type;

        public ASTTransResult() {
        }

        public String getDst() {
            return this.dst;
        }

        public String getDst_fixed_part() {
            return this.dst_fixed_part;
        }

        public String getFrom() {
            return this.from;
        }

        public String getIsFinal() {
            return this.isFinal;
        }

        public String getIsOver() {
            return this.isOver;
        }

        public String getSrc() {
            return this.src;
        }

        public String getTo() {
            return this.f64139to;
        }

        public int getType() {
            return this.type;
        }

        public boolean isEnd() {
            return this.end;
        }

        public void setDst(String str) {
            this.dst = str;
        }

        public void setDst_fixed_part(String str) {
            this.dst_fixed_part = str;
        }

        public void setEnd(boolean z10) {
            this.end = z10;
        }

        public void setFrom(String str) {
            this.from = str;
        }

        public void setIsFinal(String str) {
            this.isFinal = str;
        }

        public void setIsOver(String str) {
            this.isOver = str;
        }

        public void setSrc(String str) {
            this.src = str;
        }

        public void setTo(String str) {
            this.f64139to = str;
        }

        public void setType(int i10) {
            this.type = i10;
        }
    }

    public class ASTTtsResult {
        private byte[] audio;
        private String engine;
        private String lang;
        private int len;
        private String rawResult;
        private int status;

        public ASTTtsResult() {
        }

        public byte[] getAudio() {
            return this.audio;
        }

        public String getEngine() {
            return this.engine;
        }

        public String getLang() {
            return this.lang;
        }

        public int getLen() {
            return this.len;
        }

        public String getRawResult() {
            return this.rawResult;
        }

        public int getStatus() {
            return this.status;
        }

        public void setAudio(byte[] bArr) {
            this.audio = bArr;
        }

        public void setEngine(String str) {
            this.engine = str;
        }

        public void setLang(String str) {
            this.lang = str;
        }

        public void setLen(int i10) {
            this.len = i10;
        }

        public void setRawResult(String str) {
            this.rawResult = str;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }
    }

    public class ASTVoicePrintResult {
        private String delFailIds;
        private String featureId;
        private String sid;
        private int status;

        public ASTVoicePrintResult() {
        }

        public String getDelFailIds() {
            return this.delFailIds;
        }

        public String getFeatureId() {
            return this.featureId;
        }

        public String getSid() {
            return this.sid;
        }

        public int getStatus() {
            return this.status;
        }

        public void setDelFailIds(String str) {
            this.delFailIds = str;
        }

        public void setFeatureId(String str) {
            this.featureId = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.ast.AST$a */
    public class RunnableC10776a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f64140a;

        public RunnableC10776a(int i10) {
            this.f64140a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.v(AST.TAG, "astDestroy:index:" + this.f64140a);
            AST.this.astDestroy(this.f64140a);
        }
    }

    public AST() {
        this.sid = 0;
        this.sid = create();
    }

    private native int astCreate();

    private native int astDeleteReplaceList(int i10, String str, int i11);

    private native int astDeleteVoicePrint(int i10, List<String> list, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void astDestroy(int i10);

    private native int astQueryHotwords(int i10, int i11, int i12);

    private native int astRegionCreate(int i10);

    private native int astRegisterVoicePrint(int i10, byte[] bArr, String str, int i11);

    private native int astSetHotwords(int i10, String str);

    private native int astSetReplaceWords(int i10, Map<String, String> map);

    private native int astSetTransLists(int i10, Map<String, String> map);

    private native int astStart(int i10, String str, String str2, int i11, int i12);

    private native int astStop(int i10, boolean z10);

    private native int astUpdateHotwords(int i10, String str, int i11, int i12);

    private native int astUpdateVoicePrint(int i10, byte[] bArr, String str, String str2, int i11);

    private native int astUploadHotwords(int i10, String str, int i11);

    private native int astUploadReplaceList(int i10, Map<String, String> map, int i11);

    private native int astUploadTransLists(int i10, String str, String str2, Map<String, String> map, int i11);

    private native int astWrite(int i10, byte[] bArr);

    private native void setASTParamsBool(int i10, String str, boolean z10);

    private native void setASTParamsInt(int i10, String str, int i11);

    private native void setASTParamsStr(int i10, String str, String str2);

    public void astErrorCallback(ASTError aSTError, int i10) {
        Log.i(TAG, "Java astErrorCallback");
        ASTCallbacks aSTCallbacks = this.cbs;
        if (aSTCallbacks != null) {
            aSTCallbacks.onError(aSTError, this.contextMap.get(Integer.valueOf(i10)));
        }
        this.contextMap.remove(Integer.valueOf(i10));
    }

    public void astResultCallback(ASTResult aSTResult, int i10) {
        Log.i(TAG, "Java atsResultCallback " + aSTResult.getResType());
        ASTCallbacks aSTCallbacks = this.cbs;
        if (aSTCallbacks != null) {
            aSTCallbacks.onResult(aSTResult, this.contextMap.get(Integer.valueOf(i10)));
        }
        if (aSTResult.getIsEnd() == 1) {
            this.contextMap.remove(Integer.valueOf(i10));
        }
    }

    public int create(RegionType regionType) {
        return astRegionCreate(regionType.getValue());
    }

    public int deleteReplaceList(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astDeleteReplaceList(this.sid, str, iIncrementAndGet);
    }

    public int deleteVoicePrint(List<String> list, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astDeleteVoicePrint(this.sid, list, iIncrementAndGet);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new RunnableC10776a(this.sid), 1000L);
    }

    public int queryHotwords(int i10, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astQueryHotwords(this.sid, i10, iIncrementAndGet);
    }

    public void registerCallbacks(ASTCallbacks aSTCallbacks) {
        this.cbs = aSTCallbacks;
    }

    public int registerVoicePrint(byte[] bArr, String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astRegisterVoicePrint(this.sid, bArr, str, iIncrementAndGet);
    }

    public int setHotwords(String str) {
        return astSetHotwords(this.sid, str);
    }

    public void setParams(String str, int i10) {
        setASTParamsInt(this.sid, str, i10);
    }

    public int setReplaceWords(Map<String, String> map) {
        return astSetReplaceWords(this.sid, map);
    }

    public int setTransLists(Map<String, String> map) {
        return astSetTransLists(this.sid, map);
    }

    public int start(String str, String str2, int i10, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astStart(this.sid, str, str2, i10, iIncrementAndGet);
    }

    public int stop() {
        return astStop(this.sid, false);
    }

    public int updateHotwords(String str, int i10, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUpdateHotwords(this.sid, str, i10, iIncrementAndGet);
    }

    public int updateVoicePrint(byte[] bArr, String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUpdateVoicePrint(this.sid, bArr, str, str2, iIncrementAndGet);
    }

    public int uploadHotwords(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUploadHotwords(this.sid, str, iIncrementAndGet);
    }

    public int uploadReplaceList(Map<String, String> map, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUploadReplaceList(this.sid, map, iIncrementAndGet);
    }

    public int uploadTransLists(String str, String str2, Map<String, String> map, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUploadTransLists(this.sid, str, str2, map, iIncrementAndGet);
    }

    public int write(byte[] bArr) {
        return astWrite(this.sid, bArr);
    }

    public void setParams(String str, String str2) {
        setASTParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z10) {
        setASTParamsBool(this.sid, str, z10);
    }

    public int stop(boolean z10) {
        return astStop(this.sid, z10);
    }

    public int create() {
        return astCreate();
    }

    public AST(RegionType regionType) {
        this.sid = 0;
        this.sid = create(regionType);
    }
}
