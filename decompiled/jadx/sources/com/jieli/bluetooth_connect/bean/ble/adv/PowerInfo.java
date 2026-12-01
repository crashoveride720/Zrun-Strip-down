package com.jieli.bluetooth_connect.bean.ble.adv;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth_connect.interfaces.data.IDataOp;
import com.jieli.bluetooth_connect.util.CHexConverter;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class PowerInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<PowerInfo> CREATOR = new Parcelable.Creator<PowerInfo>() { // from class: com.jieli.bluetooth_connect.bean.ble.adv.PowerInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PowerInfo createFromParcel(Parcel parcel) {
            return new PowerInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PowerInfo[] newArray(int i10) {
            return new PowerInfo[i10];
        }
    };
    private boolean isCharging;
    private int power;

    public PowerInfo(Parcel parcel) {
        this.power = parcel.readInt();
        this.isCharging = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getPower() {
        return this.power;
    }

    public boolean isCharging() {
        return this.isCharging;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.data.IDataOp
    public int parse(byte[] bArr, int i10) {
        if (bArr == null || i10 >= bArr.length) {
            return 0;
        }
        byte b10 = bArr[i10];
        setPower(b10 & 127).setCharging(CHexConverter.checkBitValue(b10, 7));
        return 1;
    }

    public PowerInfo setCharging(boolean z10) {
        this.isCharging = z10;
        return this;
    }

    public PowerInfo setPower(int i10) {
        this.power = i10;
        return this;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.data.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(CHexConverter.setBitValue(CHexConverter.intToByte(this.power), 7, this.isCharging));
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "PowerInfo{power=" + this.power + ", isCharging=" + this.isCharging + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.power);
        parcel.writeByte(this.isCharging ? (byte) 1 : (byte) 0);
    }

    public PowerInfo() {
    }
}
