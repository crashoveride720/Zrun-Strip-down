package com.zijun.voicelib.iflytek.transcription;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class TranscriptionTask {
    private Long completeTime;
    private final TranscriptionConfig config;
    private final long createTime;
    private String errorMessage;
    private int estimateTime;
    private final String filePath;
    private String orderId;
    private int progress;
    private final String requestId;
    private TaskState state;

    public /* synthetic */ TranscriptionTask(String str, String str2, String str3, TranscriptionConfig transcriptionConfig, TaskState taskState, int i10, int i11, long j10, Long l10, String str4, int i12, C15509j c15509j) {
        this(str, str2, str3, transcriptionConfig, taskState, (i12 & 32) != 0 ? 0 : i10, (i12 & 64) != 0 ? 0 : i11, (i12 & 128) != 0 ? System.currentTimeMillis() : j10, (i12 & 256) != 0 ? null : l10, (i12 & 512) != 0 ? null : str4);
    }

    public static /* synthetic */ TranscriptionTask copy$default(TranscriptionTask transcriptionTask, String str, String str2, String str3, TranscriptionConfig transcriptionConfig, TaskState taskState, int i10, int i11, long j10, Long l10, String str4, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = transcriptionTask.orderId;
        }
        if ((i12 & 2) != 0) {
            str2 = transcriptionTask.requestId;
        }
        if ((i12 & 4) != 0) {
            str3 = transcriptionTask.filePath;
        }
        if ((i12 & 8) != 0) {
            transcriptionConfig = transcriptionTask.config;
        }
        if ((i12 & 16) != 0) {
            taskState = transcriptionTask.state;
        }
        if ((i12 & 32) != 0) {
            i10 = transcriptionTask.progress;
        }
        if ((i12 & 64) != 0) {
            i11 = transcriptionTask.estimateTime;
        }
        if ((i12 & 128) != 0) {
            j10 = transcriptionTask.createTime;
        }
        if ((i12 & 256) != 0) {
            l10 = transcriptionTask.completeTime;
        }
        if ((i12 & 512) != 0) {
            str4 = transcriptionTask.errorMessage;
        }
        long j11 = j10;
        int i13 = i10;
        int i14 = i11;
        TranscriptionConfig transcriptionConfig2 = transcriptionConfig;
        TaskState taskState2 = taskState;
        String str5 = str3;
        return transcriptionTask.copy(str, str2, str5, transcriptionConfig2, taskState2, i13, i14, j11, l10, str4);
    }

    public final String component1() {
        return this.orderId;
    }

    public final String component10() {
        return this.errorMessage;
    }

    public final String component2() {
        return this.requestId;
    }

    public final String component3() {
        return this.filePath;
    }

    public final TranscriptionConfig component4() {
        return this.config;
    }

    public final TaskState component5() {
        return this.state;
    }

    public final int component6() {
        return this.progress;
    }

    public final int component7() {
        return this.estimateTime;
    }

    public final long component8() {
        return this.createTime;
    }

    public final Long component9() {
        return this.completeTime;
    }

    public final TranscriptionTask copy(String str, String str2, String str3, TranscriptionConfig transcriptionConfig, TaskState taskState, int i10, int i11, long j10, Long l10, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        transcriptionConfig.getClass();
        taskState.getClass();
        return new TranscriptionTask(str, str2, str3, transcriptionConfig, taskState, i10, i11, j10, l10, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranscriptionTask)) {
            return false;
        }
        TranscriptionTask transcriptionTask = (TranscriptionTask) obj;
        return C15526s.m79938b(this.orderId, transcriptionTask.orderId) && C15526s.m79938b(this.requestId, transcriptionTask.requestId) && C15526s.m79938b(this.filePath, transcriptionTask.filePath) && C15526s.m79938b(this.config, transcriptionTask.config) && this.state == transcriptionTask.state && this.progress == transcriptionTask.progress && this.estimateTime == transcriptionTask.estimateTime && this.createTime == transcriptionTask.createTime && C15526s.m79938b(this.completeTime, transcriptionTask.completeTime) && C15526s.m79938b(this.errorMessage, transcriptionTask.errorMessage);
    }

    public final Long getCompleteTime() {
        return this.completeTime;
    }

    public final TranscriptionConfig getConfig() {
        return this.config;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getEstimateTime() {
        return this.estimateTime;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final TaskState getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.orderId.hashCode() * 31) + this.requestId.hashCode()) * 31) + this.filePath.hashCode()) * 31) + this.config.hashCode()) * 31) + this.state.hashCode()) * 31) + Integer.hashCode(this.progress)) * 31) + Integer.hashCode(this.estimateTime)) * 31) + Long.hashCode(this.createTime)) * 31;
        Long l10 = this.completeTime;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.errorMessage;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setCompleteTime(Long l10) {
        this.completeTime = l10;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setEstimateTime(int i10) {
        this.estimateTime = i10;
    }

    public final void setOrderId(String str) {
        str.getClass();
        this.orderId = str;
    }

    public final void setProgress(int i10) {
        this.progress = i10;
    }

    public final void setState(TaskState taskState) {
        taskState.getClass();
        this.state = taskState;
    }

    public String toString() {
        return "TranscriptionTask(orderId=" + this.orderId + ", requestId=" + this.requestId + ", filePath=" + this.filePath + ", config=" + this.config + ", state=" + this.state + ", progress=" + this.progress + ", estimateTime=" + this.estimateTime + ", createTime=" + this.createTime + ", completeTime=" + this.completeTime + ", errorMessage=" + this.errorMessage + ")";
    }

    public TranscriptionTask(String str, String str2, String str3, TranscriptionConfig transcriptionConfig, TaskState taskState, int i10, int i11, long j10, Long l10, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        transcriptionConfig.getClass();
        taskState.getClass();
        this.orderId = str;
        this.requestId = str2;
        this.filePath = str3;
        this.config = transcriptionConfig;
        this.state = taskState;
        this.progress = i10;
        this.estimateTime = i11;
        this.createTime = j10;
        this.completeTime = l10;
        this.errorMessage = str4;
    }
}
