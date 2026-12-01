package com.jieli.jl_bt_ota.model.base;

import com.jieli.jl_bt_ota.interfaces.command.IDataOp;
import com.jieli.jl_bt_ota.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class LtvBean implements IDataOp {
    public static final int VERSION_0 = 0;
    public static final int VERSION_1 = 1;
    private byte[] data;
    private int len;
    private int type;
    private final int version;

    public LtvBean(int i10, int i11, int i12, byte[] bArr) {
        this.version = i10;
        this.len = i11;
        this.type = i12;
        this.data = bArr;
    }

    public static List<LtvBean> parseLTVData(int i10, byte[] bArr) {
        LtvBean ltvBean;
        int i11;
        if (bArr == null || bArr.length <= 1) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        while (i12 < bArr.length && (i11 = (ltvBean = new LtvBean(i10)).parse(Arrays.copyOfRange(bArr, i12, bArr.length))) > 0) {
            i12 += i11;
            arrayList.add(ltvBean);
        }
        return arrayList;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getLen() {
        return this.len;
    }

    public int getType() {
        return this.type;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public int parse(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length >= 1) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                int iByteToInt = CHexConver.byteToInt(byteBufferWrap.get());
                int i10 = this.version != 0 ? 2 : 1;
                if (iByteToInt >= i10 && iByteToInt <= byteBufferWrap.remaining()) {
                    setLen(iByteToInt);
                    if (this.version == 0) {
                        setType(CHexConver.byteToInt(byteBufferWrap.get()));
                    } else {
                        setType(byteBufferWrap.getShort());
                    }
                    byte[] bArr2 = new byte[iByteToInt - i10];
                    byteBufferWrap.get(bArr2);
                    setData(bArr2);
                    return byteBufferWrap.position();
                }
            }
        }
        return 0;
    }

    public LtvBean setData(byte[] bArr) {
        this.data = bArr;
        return this;
    }

    public LtvBean setLen(int i10) {
        this.len = i10;
        return this;
    }

    public LtvBean setType(int i10) {
        this.type = i10;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.len);
            int i10 = this.version;
            int i11 = this.type;
            if (i10 == 0) {
                byteArrayOutputStream.write(i11);
            } else {
                byteArrayOutputStream.write(CHexConver.int2byte2(i11));
            }
            byte[] bArr = this.data;
            if (bArr != null) {
                byteArrayOutputStream.write(bArr);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "LtvBean{len=" + this.len + ", type=" + this.type + ", data=" + CHexConver.byte2HexStr(this.data) + '}';
    }

    public LtvBean(int i10) {
        this(i10, 0, 0, new byte[0]);
    }

    public LtvBean(int i10, byte[] bArr) {
        this((bArr == null ? 0 : bArr.length) + 1, i10, bArr);
    }

    public LtvBean(int i10, int i11, byte[] bArr) {
        this(0, i10, i11, bArr);
    }

    public LtvBean() {
        this(0, 0, new byte[0]);
    }

    public static List<LtvBean> parseLTVData(byte[] bArr) {
        return parseLTVData(0, bArr);
    }
}
