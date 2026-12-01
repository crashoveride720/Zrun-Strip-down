package com.artillery.wechat.model;

import androidx.annotation.Keep;
import java.io.File;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AudioFile2TextBody {
    public final File addio;
    public final String language;

    public AudioFile2TextBody(File file, String str) {
        file.getClass();
        str.getClass();
        this.addio = file;
        this.language = str;
    }

    public static /* synthetic */ AudioFile2TextBody copy$default(AudioFile2TextBody audioFile2TextBody, File file, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = audioFile2TextBody.addio;
        }
        if ((i10 & 2) != 0) {
            str = audioFile2TextBody.language;
        }
        return audioFile2TextBody.copy(file, str);
    }

    public final File component1() {
        return this.addio;
    }

    public final String component2() {
        return this.language;
    }

    public final AudioFile2TextBody copy(File file, String str) {
        file.getClass();
        str.getClass();
        return new AudioFile2TextBody(file, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioFile2TextBody)) {
            return false;
        }
        AudioFile2TextBody audioFile2TextBody = (AudioFile2TextBody) obj;
        return C15526s.m79938b(this.addio, audioFile2TextBody.addio) && C15526s.m79938b(this.language, audioFile2TextBody.language);
    }

    public int hashCode() {
        return (this.addio.hashCode() * 31) + this.language.hashCode();
    }

    public String toString() {
        return "AudioFile2TextBody(addio=" + this.addio + ", language=" + this.language + ")";
    }
}
