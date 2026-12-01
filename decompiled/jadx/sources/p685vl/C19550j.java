package p685vl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.qix.library.orchestration.BindRequestEnv;
import com.qix.library.orchestration.LegacyOrchestration;
import com.qix.library.orchestration.LegacyOrchestrationConfig;
import com.qix.library.orchestration.LegacyProtocolEngine;
import com.qix.library.sdk.BTBluetoothManager;
import com.qix.library.sdk.BTCommandManager;
import p352gj.C14028w;
import p467lq.C15836a;

/* JADX INFO: renamed from: vl.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C19550j {

    /* JADX INFO: renamed from: a */
    public static final C19550j f98060a = new C19550j();

    /* JADX INFO: renamed from: b */
    public static final Handler f98061b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public static final Runnable f98062c = new Runnable() { // from class: vl.i
        @Override // java.lang.Runnable
        public final void run() {
            C19550j.m93783a();
        }
    };

    /* JADX INFO: renamed from: d */
    public static volatile Context f98063d;

    /* JADX INFO: renamed from: a */
    public static void m93783a() {
        f98060a.m93787e();
    }

    /* JADX INFO: renamed from: b */
    public static final void m93784b(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        f98063d = applicationContext;
        BTBluetoothManager.getInstance().init(applicationContext);
        C14028w c14028wM73992g = C14028w.m73992g();
        c14028wM73992g.m73999j(applicationContext, false);
        c14028wM73992g.m74001m(null, new LegacyProtocolEngine(BTBluetoothManager.getInstance(), BTCommandManager.getInstance(), applicationContext));
        C19550j c19550j = f98060a;
        applicationContext.getClass();
        boolean zM93786c = c19550j.m93786c(applicationContext);
        C15836a.f84054a.m80962q("[ZrSdkBridge]").mo80956h("bootstrapOrchestration: facade ready, legacyOrchestration=" + zM93786c, new Object[0]);
    }

    /* JADX INFO: renamed from: d */
    public static final void m93785d() {
        Handler handler = f98061b;
        Runnable runnable = f98062c;
        handler.removeCallbacks(runnable);
        handler.post(runnable);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m93786c(Context context) {
        return LegacyOrchestration.enable(C14028w.m73992g(), new LegacyOrchestrationConfig().setContext(context).setStore(new C19545e()).setBondReader(new C19544d()).setHidBondExecutor(new C19546f(context)).setHooks(new C19547g()).setBindListener(new C19542b()).setLinkState(new C19543c()).setBindRequestEnv(BindRequestEnv.android(context)).setQueueCustomizer(new C19548h()));
    }

    /* JADX INFO: renamed from: e */
    public final void m93787e() {
        Context context = f98063d;
        if (context == null) {
            return;
        }
        boolean zDisable = LegacyOrchestration.disable(C14028w.m73992g());
        boolean zM93786c = m93786c(context);
        C15836a.f84054a.m80962q("[ZrSdkBridge]").mo80956h("refreshOrchestrationNow: retired=" + zDisable + ", reEnabled=" + zM93786c, new Object[0]);
    }
}
