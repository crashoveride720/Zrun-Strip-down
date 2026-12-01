package com.jieli.bluetooth_connect.bean.history;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth_connect.constant.JLChipFlag;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ParseDataUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class HistoryRecord implements Parcelable {
    public static final Parcelable.Creator<HistoryRecord> CREATOR = new Parcelable.Creator<HistoryRecord>() { // from class: com.jieli.bluetooth_connect.bean.history.HistoryRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryRecord createFromParcel(Parcel parcel) {
            return new HistoryRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryRecord[] newArray(int i10) {
            return new HistoryRecord[i10];
        }
    };
    private String address;
    private int connectType;
    private int devType;

    /* JADX INFO: renamed from: id */
    private int f64201id;
    private String irkValue;
    private double leftDevLatitude;
    private double leftDevLongitude;
    private long leftDevUpdateTime;
    private String mappedAddress;
    private String name;
    private long onlineTime;
    private int pid;
    private double rightDevLatitude;
    private double rightDevLongitude;
    private long rightDevUpdateTime;
    private int sdkFlag;
    private int uid;
    private String updateAddress;
    private int vid;

    public HistoryRecord(Parcel parcel) {
        this.address = "11:22:33:44:55:66";
        this.f64201id = parcel.readInt();
        this.name = parcel.readString();
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.address = string;
        this.mappedAddress = parcel.readString();
        this.devType = parcel.readInt();
        this.connectType = parcel.readInt();
        this.sdkFlag = parcel.readInt();
        this.irkValue = parcel.readString();
        this.vid = parcel.readInt();
        this.uid = parcel.readInt();
        this.pid = parcel.readInt();
        this.leftDevLatitude = parcel.readDouble();
        this.leftDevLongitude = parcel.readDouble();
        this.leftDevUpdateTime = parcel.readLong();
        this.rightDevLatitude = parcel.readDouble();
        this.rightDevLongitude = parcel.readDouble();
        this.rightDevUpdateTime = parcel.readLong();
        this.onlineTime = parcel.readLong();
        this.updateAddress = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            HistoryRecord historyRecord = (HistoryRecord) obj;
            if (this.connectType == historyRecord.connectType && this.sdkFlag == historyRecord.sdkFlag && this.vid == historyRecord.vid && this.uid == historyRecord.uid && this.pid == historyRecord.pid && Objects.equals(this.address, historyRecord.address) && Objects.equals(this.mappedAddress, historyRecord.mappedAddress)) {
                return true;
            }
        }
        return false;
    }

    public String getAddress() {
        return this.address;
    }

    public String getBleAddress() {
        int i10 = this.connectType;
        return (i10 == 1 || i10 == 2 || i10 == 3) ? this.mappedAddress : this.address;
    }

    public String getClassicAddress() {
        int i10 = this.connectType;
        return (i10 == 1 || i10 == 2 || i10 == 3) ? this.address : this.mappedAddress;
    }

    public int getConnectType() {
        return this.connectType;
    }

    public int getDevType() {
        return this.devType;
    }

    public int getId() {
        return this.f64201id;
    }

    public String getIrkValue() {
        return this.irkValue;
    }

    public double getLeftDevLatitude() {
        return this.leftDevLatitude;
    }

    public double getLeftDevLongitude() {
        return this.leftDevLongitude;
    }

    public long getLeftDevUpdateTime() {
        return this.leftDevUpdateTime;
    }

    public String getMappedAddress() {
        return this.mappedAddress;
    }

    public String getName() {
        return this.name;
    }

    public long getOnlineTime() {
        return this.onlineTime;
    }

    public int getPid() {
        return this.pid;
    }

    public double getRightDevLatitude() {
        return this.rightDevLatitude;
    }

    public double getRightDevLongitude() {
        return this.rightDevLongitude;
    }

    public long getRightDevUpdateTime() {
        return this.rightDevUpdateTime;
    }

    public int getSdkFlag() {
        return this.sdkFlag;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUpdateAddress() {
        return this.updateAddress;
    }

    public int getVid() {
        return this.vid;
    }

    public int hashCode() {
        return Objects.hash(this.address, this.mappedAddress, Integer.valueOf(this.connectType), Integer.valueOf(this.sdkFlag), Integer.valueOf(this.vid), Integer.valueOf(this.uid), Integer.valueOf(this.pid));
    }

    public boolean isConnectGattOverBrEdr() {
        return this.connectType == 3;
    }

    public boolean isMatchRPA(String str) {
        String str2 = this.irkValue;
        if (str2 == null) {
            return false;
        }
        return ParseDataUtil.isRightRPA(str, CHexConverter.hexStr2Bytes(str2));
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public boolean setBleAddress(String str) {
        if (!CHexConverter.checkBluetoothAddress(str)) {
            return false;
        }
        int i10 = this.connectType;
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            if (!str.equalsIgnoreCase(this.mappedAddress)) {
                setMappedAddress(str);
                return true;
            }
        } else if (!str.equalsIgnoreCase(this.address)) {
            setAddress(str);
            return true;
        }
        return false;
    }

    public void setConnectType(int i10) {
        this.connectType = i10;
    }

    public void setDevType(int i10) {
        this.devType = i10;
    }

    public void setId(int i10) {
        this.f64201id = i10;
    }

    public void setIrkValue(String str) {
        this.irkValue = str;
    }

    public void setLeftDevLatitude(double d10) {
        this.leftDevLatitude = d10;
    }

    public void setLeftDevLongitude(double d10) {
        this.leftDevLongitude = d10;
    }

    public void setLeftDevUpdateTime(long j10) {
        this.leftDevUpdateTime = j10;
    }

    public void setMappedAddress(String str) {
        this.mappedAddress = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOnlineTime(long j10) {
        this.onlineTime = j10;
    }

    public void setPid(int i10) {
        this.pid = i10;
    }

    public void setRightDevLatitude(double d10) {
        this.rightDevLatitude = d10;
    }

    public void setRightDevLongitude(double d10) {
        this.rightDevLongitude = d10;
    }

    public void setRightDevUpdateTime(long j10) {
        this.rightDevUpdateTime = j10;
    }

    public void setSdkFlag(int i10) {
        this.sdkFlag = i10;
    }

    public void setUid(int i10) {
        this.uid = i10;
    }

    public void setUpdateAddress(String str) {
        this.updateAddress = str;
    }

    public void setVid(int i10) {
        this.vid = i10;
    }

    public String toString() {
        return "HistoryRecord{id=" + this.f64201id + ", name='" + this.name + "', address='" + this.address + "', mappedAddress='" + this.mappedAddress + "', updateAddress='" + this.updateAddress + "', devType=" + this.devType + ", connectType=" + BluetoothUtil.printConnectWay(this.connectType) + ", sdkFlag=" + JLChipFlag.printSDKType(this.sdkFlag) + ", irkValue='" + this.irkValue + "',\n vid=" + this.vid + ", uid=" + this.uid + ", pid=" + this.pid + ",\n leftDevLatitude=" + this.leftDevLatitude + ", leftDevLongitude=" + this.leftDevLongitude + ", leftDevUpdateTime=" + this.leftDevUpdateTime + ",\n rightDevLatitude=" + this.rightDevLatitude + ", rightDevLongitude=" + this.rightDevLongitude + ", rightDevUpdateTime=" + this.rightDevUpdateTime + ",\n onlineTime=" + this.onlineTime + '}';
    }

    public void updateLeftDevGpsInfo(double d10, double d11, long j10) {
        this.leftDevLatitude = d10;
        this.leftDevLongitude = d11;
        this.leftDevUpdateTime = j10;
    }

    public void updateRightDevGpsInfo(double d10, double d11, long j10) {
        this.rightDevLatitude = d10;
        this.rightDevLongitude = d11;
        this.rightDevUpdateTime = j10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f64201id);
        parcel.writeString(this.name);
        parcel.writeString(this.address);
        parcel.writeString(this.mappedAddress);
        parcel.writeInt(this.devType);
        parcel.writeInt(this.connectType);
        parcel.writeInt(this.sdkFlag);
        parcel.writeString(this.irkValue);
        parcel.writeInt(this.vid);
        parcel.writeInt(this.uid);
        parcel.writeInt(this.pid);
        parcel.writeDouble(this.leftDevLatitude);
        parcel.writeDouble(this.leftDevLongitude);
        parcel.writeLong(this.leftDevUpdateTime);
        parcel.writeDouble(this.rightDevLatitude);
        parcel.writeDouble(this.rightDevLongitude);
        parcel.writeLong(this.rightDevUpdateTime);
        parcel.writeLong(this.onlineTime);
        parcel.writeString(this.updateAddress);
    }

    public HistoryRecord() {
        this.address = "11:22:33:44:55:66";
    }
}
