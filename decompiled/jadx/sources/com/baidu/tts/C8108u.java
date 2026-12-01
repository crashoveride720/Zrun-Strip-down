package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.emstatistics.TtsStatsUpload;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.tts.u */
/* JADX INFO: loaded from: classes3.dex */
public class C8108u extends AbstractC8085q {

    /* JADX INFO: renamed from: f */
    public ExecutorService f39273f;

    /* JADX INFO: renamed from: g */
    public C8140z f39274g;

    /* JADX INFO: renamed from: h */
    public C8120w f39275h;

    /* JADX INFO: renamed from: i */
    public C8134y f39276i;

    /* JADX INFO: renamed from: j */
    public C8128x f39277j;

    /* JADX INFO: renamed from: com.baidu.tts.u$a */
    public class a implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        public C8139y4 f39278a;

        public a(C8139y4 c8139y4) {
            this.f39278a = c8139y4;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            try {
                C8108u c8108u = C8108u.this;
                C8139y4 c8139y4 = this.f39278a;
                String str = c8139y4.f39490i;
                C8133x4 c8133x4 = new C8133x4();
                c8133x4.f39443i = c8139y4;
                c8133x4.f39438d = str;
                if (c8108u.m42930b()) {
                    c8133x4.f39435a = EnumC8076o2.SYN_START;
                    List<InterfaceC8079p> list = c8108u.f39092d;
                    if (list != null) {
                        for (InterfaceC8079p interfaceC8079p : list) {
                            if (interfaceC8079p != null) {
                                interfaceC8079p.onSynthesizeStart(c8133x4);
                            }
                        }
                    }
                }
                TtsError ttsErrorMo42832a = C8108u.this.f39091c.mo42832a(this.f39278a);
                if (ttsErrorMo42832a == null) {
                    LoggerProxy.m42870d("EngineExecutor", "synthesize has finished successfully.");
                    return null;
                }
                C8108u c8108u2 = C8108u.this;
                C8139y4 c8139y5 = this.f39278a;
                String str2 = c8139y5.f39490i;
                C8133x4 c8133x5 = new C8133x4();
                c8133x5.f39443i = c8139y5;
                c8133x5.f39438d = str2;
                c8133x5.f39444j = ttsErrorMo42832a;
                c8108u2.m43016b(c8133x5);
                return null;
            } catch (InterruptedException unused) {
                LoggerProxy.m42870d("EngineExecutor", "synthesize interrupted!");
                return null;
            }
        }
    }

    public C8108u() {
        C8140z c8140z = new C8140z(this);
        this.f39274g = c8140z;
        this.f39275h = new C8120w(this);
        this.f39276i = new C8134y(this);
        this.f39277j = new C8128x(this);
        this.f39093e = c8140z;
    }

    /* JADX INFO: renamed from: a */
    public final void m43040a(boolean z10) {
        if (z10) {
            m43018d(null);
            return;
        }
        C8133x4 c8133x4 = new C8133x4();
        c8133x4.f39444j = C7997c3.m42859a().m42860a(EnumC8131x2.f39325B0);
        m43018d(c8133x4);
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: c */
    public boolean mo42931c() {
        return this.f39093e == this.f39277j;
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: d */
    public boolean mo42932d() {
        return Thread.currentThread().isInterrupted() || this.f39093e == this.f39275h;
    }

    /* JADX INFO: renamed from: k */
    public void m43041k() {
        if (C8084p4.f39088c != null) {
            synchronized (C8084p4.class) {
                try {
                    if (C8084p4.f39088c != null) {
                        C8084p4.f39088c.m43013b();
                        C8084p4.f39088c = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f39091c.mo42836b();
        C8057l1 c8057l1M42978a = C8057l1.m42978a();
        if (c8057l1M42978a.f38982m && !c8057l1M42978a.f38979j) {
            c8057l1M42978a.f38979j = true;
            c8057l1M42978a.f38973d.clear();
            c8057l1M42978a.f38981l.interrupt();
            try {
                LoggerProxy.m42872i("StreamDecoder", "wait thread exit+++.");
                c8057l1M42978a.f38980k.acquire();
                LoggerProxy.m42872i("StreamDecoder", "wait thread exit---");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            C8057l1.f38969n = null;
        }
        this.f39092d = null;
    }

    /* JADX INFO: renamed from: l */
    public void m43042l() {
        ExecutorService executorService = this.f39273f;
        if (executorService != null) {
            if (!executorService.isShutdown()) {
                this.f39273f.shutdownNow();
                TtsStatsUpload.getInstance().setOnlineDoneFlag(true);
            }
            try {
                LoggerProxy.m42870d("EngineExecutor", "before awaitTermination");
                boolean zAwaitTermination = this.f39273f.awaitTermination(10000L, TimeUnit.MILLISECONDS);
                LoggerProxy.m42870d("EngineExecutor", "after awaitTermination isTermination=" + zAwaitTermination);
                C8057l1 c8057l1M42978a = C8057l1.m42978a();
                c8057l1M42978a.f38973d.clear();
                synchronized (c8057l1M42978a.f38976g) {
                    c8057l1M42978a.f38974e = 0;
                    c8057l1M42978a.f38975f = true;
                }
                c8057l1M42978a.f38981l.interrupt();
                m43040a(zAwaitTermination);
            } catch (InterruptedException unused) {
                m43040a(false);
            }
            this.f39273f = null;
        }
    }
}
