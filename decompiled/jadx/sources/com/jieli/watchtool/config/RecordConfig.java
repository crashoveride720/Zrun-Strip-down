package com.jieli.watchtool.config;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes4.dex */
public final class RecordConfig {
    private final AudioFormat audioFormat;
    private final boolean saveOpusFile;

    public /* synthetic */ RecordConfig(AudioFormat audioFormat, boolean z10, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? AudioFormat.PCM : audioFormat, (i10 & 2) != 0 ? true : z10);
    }

    public static /* synthetic */ RecordConfig copy$default(RecordConfig recordConfig, AudioFormat audioFormat, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            audioFormat = recordConfig.audioFormat;
        }
        if ((i10 & 2) != 0) {
            z10 = recordConfig.saveOpusFile;
        }
        return recordConfig.copy(audioFormat, z10);
    }

    public final AudioFormat component1() {
        return this.audioFormat;
    }

    public final boolean component2() {
        return this.saveOpusFile;
    }

    public final RecordConfig copy(AudioFormat audioFormat, boolean z10) {
        audioFormat.getClass();
        return new RecordConfig(audioFormat, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordConfig)) {
            return false;
        }
        RecordConfig recordConfig = (RecordConfig) obj;
        return this.audioFormat == recordConfig.audioFormat && this.saveOpusFile == recordConfig.saveOpusFile;
    }

    public final AudioFormat getAudioFormat() {
        return this.audioFormat;
    }

    public final boolean getSaveOpusFile() {
        return this.saveOpusFile;
    }

    public int hashCode() {
        return (this.audioFormat.hashCode() * 31) + Boolean.hashCode(this.saveOpusFile);
    }

    public String toString() {
        return "RecordConfig(audioFormat=" + this.audioFormat + ", saveOpusFile=" + this.saveOpusFile + ")";
    }

    public RecordConfig(AudioFormat audioFormat, boolean z10) {
        audioFormat.getClass();
        this.audioFormat = audioFormat;
        this.saveOpusFile = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecordConfig() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }
}
