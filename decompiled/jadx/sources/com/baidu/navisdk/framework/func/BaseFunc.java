package com.baidu.navisdk.framework.func;

import android.app.Application;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.InterfaceC1020c0;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.util.common.C7263f0;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseFunc implements InterfaceC1043n, LifecycleOwner {

    /* JADX INFO: renamed from: a */
    private final C1051r f22311a = new C1051r(this);

    /* JADX INFO: renamed from: b */
    protected final Object f22312b = new Object();

    /* JADX INFO: renamed from: c */
    private final C7263f0 f22313c;

    /* JADX INFO: renamed from: d */
    protected volatile boolean f22314d;

    /* JADX INFO: renamed from: e */
    protected volatile boolean f22315e;

    /* JADX INFO: renamed from: f */
    protected volatile boolean f22316f;

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.func.BaseFunc$a */
    public static /* synthetic */ class C4670a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22317a;

        static {
            int[] iArr = new int[AbstractC1035j.a.values().length];
            f22317a = iArr;
            try {
                iArr[AbstractC1035j.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22317a[AbstractC1035j.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22317a[AbstractC1035j.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22317a[AbstractC1035j.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22317a[AbstractC1035j.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22317a[AbstractC1035j.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public BaseFunc(Application application, C7263f0 c7263f0) {
        this.f22313c = c7263f0;
    }

    /* JADX INFO: renamed from: a */
    public void mo21126a(String... strArr) {
        if (!EnumC7268i.COMMON.m38120d() || this.f22313c == null || strArr.length <= 0) {
            return;
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = mo21128j();
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        this.f22313c.m38079a(strArr2);
    }

    /* JADX INFO: renamed from: b */
    public void mo21127b(String... strArr) {
        if (!EnumC7268i.COMMON.m38120d() || this.f22313c == null || strArr.length <= 0) {
            return;
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = mo21128j();
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        this.f22313c.m38080b(strArr2);
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_CREATE)
    public void create() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(mo21128j(), mo21128j() + "::Lifecycle: create --> isCreate = " + this.f22314d);
        }
        if (this.f22314d) {
            return;
        }
        synchronized (this.f22312b) {
            try {
                if (!this.f22314d) {
                    if (enumC7268i.m38120d()) {
                        mo21127b("Lifecycle", "onCreate");
                    }
                    mo19426d();
                    m21125a(AbstractC1035j.a.ON_CREATE);
                    this.f22314d = true;
                    if (enumC7268i.m38120d()) {
                        mo21126a("Lifecycle", "onCreate");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo19426d();

    @InterfaceC1020c0(AbstractC1035j.a.ON_DESTROY)
    public void destroy() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(mo21128j(), mo21128j() + "::Lifecycle: destroy --> isStart = " + this.f22315e);
        }
        if (this.f22315e) {
            stop();
        }
        if (this.f22314d) {
            synchronized (this.f22312b) {
                try {
                    if (this.f22314d) {
                        if (enumC7268i.m38120d()) {
                            mo21127b("Lifecycle", "onDestroy");
                        }
                        m21125a(AbstractC1035j.a.ON_DESTROY);
                        mo19427e();
                        if (enumC7268i.m38120d()) {
                            mo21126a("Lifecycle", "onDestroy");
                        }
                        this.f22314d = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo19427e();

    /* JADX INFO: renamed from: f */
    public abstract void mo19494f();

    /* JADX INFO: renamed from: g */
    public abstract void mo19495g();

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.f22311a;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo19428h();

    /* JADX INFO: renamed from: i */
    public abstract void mo19429i();

    /* JADX INFO: renamed from: j */
    public abstract String mo21128j();

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        switch (C4670a.f22317a[aVar.ordinal()]) {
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

    @InterfaceC1020c0(AbstractC1035j.a.ON_PAUSE)
    public void pause() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(mo21128j(), mo21128j() + "::Lifecycle: pause --> isResume = " + this.f22316f);
        }
        if (this.f22316f) {
            synchronized (this.f22312b) {
                try {
                    if (this.f22316f) {
                        if (enumC7268i.m38120d()) {
                            mo21127b("Lifecycle", "onPause");
                        }
                        m21125a(AbstractC1035j.a.ON_PAUSE);
                        mo19494f();
                        this.f22316f = false;
                        if (enumC7268i.m38120d()) {
                            mo21126a("Lifecycle", "onPause");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_RESUME)
    public void resume() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(mo21128j(), mo21128j() + "::Lifecycle: resume --> isResume = " + this.f22316f);
        }
        if (!this.f22315e) {
            start();
        }
        if (this.f22316f) {
            return;
        }
        synchronized (this.f22312b) {
            try {
                if (!this.f22316f) {
                    if (enumC7268i.m38120d()) {
                        mo21127b("Lifecycle", "onResume");
                    }
                    mo19495g();
                    m21125a(AbstractC1035j.a.ON_RESUME);
                    this.f22316f = true;
                    if (enumC7268i.m38120d()) {
                        mo21126a("Lifecycle", "onResume");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_START)
    public void start() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(mo21128j(), mo21128j() + "::Lifecycle: start --> isStart = " + this.f22315e);
        }
        if (!this.f22314d) {
            create();
        }
        if (this.f22315e) {
            return;
        }
        synchronized (this.f22312b) {
            try {
                if (!this.f22315e) {
                    if (enumC7268i.m38120d()) {
                        mo21127b("Lifecycle", "onStart");
                    }
                    mo19428h();
                    m21125a(AbstractC1035j.a.ON_START);
                    this.f22315e = true;
                    if (enumC7268i.m38120d()) {
                        mo21126a("Lifecycle", "onStart");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_STOP)
    public void stop() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(mo21128j(), mo21128j() + "::Lifecycle: stop --> isStart = " + this.f22315e);
        }
        if (this.f22316f) {
            pause();
        }
        if (this.f22315e) {
            synchronized (this.f22312b) {
                try {
                    if (this.f22315e) {
                        if (enumC7268i.m38120d()) {
                            mo21127b("Lifecycle", "onStop");
                        }
                        m21125a(AbstractC1035j.a.ON_STOP);
                        mo19429i();
                        this.f22315e = false;
                        if (enumC7268i.m38120d()) {
                            mo21126a("Lifecycle", "onStop");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21125a(AbstractC1035j.a aVar) {
        this.f22311a.m5337i(aVar);
    }
}
