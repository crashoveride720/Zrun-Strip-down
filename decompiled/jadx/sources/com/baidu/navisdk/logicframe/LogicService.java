package com.baidu.navisdk.logicframe;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1020c0;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.logicframe.C4861b;
import com.baidu.navisdk.util.common.EnumC7268i;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LogicService<C extends C4861b> extends Func<C> {

    /* JADX INFO: renamed from: j */
    private C4860a<C> f22895j;

    /* JADX INFO: renamed from: k */
    private volatile boolean f22896k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogicService(C c10) {
        super(c10);
        c10.getClass();
        this.f22895j = new C4860a<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m21976a(C4860a<C> c4860a) {
        c4860a.getClass();
        this.f22895j = c4860a;
    }

    /* JADX INFO: renamed from: b */
    public final void m21977b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: earlyStopFunc --> isEarlyStop = " + this.f22896k);
        }
        if (this.f22896k) {
            return;
        }
        Object obj = this.f22312b;
        obj.getClass();
        synchronized (obj) {
            try {
                if (!this.f22896k) {
                    if (enumC7268i.m38120d()) {
                        mo21127b("onEarlyStop");
                    }
                    m21979c(z10);
                    this.f22896k = true;
                    if (enumC7268i.m38120d()) {
                        mo21126a("onEarlyStop");
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final <T extends LogicFunc<C>> T m21978c(String str) {
        str.getClass();
        return (T) this.f22895j.m21984a(str);
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.framework.func.BaseFunc
    @InterfaceC1020c0(AbstractC1035j.a.ON_CREATE)
    public final void create() {
        super.create();
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.framework.func.BaseFunc
    @InterfaceC1020c0(AbstractC1035j.a.ON_DESTROY)
    public final void destroy() {
        super.destroy();
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
    }

    /* JADX INFO: renamed from: n */
    public void mo19708n() {
    }

    /* JADX INFO: renamed from: o */
    public void mo19709o() {
    }

    /* JADX INFO: renamed from: p */
    public void m21980p() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    @InterfaceC1020c0(AbstractC1035j.a.ON_PAUSE)
    public final void pause() {
        super.pause();
    }

    /* JADX INFO: renamed from: q */
    public final void m21981q() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: postReallyStartFunc --> isStart = " + this.f22315e);
        }
        if (this.f22315e) {
            Object obj = this.f22312b;
            obj.getClass();
            synchronized (obj) {
                try {
                    if (this.f22315e) {
                        if (enumC7268i.m38120d()) {
                            mo21127b("onPostReallyStart");
                        }
                        mo19708n();
                        if (enumC7268i.m38120d()) {
                            mo21126a("onPostReallyStart");
                        }
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m21982r() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: preReallyStartFunc --> isStart = " + this.f22315e);
        }
        if (this.f22315e) {
            Object obj = this.f22312b;
            obj.getClass();
            synchronized (obj) {
                try {
                    if (this.f22315e) {
                        if (enumC7268i.m38120d()) {
                            mo21127b("onPreReallyStart");
                        }
                        mo19709o();
                        if (enumC7268i.m38120d()) {
                            mo21126a("onPreReallyStart");
                        }
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    @InterfaceC1020c0(AbstractC1035j.a.ON_RESUME)
    public final void resume() {
        super.resume();
    }

    /* JADX INFO: renamed from: s */
    public final void m21983s() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: reallyStartFunc --> isStart = " + this.f22315e);
        }
        if (this.f22315e) {
            Object obj = this.f22312b;
            obj.getClass();
            synchronized (obj) {
                try {
                    if (this.f22315e) {
                        if (enumC7268i.m38120d()) {
                            mo21127b("onReallyStart");
                        }
                        m21980p();
                        if (enumC7268i.m38120d()) {
                            mo21126a("onReallyStart");
                        }
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    @InterfaceC1020c0(AbstractC1035j.a.ON_START)
    public final void start() {
        super.start();
        this.f22896k = false;
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    @InterfaceC1020c0(AbstractC1035j.a.ON_STOP)
    public final void stop() {
        if (!this.f22896k) {
            m21977b(false);
        }
        super.stop();
    }

    /* JADX INFO: renamed from: c */
    public void m21979c(boolean z10) {
    }
}
