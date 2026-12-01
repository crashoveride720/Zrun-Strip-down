package kn;

import android.app.Activity;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.PopTip;
import com.zijun.zrun.R;
import java.util.List;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: kn.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C15477v {

    /* JADX INFO: renamed from: a */
    public static final C15477v f83288a = new C15477v();

    /* JADX INFO: renamed from: a */
    public static void m79842a(Activity activity, InterfaceC16556a interfaceC16556a, List list, boolean z10) {
        list.getClass();
        if (z10) {
            C15485z.f83298a.m79851d(activity, new InterfaceC16556a() { // from class: kn.u
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C15477v.m79844c();
                }
            }, interfaceC16556a);
        } else {
            PopTip.show(R.string.sport_permission_denied);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m79843b() {
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m79844c() {
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public static void m79845d(Activity activity, InterfaceC16556a interfaceC16556a, List list, boolean z10) {
        list.getClass();
        if (z10) {
            C15485z.f83298a.m79851d(activity, new InterfaceC16556a() { // from class: kn.t
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C15477v.m79843b();
                }
            }, interfaceC16556a);
        } else {
            PopTip.show(R.string.sport_permission_activity_recognition);
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m79846f(C15477v c15477v, Activity activity, boolean z10, InterfaceC16556a interfaceC16556a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        c15477v.m79847e(activity, z10, interfaceC16556a);
    }

    /* JADX INFO: renamed from: e */
    public final void m79847e(final Activity activity, boolean z10, final InterfaceC16556a<C20221e0> interfaceC16556a) {
        activity.getClass();
        interfaceC16556a.getClass();
        if (z10) {
            XXPermissions.with(activity).permission(Permission.ACTIVITY_RECOGNITION).request(new OnPermissionCallback() { // from class: kn.r
                @Override // com.hjq.permissions.OnPermissionCallback
                public final void onGranted(List list, boolean z11) {
                    C15477v.m79845d(activity, interfaceC16556a, list, z11);
                }
            });
        } else {
            XXPermissions.with(activity).permission(Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION).request(new OnPermissionCallback() { // from class: kn.s
                @Override // com.hjq.permissions.OnPermissionCallback
                public final void onGranted(List list, boolean z11) {
                    C15477v.m79842a(activity, interfaceC16556a, list, z11);
                }
            });
        }
    }
}
