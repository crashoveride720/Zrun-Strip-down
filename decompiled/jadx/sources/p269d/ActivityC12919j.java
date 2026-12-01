package p269d;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.IntentSenderRequest;
import androidx.core.view.C0751a0;
import androidx.core.view.InterfaceC0761c0;
import androidx.core.view.InterfaceC0846x;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1021c1;
import androidx.lifecycle.C1024d1;
import androidx.lifecycle.C1044n0;
import androidx.lifecycle.C1050q0;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.FragmentC1032h0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p292e.C13223a;
import p292e.InterfaceC13224b;
import p317f.AbstractC13451b;
import p317f.AbstractC13453d;
import p317f.InterfaceC13450a;
import p317f.InterfaceC13454e;
import p340g.AbstractC13799a;
import p382i1.ActivityC14444j;
import p382i1.C14437c;
import p382i1.C14439e;
import p382i1.C14445k;
import p382i1.C14457w;
import p382i1.InterfaceC14453s;
import p382i1.InterfaceC14454t;
import p402j1.InterfaceC14716b;
import p402j1.InterfaceC14717c;
import p430k5.C15239d;
import p430k5.C15240e;
import p430k5.C15242g;
import p430k5.InterfaceC15241f;
import p448l2.AbstractC15623a;
import p448l2.C15624b;
import p596r5.C17995a;
import p614rp.C18248r0;
import p630t1.InterfaceC18587a;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: d.j */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC12919j extends ActivityC14444j implements LifecycleOwner, InterfaceC1018b1, InterfaceC1031h, InterfaceC15241f, InterfaceC12935z, InterfaceC13454e, InterfaceC14716b, InterfaceC14717c, InterfaceC14453s, InterfaceC14454t, InterfaceC0846x, InterfaceC12930u {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final c Companion = new c(null);
    private C1015a1 _viewModelStore;
    private final AbstractC13453d activityResultRegistry;
    private int contentLayoutId;
    private final C13223a contextAwareHelper;
    private final InterfaceC20227i defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final InterfaceC20227i fullyDrawnReporter$delegate;
    private final C0751a0 menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final InterfaceC20227i onBackPressedDispatcher$delegate;
    private final CopyOnWriteArrayList<InterfaceC18587a<Configuration>> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC18587a<C14445k>> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC18587a<Intent>> onNewIntentListeners;
    private final CopyOnWriteArrayList<InterfaceC18587a<C14457w>> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC18587a<Integer>> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final e reportFullyDrawnExecutor;
    private final C15240e savedStateRegistryController;

    /* JADX INFO: renamed from: d.j$a */
    public static final class a implements InterfaceC1043n {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1043n
        public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
            lifecycleOwner.getClass();
            aVar.getClass();
            ActivityC12919j.this.ensureViewModelStore();
            ActivityC12919j.this.getLifecycle().mo5296d(this);
        }
    }

    /* JADX INFO: renamed from: d.j$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f73165a = new b();

        /* JADX INFO: renamed from: a */
        public final OnBackInvokedDispatcher m69762a(Activity activity) {
            activity.getClass();
            OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            return onBackInvokedDispatcher;
        }
    }

    /* JADX INFO: renamed from: d.j$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public Object f73166a;

        /* JADX INFO: renamed from: b */
        public C1015a1 f73167b;

        /* JADX INFO: renamed from: a */
        public final Object m69763a() {
            return this.f73166a;
        }

        /* JADX INFO: renamed from: b */
        public final C1015a1 m69764b() {
            return this.f73167b;
        }

        /* JADX INFO: renamed from: c */
        public final void m69765c(Object obj) {
            this.f73166a = obj;
        }

        /* JADX INFO: renamed from: d */
        public final void m69766d(C1015a1 c1015a1) {
            this.f73167b = c1015a1;
        }
    }

    /* JADX INFO: renamed from: d.j$e */
    public interface e extends Executor {
        /* JADX INFO: renamed from: c0 */
        void mo69767c0(View view);

        /* JADX INFO: renamed from: l */
        void mo69768l();
    }

    /* JADX INFO: renamed from: d.j$f */
    public final class f implements e, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: a */
        public final long f73168a = SystemClock.uptimeMillis() + ((long) 10000);

        /* JADX INFO: renamed from: b */
        public Runnable f73169b;

        /* JADX INFO: renamed from: c */
        public boolean f73170c;

        public f() {
        }

        /* JADX INFO: renamed from: a */
        public static void m69769a(f fVar) {
            Runnable runnable = fVar.f73169b;
            if (runnable != null) {
                runnable.run();
                fVar.f73169b = null;
            }
        }

        @Override // p269d.ActivityC12919j.e
        /* JADX INFO: renamed from: c0 */
        public void mo69767c0(View view) {
            view.getClass();
            if (this.f73170c) {
                return;
            }
            this.f73170c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.getClass();
            this.f73169b = runnable;
            View decorView = ActivityC12919j.this.getWindow().getDecorView();
            decorView.getClass();
            if (!this.f73170c) {
                decorView.postOnAnimation(new Runnable() { // from class: d.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityC12919j.f.m69769a(this.f73177a);
                    }
                });
            } else if (C15526s.m79938b(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // p269d.ActivityC12919j.e
        /* JADX INFO: renamed from: l */
        public void mo69768l() {
            ActivityC12919j.this.getWindow().getDecorView().removeCallbacks(this);
            ActivityC12919j.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f73169b;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f73168a) {
                    this.f73170c = false;
                    ActivityC12919j.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f73169b = null;
            if (ActivityC12919j.this.getFullyDrawnReporter().m69785c()) {
                this.f73170c = false;
                ActivityC12919j.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityC12919j.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    /* JADX INFO: renamed from: d.j$g */
    public static final class g extends AbstractC13453d {
        public g() {
        }

        /* JADX INFO: renamed from: p */
        public static void m69770p(g gVar, int i10, IntentSender.SendIntentException sendIntentException) {
            gVar.m71994e(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
        }

        /* JADX INFO: renamed from: q */
        public static void m69771q(g gVar, int i10, AbstractC13799a.a aVar) {
            gVar.m71995f(i10, aVar.m73246a());
        }

        @Override // p317f.AbstractC13453d
        /* JADX INFO: renamed from: i */
        public <I, O> void mo69772i(final int i10, AbstractC13799a<I, O> abstractC13799a, I i11, C14439e c14439e) {
            Bundle bundleExtra;
            final int i12;
            abstractC13799a.getClass();
            ActivityC12919j activityC12919j = ActivityC12919j.this;
            final AbstractC13799a.a<O> aVarMo73245b = abstractC13799a.mo73245b(activityC12919j, i11);
            if (aVarMo73245b != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: d.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityC12919j.g.m69771q(this.f73178a, i10, aVarMo73245b);
                    }
                });
                return;
            }
            Intent intentMo4918a = abstractC13799a.mo4918a(activityC12919j, i11);
            if (intentMo4918a.getExtras() != null) {
                Bundle extras = intentMo4918a.getExtras();
                extras.getClass();
                if (extras.getClassLoader() == null) {
                    intentMo4918a.setExtrasClassLoader(activityC12919j.getClassLoader());
                }
            }
            if (intentMo4918a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleExtra = intentMo4918a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentMo4918a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleExtra = null;
            }
            Bundle bundle = bundleExtra;
            if (C15526s.m79938b("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentMo4918a.getAction())) {
                String[] stringArrayExtra = intentMo4918a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                C14437c.m75378q(activityC12919j, stringArrayExtra, i10);
                return;
            }
            if (!C15526s.m79938b("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentMo4918a.getAction())) {
                C14437c.m75382u(activityC12919j, intentMo4918a, i10, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentMo4918a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                intentSenderRequest.getClass();
                i12 = i10;
                try {
                    C14437c.m75383v(activityC12919j, intentSenderRequest.getIntentSender(), i12, intentSenderRequest.getFillInIntent(), intentSenderRequest.getFlagsMask(), intentSenderRequest.getFlagsValues(), 0, bundle);
                } catch (IntentSender.SendIntentException e10) {
                    e = e10;
                    final IntentSender.SendIntentException sendIntentException = e;
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: d.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            ActivityC12919j.g.m69770p(this.f73181a, i12, sendIntentException);
                        }
                    });
                }
            } catch (IntentSender.SendIntentException e11) {
                e = e11;
                i12 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: d.j$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<C1050q0> {
        public h() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C1050q0 invoke() {
            Application application = ActivityC12919j.this.getApplication();
            ActivityC12919j activityC12919j = ActivityC12919j.this;
            return new C1050q0(application, activityC12919j, activityC12919j.getIntent() != null ? ActivityC12919j.this.getIntent().getExtras() : null);
        }
    }

    /* JADX INFO: renamed from: d.j$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<C12929t> {

        /* JADX INFO: renamed from: d.j$i$a */
        public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ ActivityC12919j f73175f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ActivityC12919j activityC12919j) {
                super(0);
                this.f73175f = activityC12919j;
            }

            /* JADX INFO: renamed from: b */
            public final void m69775b() {
                this.f73175f.reportFullyDrawn();
            }

            @Override // no.InterfaceC16556a
            public /* bridge */ /* synthetic */ C20221e0 invoke() {
                m69775b();
                return C20221e0.f100007a;
            }
        }

        public i() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C12929t invoke() {
            return new C12929t(ActivityC12919j.this.reportFullyDrawnExecutor, new a(ActivityC12919j.this));
        }
    }

    /* JADX INFO: renamed from: d.j$j */
    public static final class j extends AbstractC15528u implements InterfaceC16556a<C12932w> {
        public j() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public static void m69776b(ActivityC12919j activityC12919j, C12932w c12932w) {
            activityC12919j.addObserverForBackInvoker(c12932w);
        }

        /* JADX INFO: renamed from: d */
        public static void m69777d(ActivityC12919j activityC12919j) {
            try {
                ActivityC12919j.super.onBackPressed();
            } catch (IllegalStateException e10) {
                if (!C15526s.m79938b(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e10;
                }
            } catch (NullPointerException e11) {
                if (!C15526s.m79938b(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e11;
                }
            }
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final C12932w invoke() {
            final ActivityC12919j activityC12919j = ActivityC12919j.this;
            final C12932w c12932w = new C12932w(new Runnable() { // from class: d.n
                @Override // java.lang.Runnable
                public final void run() {
                    ActivityC12919j.j.m69777d(activityC12919j);
                }
            });
            final ActivityC12919j activityC12919j2 = ActivityC12919j.this;
            if (Build.VERSION.SDK_INT >= 33) {
                if (!C15526s.m79938b(Looper.myLooper(), Looper.getMainLooper())) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: d.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            ActivityC12919j.j.m69776b(activityC12919j2, c12932w);
                        }
                    });
                    return c12932w;
                }
                activityC12919j2.addObserverForBackInvoker(c12932w);
            }
            return c12932w;
        }
    }

    public ActivityC12919j() {
        this.contextAwareHelper = new C13223a();
        this.menuHostHelper = new C0751a0(new Runnable() { // from class: d.d
            @Override // java.lang.Runnable
            public final void run() {
                ActivityC12919j.m69758p(this.f73157a);
            }
        });
        C15240e c15240eM78887a = C15240e.f82378d.m78887a(this);
        this.savedStateRegistryController = c15240eM78887a;
        this.reportFullyDrawnExecutor = createFullyDrawnExecutor();
        this.fullyDrawnReporter$delegate = C20228j.m95603a(new i());
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new g();
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() == null) {
            C18248r0.m88772a("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        getLifecycle().mo5293a(new InterfaceC1043n() { // from class: d.e
            @Override // androidx.lifecycle.InterfaceC1043n
            public final void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
                ActivityC12919j.m69759q(this.f73158a, lifecycleOwner, aVar);
            }
        });
        getLifecycle().mo5293a(new InterfaceC1043n() { // from class: d.f
            @Override // androidx.lifecycle.InterfaceC1043n
            public final void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
                ActivityC12919j.m69760r(this.f73159a, lifecycleOwner, aVar);
            }
        });
        getLifecycle().mo5293a(new a());
        c15240eM78887a.m78884c();
        C1044n0.m5321c(this);
        getSavedStateRegistry().m78880g(ACTIVITY_RESULT_TAG, new C15239d.c() { // from class: d.g
            @Override // p430k5.C15239d.c
            /* JADX INFO: renamed from: e */
            public final Bundle mo1958e() {
                return ActivityC12919j.m69761s(this.f73160a);
            }
        });
        addOnContextAvailableListener(new InterfaceC13224b() { // from class: d.h
            @Override // p292e.InterfaceC13224b
            /* JADX INFO: renamed from: a */
            public final void mo1959a(Context context) {
                ActivityC12919j.m69757o(this.f73161a, context);
            }
        });
        this.defaultViewModelProviderFactory$delegate = C20228j.m95603a(new h());
        this.onBackPressedDispatcher$delegate = C20228j.m95603a(new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addObserverForBackInvoker(final C12932w c12932w) {
        getLifecycle().mo5293a(new InterfaceC1043n() { // from class: d.i
            @Override // androidx.lifecycle.InterfaceC1043n
            public final void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
                ActivityC12919j.m69756n(c12932w, this, lifecycleOwner, aVar);
            }
        });
    }

    private final e createFullyDrawnExecutor() {
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensureViewModelStore() {
        if (this._viewModelStore == null) {
            d dVar = (d) getLastNonConfigurationInstance();
            if (dVar != null) {
                this._viewModelStore = dVar.m69764b();
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new C1015a1();
            }
        }
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    private static /* synthetic */ void getSavedStateRegistryController$annotations() {
    }

    /* JADX INFO: renamed from: n */
    public static void m69756n(C12932w c12932w, ActivityC12919j activityC12919j, LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        if (aVar == AbstractC1035j.a.ON_CREATE) {
            c12932w.m69807o(b.f73165a.m69762a(activityC12919j));
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m69757o(ActivityC12919j activityC12919j, Context context) {
        context.getClass();
        Bundle bundleM78875b = activityC12919j.getSavedStateRegistry().m78875b(ACTIVITY_RESULT_TAG);
        if (bundleM78875b != null) {
            activityC12919j.activityResultRegistry.m71998j(bundleM78875b);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m69758p(ActivityC12919j activityC12919j) {
        activityC12919j.invalidateMenu();
    }

    /* JADX INFO: renamed from: q */
    public static void m69759q(ActivityC12919j activityC12919j, LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        Window window;
        View viewPeekDecorView;
        lifecycleOwner.getClass();
        aVar.getClass();
        if (aVar != AbstractC1035j.a.ON_STOP || (window = activityC12919j.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    /* JADX INFO: renamed from: r */
    public static void m69760r(ActivityC12919j activityC12919j, LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        if (aVar == AbstractC1035j.a.ON_DESTROY) {
            activityC12919j.contextAwareHelper.m70982b();
            if (!activityC12919j.isChangingConfigurations()) {
                activityC12919j.getViewModelStore().m5248a();
            }
            activityC12919j.reportFullyDrawnExecutor.mo69768l();
        }
    }

    /* JADX INFO: renamed from: s */
    public static Bundle m69761s(ActivityC12919j activityC12919j) {
        Bundle bundle = new Bundle();
        activityC12919j.activityResultRegistry.m71999k(bundle);
        return bundle;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        e eVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        eVar.mo69767c0(decorView);
        super.addContentView(view, layoutParams);
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(InterfaceC0761c0 interfaceC0761c0, LifecycleOwner lifecycleOwner, AbstractC1035j.b bVar) {
        interfaceC0761c0.getClass();
        lifecycleOwner.getClass();
        bVar.getClass();
        this.menuHostHelper.m3820e(interfaceC0761c0, lifecycleOwner, bVar);
    }

    @Override // p402j1.InterfaceC14716b
    public final void addOnConfigurationChangedListener(InterfaceC18587a<Configuration> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onConfigurationChangedListeners.add(interfaceC18587a);
    }

    public final void addOnContextAvailableListener(InterfaceC13224b interfaceC13224b) {
        interfaceC13224b.getClass();
        this.contextAwareHelper.m70981a(interfaceC13224b);
    }

    @Override // p382i1.InterfaceC14453s
    public final void addOnMultiWindowModeChangedListener(InterfaceC18587a<C14445k> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onMultiWindowModeChangedListeners.add(interfaceC18587a);
    }

    public final void addOnNewIntentListener(InterfaceC18587a<Intent> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onNewIntentListeners.add(interfaceC18587a);
    }

    @Override // p382i1.InterfaceC14454t
    public final void addOnPictureInPictureModeChangedListener(InterfaceC18587a<C14457w> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onPictureInPictureModeChangedListeners.add(interfaceC18587a);
    }

    @Override // p402j1.InterfaceC14717c
    public final void addOnTrimMemoryListener(InterfaceC18587a<Integer> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onTrimMemoryListeners.add(interfaceC18587a);
    }

    public final void addOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.add(runnable);
    }

    @Override // p317f.InterfaceC13454e
    public final AbstractC13453d getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // androidx.lifecycle.InterfaceC1031h
    public AbstractC15623a getDefaultViewModelCreationExtras() {
        C15624b c15624b = new C15624b(null, 1, null);
        if (getApplication() != null) {
            AbstractC15623a.b<Application> bVar = C1068z0.a.f4621g;
            Application application = getApplication();
            application.getClass();
            c15624b.m80214c(bVar, application);
        }
        c15624b.m80214c(C1044n0.f4556a, this);
        c15624b.m80214c(C1044n0.f4557b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            c15624b.m80214c(C1044n0.f4558c, extras);
        }
        return c15624b;
    }

    @Override // androidx.lifecycle.InterfaceC1031h
    public C1068z0.c getDefaultViewModelProviderFactory() {
        return (C1068z0.c) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    public C12929t getFullyDrawnReporter() {
        return (C12929t) this.fullyDrawnReporter$delegate.getValue();
    }

    public Object getLastCustomNonConfigurationInstance() {
        d dVar = (d) getLastNonConfigurationInstance();
        if (dVar != null) {
            return dVar.m69763a();
        }
        return null;
    }

    @Override // p382i1.ActivityC14444j, androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return super.getLifecycle();
    }

    @Override // p269d.InterfaceC12935z
    public final C12932w getOnBackPressedDispatcher() {
        return (C12932w) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // p430k5.InterfaceC15241f
    public final C15239d getSavedStateRegistry() {
        return this.savedStateRegistryController.m78883b();
    }

    @Override // androidx.lifecycle.InterfaceC1018b1
    public C1015a1 getViewModelStore() {
        if (getApplication() == null) {
            C18248r0.m88772a("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        ensureViewModelStore();
        C1015a1 c1015a1 = this._viewModelStore;
        c1015a1.getClass();
        return c1015a1;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        C1021c1.m5260a(decorView, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        C1024d1.m5262a(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        C15242g.m78888a(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        C12911b0.m69755a(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        C12909a0.m69752a(decorView5, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (this.activityResultRegistry.m71994e(i10, i11, intent)) {
            return;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        getOnBackPressedDispatcher().m69804l();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator<InterfaceC18587a<Configuration>> it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.m78885d(bundle);
        this.contextAwareHelper.m70983c(this);
        super.onCreate(bundle);
        FragmentC1032h0.f4523b.m5286c(this);
        int i10 = this.contentLayoutId;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i10, Menu menu) {
        menu.getClass();
        if (i10 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i10, menu);
        this.menuHostHelper.m3821f(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 0) {
            return this.menuHostHelper.m3823h(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z10, configuration);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<InterfaceC18587a<C14445k>> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new C14445k(z10, configuration));
            }
        } catch (Throwable th2) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator<InterfaceC18587a<Intent>> it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        menu.getClass();
        this.menuHostHelper.m3822g(menu);
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z10, configuration);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<InterfaceC18587a<C14457w>> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new C14457w(z10, configuration));
            }
        } catch (Throwable th2) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th2;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i10, View view, Menu menu) {
        menu.getClass();
        if (i10 != 0) {
            return true;
        }
        super.onPreparePanel(i10, view, menu);
        this.menuHostHelper.m3824i(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.activityResultRegistry.m71994e(i10, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        d dVar;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        C1015a1 c1015a1M69764b = this._viewModelStore;
        if (c1015a1M69764b == null && (dVar = (d) getLastNonConfigurationInstance()) != null) {
            c1015a1M69764b = dVar.m69764b();
        }
        if (c1015a1M69764b == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        d dVar2 = new d();
        dVar2.m69765c(objOnRetainCustomNonConfigurationInstance);
        dVar2.m69766d(c1015a1M69764b);
        return dVar2;
    }

    @Override // p382i1.ActivityC14444j, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        if (getLifecycle() instanceof C1051r) {
            AbstractC1035j lifecycle = getLifecycle();
            lifecycle.getClass();
            ((C1051r) lifecycle).m5342n(AbstractC1035j.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.savedStateRegistryController.m78886e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator<InterfaceC18587a<Integer>> it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i10));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.m70984d();
    }

    public final <I, O> AbstractC13451b<I> registerForActivityResult(AbstractC13799a<I, O> abstractC13799a, AbstractC13453d abstractC13453d, InterfaceC13450a<O> interfaceC13450a) {
        abstractC13799a.getClass();
        abstractC13453d.getClass();
        interfaceC13450a.getClass();
        return abstractC13453d.m72000l("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, abstractC13799a, interfaceC13450a);
    }

    @Override // androidx.core.view.InterfaceC0846x
    public void removeMenuProvider(InterfaceC0761c0 interfaceC0761c0) {
        interfaceC0761c0.getClass();
        this.menuHostHelper.m3825j(interfaceC0761c0);
    }

    @Override // p402j1.InterfaceC14716b
    public final void removeOnConfigurationChangedListener(InterfaceC18587a<Configuration> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onConfigurationChangedListeners.remove(interfaceC18587a);
    }

    public final void removeOnContextAvailableListener(InterfaceC13224b interfaceC13224b) {
        interfaceC13224b.getClass();
        this.contextAwareHelper.m70985e(interfaceC13224b);
    }

    @Override // p382i1.InterfaceC14453s
    public final void removeOnMultiWindowModeChangedListener(InterfaceC18587a<C14445k> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onMultiWindowModeChangedListeners.remove(interfaceC18587a);
    }

    public final void removeOnNewIntentListener(InterfaceC18587a<Intent> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onNewIntentListeners.remove(interfaceC18587a);
    }

    @Override // p382i1.InterfaceC14454t
    public final void removeOnPictureInPictureModeChangedListener(InterfaceC18587a<C14457w> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onPictureInPictureModeChangedListeners.remove(interfaceC18587a);
    }

    @Override // p402j1.InterfaceC14717c
    public final void removeOnTrimMemoryListener(InterfaceC18587a<Integer> interfaceC18587a) {
        interfaceC18587a.getClass();
        this.onTrimMemoryListeners.remove(interfaceC18587a);
    }

    public final void removeOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.remove(runnable);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C17995a.m87754d()) {
                C17995a.m87751a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().m69784b();
        } finally {
            C17995a.m87752b();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i10) {
        initializeViewTreeOwners();
        e eVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        eVar.mo69767c0(decorView);
        super.setContentView(i10);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i10) {
        intent.getClass();
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13);
    }

    /* JADX INFO: renamed from: d.j$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        public c() {
        }
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i10, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public void addMenuProvider(InterfaceC0761c0 interfaceC0761c0, LifecycleOwner lifecycleOwner) {
        interfaceC0761c0.getClass();
        lifecycleOwner.getClass();
        this.menuHostHelper.m3819d(interfaceC0761c0, lifecycleOwner);
    }

    @Override // androidx.core.view.InterfaceC0846x
    public void addMenuProvider(InterfaceC0761c0 interfaceC0761c0) {
        interfaceC0761c0.getClass();
        this.menuHostHelper.m3818c(interfaceC0761c0);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        e eVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        eVar.mo69767c0(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        e eVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        eVar.mo69767c0(decorView);
        super.setContentView(view, layoutParams);
    }

    public final <I, O> AbstractC13451b<I> registerForActivityResult(AbstractC13799a<I, O> abstractC13799a, InterfaceC13450a<O> interfaceC13450a) {
        abstractC13799a.getClass();
        interfaceC13450a.getClass();
        return registerForActivityResult(abstractC13799a, this.activityResultRegistry, interfaceC13450a);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<InterfaceC18587a<C14445k>> it = this.onMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C14445k(z10));
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<InterfaceC18587a<C14457w>> it = this.onPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C14457w(z10));
        }
    }

    public ActivityC12919j(int i10) {
        this();
        this.contentLayoutId = i10;
    }
}
