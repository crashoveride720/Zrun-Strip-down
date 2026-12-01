package p730xe;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.common.internal.C8690k;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ne.C16465c;
import ne.InterfaceC16464b;
import p306ef.AbstractC13350i;
import p306ef.C13351j;
import se.C18469h;

/* JADX INFO: renamed from: xe.l */
/* JADX INFO: loaded from: classes4.dex */
public final class C20147l implements InterfaceC16464b {

    /* JADX INFO: renamed from: e */
    public static InterfaceC16464b f99758e;

    /* JADX INFO: renamed from: a */
    public final Context f99759a;

    /* JADX INFO: renamed from: b */
    public boolean f99760b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f99761c;

    /* JADX INFO: renamed from: d */
    public final ExecutorService f99762d;

    public C20147l(Context context) {
        this.f99760b = false;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f99761c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.f99762d = Executors.newSingleThreadExecutor();
        this.f99759a = context;
        if (this.f99760b) {
            return;
        }
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new RunnableC20145j(this, null), 0L, 86400L, TimeUnit.SECONDS);
        this.f99760b = true;
    }

    /* JADX INFO: renamed from: d */
    public static synchronized InterfaceC16464b m95346d(Context context) {
        try {
            C8690k.m45798j(context, "Context must not be null");
            if (f99758e == null) {
                f99758e = new C20147l(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f99758e;
    }

    /* JADX INFO: renamed from: f */
    public static final void m95347f(Context context) {
        if (!m95348g(context).edit().remove("app_set_id").commit()) {
            String strValueOf = String.valueOf(context.getPackageName());
            Log.e("AppSet", strValueOf.length() != 0 ? "Failed to clear app set ID generated for App ".concat(strValueOf) : new String("Failed to clear app set ID generated for App "));
        }
        if (m95348g(context).edit().remove("app_set_id_last_used_time").commit()) {
            return;
        }
        String strValueOf2 = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to clear app set ID last used time for App ".concat(strValueOf2) : new String("Failed to clear app set ID last used time for App "));
    }

    /* JADX INFO: renamed from: g */
    public static final SharedPreferences m95348g(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    /* JADX INFO: renamed from: h */
    public static final void m95349h(Context context) throws C20146k {
        if (m95348g(context).edit().putLong("app_set_id_last_used_time", C18469h.m89636c().mo89628b()).commit()) {
            return;
        }
        String strValueOf = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID last used time for App ".concat(strValueOf) : new String("Failed to store app set ID last used time for App "));
        throw new C20146k("Failed to store the app set ID last used time.");
    }

    /* JADX INFO: renamed from: a */
    public final long m95350a() {
        long j10 = m95348g(this.f99759a).getLong("app_set_id_last_used_time", -1L);
        if (j10 != -1) {
            return j10 + 33696000000L;
        }
        return -1L;
    }

    @Override // ne.InterfaceC16464b
    /* JADX INFO: renamed from: b */
    public final AbstractC13350i<C16465c> mo82765b() {
        final C13351j c13351j = new C13351j();
        this.f99762d.execute(new Runnable() { // from class: xe.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f99755a.m95351e(c13351j);
            }
        });
        return c13351j.m71776a();
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m95351e(C13351j c13351j) {
        String string = m95348g(this.f99759a).getString("app_set_id", null);
        long jM95350a = m95350a();
        if (string == null || C18469h.m89636c().mo89628b() > jM95350a) {
            string = UUID.randomUUID().toString();
            try {
                Context context = this.f99759a;
                if (!m95348g(context).edit().putString("app_set_id", string).commit()) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID generated for App ".concat(strValueOf) : new String("Failed to store app set ID generated for App "));
                    throw new C20146k("Failed to store the app set ID.");
                }
                m95349h(context);
                Context context2 = this.f99759a;
                if (!m95348g(context2).edit().putLong("app_set_id_creation_time", C18469h.m89636c().mo89628b()).commit()) {
                    String strValueOf2 = String.valueOf(context2.getPackageName());
                    Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to store app set ID creation time for App ".concat(strValueOf2) : new String("Failed to store app set ID creation time for App "));
                    throw new C20146k("Failed to store the app set ID creation time.");
                }
            } catch (C20146k e10) {
                c13351j.m71777b(e10);
                return;
            }
        } else {
            try {
                m95349h(this.f99759a);
            } catch (C20146k e11) {
                c13351j.m71777b(e11);
                return;
            }
        }
        c13351j.m71778c(new C16465c(string, 1));
    }
}
