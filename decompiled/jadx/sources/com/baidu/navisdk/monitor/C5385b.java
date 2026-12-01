package com.baidu.navisdk.monitor;

import android.os.SystemClock;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.baidu.location.BaiduLocationProvider;

/* JADX INFO: renamed from: com.baidu.navisdk.monitor.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5385b {

    /* JADX INFO: renamed from: a */
    private long f26344a = 0;

    /* JADX INFO: renamed from: b */
    private long f26345b = 0;

    /* JADX INFO: renamed from: c */
    private boolean f26346c = false;

    /* JADX INFO: renamed from: d */
    private final C5384a.c f26347d = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.monitor.b$a */
    public class a extends C5384a.c {
        public a() {
        }

        @Override // com.baidu.navisdk.monitor.C5384a.c
        /* JADX INFO: renamed from: a */
        public void mo25859a() {
            super.mo25859a();
            if (C5385b.this.m25866a()) {
                C5385b.this.f26345b = SystemClock.uptimeMillis();
                C5385b.this.m25865e();
            }
        }

        @Override // com.baidu.navisdk.monitor.C5384a.c
        /* JADX INFO: renamed from: b */
        public void mo25860b() {
            super.mo25860b();
            if (C5385b.this.m25866a()) {
                C5385b.this.f26344a = SystemClock.uptimeMillis();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.monitor.b$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f26349a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C5385b c5385b, String str, String str2, long j10) {
            super(str, str2);
            this.f26349a = j10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C7411b.m39083r().m39086a("4.0.25.1741", "3", String.valueOf(this.f26349a));
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.monitor.b$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private static final C5385b f26350a = new C5385b();
    }

    /* JADX INFO: renamed from: d */
    public static C5385b m25864d() {
        return c.f26350a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m25865e() {
        long j10 = this.f26345b - this.f26344a;
        if (j10 >= BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS) {
            C7418c.m39119a().mo39126c(new b(this, "SdkBlockMonitor-notifyCostTime", null, j10), new C7420e(202, 0));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25867b() {
        if (this.f26346c) {
            return;
        }
        this.f26346c = true;
        C5384a.m25852d().m25853a(this.f26347d);
        C7411b.m39083r().mo21702a("4.0.25.1741", "1");
    }

    /* JADX INFO: renamed from: c */
    public void m25868c() {
        if (this.f26346c) {
            this.f26346c = false;
            C5384a.m25852d().m25856b(this.f26347d);
            C7411b.m39083r().mo21702a("4.0.25.1741", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m25866a() {
        return true;
    }
}
