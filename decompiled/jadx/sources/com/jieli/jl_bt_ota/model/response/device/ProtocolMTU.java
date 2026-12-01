package com.jieli.jl_bt_ota.model.response.device;

import com.jieli.jl_bt_ota.interfaces.command.IDataOp;
import com.jieli.jl_bt_ota.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ProtocolMTU implements IDataOp {
    private int sendMtu = 530;
    private int receiveMtu = 530;

    public int getReceiveMtu() {
        return this.receiveMtu;
    }

    public int getSendMtu() {
        return this.sendMtu;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (bArr.length == 2) {
            short s10 = byteBufferWrap.getShort();
            setSendMtu(s10).setReceiveMtu(s10);
        } else {
            setSendMtu(byteBufferWrap.getShort()).setReceiveMtu(byteBufferWrap.getShort());
        }
        return byteBufferWrap.position();
    }

    public ProtocolMTU setReceiveMtu(int i10) {
        this.receiveMtu = i10;
        return this;
    }

    public ProtocolMTU setSendMtu(int i10) {
        this.sendMtu = i10;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.int2byte2(this.sendMtu));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.receiveMtu));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "ProtocolMTU{sendMtu=" + this.sendMtu + ", receiveMtu=" + this.receiveMtu + '}';
    }
}
