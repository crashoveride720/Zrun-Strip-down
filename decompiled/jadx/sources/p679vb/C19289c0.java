package p679vb;

import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import p456ld.C15703m0;

/* JADX INFO: renamed from: vb.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19289c0 extends AbstractC19318w {

    /* JADX INFO: renamed from: i */
    public static final int f97450i = Float.floatToIntBits(Float.NaN);

    /* JADX INFO: renamed from: l */
    public static void m93180l(int i10, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i10) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f97450i) {
            iFloatToIntBits = Float.floatToIntBits(LlmConfig.TEMPERATURE_MIN);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: c */
    public void mo93181c(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM93365k;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f97639b.f97500c;
        if (i11 == 536870912) {
            byteBufferM93365k = m93365k((i10 / 3) * 4);
            while (iPosition < iLimit) {
                m93180l(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferM93365k);
                iPosition += 3;
            }
        } else {
            if (i11 != 805306368) {
                C11759a0.m64510a();
                return;
            }
            byteBufferM93365k = m93365k(i10);
            while (iPosition < iLimit) {
                m93180l((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferM93365k);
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
        if (C15703m0.m80643n0(i10)) {
            return i10 != 4 ? new InterfaceC19296g.a(aVar.f97498a, aVar.f97499b, 4) : InterfaceC19296g.a.f97497e;
        }
        throw new InterfaceC19296g.b(aVar);
    }
}
