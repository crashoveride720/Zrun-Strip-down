package ae;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: renamed from: ae.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C0199s {
    /* JADX INFO: renamed from: a */
    public static Object m915a(Context context, String str, InterfaceC0197q interfaceC0197q) throws C0198r {
        try {
            return interfaceC0197q.mo914a(m917c(context).m45875d(str));
        } catch (Exception e10) {
            throw new C0198r(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Context m916b(Context context) throws C0198r {
        return m917c(context).m45874b();
    }

    /* JADX INFO: renamed from: c */
    public static DynamiteModule m917c(Context context) throws C0198r {
        try {
            return DynamiteModule.m45866e(context, DynamiteModule.f42406b, ModuleDescriptor.MODULE_ID);
        } catch (Exception e10) {
            throw new C0198r(e10);
        }
    }
}
