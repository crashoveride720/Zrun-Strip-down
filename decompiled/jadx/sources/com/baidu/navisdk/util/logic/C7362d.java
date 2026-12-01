package com.baidu.navisdk.util.logic;

import android.os.Message;
import android.os.SystemClock;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7429d;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7362d {

    /* JADX INFO: renamed from: c */
    private static C7362d f35115c = null;

    /* JADX INFO: renamed from: d */
    public static volatile boolean f35116d = true;

    /* JADX INFO: renamed from: a */
    private volatile long f35117a = 0;

    /* JADX INFO: renamed from: b */
    private final AbstractHandlerC7429d f35118b = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.d$a */
    public class a extends AbstractHandlerC7429d {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            EnumC7268i.GPS.m38105a("Location-HD", "hms control care:4480");
            observe(4480);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7429d
        public void onMessage(Message message) {
            int i10;
            if (message == null) {
                return;
            }
            try {
                EnumC7268i enumC7268i = EnumC7268i.GPS;
                if (enumC7268i.m38111a()) {
                    enumC7268i.m38105a("Location-HD", "hms control msg.what:" + message.what + " msg.arg1:" + message.arg1 + " msg.arg2:" + message.arg2 + " msg.obj:" + message.obj + " control:" + C7362d.f35116d);
                }
                if (message.what == 4480 && C7362d.f35116d && (i10 = message.arg1) != 0) {
                    if (i10 == 1) {
                        enumC7268i.m38105a("Location-HD", "hms control start");
                        C7362d.this.m38682c();
                    } else if (i10 == 2) {
                        enumC7268i.m38105a("Location-HD", "hms control stop");
                        C7362d.this.m38683d();
                    }
                }
            } catch (Throwable th2) {
                EnumC7268i enumC7268i2 = EnumC7268i.GPS;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38116c("Location-HD", "mVMsgHandler exeption:" + th2.getMessage());
                }
            }
        }
    }

    private C7362d() {
    }

    /* JADX INFO: renamed from: e */
    public static synchronized C7362d m38677e() {
        try {
            if (f35115c == null) {
                f35115c = new C7362d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f35115c;
    }

    /* JADX INFO: renamed from: a */
    public void m38678a() {
        m38679a(C5032a.m23099b().m23105a("enable_hms_location", true));
        m38680b(C5032a.m23099b().m23105a("enable_hms_navi_control", true));
        C7439b.m39156a(this.f35118b);
    }

    /* JADX INFO: renamed from: b */
    public boolean m38681b() {
        boolean z10 = SystemClock.elapsedRealtime() - this.f35117a <= 2000;
        if (!z10) {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("Location-HD", "hms-gps timeout");
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public void m38682c() {
        C5367a.m25758d(8);
    }

    /* JADX INFO: renamed from: d */
    public void m38683d() {
        C5367a.m25758d(9);
    }

    /* JADX INFO: renamed from: a */
    public void m38679a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("Location-HD", "setHMSEnable:" + z10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38680b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("Location-HD", "setHMSNaviControlEnable:" + z10);
        }
        f35116d = z10;
    }
}
