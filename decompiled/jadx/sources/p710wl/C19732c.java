package p710wl;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.zijun.zrun.core.services.AppService;
import p409j8.C14798t;
import p467lq.C15836a;
import tl.C18902a;

/* JADX INFO: renamed from: wl.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C19732c {

    /* JADX INFO: renamed from: a */
    public static final C19732c f98433a = new C19732c();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m94240b(C19732c c19732c, Context context, String str, ServiceConnection serviceConnection, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            serviceConnection = null;
        }
        return c19732c.m94241a(context, str, serviceConnection);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m94241a(Context context, String str, ServiceConnection serviceConnection) {
        context.getClass();
        str.getClass();
        if (!C18902a.f96106a.m91864a(context)) {
            C15836a.f84054a.m80962q("PrivacyGate").mo80959n("blocked_not_agreed source=" + str, new Object[0]);
            return false;
        }
        if (!XXPermissions.isGrantedPermissions(context, Permission.POST_NOTIFICATIONS, Permission.BLUETOOTH_CONNECT)) {
            C15836a.f84054a.m80962q("PrivacyGate").mo80959n("blocked_missing_permission source=" + str, new Object[0]);
            return false;
        }
        if (C14798t.m76693c(AppService.class)) {
            C15836a.f84054a.m80962q("PrivacyGate").mo80953a("skip_start_already_running source=" + str, new Object[0]);
        } else {
            C14798t.m76696f(AppService.class);
            C15836a.f84054a.m80962q("PrivacyGate").mo80956h("allowed_start source=" + str, new Object[0]);
            if (serviceConnection != null) {
                C14798t.m76692b(AppService.class, serviceConnection, 1);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m94242c(Context context, String str) {
        context.getClass();
        str.getClass();
        context.stopService(new Intent(context, (Class<?>) AppService.class));
        C15836a.f84054a.m80962q("PrivacyGate").mo80956h("request_stop source=" + str, new Object[0]);
    }
}
