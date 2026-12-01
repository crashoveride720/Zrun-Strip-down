package com.baidu.navisdk.module.routepreference;

import android.text.TextUtils;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;
import com.baidu.navisdk.util.common.C7269i0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5265d extends AbstractC5262a {

    /* JADX INFO: renamed from: d */
    private boolean f25718d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5265d f25719a = new C5265d();
    }

    private C5265d() {
        super("BNPreferenceControllerV2");
        this.f25718d = false;
    }

    /* JADX INFO: renamed from: i */
    public static C5265d m25064i() {
        return b.f25719a;
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: a */
    public int mo23480a(String str) {
        if (!C4820j.m21710e()) {
            return BNSettingManager.getPowerTypeFromLocal();
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return this.f25718d ? 1 : 0;
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: b */
    public int mo23481b() {
        return C7269i0.m38129a(C4665a.m20958c().m20959a()).m38131a("calc_preference", 1);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: c */
    public int mo23484c() {
        if (C4665a.m20958c().m20959a() == null) {
            return 3;
        }
        return BNSettingManager.getPrefRoutPlanMode();
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: d */
    public String mo23485d() {
        return C4814h.m21682a();
    }

    /* JADX INFO: renamed from: g */
    public void m25066g(int i10) {
        C7269i0.m38129a(C4665a.m20958c().m20959a()).m38141b("calc_preference", i10);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: d */
    public void mo23486d(int i10) {
        BNSettingManager.setLastRouteSearchMCarPrefer(i10);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: g */
    public boolean mo23487g() {
        return (BNSettingManager.getLastRouteSearchMCarPrefer() & 32) != 0;
    }

    /* JADX INFO: renamed from: b */
    public void m25065b(boolean z10) {
        BNSettingManager.setPlateLimitOpen(z10);
        m25043a(32, z10);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: a */
    public void mo25044a(boolean z10) {
        if (z10) {
            C4666b.m20982T();
            this.f25718d = C4666b.m20988Z();
        } else {
            this.f25718d = false;
        }
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: b */
    public C5263b mo23482b(int i10) {
        return C5276a.m25105b().m25114a(i10);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: a */
    public int mo23479a() {
        return BNSettingManager.getLastRouteSearchMCarPrefer();
    }
}
