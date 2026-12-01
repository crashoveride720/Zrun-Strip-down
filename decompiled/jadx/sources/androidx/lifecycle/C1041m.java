package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: androidx.lifecycle.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1041m {

    /* JADX INFO: renamed from: a */
    public static final C1041m f4551a = new C1041m();

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f4552b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: androidx.lifecycle.m$a */
    public static final class a extends C1027f {
        @Override // androidx.lifecycle.C1027f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            FragmentC1032h0.f4523b.m5286c(activity);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m5315a(Context context) {
        context.getClass();
        if (f4552b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
