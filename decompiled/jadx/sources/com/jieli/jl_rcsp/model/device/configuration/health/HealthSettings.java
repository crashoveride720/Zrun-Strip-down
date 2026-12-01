package com.jieli.jl_rcsp.model.device.configuration.health;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.LtvBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class HealthSettings implements IDataOp {
    public static final int TYPE_ALTITUDE = 3;
    public static final int TYPE_BLOOD_OXYGEN = 2;
    public static final int TYPE_COMBINE_FUNC = 255;
    public static final int TYPE_GPS = 4;
    public static final int TYPE_GSENSOR = 0;
    public static final int TYPE_RATE = 1;
    public static final int TYPE_SPORT_MODE = 254;
    private final AltitudeSetting altitudeSetting;
    private final BloodOxygenSetting bloodOxygenSetting;
    private final CombineSetting combineSetting;
    private byte[] data;
    private final GSensorSetting gSensorSetting;
    private final GPSSetting gpsSetting;
    private final RateSetting rateSetting;
    private final SportSetting sportSetting;
    private final int version;

    public HealthSettings(int i10, byte[] bArr) {
        this.version = i10;
        this.data = bArr;
        this.gSensorSetting = new GSensorSetting();
        this.rateSetting = new RateSetting();
        this.bloodOxygenSetting = new BloodOxygenSetting();
        this.altitudeSetting = new AltitudeSetting();
        this.gpsSetting = new GPSSetting();
        this.sportSetting = new SportSetting();
        this.combineSetting = new CombineSetting();
    }

    public AltitudeSetting getAltitudeSetting() {
        return this.altitudeSetting;
    }

    public BloodOxygenSetting getBloodOxygenSetting() {
        return this.bloodOxygenSetting;
    }

    public CombineSetting getCombineSetting() {
        return this.combineSetting;
    }

    public byte[] getData() {
        return this.data;
    }

    public GPSSetting getGpsSetting() {
        return this.gpsSetting;
    }

    public RateSetting getRateSetting() {
        return this.rateSetting;
    }

    public SportSetting getSportSetting() {
        return this.sportSetting;
    }

    public int getType() {
        return 4;
    }

    public int getVersion() {
        return this.version;
    }

    public GSensorSetting getgSensorSetting() {
        return this.gSensorSetting;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int length = 0;
        if (bArr != null && bArr.length != 0) {
            List<LtvBean> lTVData = LtvBean.parseLTVData(bArr);
            if (lTVData.isEmpty()) {
                return 0;
            }
            this.data = bArr;
            for (LtvBean ltvBean : lTVData) {
                byte[] data = ltvBean.toData();
                int type = ltvBean.getType();
                if (type == 254) {
                    this.sportSetting.parse(data);
                } else if (type == 255) {
                    this.combineSetting.parse(data);
                } else if (type == 0) {
                    this.gSensorSetting.parse(data);
                } else if (type == 1) {
                    this.rateSetting.parse(data);
                } else if (type == 2) {
                    this.bloodOxygenSetting.parse(data);
                } else if (type == 3) {
                    this.altitudeSetting.parse(data);
                } else if (type == 4) {
                    this.gpsSetting.parse(data);
                }
                length += data.length;
            }
        }
        return length;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        byte[] bArr = this.data;
        return bArr == null ? new byte[0] : bArr;
    }

    public String toString() {
        return "HealthSettings{version=" + this.version + ", gSensorSetting=" + this.gSensorSetting + ",\nrateSetting=" + this.rateSetting + ",\nbloodOxygenSetting=" + this.bloodOxygenSetting + ",\naltitudeSetting=" + this.altitudeSetting + ",\ngpsSetting=" + this.gpsSetting + ",\nsportSetting=" + this.sportSetting + ",\ncombineSetting=" + this.combineSetting + '}';
    }

    public HealthSettings(int i10) {
        this(i10, new byte[0]);
    }

    public HealthSettings() {
        this(0);
    }
}
