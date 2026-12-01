package com.baidu.navisdk.pronavi.data.model;

import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.data.C5455k;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C5480u extends C5403b {

    /* JADX INFO: renamed from: a */
    private final C5455k f26788a = new C5455k();

    /* JADX INFO: renamed from: b */
    private final C4750d<C5455k> f26789b = new C4750d<>();

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: f */
    private final void m26647f() {
        this.f26789b.setValue(this.f26788a);
    }

    /* JADX INFO: renamed from: a */
    public final void m26649a(float f10) {
        boolean z10;
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        int iM37984a = (int) C7255b0.m37984a(f10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSpeedVM", "updateCurVdrSpeed --> isTunnelVdrMode = " + this.f26788a.m26377g() + ", vdrSpeed = " + iM37984a + ", lastVdrSpeed = " + this.f26788a.m26375e() + ", lastSpeed= " + this.f26788a.m26371c());
        }
        boolean z11 = true;
        if (this.f26788a.m26375e() != iM37984a) {
            this.f26788a.m26374d(iM37984a);
            z10 = true;
        } else {
            z10 = false;
        }
        if (!this.f26788a.m26377g() || this.f26788a.m26371c() == iM37984a) {
            z11 = z10;
        } else {
            this.f26788a.m26369b(iM37984a);
        }
        if (z11) {
            m26647f();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26653b(int i10) {
        if (this.f26788a.m26373d() != i10) {
            this.f26788a.m26372c(i10);
            m26647f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m26655c() {
        return this.f26788a.m26371c();
    }

    /* JADX INFO: renamed from: d */
    public final C5455k m26656d() {
        return this.f26788a;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1063x<C5455k> m26657e() {
        return this.f26789b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.u$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26654b(boolean z10) {
        if (this.f26788a.m26377g() != z10) {
            this.f26788a.m26370b(z10);
            m26647f();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26652b() {
        this.f26788a.m26365a();
        m26647f();
    }

    /* JADX INFO: renamed from: a */
    public final void m26650a(int i10) {
        if (this.f26788a.m26368b() != i10) {
            this.f26788a.m26366a(i10);
            m26647f();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26651a(boolean z10) {
        if (this.f26788a.m26376f() != z10) {
            this.f26788a.m26367a(z10);
            m26647f();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26648a(double d10) {
        if (d10 < 0.0d) {
            return;
        }
        int iM37984a = (int) C7255b0.m37984a(d10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSpeedVM", "updateCurSpeed --> isTunnelVdrMode = " + this.f26788a.m26377g() + ", speed = " + iM37984a + ", lastSpeed= " + this.f26788a.m26371c());
        }
        if (this.f26788a.m26377g() || this.f26788a.m26371c() == iM37984a) {
            return;
        }
        this.f26788a.m26369b(iM37984a);
        m26647f();
    }
}
