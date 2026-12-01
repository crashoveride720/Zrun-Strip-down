package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class SensorInfo implements IHealthSettingToAttr {
    private int flag;
    private final Sensor step = new Sensor(0, 1);
    private final Sensor heartRate = new Sensor(2, 3);
    private final Sensor bloodOxygen = new Sensor(4, 5);
    private final Sensor altitudePressure = new Sensor(6, 7);

    public SensorInfo(int i10) {
        this.flag = i10;
    }

    public static /* synthetic */ int access$072(SensorInfo sensorInfo, int i10) {
        int i11 = i10 & sensorInfo.flag;
        sensorInfo.flag = i11;
        return i11;
    }

    public static /* synthetic */ int access$076(SensorInfo sensorInfo, int i10) {
        int i11 = i10 | sensorInfo.flag;
        sensorInfo.flag = i11;
        return i11;
    }

    public SensorInfo copy() {
        return new SensorInfo(this.flag);
    }

    public Sensor getAltitudePressureSensor() {
        return this.altitudePressure;
    }

    public Sensor getBloodOxygenSensor() {
        return this.bloodOxygen;
    }

    public Sensor getHeartRateSensor() {
        return this.heartRate;
    }

    public Sensor getStepSensor() {
        return this.step;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public int getType() {
        return 1;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public AttrBean toAttr() {
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) getType());
        attrBean.setAttrData(CHexConver.shortToBigBytes((short) this.flag));
        return attrBean;
    }

    public String toString() {
        return "SensorInfo{flag=" + this.flag + ", step=" + this.step + ", heartRate=" + this.heartRate + ", bloodOxygen=" + this.bloodOxygen + ", altitudePressure=" + this.altitudePressure + '}';
    }

    public class Sensor {
        private final int enablePos;
        private final int recordEnablePos;

        public Sensor(int i10, int i11) {
            this.enablePos = i10;
            this.recordEnablePos = i11;
        }

        public boolean isEnable() {
            return ((SensorInfo.this.flag >> this.enablePos) & 1) == 1;
        }

        public boolean isRecordEnable() {
            return isEnable() && ((SensorInfo.this.flag >> this.recordEnablePos) & 1) == 1;
        }

        public void setEnable(boolean z10) {
            if (z10) {
                SensorInfo.access$076(SensorInfo.this, 1 << this.enablePos);
            } else {
                SensorInfo.access$072(SensorInfo.this, ~(1 << this.enablePos));
            }
        }

        public void setRecordEnable(boolean z10) {
            if (z10) {
                SensorInfo.access$076(SensorInfo.this, 1 << this.recordEnablePos);
            } else {
                SensorInfo.access$072(SensorInfo.this, ~(1 << this.recordEnablePos));
            }
        }

        public String toString() {
            return "Sensor{enablePos=" + this.enablePos + ", recordEnablePos=" + this.recordEnablePos + '}';
        }

        public Sensor(SensorInfo sensorInfo, int i10) {
            this(i10, i10 + 1);
        }
    }
}
