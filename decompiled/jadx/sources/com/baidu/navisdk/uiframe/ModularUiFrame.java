package com.baidu.navisdk.uiframe;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.InterfaceC1020c0;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.apicenter.InterfaceC4325c;
import com.baidu.navisdk.uiframe.framework.C7246a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import p743y0.C20363a;

/* JADX INFO: loaded from: classes3.dex */
public class ModularUiFrame<C extends C7246a> implements LifecycleOwner, InterfaceC1043n, InterfaceC4325c {

    /* JADX INFO: renamed from: a */
    protected final String f34618a;

    /* JADX INFO: renamed from: b */
    protected final String f34619b;

    /* JADX INFO: renamed from: c */
    protected volatile boolean f34620c;

    /* JADX INFO: renamed from: d */
    protected volatile boolean f34621d;

    /* JADX INFO: renamed from: e */
    protected volatile boolean f34622e;

    /* JADX INFO: renamed from: f */
    protected final C f34623f;

    /* JADX INFO: renamed from: g */
    private final UiModuleGroup<C> f34624g;

    /* JADX INFO: renamed from: h */
    private final C7245a<C> f34625h;

    /* JADX INFO: renamed from: i */
    protected volatile int f34626i = 1;

    /* JADX INFO: renamed from: j */
    private final C1051r f34627j = new C1051r(this);

    /* JADX INFO: renamed from: k */
    protected final C20363a<String, C7245a> f34628k;

    /* JADX INFO: renamed from: l */
    protected final C20363a<String, UiModule> f34629l;

    /* JADX INFO: renamed from: m */
    protected final C20363a<Class<? extends UiModule>, UiModule> f34630m;

    /* JADX INFO: renamed from: n */
    protected final HashSet<String> f34631n;

    /* JADX INFO: renamed from: com.baidu.navisdk.uiframe.ModularUiFrame$a */
    public class C7242a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UiModule f34632a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C7245a f34633b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f34634c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f34635d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String[] f34636e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ boolean f34637f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ Configuration f34638g;

        /* JADX INFO: renamed from: com.baidu.navisdk.uiframe.ModularUiFrame$a$a */
        public class a extends AbstractRunnableC7425b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ View f34640a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ViewGroup f34641b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, View view, ViewGroup viewGroup) {
                super(str);
                this.f34640a = view;
                this.f34641b = viewGroup;
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                AbstractC1035j.b bVarMo5294b = C7242a.this.f34632a.getLifecycle().mo5294b();
                AbstractC1035j.b bVar = AbstractC1035j.b.DESTROYED;
                C7242a c7242a = C7242a.this;
                if (bVarMo5294b == bVar) {
                    c7242a.f34633b.m37924a(c7242a.f34634c, 0);
                    return;
                }
                int i10 = c7242a.f34634c;
                int i11 = ModularUiFrame.this.f34626i;
                C7242a c7242a2 = C7242a.this;
                if (i10 != i11) {
                    c7242a2.f34633b.m37924a(c7242a2.f34634c, 0);
                } else {
                    ModularUiFrame.this.m37898a(c7242a2.f34636e, c7242a2.f34634c, c7242a2.f34633b, c7242a2.f34637f, c7242a2.f34638g, this.f34640a, this.f34641b);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7242a(String str, UiModule uiModule, C7245a c7245a, int i10, boolean z10, String[] strArr, boolean z11, Configuration configuration) {
            super(str);
            this.f34632a = uiModule;
            this.f34633b = c7245a;
            this.f34634c = i10;
            this.f34635d = z10;
            this.f34636e = strArr;
            this.f34637f = z11;
            this.f34638g = configuration;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            ViewGroup viewGroupMo27503a;
            if (this.f34632a.getLifecycle().mo5294b() == AbstractC1035j.b.DESTROYED) {
                this.f34633b.m37924a(this.f34634c, 0);
                return;
            }
            if (this.f34634c != ModularUiFrame.this.f34626i) {
                this.f34633b.m37924a(this.f34634c, 0);
                return;
            }
            boolean z10 = Looper.myLooper() == Looper.getMainLooper();
            if (!this.f34635d && !z10) {
                this.f34633b.m37924a(this.f34634c, 0);
                return;
            }
            C7245a<C> c7245a = this.f34633b.f34659g;
            View viewMo27505b = null;
            UiModule<C> uiModule = c7245a == null ? null : c7245a.f34653a;
            View view = uiModule == null ? null : uiModule.f34646k;
            try {
                viewGroupMo27503a = this.f34632a.mo27503a(this.f34634c, view);
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38108a("BNWorkerCenter::" + this.f34632a.mo19430m() + " create containerView exception!", e10);
                }
                viewGroupMo27503a = null;
            }
            if (uiModule != null && viewGroupMo27503a == null && uiModule.f34646k != null) {
                int iMo29051c = this.f34632a.mo29051c(this.f34634c);
                if (iMo29051c < 0) {
                    iMo29051c = this.f34632a.mo27551o();
                }
                try {
                    viewGroupMo27503a = (ViewGroup) uiModule.f34646k.findViewById(iMo29051c);
                } catch (Exception e11) {
                    EnumC7268i enumC7268i2 = EnumC7268i.COMMON;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38108a("BNWorkerCenter::" + this.f34632a.mo19430m() + " findViewById exception!", e11);
                    }
                }
            }
            if (viewGroupMo27503a != null) {
                view = viewGroupMo27503a;
            }
            try {
                viewMo27505b = this.f34632a.mo27505b(this.f34634c, view);
            } catch (Exception e12) {
                EnumC7268i enumC7268i3 = EnumC7268i.COMMON;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38108a("BNWorkerCenter::" + this.f34632a.mo19430m() + " create contentView exception!", e12);
                }
            }
            if (viewGroupMo27503a == null && viewMo27505b != null) {
                ViewParent parent = viewMo27505b.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroupMo27503a = (ViewGroup) parent;
                }
            }
            this.f34632a.m37916b(viewMo27505b, viewGroupMo27503a);
            AbstractRunnableC7425b abstractRunnableC7425b = this.f34633b.f34657e;
            if (abstractRunnableC7425b != null) {
                C7424a.m39130a(abstractRunnableC7425b);
            }
            this.f34633b.f34657e = new a(this.f34632a.mo19430m() + "::continueLoad1", viewMo27505b, viewGroupMo27503a);
            C7245a c7245a2 = this.f34633b;
            if (z10) {
                c7245a2.f34657e.run();
            } else {
                C7424a.m39137c(c7245a2.f34657e);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.uiframe.ModularUiFrame$b */
    public class C7243b extends AbstractRunnableC7425b {
        public C7243b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            Activity activityMo20781e = ModularUiFrame.this.f34623f.mo20781e();
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "checkConfigurationChangeWhenResume --> activity = " + activityMo20781e);
            }
            if (activityMo20781e != null) {
                Resources resources = activityMo20781e.getResources();
                Configuration configuration = resources != null ? resources.getConfiguration() : null;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractCallableC7422g.TAG, "checkConfigurationChangeWhenResume --> resources = " + resources + ", configuration = " + configuration);
                }
                if (configuration != null) {
                    Configuration configurationMo26132a = ModularUiFrame.this.mo26132a(configuration);
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(AbstractCallableC7422g.TAG, "checkConfigurationChangeWhenResume --> oldOrientation = " + ModularUiFrame.this.f34626i + ", newOrientation = " + configurationMo26132a.orientation);
                    }
                    if (ModularUiFrame.this.f34626i != configurationMo26132a.orientation) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e(AbstractCallableC7422g.TAG, "config changed when frame resume!!!");
                        }
                        ModularUiFrame.this.m37912b(configurationMo26132a);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.uiframe.ModularUiFrame$c */
    public static /* synthetic */ class C7244c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f34644a;

        static {
            int[] iArr = new int[AbstractC1035j.a.values().length];
            f34644a = iArr;
            try {
                iArr[AbstractC1035j.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34644a[AbstractC1035j.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34644a[AbstractC1035j.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34644a[AbstractC1035j.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34644a[AbstractC1035j.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34644a[AbstractC1035j.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ModularUiFrame(String str, C c10, View view) {
        C20363a<String, C7245a> c20363a = new C20363a<>();
        this.f34628k = c20363a;
        this.f34629l = new C20363a<>();
        this.f34630m = new C20363a<>();
        this.f34631n = new HashSet<>();
        this.f34619b = str;
        this.f34623f = c10;
        this.f34618a = c10.m20784h() + "::" + str;
        m37893a(c10);
        UiModuleGroup<C> uiModuleGroupMo28888a = mo28888a(view);
        this.f34624g = uiModuleGroupMo28888a;
        C7245a<C> c7245a = new C7245a<>();
        this.f34625h = c7245a;
        c7245a.f34653a = uiModuleGroupMo28888a;
        c7245a.f34654b = uiModuleGroupMo28888a.mo27919n();
        c20363a.put(uiModuleGroupMo28888a.mo19430m(), c7245a);
        c10.m20779a(str, this);
        getLifecycle().mo5293a(uiModuleGroupMo28888a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m37898a(String[] strArr, int i10, C7245a<C> c7245a, boolean z10, Configuration configuration, View view, ViewGroup viewGroup) {
        View view2;
        if (c7245a.m37923a(i10) == 1) {
            if (view != null) {
                c7245a.f34653a.f34646k = view;
            }
            if (viewGroup != null) {
                c7245a.f34653a.f34645j = viewGroup;
            }
            UiModule<C> uiModule = c7245a.f34653a;
            uiModule.f34650o = i10;
            if (viewGroup != null && view != null) {
                if (viewGroup == uiModule.f34647l && view != (view2 = uiModule.f34648m)) {
                    viewGroup.removeView(view2);
                }
                ViewGroup.LayoutParams layoutParamsMo30438d = c7245a.f34653a.mo30438d(i10);
                ViewParent parent = view.getParent();
                if (parent == null) {
                    if (layoutParamsMo30438d == null) {
                        viewGroup.addView(view);
                    } else {
                        viewGroup.addView(view, layoutParamsMo30438d);
                    }
                }
                if (parent != viewGroup && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(view);
                    if (layoutParamsMo30438d == null) {
                        viewGroup.addView(view);
                    } else {
                        viewGroup.addView(view, layoutParamsMo30438d);
                    }
                }
            }
            C7245a<C> c7245a2 = c7245a.f34659g;
            c7245a.m37924a(i10, 2);
            if (!c7245a.f34655c) {
                UiModule<C> uiModule2 = c7245a2 == null ? null : c7245a2.f34653a;
                if (uiModule2 != null) {
                    uiModule2.getLifecycle().mo5293a(c7245a.f34653a);
                } else {
                    getLifecycle().mo5293a(c7245a.f34653a);
                }
                c7245a.f34653a.mo37919u();
            }
            c7245a.f34655c = true;
            if (z10) {
                c7245a.f34653a.mo27504a(configuration);
            }
            m37897a(strArr, i10, c7245a, z10, configuration);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m37901b(String[] strArr, int i10, C7245a<C> c7245a, boolean z10, Configuration configuration) {
        if (c7245a == null || c7245a.f34653a == null) {
            return;
        }
        int iM37923a = c7245a.m37923a(i10);
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "loadModuleInner1 " + c7245a.f34653a.mo19430m() + SystemInfoUtil.COLON + iM37923a);
        }
        if (iM37923a == 0) {
            m37902c(strArr, i10, c7245a, z10, configuration);
        } else {
            if (iM37923a != 2) {
                return;
            }
            if (z10) {
                c7245a.f34653a.mo27504a(configuration);
            }
            m37897a(strArr, i10, c7245a, z10, configuration);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m37902c(String[] strArr, int i10, C7245a<C> c7245a, boolean z10, Configuration configuration) {
        String[] strArrMo27970s = c7245a.f34653a.mo27970s();
        boolean z11 = true;
        boolean zM37900a = (strArrMo27970s == null || strArrMo27970s.length == 0) ? true : m37900a(strArrMo27970s, this.f34631n);
        String[] strArrMo28889v = c7245a.f34653a.mo28889v();
        boolean z12 = false;
        if (strArrMo28889v == null) {
            z11 = zM37900a;
        } else if (!m37900a(strArrMo28889v, this.f34631n)) {
            z12 = true;
            z11 = zM37900a;
        }
        boolean zM37909a = m37909a(c7245a, z12, z10);
        if (z11) {
            m37899a(strArr, zM37909a, i10, c7245a, z10, configuration);
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_CREATE)
    public final void create() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f34618a, this.f34618a + "::Lifecycle: create --> isCreate = " + this.f34620c);
        }
        if (this.f34620c) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            this.f34623f.mo19473b(this.f34618a, "onCreate");
        }
        mo26143h();
        m37895a(AbstractC1035j.a.ON_CREATE);
        this.f34620c = true;
        if (LogUtil.LOGGABLE) {
            this.f34623f.mo19471a(this.f34618a, "onCreate");
        }
    }

    /* JADX INFO: renamed from: d */
    public C mo26138d() {
        return this.f34623f;
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_DESTROY)
    public final void destroy() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f34618a, this.f34618a + "::Lifecycle: destroy --> isStart = " + this.f34621d);
        }
        if (this.f34621d) {
            stop();
        }
        if (this.f34620c) {
            if (LogUtil.LOGGABLE) {
                this.f34623f.mo19473b(this.f34618a, "onDestroy");
            }
            m37895a(AbstractC1035j.a.ON_DESTROY);
            mo26144i();
            if (LogUtil.LOGGABLE) {
                this.f34623f.mo19471a(this.f34618a, "onDestroy");
            }
            this.f34620c = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public <T extends UiModuleGroup<C>> T m37914e() {
        return this.f34624g;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo26142f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo28853g() {
        return this.f34624g.mo30203t();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.f34627j;
    }

    /* JADX INFO: renamed from: h */
    public void mo26143h() {
    }

    /* JADX INFO: renamed from: i */
    public void mo26144i() {
        this.f34623f.m20780c(this.f34619b);
        m37894a(1);
        this.f34629l.clear();
        this.f34630m.clear();
    }

    /* JADX INFO: renamed from: j */
    public void mo28905j() {
    }

    /* JADX INFO: renamed from: k */
    public void mo28906k() {
    }

    /* JADX INFO: renamed from: l */
    public void mo28907l() {
    }

    /* JADX INFO: renamed from: m */
    public void mo28908m() {
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        switch (C7244c.f34644a[aVar.ordinal()]) {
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
    public final void pause() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f34618a, this.f34618a + "::Lifecycle: pause --> isResume = " + this.f34622e);
        }
        if (this.f34622e) {
            if (LogUtil.LOGGABLE) {
                this.f34623f.mo19473b(this.f34618a, "onPause");
            }
            m37895a(AbstractC1035j.a.ON_PAUSE);
            mo28905j();
            this.f34622e = false;
            if (LogUtil.LOGGABLE) {
                this.f34623f.mo19471a(this.f34618a, "onPause");
            }
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_RESUME)
    public final void resume() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f34618a, this.f34618a + "::Lifecycle: resume --> isResume = " + this.f34622e);
        }
        if (!this.f34621d) {
            start();
        }
        if (this.f34622e) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            this.f34623f.mo19473b(this.f34618a, "onResume");
        }
        mo28906k();
        m37895a(AbstractC1035j.a.ON_RESUME);
        this.f34622e = true;
        boolean zMo26142f = mo26142f();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f34618a, "checkConfigurationChangeWhenResume --> needCheckConfigurationChangeWhenResume = " + zMo26142f);
        }
        if (zMo26142f) {
            m37911b();
        }
        if (LogUtil.LOGGABLE) {
            this.f34623f.mo19471a(this.f34618a, "onResume");
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_START)
    public final void start() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f34618a, this.f34618a + "::Lifecycle: start --> isStart = " + this.f34621d);
        }
        if (!this.f34620c) {
            create();
        }
        if (this.f34621d) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            this.f34623f.mo19473b(this.f34618a, "onStart");
        }
        mo28907l();
        m37895a(AbstractC1035j.a.ON_START);
        this.f34621d = true;
        if (LogUtil.LOGGABLE) {
            this.f34623f.mo19471a(this.f34618a, "onStart");
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_STOP)
    public final void stop() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f34618a, this.f34618a + "::Lifecycle: stop --> isStart = " + this.f34621d);
        }
        if (this.f34622e) {
            pause();
        }
        if (this.f34621d) {
            if (LogUtil.LOGGABLE) {
                this.f34623f.mo19473b(this.f34618a, "onStop");
            }
            m37895a(AbstractC1035j.a.ON_STOP);
            mo28908m();
            this.f34621d = false;
            if (LogUtil.LOGGABLE) {
                this.f34623f.mo19471a(this.f34618a, "onStop");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37913c() {
        this.f34626i = 0;
    }

    /* JADX INFO: renamed from: b */
    public void m37911b() {
        C7424a.m39137c(new C7243b(this.f34618a + "::checkConfigurationChangeWhenResume"));
    }

    /* JADX INFO: renamed from: b */
    public void m37912b(Configuration configuration) {
        if (configuration != null) {
            int i10 = configuration.orientation;
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f34618a, "onConfigurationChanged --> newConfig = " + configuration);
            }
            m37904a(i10, true, configuration, new String[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public <M extends UiModule<C>> M m37910b(String str) {
        return (M) this.f34629l.get(str);
    }

    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    private Configuration m37893a(C c10) {
        Resources resources = c10.mo20781e().getResources();
        Configuration configuration = resources != null ? resources.getConfiguration() : null;
        if (configuration != null) {
            this.f34626i = configuration.orientation;
        }
        return configuration;
    }

    /* JADX INFO: renamed from: a */
    public UiModuleGroup<C> mo28888a(View view) {
        return (UiModuleGroup<C>) new UiModuleGroup<C>(this, this.f34623f, view) { // from class: com.baidu.navisdk.uiframe.ModularUiFrame.1
            @Override // com.baidu.navisdk.framework.func.Func
            /* JADX INFO: renamed from: m */
            public String mo19430m() {
                return "ModularUi";
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m37906a(UiModule uiModule) {
        this.f34624g.m37920a(uiModule);
        C7245a<C> c7245a = new C7245a<>();
        c7245a.f34653a = uiModule;
        c7245a.f34654b = uiModule.mo27919n();
        C7245a<C> c7245a2 = this.f34625h;
        c7245a.f34659g = c7245a2;
        c7245a2.f34660h.put(uiModule.mo19430m(), c7245a);
        this.f34628k.put(uiModule.mo19430m(), c7245a);
        this.f34629l.put(uiModule.mo19430m(), uiModule);
        this.f34630m.put((Class<? extends UiModule>) uiModule.getClass(), uiModule);
    }

    /* JADX INFO: renamed from: a */
    public final void m37907a(UiModule uiModule, UiModule uiModule2) {
        if (uiModule2 instanceof UiModuleGroup) {
            ((UiModuleGroup) uiModule2).m37920a(uiModule);
            C7245a<C> c7245a = this.f34628k.get(uiModule2.mo19430m());
            if (c7245a == null) {
                c7245a = new C7245a<>();
                c7245a.f34653a = uiModule2;
                c7245a.f34654b = uiModule2.mo27919n();
                this.f34628k.put(uiModule2.mo19430m(), c7245a);
            }
            C7245a<C> c7245a2 = new C7245a<>();
            c7245a2.f34653a = uiModule;
            c7245a2.f34654b = uiModule.mo27919n();
            c7245a2.f34659g = c7245a;
            c7245a.f34660h.put(uiModule.mo19430m(), c7245a2);
            this.f34628k.put(uiModule.mo19430m(), c7245a2);
            this.f34629l.put(uiModule.mo19430m(), uiModule);
            this.f34630m.put((Class<? extends UiModule>) uiModule.getClass(), uiModule);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m37908a(String... strArr) {
        m37904a(this.f34626i, false, null, strArr);
    }

    /* JADX INFO: renamed from: a */
    public final void m37905a(int i10, String... strArr) {
        m37904a(i10, false, null, strArr);
    }

    /* JADX INFO: renamed from: a */
    public final void m37904a(int i10, boolean z10, Configuration configuration, String... strArr) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "loadModule: " + this.f34626i + "->" + i10);
        }
        if (this.f34626i != i10) {
            m37894a(i10);
            this.f34626i = i10;
        }
        if (strArr != null && strArr.length > 0) {
            this.f34631n.addAll(Arrays.asList(strArr));
        }
        m37901b(strArr, i10, this.f34625h, z10, configuration);
    }

    /* JADX INFO: renamed from: a */
    private void m37899a(String[] strArr, boolean z10, int i10, C7245a<C> c7245a, boolean z11, Configuration configuration) {
        UiModule<C> uiModule = c7245a.f34653a;
        if (uiModule == null) {
            return;
        }
        c7245a.m37924a(i10, 1);
        AbstractRunnableC7425b abstractRunnableC7425b = c7245a.f34656d;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
        }
        C7242a c7242a = new C7242a(uiModule.mo19430m() + "::preload", uiModule, c7245a, i10, z10, strArr, z11, configuration);
        c7245a.f34656d = c7242a;
        if (z10) {
            C7424a.m39136b(c7242a, 10002);
        } else {
            c7242a.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public Configuration mo26132a(Configuration configuration) {
        return configuration;
    }

    /* JADX INFO: renamed from: a */
    private void m37897a(String[] strArr, int i10, C7245a<C> c7245a, boolean z10, Configuration configuration) {
        if (c7245a == null || c7245a.f34660h.isEmpty()) {
            return;
        }
        Iterator<C7245a<C>> it = c7245a.f34660h.values().iterator();
        while (it.hasNext()) {
            m37901b(strArr, i10, it.next(), z10, configuration);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37894a(int i10) {
        if (this.f34625h == null) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this.f34625h);
        while (!linkedList.isEmpty()) {
            int size = linkedList.size();
            for (int i11 = 0; i11 < size; i11++) {
                C7245a c7245a = (C7245a) linkedList.poll();
                if (c7245a != null) {
                    c7245a.m37925b(i10);
                    UiModule<C> uiModule = c7245a.f34653a;
                    uiModule.f34647l = uiModule.f34645j;
                    uiModule.f34648m = uiModule.f34646k;
                    Iterator<C7245a<C>> it = c7245a.f34660h.values().iterator();
                    while (it.hasNext()) {
                        linkedList.offer(it.next());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37903a(int i10, int i11, Intent intent) {
        this.f34624g.mo30873a(i10, i11, intent);
    }

    /* JADX INFO: renamed from: a */
    public void mo26134a(Configuration configuration, View view) {
        int i10 = configuration.orientation;
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "onConfigurationChanged --> newConfig = " + configuration + ", lastRootView = " + this.f34624g.f34646k + ", newRootView = " + view);
        }
        this.f34624g.f34646k = view;
        m37904a(i10, true, configuration, new String[0]);
    }

    /* JADX INFO: renamed from: a */
    public boolean m37909a(C7245a<C> c7245a, boolean z10, boolean z11) {
        return c7245a.f34654b && z10;
    }

    /* JADX INFO: renamed from: a */
    private boolean m37900a(String[] strArr, HashSet<String> hashSet) {
        if (strArr != null && strArr.length > 0 && hashSet != null && hashSet.size() != 0) {
            for (String str : strArr) {
                if (hashSet.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m37895a(AbstractC1035j.a aVar) {
        this.f34627j.m5337i(aVar);
    }
}
