package com.zijun.voicelib.iflytek.transcription;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.C2968b0;
import com.iflytek.sparkchain.core.raasr.RAASR;
import com.iflytek.sparkchain.core.raasr.RAASRCallbacks;
import com.zijun.baidu.location.BaiduLocationProvider;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19618i0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p743y0.C20373k;
import p765yn.C20793l0;
import p765yn.C20795m0;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class TranscriptionTaskManager {
    public static final Companion Companion = new Companion(null);
    private static final int MAX_CONCURRENT_TASKS = 3;
    private static final int MAX_RETRY_COUNT = 3;
    private final String TAG;
    private final InterfaceC2057v<TranscriptionResultEvent> _resultEventFlow;
    private final InterfaceC2058w<Map<String, TaskState>> _taskStateFlow;
    private final AtomicInteger activeTaskCount;
    private final Map<String, InterfaceC20820b2> pollingJobs;
    private final String raAsrApiKey;
    private final Map<String, RAASR> raasrInstances;
    private final C20373k<String, ParsedTranscription> resultCache;
    private final InterfaceC2021a0<TranscriptionResultEvent> resultEventFlow;
    private final TranscriptionResultParser resultParser;
    private final InterfaceC20877n0 scope;
    private final InterfaceC2041k0<Map<String, TaskState>> taskStateFlow;
    private final Map<String, TranscriptionTask> tasks;

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$cancelTask$2 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$cancelTask$2", m71961f = "TranscriptionTaskManager.kt", m71962l = {255}, m71963m = "invokeSuspend")
    public static final class C123092 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123092(String str, InterfaceC2014e<? super C123092> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$orderId = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return TranscriptionTaskManager.this.new C123092(this.$orderId, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123092) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = TranscriptionTaskManager.this._resultEventFlow;
                TranscriptionResultEvent.TaskCancelled taskCancelled = new TranscriptionResultEvent.TaskCancelled(this.$orderId);
                this.label = 1;
                if (interfaceC2057v.emit(taskCancelled, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$createTask$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager", m71961f = "TranscriptionTaskManager.kt", m71962l = {87, 95}, m71963m = "createTask")
    public static final class C123101 extends AbstractC13433d {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C123101(InterfaceC2014e<? super C123101> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranscriptionTaskManager.this.createTask(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$handleCompletedResult$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager", m71961f = "TranscriptionTaskManager.kt", m71962l = {191, 196}, m71963m = "handleCompletedResult")
    public static final class C123111 extends AbstractC13433d {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C123111(InterfaceC2014e<? super C123111> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranscriptionTaskManager.this.handleCompletedResult(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$handleError$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager", m71961f = "TranscriptionTaskManager.kt", m71962l = {209}, m71963m = "handleError")
    public static final class C123121 extends AbstractC13433d {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C123121(InterfaceC2014e<? super C123121> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranscriptionTaskManager.this.handleError(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$handleResult$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager", m71961f = "TranscriptionTaskManager.kt", m71962l = {154, 162, BDLocation.TypeServerError, 173}, m71963m = "handleResult")
    public static final class C123131 extends AbstractC13433d {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C123131(InterfaceC2014e<? super C123131> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranscriptionTaskManager.this.handleResult(null, null, this);
        }
    }

    public TranscriptionTaskManager(String str, TranscriptionResultParser transcriptionResultParser) {
        str.getClass();
        transcriptionResultParser.getClass();
        this.raAsrApiKey = str;
        this.resultParser = transcriptionResultParser;
        this.TAG = "TranscriptionTaskMgr";
        this.scope = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));
        this.tasks = new LinkedHashMap();
        this.pollingJobs = new LinkedHashMap();
        this.raasrInstances = new LinkedHashMap();
        this.resultCache = new C20373k<>(50);
        this.activeTaskCount = new AtomicInteger(0);
        InterfaceC2058w<Map<String, TaskState>> interfaceC2058wM8759a = C2045m0.m8759a(C20795m0.m97642h());
        this._taskStateFlow = interfaceC2058wM8759a;
        this.taskStateFlow = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<TranscriptionResultEvent> interfaceC2057vM8676b = C2025c0.m8676b(0, 20, null, 4, null);
        this._resultEventFlow = interfaceC2057vM8676b;
        this.resultEventFlow = C2030f.m8695a(interfaceC2057vM8676b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long calculatePollInterval(long j10, int i10) {
        long j11;
        if (j10 < 300) {
            j11 = 2000;
        } else if (j10 < 1800) {
            j11 = 5000;
        } else {
            j11 = j10 < 3600 ? 10000L : BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS;
        }
        if (i10 < 5) {
            return j11;
        }
        if (i10 < 10) {
            return (long) (j11 * 1.5d);
        }
        return i10 < 20 ? j11 * ((long) 2) : Math.min(j11 * ((long) 4), 60000L);
    }

    private final int calculateProgress(RAASR.RaAsrResult raAsrResult) {
        int taskEstimateTime = raAsrResult.getTaskEstimateTime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        TranscriptionTask transcriptionTask = this.tasks.get(raAsrResult.getOrderId());
        long createTime = jCurrentTimeMillis - (transcriptionTask != null ? transcriptionTask.getCreateTime() : 0L);
        if (taskEstimateTime > 0) {
            return Math.min(90, (int) ((createTime * ((long) 100)) / ((long) taskEstimateTime)));
        }
        return 50;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanup(String str) {
        String requestId;
        InterfaceC20820b2 interfaceC20820b2 = this.pollingJobs.get(str);
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.pollingJobs.remove(str);
        TranscriptionTask transcriptionTask = this.tasks.get(str);
        this.raasrInstances.remove(str);
        if (transcriptionTask != null && (requestId = transcriptionTask.getRequestId()) != null) {
            this.raasrInstances.remove(requestId);
        }
        this.activeTaskCount.decrementAndGet();
    }

    private final void configureRaasr(RAASR raasr, TranscriptionConfig transcriptionConfig) {
        raasr.language(transcriptionConfig.getLanguage());
        String hotWords = transcriptionConfig.getHotWords();
        if (hotWords != null) {
            raasr.hotWord(hotWords);
        }
        raasr.candidate(transcriptionConfig.getEnableCandidate() ? 1 : 0);
        raasr.roleType(transcriptionConfig.getRoleType());
        raasr.roleNum(transcriptionConfig.getRoleNum());
        String domain = transcriptionConfig.getDomain();
        if (domain != null) {
            raasr.m61761pd(domain);
        }
        raasr.audioMode(transcriptionConfig.getAudioMode());
        String audioUrl = transcriptionConfig.getAudioUrl();
        if (audioUrl != null) {
            raasr.audioUrl(audioUrl);
        }
        raasr.standardWav(transcriptionConfig.getStandardWav() ? 1 : 0);
        raasr.languageType(transcriptionConfig.getLanguageType());
        raasr.trackMode(transcriptionConfig.getTrackMode());
        String transLanguage = transcriptionConfig.getTransLanguage();
        if (transLanguage != null) {
            raasr.transLanguage(transLanguage);
        }
        raasr.transMode(transcriptionConfig.getTransMode());
        raasr.engSmoothproc(transcriptionConfig.getEnableSmooth());
        raasr.engColloqproc(transcriptionConfig.getEnableColloquial());
        raasr.resultType(transcriptionConfig.getResultType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:56:0x013e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x015d, code lost:
    
        if (r3.emit(r4, r9) == r10) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13, types: [lq.a$b] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleCompletedResult(RAASR.RaAsrResult raAsrResult, String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C123111 c123111;
        ?? M80962q;
        String str2;
        Exception exc;
        RAASR.RaAsrResult raAsrResult2;
        ParsedTranscription orderResult;
        RAASR.RaAsrResult raAsrResult3;
        String message;
        int i10;
        if (interfaceC2014e instanceof C123111) {
            c123111 = (C123111) interfaceC2014e;
            i10 = c123111.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                int i11 = i10 - Integer.MIN_VALUE;
                c123111.label = i11;
                M80962q = i11;
            } else {
                c123111 = new C123111(interfaceC2014e);
                M80962q = i10;
            }
        } else {
            c123111 = new C123111(interfaceC2014e);
            M80962q = i10;
        }
        C123111 c123112 = c123111;
        Object obj = c123112.result;
        Object objM10689f = C2524c.m10689f();
        ?? r10 = c123112.label;
        try {
            try {
                try {
                    if (r10 != 0) {
                        if (r10 == 1) {
                            ParsedTranscription parsedTranscription = (ParsedTranscription) c123112.L$4;
                            String str3 = (String) c123112.L$1;
                            raAsrResult3 = (RAASR.RaAsrResult) c123112.L$0;
                            try {
                                C20234p.m95621b(obj);
                                orderResult = parsedTranscription;
                                str2 = str3;
                            } catch (Exception e10) {
                                exc = e10;
                                str2 = str3;
                                raAsrResult2 = raAsrResult3;
                                C15836a.f84054a.m80962q(this.TAG).mo80955c(exc, "处理完成结果失败", new Object[0]);
                                updateTaskState$default(this, str2, TaskState.FAILED, exc.getMessage(), 0, 8, null);
                                InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v = this._resultEventFlow;
                                message = exc.getMessage();
                                if (message == null) {
                                    message = "Parse error";
                                }
                                TranscriptionResultEvent.TaskFailed taskFailed = new TranscriptionResultEvent.TaskFailed(str2, message);
                                c123112.L$0 = C13441l.m71974a(raAsrResult2);
                                c123112.L$1 = str2;
                                c123112.L$2 = C13441l.m71974a(exc);
                                c123112.L$3 = null;
                                c123112.L$4 = null;
                                c123112.label = 2;
                            }
                        } else {
                            if (r10 != 2) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            str2 = (String) c123112.L$1;
                            C20234p.m95621b(obj);
                        }
                        cleanup(str2);
                        return C20221e0.f100007a;
                    }
                    C20234p.m95621b(obj);
                    try {
                        String orderResult2 = raAsrResult.getOrderResult();
                        if (orderResult2 == null) {
                            orderResult2 = "";
                        }
                        String str4 = orderResult2;
                        RAASR.RaAsrTransResult[] transResult = raAsrResult.getTransResult();
                        long realDuration = raAsrResult.getRealDuration();
                        try {
                            orderResult = this.resultParser.parseOrderResult(str, str4, transResult, realDuration);
                            str2 = str;
                            try {
                                this.resultCache.m96036e(str2, orderResult);
                                updateTaskState$default(this, str2, TaskState.COMPLETED, null, 0, 12, null);
                                InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v2 = this._resultEventFlow;
                                TranscriptionResultEvent.TranscriptionCompleted transcriptionCompleted = new TranscriptionResultEvent.TranscriptionCompleted(str2, orderResult);
                                c123112.L$0 = C13441l.m71974a(raAsrResult);
                                c123112.L$1 = str2;
                                c123112.L$2 = C13441l.m71974a(str4);
                                c123112.L$3 = C13441l.m71974a(transResult);
                                c123112.L$4 = orderResult;
                                c123112.J$0 = realDuration;
                                c123112.label = 1;
                                if (interfaceC2057v2.emit(transcriptionCompleted, c123112) != objM10689f) {
                                    raAsrResult3 = raAsrResult;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                exc = e;
                                raAsrResult2 = raAsrResult;
                                C15836a.f84054a.m80962q(this.TAG).mo80955c(exc, "处理完成结果失败", new Object[0]);
                                updateTaskState$default(this, str2, TaskState.FAILED, exc.getMessage(), 0, 8, null);
                                InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v3 = this._resultEventFlow;
                                message = exc.getMessage();
                                if (message == null) {
                                    message = "Parse error";
                                }
                                TranscriptionResultEvent.TaskFailed taskFailed2 = new TranscriptionResultEvent.TaskFailed(str2, message);
                                c123112.L$0 = C13441l.m71974a(raAsrResult2);
                                c123112.L$1 = str2;
                                c123112.L$2 = C13441l.m71974a(exc);
                                c123112.L$3 = null;
                                c123112.L$4 = null;
                                c123112.label = 2;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            str2 = str;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        str2 = str;
                    } catch (Throwable th2) {
                        th = th2;
                        r10 = str;
                        cleanup(r10);
                        throw th;
                    }
                    return objM10689f;
                    M80962q = C15836a.f84054a.m80962q(this.TAG);
                    M80962q.mo80956h("转写完成: orderId=" + str2 + ", text=" + C19618i0.m93942u1(orderResult.getFullText(), 50), new Object[0]);
                } catch (Exception e14) {
                    exc = e14;
                    raAsrResult2 = raAsrResult3;
                    C15836a.f84054a.m80962q(this.TAG).mo80955c(exc, "处理完成结果失败", new Object[0]);
                    updateTaskState$default(this, str2, TaskState.FAILED, exc.getMessage(), 0, 8, null);
                    InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v4 = this._resultEventFlow;
                    message = exc.getMessage();
                    if (message == null) {
                        message = "Parse error";
                    }
                    TranscriptionResultEvent.TaskFailed taskFailed3 = new TranscriptionResultEvent.TaskFailed(str2, message);
                    c123112.L$0 = C13441l.m71974a(raAsrResult2);
                    c123112.L$1 = str2;
                    c123112.L$2 = C13441l.m71974a(exc);
                    c123112.L$3 = null;
                    c123112.L$4 = null;
                    c123112.label = 2;
                }
                cleanup(str2);
                return C20221e0.f100007a;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = M80962q;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[PHI: r2
      0x0063: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v9 java.lang.String) binds: [B:15:0x0055, B:19:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object handleError(RAASR.RaAsrError raAsrError, String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C123121 c123121;
        String str2;
        String str3;
        if (interfaceC2014e instanceof C123121) {
            c123121 = (C123121) interfaceC2014e;
            int i10 = c123121.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123121.label = i10 - Integer.MIN_VALUE;
            } else {
                c123121 = new C123121(interfaceC2014e);
            }
        } else {
            c123121 = new C123121(interfaceC2014e);
        }
        Object obj = c123121.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c123121.label;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            TranscriptionTask transcriptionTask = this.tasks.get(str);
            String orderId = raAsrError.getOrderId();
            if (orderId != null) {
                str2 = orderId;
            } else {
                orderId = transcriptionTask != null ? transcriptionTask.getOrderId() : null;
                if (orderId == null) {
                    str2 = str;
                } else {
                    str2 = orderId;
                }
            }
            String str4 = "[错误码: " + raAsrError.getCode() + "] " + raAsrError.getErrMsg();
            C15836a.f84054a.m80962q(this.TAG).mo80954b("转写错误: orderId=" + str2 + ", " + str4, new Object[0]);
            updateTaskState$default(this, str2, TaskState.FAILED, str4, 0, 8, null);
            InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v = this._resultEventFlow;
            TranscriptionResultEvent.TaskFailed taskFailed = new TranscriptionResultEvent.TaskFailed(str2, str4);
            c123121.L$0 = C13441l.m71974a(raAsrError);
            c123121.L$1 = C13441l.m71974a(str);
            c123121.L$2 = C13441l.m71974a(transcriptionTask);
            c123121.L$3 = str2;
            c123121.L$4 = C13441l.m71974a(str4);
            c123121.label = 1;
            if (interfaceC2057v.emit(taskFailed, c123121) == objM10689f) {
                return objM10689f;
            }
            str3 = str2;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = (String) c123121.L$3;
            C20234p.m95621b(obj);
        }
        cleanup(str3);
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e3, code lost:
    
        if (handleCompletedResult(r17, r1, r7) == r8) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleResult(RAASR.RaAsrResult raAsrResult, String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C123131 c123131;
        String str2;
        String str3;
        String str4;
        int i10;
        if (interfaceC2014e instanceof C123131) {
            c123131 = (C123131) interfaceC2014e;
            int i11 = c123131.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c123131.label = i11 - Integer.MIN_VALUE;
            } else {
                c123131 = new C123131(interfaceC2014e);
            }
        } else {
            c123131 = new C123131(interfaceC2014e);
        }
        C123131 c123132 = c123131;
        Object obj = c123132.result;
        Object objM10689f = C2524c.m10689f();
        int i12 = c123132.label;
        if (i12 == 0) {
            C20234p.m95621b(obj);
            TranscriptionTask transcriptionTask = this.tasks.get(str);
            if (transcriptionTask == null) {
                return C20221e0.f100007a;
            }
            int status = raAsrResult.getStatus();
            if (status == -1) {
                String orderId = raAsrResult.getOrderId();
                if (orderId == null) {
                    orderId = str;
                }
                updateTaskState$default(this, orderId, TaskState.FAILED, "转写失败", 0, 8, null);
                InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v = this._resultEventFlow;
                TranscriptionResultEvent.TaskFailed taskFailed = new TranscriptionResultEvent.TaskFailed(orderId, "转写失败");
                c123132.L$0 = C13441l.m71974a(raAsrResult);
                c123132.L$1 = C13441l.m71974a(str);
                c123132.L$2 = C13441l.m71974a(transcriptionTask);
                c123132.L$3 = orderId;
                c123132.L$4 = C13441l.m71974a("转写失败");
                c123132.I$0 = status;
                c123132.label = 4;
                if (interfaceC2057v.emit(taskFailed, c123132) != objM10689f) {
                    str2 = orderId;
                    cleanup(str2);
                }
            } else if (status == 0) {
                String orderId2 = raAsrResult.getOrderId();
                if (orderId2 == null) {
                    return C20221e0.f100007a;
                }
                transcriptionTask.setOrderId(orderId2);
                this.tasks.put(orderId2, transcriptionTask);
                updateTaskState$default(this, orderId2, TaskState.PROCESSING, null, 0, 12, null);
                InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v2 = this._resultEventFlow;
                TranscriptionResultEvent.ProcessingStarted processingStarted = new TranscriptionResultEvent.ProcessingStarted(orderId2);
                c123132.L$0 = C13441l.m71974a(raAsrResult);
                c123132.L$1 = C13441l.m71974a(str);
                c123132.L$2 = C13441l.m71974a(transcriptionTask);
                c123132.L$3 = orderId2;
                c123132.I$0 = status;
                c123132.label = 1;
                if (interfaceC2057v2.emit(processingStarted, c123132) != objM10689f) {
                    str3 = orderId2;
                    startPolling(str3);
                    C15836a.f84054a.m80962q(this.TAG).mo80953a("任务已创建: orderId=" + str3, new Object[0]);
                }
            } else if (status == 3) {
                String orderId3 = raAsrResult.getOrderId();
                if (orderId3 == null) {
                    return C20221e0.f100007a;
                }
                int iCalculateProgress = calculateProgress(raAsrResult);
                updateTaskState$default(this, orderId3, TaskState.PROCESSING, null, iCalculateProgress, 4, null);
                InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v3 = this._resultEventFlow;
                TranscriptionResultEvent.ProcessingProgress processingProgress = new TranscriptionResultEvent.ProcessingProgress(orderId3, iCalculateProgress);
                c123132.L$0 = C13441l.m71974a(raAsrResult);
                c123132.L$1 = C13441l.m71974a(str);
                c123132.L$2 = C13441l.m71974a(transcriptionTask);
                c123132.L$3 = orderId3;
                c123132.I$0 = status;
                c123132.I$1 = iCalculateProgress;
                c123132.label = 2;
                if (interfaceC2057v3.emit(processingProgress, c123132) != objM10689f) {
                    str4 = orderId3;
                    i10 = iCalculateProgress;
                    C15836a.f84054a.m80962q(this.TAG).mo80953a("任务处理中: orderId=" + str4 + ", progress=" + i10, new Object[0]);
                }
            } else if (status == 4) {
                String orderId4 = raAsrResult.getOrderId();
                if (orderId4 == null) {
                    return C20221e0.f100007a;
                }
                c123132.L$0 = C13441l.m71974a(raAsrResult);
                c123132.L$1 = C13441l.m71974a(str);
                c123132.L$2 = C13441l.m71974a(transcriptionTask);
                c123132.L$3 = C13441l.m71974a(orderId4);
                c123132.I$0 = status;
                c123132.label = 3;
            }
            return objM10689f;
        }
        if (i12 == 1) {
            str3 = (String) c123132.L$3;
            C20234p.m95621b(obj);
            startPolling(str3);
            C15836a.f84054a.m80962q(this.TAG).mo80953a("任务已创建: orderId=" + str3, new Object[0]);
        } else if (i12 == 2) {
            i10 = c123132.I$1;
            str4 = (String) c123132.L$3;
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(this.TAG).mo80953a("任务处理中: orderId=" + str4 + ", progress=" + i10, new Object[0]);
        } else {
            if (i12 == 3) {
                C20234p.m95621b(obj);
                return C20221e0.f100007a;
            }
            if (i12 != 4) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = (String) c123132.L$3;
            C20234p.m95621b(obj);
            cleanup(str2);
        }
        return C20221e0.f100007a;
    }

    private final void registerCallbacks(RAASR raasr, final String str) {
        raasr.registerCallbacks(new RAASRCallbacks() { // from class: com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager.registerCallbacks.1
            @Override // com.iflytek.sparkchain.core.raasr.RAASRCallbacks
            public void onError(RAASR.RaAsrError raAsrError, Object obj) {
                raAsrError.getClass();
                C20852i.m97865d(TranscriptionTaskManager.this.scope, null, null, new TranscriptionTaskManager$registerCallbacks$1$onError$1(TranscriptionTaskManager.this, raAsrError, str, null), 3, null);
            }

            @Override // com.iflytek.sparkchain.core.raasr.RAASRCallbacks
            public void onProcess(double d10, double d11, double d12, double d13, Object obj) {
                C20852i.m97865d(TranscriptionTaskManager.this.scope, null, null, new TranscriptionTaskManager$registerCallbacks$1$onProcess$1(d10, TranscriptionTaskManager.this, str, null), 3, null);
            }

            @Override // com.iflytek.sparkchain.core.raasr.RAASRCallbacks
            public void onResult(RAASR.RaAsrResult raAsrResult, Object obj) {
                raAsrResult.getClass();
                C20852i.m97865d(TranscriptionTaskManager.this.scope, null, null, new TranscriptionTaskManager$registerCallbacks$1$onResult$1(TranscriptionTaskManager.this, raAsrResult, str, null), 3, null);
            }
        });
    }

    private final void startPolling(String str) {
        this.pollingJobs.put(str, C20852i.m97865d(this.scope, null, null, new TranscriptionTaskManager$startPolling$pollingJob$1(this, str, null), 3, null));
    }

    private final void updateTaskState(String str, TaskState taskState, String str2, int i10) {
        TranscriptionTask transcriptionTask = this.tasks.get(str);
        if (transcriptionTask != null) {
            transcriptionTask.setState(taskState);
            transcriptionTask.setErrorMessage(str2);
            transcriptionTask.setProgress(i10);
            if (taskState == TaskState.COMPLETED || taskState == TaskState.FAILED || taskState == TaskState.CANCELLED) {
                transcriptionTask.setCompleteTime(Long.valueOf(System.currentTimeMillis()));
            }
        }
        InterfaceC2058w<Map<String, TaskState>> interfaceC2058w = this._taskStateFlow;
        Map<String, TranscriptionTask> map = this.tasks;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C20793l0.m97638d(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((TranscriptionTask) entry.getValue()).getState());
        }
        interfaceC2058w.setValue(linkedHashMap);
    }

    public static /* synthetic */ void updateTaskState$default(TranscriptionTaskManager transcriptionTaskManager, String str, TaskState taskState, String str2, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        transcriptionTaskManager.updateTaskState(str, taskState, str2, i10);
    }

    public final void cancelTask(String str) {
        String requestId;
        RAASR raasr;
        str.getClass();
        InterfaceC20820b2 interfaceC20820b2 = this.pollingJobs.get(str);
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.pollingJobs.remove(str);
        TranscriptionTask transcriptionTask = this.tasks.get(str);
        RAASR raasr2 = this.raasrInstances.get(str);
        if (raasr2 != null) {
            raasr2.stop();
        } else if (transcriptionTask != null && (requestId = transcriptionTask.getRequestId()) != null && (raasr = this.raasrInstances.get(requestId)) != null) {
            raasr.stop();
        }
        updateTaskState$default(this, str, TaskState.CANCELLED, null, 0, 12, null);
        C20852i.m97865d(this.scope, null, null, new C123092(str, null), 3, null);
        cleanup(str);
        C15836a.f84054a.m80962q(this.TAG).mo80956h("取消任务: orderId=" + str, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object createTask(String str, TranscriptionConfig transcriptionConfig, InterfaceC2014e<? super String> interfaceC2014e) throws Exception {
        C123101 c123101;
        String str2;
        Object obj;
        String str3;
        TranscriptionConfig transcriptionConfig2;
        File file;
        C123101 c123102;
        String str4;
        File file2;
        TranscriptionTask transcriptionTask;
        Exception exc;
        TranscriptionConfig transcriptionConfig3;
        String str5;
        TranscriptionTask transcriptionTask2;
        File file3;
        if (interfaceC2014e instanceof C123101) {
            c123101 = (C123101) interfaceC2014e;
            int i10 = c123101.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123101.label = i10 - Integer.MIN_VALUE;
            } else {
                c123101 = new C123101(interfaceC2014e);
            }
        } else {
            c123101 = new C123101(interfaceC2014e);
        }
        Object obj2 = c123101.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c123101.label;
        if (i11 == 0) {
            C20234p.m95621b(obj2);
            if (this.activeTaskCount.get() >= 3) {
                C18248r0.m88772a("超出最大并发任务数限制");
                return null;
            }
            File file4 = new File(str);
            if (!file4.exists()) {
                C2968b0.m13077a("音频文件不存在: ", str);
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = UUID.randomUUID().toString();
            string.getClass();
            String str6 = "req_" + jCurrentTimeMillis + JNISearchConst.LAYER_ID_DIVIDER + string.substring(0, 8);
            C123101 c123103 = c123101;
            str2 = "创建转写任务: requestId=";
            obj = objM10689f;
            TranscriptionTask transcriptionTask3 = new TranscriptionTask("", str6, str, transcriptionConfig, TaskState.CREATED, 0, 0, 0L, null, null, BNDynamicOverlay.Key.ROUTE_EXPLAIN_BUBBLE, null);
            str3 = str;
            this.tasks.put(str6, transcriptionTask3);
            updateTaskState$default(this, str6, TaskState.UPLOADING, null, 0, 12, null);
            try {
                RAASR raasr = new RAASR(this.raAsrApiKey);
                this.raasrInstances.put(str6, raasr);
                transcriptionConfig2 = transcriptionConfig;
                try {
                    configureRaasr(raasr, transcriptionConfig2);
                    registerCallbacks(raasr, str6);
                    int iUploadAsync = raasr.uploadAsync(file4.getAbsolutePath(), str6, str6);
                    if (iUploadAsync == 0) {
                        this.activeTaskCount.incrementAndGet();
                        InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v = this._resultEventFlow;
                        TranscriptionResultEvent.TaskCreated taskCreated = new TranscriptionResultEvent.TaskCreated(str6);
                        c123102 = c123103;
                        try {
                            c123102.L$0 = C13441l.m71974a(str3);
                            c123102.L$1 = C13441l.m71974a(transcriptionConfig2);
                            file = file4;
                            try {
                                c123102.L$2 = file;
                                c123102.L$3 = str6;
                                c123102.L$4 = C13441l.m71974a(transcriptionTask3);
                                c123102.L$5 = C13441l.m71974a(raasr);
                                c123102.I$0 = iUploadAsync;
                                c123102.label = 1;
                                obj = obj;
                                if (interfaceC2057v.emit(taskCreated, c123102) != obj) {
                                    str5 = str6;
                                    transcriptionTask2 = transcriptionTask3;
                                    file3 = file;
                                    C15836a.f84054a.m80962q(this.TAG).mo80956h(str2 + str5 + ", file=" + file3.getName(), new Object[0]);
                                    return str5;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                str4 = str6;
                                file2 = file;
                                transcriptionTask = transcriptionTask3;
                                exc = e;
                                transcriptionConfig3 = transcriptionConfig2;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            file = file4;
                        }
                    } else {
                        file = file4;
                        c123102 = c123103;
                        try {
                            throw new RuntimeException("提交任务失败: errorCode=" + iUploadAsync);
                        } catch (Exception e12) {
                            e = e12;
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    file = file4;
                    c123102 = c123103;
                }
            } catch (Exception e14) {
                e = e14;
                transcriptionConfig2 = transcriptionConfig;
            }
            str4 = str6;
            file2 = file;
            transcriptionTask = transcriptionTask3;
            exc = e;
            transcriptionConfig3 = transcriptionConfig2;
            this.tasks.remove(str4);
            this.raasrInstances.remove(str4);
            updateTaskState$default(this, str4, TaskState.FAILED, exc.getMessage(), 0, 8, null);
            InterfaceC2057v<TranscriptionResultEvent> interfaceC2057v2 = this._resultEventFlow;
            String message = exc.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            TranscriptionResultEvent.TaskFailed taskFailed = new TranscriptionResultEvent.TaskFailed(str4, message);
            c123102.L$0 = C13441l.m71974a(str3);
            c123102.L$1 = C13441l.m71974a(transcriptionConfig3);
            c123102.L$2 = C13441l.m71974a(file2);
            c123102.L$3 = C13441l.m71974a(str4);
            c123102.L$4 = C13441l.m71974a(transcriptionTask);
            c123102.L$5 = exc;
            c123102.label = 2;
            if (interfaceC2057v2.emit(taskFailed, c123102) != obj) {
                throw exc;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Exception exc2 = (Exception) c123101.L$5;
                C20234p.m95621b(obj2);
                throw exc2;
            }
            transcriptionTask2 = (TranscriptionTask) c123101.L$4;
            str5 = (String) c123101.L$3;
            file3 = (File) c123101.L$2;
            TranscriptionConfig transcriptionConfig4 = (TranscriptionConfig) c123101.L$1;
            String str7 = (String) c123101.L$0;
            try {
                C20234p.m95621b(obj2);
                obj = objM10689f;
                transcriptionConfig2 = transcriptionConfig4;
                str2 = "创建转写任务: requestId=";
                str3 = str7;
                c123102 = c123101;
                try {
                    C15836a.f84054a.m80962q(this.TAG).mo80956h(str2 + str5 + ", file=" + file3.getName(), new Object[0]);
                    return str5;
                } catch (Exception e15) {
                    exc = e15;
                    transcriptionTask = transcriptionTask2;
                    str4 = str5;
                    transcriptionConfig3 = transcriptionConfig2;
                    file2 = file3;
                }
            } catch (Exception e16) {
                exc = e16;
                transcriptionTask = transcriptionTask2;
                str4 = str5;
                file2 = file3;
                transcriptionConfig3 = transcriptionConfig4;
                str3 = str7;
                c123102 = c123101;
                obj = objM10689f;
            }
        }
        return obj;
    }

    public final ParsedTranscription getResult(String str) {
        str.getClass();
        return this.resultCache.m96035d(str);
    }

    public final InterfaceC2021a0<TranscriptionResultEvent> getResultEventFlow() {
        return this.resultEventFlow;
    }

    public final TaskState getTaskState(String str) {
        str.getClass();
        TranscriptionTask transcriptionTask = this.tasks.get(str);
        if (transcriptionTask != null) {
            return transcriptionTask.getState();
        }
        return null;
    }

    public final InterfaceC2041k0<Map<String, TaskState>> getTaskStateFlow() {
        return this.taskStateFlow;
    }

    public final void release() {
        Iterator<T> it = this.pollingJobs.values().iterator();
        while (it.hasNext()) {
            InterfaceC20820b2.a.m97774a((InterfaceC20820b2) it.next(), null, 1, null);
        }
        this.pollingJobs.clear();
        Iterator<T> it2 = this.raasrInstances.values().iterator();
        while (it2.hasNext()) {
            ((RAASR) it2.next()).stop();
        }
        this.raasrInstances.clear();
        this.tasks.clear();
        this.resultCache.m96034c();
        C20881o0.m98020d(this.scope, null, 1, null);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
