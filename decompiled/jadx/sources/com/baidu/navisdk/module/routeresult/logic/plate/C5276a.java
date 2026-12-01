package com.baidu.navisdk.module.routeresult.logic.plate;

import android.os.Bundle;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.routepreference.C5269g;
import com.baidu.navisdk.module.routepreference.C5270h;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresult.logic.plate.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5276a {

    /* JADX INFO: renamed from: a */
    private final C5269g f25770a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresult.logic.plate.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5276a f25771a = new C5276a();
    }

    private C5276a() {
        this.f25770a = new C5269g();
    }

    /* JADX INFO: renamed from: c */
    private void m25106c(int i10) {
        this.f25770a.f25727a = BNSettingManager.getEngPassportIds();
        this.f25770a.f25730d = BNSettingManager.getEngEtcClass();
        this.f25770a.f25731e = BNSettingManager.getEngEtcColor();
        this.f25770a.isEtc = BNSettingManager.getEngIsEtc();
        this.f25770a.f25734h = BNSettingManager.getEngBrandId();
        this.f25770a.f25735i = BNSettingManager.getIsNewEnergyCar();
        this.f25770a.f25741o = BNSettingManager.getNewEnergyCarExt();
        this.f25770a.f25737k = BNSettingManager.getNewEnergyBrand();
        this.f25770a.f25738l = BNSettingManager.getNewEnergyBrandModel();
        this.f25770a.f25739m = BNSettingManager.getNewEnergyBrandName();
        this.f25770a.f25740n = BNSettingManager.getEngCarIcon();
        C5269g c5269g = this.f25770a;
        c5269g.f25729c = i10;
        c5269g.m25071a(C5270h.m25073a(c5269g.f25737k, c5269g.f25741o));
        this.f25770a.setPlateInfo(BNSettingManager.getEnergyDefaultPlate(), i10);
    }

    /* JADX INFO: renamed from: d */
    private void m25107d(int i10) {
        this.f25770a.f25727a = BNSettingManager.getCarPassportIds();
        this.f25770a.f25730d = BNSettingManager.getEtcClass();
        this.f25770a.f25731e = BNSettingManager.getEtcColor();
        this.f25770a.isEtc = BNSettingManager.getIsEtc();
        this.f25770a.f25732f = BNSettingManager.getIsPickUp();
        this.f25770a.f25734h = BNSettingManager.getBrandId();
        this.f25770a.f25740n = BNSettingManager.getCarIcon();
        String strM21682a = C4814h.m21682a();
        C5269g c5269g = this.f25770a;
        c5269g.f25729c = i10;
        c5269g.setPlateInfo(strM21682a, i10);
    }

    /* JADX INFO: renamed from: e */
    private void m25108e(int i10) {
        if (i10 == 1) {
            m25106c(i10);
        } else {
            m25107d(i10);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m25109f(int i10) {
        BNSettingManager.setEngEtcClass(this.f25770a.f25730d);
        BNSettingManager.setEngEtcColor(this.f25770a.f25731e);
        BNSettingManager.setEngIsEtc(this.f25770a.isEtc);
        BNSettingManager.setEngBrandId(this.f25770a.f25734h);
        BNSettingManager.setIsNewEnergyCar(this.f25770a.f25735i);
        BNSettingManager.setNewEnergyBrand(this.f25770a.f25737k);
        BNSettingManager.setNewEnergyBrandModel(this.f25770a.f25738l);
        BNSettingManager.setNewEnergyBrandName(this.f25770a.f25739m);
        BNSettingManager.setEngCarIcon(this.f25770a.f25736j);
        BNSettingManager.setNewEnergyCarExt(this.f25770a.f25741o);
        BNSettingManager.setEngPassportIds(this.f25770a.f25727a);
        BNSettingManager.setEnergyDefaultPlate(this.f25770a.getPlate(i10));
    }

    /* JADX INFO: renamed from: g */
    private void m25110g(int i10) {
        BNSettingManager.setEtcClass(this.f25770a.f25730d);
        BNSettingManager.setEtcColor(this.f25770a.f25731e);
        BNSettingManager.setIsEtc(this.f25770a.isEtc);
        BNSettingManager.setIsPickUp(this.f25770a.f25732f);
        BNSettingManager.setBrandId(this.f25770a.f25734h);
        BNSettingManager.setCarIcon(this.f25770a.f25736j);
        BNSettingManager.setCarPassportIds(this.f25770a.f25727a);
        BNSettingManager.setCarPlateToLocal(this.f25770a.getPlate(i10));
    }

    /* JADX INFO: renamed from: h */
    private void m25111h(int i10) {
        if (i10 == 1) {
            m25109f(i10);
        } else {
            m25110g(i10);
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m25112i(int i10) {
        Bundle bundleM20966D = i10 == 1 ? C4666b.m20966D() : C4666b.m21073j();
        EnumC7268i enumC7268i = EnumC7268i.CAR_PLATE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarPlateManager", "syncPlateFromCarOwner: " + bundleM20966D + "，" + i10);
        }
        if (bundleM20966D == null) {
            m25108e(i10);
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("CarPlateManager", "get carnum form local");
            }
            return true;
        }
        C5269g c5269g = new C5269g();
        c5269g.m25070a(bundleM20966D, i10);
        if (!c5269g.equals(this.f25770a)) {
            this.f25770a.m25070a(bundleM20966D, i10);
            m25111h(i10);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public C5269g m25114a(int i10) {
        m25112i(i10);
        return this.f25770a.m99653clone();
    }

    /* JADX INFO: renamed from: b */
    public C5269g m25115b(int i10) {
        m25112i(i10);
        return this.f25770a;
    }

    /* JADX INFO: renamed from: b */
    public static C5276a m25105b() {
        return b.f25771a;
    }

    /* JADX INFO: renamed from: a */
    public C5269g m25113a() {
        m25112i(0);
        return this.f25770a;
    }
}
