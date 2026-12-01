package com.google.android.gms.internal.ads;

import com.baidu.mapapi.UIMsg;
import com.qix.library.command.CommandCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ru5 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f55827d = {79, 103, 103, CommandCode.COMMAND_SHAVE_SWITCH, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, CommandCode.COMMAND_SET_PUSH_DIAL, -43, CommandCode.COMMAND_RET_UPDATE_RESULT, -9, 1, 19, 79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_BIND_QR_CODE, 101, CommandCode.COMMAND_RET_BIND, 100, 1, 2, CommandCode.COMMAND_RET_BF_DATA, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e */
    public static final byte[] f55828e = {79, 103, 103, CommandCode.COMMAND_SHAVE_SWITCH, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, CommandCode.COMMAND_SHAVE_SWITCH, 1, 16, 79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_RET_BIND, 103, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    public ByteBuffer f55829a = xy0.f59964a;

    /* JADX INFO: renamed from: c */
    public int f55831c = 0;

    /* JADX INFO: renamed from: b */
    public int f55830b = 2;

    /* JADX INFO: renamed from: c */
    public static final void m55301c(ByteBuffer byteBuffer, long j10, int i10, int i11, boolean z10) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put(CommandCode.COMMAND_SHAVE_SWITCH);
        byteBuffer.put((byte) 0);
        byteBuffer.put(true != z10 ? (byte) 0 : (byte) 2);
        byteBuffer.putLong(j10);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i10);
        byteBuffer.putInt(0);
        byteBuffer.put(jd4.m51270a(i11));
    }

    /* JADX INFO: renamed from: a */
    public final void m55302a(wi5 wi5Var, List list) {
        int length;
        ByteBuffer byteBuffer;
        int i10;
        ByteBuffer byteBuffer2 = wi5Var.f59110d;
        byteBuffer2.getClass();
        if (byteBuffer2.limit() - wi5Var.f59110d.position() == 0) {
            return;
        }
        byte[] bArr = null;
        if (this.f55830b == 2 && (list.size() == 1 || list.size() == 3)) {
            bArr = (byte[]) list.get(0);
        }
        ByteBuffer byteBuffer3 = wi5Var.f59110d;
        int iPosition = byteBuffer3.position();
        int iLimit = byteBuffer3.limit();
        int i11 = iLimit - iPosition;
        int i12 = (i11 + 255) / 255;
        int i13 = i12 + 27 + i11;
        if (this.f55830b == 2) {
            length = bArr != null ? bArr.length + 28 : 47;
            i13 += length + 44;
        } else {
            length = 0;
        }
        if (this.f55829a.capacity() < i13) {
            this.f55829a = ByteBuffer.allocate(i13).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f55829a.clear();
        }
        ByteBuffer byteBuffer4 = this.f55829a;
        if (this.f55830b == 2) {
            if (bArr != null) {
                byteBuffer = byteBuffer4;
                i10 = 22;
                m55301c(byteBuffer, 0L, 0, 1, true);
                int length2 = bArr.length;
                byteBuffer.put(jd4.m51270a(length2));
                byteBuffer.put(bArr);
                int i14 = length2 + 28;
                byteBuffer.putInt(22, m93.m52717l(byteBuffer.array(), byteBuffer.arrayOffset(), i14, 0));
                byteBuffer.position(i14);
            } else {
                byteBuffer = byteBuffer4;
                i10 = 22;
                byteBuffer.put(f55827d);
            }
            byteBuffer.put(f55828e);
        } else {
            byteBuffer = byteBuffer4;
            i10 = 22;
        }
        int iM53387c = this.f55831c + nc4.m53387c(byteBuffer3);
        this.f55831c = iM53387c;
        int i15 = i10;
        ByteBuffer byteBuffer5 = byteBuffer;
        m55301c(byteBuffer5, iM53387c, this.f55830b, i12, false);
        for (int i16 = 0; i16 < i12; i16++) {
            if (i11 >= 255) {
                byteBuffer5.put((byte) -1);
                i11 += UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
            } else {
                byteBuffer5.put((byte) i11);
                i11 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBuffer5.put(byteBuffer3.get(iPosition));
            iPosition++;
        }
        byteBuffer3.position(byteBuffer3.limit());
        byteBuffer5.flip();
        if (this.f55830b == 2) {
            byteBuffer5.putInt(length + 66, m93.m52717l(byteBuffer5.array(), byteBuffer5.arrayOffset() + length + 44, byteBuffer5.limit() - byteBuffer5.position(), 0));
        } else {
            byteBuffer5.putInt(i15, m93.m52717l(byteBuffer5.array(), byteBuffer5.arrayOffset(), byteBuffer5.limit() - byteBuffer5.position(), 0));
        }
        this.f55830b++;
        this.f55829a = byteBuffer5;
        wi5Var.mo54705a();
        wi5Var.m57432k(this.f55829a.remaining());
        wi5Var.f59110d.put(this.f55829a);
        wi5Var.m57434m();
    }

    /* JADX INFO: renamed from: b */
    public final void m55303b() {
        this.f55829a = xy0.f59964a;
        this.f55831c = 0;
        this.f55830b = 2;
    }
}
