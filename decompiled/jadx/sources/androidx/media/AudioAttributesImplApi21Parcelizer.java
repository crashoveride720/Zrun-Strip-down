package androidx.media;

import android.media.AudioAttributes;
import p634t5.AbstractC18691b;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AbstractC18691b abstractC18691b) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f4629a = (AudioAttributes) abstractC18691b.m90750r(audioAttributesImplApi21.f4629a, 1);
        audioAttributesImplApi21.f4630b = abstractC18691b.m90748p(audioAttributesImplApi21.f4630b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC18691b abstractC18691b) {
        abstractC18691b.m90756x(false, false);
        abstractC18691b.m90726H(audioAttributesImplApi21.f4629a, 1);
        abstractC18691b.m90724F(audioAttributesImplApi21.f4630b, 2);
    }
}
