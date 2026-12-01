package p004a3;

import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import p593r2.AbstractC17981i;
import p593r2.InterfaceC17979g;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0078d1 extends AbstractC17981i {

    /* JADX INFO: renamed from: i */
    public static final int f262i = Float.floatToIntBits(Float.NaN);

    /* JADX INFO: renamed from: m */
    public static void m358m(int i10, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i10) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f262i) {
            iFloatToIntBits = Float.floatToIntBits(LlmConfig.TEMPERATURE_MIN);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: c */
    public void mo330c(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM87668l;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f92272b.f92269c;
        if (i11 == 21) {
            byteBufferM87668l = m87668l((i10 / 3) * 4);
            while (iPosition < iLimit) {
                m358m(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferM87668l);
                iPosition += 3;
            }
        } else if (i11 == 22) {
            byteBufferM87668l = m87668l(i10);
            while (iPosition < iLimit) {
                m358m((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferM87668l);
                iPosition += 4;
            }
        } else if (i11 == 1342177280) {
            byteBufferM87668l = m87668l((i10 / 3) * 4);
            while (iPosition < iLimit) {
                m358m(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferM87668l);
                iPosition += 3;
            }
        } else {
            if (i11 != 1610612736) {
                C11759a0.m64510a();
                return;
            }
            byteBufferM87668l = m87668l(i10);
            while (iPosition < iLimit) {
                m358m((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferM87668l);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM87668l.flip();
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: h */
    public InterfaceC17979g.a mo331h(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        int i10 = aVar.f92269c;
        if (C18643w0.m90455w0(i10)) {
            return i10 != 4 ? new InterfaceC17979g.a(aVar.f92267a, aVar.f92268b, 4) : InterfaceC17979g.a.f92266e;
        }
        throw new InterfaceC17979g.b(aVar);
    }
}
