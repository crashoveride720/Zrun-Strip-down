package p679vb;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import p456ld.C15703m0;

/* JADX INFO: renamed from: vb.g0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19297g0 extends AbstractC19318w {
    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: c */
    public void mo93181c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f97639b.f97500c;
        if (i11 == 3) {
            i10 *= 2;
        } else if (i11 == 4) {
            i10 /= 2;
        } else if (i11 != 268435456) {
            if (i11 != 536870912) {
                if (i11 != 805306368) {
                    C11759a0.m64510a();
                    return;
                }
                i10 /= 2;
            } else {
                i10 /= 3;
                i10 *= 2;
            }
        }
        ByteBuffer byteBufferM93365k = m93365k(i10);
        int i12 = this.f97639b.f97500c;
        if (i12 == 3) {
            while (iPosition < iLimit) {
                byteBufferM93365k.put((byte) 0);
                byteBufferM93365k.put((byte) ((byteBuffer.get(iPosition) & 255) + ErrorCode.ERR_OUTPUT_EXCEPTION));
                iPosition++;
            }
        } else if (i12 == 4) {
            while (iPosition < iLimit) {
                short sM80644o = (short) (C15703m0.m80644o(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM93365k.put((byte) (sM80644o & 255));
                byteBufferM93365k.put((byte) ((sM80644o >> 8) & 255));
                iPosition += 4;
            }
        } else if (i12 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM93365k.put(byteBuffer.get(iPosition + 1));
                byteBufferM93365k.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i12 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferM93365k.put(byteBuffer.get(iPosition + 1));
                byteBufferM93365k.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i12 != 805306368) {
                C11759a0.m64510a();
                return;
            }
            while (iPosition < iLimit) {
                byteBufferM93365k.put(byteBuffer.get(iPosition + 2));
                byteBufferM93365k.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM93365k.flip();
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: g */
    public InterfaceC19296g.a mo93182g(InterfaceC19296g.a aVar) throws InterfaceC19296g.b {
        int i10 = aVar.f97500c;
        if (i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 536870912 || i10 == 805306368 || i10 == 4) {
            return i10 != 2 ? new InterfaceC19296g.a(aVar.f97498a, aVar.f97499b, 2) : InterfaceC19296g.a.f97497e;
        }
        throw new InterfaceC19296g.b(aVar);
    }
}
