package androidx.media;

import p634t5.AbstractC18691b;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC18691b abstractC18691b) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f4628a = (AudioAttributesImpl) abstractC18691b.m90754v(audioAttributesCompat.f4628a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC18691b abstractC18691b) {
        abstractC18691b.m90756x(false, false);
        abstractC18691b.m90731M(audioAttributesCompat.f4628a, 1);
    }
}
