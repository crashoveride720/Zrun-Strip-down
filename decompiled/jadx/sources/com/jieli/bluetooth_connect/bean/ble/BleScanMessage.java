package com.jieli.bluetooth_connect.bean.ble;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth_connect.bean.LtvData;
import com.jieli.bluetooth_connect.bean.ble.adv.AdvMessage;
import com.jieli.bluetooth_connect.bean.ble.adv.OtaAdvMsg;
import com.jieli.bluetooth_connect.util.CHexConverter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BleScanMessage implements Parcelable {
    public static final Parcelable.Creator<BleScanMessage> CREATOR = new Parcelable.Creator<BleScanMessage>() { // from class: com.jieli.bluetooth_connect.bean.ble.BleScanMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BleScanMessage createFromParcel(Parcel parcel) {
            return new BleScanMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BleScanMessage[] newArray(int i10) {
            return new BleScanMessage[i10];
        }
    };
    private final AdvMessage advMessage;
    private final String deviceAddress;
    private String flagContent;
    private boolean isEnableConnect;
    private final OtaAdvMsg otaAdvMsg;
    private final byte[] rawData;
    private int rssi;

    public BleScanMessage(Parcel parcel) {
        this.isEnableConnect = true;
        this.deviceAddress = parcel.readString();
        this.rawData = parcel.createByteArray();
        this.rssi = parcel.readInt();
        this.isEnableConnect = parcel.readByte() != 0;
        this.flagContent = parcel.readString();
        this.advMessage = (AdvMessage) parcel.readParcelable(AdvMessage.class.getClassLoader());
        this.otaAdvMsg = (OtaAdvMsg) parcel.readParcelable(OtaAdvMsg.class.getClassLoader());
    }

    public static List<LtvData> convertLtvDataArray(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length != 0) {
            int length = bArr.length;
            int i10 = 0;
            while (i10 < length - 1) {
                int iByteToInt = CHexConverter.byteToInt(bArr[i10]);
                if (iByteToInt != 0 && i10 + iByteToInt <= length) {
                    int iByteToInt2 = CHexConverter.byteToInt(bArr[i10 + 1]);
                    int i11 = i10 + 2;
                    int i12 = iByteToInt - 1;
                    byte[] bArr2 = new byte[i12];
                    System.arraycopy(bArr, i11, bArr2, 0, i12);
                    i10 = i11 + i12;
                    arrayList.add(new LtvData(iByteToInt, iByteToInt2, bArr2));
                } else {
                    i10++;
                }
            }
        }
        return arrayList;
    }

    public static byte[] findManufacturerSpecificData(byte[] bArr) {
        for (LtvData ltvData : convertLtvDataArray(bArr)) {
            if (ltvData.getType() == 255) {
                return ltvData.getData();
            }
        }
        return new byte[0];
    }

    public boolean baseEquals(BleScanMessage bleScanMessage) {
        return bleScanMessage != null && bleScanMessage.getEdrAddr() != null && bleScanMessage.getEdrAddr().equals(getEdrAddr()) && bleScanMessage.getVid() == getVid() && bleScanMessage.getUid() == getUid() && bleScanMessage.getPid() == getPid();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAction() {
        return this.advMessage.getAction();
    }

    public AdvMessage getAdvMessage() {
        return this.advMessage;
    }

    public int getChargingBinMode() {
        return this.advMessage.getChargingBinMode();
    }

    public int getChargingBinQuantity() {
        return this.advMessage.getChargingBinQuantity();
    }

    public int getChargingBinStatus() {
        return this.advMessage.getChargingBinStatus();
    }

    public int getConnectWay() {
        return this.advMessage.getConnectWay();
    }

    public String getDeviceAddress() {
        return this.deviceAddress;
    }

    public int getDeviceType() {
        return this.advMessage.getDeviceType();
    }

    public String getEdrAddr() {
        return this.advMessage.getEdrAddr();
    }

    public int getEdrStatus() {
        return this.advMessage.getEdrStatus();
    }

    public String getFlagContent() {
        return this.flagContent;
    }

    public byte[] getHash() {
        return this.advMessage.getHash();
    }

    public int getLeftDeviceQuantity() {
        return this.advMessage.getLeftDeviceQuantity();
    }

    public int getMainDevFlag() {
        return this.advMessage.getMainDevFlag();
    }

    public byte[] getOtaADVReserve() {
        return this.otaAdvMsg.getOtaADVReserve();
    }

    public int getOtaADVVersion() {
        return this.otaAdvMsg.getOtaADVVersion();
    }

    public OtaAdvMsg getOtaAdvMsg() {
        return this.otaAdvMsg;
    }

    public String getOtaBleAddress() {
        return this.otaAdvMsg.getOtaBleAddress();
    }

    public int getPid() {
        return this.advMessage.getPid();
    }

    public byte[] getRawData() {
        return this.rawData;
    }

    public int getRightDeviceQuantity() {
        return this.advMessage.getRightDeviceQuantity();
    }

    public int getRssi() {
        return this.rssi;
    }

    public int getSeq() {
        return this.advMessage.getSeq();
    }

    public int getTwsFlag() {
        return this.advMessage.getTwsFlag();
    }

    public int getUid() {
        return this.advMessage.getUid();
    }

    public int getVersion() {
        return this.advMessage.getVersion();
    }

    public int getVid() {
        return this.advMessage.getVid();
    }

    public boolean isDeviceCharging() {
        return this.advMessage.isDeviceCharging();
    }

    public boolean isEnableConnect() {
        return this.isEnableConnect || this.advMessage.isEnableConnect();
    }

    public boolean isLeftCharging() {
        return this.advMessage.isLeftCharging();
    }

    public boolean isOTA() {
        return this.otaAdvMsg.isOTA();
    }

    public boolean isRightCharging() {
        return this.advMessage.isRightCharging();
    }

    public boolean isShowDialog() {
        return this.advMessage.isShowDialog();
    }

    @Deprecated
    public BleScanMessage setAction(int i10) {
        this.advMessage.setAction(i10);
        return this;
    }

    @Deprecated
    public BleScanMessage setChargingBinMode(int i10) {
        this.advMessage.setChargingBinMode(i10);
        return this;
    }

    @Deprecated
    public BleScanMessage setChargingBinQuantity(int i10) {
        this.advMessage.setChargingBinQuantity(i10);
        return this;
    }

    @Deprecated
    public BleScanMessage setChargingBinStatus(int i10) {
        this.advMessage.setChargingBinStatus(i10);
        return this;
    }

    public BleScanMessage setConnectWay(int i10) {
        this.advMessage.setConnectWay(i10);
        return this;
    }

    @Deprecated
    public BleScanMessage setDeviceCharging(boolean z10) {
        this.advMessage.setDeviceCharging(z10);
        return this;
    }

    public BleScanMessage setDeviceType(int i10) {
        this.advMessage.setDeviceType(i10);
        return this;
    }

    public BleScanMessage setEdrAddr(String str) {
        this.advMessage.setEdrAddr(str);
        return this;
    }

    public BleScanMessage setEdrStatus(int i10) {
        this.advMessage.setEdrStatus(i10);
        return this;
    }

    public BleScanMessage setEnableConnect(boolean z10) {
        this.isEnableConnect = z10;
        return this;
    }

    public BleScanMessage setFlagContent(String str) {
        this.flagContent = str;
        return this;
    }

    @Deprecated
    public BleScanMessage setHash(byte[] bArr) {
        this.advMessage.setHash(bArr);
        return this;
    }

    public BleScanMessage setLeftCharging(boolean z10) {
        this.advMessage.setLeftCharging(z10);
        return this;
    }

    public BleScanMessage setLeftDeviceQuantity(int i10) {
        this.advMessage.setLeftDeviceQuantity(i10);
        return this;
    }

    @Deprecated
    public BleScanMessage setMainDevFlag(int i10) {
        this.advMessage.setMainDevFlag(i10);
        return this;
    }

    public BleScanMessage setOTA(boolean z10) {
        this.otaAdvMsg.setOTA(z10);
        return this;
    }

    public BleScanMessage setOtaADVReserve(byte[] bArr) {
        this.otaAdvMsg.setOtaADVReserve(bArr);
        return this;
    }

    public BleScanMessage setOtaADVVersion(int i10) {
        this.otaAdvMsg.setOtaADVVersion(i10);
        return this;
    }

    public BleScanMessage setOtaBleAddress(String str) {
        this.otaAdvMsg.setOtaBleAddress(str);
        return this;
    }

    public BleScanMessage setPid(int i10) {
        this.advMessage.setPid(i10);
        return this;
    }

    @Deprecated
    public BleScanMessage setRightCharging(boolean z10) {
        this.advMessage.setRightCharging(z10);
        return this;
    }

    @Deprecated
    public BleScanMessage setRightDeviceQuantity(int i10) {
        this.advMessage.setRightDeviceQuantity(i10);
        return this;
    }

    public BleScanMessage setRssi(int i10) {
        this.rssi = i10;
        return this;
    }

    @Deprecated
    public BleScanMessage setSeq(int i10) {
        this.advMessage.setSeq(i10);
        return this;
    }

    public BleScanMessage setShowDialog(boolean z10) {
        this.advMessage.setShowDialog(z10);
        return this;
    }

    @Deprecated
    public BleScanMessage setTwsFlag(int i10) {
        this.advMessage.setTwsFlag(i10);
        return this;
    }

    public BleScanMessage setUid(int i10) {
        this.advMessage.setUid(i10);
        return this;
    }

    public BleScanMessage setVersion(int i10) {
        this.advMessage.setVersion(i10);
        return this;
    }

    public BleScanMessage setVid(int i10) {
        this.advMessage.setVid(i10);
        return this;
    }

    public String toString() {
        return "BleScanMessage{deviceAddress='" + this.deviceAddress + "', rawData=" + CHexConverter.byte2HexStr(this.rawData) + ",\n rssi=" + this.rssi + ", isEnableConnect=" + this.isEnableConnect + ", flagContent='" + this.flagContent + "',\n advMessage=" + this.advMessage + ",\n otaAdvMsg=" + this.otaAdvMsg + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.deviceAddress);
        parcel.writeByteArray(this.rawData);
        parcel.writeInt(this.rssi);
        parcel.writeByte(this.isEnableConnect ? (byte) 1 : (byte) 0);
        parcel.writeString(this.flagContent);
        parcel.writeParcelable(this.advMessage, i10);
        parcel.writeParcelable(this.otaAdvMsg, i10);
    }

    public BleScanMessage(String str, byte[] bArr) {
        this.isEnableConnect = true;
        this.deviceAddress = str;
        this.rawData = bArr;
        this.advMessage = new AdvMessage();
        this.otaAdvMsg = new OtaAdvMsg();
    }

    public BleScanMessage(String str) {
        this(str, new byte[0]);
    }
}
