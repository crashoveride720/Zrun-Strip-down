package com.zijun.voicelib.iflytek.transcription;

import bo.InterfaceC2014e;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes5.dex */
public final class RecordingTranscriptionManager {
    public static final Companion Companion = new Companion(null);
    private static final InterfaceC20227i<RecordingTranscriptionManager> instance$delegate = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: com.zijun.voicelib.iflytek.transcription.a
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return RecordingTranscriptionManager.m66860a();
        }
    });
    private final String TAG = "RecordingTransMgr";
    private final AtomicBoolean isInitialized = new AtomicBoolean(false);
    private TranscriptionResultParser resultParser;
    private TranscriptionTaskManager taskManager;

    private RecordingTranscriptionManager() {
    }

    /* JADX INFO: renamed from: a */
    public static RecordingTranscriptionManager m66860a() {
        return new RecordingTranscriptionManager();
    }

    private final void checkInitialized() {
        if (this.isInitialized.get()) {
            return;
        }
        C18248r0.m88772a("RecordingTranscriptionManager not initialized");
    }

    public final void cancelTask(String str) {
        str.getClass();
        checkInitialized();
        TranscriptionTaskManager transcriptionTaskManager = this.taskManager;
        if (transcriptionTaskManager == null) {
            C15526s.m79949m("taskManager");
            transcriptionTaskManager = null;
        }
        transcriptionTaskManager.cancelTask(str);
    }

    public final InterfaceC2021a0<TranscriptionResultEvent> getResultEventFlow() {
        TranscriptionTaskManager transcriptionTaskManager = this.taskManager;
        if (transcriptionTaskManager == null) {
            C15526s.m79949m("taskManager");
            transcriptionTaskManager = null;
        }
        return transcriptionTaskManager.getResultEventFlow();
    }

    public final TaskState getTaskState(String str) {
        str.getClass();
        checkInitialized();
        TranscriptionTaskManager transcriptionTaskManager = this.taskManager;
        if (transcriptionTaskManager == null) {
            C15526s.m79949m("taskManager");
            transcriptionTaskManager = null;
        }
        return transcriptionTaskManager.getTaskState(str);
    }

    public final InterfaceC2041k0<Map<String, TaskState>> getTaskStateFlow() {
        TranscriptionTaskManager transcriptionTaskManager = this.taskManager;
        if (transcriptionTaskManager == null) {
            C15526s.m79949m("taskManager");
            transcriptionTaskManager = null;
        }
        return transcriptionTaskManager.getTaskStateFlow();
    }

    public final void init(String str) {
        str.getClass();
        if (!this.isInitialized.compareAndSet(false, true)) {
            C15836a.f84054a.m80962q(this.TAG).mo80953a("Already initialized", new Object[0]);
            return;
        }
        this.resultParser = new TranscriptionResultParser();
        TranscriptionResultParser transcriptionResultParser = this.resultParser;
        if (transcriptionResultParser == null) {
            C15526s.m79949m("resultParser");
            transcriptionResultParser = null;
        }
        this.taskManager = new TranscriptionTaskManager(str, transcriptionResultParser);
        C15836a.f84054a.m80962q(this.TAG).mo80956h("RecordingTranscriptionManager initialized", new Object[0]);
    }

    public final ParsedTranscription queryResult(String str) {
        str.getClass();
        checkInitialized();
        TranscriptionTaskManager transcriptionTaskManager = this.taskManager;
        if (transcriptionTaskManager == null) {
            C15526s.m79949m("taskManager");
            transcriptionTaskManager = null;
        }
        return transcriptionTaskManager.getResult(str);
    }

    public final void release() {
        if (this.isInitialized.get()) {
            TranscriptionTaskManager transcriptionTaskManager = this.taskManager;
            if (transcriptionTaskManager == null) {
                C15526s.m79949m("taskManager");
                transcriptionTaskManager = null;
            }
            transcriptionTaskManager.release();
            this.isInitialized.set(false);
            C15836a.f84054a.m80962q(this.TAG).mo80956h("RecordingTranscriptionManager released", new Object[0]);
        }
    }

    public final Object submitAudioFile(String str, TranscriptionConfig transcriptionConfig, InterfaceC2014e<? super String> interfaceC2014e) {
        checkInitialized();
        TranscriptionTaskManager transcriptionTaskManager = this.taskManager;
        if (transcriptionTaskManager == null) {
            C15526s.m79949m("taskManager");
            transcriptionTaskManager = null;
        }
        return transcriptionTaskManager.createTask(str, transcriptionConfig, interfaceC2014e);
    }

    public final Object submitAudioUrl(String str, TranscriptionConfig transcriptionConfig, InterfaceC2014e<? super String> interfaceC2014e) {
        checkInitialized();
        TranscriptionConfig transcriptionConfigCopy = transcriptionConfig.copy((65343 & 1) != 0 ? transcriptionConfig.language : null, (65343 & 2) != 0 ? transcriptionConfig.hotWords : null, (65343 & 4) != 0 ? transcriptionConfig.enableCandidate : false, (65343 & 8) != 0 ? transcriptionConfig.roleType : 0, (65343 & 16) != 0 ? transcriptionConfig.roleNum : 0, (65343 & 32) != 0 ? transcriptionConfig.domain : null, (65343 & 64) != 0 ? transcriptionConfig.audioMode : "urlLink", (65343 & 128) != 0 ? transcriptionConfig.audioUrl : str, (65343 & 256) != 0 ? transcriptionConfig.standardWav : false, (65343 & 512) != 0 ? transcriptionConfig.languageType : 0, (65343 & 1024) != 0 ? transcriptionConfig.trackMode : 0, (65343 & 2048) != 0 ? transcriptionConfig.transLanguage : null, (65343 & 4096) != 0 ? transcriptionConfig.transMode : 0, (65343 & 8192) != 0 ? transcriptionConfig.enableSmooth : false, (65343 & 16384) != 0 ? transcriptionConfig.enableColloquial : false, (65343 & 32768) != 0 ? transcriptionConfig.resultType : null);
        TranscriptionTaskManager transcriptionTaskManager = this.taskManager;
        if (transcriptionTaskManager == null) {
            C15526s.m79949m("taskManager");
            transcriptionTaskManager = null;
        }
        return transcriptionTaskManager.createTask(str, transcriptionConfigCopy, interfaceC2014e);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final RecordingTranscriptionManager getInstance() {
            return (RecordingTranscriptionManager) RecordingTranscriptionManager.instance$delegate.getValue();
        }

        private Companion() {
        }
    }
}
