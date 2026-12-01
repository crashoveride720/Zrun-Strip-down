package com.baidu.navisdk.context.life;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.InterfaceC1020c0;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.context.business.C4630a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class LifeContext extends C4630a implements LifecycleOwner, InterfaceC1043n {

    /* JADX INFO: renamed from: f */
    private final C1051r f22135f;

    /* JADX INFO: renamed from: g */
    protected volatile boolean f22136g;

    /* JADX INFO: renamed from: h */
    protected volatile boolean f22137h;

    /* JADX INFO: renamed from: i */
    protected volatile boolean f22138i;

    /* JADX INFO: renamed from: com.baidu.navisdk.context.life.LifeContext$a */
    public static /* synthetic */ class C4633a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22139a;

        static {
            int[] iArr = new int[AbstractC1035j.a.values().length];
            f22139a = iArr;
            try {
                iArr[AbstractC1035j.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22139a[AbstractC1035j.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22139a[AbstractC1035j.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22139a[AbstractC1035j.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22139a[AbstractC1035j.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22139a[AbstractC1035j.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20789a(AbstractC1035j.a aVar) {
        this.f22135f.m5337i(aVar);
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_CREATE)
    public void create() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(m20790k(), m20790k() + "::Lifecycle::create! isCreate = " + this.f22136g);
        }
        if (this.f22136g) {
            return;
        }
        if (enumC7268i.m38120d()) {
            mo19473b(m20790k(), "Lifecycle", "onCreate");
        }
        if (enumC7268i.m38114b()) {
            enumC7268i.m38125f(m20790k() + "::Lifecycle::onCreate");
        }
        m20791l();
        m20789a(AbstractC1035j.a.ON_CREATE);
        this.f22136g = true;
        if (enumC7268i.m38120d()) {
            mo19471a(m20790k(), "Lifecycle", "onCreate");
        }
    }

    @Override // com.baidu.navisdk.context.business.C4630a, com.baidu.navisdk.context.C4632d
    /* JADX INFO: renamed from: d */
    public void mo19461d() {
        super.mo19461d();
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_DESTROY)
    public void destroy() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(m20790k(), m20790k() + "::Lifecycle::destroy! isStart = " + this.f22137h + ", isCreate = " + this.f22136g);
        }
        if (this.f22137h) {
            stop();
        }
        if (this.f22136g) {
            if (LogUtil.LOGGABLE) {
                mo19473b(m20790k(), "Lifecycle", "onDestroy");
            }
            if (enumC7268i.m38114b()) {
                enumC7268i.m38125f(m20790k() + "::Lifecycle::onDestroy");
            }
            m20789a(AbstractC1035j.a.ON_DESTROY);
            m20792m();
            mo19461d();
            this.f22136g = false;
            if (LogUtil.LOGGABLE) {
                mo19471a(m20790k(), "Lifecycle", "onDestroy");
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.f22135f;
    }

    /* JADX INFO: renamed from: k */
    public String m20790k() {
        return "LifeContext";
    }

    /* JADX INFO: renamed from: l */
    public void m20791l() {
    }

    /* JADX INFO: renamed from: m */
    public void m20792m() {
    }

    /* JADX INFO: renamed from: n */
    public void m20793n() {
    }

    /* JADX INFO: renamed from: o */
    public void m20794o() {
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        switch (C4633a.f22139a[aVar.ordinal()]) {
            case 1:
                create();
                break;
            case 2:
                start();
                break;
            case 3:
                resume();
                break;
            case 4:
                pause();
                break;
            case 5:
                stop();
                break;
            case 6:
                destroy();
                break;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m20795p() {
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_PAUSE)
    public void pause() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(m20790k(), m20790k() + "::Lifecycle::pause! isResume = " + this.f22138i);
        }
        if (this.f22138i) {
            if (LogUtil.LOGGABLE) {
                mo19473b(m20790k(), "Lifecycle", "onPause");
            }
            if (enumC7268i.m38114b()) {
                enumC7268i.m38125f(m20790k() + "::Lifecycle::onPause");
            }
            m20789a(AbstractC1035j.a.ON_PAUSE);
            m20793n();
            this.f22138i = false;
            if (LogUtil.LOGGABLE) {
                mo19471a(m20790k(), "Lifecycle", "onPause");
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m20796q() {
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_RESUME)
    public void resume() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(m20790k(), m20790k() + "::Lifecycle::resume! isStart = " + this.f22137h + ", isResume = " + this.f22138i);
        }
        if (!this.f22137h) {
            start();
        }
        if (this.f22138i) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            mo19473b(m20790k(), "Lifecycle", "onResume");
        }
        if (enumC7268i.m38114b()) {
            enumC7268i.m38125f(m20790k() + "::Lifecycle::onResume");
        }
        m20794o();
        m20789a(AbstractC1035j.a.ON_RESUME);
        this.f22138i = true;
        if (LogUtil.LOGGABLE) {
            mo19471a(m20790k(), "Lifecycle", "onResume");
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_START)
    public void start() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(m20790k(), m20790k() + "::Lifecycle::start! isCreate = " + this.f22136g + ", isStart = " + this.f22137h);
        }
        if (!this.f22136g) {
            create();
        }
        if (this.f22137h) {
            return;
        }
        if (enumC7268i.m38120d()) {
            mo19473b(m20790k(), "Lifecycle", "onStart");
        }
        if (enumC7268i.m38114b()) {
            enumC7268i.m38125f(m20790k() + "::Lifecycle::onStart");
        }
        m20795p();
        m20789a(AbstractC1035j.a.ON_START);
        this.f22137h = true;
        if (enumC7268i.m38120d()) {
            mo19471a(m20790k(), "Lifecycle", "onStart");
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_STOP)
    public void stop() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(m20790k(), m20790k() + "::Lifecycle::stop! isResume = " + this.f22138i + ", isStart = " + this.f22137h);
        }
        if (this.f22138i) {
            pause();
        }
        if (this.f22137h) {
            if (LogUtil.LOGGABLE) {
                mo19473b(m20790k(), "Lifecycle", "onStop");
            }
            if (enumC7268i.m38114b()) {
                enumC7268i.m38125f(m20790k() + "::Lifecycle::onStop");
            }
            m20789a(AbstractC1035j.a.ON_STOP);
            m20796q();
            this.f22137h = false;
            if (LogUtil.LOGGABLE) {
                mo19471a(m20790k(), "Lifecycle", "onStop");
            }
        }
    }
}
