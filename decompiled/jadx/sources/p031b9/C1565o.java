package p031b9;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.ComponentCallbacks2C8209k;
import p365h9.C14197l;
import p490n6.C16412h0;
import p677v8.C19264t;
import p743y0.C20363a;

/* JADX INFO: renamed from: b9.o */
/* JADX INFO: loaded from: classes3.dex */
public class C1565o implements Handler.Callback {

    /* JADX INFO: renamed from: f */
    public static final b f7179f = new a();

    /* JADX INFO: renamed from: a */
    public volatile ComponentCallbacks2C8209k f7180a;

    /* JADX INFO: renamed from: b */
    public final b f7181b;

    /* JADX INFO: renamed from: c */
    public final C20363a<View, Fragment> f7182c = new C20363a<>();

    /* JADX INFO: renamed from: d */
    public final InterfaceC1559i f7183d;

    /* JADX INFO: renamed from: e */
    public final C1563m f7184e;

    /* JADX INFO: renamed from: b9.o$a */
    public class a implements b {
        @Override // p031b9.C1565o.b
        /* JADX INFO: renamed from: a */
        public ComponentCallbacks2C8209k mo8189a(ComponentCallbacks2C8200b componentCallbacks2C8200b, InterfaceC1560j interfaceC1560j, InterfaceC1566p interfaceC1566p, Context context) {
            return new ComponentCallbacks2C8209k(componentCallbacks2C8200b, interfaceC1560j, interfaceC1566p, context);
        }
    }

    /* JADX INFO: renamed from: b9.o$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        ComponentCallbacks2C8209k mo8189a(ComponentCallbacks2C8200b componentCallbacks2C8200b, InterfaceC1560j interfaceC1560j, InterfaceC1566p interfaceC1566p, Context context);
    }

    public C1565o(b bVar) {
        bVar = bVar == null ? f7179f : bVar;
        this.f7181b = bVar;
        this.f7184e = new C1563m(bVar);
        this.f7183d = m8183b();
    }

    @TargetApi(17)
    /* JADX INFO: renamed from: a */
    public static void m8182a(Activity activity) {
        if (activity.isDestroyed()) {
            C16412h0.m82600a("You cannot start a load for a destroyed activity");
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1559i m8183b() {
        return (C19264t.f97289f && C19264t.f97288e) ? new C1558h() : new C1556f();
    }

    /* JADX INFO: renamed from: c */
    public static Activity m8184c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m8184c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m8185g(Context context) {
        Activity activityM8184c = m8184c(context);
        return activityM8184c == null || !activityM8184c.isFinishing();
    }

    /* JADX INFO: renamed from: d */
    public ComponentCallbacks2C8209k m8186d(Context context) {
        if (context == null) {
            C16412h0.m82600a("You cannot start a load on a null Context");
            return null;
        }
        if (C14197l.m74677t() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return m8187e((FragmentActivity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m8186d(contextWrapper.getBaseContext());
                }
            }
        }
        return m8188f(context);
    }

    /* JADX INFO: renamed from: e */
    public ComponentCallbacks2C8209k m8187e(FragmentActivity fragmentActivity) {
        if (C14197l.m74676s()) {
            return m8186d(fragmentActivity.getApplicationContext());
        }
        m8182a(fragmentActivity);
        this.f7183d.mo8176a(fragmentActivity);
        boolean zM8185g = m8185g(fragmentActivity);
        return this.f7184e.m8180b(fragmentActivity, ComponentCallbacks2C8200b.m43543d(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), zM8185g);
    }

    /* JADX INFO: renamed from: f */
    public final ComponentCallbacks2C8209k m8188f(Context context) {
        if (this.f7180a == null) {
            synchronized (this) {
                try {
                    if (this.f7180a == null) {
                        this.f7180a = this.f7181b.mo8189a(ComponentCallbacks2C8200b.m43543d(context.getApplicationContext()), new C1551a(), new C1557g(), context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f7180a;
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public boolean handleMessage(Message message) {
        return false;
    }
}
