package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;
import p781zd.C21210v0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.rw */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnAttachStateChangeListenerC9430rw implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: p */
    public static final long f55840p = ((Long) C19327a0.m93451c().m58502d(b40.f43903g2)).longValue();

    /* JADX INFO: renamed from: a */
    public final Context f55841a;

    /* JADX INFO: renamed from: b */
    public Application f55842b;

    /* JADX INFO: renamed from: c */
    public final WindowManager f55843c;

    /* JADX INFO: renamed from: d */
    public final PowerManager f55844d;

    /* JADX INFO: renamed from: e */
    public final KeyguardManager f55845e;

    /* JADX INFO: renamed from: f */
    public BroadcastReceiver f55846f;

    /* JADX INFO: renamed from: g */
    public WeakReference f55847g;

    /* JADX INFO: renamed from: h */
    public final WeakReference f55848h;

    /* JADX INFO: renamed from: i */
    public C8946ex f55849i;

    /* JADX INFO: renamed from: j */
    public final C21210v0 f55850j = new C21210v0(f55840p);

    /* JADX INFO: renamed from: k */
    public boolean f55851k = false;

    /* JADX INFO: renamed from: l */
    public int f55852l = -1;

    /* JADX INFO: renamed from: m */
    public final HashSet f55853m = new HashSet();

    /* JADX INFO: renamed from: n */
    public final DisplayMetrics f55854n;

    /* JADX INFO: renamed from: o */
    public final Rect f55855o;

    public ViewOnAttachStateChangeListenerC9430rw(Context context, View view) {
        Context applicationContext = context.getApplicationContext();
        this.f55841a = applicationContext;
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        this.f55843c = windowManager;
        this.f55844d = (PowerManager) applicationContext.getSystemService("power");
        this.f55845e = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.f55842b = (Application) applicationContext;
            this.f55849i = new C8946ex((Application) applicationContext, this);
        }
        this.f55854n = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.f55855o = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference weakReference = this.f55848h;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            m55325m(view2);
        }
        this.f55848h = new WeakReference(view);
        if (view != null) {
            if (view.isAttachedToWindow()) {
                m55324l(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m55313a(InterfaceC9356pw interfaceC9356pw) {
        this.f55853m.add(interfaceC9356pw);
        m55322j(3);
    }

    /* JADX INFO: renamed from: b */
    public final void m55314b(InterfaceC9356pw interfaceC9356pw) {
        this.f55853m.remove(interfaceC9356pw);
    }

    /* JADX INFO: renamed from: c */
    public final Rect m55315c(Rect rect) {
        return new Rect(m55323k(rect.left), m55323k(rect.top), m55323k(rect.right), m55323k(rect.bottom));
    }

    /* JADX INFO: renamed from: d */
    public final void m55316d(long j10) {
        this.f55850j.m99008b(j10);
    }

    /* JADX INFO: renamed from: e */
    public final void m55317e() {
        this.f55850j.m99008b(f55840p);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m55318f() {
        m55322j(3);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m55319g(int i10) {
        m55322j(3);
    }

    /* JADX INFO: renamed from: h */
    public final void m55320h() {
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.qw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f55214a.m55318f();
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final void m55321i(Activity activity, int i10) {
        Window window;
        WeakReference weakReference = this.f55848h;
        if (weakReference == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        View view = (View) weakReference.get();
        if (view == null || viewPeekDecorView == null || view.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.f55852l = i10;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Code duplicated, block: B:55:0x0138  */
    /* JADX WARN: Code duplicated, block: B:57:0x013c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0140  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m55322j(int i10) {
        WeakReference weakReference;
        boolean globalVisibleRect;
        boolean localVisibleRect;
        View view;
        List arrayList;
        int i11;
        int i12;
        boolean z10;
        if (this.f55853m.isEmpty() || (weakReference = this.f55848h) == null) {
            return;
        }
        View view2 = (View) weakReference.get();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (view2 != null) {
            globalVisibleRect = view2.getGlobalVisibleRect(rect2);
            localVisibleRect = view2.getLocalVisibleRect(rect3);
            view2.getHitRect(rect4);
            try {
                view2.getLocationOnScreen(iArr);
                view2.getLocationInWindow(iArr2);
            } catch (Exception e10) {
                int i13 = C21183m1.f102850b;
                C0195o.m905d("Failure getting view location.", e10);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44068p6)).booleanValue()) {
                rect.left = iArr2[0];
                rect.top = iArr2[1];
            } else {
                rect.left = iArr[0];
                rect.top = iArr[1];
            }
            rect.right = rect.left + view2.getWidth();
            rect.bottom = rect.top + view2.getHeight();
            view = view2;
        } else {
            globalVisibleRect = false;
            localVisibleRect = false;
            view = null;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43956j2)).booleanValue() || view == null) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            try {
                arrayList = new ArrayList();
                ViewParent parent = view.getParent();
                while (parent instanceof View) {
                    View view3 = (View) parent;
                    Rect rect5 = new Rect();
                    if (view3.isScrollContainer() && view3.getGlobalVisibleRect(rect5)) {
                        arrayList.add(m55315c(rect5));
                    }
                    parent = parent.getParent();
                }
            } catch (Exception e11) {
                C19070s.m92446l().m57511l(e11, "PositionWatcher.getParentScrollViewRects");
                arrayList = Collections.EMPTY_LIST;
            }
        }
        List list = arrayList;
        int windowVisibility = view != null ? view.getWindowVisibility() : 8;
        int i14 = this.f55852l;
        if (i14 != -1) {
            windowVisibility = i14;
        }
        C19070s.m92441g();
        long jM98831j0 = C21148d2.m98831j0(view);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44092qc)).booleanValue()) {
            if (view2 != null) {
                PowerManager powerManager = this.f55844d;
                KeyguardManager keyguardManager = this.f55845e;
                C19070s.m92441g();
                if (C21148d2.m98846x(view, powerManager, keyguardManager)) {
                    if (!globalVisibleRect) {
                        i11 = 0;
                        globalVisibleRect = false;
                    } else if (!localVisibleRect) {
                        globalVisibleRect = true;
                        i11 = 0;
                        localVisibleRect = false;
                    } else if (jM98831j0 < ((Integer) C19327a0.m93451c().m58502d(b40.f44146tc)).intValue() || windowVisibility != 0) {
                        globalVisibleRect = true;
                        localVisibleRect = true;
                    } else {
                        i11 = 1;
                        globalVisibleRect = true;
                        localVisibleRect = true;
                        windowVisibility = 0;
                    }
                }
            }
            i11 = 0;
        } else {
            if (view2 != null) {
                PowerManager powerManager2 = this.f55844d;
                KeyguardManager keyguardManager2 = this.f55845e;
                C19070s.m92441g();
                if (C21148d2.m98846x(view, powerManager2, keyguardManager2)) {
                    if (!globalVisibleRect) {
                        i11 = 0;
                        globalVisibleRect = false;
                    } else if (!localVisibleRect) {
                        globalVisibleRect = true;
                        i11 = 0;
                        localVisibleRect = false;
                    } else if (windowVisibility == 0) {
                        i11 = 1;
                        globalVisibleRect = true;
                        localVisibleRect = true;
                        windowVisibility = 0;
                    } else {
                        globalVisibleRect = true;
                        localVisibleRect = true;
                    }
                }
            }
            i11 = 0;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44182vc)).booleanValue()) {
            PowerManager powerManager3 = this.f55844d;
            KeyguardManager keyguardManager3 = this.f55845e;
            C19070s.m92441g();
            int i15 = true != C21148d2.m98846x(view, powerManager3, keyguardManager3) ? 0 : 64;
            int i16 = true != globalVisibleRect ? 0 : 8;
            int i17 = true != localVisibleRect ? 0 : 16;
            int i18 = windowVisibility == 0 ? 128 : 0;
            int i19 = jM98831j0 >= ((long) ((Integer) C19327a0.m93451c().m58502d(b40.f44146tc)).intValue()) ? 32 : 0;
            C19070s.m92441g();
            C21148d2.m98835m(view, i19 | i18 | i15 | i16 | i17 | i11, null);
            i12 = 1;
        } else {
            i12 = 1;
        }
        if (i10 == i12 && !this.f55850j.m99007a() && i11 == this.f55851k) {
            return;
        }
        if (i11 != 0 || this.f55851k) {
            z10 = true;
        } else {
            z10 = true;
            if (i10 == 1) {
                return;
            }
        }
        boolean z11 = i11;
        C9318ow c9318ow = new C9318ow(C19070s.m92449o().mo89627a(), this.f55844d.isScreenOn(), (view == null || !view.isAttachedToWindow()) ? false : z10, view != null ? view.getWindowVisibility() : 8, m55315c(this.f55855o), m55315c(rect), m55315c(rect2), globalVisibleRect, m55315c(rect3), localVisibleRect, jM98831j0, m55315c(rect4), this.f55854n.density, z11, list);
        Iterator it = this.f55853m.iterator();
        while (it.hasNext()) {
            ((InterfaceC9356pw) it.next()).mo46348V(c9318ow);
        }
        this.f55851k = z11;
    }

    /* JADX INFO: renamed from: k */
    public final int m55323k(int i10) {
        return (int) (i10 / this.f55854n.density);
    }

    /* JADX INFO: renamed from: l */
    public final void m55324l(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f55847g = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f55846f == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            this.f55846f = new C9281nw(this);
            C19070s.m92435a().m98878b(this.f55841a, this.f55846f, intentFilter);
        }
        Application application = this.f55842b;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.f55849i);
            } catch (Exception e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Error registering activity lifecycle callbacks.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m55325m(View view) {
        try {
            WeakReference weakReference = this.f55847g;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.f55847g = null;
            }
        } catch (Exception e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error while unregistering listeners from the last ViewTreeObserver.", e10);
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception e11) {
            int i11 = C21183m1.f102850b;
            C0195o.m905d("Error while unregistering listeners from the ViewTreeObserver.", e11);
        }
        if (this.f55846f != null) {
            try {
                C19070s.m92435a().m98879c(this.f55841a, this.f55846f);
            } catch (IllegalStateException e12) {
                int i12 = C21183m1.f102850b;
                C0195o.m905d("Failed trying to unregister the receiver", e12);
            } catch (Exception e13) {
                C19070s.m92446l().m57511l(e13, "ActiveViewUnit.stopScreenStatusMonitoring");
            }
            this.f55846f = null;
        }
        Application application = this.f55842b;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.f55849i);
            } catch (Exception e14) {
                int i13 = C21183m1.f102850b;
                C0195o.m905d("Error registering activity lifecycle callbacks.", e14);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m55321i(activity, 0);
        m55322j(3);
        m55320h();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m55322j(3);
        m55320h();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m55321i(activity, 4);
        m55322j(3);
        m55320h();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m55321i(activity, 0);
        m55322j(3);
        m55320h();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m55322j(3);
        m55320h();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m55321i(activity, 0);
        m55322j(3);
        m55320h();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m55322j(3);
        m55320h();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        m55322j(2);
        m55320h();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m55322j(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f55852l = -1;
        m55324l(view);
        m55322j(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f55852l = -1;
        m55322j(3);
        m55320h();
        m55325m(view);
    }
}
