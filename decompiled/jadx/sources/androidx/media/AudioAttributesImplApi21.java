package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public AudioAttributes f4629a;

    /* JADX INFO: renamed from: b */
    public int f4630b;

    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i10) {
        this.f4629a = audioAttributes;
        this.f4630b = i10;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f4629a.equals(((AudioAttributesImplApi21) obj).f4629a);
        }
        return false;
    }

    public int hashCode() {
        return this.f4629a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f4629a;
    }

    public AudioAttributesImplApi21() {
        this.f4630b = -1;
    }
}
