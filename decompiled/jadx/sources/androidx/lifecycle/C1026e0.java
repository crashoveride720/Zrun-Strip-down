package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: androidx.lifecycle.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1026e0 implements LifecycleOwner {

    /* JADX INFO: renamed from: i */
    public static final b f4478i = new b(null);

    /* JADX INFO: renamed from: j */
    public static final C1026e0 f4479j = new C1026e0();

    /* JADX INFO: renamed from: a */
    public int f4480a;

    /* JADX INFO: renamed from: b */
    public int f4481b;

    /* JADX INFO: renamed from: e */
    public Handler f4484e;

    /* JADX INFO: renamed from: c */
    public boolean f4482c = true;

    /* JADX INFO: renamed from: d */
    public boolean f4483d = true;

    /* JADX INFO: renamed from: f */
    public final C1051r f4485f = new C1051r(this);

    /* JADX INFO: renamed from: g */
    public final Runnable f4486g = new Runnable() { // from class: androidx.lifecycle.d0
        @Override // java.lang.Runnable
        public final void run() {
            C1026e0.m5263a(this.f4474a);
        }
    };

    /* JADX INFO: renamed from: h */
    public final FragmentC1032h0.a f4487h = new d();

    /* JADX INFO: renamed from: androidx.lifecycle.e0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f4488a = new a();

        /* JADX INFO: renamed from: a */
        public static final void m5273a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            activity.getClass();
            activityLifecycleCallbacks.getClass();
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.e0$c */
    public static final class c extends C1027f {

        /* JADX INFO: renamed from: androidx.lifecycle.e0$c$a */
        public static final class a extends C1027f {
            final /* synthetic */ C1026e0 this$0;

            public a(C1026e0 c1026e0) {
                this.this$0 = c1026e0;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                activity.getClass();
                this.this$0.m5267e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                activity.getClass();
                this.this$0.m5268f();
            }
        }

        public c() {
        }

        @Override // androidx.lifecycle.C1027f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            if (Build.VERSION.SDK_INT < 29) {
                FragmentC1032h0.f4523b.m5285b(activity).m5283e(C1026e0.this.f4487h);
            }
        }

        @Override // androidx.lifecycle.C1027f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            activity.getClass();
            C1026e0.this.m5266d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            a.m5273a(activity, new a(C1026e0.this));
        }

        @Override // androidx.lifecycle.C1027f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            activity.getClass();
            C1026e0.this.m5269g();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.e0$d */
    public static final class d implements FragmentC1032h0.a {
        public d() {
        }

        @Override // androidx.lifecycle.FragmentC1032h0.a
        public void onCreate() {
        }

        @Override // androidx.lifecycle.FragmentC1032h0.a
        public void onResume() {
            C1026e0.this.m5267e();
        }

        @Override // androidx.lifecycle.FragmentC1032h0.a
        public void onStart() {
            C1026e0.this.m5268f();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5263a(C1026e0 c1026e0) {
        c1026e0.getClass();
        c1026e0.m5271i();
        c1026e0.m5272j();
    }

    /* JADX INFO: renamed from: d */
    public final void m5266d() {
        int i10 = this.f4481b - 1;
        this.f4481b = i10;
        if (i10 == 0) {
            Handler handler = this.f4484e;
            handler.getClass();
            handler.postDelayed(this.f4486g, 700L);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5267e() {
        int i10 = this.f4481b + 1;
        this.f4481b = i10;
        if (i10 == 1) {
            if (this.f4482c) {
                this.f4485f.m5337i(AbstractC1035j.a.ON_RESUME);
                this.f4482c = false;
            } else {
                Handler handler = this.f4484e;
                handler.getClass();
                handler.removeCallbacks(this.f4486g);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5268f() {
        int i10 = this.f4480a + 1;
        this.f4480a = i10;
        if (i10 == 1 && this.f4483d) {
            this.f4485f.m5337i(AbstractC1035j.a.ON_START);
            this.f4483d = false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5269g() {
        this.f4480a--;
        m5272j();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.f4485f;
    }

    /* JADX INFO: renamed from: h */
    public final void m5270h(Context context) {
        context.getClass();
        this.f4484e = new Handler();
        this.f4485f.m5337i(AbstractC1035j.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    /* JADX INFO: renamed from: i */
    public final void m5271i() {
        if (this.f4481b == 0) {
            this.f4482c = true;
            this.f4485f.m5337i(AbstractC1035j.a.ON_PAUSE);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5272j() {
        if (this.f4480a == 0 && this.f4482c) {
            this.f4485f.m5337i(AbstractC1035j.a.ON_STOP);
            this.f4483d = true;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.e0$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final LifecycleOwner m5274a() {
            return C1026e0.f4479j;
        }

        /* JADX INFO: renamed from: b */
        public final void m5275b(Context context) {
            context.getClass();
            C1026e0.f4479j.m5270h(context);
        }

        public b() {
        }
    }
}
