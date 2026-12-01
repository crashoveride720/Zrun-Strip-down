package com.jieli.jl_rcsp.model.device.settings.p258v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class BrightnessSetting extends SettingFunction {
    public static final Parcelable.Creator<BrightnessSetting> CREATOR = new Parcelable.Creator<BrightnessSetting>() { // from class: com.jieli.jl_rcsp.model.device.settings.v0.BrightnessSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BrightnessSetting createFromParcel(Parcel parcel) {
            return new BrightnessSetting(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BrightnessSetting[] newArray(int i10) {
            return new BrightnessSetting[i10];
        }
    };
    private int value;

    public BrightnessSetting(int i10, Integer num) {
        super(1, 0, i10, num == null ? new byte[0] : new byte[]{CHexConver.intToByte(num.intValue())});
        if (num != null) {
            this.value = num.intValue();
        }
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getValue() {
        return this.value;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 != 0) {
            byte[] payload = getPayload();
            if (payload.length != 0) {
                this.value = CHexConver.byteToInt(payload[0]);
                return i10;
            }
        }
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.p258v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.value);
    }

    public BrightnessSetting(byte[] bArr) {
        super(bArr);
    }

    public BrightnessSetting(Parcel parcel) {
        super(parcel);
        this.value = parcel.readInt();
    }
}
