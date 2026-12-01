package com.baidu.navisdk.module.routepreference;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.navisdk.adapter.struct.VehicleConstant;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.g */
/* JADX INFO: loaded from: classes2.dex */
public class C5269g extends C5263b implements Parcelable {

    /* JADX INFO: renamed from: a */
    public String f25727a = "";

    /* JADX INFO: renamed from: b */
    public int f25728b = 0;

    /* JADX INFO: renamed from: c */
    public int f25729c = 0;

    /* JADX INFO: renamed from: d */
    public int f25730d = -1;

    /* JADX INFO: renamed from: e */
    public int f25731e = -1;

    /* JADX INFO: renamed from: f */
    public int f25732f = 0;

    /* JADX INFO: renamed from: g */
    public int f25733g = 0;

    /* JADX INFO: renamed from: h */
    public int f25734h = 0;

    /* JADX INFO: renamed from: i */
    public int f25735i = 0;

    /* JADX INFO: renamed from: j */
    public String f25736j = "";

    /* JADX INFO: renamed from: k */
    public String f25737k = "";

    /* JADX INFO: renamed from: l */
    public String f25738l = "";

    /* JADX INFO: renamed from: m */
    public String f25739m = "";

    /* JADX INFO: renamed from: n */
    public String f25740n = "";

    /* JADX INFO: renamed from: o */
    public String f25741o = "";

    /* JADX INFO: renamed from: p */
    private C5270h f25742p = new C5270h();

    /* JADX INFO: renamed from: a */
    public void m25070a(Bundle bundle, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.CAR_PLATE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarPlateModel", "updateCarPlate :" + bundle.toString());
        }
        String string = bundle.getString(VehicleConstant.PlateBundleKey.PLATE, null);
        int i11 = bundle.getInt("etcClass", -1);
        int i12 = bundle.getInt("etcColor", -1);
        int i13 = bundle.getInt("isEtc", -1);
        int i14 = bundle.getInt("ext_tag", 0);
        int i15 = bundle.getInt("carType", 0);
        this.f25727a = bundle.getString("pass_ids", "");
        this.f25728b = i15;
        this.f25730d = i11;
        this.f25731e = i12;
        this.isEtc = i13;
        this.f25732f = i14;
        this.f25736j = bundle.getString("icon", "");
        this.f25737k = bundle.getString("brand", "");
        this.f25738l = bundle.getString("brandModel", "");
        this.f25739m = bundle.getString("brandName", "");
        this.f25740n = bundle.getString("carIcon", "");
        this.f25734h = bundle.getInt("brandId", 0);
        this.f25733g = bundle.getInt("brandModelId", 0);
        this.f25735i = bundle.getInt("newEnergyTag", 0);
        String string2 = bundle.getString("newEnergyExt", "");
        this.f25741o = string2;
        this.f25742p = C5270h.m25073a(this.f25737k, string2);
        this.f25729c = i10;
        setPlateInfo(string, i10);
        parseBaseParam(bundle);
    }

    /* JADX INFO: renamed from: b */
    public int m25072b() {
        return BNSettingManager.getNewEnergyRemainMileage();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C5269g m99653clone() {
        C5269g c5269g = new C5269g();
        c5269g.f25727a = this.f25727a;
        c5269g.isEtc = this.isEtc;
        c5269g.f25732f = this.f25732f;
        c5269g.f25728b = this.f25728b;
        c5269g.f25730d = this.f25730d;
        c5269g.f25731e = this.f25731e;
        c5269g.f25736j = this.f25736j;
        c5269g.f25737k = this.f25737k;
        c5269g.f25738l = this.f25738l;
        c5269g.f25739m = this.f25739m;
        c5269g.f25740n = this.f25740n;
        c5269g.f25735i = this.f25735i;
        c5269g.f25734h = this.f25734h;
        c5269g.f25733g = this.f25733g;
        c5269g.f25741o = this.f25741o;
        C5270h c5270h = this.f25742p;
        c5269g.f25742p = c5270h == null ? new C5270h() : c5270h.m99654clone();
        c5269g.setPlateInfo(getPlate(this.f25729c), this.f25729c);
        clone(c5269g);
        return c5269g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        C5269g c5269g = (C5269g) obj;
        if (this.isEtc == c5269g.isEtc && this.f25732f == c5269g.f25732f && this.f25731e == c5269g.f25731e && this.f25730d == c5269g.f25730d && this.f25728b == c5269g.f25728b && this.f25735i == c5269g.f25735i && this.f25739m.equals(c5269g.f25739m) && this.f25734h == c5269g.f25734h && this.f25737k.equals(c5269g.f25737k) && this.f25738l.equals(c5269g.f25738l) && this.f25736j.equals(c5269g.f25736j) && this.f25741o.equals(c5269g.f25741o) && this.f25735i == c5269g.f25735i && this.f25742p.equals(c5269g.f25742p) && TextUtils.equals(this.areaPlate, c5269g.areaPlate)) {
            return !isPassportChanged(this.f25727a, c5269g.f25727a);
        }
        return false;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int getExtTag() {
        return this.f25732f;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public String getIcon() {
        return this.f25736j;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public Bundle[] getPassportIds() {
        return parsePassportIds(this.f25727a);
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int getPowerType() {
        return this.f25728b;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public String toString() {
        return "CarPlateModel{plateModel='" + super.toString() + ", mPassportIds='" + this.f25727a + "', mCarType=" + this.f25728b + ", mCutCarType=" + this.f25729c + ", mEtcClass=" + this.f25730d + ", mEtcColor=" + this.f25731e + ", isEtc=" + this.isEtc + ", isPickUp=" + this.f25732f + ", brandId=" + this.f25734h + ", brandModelId=" + this.f25733g + ", newEnergyTag=" + this.f25735i + ", icon='" + this.f25736j + "', brand='" + this.f25737k + "', brandModel='" + this.f25738l + "', brandName='" + this.f25739m + "', carIcon='" + this.f25740n + "', newEnergyExt='" + this.f25741o + "', chargingPrefer=" + this.f25742p + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f25728b);
        parcel.writeInt(this.isEtc);
        parcel.writeInt(this.f25732f);
        parcel.writeInt(this.f25734h);
        parcel.writeInt(this.f25733g);
        parcel.writeInt(this.f25735i);
        parcel.writeString(this.areaPlate);
        parcel.writeString(this.f25736j);
        parcel.writeString(this.f25737k);
        parcel.writeString(this.f25738l);
        parcel.writeString(this.f25739m);
        parcel.writeString(this.f25740n);
        parcel.writeString(this.f25741o);
    }

    /* JADX INFO: renamed from: a */
    public C5270h m25069a() {
        return this.f25742p;
    }

    /* JADX INFO: renamed from: a */
    public void m25071a(C5270h c5270h) {
        this.f25742p = c5270h;
    }
}
