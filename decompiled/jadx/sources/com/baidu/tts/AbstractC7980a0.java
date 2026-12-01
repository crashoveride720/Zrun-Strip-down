package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.tts.a0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7980a0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC8079p f38502a;

    /* JADX INFO: renamed from: a */
    public abstract int mo42827a(C8113u4 c8113u4);

    /* JADX INFO: renamed from: a */
    public abstract int mo42828a(C8119v4 c8119v4);

    /* JADX INFO: renamed from: a */
    public abstract TtsError mo42832a(C8139y4 c8139y4) throws InterruptedException;

    /* JADX INFO: renamed from: a */
    public void m42833a(InterfaceC8079p interfaceC8079p) {
        this.f38502a = interfaceC8079p;
        C8057l1 c8057l1M42978a = C8057l1.m42978a();
        InterfaceC8079p interfaceC8079p2 = this.f38502a;
        synchronized (c8057l1M42978a) {
            c8057l1M42978a.f38978i = interfaceC8079p2;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract <T> void mo42834a(T t10);

    /* JADX INFO: renamed from: b */
    public abstract int mo42835b(C8113u4 c8113u4);

    /* JADX INFO: renamed from: b */
    public TtsError mo42836b() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int mo42829a(C8125w4 c8125w4) {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public int mo42830a(HashMap<String, String> map) {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public TtsError mo42831a() {
        return null;
    }
}
