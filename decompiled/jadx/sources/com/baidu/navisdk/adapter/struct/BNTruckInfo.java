package com.baidu.navisdk.adapter.struct;

import android.text.TextUtils;
import com.baidu.navisdk.module.routepreference.C5263b;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class BNTruckInfo extends C5263b {
    private static final String TAG = "BNTruckInfo";
    private int axlesNumber;
    private float axlesWeight;
    private int emissionLimit;
    private float height;
    private float length;
    private float loadWeight;
    private String oilCost;
    private int plateType;
    private int powerType;
    private int truckType;
    private int truckUsage;
    private float weight;
    private float width;

    public static class Builder {
        private String plate = "";
        private int truckType = 0;
        private int truckUsage = 0;
        private int emissionLimit = 0;
        private int powerType = 0;
        private int plateType = 0;
        private float weight = LlmConfig.TEMPERATURE_MIN;
        private float length = LlmConfig.TEMPERATURE_MIN;
        private float width = LlmConfig.TEMPERATURE_MIN;
        private float height = LlmConfig.TEMPERATURE_MIN;
        private int axlesNumber = 0;
        private float axlesWeight = LlmConfig.TEMPERATURE_MIN;
        private String oilCost = "0";
        private float loadWeight = LlmConfig.TEMPERATURE_MIN;

        public Builder axlesNumber(int i10) {
            this.axlesNumber = i10;
            return this;
        }

        public Builder axlesWeight(float f10) {
            this.axlesWeight = f10;
            return this;
        }

        public BNTruckInfo build() {
            return new BNTruckInfo(this.plate, this.plateType, this.truckType, this.truckUsage, this.axlesNumber, this.height, this.width, this.weight, this.length, this.loadWeight, this.emissionLimit, this.axlesWeight, this.oilCost, this.powerType);
        }

        public Builder emissionLimit(int i10) {
            this.emissionLimit = i10;
            return this;
        }

        public Builder height(float f10) {
            this.height = f10;
            return this;
        }

        public Builder length(float f10) {
            this.length = f10;
            return this;
        }

        public Builder loadWeight(float f10) {
            this.loadWeight = f10;
            return this;
        }

        public Builder oilCost(String str) {
            this.oilCost = str;
            return this;
        }

        public Builder plate(String str) {
            this.plate = str;
            return this;
        }

        public Builder plateType(int i10) {
            this.plateType = i10;
            return this;
        }

        public Builder powerType(int i10) {
            this.powerType = i10;
            return this;
        }

        public Builder truckType(int i10) {
            this.truckType = i10;
            return this;
        }

        public Builder truckUsage(int i10) {
            this.truckUsage = i10;
            return this;
        }

        public Builder weight(float f10) {
            this.weight = f10;
            return this;
        }

        public Builder width(float f10) {
            this.width = f10;
            return this;
        }
    }

    private BNTruckInfo(String str, int i10, int i11, int i12, int i13, float f10, float f11, float f12, float f13, float f14, int i14, float f15, String str2, int i15) {
        this.truckType = 0;
        this.truckUsage = 0;
        this.emissionLimit = 0;
        this.powerType = 0;
        this.plateType = 0;
        this.weight = LlmConfig.TEMPERATURE_MIN;
        this.length = LlmConfig.TEMPERATURE_MIN;
        this.width = LlmConfig.TEMPERATURE_MIN;
        this.height = LlmConfig.TEMPERATURE_MIN;
        this.axlesNumber = 0;
        this.axlesWeight = LlmConfig.TEMPERATURE_MIN;
        this.oilCost = "0";
        this.loadWeight = LlmConfig.TEMPERATURE_MIN;
        setPlateInfo(str);
        this.plateType = i10;
        this.truckType = i11;
        this.truckUsage = i12;
        this.axlesNumber = i13;
        this.height = f10;
        this.width = f11;
        this.weight = f12;
        this.length = f13;
        this.loadWeight = f14;
        this.emissionLimit = i14;
        this.axlesWeight = f15;
        this.oilCost = str2;
        this.powerType = i15;
    }

    public void copy(BNTruckInfo bNTruckInfo) {
        if (bNTruckInfo == null) {
            return;
        }
        setPlateInfo(bNTruckInfo.getPlate());
        this.emissionLimit = bNTruckInfo.emissionLimit;
        this.plateType = bNTruckInfo.plateType;
        this.truckType = bNTruckInfo.truckType;
        this.truckUsage = bNTruckInfo.truckUsage;
        this.axlesNumber = bNTruckInfo.axlesNumber;
        this.height = bNTruckInfo.height;
        this.width = bNTruckInfo.width;
        this.weight = bNTruckInfo.weight;
        this.length = bNTruckInfo.length;
        this.loadWeight = bNTruckInfo.loadWeight;
        this.axlesWeight = bNTruckInfo.axlesWeight;
        this.oilCost = bNTruckInfo.oilCost;
        this.powerType = bNTruckInfo.powerType;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "copy: " + toString());
        }
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || BNTruckInfo.class != obj.getClass()) {
            return false;
        }
        BNTruckInfo bNTruckInfo = (BNTruckInfo) obj;
        if (getPlate() == null ? bNTruckInfo.getPlate() == null : getPlate().equals(bNTruckInfo.getPlate())) {
            return this.plateType == bNTruckInfo.plateType && this.truckType == bNTruckInfo.truckType && this.height == bNTruckInfo.height && this.width == bNTruckInfo.width && this.length == bNTruckInfo.length && this.weight == bNTruckInfo.weight && this.loadWeight == bNTruckInfo.loadWeight && this.oilCost.equals(bNTruckInfo.oilCost) && this.axlesWeight == bNTruckInfo.axlesWeight && this.axlesNumber == bNTruckInfo.axlesNumber && this.powerType == bNTruckInfo.powerType && this.emissionLimit == bNTruckInfo.emissionLimit && this.truckUsage == bNTruckInfo.truckUsage;
        }
        return false;
    }

    public int getAxlesNumber() {
        return this.axlesNumber;
    }

    public float getAxlesWeight() {
        return this.axlesWeight;
    }

    public int getEmissionLimit() {
        return this.emissionLimit;
    }

    public float getHeight() {
        return this.height;
    }

    public float getLength() {
        return this.length;
    }

    public float getLoadWeight() {
        return this.loadWeight;
    }

    public String getOilCost() {
        return this.oilCost;
    }

    public int getPlateType() {
        return this.plateType;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int getPowerType() {
        return this.powerType;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int getTruckType() {
        return this.truckType;
    }

    public int getTruckUsage() {
        return this.truckUsage;
    }

    public String getVehicleInfoJsonStr() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(VehicleConstant.PlateBundleKey.PLATE, getPlate());
            jSONObject.put(VehicleConstant.PlateBundleKey.PLATE_COLOR, this.plateType);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_TYPE, this.truckType);
            jSONObject.put(VehicleConstant.PlateBundleKey.AXLE_NUMBER, this.axlesNumber);
            jSONObject.put(VehicleConstant.PlateBundleKey.AXLE_WEIGHT, this.axlesWeight);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_TALL, this.height);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_WIDTH, this.width);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_HEIGHT, this.length);
            jSONObject.put(VehicleConstant.PlateBundleKey.TOTAL_WEIGHT, this.weight);
            jSONObject.put(VehicleConstant.PlateBundleKey.LOAD_WEIGHT, this.loadWeight);
            jSONObject.put(VehicleConstant.PlateBundleKey.OIL_COST, this.oilCost);
            jSONObject.put(VehicleConstant.PlateBundleKey.POWER_TYPE, this.powerType);
            jSONObject.put(VehicleConstant.PlateBundleKey.EMIS_LIMIT, this.emissionLimit);
            jSONObject.put(VehicleConstant.PlateBundleKey.TRUCK_EXT, this.truckUsage);
        } catch (JSONException e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException(TAG, e10);
                e10.printStackTrace();
            }
        }
        return jSONObject.toString();
    }

    public float getWeight() {
        return this.weight;
    }

    public float getWidth() {
        return this.width;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public int hashCode() {
        return ((((getPlate() != null ? getPlate().hashCode() : 0) * 31) + this.plateType) * 31) + this.truckType;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(getPlate()) || this.height == LlmConfig.TEMPERATURE_MIN || this.width == LlmConfig.TEMPERATURE_MIN || this.weight == LlmConfig.TEMPERATURE_MIN || this.length == LlmConfig.TEMPERATURE_MIN || this.axlesNumber == 0 || this.loadWeight == LlmConfig.TEMPERATURE_MIN) ? false : true;
    }

    @Override // com.baidu.navisdk.module.routepreference.C5263b
    public String toString() {
        return "BNTruckInfo{plate='" + getPlate() + ", plateType=" + this.plateType + ", truckType=" + this.truckType + ", axlesNumber=" + this.axlesNumber + ", loadWeight=" + this.loadWeight + ", weight=" + this.weight + ", length=" + this.length + ", width=" + this.width + ", length=" + this.height + ", axlesWeight=" + this.axlesWeight + ", oilCost=" + this.oilCost + ", emissionLimit=" + this.emissionLimit + ", powerType=" + this.powerType + '}';
    }
}
