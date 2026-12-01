package com.jieli.jl_rcsp.model.device;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class AuditionParam implements Parcelable {
    public static final Parcelable.Creator<AuditionParam> CREATOR = new Parcelable.Creator<AuditionParam>() { // from class: com.jieli.jl_rcsp.model.device.AuditionParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuditionParam createFromParcel(Parcel parcel) {
            return new AuditionParam(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuditionParam[] newArray(int i10) {
            return new AuditionParam[i10];
        }
    };
    private int cluster;
    private byte dev;
    private String name;

    /* JADX INFO: renamed from: op */
    private byte f65105op;
    private byte type;

    public AuditionParam(Parcel parcel) {
        this.f65105op = parcel.readByte();
        this.type = parcel.readByte();
        this.dev = parcel.readByte();
        this.cluster = parcel.readInt();
        this.name = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCluster() {
        return this.cluster;
    }

    public byte[] getData() {
        byte[] bArr = {this.f65105op, this.type, this.dev, 0, 0, 0, 0};
        System.arraycopy(CHexConver.intToBigBytes(this.cluster), 0, bArr, 3, 4);
        return bArr;
    }

    public byte getDev() {
        return this.dev;
    }

    public String getName() {
        return this.name;
    }

    public byte getOp() {
        return this.f65105op;
    }

    public byte getType() {
        return this.type;
    }

    public void setCluster(int i10) {
        this.cluster = i10;
    }

    public void setDev(byte b10) {
        this.dev = b10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(byte b10) {
        this.type = b10;
    }

    public String toString() {
        return "AuditionParam{op=" + ((int) this.f65105op) + ", type=" + ((int) this.type) + ", dev=" + ((int) this.dev) + ", cluster=" + this.cluster + ", name='" + this.name + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.f65105op);
        parcel.writeByte(this.type);
        parcel.writeByte(this.dev);
        parcel.writeInt(this.cluster);
        parcel.writeString(this.name);
    }

    public AuditionParam() {
        this.f65105op = (byte) 1;
    }
}
