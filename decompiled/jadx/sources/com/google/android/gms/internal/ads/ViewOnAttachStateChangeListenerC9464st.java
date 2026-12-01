package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.st */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnAttachStateChangeListenerC9464st implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: m */
    public static final Handler f56574m = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public final Context f56575a;

    /* JADX INFO: renamed from: b */
    public Application f56576b;

    /* JADX INFO: renamed from: c */
    public final PowerManager f56577c;

    /* JADX INFO: renamed from: d */
    public final KeyguardManager f56578d;

    /* JADX INFO: renamed from: e */
    public BroadcastReceiver f56579e;

    /* JADX INFO: renamed from: f */
    public final C8905dt f56580f;

    /* JADX INFO: renamed from: g */
    public WeakReference f56581g;

    /* JADX INFO: renamed from: h */
    public WeakReference f56582h;

    /* JADX INFO: renamed from: i */
    public C9724zs f56583i;

    /* JADX INFO: renamed from: j */
    public byte f56584j = -1;

    /* JADX INFO: renamed from: k */
    public int f56585k = -1;

    /* JADX INFO: renamed from: l */
    public long f56586l = -3;

    public ViewOnAttachStateChangeListenerC9464st(Context context, C8905dt c8905dt) {
        Context applicationContext = context.getApplicationContext();
        this.f56575a = applicationContext;
        this.f56580f = c8905dt;
        this.f56577c = (PowerManager) applicationContext.getSystemService("power");
        this.f56578d = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.f56576b = (Application) applicationContext;
            this.f56583i = new C9724zs((Application) applicationContext, this);
        }
        m55817a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m55817a(View view) {
        long j10;
        View viewM55818b = m55818b();
        if (viewM55818b != null) {
            viewM55818b.removeOnAttachStateChangeListener(this);
            m55825i(viewM55818b);
        }
        this.f56582h = new WeakReference(view);
        if (view != null) {
            if (view.getWindowToken() != null || view.getWindowVisibility() != 8) {
                m55824h(view);
            }
            view.addOnAttachStateChangeListener(this);
            j10 = -2;
        } else {
            j10 = -3;
        }
        this.f56586l = j10;
    }

    /* JADX INFO: renamed from: b */
    public final View m55818b() {
        WeakReference weakReference = this.f56582h;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final long m55819c() {
        if (this.f56586l <= -2 && m55818b() == null) {
            this.f56586l = -3L;
        }
        return this.f56586l;
    }

    /* JADX INFO: renamed from: e */
    public final void m55821e() {
        f56574m.post(new RunnableC9390qt(this));
    }

    /* JADX INFO: renamed from: f */
    public final void m55822f(Activity activity, int i10) {
        Window window;
        if (this.f56582h == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        View viewM55818b = m55818b();
        if (viewM55818b == null || viewPeekDecorView == null || viewM55818b.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.f56585k = i10;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void m55820d() {
        Activity activity;
        if (this.f56582h == null) {
            return;
        }
        View viewM55818b = m55818b();
        if (viewM55818b == null) {
            this.f56586l = -3L;
            this.f56584j = (byte) -1;
            return;
        }
        int i10 = 0;
        int i11 = viewM55818b.getVisibility() != 0 ? 1 : 0;
        if (!viewM55818b.isShown()) {
            i11 |= 2;
        }
        PowerManager powerManager = this.f56577c;
        if (powerManager != null && !powerManager.isScreenOn()) {
            i11 |= 4;
        }
        if (!this.f56580f.m48350a()) {
            KeyguardManager keyguardManager = this.f56578d;
            if (keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode()) {
                i11 |= 8;
            } else {
                char[] cArr = C9315ot.f54043a;
                View rootView = viewM55818b.getRootView();
                if (rootView == null) {
                    rootView = viewM55818b;
                }
                Context context = rootView.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper) || i10 >= 10) {
                        activity = null;
                        break;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                        i10++;
                    }
                }
                if (activity != null) {
                    Window window = activity.getWindow();
                    WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
                    if (attributes == null || (attributes.flags & 524288) == 0) {
                        i11 |= 8;
                    }
                } else {
                    i11 |= 8;
                }
            }
        }
        if (!viewM55818b.getGlobalVisibleRect(new Rect())) {
            i11 |= 16;
        }
        if (!viewM55818b.getLocalVisibleRect(new Rect())) {
            i11 |= 32;
        }
        int windowVisibility = viewM55818b.getWindowVisibility();
        int i12 = this.f56585k;
        if (i12 != -1) {
            windowVisibility = i12;
        }
        if (windowVisibility != 0) {
            i11 |= 64;
        }
        if (this.f56584j != i11) {
            this.f56584j = (byte) i11;
            this.f56586l = i11 == 0 ? SystemClock.elapsedRealtime() : (-3) - ((long) i11);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m55824h(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f56581g = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f56579e == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            C9427rt c9427rt = new C9427rt(this);
            this.f56579e = c9427rt;
            this.f56575a.registerReceiver(c9427rt, intentFilter);
        }
        Application application = this.f56576b;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.f56583i);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m55825i(View view) {
        try {
            WeakReference weakReference = this.f56581g;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.f56581g = null;
            }
        } catch (Exception unused) {
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception unused2) {
        }
        BroadcastReceiver broadcastReceiver = this.f56579e;
        if (broadcastReceiver != null) {
            try {
                this.f56575a.unregisterReceiver(broadcastReceiver);
            } catch (Exception unused3) {
            }
            this.f56579e = null;
        }
        Application application = this.f56576b;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.f56583i);
            } catch (Exception unused4) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m55822f(activity, 0);
        m55820d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m55820d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m55822f(activity, 4);
        m55820d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m55822f(activity, 0);
        m55820d();
        m55821e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m55820d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m55822f(activity, 0);
        m55820d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m55820d();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        m55820d();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m55820d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f56585k = -1;
        m55824h(view);
        m55820d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f56585k = -1;
        m55820d();
        m55821e();
        m55825i(view);
    }
}
