package com.jieli.bluetooth_connect.bean.ble.adv;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth_connect.util.CHexConverter;

/* JADX INFO: loaded from: classes4.dex */
public class OtaAdvMsg implements Parcelable {
    public static final Parcelable.Creator<OtaAdvMsg> CREATOR = new Parcelable.Creator<OtaAdvMsg>() { // from class: com.jieli.bluetooth_connect.bean.ble.adv.OtaAdvMsg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OtaAdvMsg createFromParcel(Parcel parcel) {
            return new OtaAdvMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OtaAdvMsg[] newArray(int i10) {
            return new OtaAdvMsg[i10];
        }
    };
    private boolean isOTA;
    private byte[] otaADVReserve;
    private int otaADVVersion;
    private String otaBleAddress;

    public OtaAdvMsg(Parcel parcel) {
        this.isOTA = parcel.readByte() != 0;
        this.otaADVVersion = parcel.readInt();
        this.otaBleAddress = parcel.readString();
        this.otaADVReserve = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getOtaADVReserve() {
        return this.otaADVReserve;
    }

    public int getOtaADVVersion() {
        return this.otaADVVersion;
    }

    public String getOtaBleAddress() {
        return this.otaBleAddress;
    }

    public boolean isOTA() {
        return this.isOTA;
    }

    public OtaAdvMsg setOTA(boolean z10) {
        this.isOTA = z10;
        return this;
    }

    public OtaAdvMsg setOtaADVReserve(byte[] bArr) {
        this.otaADVReserve = bArr;
        return this;
    }

    public OtaAdvMsg setOtaADVVersion(int i10) {
        this.otaADVVersion = i10;
        return this;
    }

    public OtaAdvMsg setOtaBleAddress(String str) {
        this.otaBleAddress = str;
        return this;
    }

    public String toString() {
        return "OtaAdvMsg{isOTA=" + this.isOTA + ", otaADVVersion=" + this.otaADVVersion + ", otaBleAddress='" + this.otaBleAddress + "', otaADVReserve=" + CHexConverter.byte2HexStr(this.otaADVReserve) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.isOTA ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.otaADVVersion);
        parcel.writeString(this.otaBleAddress);
        parcel.writeByteArray(this.otaADVReserve);
    }

    public OtaAdvMsg() {
    }
}
