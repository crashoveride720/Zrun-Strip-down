package com.jieli.bluetooth_connect.bean;

import com.jieli.bluetooth_connect.interfaces.data.IDataOp;
import com.jieli.bluetooth_connect.util.CHexConverter;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class LtvData implements IDataOp {
    private byte[] data;
    private int len;
    private int type;

    public LtvData(int i10, int i11, byte[] bArr) {
        this.len = i10;
        this.type = i11;
        this.data = bArr;
    }

    public static LtvData parseLtvData(byte[] bArr) {
        LtvData ltvData = new LtvData();
        if (ltvData.parse(bArr, 0) > 0) {
            return ltvData;
        }
        return null;
    }

    public static List<LtvData> parseLtvDataList(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length != 0) {
            int length = bArr.length;
            int size = 0;
            while (size < length) {
                int i10 = length - size;
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, size, bArr2, 0, i10);
                LtvData ltvData = parseLtvData(bArr2);
                if (ltvData == null) {
                    break;
                }
                arrayList.add(ltvData);
                size += ltvData.getSize();
            }
        }
        return arrayList;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getLen() {
        return this.len;
    }

    public int getSize() {
        return this.len + 1;
    }

    public int getType() {
        return this.type;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.data.IDataOp
    public int parse(byte[] bArr, int i10) {
        if (bArr == null || i10 >= bArr.length) {
            return -1;
        }
        int length = bArr.length - i10;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i10, bArr2, 0, length);
        int iByteToInt = CHexConverter.byteToInt(bArr2[0]);
        if (iByteToInt <= 0 || iByteToInt + 1 > length) {
            return -2;
        }
        this.len = iByteToInt;
        this.type = CHexConverter.byteToInt(bArr2[1]);
        byte[] bArr3 = new byte[iByteToInt - 1];
        this.data = bArr3;
        if (bArr3.length <= 0) {
            return 2;
        }
        System.arraycopy(bArr2, 2, bArr3, 0, bArr3.length);
        return 2 + this.data.length;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.data.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.len);
            byteArrayOutputStream.write(this.type);
            byte[] bArr = this.data;
            if (bArr != null && bArr.length > 0) {
                byteArrayOutputStream.write(bArr);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "LtvData{len=" + this.len + ", type=" + this.type + ", data=" + CHexConverter.byte2HexStr(this.data) + '}';
    }

    public LtvData() {
        this(1, 0, new byte[0]);
    }
}
