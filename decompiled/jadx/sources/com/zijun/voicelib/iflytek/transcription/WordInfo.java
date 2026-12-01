package com.zijun.voicelib.iflytek.transcription;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class WordInfo {
    private final long beginFrame;
    private final long endFrame;
    private final String property;
    private final String word;

    public WordInfo(String str, long j10, long j11, String str2) {
        str.getClass();
        str2.getClass();
        this.word = str;
        this.beginFrame = j10;
        this.endFrame = j11;
        this.property = str2;
    }

    public static /* synthetic */ WordInfo copy$default(WordInfo wordInfo, String str, long j10, long j11, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wordInfo.word;
        }
        if ((i10 & 2) != 0) {
            j10 = wordInfo.beginFrame;
        }
        if ((i10 & 4) != 0) {
            j11 = wordInfo.endFrame;
        }
        if ((i10 & 8) != 0) {
            str2 = wordInfo.property;
        }
        String str3 = str2;
        return wordInfo.copy(str, j10, j11, str3);
    }

    public final String component1() {
        return this.word;
    }

    public final long component2() {
        return this.beginFrame;
    }

    public final long component3() {
        return this.endFrame;
    }

    public final String component4() {
        return this.property;
    }

    public final WordInfo copy(String str, long j10, long j11, String str2) {
        str.getClass();
        str2.getClass();
        return new WordInfo(str, j10, j11, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WordInfo)) {
            return false;
        }
        WordInfo wordInfo = (WordInfo) obj;
        return C15526s.m79938b(this.word, wordInfo.word) && this.beginFrame == wordInfo.beginFrame && this.endFrame == wordInfo.endFrame && C15526s.m79938b(this.property, wordInfo.property);
    }

    public final long getBeginFrame() {
        return this.beginFrame;
    }

    public final long getEndFrame() {
        return this.endFrame;
    }

    public final String getProperty() {
        return this.property;
    }

    public final String getWord() {
        return this.word;
    }

    public int hashCode() {
        return (((((this.word.hashCode() * 31) + Long.hashCode(this.beginFrame)) * 31) + Long.hashCode(this.endFrame)) * 31) + this.property.hashCode();
    }

    public String toString() {
        return "WordInfo(word=" + this.word + ", beginFrame=" + this.beginFrame + ", endFrame=" + this.endFrame + ", property=" + this.property + ")";
    }
}
