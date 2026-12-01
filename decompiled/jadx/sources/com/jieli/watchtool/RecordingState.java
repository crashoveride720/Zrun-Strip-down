package com.jieli.watchtool;

import com.jieli.watchtool.config.AudioFormat;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes4.dex */
public final class RecordingState {
    private final AudioFormat audioFormat;
    private final boolean isRecording;
    private final String progress;
    private final Integer state;

    public /* synthetic */ RecordingState(boolean z10, Integer num, String str, AudioFormat audioFormat, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? AudioFormat.PCM : audioFormat);
    }

    public static /* synthetic */ RecordingState copy$default(RecordingState recordingState, boolean z10, Integer num, String str, AudioFormat audioFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = recordingState.isRecording;
        }
        if ((i10 & 2) != 0) {
            num = recordingState.state;
        }
        if ((i10 & 4) != 0) {
            str = recordingState.progress;
        }
        if ((i10 & 8) != 0) {
            audioFormat = recordingState.audioFormat;
        }
        return recordingState.copy(z10, num, str, audioFormat);
    }

    public final boolean component1() {
        return this.isRecording;
    }

    public final Integer component2() {
        return this.state;
    }

    public final String component3() {
        return this.progress;
    }

    public final AudioFormat component4() {
        return this.audioFormat;
    }

    public final RecordingState copy(boolean z10, Integer num, String str, AudioFormat audioFormat) {
        str.getClass();
        audioFormat.getClass();
        return new RecordingState(z10, num, str, audioFormat);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordingState)) {
            return false;
        }
        RecordingState recordingState = (RecordingState) obj;
        return this.isRecording == recordingState.isRecording && C15526s.m79938b(this.state, recordingState.state) && C15526s.m79938b(this.progress, recordingState.progress) && this.audioFormat == recordingState.audioFormat;
    }

    public final AudioFormat getAudioFormat() {
        return this.audioFormat;
    }

    public final String getProgress() {
        return this.progress;
    }

    public final Integer getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isRecording) * 31;
        Integer num = this.state;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.progress.hashCode()) * 31) + this.audioFormat.hashCode();
    }

    public final boolean isRecording() {
        return this.isRecording;
    }

    public String toString() {
        return "RecordingState(isRecording=" + this.isRecording + ", state=" + this.state + ", progress=" + this.progress + ", audioFormat=" + this.audioFormat + ")";
    }

    public RecordingState(boolean z10, Integer num, String str, AudioFormat audioFormat) {
        str.getClass();
        audioFormat.getClass();
        this.isRecording = z10;
        this.state = num;
        this.progress = str;
        this.audioFormat = audioFormat;
    }

    public RecordingState() {
        this(false, null, null, null, 15, null);
    }
}
