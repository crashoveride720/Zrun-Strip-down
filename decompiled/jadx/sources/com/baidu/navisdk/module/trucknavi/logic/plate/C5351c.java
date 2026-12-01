package com.baidu.navisdk.module.trucknavi.logic.plate;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.navisdk.adapter.struct.VehicleConstant;
import com.baidu.navisdk.module.routepreference.C5263b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.logic.plate.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5351c extends C5263b implements Parcelable {
    public static final Parcelable.Creator<C5351c> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public int f26152a;

    /* JADX INFO: renamed from: b */
    public int f26153b;

    /* JADX INFO: renamed from: c */
    public int f26154c;

    /* JADX INFO: renamed from: d */
    public int f26155d;

    /* JADX INFO: renamed from: e */
    public float f26156e;

    /* JADX INFO: renamed from: f */
    public float f26157f;

    /* JADX INFO: renamed from: g */
    public float f26158g;

    /* JADX INFO: renamed from: h */
    public float f26159h;

    /* JADX INFO: renamed from: i */
    public float f26160i;

    /* JADX INFO: renamed from: j */
    public int f26161j;

    /* JADX INFO: renamed from: k */
    public float f26162k;

    /* JADX INFO: renamed from: l */
    public String f26163l;

    /* JADX INFO: renamed from: m */
    private float f26164m;

    /* JADX INFO: renamed from: n */
    private float f26165n;

    /* JADX INFO: renamed from: o */
    private int f26166o;

    /* JADX INFO: renamed from: p */
    public int f26167p;

    /* JADX INFO: renamed from: q */
    public String f26168q;

    /* JADX INFO: renamed from: r */
    public String f26169r;

    public C5351c(Parcel parcel) {
        this.f26152a = 0;
        this.f26153b = 0;
        this.f26154c = 0;
        this.f26155d = 0;
        this.f26156e = LlmConfig.TEMPERATURE_MIN;
        this.f26157f = LlmConfig.TEMPERATURE_MIN;
        this.f26158g = LlmConfig.TEMPERATURE_MIN;
        this.f26159h = LlmConfig.TEMPERATURE_MIN;
        this.f26160i = LlmConfig.TEMPERATURE_MIN;
        this.f26161j = 0;
        this.f26162k = LlmConfig.TEMPERATURE_MIN;
        this.f26163l = "0";
        this.f26164m = LlmConfig.TEMPERATURE_MIN;
        this.f26165n = LlmConfig.TEMPERATURE_MIN;
        this.f26166o = 0;
        this.f26167p = 0;
        this.f26168q = "0";
        this.f26169r = "";
        this.f26152a = parcel.readInt();
        this.f26153b = parcel.readInt();
        this.f26154c = parcel.readInt();
        this.f26155d = parcel.readInt();
        this.f26156e = parcel.readFloat();
        this.f26157f = parcel.readFloat();
        this.f26158g = parcel.readFloat();
        this.f26159h = parcel.readFloat();
        this.f26160i = parcel.readFloat();
        this.f26163l = parcel.readString();
        this.f26161j = parcel.readInt();
        this.f26162k = parcel.readFloat();
        this.f26164m = parcel.readFloat();
        this.f26165n = parcel.readFloat();
        this.f26166o = parcel.readInt();
        this.f26167p = parcel.readInt();
        this.f26168q = parcel.readString();
        this.f26169r = parcel.readString();
        this.isEtc = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    public void m25545a(Bundle bundle) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("TruckPlateModel", "parseBundle: " + bundle);
        }
        if (bundle == null || !bundle.containsKey(VehicleConstant.PlateBundleKey.PLATE)) {
            return;
        }
        setPlateInfo(bundle.getString(VehicleConstant.PlateBundleKey.PLATE, ""));
        this.f26155d = bundle.getInt(VehicleConstant.PlateBundleKey.PLATE_COLOR, 0);
        this.f26152a = bundle.getInt(VehicleConstant.PlateBundleKey.TRUCK_TYPE, 0);
        this.f26161j = bundle.getInt(VehicleConstant.PlateBundleKey.AXLE_NUMBER, 0);
        this.f26160i = bundle.getFloat(VehicleConstant.PlateBundleKey.AXLE_WEIGHT, LlmConfig.TEMPERATURE_MIN);
        this.f26159h = bundle.getFloat(VehicleConstant.PlateBundleKey.TRUCK_TALL, LlmConfig.TEMPERATURE_MIN);
        this.f26158g = bundle.getFloat(VehicleConstant.PlateBundleKey.TRUCK_WIDTH, LlmConfig.TEMPERATURE_MIN);
        this.f26157f = bundle.getFloat(VehicleConstant.PlateBundleKey.TRUCK_HEIGHT, LlmConfig.TEMPERATURE_MIN);
        this.f26156e = bundle.getFloat(VehicleConstant.PlateBundleKey.TOTAL_WEIGHT, LlmConfig.TEMPERATURE_MIN);
        this.f26162k = bundle.getFloat(VehicleConstant.PlateBundleKey.LOAD_WEIGHT, LlmConfig.TEMPERATURE_MIN);
        this.f26163l = bundle.getInt(VehicleConstant.PlateBundleKey.OIL_COST, 0) + "";
        this.f26154c = bundle.getInt(VehicleConstant.PlateBundleKey.POWER_TYPE, 0);
        this.f26153b = bundle.getInt(VehicleConstant.PlateBundleKey.EMIS_LIMIT, 0);
        this.f26167p = bundle.getInt("isTrailer", 0);
        this.f26168q = bundle.getString(VehicleConstant.PlateBundleKey.TRUCK_EXT, "0");
        this.f26169r = bundle.getString("pass_ids", "");
        this.isEtc = bundle.getInt("isEtc", -1);
    }

    /* JADX INFO: renamed from: b */
    public float m25548b() {
        EnumC7268i enumC7268i = EnumC7268i.CAR_PLATE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TruckPlateModel", "getTempTall --> tempWeight = " + this.f26165n + ", weight = " + this.f26156e);
        }
        float f10 = this.f26165n;
        return f10 <= LlmConfig.TEMPERATURE_MIN ? this.f26156e : f10;
    }

    /* JADX INFO: renamed from: c */
    public int m25549c() {
        return this.f26166o;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C5351c m99655clone() {
        return new C5351c(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5351c.class == obj.getClass()) {
            C5351c c5351c = (C5351c) obj;
            if (getPlate() == null ? c5351c.getPlate() != null : !getPlate().equals(c5351c.getPlate())) {
                return false;
            }
            if (this.f26155d == c5351c.f26155d && this.f26152a == c5351c.f26152a && this.f26159h == c5351c.f26159h && this.f26158g == c5351c.f26158g && this.f26157f == c5351c.f26157f && this.f26156e == c5351c.f26156e && this.f26162k == c5351c.f26162k && this.f26163l.equals(c5351c.f26163l) && this.f26160i == c5351c.f26160i && this.f26161j == c5351c.f26161j && this.f26154c == c5351c.f26154c && this.f26167p == c5351c.f26167p && this.isEtc == c5351c.isEtc && this.f26168q.equals(c5351c.f26168q) && !isPassportChanged(this.f26169r, c5351c.f26169r) && this.f26153b == c5351c.f26153b) {
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public Bundle[] getPassportIds() {
        return parsePassportIds(this.f26169r);
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int getPowerType() {
        return this.f26154c;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int getTruckType() {
        return this.f26152a;
    }

    public String getVehicleInfoJsonStr() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(VehicleConstant.PlateBundleKey.PLATE, getPlate());
            jSONObject.put(VehicleConstant.PlateBundleKey.PLATE_COLOR, this.f26155d);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_TYPE, this.f26152a);
            jSONObject.put(VehicleConstant.PlateBundleKey.AXLE_NUMBER, this.f26161j);
            jSONObject.put(VehicleConstant.PlateBundleKey.AXLE_WEIGHT, this.f26160i);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_TALL, this.f26159h);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_WIDTH, this.f26158g);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_HEIGHT, this.f26157f);
            jSONObject.put(VehicleConstant.PlateBundleKey.TOTAL_WEIGHT, this.f26156e);
            jSONObject.put(VehicleConstant.PlateBundleKey.LOAD_WEIGHT, this.f26162k);
            jSONObject.put(VehicleConstant.PlateBundleKey.OIL_COST, this.f26163l);
            jSONObject.put(VehicleConstant.PlateBundleKey.POWER_TYPE, this.f26154c);
            jSONObject.put(VehicleConstant.PlateBundleKey.EMIS_LIMIT, this.f26153b);
            jSONObject.put("isTrailer", this.f26167p);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_EXT, this.f26168q);
            jSONObject.put("pass_ids", this.f26169r);
            jSONObject.put("isEtc", this.isEtc);
        } catch (JSONException e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("TruckPlateModel", e10);
                e10.printStackTrace();
            }
        }
        return jSONObject.toString();
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int hashCode() {
        return ((((getPlate() != null ? getPlate().hashCode() : 0) * 31) + this.f26155d) * 31) + this.f26152a;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public String toString() {
        return "TruckPlateModel{plate='" + getPlate() + ", plateType=" + this.f26155d + ", truckType=" + this.f26152a + ", axlesNumber=" + this.f26161j + ", loadWeight=" + this.f26162k + ", weight=" + this.f26156e + ", height=" + this.f26157f + ", width=" + this.f26158g + ", tall=" + this.f26159h + ", tempTall=" + this.f26164m + ", axlesWeight=" + this.f26160i + ", oilCost=" + this.f26163l + ", emisLimit=" + this.f26153b + ", powerType=" + this.f26154c + ", isEtc=" + this.isEtc + ", trunkExt=" + this.f26168q + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f26152a);
        parcel.writeInt(this.f26153b);
        parcel.writeInt(this.f26154c);
        parcel.writeInt(this.f26155d);
        parcel.writeFloat(this.f26156e);
        parcel.writeFloat(this.f26157f);
        parcel.writeFloat(this.f26158g);
        parcel.writeFloat(this.f26159h);
        parcel.writeFloat(this.f26160i);
        parcel.writeString(this.f26163l);
        parcel.writeInt(this.f26161j);
        parcel.writeFloat(this.f26162k);
        parcel.writeFloat(this.f26164m);
        parcel.writeFloat(this.f26165n);
        parcel.writeInt(this.f26166o);
        parcel.writeInt(this.f26167p);
        parcel.writeString(this.f26168q);
        parcel.writeString(this.f26169r);
        parcel.writeInt(this.isEtc);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.logic.plate.c$a */
    public class a implements Parcelable.Creator<C5351c> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C5351c createFromParcel(Parcel parcel) {
            return new C5351c(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C5351c[] newArray(int i10) {
            return new C5351c[i10];
        }
    }

    public C5351c(Bundle bundle) {
        this.f26152a = 0;
        this.f26153b = 0;
        this.f26154c = 0;
        this.f26155d = 0;
        this.f26156e = LlmConfig.TEMPERATURE_MIN;
        this.f26157f = LlmConfig.TEMPERATURE_MIN;
        this.f26158g = LlmConfig.TEMPERATURE_MIN;
        this.f26159h = LlmConfig.TEMPERATURE_MIN;
        this.f26160i = LlmConfig.TEMPERATURE_MIN;
        this.f26161j = 0;
        this.f26162k = LlmConfig.TEMPERATURE_MIN;
        this.f26163l = "0";
        this.f26164m = LlmConfig.TEMPERATURE_MIN;
        this.f26165n = LlmConfig.TEMPERATURE_MIN;
        this.f26166o = 0;
        this.f26167p = 0;
        this.f26168q = "0";
        this.f26169r = "";
        m25545a(bundle);
    }

    public C5351c(C5351c c5351c) {
        this.f26152a = 0;
        this.f26153b = 0;
        this.f26154c = 0;
        this.f26155d = 0;
        this.f26156e = LlmConfig.TEMPERATURE_MIN;
        this.f26157f = LlmConfig.TEMPERATURE_MIN;
        this.f26158g = LlmConfig.TEMPERATURE_MIN;
        this.f26159h = LlmConfig.TEMPERATURE_MIN;
        this.f26160i = LlmConfig.TEMPERATURE_MIN;
        this.f26161j = 0;
        this.f26162k = LlmConfig.TEMPERATURE_MIN;
        this.f26163l = "0";
        this.f26164m = LlmConfig.TEMPERATURE_MIN;
        this.f26165n = LlmConfig.TEMPERATURE_MIN;
        this.f26166o = 0;
        this.f26167p = 0;
        this.f26168q = "0";
        this.f26169r = "";
        if (c5351c == null) {
            return;
        }
        setPlateInfo(c5351c.getPlate());
        this.f26155d = c5351c.f26155d;
        this.f26152a = c5351c.f26152a;
        this.f26161j = c5351c.f26161j;
        this.f26159h = c5351c.f26159h;
        this.f26158g = c5351c.f26158g;
        this.f26156e = c5351c.f26156e;
        this.f26157f = c5351c.f26157f;
        this.f26162k = c5351c.f26162k;
        this.f26153b = c5351c.f26153b;
        this.f26160i = c5351c.f26160i;
        this.f26163l = c5351c.f26163l;
        this.f26154c = c5351c.f26154c;
        this.f26167p = c5351c.f26167p;
        this.f26168q = c5351c.f26168q;
        this.f26169r = c5351c.f26169r;
        this.isEtc = c5351c.isEtc;
    }

    /* JADX INFO: renamed from: a */
    public void m25546a(C5351c c5351c) {
        if (c5351c == null) {
            return;
        }
        setPlateInfo(c5351c.getPlate());
        this.f26153b = c5351c.f26153b;
        this.f26155d = c5351c.f26155d;
        this.f26152a = c5351c.f26152a;
        this.f26161j = c5351c.f26161j;
        this.f26159h = c5351c.f26159h;
        this.f26158g = c5351c.f26158g;
        this.f26156e = c5351c.f26156e;
        this.f26157f = c5351c.f26157f;
        this.f26162k = c5351c.f26162k;
        this.f26160i = c5351c.f26160i;
        this.f26163l = c5351c.f26163l;
        this.f26154c = c5351c.f26154c;
        this.f26167p = c5351c.f26167p;
        this.f26168q = c5351c.f26168q;
        this.f26169r = c5351c.f26169r;
        this.isEtc = c5351c.isEtc;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("TruckPlateModel", "copy: " + this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25544a(int i10) {
        this.f26166o = i10;
    }

    /* JADX INFO: renamed from: a */
    public float m25543a() {
        EnumC7268i enumC7268i = EnumC7268i.CAR_PLATE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TruckPlateModel", "getTempTall --> tempTall = " + this.f26164m + ", tall = " + this.f26159h);
        }
        float f10 = this.f26164m;
        return f10 <= LlmConfig.TEMPERATURE_MIN ? this.f26159h : f10;
    }

    public C5351c() {
        this.f26152a = 0;
        this.f26153b = 0;
        this.f26154c = 0;
        this.f26155d = 0;
        this.f26156e = LlmConfig.TEMPERATURE_MIN;
        this.f26157f = LlmConfig.TEMPERATURE_MIN;
        this.f26158g = LlmConfig.TEMPERATURE_MIN;
        this.f26159h = LlmConfig.TEMPERATURE_MIN;
        this.f26160i = LlmConfig.TEMPERATURE_MIN;
        this.f26161j = 0;
        this.f26162k = LlmConfig.TEMPERATURE_MIN;
        this.f26163l = "0";
        this.f26164m = LlmConfig.TEMPERATURE_MIN;
        this.f26165n = LlmConfig.TEMPERATURE_MIN;
        this.f26166o = 0;
        this.f26167p = 0;
        this.f26168q = "0";
        this.f26169r = "";
    }

    /* JADX INFO: renamed from: a */
    public void m25547a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setPlateInfo(jSONObject.optString(VehicleConstant.PlateBundleKey.PLATE, ""));
            this.f26155d = jSONObject.optInt(VehicleConstant.PlateBundleKey.PLATE_COLOR, 0);
            this.f26152a = jSONObject.optInt(VehicleConstant.PlateBundleKey.TRUCK_TYPE, 0);
            this.f26161j = jSONObject.optInt(VehicleConstant.PlateBundleKey.AXLE_NUMBER, 0);
            this.f26160i = (float) jSONObject.optDouble(VehicleConstant.PlateBundleKey.AXLE_WEIGHT, 0.0d);
            this.f26159h = (float) jSONObject.optDouble(VehicleConstant.PlateBundleKey.TRUCK_TALL, 0.0d);
            this.f26158g = (float) jSONObject.optDouble(VehicleConstant.PlateBundleKey.TRUCK_WIDTH, 0.0d);
            this.f26157f = (float) jSONObject.optDouble(VehicleConstant.PlateBundleKey.TRUCK_HEIGHT, 0.0d);
            this.f26156e = (float) jSONObject.optDouble(VehicleConstant.PlateBundleKey.TOTAL_WEIGHT, 0.0d);
            this.f26162k = (float) jSONObject.optDouble(VehicleConstant.PlateBundleKey.LOAD_WEIGHT, 0.0d);
            this.f26163l = jSONObject.optInt(VehicleConstant.PlateBundleKey.OIL_COST, 0) + "";
            this.f26154c = jSONObject.optInt(VehicleConstant.PlateBundleKey.POWER_TYPE, 0);
            this.f26153b = jSONObject.optInt(VehicleConstant.PlateBundleKey.EMIS_LIMIT, 0);
            this.f26167p = jSONObject.optInt("isTrailer", 0);
            this.f26168q = jSONObject.optString(VehicleConstant.PlateBundleKey.TRUCK_EXT, "0");
            this.f26169r = jSONObject.optString("pass_ids", "");
            this.isEtc = jSONObject.optInt("isEtc", -1);
        } catch (JSONException e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("TruckPlateModel", e10);
                e10.printStackTrace();
            }
        }
    }
}
