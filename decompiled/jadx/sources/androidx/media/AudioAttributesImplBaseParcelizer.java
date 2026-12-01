package androidx.media;

import p634t5.AbstractC18691b;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC18691b abstractC18691b) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f4631a = abstractC18691b.m90748p(audioAttributesImplBase.f4631a, 1);
        audioAttributesImplBase.f4632b = abstractC18691b.m90748p(audioAttributesImplBase.f4632b, 2);
        audioAttributesImplBase.f4633c = abstractC18691b.m90748p(audioAttributesImplBase.f4633c, 3);
        audioAttributesImplBase.f4634d = abstractC18691b.m90748p(audioAttributesImplBase.f4634d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC18691b abstractC18691b) {
        abstractC18691b.m90756x(false, false);
        abstractC18691b.m90724F(audioAttributesImplBase.f4631a, 1);
        abstractC18691b.m90724F(audioAttributesImplBase.f4632b, 2);
        abstractC18691b.m90724F(audioAttributesImplBase.f4633c, 3);
        abstractC18691b.m90724F(audioAttributesImplBase.f4634d, 4);
    }
}
