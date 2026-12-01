package com.baidu.navisdk.cruiser.prefer;

import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.C7269i0;

/* JADX INFO: renamed from: com.baidu.navisdk.cruiser.prefer.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4648a {

    /* JADX INFO: renamed from: a */
    private final C7269i0 f22166a;

    /* JADX INFO: renamed from: com.baidu.navisdk.cruiser.prefer.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C4648a f22167a = new C4648a();
    }

    private C4648a() {
        this.f22166a = C7269i0.m38129a(C4665a.m20958c().m20959a());
    }

    /* JADX INFO: renamed from: g */
    public static C4648a m20841g() {
        return b.f22167a;
    }

    /* JADX INFO: renamed from: a */
    public int m20842a() {
        C7269i0 c7269i0 = this.f22166a;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a("cruise_map_mode", 1);
    }

    /* JADX INFO: renamed from: b */
    public int m20844b() {
        C7269i0 c7269i0 = this.f22166a;
        if (c7269i0 == null) {
            return 18;
        }
        return c7269i0.m38131a("sp_cruise_map_user_scale_level", 18);
    }

    /* JADX INFO: renamed from: c */
    public boolean m20845c() {
        C7269i0 c7269i0 = this.f22166a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("cruise_electron_eye", true);
    }

    /* JADX INFO: renamed from: d */
    public boolean m20846d() {
        C7269i0 c7269i0 = this.f22166a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("cruise_play_route_traffic", true);
    }

    /* JADX INFO: renamed from: e */
    public boolean m20847e() {
        C7269i0 c7269i0 = this.f22166a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("cruise_play_safety_note", true);
    }

    /* JADX INFO: renamed from: f */
    public boolean m20848f() {
        C7269i0 c7269i0 = this.f22166a;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("cruise_route_traffic", true);
    }

    /* JADX INFO: renamed from: a */
    public void m20843a(int i10) {
        C7269i0 c7269i0 = this.f22166a;
        if (c7269i0 != null) {
            c7269i0.m38141b("sp_cruise_map_user_scale_level", i10);
        }
    }
}
