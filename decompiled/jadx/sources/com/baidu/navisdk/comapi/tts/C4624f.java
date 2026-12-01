package com.baidu.navisdk.comapi.tts;

import com.baidu.navisdk.framework.interfaces.voice.InterfaceC4741a;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4624f {

    /* JADX INFO: renamed from: a */
    private static volatile C4624f f22107a;

    /* JADX INFO: renamed from: a */
    public static C4624f m20754a() {
        if (f22107a == null) {
            synchronized (C4624f.class) {
                try {
                    if (f22107a == null) {
                        f22107a = new C4624f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22107a;
    }

    /* JADX INFO: renamed from: a */
    public void m20755a(InterfaceC4741a interfaceC4741a) {
    }
}
