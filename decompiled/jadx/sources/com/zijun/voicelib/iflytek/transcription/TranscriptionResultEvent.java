package com.zijun.voicelib.iflytek.transcription;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TranscriptionResultEvent {

    public static final class ProcessingProgress extends TranscriptionResultEvent {
        private final String orderId;
        private final int progress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProcessingProgress(String str, int i10) {
            super(null);
            str.getClass();
            this.orderId = str;
            this.progress = i10;
        }

        public static /* synthetic */ ProcessingProgress copy$default(ProcessingProgress processingProgress, String str, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = processingProgress.orderId;
            }
            if ((i11 & 2) != 0) {
                i10 = processingProgress.progress;
            }
            return processingProgress.copy(str, i10);
        }

        public final String component1() {
            return this.orderId;
        }

        public final int component2() {
            return this.progress;
        }

        public final ProcessingProgress copy(String str, int i10) {
            str.getClass();
            return new ProcessingProgress(str, i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProcessingProgress)) {
                return false;
            }
            ProcessingProgress processingProgress = (ProcessingProgress) obj;
            return C15526s.m79938b(this.orderId, processingProgress.orderId) && this.progress == processingProgress.progress;
        }

        public final String getOrderId() {
            return this.orderId;
        }

        public final int getProgress() {
            return this.progress;
        }

        public int hashCode() {
            return (this.orderId.hashCode() * 31) + Integer.hashCode(this.progress);
        }

        public String toString() {
            return "ProcessingProgress(orderId=" + this.orderId + ", progress=" + this.progress + ")";
        }
    }

    public static final class ProcessingStarted extends TranscriptionResultEvent {
        private final String orderId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProcessingStarted(String str) {
            super(null);
            str.getClass();
            this.orderId = str;
        }

        public static /* synthetic */ ProcessingStarted copy$default(ProcessingStarted processingStarted, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = processingStarted.orderId;
            }
            return processingStarted.copy(str);
        }

        public final String component1() {
            return this.orderId;
        }

        public final ProcessingStarted copy(String str) {
            str.getClass();
            return new ProcessingStarted(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ProcessingStarted) && C15526s.m79938b(this.orderId, ((ProcessingStarted) obj).orderId);
        }

        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            return this.orderId.hashCode();
        }

        public String toString() {
            return "ProcessingStarted(orderId=" + this.orderId + ")";
        }
    }

    public static final class TaskCancelled extends TranscriptionResultEvent {
        private final String orderId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TaskCancelled(String str) {
            super(null);
            str.getClass();
            this.orderId = str;
        }

        public static /* synthetic */ TaskCancelled copy$default(TaskCancelled taskCancelled, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = taskCancelled.orderId;
            }
            return taskCancelled.copy(str);
        }

        public final String component1() {
            return this.orderId;
        }

        public final TaskCancelled copy(String str) {
            str.getClass();
            return new TaskCancelled(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TaskCancelled) && C15526s.m79938b(this.orderId, ((TaskCancelled) obj).orderId);
        }

        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            return this.orderId.hashCode();
        }

        public String toString() {
            return "TaskCancelled(orderId=" + this.orderId + ")";
        }
    }

    public static final class TaskCreated extends TranscriptionResultEvent {
        private final String orderId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TaskCreated(String str) {
            super(null);
            str.getClass();
            this.orderId = str;
        }

        public static /* synthetic */ TaskCreated copy$default(TaskCreated taskCreated, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = taskCreated.orderId;
            }
            return taskCreated.copy(str);
        }

        public final String component1() {
            return this.orderId;
        }

        public final TaskCreated copy(String str) {
            str.getClass();
            return new TaskCreated(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TaskCreated) && C15526s.m79938b(this.orderId, ((TaskCreated) obj).orderId);
        }

        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            return this.orderId.hashCode();
        }

        public String toString() {
            return "TaskCreated(orderId=" + this.orderId + ")";
        }
    }

    public static final class TaskFailed extends TranscriptionResultEvent {
        private final String error;
        private final String orderId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TaskFailed(String str, String str2) {
            super(null);
            str.getClass();
            str2.getClass();
            this.orderId = str;
            this.error = str2;
        }

        public static /* synthetic */ TaskFailed copy$default(TaskFailed taskFailed, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = taskFailed.orderId;
            }
            if ((i10 & 2) != 0) {
                str2 = taskFailed.error;
            }
            return taskFailed.copy(str, str2);
        }

        public final String component1() {
            return this.orderId;
        }

        public final String component2() {
            return this.error;
        }

        public final TaskFailed copy(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new TaskFailed(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskFailed)) {
                return false;
            }
            TaskFailed taskFailed = (TaskFailed) obj;
            return C15526s.m79938b(this.orderId, taskFailed.orderId) && C15526s.m79938b(this.error, taskFailed.error);
        }

        public final String getError() {
            return this.error;
        }

        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            return (this.orderId.hashCode() * 31) + this.error.hashCode();
        }

        public String toString() {
            return "TaskFailed(orderId=" + this.orderId + ", error=" + this.error + ")";
        }
    }

    public static final class TranscriptionCompleted extends TranscriptionResultEvent {
        private final String orderId;
        private final ParsedTranscription result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TranscriptionCompleted(String str, ParsedTranscription parsedTranscription) {
            super(null);
            str.getClass();
            parsedTranscription.getClass();
            this.orderId = str;
            this.result = parsedTranscription;
        }

        public static /* synthetic */ TranscriptionCompleted copy$default(TranscriptionCompleted transcriptionCompleted, String str, ParsedTranscription parsedTranscription, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = transcriptionCompleted.orderId;
            }
            if ((i10 & 2) != 0) {
                parsedTranscription = transcriptionCompleted.result;
            }
            return transcriptionCompleted.copy(str, parsedTranscription);
        }

        public final String component1() {
            return this.orderId;
        }

        public final ParsedTranscription component2() {
            return this.result;
        }

        public final TranscriptionCompleted copy(String str, ParsedTranscription parsedTranscription) {
            str.getClass();
            parsedTranscription.getClass();
            return new TranscriptionCompleted(str, parsedTranscription);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TranscriptionCompleted)) {
                return false;
            }
            TranscriptionCompleted transcriptionCompleted = (TranscriptionCompleted) obj;
            return C15526s.m79938b(this.orderId, transcriptionCompleted.orderId) && C15526s.m79938b(this.result, transcriptionCompleted.result);
        }

        public final String getOrderId() {
            return this.orderId;
        }

        public final ParsedTranscription getResult() {
            return this.result;
        }

        public int hashCode() {
            return (this.orderId.hashCode() * 31) + this.result.hashCode();
        }

        public String toString() {
            return "TranscriptionCompleted(orderId=" + this.orderId + ", result=" + this.result + ")";
        }
    }

    public static final class UploadProgress extends TranscriptionResultEvent {
        private final String orderId;
        private final int progress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UploadProgress(String str, int i10) {
            super(null);
            str.getClass();
            this.orderId = str;
            this.progress = i10;
        }

        public static /* synthetic */ UploadProgress copy$default(UploadProgress uploadProgress, String str, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = uploadProgress.orderId;
            }
            if ((i11 & 2) != 0) {
                i10 = uploadProgress.progress;
            }
            return uploadProgress.copy(str, i10);
        }

        public final String component1() {
            return this.orderId;
        }

        public final int component2() {
            return this.progress;
        }

        public final UploadProgress copy(String str, int i10) {
            str.getClass();
            return new UploadProgress(str, i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UploadProgress)) {
                return false;
            }
            UploadProgress uploadProgress = (UploadProgress) obj;
            return C15526s.m79938b(this.orderId, uploadProgress.orderId) && this.progress == uploadProgress.progress;
        }

        public final String getOrderId() {
            return this.orderId;
        }

        public final int getProgress() {
            return this.progress;
        }

        public int hashCode() {
            return (this.orderId.hashCode() * 31) + Integer.hashCode(this.progress);
        }

        public String toString() {
            return "UploadProgress(orderId=" + this.orderId + ", progress=" + this.progress + ")";
        }
    }

    public /* synthetic */ TranscriptionResultEvent(C15509j c15509j) {
        this();
    }

    private TranscriptionResultEvent() {
    }
}
