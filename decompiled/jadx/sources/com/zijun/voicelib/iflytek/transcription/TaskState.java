package com.zijun.voicelib.iflytek.transcription;

import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes5.dex */
public enum TaskState {
    CREATED(0),
    UPLOADING(1),
    PROCESSING(3),
    COMPLETED(4),
    FAILED(-1),
    CANCELLED(-2);

    private final int code;
    private static final /* synthetic */ InterfaceC13781a $ENTRIES = C13782b.m73170a(values());
    public static final Companion Companion = new Companion(null);

    TaskState(int i10) {
        this.code = i10;
    }

    public static InterfaceC13781a<TaskState> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final TaskState fromCode(int i10) {
            TaskState next;
            Iterator<TaskState> it = TaskState.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.getCode() != i10);
            TaskState taskState = next;
            return taskState == null ? TaskState.FAILED : taskState;
        }

        private Companion() {
        }
    }
}
