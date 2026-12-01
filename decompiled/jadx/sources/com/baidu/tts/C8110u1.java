package com.baidu.tts;

import com.baidu.tts.C8098s1.a;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.baidu.tts.u1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8110u1 extends AbstractC8087q1 {
    public C8110u1(C8098s1 c8098s1) {
        super(c8098s1);
    }

    @Override // com.baidu.tts.AbstractC8087q1
    /* JADX INFO: renamed from: a */
    public C8116v1 mo43019a(C8104t1 c8104t1) {
        Future<Void> futureSubmit;
        C8098s1 c8098s1 = this.f39094a;
        c8098s1.getClass();
        C8098s1.a aVar = c8098s1.new a(c8104t1);
        C7989b2 c7989b2 = c8104t1.f39256a;
        c7989b2.getClass();
        LoggerProxy.m42870d("FsFileInfoFlyweight", "queueForDownload fileId=" + c7989b2.f38545f + "--filestate=" + c7989b2.f38543d);
        c7989b2.f38543d = 4;
        LoggerProxy.m42870d("DownloadEngine", "before submit");
        try {
            futureSubmit = c8098s1.f39225h.submit(aVar);
        } catch (Exception e10) {
            LoggerProxy.m42870d("DownloadEngine", "submit exception");
            TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39355Q0);
            ttsErrorM42860a.setThrowable(e10);
            c8104t1.m43033a(ttsErrorM42860a);
            futureSubmit = null;
        }
        C8116v1 c8116v1 = new C8116v1();
        c8116v1.f39292a = futureSubmit;
        c8116v1.f39293b = aVar;
        return c8116v1;
    }

    @Override // com.baidu.tts.AbstractC8087q1, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        stop();
        if (this.f39094a.f39220c != this) {
            C8098s1 c8098s1 = this.f39094a;
            synchronized (c8098s1) {
                c8098s1.mo42934f();
            }
        }
    }

    @Override // com.baidu.tts.AbstractC8087q1, com.baidu.tts.InterfaceC8039i3
    public void pause() {
        C8098s1 c8098s1 = this.f39094a;
        c8098s1.f39220c = c8098s1.f39224g;
    }

    @Override // com.baidu.tts.AbstractC8087q1, com.baidu.tts.InterfaceC8039i3
    public void stop() {
        this.f39094a.m43029k();
        C8098s1 c8098s1 = this.f39094a;
        c8098s1.f39220c = c8098s1.f39222e;
    }
}
