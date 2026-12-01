package com.jieli.jl_rcsp.model.device.double_connect;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceBtInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceBtInfo> CREATOR = new Parcelable.Creator<DeviceBtInfo>() { // from class: com.jieli.jl_rcsp.model.device.double_connect.DeviceBtInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceBtInfo createFromParcel(Parcel parcel) {
            return new DeviceBtInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceBtInfo[] newArray(int i10) {
            return new DeviceBtInfo[i10];
        }
    };
    private String address;
    private String btName;
    private boolean isBind;

    public DeviceBtInfo(Parcel parcel) {
        this.isBind = parcel.readByte() != 0;
        this.address = parcel.readString();
        this.btName = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.address;
    }

    public String getBtName() {
        return this.btName;
    }

    public boolean isBind() {
        return this.isBind;
    }

    public int parseData(byte[] bArr) {
        int iByteToInt;
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        this.isBind = CHexConver.byteToInt(bArr[0]) == 1;
        int i10 = 7;
        if (7 <= bArr.length) {
            byte[] bArr2 = new byte[6];
            System.arraycopy(bArr, 1, bArr2, 0, 6);
            this.address = CHexConver.hexDataCovetToAddress(bArr2);
        } else {
            i10 = 1;
        }
        int i11 = i10 + 1;
        if (i11 > bArr.length || (iByteToInt = CHexConver.byteToInt(bArr[i10])) <= 0 || iByteToInt > bArr.length - 1) {
            return i10;
        }
        byte[] bArr3 = new byte[iByteToInt];
        System.arraycopy(bArr, i11, bArr3, 0, iByteToInt);
        int i12 = i11 + iByteToInt;
        try {
            this.btName = new String(bArr3);
            return i12;
        } catch (Exception e10) {
            e10.printStackTrace();
            return i12;
        }
    }

    public DeviceBtInfo setAddress(String str) {
        this.address = str;
        return this;
    }

    public DeviceBtInfo setBind(boolean z10) {
        this.isBind = z10;
        return this;
    }

    public DeviceBtInfo setBtName(String str) {
        if (str != null) {
            try {
                byte[] bytes = str.getBytes();
                if (bytes.length > 60) {
                    str = new String(bytes, 0, 60);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.btName = str;
        return this;
    }

    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.isBind ? 1 : 0);
            byte[] bArr = new byte[6];
            String str = this.address;
            if (str != null) {
                byte[] bArrAddressCovertToByteArray = CHexConver.addressCovertToByteArray(str);
                if (bArrAddressCovertToByteArray.length == 6) {
                    bArr = bArrAddressCovertToByteArray;
                }
            }
            byteArrayOutputStream.write(bArr);
            String str2 = this.btName;
            if (str2 != null) {
                byteArrayOutputStream.write(str2.getBytes().length);
                byteArrayOutputStream.write(this.btName.getBytes());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "DeviceBtInfo{isBind=" + this.isBind + ", address='" + this.address + "', btName='" + this.btName + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.isBind ? (byte) 1 : (byte) 0);
        parcel.writeString(this.address);
        parcel.writeString(this.btName);
    }

    public DeviceBtInfo() {
    }
}
