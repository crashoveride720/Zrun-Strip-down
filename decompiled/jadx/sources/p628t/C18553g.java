package p628t;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import java.util.Set;
import p615s.C18268b0;
import p630t1.C18595i;
import p742y.C20286d0;

/* JADX INFO: renamed from: t.g */
/* JADX INFO: loaded from: classes.dex */
public final class C18553g {

    /* JADX INFO: renamed from: a */
    public final a f94347a;

    /* JADX INFO: renamed from: t.g$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        DynamicRangeProfiles mo89935a();

        /* JADX INFO: renamed from: b */
        Set<C20286d0> mo89936b(C20286d0 c20286d0);

        /* JADX INFO: renamed from: c */
        Set<C20286d0> mo89937c();
    }

    public C18553g(a aVar) {
        this.f94347a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static C18553g m89930a(C18268b0 c18268b0) {
        C18553g c18553gM89931e = Build.VERSION.SDK_INT >= 33 ? m89931e(C18552f.m89929a(c18268b0.m88811a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) : null;
        return c18553gM89931e == null ? C18555i.f94349a : c18553gM89931e;
    }

    /* JADX INFO: renamed from: e */
    public static C18553g m89931e(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        C18595i.m90010j(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new C18553g(new C18554h(dynamicRangeProfiles));
    }

    /* JADX INFO: renamed from: b */
    public Set<C20286d0> m89932b(C20286d0 c20286d0) {
        return this.f94347a.mo89936b(c20286d0);
    }

    /* JADX INFO: renamed from: c */
    public Set<C20286d0> m89933c() {
        return this.f94347a.mo89937c();
    }

    /* JADX INFO: renamed from: d */
    public DynamicRangeProfiles m89934d() {
        C18595i.m90010j(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f94347a.mo89935a();
    }
}
