package p789zl;

import android.content.Context;
import com.baidu.mapapi.SDKInitializer;
import com.zijun.baidu.p263ui.navigation.BDLocationManager;
import p467lq.C15836a;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: zl.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C21283e {

    /* JADX INFO: renamed from: a */
    public static final C21283e f103103a = new C21283e();

    /* JADX INFO: renamed from: a */
    public final void m99196a(Context context) {
        Object objM95611b;
        context.getClass();
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(BDLocationManager.class.getMethod("init", Context.class).invoke(BDLocationManager.class.getMethod("getInstance", null).invoke(null, null), context));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        Throwable thM95614e = C20233o.m95614e(objM95611b);
        if (thM95614e != null) {
            C15836a.f84054a.m80962q("BaiduMapCompat").mo80953a("BDLocationManager.init skipped: %s", thM95614e.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m99197b(Context context) {
        Object objM95611b;
        context.getClass();
        try {
            C20233o.a aVar = C20233o.f100018b;
            String str = SDKInitializer.SDK_BROADTCAST_ACTION_STRING_PERMISSION_CHECK_OK;
            objM95611b = C20233o.m95611b(SDKInitializer.class.getMethod("initialize", Context.class).invoke(null, context));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        Throwable thM95614e = C20233o.m95614e(objM95611b);
        if (thM95614e != null) {
            C15836a.f84054a.m80962q("BaiduMapCompat").mo80953a("SDKInitializer.initialize skipped: %s", thM95614e.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m99198c(Context context, boolean z10) {
        Object objM95611b;
        context.getClass();
        try {
            C20233o.a aVar = C20233o.f100018b;
            String str = SDKInitializer.SDK_BROADTCAST_ACTION_STRING_PERMISSION_CHECK_OK;
            objM95611b = C20233o.m95611b(SDKInitializer.class.getMethod("setAgreePrivacy", Context.class, Boolean.TYPE).invoke(null, context, Boolean.valueOf(z10)));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        Throwable thM95614e = C20233o.m95614e(objM95611b);
        if (thM95614e != null) {
            C15836a.f84054a.m80962q("BaiduMapCompat").mo80953a("SDKInitializer.setAgreePrivacy skipped: %s", thM95614e.getMessage());
        }
    }
}
