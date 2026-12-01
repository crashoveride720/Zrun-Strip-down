package com.baidu.navisdk.module.motorbike.logic.plate;

import android.os.Bundle;
import com.baidu.navisdk.adapter.struct.VehicleConstant;
import com.baidu.navisdk.module.routepreference.C5263b;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.Objects;

/* JADX INFO: renamed from: com.baidu.navisdk.module.motorbike.logic.plate.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5113c extends C5263b {

    /* JADX INFO: renamed from: a */
    public int f24638a;

    /* JADX INFO: renamed from: b */
    public int f24639b;

    /* JADX INFO: renamed from: c */
    public String f24640c;

    public C5113c(Bundle bundle) {
        m23497a(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m23497a(Bundle bundle) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MotorPlateModel", "parseBundle: " + bundle);
        }
        if (bundle == null || !bundle.containsKey(VehicleConstant.PlateBundleKey.PLATE)) {
            return;
        }
        String string = bundle.getString(VehicleConstant.PlateBundleKey.PLATE, "");
        int i10 = bundle.getInt("plateType", 0);
        setPlateInfo(string);
        this.f24638a = i10;
        this.f24639b = bundle.getInt("motorType", 0);
        this.f24640c = bundle.getString("displacement", "");
        this.isEtc = bundle.getInt("isEtc", -1);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MotorPlateModel", "parseBundle: " + toString());
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C5113c m99652clone() {
        C5113c c5113c = new C5113c();
        c5113c.setPlateInfo(getPlate());
        c5113c.f24638a = this.f24638a;
        c5113c.f24640c = this.f24640c;
        c5113c.f24639b = this.f24639b;
        c5113c.isEtc = this.isEtc;
        return c5113c;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5113c.class != obj.getClass()) {
            return false;
        }
        C5113c c5113c = (C5113c) obj;
        if (this.f24638a != c5113c.f24638a || this.f24639b != c5113c.f24639b || this.isEtc != c5113c.isEtc) {
            return false;
        }
        if (getPlate() == null ? c5113c.getPlate() == null : getPlate().equals(c5113c.getPlate())) {
            return Objects.equals(this.f24640c, c5113c.f24640c);
        }
        return false;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int getPowerType() {
        return this.f24639b;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int hashCode() {
        int iHashCode = (((getPlate() != null ? getPlate().hashCode() : 0) * 31) + this.f24638a) * 31;
        String str = this.f24640c;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f24639b;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public String toString() {
        return "MotorPlateModel{plate='" + getPlate() + "', plateType=" + this.f24638a + ", carCC=" + this.f24640c + ", truckType=" + this.f24639b + ", isEtc=" + this.isEtc + '}';
    }

    public C5113c() {
    }

    /* JADX INFO: renamed from: a */
    public void m23498a(C5113c c5113c) {
        if (c5113c == null) {
            return;
        }
        setPlateInfo(c5113c.getPlate());
        this.f24638a = c5113c.f24638a;
        this.f24640c = c5113c.f24640c;
        this.f24639b = c5113c.f24639b;
        this.isEtc = c5113c.isEtc;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MotorPlateModel", "copy: " + toString());
        }
    }
}
