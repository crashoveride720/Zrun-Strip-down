package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AudioItemModel {
    private final String audioItemId;
    private final StreamModel stream;

    public AudioItemModel(String str, StreamModel streamModel) {
        str.getClass();
        streamModel.getClass();
        this.audioItemId = str;
        this.stream = streamModel;
    }

    public static /* synthetic */ AudioItemModel copy$default(AudioItemModel audioItemModel, String str, StreamModel streamModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = audioItemModel.audioItemId;
        }
        if ((i10 & 2) != 0) {
            streamModel = audioItemModel.stream;
        }
        return audioItemModel.copy(str, streamModel);
    }

    public final String component1() {
        return this.audioItemId;
    }

    public final StreamModel component2() {
        return this.stream;
    }

    public final AudioItemModel copy(String str, StreamModel streamModel) {
        str.getClass();
        streamModel.getClass();
        return new AudioItemModel(str, streamModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioItemModel)) {
            return false;
        }
        AudioItemModel audioItemModel = (AudioItemModel) obj;
        return C15526s.m79938b(this.audioItemId, audioItemModel.audioItemId) && C15526s.m79938b(this.stream, audioItemModel.stream);
    }

    public final String getAudioItemId() {
        return this.audioItemId;
    }

    public final StreamModel getStream() {
        return this.stream;
    }

    public int hashCode() {
        return (this.audioItemId.hashCode() * 31) + this.stream.hashCode();
    }

    public String toString() {
        return "AudioItemModel(audioItemId=" + this.audioItemId + ", stream=" + this.stream + ')';
    }
}
