package com.jieli.jl_rcsp.model.device;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceConfiguration implements IDataOp, Parcelable {
    public static final Parcelable.Creator<DeviceConfiguration> CREATOR = new Parcelable.Creator<DeviceConfiguration>() { // from class: com.jieli.jl_rcsp.model.device.DeviceConfiguration.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceConfiguration createFromParcel(Parcel parcel) {
            return new DeviceConfiguration(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceConfiguration[] newArray(int i10) {
            return new DeviceConfiguration[i10];
        }
    };
    public static final int FLAG_DONGLE = 3;
    public static final int FLAG_SOUND_BOX = 2;
    public static final int FLAG_TWS_HEADSET = 1;
    public static final int FLAG_WATCH = 0;
    private byte[] data;
    private int type;
    private int version;

    public DeviceConfiguration(Parcel parcel) {
        this.type = parcel.readInt();
        this.version = parcel.readInt();
        this.data = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getType() {
        return this.type;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        this.data = new byte[0];
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.type = CHexConver.byteToInt(byteBufferWrap.get());
        this.version = CHexConver.byteToInt(byteBufferWrap.get());
        int iPosition = byteBufferWrap.position();
        if (!byteBufferWrap.hasRemaining()) {
            return iPosition;
        }
        byte[] bArr2 = new byte[byteBufferWrap.remaining()];
        this.data = bArr2;
        byteBufferWrap.get(bArr2);
        return iPosition + parsePayload(this.data);
    }

    public int parsePayload(byte[] bArr) {
        return 0;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.type);
            byteArrayOutputStream.write(this.version);
            byte[] bArr = this.data;
            if (bArr != null && bArr.length > 0) {
                byteArrayOutputStream.write(bArr);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.type);
        parcel.writeInt(this.version);
        parcel.writeByteArray(this.data);
    }

    public DeviceConfiguration(int i10, int i11, byte[] bArr) {
        this.type = i10;
        this.version = i11;
        this.data = bArr;
    }

    public DeviceConfiguration() {
        this(-1, 0, new byte[0]);
    }
}
