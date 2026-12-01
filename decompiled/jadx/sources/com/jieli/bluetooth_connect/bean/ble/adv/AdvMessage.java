package com.jieli.bluetooth_connect.bean.ble.adv;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth_connect.constant.JL_DeviceType;
import com.jieli.bluetooth_connect.interfaces.data.IDataOp;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.p254bt.decryption.HashDecryption;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class AdvMessage implements IDataOp, Parcelable {
    public static final Parcelable.Creator<AdvMessage> CREATOR = new Parcelable.Creator<AdvMessage>() { // from class: com.jieli.bluetooth_connect.bean.ble.adv.AdvMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvMessage createFromParcel(Parcel parcel) {
            return new AdvMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdvMessage[] newArray(int i10) {
            return new AdvMessage[i10];
        }
    };
    private int action;
    private int chargingBinMode;
    private final PowerInfo chargingBinPower;
    private int chargingBinStatus;
    private int connectWay;
    private int deviceNum;
    private int deviceType;
    private String edrAddr;
    private int edrStatus;
    private boolean enableConnect;
    private byte[] hash;
    private boolean isLeAudioConnected;
    private boolean isReuseLeAudioAddress;
    private boolean isSupportChargingCase;
    private boolean isSupportLeAudio;
    private final PowerInfo leftPower;
    private int mainDevFlag;
    private int pid;
    private final PowerInfo rightPower;
    private int seq;
    private boolean showDialog;
    private final String tag;
    private int twsFlag;
    private int uid;
    private int version;
    private int vid;

    public AdvMessage(Parcel parcel) {
        this.tag = AdvMessage.class.getSimpleName();
        this.deviceType = -1;
        this.enableConnect = true;
        this.pid = parcel.readInt();
        this.vid = parcel.readInt();
        this.uid = parcel.readInt();
        this.deviceType = parcel.readInt();
        this.version = parcel.readInt();
        this.showDialog = parcel.readByte() != 0;
        this.edrAddr = parcel.readString();
        this.edrStatus = parcel.readInt();
        this.leftPower = (PowerInfo) parcel.readParcelable(PowerInfo.class.getClassLoader());
        this.rightPower = (PowerInfo) parcel.readParcelable(PowerInfo.class.getClassLoader());
        this.chargingBinPower = (PowerInfo) parcel.readParcelable(PowerInfo.class.getClassLoader());
        this.twsFlag = parcel.readInt();
        this.chargingBinStatus = parcel.readInt();
        this.mainDevFlag = parcel.readInt();
        this.action = parcel.readInt();
        this.seq = parcel.readInt();
        this.chargingBinMode = parcel.readInt();
        this.hash = parcel.createByteArray();
        this.enableConnect = parcel.readByte() != 0;
        this.connectWay = parcel.readInt();
        this.deviceNum = parcel.readInt();
        this.isSupportChargingCase = parcel.readByte() != 0;
        this.isSupportLeAudio = parcel.readByte() != 0;
        this.isLeAudioConnected = parcel.readByte() != 0;
        this.isReuseLeAudioAddress = parcel.readByte() != 0;
    }

    private byte[] calcHash(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[16];
        HashDecryption.decrypt(bArr, bArr.length, bArr2, bArr2.length, bArr3);
        byte[] bArr4 = new byte[8];
        int i10 = 0;
        while (i10 < 8) {
            int i11 = i10 + 1;
            bArr4[i10] = bArr3[i10 + i11];
            i10 = i11;
        }
        return bArr4;
    }

    private byte[] convertToData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConverter.intToLittleBytes2(this.vid));
            byteArrayOutputStream.write(CHexConverter.intToLittleBytes2(this.uid));
            byteArrayOutputStream.write(CHexConverter.intToLittleBytes2(this.pid));
            byteArrayOutputStream.write((this.deviceType << 4) | (this.version & 15));
            switch (this.deviceType) {
                case 0:
                case 2:
                case 4:
                case 6:
                    packTwsHeadsetV1(byteArrayOutputStream);
                    break;
                case 1:
                    packChargingBin(byteArrayOutputStream);
                    break;
                case 3:
                    packTwsHeadsetV2(byteArrayOutputStream);
                    break;
                case 5:
                    packWatch(byteArrayOutputStream);
                    break;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    private byte[] generateHash(byte[] bArr) {
        if (bArr == null || bArr.length < 17) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        byte[] bArr3 = new byte[4];
        System.arraycopy(bArr, 13, bArr3, 0, 4);
        return calcHash(bArr2, bArr3);
    }

    private byte[] getConfigurationBuf(boolean z10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(CHexConverter.setBitValue((byte) (CHexConverter.setBitValue((byte) 0, 0, z10) & ((byte) ((this.connectWay << 1) & 14))), 7, true));
        byteArrayOutputStream.write(CHexConverter.setBitValue(CHexConverter.setBitValue(CHexConverter.setBitValue((byte) 0, 0, this.isSupportLeAudio), 1, this.isLeAudioConnected), 2, this.isReuseLeAudioAddress));
        return byteArrayOutputStream.toByteArray();
    }

    private void packChargingBin(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byteArrayOutputStream.write(BluetoothUtil.addressCovertToByteArray(this.edrAddr));
        byteArrayOutputStream.write((byte) (CHexConverter.setBitValue(CHexConverter.setBitValue((byte) 0, 7, this.twsFlag == 1), 6, this.chargingBinStatus == 1) | ((byte) (this.action & 15))));
        byteArrayOutputStream.write(this.leftPower.toData());
        byteArrayOutputStream.write(this.rightPower.toData());
        byteArrayOutputStream.write(this.chargingBinPower.toData());
        byteArrayOutputStream.write(this.seq);
        if (this.version == 0) {
            byte[] bArr = new byte[3];
            bArr[0] = CHexConverter.setBitValue(bArr[0], 0, this.chargingBinMode == 1);
            byteArrayOutputStream.write(bArr);
            byte[] bArr2 = this.hash;
            if (bArr2 == null || bArr2.length <= 0) {
                return;
            }
            byteArrayOutputStream.write(bArr2);
        }
    }

    private void packTwsHeadsetV1(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        if (this.version >= 6) {
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(BluetoothUtil.addressCovertToByteArray(this.edrAddr));
            if (this.deviceNum >= 1) {
                byteArrayOutputStream.write(this.leftPower.toData());
            }
            if (this.deviceNum >= 2) {
                byteArrayOutputStream.write(this.rightPower.toData());
            }
            if (this.deviceNum >= 3) {
                byteArrayOutputStream.write(this.chargingBinPower.toData());
            }
            byteArrayOutputStream.write(this.seq);
            byte[] bArr = this.hash;
            boolean z10 = bArr != null && bArr.length == 8;
            byteArrayOutputStream.write(getConfigurationBuf(z10));
            if (z10) {
                byteArrayOutputStream.write(this.hash);
                return;
            }
            return;
        }
        byteArrayOutputStream.write(BluetoothUtil.addressCovertToByteArray(this.edrAddr));
        byteArrayOutputStream.write(this.action);
        byteArrayOutputStream.write(this.leftPower.toData());
        byteArrayOutputStream.write(this.rightPower.toData());
        byteArrayOutputStream.write(this.chargingBinPower.toData());
        byteArrayOutputStream.write(this.seq);
        byte[] bArr2 = new byte[3];
        int i10 = this.version;
        if (i10 == 1) {
            bArr2[0] = CHexConverter.setBitValue(bArr2[0], 0, this.enableConnect);
        } else if (i10 > 1 && i10 < 5) {
            byte bitValue = CHexConverter.setBitValue(bArr2[0], 0, this.connectWay == 1);
            bArr2[0] = bitValue;
            byte bitValue2 = CHexConverter.setBitValue(bitValue, 1, this.isSupportChargingCase);
            bArr2[0] = bitValue2;
            byte bitValue3 = CHexConverter.setBitValue(bitValue2, 2, this.isSupportLeAudio);
            bArr2[0] = bitValue3;
            byte bitValue4 = CHexConverter.setBitValue(bitValue3, 3, this.isLeAudioConnected);
            bArr2[0] = bitValue4;
            bArr2[0] = CHexConverter.setBitValue(bitValue4, 4, this.isReuseLeAudioAddress);
        } else if (i10 >= 5) {
            bArr2[0] = CHexConverter.intToByte((this.connectWay << 4) & 240);
        }
        byteArrayOutputStream.write(bArr2);
        byte[] bArr3 = this.hash;
        if (bArr3 == null || bArr3.length != 8) {
            return;
        }
        byteArrayOutputStream.write(bArr3);
    }

    private void packTwsHeadsetV2(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byteArrayOutputStream.write(this.leftPower.toData());
        byteArrayOutputStream.write(this.rightPower.toData());
        byteArrayOutputStream.write((byte) (CHexConverter.setBitValue(CHexConverter.setBitValue(CHexConverter.setBitValue((byte) 0, 7, this.twsFlag == 1), 6, this.mainDevFlag == 1), 5, this.enableConnect) | ((byte) (this.action & 15))));
    }

    private void packWatch(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byteArrayOutputStream.write(BluetoothUtil.addressCovertToByteArray(this.edrAddr));
        byteArrayOutputStream.write((byte) (CHexConverter.setBitValue((byte) 0, 7, this.connectWay == 1) | ((byte) (this.action & 15))));
    }

    private int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 7) {
            return -1;
        }
        byte[] bArr2 = new byte[2];
        ByteBuffer byteBuffer = ByteBuffer.wrap(bArr).get(bArr2);
        int iBytesToInt = CHexConverter.bytesToInt(bArr2[1], bArr2[0]);
        ByteBuffer byteBuffer2 = byteBuffer.get(bArr2);
        int iBytesToInt2 = CHexConverter.bytesToInt(bArr2[1], bArr2[0]);
        ByteBuffer byteBuffer3 = byteBuffer2.get(bArr2);
        int iBytesToInt3 = CHexConverter.bytesToInt(bArr2[1], bArr2[0]);
        byte b10 = byteBuffer3.get();
        int i10 = (b10 >> 4) & 255;
        int i11 = b10 & 15;
        int twsADV = parseTwsADV(bArr, i10, i11);
        if (twsADV > 0) {
            setVid(iBytesToInt).setUid(iBytesToInt2).setPid(iBytesToInt3).setDeviceType(i10).setVersion(i11).setShowDialog(true);
        }
        return twsADV;
    }

    private int parseTwsADV(byte[] bArr, int i10, int i11) {
        switch (i10) {
            case 0:
            case 2:
            case 4:
            case 6:
                return parseWithTwsVer1(bArr, i11);
            case 1:
                return parseWithChargingBin(bArr, i11);
            case 3:
                return parseWithTwsVer2(bArr, i11);
            case 5:
                return parseWithWatch(bArr, i11);
            default:
                return -2;
        }
    }

    private int parseWithChargingBin(byte[] bArr, int i10) {
        if (bArr == null || (i10 == 0 && bArr.length < 29)) {
            return -1;
        }
        if (i10 == 1 && bArr.length < 18) {
            return -1;
        }
        if (bArr.length < 18) {
            return -3;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        byte[] bArr2 = new byte[6];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        String strHexDataCovetToAddress = BluetoothUtil.hexDataCovetToAddress(bArr2);
        byte b10 = byteBuffer.get();
        int i11 = (b10 >> 7) & 1;
        int i12 = (b10 >> 6) & 1;
        int i13 = b10 & 15;
        byte b11 = byteBuffer.get();
        boolean z10 = ((b11 >> 7) & 1) == 1;
        int i14 = b11 & 127;
        byte b12 = byteBuffer.get();
        boolean z11 = ((b12 >> 7) & 1) == 1;
        int i15 = b12 & 127;
        byte b13 = byteBuffer.get();
        boolean z12 = ((b13 >> 7) & 1) == 1;
        int i16 = b13 & 127;
        int iByteToInt = CHexConverter.byteToInt(byteBuffer.get());
        int iPosition = byteBuffer.position();
        if (i10 != 0) {
            if (i10 != 1) {
                return -3;
            }
            setEdrAddr(strHexDataCovetToAddress).setEdrStatus(i13).setAction(i13).setSeq(iByteToInt).setTwsFlag(i11).setChargingBinStatus(i12).setLeftDeviceQuantity(i14).setLeftCharging(z10).setRightDeviceQuantity(i15).setRightCharging(z11).setChargingBinQuantity(i16).setDeviceCharging(z12);
            return iPosition;
        }
        int i17 = (byteBuffer.get() >> 7) & 1;
        byte[] bArr3 = new byte[8];
        ByteBuffer byteBuffer2 = byteBuffer.get(new byte[2]).get(bArr3);
        int iPosition2 = byteBuffer2.position();
        byteBuffer2.rewind();
        if (!Arrays.equals(bArr3, generateHash(bArr))) {
            return -3;
        }
        setEdrAddr(strHexDataCovetToAddress).setEdrStatus(i13).setAction(i13).setSeq(iByteToInt).setTwsFlag(i11).setChargingBinStatus(i12).setLeftDeviceQuantity(i14).setLeftCharging(z10).setRightDeviceQuantity(i15).setRightCharging(z11).setChargingBinQuantity(i16).setDeviceCharging(z12).setChargingBinMode(i17).setHash(bArr3);
        return iPosition2;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01ba  */
    private int parseWithTwsVer1(byte[] bArr, int i10) {
        int i11;
        int i12;
        byte[] bArr2;
        int iByteToInt;
        byte[] byteArray;
        byte[] bArr3;
        boolean zEquals;
        int iPosition;
        String strHexDataCovetToAddress;
        int iByteToInt2;
        byte[] bArr4;
        int i13;
        boolean zCheckBitValue;
        int i14;
        int i15;
        boolean zCheckBitValue2;
        boolean zCheckBitValue3;
        int i16;
        int i17;
        int i18;
        boolean zCheckBitValue4;
        boolean zCheckBitValue5;
        boolean zCheckBitValue6;
        if (bArr == null || bArr.length < 16) {
            return -1;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        byteBufferWrap.position();
        int i19 = 0;
        if (i10 >= 6) {
            i11 = 1;
            i12 = -3;
            byte b10 = byteBufferWrap.get();
            int i20 = b10 & 15;
            int i21 = (b10 >> 4) & 15;
            byte[] bArr5 = new byte[6];
            byteBufferWrap.get(bArr5);
            String strHexDataCovetToAddress2 = BluetoothUtil.hexDataCovetToAddress(bArr5);
            if (byteBufferWrap.remaining() < i21 + 1) {
                return -3;
            }
            bArr2 = new byte[i21];
            byteBufferWrap.get(bArr2);
            iByteToInt = CHexConverter.byteToInt(byteBufferWrap.get());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (byteBufferWrap.hasRemaining()) {
                byte b11 = byteBufferWrap.get();
                byteArrayOutputStream.write(b11);
                if (!CHexConverter.checkBitValue(b11, 7)) {
                    break;
                }
            }
            byteArray = byteArrayOutputStream.toByteArray();
            boolean z10 = byteArray.length > 0 && CHexConverter.checkBitValue(byteArray[0], 0);
            boolean z11 = !z10;
            if (z10) {
                bArr3 = new byte[8];
                if (byteBufferWrap.remaining() < 8) {
                    return -1;
                }
                byteBufferWrap.get(bArr3);
                byte[] bArr6 = new byte[16];
                System.arraycopy(bArr, 0, bArr6, 0, 16);
                byte[] bArr7 = new byte[4];
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byteArrayOutputStream2.write(i20);
                    byteArrayOutputStream2.write(bArr2);
                    byteArrayOutputStream2.write(iByteToInt);
                } catch (IOException unused) {
                }
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                System.arraycopy(byteArray2, 0, bArr7, 0, Math.min(byteArray2.length, 4));
                zEquals = Arrays.equals(bArr3, calcHash(bArr6, bArr7));
            } else {
                bArr3 = null;
                zEquals = z11;
            }
            iPosition = byteBufferWrap.position();
            strHexDataCovetToAddress = strHexDataCovetToAddress2;
            iByteToInt2 = i20;
            bArr4 = bArr3;
        } else {
            if (bArr.length < 20) {
                return -1;
            }
            byte[] bArr8 = new byte[6];
            ByteBuffer byteBuffer = byteBufferWrap.get(bArr8);
            strHexDataCovetToAddress = BluetoothUtil.hexDataCovetToAddress(bArr8);
            iByteToInt2 = CHexConverter.byteToInt(byteBuffer.get());
            bArr2 = new byte[3];
            byteBuffer.get(bArr2);
            iByteToInt = CHexConverter.byteToInt(byteBuffer.get());
            byteArray = new byte[1];
            if (i10 != 0) {
                byteArray[0] = byteBuffer.get();
            }
            i12 = -3;
            i11 = 1;
            if (bArr.length < 29) {
                return -1;
            }
            int iRemaining = byteBuffer.remaining() - 8;
            ByteBuffer byteBuffer2 = byteBuffer.get(iRemaining >= 0 ? new byte[iRemaining] : new byte[0]);
            bArr4 = new byte[8];
            ByteBuffer byteBuffer3 = byteBuffer2.get(bArr4);
            iPosition = byteBuffer3.position();
            byteBuffer3.rewind();
            zEquals = Arrays.equals(bArr4, generateHash(bArr));
        }
        if (!zEquals) {
            return i12;
        }
        int length = bArr2.length;
        if (length >= 3) {
            i13 = 7;
            zCheckBitValue = CHexConverter.checkBitValue(bArr2[2], 7);
            i14 = 0;
            i19 = bArr2[2] & 127;
        } else {
            i13 = 7;
            zCheckBitValue = false;
            i14 = 0;
        }
        if (length >= 2) {
            zCheckBitValue2 = CHexConverter.checkBitValue(bArr2[i11], i13);
            i15 = bArr2[i11] & 127;
        } else {
            i15 = i14;
            zCheckBitValue2 = i15;
        }
        if (length >= i11) {
            zCheckBitValue3 = CHexConverter.checkBitValue(bArr2[i14], i13);
            i16 = bArr2[i14] & 127;
        } else {
            zCheckBitValue3 = i14;
            i16 = zCheckBitValue3 ? 1 : 0;
        }
        setEdrAddr(strHexDataCovetToAddress).setSeq(iByteToInt).setAction(iByteToInt2).setEdrStatus(iByteToInt2).setLeftCharging(zCheckBitValue3).setLeftDeviceQuantity(i16).setRightCharging(zCheckBitValue2).setRightDeviceQuantity(i15).setDeviceCharging(zCheckBitValue).setChargingBinQuantity(i19).setHash(bArr4).setDeviceNum(length);
        if (i10 == 1) {
            int i22 = i14;
            byte b12 = byteArray[i22];
            setEnableConnect(CHexConverter.checkBitValue(b12, i22)).setSupportChargingCase(CHexConverter.checkBitValue(b12, 1));
        } else if (i10 == 2 || i10 == 3 || i10 == 4) {
            byte b13 = byteArray[0];
            setConnectWay(CHexConverter.checkBitValue(b13, 0) ? 1 : 0).setSupportChargingCase(CHexConverter.checkBitValue(b13, 1)).setSupportLeAudio(CHexConverter.checkBitValue(b13, 2)).setLeAudioConnected(CHexConverter.checkBitValue(b13, 3)).setReuseLeAudioAddress(CHexConverter.checkBitValue(b13, 4));
        } else if (i10 != 5) {
            if (byteArray.length <= 0) {
                i18 = i14;
            } else {
                int i23 = (byteArray[i14] >> 1) & 7;
                if (i23 == 1) {
                    i18 = 1;
                } else if (i23 != 2) {
                    i18 = i14;
                } else {
                    i18 = 3;
                }
            }
            if (byteArray.length > 1) {
                byte b14 = byteArray[1];
                zCheckBitValue6 = CHexConverter.checkBitValue(b14, i14);
                zCheckBitValue5 = CHexConverter.checkBitValue(b14, 1);
                zCheckBitValue4 = CHexConverter.checkBitValue(b14, 2);
            } else {
                zCheckBitValue4 = i14;
                zCheckBitValue5 = zCheckBitValue4 ? 1 : 0;
                zCheckBitValue6 = zCheckBitValue5 ? 1 : 0;
            }
            setConnectWay(i18).setSupportLeAudio(zCheckBitValue6).setLeAudioConnected(zCheckBitValue5).setReuseLeAudioAddress(zCheckBitValue4);
        } else {
            int i24 = (byteArray[i14] >> 4) & 15;
            if (i24 != 1) {
                i17 = i24 != 2 ? 0 : 3;
            } else {
                i17 = 1;
            }
            setConnectWay(i17);
        }
        return iPosition;
    }

    private int parseWithTwsVer2(byte[] bArr, int i10) {
        if (bArr.length < 10) {
            return -1;
        }
        if (i10 > 1) {
            return -1;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        byte b10 = byteBufferWrap.get();
        boolean z10 = ((b10 >> 7) & 1) == 1;
        int i11 = b10 & 127;
        byte b11 = byteBufferWrap.get();
        boolean z11 = ((b11 >> 7) & 1) == 1;
        int i12 = b11 & 127;
        byte b12 = byteBufferWrap.get();
        int i13 = (b12 >> 7) & 1;
        int i14 = (b12 >> 6) & 1;
        int i15 = (b12 >> 5) & 1;
        int i16 = b12 & 15;
        int iPosition = byteBufferWrap.position();
        byteBufferWrap.rewind();
        setTwsFlag(i13).setMainDevFlag(i14).setEnableConnect(i15 == 1).setAction(i16).setLeftDeviceQuantity(i11).setLeftCharging(z10).setRightDeviceQuantity(i12).setRightCharging(z11);
        return iPosition;
    }

    private int parseWithWatch(byte[] bArr, int i10) {
        if (bArr.length < 14) {
            return -1;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        byte[] bArr2 = new byte[6];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        String strHexDataCovetToAddress = BluetoothUtil.hexDataCovetToAddress(bArr2);
        byte b10 = byteBuffer.get();
        int iPosition = byteBuffer.position();
        byteBuffer.rewind();
        setEdrAddr(strHexDataCovetToAddress).setConnectWay(CHexConverter.checkBitValue(b10, 6) ? 3 : (b10 >> 7) & 3).setAction(b10 & 15);
        return iPosition;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAction() {
        return this.action;
    }

    public int getChargingBinMode() {
        return this.chargingBinMode;
    }

    public int getChargingBinQuantity() {
        return this.chargingBinPower.getPower();
    }

    public int getChargingBinStatus() {
        return this.chargingBinStatus;
    }

    public int getConnectWay() {
        return this.connectWay;
    }

    public int getDeviceNum() {
        return this.deviceNum;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public String getEdrAddr() {
        return this.edrAddr;
    }

    public int getEdrStatus() {
        return this.edrStatus;
    }

    public byte[] getHash() {
        return this.hash;
    }

    public int getLeftDeviceQuantity() {
        return this.leftPower.getPower();
    }

    public int getMainDevFlag() {
        return this.mainDevFlag;
    }

    public int getPid() {
        return this.pid;
    }

    public int getRightDeviceQuantity() {
        return this.rightPower.getPower();
    }

    public int getSeq() {
        return this.seq;
    }

    public int getTwsFlag() {
        return this.twsFlag;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVersion() {
        return this.version;
    }

    public int getVid() {
        return this.vid;
    }

    public boolean isDeviceCharging() {
        return this.chargingBinPower.isCharging();
    }

    public boolean isEnableConnect() {
        return this.enableConnect;
    }

    public boolean isLeAudioConnected() {
        return this.isLeAudioConnected;
    }

    public boolean isLeftCharging() {
        return this.leftPower.isCharging();
    }

    public boolean isReuseLeAudioAddress() {
        return this.isReuseLeAudioAddress;
    }

    public boolean isRightCharging() {
        return this.rightPower.isCharging();
    }

    public boolean isShowDialog() {
        return this.showDialog;
    }

    public boolean isSupportChargingCase() {
        return this.isSupportChargingCase;
    }

    public boolean isSupportLeAudio() {
        return this.isSupportLeAudio;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.data.IDataOp
    public int parse(byte[] bArr, int i10) {
        int length = bArr.length - i10;
        if (length < 0) {
            return -1;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i10, bArr2, 0, length);
        return parseData(bArr2);
    }

    public AdvMessage setAction(int i10) {
        this.action = i10;
        return this;
    }

    public AdvMessage setChargingBinMode(int i10) {
        this.chargingBinMode = i10;
        return this;
    }

    public AdvMessage setChargingBinQuantity(int i10) {
        this.chargingBinPower.setPower(i10);
        return this;
    }

    public AdvMessage setChargingBinStatus(int i10) {
        this.chargingBinStatus = i10;
        return this;
    }

    public AdvMessage setConnectWay(int i10) {
        this.connectWay = i10;
        return this;
    }

    public AdvMessage setDeviceCharging(boolean z10) {
        this.chargingBinPower.setCharging(z10);
        return this;
    }

    public AdvMessage setDeviceNum(int i10) {
        this.deviceNum = i10;
        return this;
    }

    public AdvMessage setDeviceType(int i10) {
        this.deviceType = i10;
        return this;
    }

    public AdvMessage setEdrAddr(String str) {
        this.edrAddr = str;
        return this;
    }

    public AdvMessage setEdrStatus(int i10) {
        this.edrStatus = i10;
        return this;
    }

    public AdvMessage setEnableConnect(boolean z10) {
        this.enableConnect = z10;
        return this;
    }

    public AdvMessage setHash(byte[] bArr) {
        this.hash = bArr;
        return this;
    }

    public AdvMessage setLeAudioConnected(boolean z10) {
        this.isLeAudioConnected = z10;
        return this;
    }

    public AdvMessage setLeftCharging(boolean z10) {
        this.leftPower.setCharging(z10);
        return this;
    }

    public AdvMessage setLeftDeviceQuantity(int i10) {
        this.leftPower.setPower(i10);
        return this;
    }

    public AdvMessage setMainDevFlag(int i10) {
        this.mainDevFlag = i10;
        return this;
    }

    public AdvMessage setPid(int i10) {
        this.pid = i10;
        return this;
    }

    public AdvMessage setReuseLeAudioAddress(boolean z10) {
        this.isReuseLeAudioAddress = z10;
        return this;
    }

    public AdvMessage setRightCharging(boolean z10) {
        this.rightPower.setCharging(z10);
        return this;
    }

    public AdvMessage setRightDeviceQuantity(int i10) {
        this.rightPower.setPower(i10);
        return this;
    }

    public AdvMessage setSeq(int i10) {
        this.seq = i10;
        return this;
    }

    public AdvMessage setShowDialog(boolean z10) {
        this.showDialog = z10;
        return this;
    }

    public AdvMessage setSupportChargingCase(boolean z10) {
        this.isSupportChargingCase = z10;
        return this;
    }

    public AdvMessage setSupportLeAudio(boolean z10) {
        this.isSupportLeAudio = z10;
        return this;
    }

    public AdvMessage setTwsFlag(int i10) {
        this.twsFlag = i10;
        return this;
    }

    public AdvMessage setUid(int i10) {
        this.uid = i10;
        return this;
    }

    public AdvMessage setVersion(int i10) {
        this.version = i10;
        return this;
    }

    public AdvMessage setVid(int i10) {
        this.vid = i10;
        return this;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.data.IDataOp
    public byte[] toData() {
        return convertToData();
    }

    public String toString() {
        return "AdvMessage{pid=" + this.pid + ", vid=" + this.vid + ", uid=" + this.uid + ", deviceType=" + JL_DeviceType.printDeviceType(this.deviceType) + ", version=" + this.version + ", showDialog=" + this.showDialog + ", edrAddr='" + this.edrAddr + "', edrStatus=" + this.edrStatus + ", leftPower=" + this.leftPower + ", rightPower=" + this.rightPower + ", chargingBinPower=" + this.chargingBinPower + ", twsFlag=" + this.twsFlag + ", chargingBinStatus=" + this.chargingBinStatus + ", mainDevFlag=" + this.mainDevFlag + ", action=" + this.action + ", seq=" + this.seq + ", chargingBinMode=" + this.chargingBinMode + ", enableConnect=" + this.enableConnect + ", connectWay=" + this.connectWay + ", deviceNum=" + this.deviceNum + ", isSupportChargingCase=" + this.isSupportChargingCase + ", isSupportLeAudio=" + this.isSupportLeAudio + ", isLeAudioConnected=" + this.isLeAudioConnected + ", isReuseLeAudioAddress=" + this.isReuseLeAudioAddress + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.pid);
        parcel.writeInt(this.vid);
        parcel.writeInt(this.uid);
        parcel.writeInt(this.deviceType);
        parcel.writeInt(this.version);
        parcel.writeByte(this.showDialog ? (byte) 1 : (byte) 0);
        parcel.writeString(this.edrAddr);
        parcel.writeInt(this.edrStatus);
        parcel.writeParcelable(this.leftPower, i10);
        parcel.writeParcelable(this.rightPower, i10);
        parcel.writeParcelable(this.chargingBinPower, i10);
        parcel.writeInt(this.twsFlag);
        parcel.writeInt(this.chargingBinStatus);
        parcel.writeInt(this.mainDevFlag);
        parcel.writeInt(this.action);
        parcel.writeInt(this.seq);
        parcel.writeInt(this.chargingBinMode);
        parcel.writeByteArray(this.hash);
        parcel.writeByte(this.enableConnect ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.connectWay);
        parcel.writeInt(this.deviceNum);
        parcel.writeByte(this.isSupportChargingCase ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportLeAudio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLeAudioConnected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isReuseLeAudioAddress ? (byte) 1 : (byte) 0);
    }

    public AdvMessage() {
        this.tag = AdvMessage.class.getSimpleName();
        this.deviceType = -1;
        this.enableConnect = true;
        this.leftPower = new PowerInfo();
        this.rightPower = new PowerInfo();
        this.chargingBinPower = new PowerInfo();
    }
}
