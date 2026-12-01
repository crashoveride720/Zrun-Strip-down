package androidx.media;

import android.media.AudioAttributes;
import p634t5.AbstractC18691b;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(AbstractC18691b abstractC18691b) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f4629a = (AudioAttributes) abstractC18691b.m90750r(audioAttributesImplApi26.f4629a, 1);
        audioAttributesImplApi26.f4630b = abstractC18691b.m90748p(audioAttributesImplApi26.f4630b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC18691b abstractC18691b) {
        abstractC18691b.m90756x(false, false);
        abstractC18691b.m90726H(audioAttributesImplApi26.f4629a, 1);
        abstractC18691b.m90724F(audioAttributesImplApi26.f4630b, 2);
    }
}
