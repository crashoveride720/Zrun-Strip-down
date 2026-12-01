package com.baidu.navisdk.framework.vmsr;

import android.content.Context;
import android.view.KeyEvent;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.s */
/* JADX INFO: loaded from: classes2.dex */
public class C4799s implements InterfaceC4793m {

    /* JADX INFO: renamed from: a */
    private C4794n f22676a;

    /* JADX INFO: renamed from: b */
    private C4783c f22677b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4793m f22678c;

    public C4799s(Context context) {
        this.f22676a = new C4794n(context);
        this.f22677b = new C4783c(context);
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21585a(int i10) {
        InterfaceC4793m interfaceC4793m = this.f22678c;
        boolean zMo21544a = this.f22676a.mo21544a();
        if (!zMo21544a) {
            if (i10 == 2) {
                i10 = 128;
            } else if (i10 == 4) {
                i10 = 256;
            } else if (i10 == 8) {
                i10 = 512;
            } else if (i10 == 16) {
                i10 = 1024;
            } else if (i10 == 32) {
                i10 = 2048;
            }
        }
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21585a(i10);
        }
        C4783c c4783c = this.f22677b;
        if (c4783c == null || this.f22676a == null || !zMo21544a) {
            return;
        }
        c4783c.mo21549s();
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: b */
    public void mo21591b(int i10) {
        InterfaceC4793m interfaceC4793m = this.f22678c;
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21591b(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public float m21655c() {
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            return c4794n.m21568f();
        }
        C4783c c4783c = this.f22677b;
        return c4783c != null ? c4783c.m21568f() : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: d */
    public void m21656d() {
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.m21573k();
        }
        C4783c c4783c = this.f22677b;
        if (c4783c != null) {
            c4783c.m21573k();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m21657e() {
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.m21574l();
        }
        C4783c c4783c = this.f22677b;
        if (c4783c != null) {
            c4783c.m21574l();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m21658f() throws Throwable {
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.mo21545o();
        }
        C4783c c4783c = this.f22677b;
        if (c4783c == null || !this.f22676a.f22562c || c4783c.m21551w()) {
            this.f22677b = null;
            return true;
        }
        this.f22677b.mo21545o();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m21659g() {
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.mo21547q();
        }
        if (this.f22677b == null || this.f22676a.mo21544a()) {
            return;
        }
        this.f22677b.mo21547q();
    }

    /* JADX INFO: renamed from: h */
    public boolean m21660h() {
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.m21636x();
        }
        C4783c c4783c = this.f22677b;
        if (c4783c == null) {
            return true;
        }
        c4783c.m21552x();
        return true;
    }

    /* JADX INFO: renamed from: i */
    public void m21661i() {
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.mo21549s();
        }
        C4783c c4783c = this.f22677b;
        if (c4783c != null) {
            c4783c.mo21549s();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m21662j() {
        this.f22678c = null;
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.m21577t();
        }
        C4783c c4783c = this.f22677b;
        if (c4783c != null) {
            c4783c.m21577t();
        }
    }

    /* JADX INFO: renamed from: b */
    public C4794n m21654b() {
        return this.f22676a;
    }

    /* JADX INFO: renamed from: a */
    public void m21651a(float f10, float f11, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "onGpsChange speed:" + f10 + "accuracy:" + f11);
        }
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.mo21543a(f10, f11, i10);
        }
        C4783c c4783c = this.f22677b;
        if (c4783c != null) {
            c4783c.mo21543a(f10, f11, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21652a(int i10, KeyEvent keyEvent) {
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.m21557a(i10, keyEvent);
        }
        C4783c c4783c = this.f22677b;
        if (c4783c != null) {
            c4783c.m21557a(i10, keyEvent);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21653a(InterfaceC4793m interfaceC4793m) {
        this.f22678c = interfaceC4793m;
        C4794n c4794n = this.f22676a;
        if (c4794n != null) {
            c4794n.m21558a(this);
        }
        C4783c c4783c = this.f22677b;
        if (c4783c != null) {
            c4783c.m21558a(this);
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21590a(boolean z10, float f10) {
        InterfaceC4793m interfaceC4793m = this.f22678c;
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21590a(z10, f10);
        }
    }

    /* JADX INFO: renamed from: a */
    public C4783c m21650a() {
        return this.f22677b;
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21586a(int i10, int i11) {
        InterfaceC4793m interfaceC4793m = this.f22678c;
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21586a(i10, i11);
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21587a(int i10, String str) {
        InterfaceC4793m interfaceC4793m = this.f22678c;
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21587a(i10, str);
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21588a(int i10, String str, String str2, String str3) {
        InterfaceC4793m interfaceC4793m = this.f22678c;
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21588a(i10, str, str2, str3);
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21589a(int i10, boolean z10) {
        C4783c c4783c;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "onSysReady sys:" + i10 + ", isReady:" + z10);
        }
        if (i10 == 1) {
            if (z10) {
                C4783c c4783c2 = this.f22677b;
                if (c4783c2 != null) {
                    c4783c2.mo21549s();
                    return;
                }
                return;
            }
            C4794n c4794n = this.f22676a;
            if (c4794n == null || !c4794n.m21571i() || (c4783c = this.f22677b) == null) {
                return;
            }
            c4783c.mo21547q();
        }
    }
}
