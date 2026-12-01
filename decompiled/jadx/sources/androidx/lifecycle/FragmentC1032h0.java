package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: androidx.lifecycle.h0 */
/* JADX INFO: loaded from: classes.dex */
public class FragmentC1032h0 extends Fragment {

    /* JADX INFO: renamed from: b */
    public static final b f4523b = new b(null);

    /* JADX INFO: renamed from: a */
    public a f4524a;

    /* JADX INFO: renamed from: androidx.lifecycle.h0$a */
    public interface a {
        void onCreate();

        void onResume();

        void onStart();
    }

    /* JADX INFO: renamed from: a */
    public final void m5279a(AbstractC1035j.a aVar) {
        if (Build.VERSION.SDK_INT < 29) {
            b bVar = f4523b;
            Activity activity = getActivity();
            activity.getClass();
            bVar.m5284a(activity, aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5280b(a aVar) {
        if (aVar != null) {
            aVar.onCreate();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5281c(a aVar) {
        if (aVar != null) {
            aVar.onResume();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5282d(a aVar) {
        if (aVar != null) {
            aVar.onStart();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5283e(a aVar) {
        this.f4524a = aVar;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m5280b(this.f4524a);
        m5279a(AbstractC1035j.a.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m5279a(AbstractC1035j.a.ON_DESTROY);
        this.f4524a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m5279a(AbstractC1035j.a.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m5281c(this.f4524a);
        m5279a(AbstractC1035j.a.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m5282d(this.f4524a);
        m5279a(AbstractC1035j.a.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m5279a(AbstractC1035j.a.ON_STOP);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.h0$c */
    public static final class c implements Application.ActivityLifecycleCallbacks {
        public static final a Companion = new a(null);

        public static final void registerIn(Activity activity) {
            Companion.m5287a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            FragmentC1032h0.f4523b.m5284a(activity, AbstractC1035j.a.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            FragmentC1032h0.f4523b.m5284a(activity, AbstractC1035j.a.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            FragmentC1032h0.f4523b.m5284a(activity, AbstractC1035j.a.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            FragmentC1032h0.f4523b.m5284a(activity, AbstractC1035j.a.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            FragmentC1032h0.f4523b.m5284a(activity, AbstractC1035j.a.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            FragmentC1032h0.f4523b.m5284a(activity, AbstractC1035j.a.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            activity.getClass();
            bundle.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            activity.getClass();
        }

        /* JADX INFO: renamed from: androidx.lifecycle.h0$c$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final void m5287a(Activity activity) {
                activity.getClass();
                activity.registerActivityLifecycleCallbacks(new c());
            }

            public a() {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.h0$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m5284a(Activity activity, AbstractC1035j.a aVar) {
            activity.getClass();
            aVar.getClass();
            if (activity instanceof InterfaceC1053s) {
                ((InterfaceC1053s) activity).getLifecycle().m5337i(aVar);
            } else if (activity instanceof LifecycleOwner) {
                AbstractC1035j lifecycle = ((LifecycleOwner) activity).getLifecycle();
                if (lifecycle instanceof C1051r) {
                    ((C1051r) lifecycle).m5337i(aVar);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final FragmentC1032h0 m5285b(Activity activity) {
            activity.getClass();
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            return (FragmentC1032h0) fragmentFindFragmentByTag;
        }

        /* JADX INFO: renamed from: c */
        public final void m5286c(Activity activity) {
            activity.getClass();
            if (Build.VERSION.SDK_INT >= 29) {
                c.Companion.m5287a(activity);
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
                fragmentManager.beginTransaction().add(new FragmentC1032h0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
                fragmentManager.executePendingTransactions();
            }
        }

        public b() {
        }
    }
}
