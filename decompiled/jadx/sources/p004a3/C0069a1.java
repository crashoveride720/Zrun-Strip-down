package p004a3;

import com.baidu.mapapi.UIMsg;
import com.qix.library.command.CommandCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import ng.C16478i;
import p472m3.C15874h0;
import p593r2.InterfaceC17979g;
import p631t2.C18598a;
import p631t2.C18643w0;
import p692w2.C19652f;

/* JADX INFO: renamed from: a3.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0069a1 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f206d = {79, 103, 103, CommandCode.COMMAND_SHAVE_SWITCH, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, CommandCode.COMMAND_SET_PUSH_DIAL, -43, CommandCode.COMMAND_RET_UPDATE_RESULT, -9, 1, 19, 79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_BIND_QR_CODE, 101, CommandCode.COMMAND_RET_BIND, 100, 1, 2, CommandCode.COMMAND_RET_BF_DATA, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e */
    public static final byte[] f207e = {79, 103, 103, CommandCode.COMMAND_SHAVE_SWITCH, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, CommandCode.COMMAND_SHAVE_SWITCH, 1, 16, 79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_RET_BIND, 103, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    public ByteBuffer f208a = InterfaceC17979g.f92265a;

    /* JADX INFO: renamed from: c */
    public int f210c = 0;

    /* JADX INFO: renamed from: b */
    public int f209b = 2;

    /* JADX INFO: renamed from: a */
    public void m289a(C19652f c19652f, List<byte[]> list) {
        C18598a.m90016e(c19652f.f98245d);
        if (c19652f.f98245d.limit() - c19652f.f98245d.position() == 0) {
            return;
        }
        this.f208a = m290b(c19652f.f98245d, (this.f209b == 2 && (list.size() == 1 || list.size() == 3)) ? list.get(0) : null);
        c19652f.mo9047f();
        c19652f.m94057t(this.f208a.remaining());
        c19652f.f98245d.put(this.f208a);
        c19652f.m94058u();
    }

    /* JADX INFO: renamed from: b */
    public final ByteBuffer m290b(ByteBuffer byteBuffer, byte[] bArr) {
        int i10;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i11 = iLimit - iPosition;
        int i12 = (i11 + 255) / 255;
        int length = i12 + 27 + i11;
        if (this.f209b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f206d.length;
            length += f207e.length + length2;
            i10 = length2;
        } else {
            i10 = 0;
        }
        ByteBuffer byteBufferM291c = m291c(length);
        if (this.f209b == 2) {
            if (bArr != null) {
                m293e(byteBufferM291c, bArr);
            } else {
                byteBufferM291c.put(f206d);
            }
            byteBufferM291c.put(f207e);
        }
        int iM81212j = this.f210c + C15874h0.m81212j(byteBuffer);
        this.f210c = iM81212j;
        m294f(byteBufferM291c, iM81212j, this.f209b, i12, false);
        for (int i13 = 0; i13 < i12; i13++) {
            if (i11 >= 255) {
                byteBufferM291c.put((byte) -1);
                i11 += UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
            } else {
                byteBufferM291c.put((byte) i11);
                i11 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferM291c.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM291c.flip();
        if (this.f209b == 2) {
            byte[] bArrArray = byteBufferM291c.array();
            int iArrayOffset = byteBufferM291c.arrayOffset() + i10;
            byte[] bArr2 = f207e;
            byteBufferM291c.putInt(i10 + bArr2.length + 22, C18643w0.m90452v(bArrArray, iArrayOffset + bArr2.length, byteBufferM291c.limit() - byteBufferM291c.position(), 0));
        } else {
            byteBufferM291c.putInt(22, C18643w0.m90452v(byteBufferM291c.array(), byteBufferM291c.arrayOffset(), byteBufferM291c.limit() - byteBufferM291c.position(), 0));
        }
        this.f209b++;
        return byteBufferM291c;
    }

    /* JADX INFO: renamed from: c */
    public final ByteBuffer m291c(int i10) {
        if (this.f208a.capacity() < i10) {
            this.f208a = ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f208a.clear();
        }
        return this.f208a;
    }

    /* JADX INFO: renamed from: d */
    public void m292d() {
        this.f208a = InterfaceC17979g.f92265a;
        this.f210c = 0;
        this.f209b = 2;
    }

    /* JADX INFO: renamed from: e */
    public final void m293e(ByteBuffer byteBuffer, byte[] bArr) {
        m294f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(C16478i.m82803a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, C18643w0.m90452v(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    /* JADX INFO: renamed from: f */
    public final void m294f(ByteBuffer byteBuffer, long j10, int i10, int i11, boolean z10) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put(CommandCode.COMMAND_SHAVE_SWITCH);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z10 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j10);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i10);
        byteBuffer.putInt(0);
        byteBuffer.put(C16478i.m82803a(i11));
    }
}
