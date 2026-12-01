package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.model.ModelFileBags;
import com.baidu.tts.tools.FileTools;
import com.baidu.tts.tools.StringTool;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.tts.s1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8098s1 extends AbstractC8032h3 {

    /* JADX INFO: renamed from: c */
    public volatile AbstractC8087q1 f39220c;

    /* JADX INFO: renamed from: d */
    public C8142z1 f39221d;

    /* JADX INFO: renamed from: e */
    public C8122w1 f39222e;

    /* JADX INFO: renamed from: f */
    public C8110u1 f39223f;

    /* JADX INFO: renamed from: g */
    public C8136y1 f39224g;

    /* JADX INFO: renamed from: h */
    public ThreadPoolExecutor f39225h;

    /* JADX INFO: renamed from: i */
    public C8065m3 f39226i;

    /* JADX INFO: renamed from: com.baidu.tts.s1$a */
    public class a implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        public C8104t1 f39227a;

        public a(C8104t1 c8104t1) {
            this.f39227a = c8104t1;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            C7989b2 c7989b2 = this.f39227a.f39256a;
            c7989b2.f38543d = 5;
            c7989b2.f38544e = 6;
            C7982a2.m42838a().f38509b.m42896a(c7989b2.f38540a, c7989b2.f38544e);
            C7989b2 c7989b3 = this.f39227a.f39256a;
            String str = c7989b3 != null ? c7989b3.f38545f : null;
            LoggerProxy.m42870d("DownloadEngine", "DownloadWork start fileId=" + str);
            if (StringTool.isEmpty(str)) {
                TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39339I0);
                ttsErrorM42860a.setCode(0);
                ttsErrorM42860a.setMessage("fileId is null");
                ttsErrorM42860a.setThrowable(null);
                this.f39227a.m43033a(ttsErrorM42860a);
            } else {
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                ModelFileBags modelFileBags = C8098s1.this.f39226i.m42996a(hashSet).get();
                if (modelFileBags != null) {
                    String url = modelFileBags.getUrl(0);
                    if (url != null) {
                        C7984a4 c7984a4 = new C7984a4();
                        c7984a4.f38513a = false;
                        int i10 = (int) 6000;
                        if (i10 < 1000) {
                            i10 = 5000;
                        }
                        c7984a4.f38514b = i10;
                        C7989b2 c7989b4 = this.f39227a.f39256a;
                        C8092r1 c8092r1 = new C8092r1(this, FileTools.getFile(c7989b4 != null ? c7989b4.f38540a : null), this.f39227a, str);
                        LoggerProxy.m42870d("DownloadEngine", "before get fileId=" + str);
                        c7984a4.m42843a(url, "", "GET", c8092r1);
                    } else {
                        TtsError ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39339I0);
                        ttsErrorM42860a2.setCode(0);
                        ttsErrorM42860a2.setMessage("url is null");
                        ttsErrorM42860a2.setThrowable(null);
                        this.f39227a.m43033a(ttsErrorM42860a2);
                    }
                } else {
                    TtsError ttsErrorM42860a3 = C7997c3.m42859a().m42860a(EnumC8131x2.f39339I0);
                    ttsErrorM42860a3.setCode(0);
                    ttsErrorM42860a3.setMessage("urlbags is null");
                    ttsErrorM42860a3.setThrowable(null);
                    this.f39227a.m43033a(ttsErrorM42860a3);
                }
            }
            LoggerProxy.m42870d("DownloadEngine", "DownloadWork end");
            return null;
        }
    }

    public C8098s1() {
        C8142z1 c8142z1 = new C8142z1(this);
        this.f39221d = c8142z1;
        this.f39222e = new C8122w1(this);
        this.f39223f = new C8110u1(this);
        this.f39224g = new C8136y1(this);
        this.f39220c = c8142z1;
        create();
    }

    /* JADX INFO: renamed from: a */
    public C8116v1 m43028a(C8104t1 c8104t1) {
        return this.f39220c.mo43019a(c8104t1);
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: c */
    public boolean mo42931c() {
        return this.f39220c == this.f39224g;
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: d */
    public boolean mo42932d() {
        return Thread.currentThread().isInterrupted() || this.f39220c == this.f39222e;
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: e */
    public TtsError mo42933e() {
        return this.f39220c.create();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: f */
    public void mo42934f() {
        this.f39220c.destroy();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: g */
    public void mo42935g() {
        this.f39220c.pause();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: h */
    public void mo42936h() {
        this.f39220c.resume();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: i */
    public void mo42937i() {
        this.f39220c.start();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: j */
    public void mo42938j() {
        this.f39220c.stop();
    }

    /* JADX INFO: renamed from: k */
    public void m43029k() {
        LoggerProxy.m42870d("DownloadEngine", "enter stop");
        ThreadPoolExecutor threadPoolExecutor = this.f39225h;
        if (threadPoolExecutor != null) {
            if (!threadPoolExecutor.isShutdown()) {
                this.f39225h.shutdownNow();
            }
            try {
                LoggerProxy.m42870d("DownloadEngine", "before awaitTermination");
                LoggerProxy.m42870d("DownloadEngine", "after awaitTermination isTermination=" + this.f39225h.awaitTermination(6000L, TimeUnit.MILLISECONDS));
            } catch (InterruptedException unused) {
            }
            this.f39225h = null;
        }
        LoggerProxy.m42870d("DownloadEngine", "end stop");
    }
}
