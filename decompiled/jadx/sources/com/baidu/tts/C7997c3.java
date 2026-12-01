package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import java.util.Hashtable;

/* JADX INFO: renamed from: com.baidu.tts.c3 */
/* JADX INFO: loaded from: classes3.dex */
public class C7997c3 {

    /* JADX INFO: renamed from: b */
    public static volatile C7997c3 f38566b;

    /* JADX INFO: renamed from: a */
    public Hashtable<EnumC8131x2, C7990b3> f38567a = new Hashtable<>();

    /* JADX INFO: renamed from: a */
    public TtsError m42860a(EnumC8131x2 enumC8131x2) {
        C7990b3 c7990b3 = this.f38567a.get(enumC8131x2);
        if (c7990b3 == null) {
            c7990b3 = new C7990b3(enumC8131x2);
            this.f38567a.put(enumC8131x2, c7990b3);
        }
        TtsError ttsError = new TtsError();
        ttsError.setTtsErrorFlyweight(c7990b3);
        return ttsError;
    }

    /* JADX INFO: renamed from: a */
    public static C7997c3 m42859a() {
        if (f38566b == null) {
            synchronized (C7997c3.class) {
                try {
                    if (f38566b == null) {
                        f38566b = new C7997c3();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38566b;
    }
}
