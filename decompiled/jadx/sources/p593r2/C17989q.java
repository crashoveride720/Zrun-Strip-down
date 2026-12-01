package p593r2;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import p631t2.C18643w0;

/* JADX INFO: renamed from: r2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C17989q extends AbstractC17981i {
    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: c */
    public void mo330c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f92272b.f92269c;
        if (i11 == 3) {
            i10 *= 2;
        } else if (i11 == 4) {
            i10 /= 2;
        } else {
            if (i11 != 21) {
                if (i11 == 22) {
                    i10 /= 2;
                } else if (i11 != 268435456) {
                    if (i11 != 1342177280) {
                        if (i11 != 1610612736) {
                            C11759a0.m64510a();
                            return;
                        }
                        i10 /= 2;
                    }
                }
            }
            i10 /= 3;
            i10 *= 2;
        }
        ByteBuffer byteBufferM87668l = m87668l(i10);
        int i12 = this.f92272b.f92269c;
        if (i12 == 3) {
            while (iPosition < iLimit) {
                byteBufferM87668l.put((byte) 0);
                byteBufferM87668l.put((byte) ((byteBuffer.get(iPosition) & 255) + ErrorCode.ERR_OUTPUT_EXCEPTION));
                iPosition++;
            }
        } else if (i12 == 4) {
            while (iPosition < iLimit) {
                short sM90434m = (short) (C18643w0.m90434m(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM87668l.put((byte) (sM90434m & 255));
                byteBufferM87668l.put((byte) ((sM90434m >> 8) & 255));
                iPosition += 4;
            }
        } else if (i12 == 21) {
            while (iPosition < iLimit) {
                byteBufferM87668l.put(byteBuffer.get(iPosition + 1));
                byteBufferM87668l.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i12 == 22) {
            while (iPosition < iLimit) {
                byteBufferM87668l.put(byteBuffer.get(iPosition + 2));
                byteBufferM87668l.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i12 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM87668l.put(byteBuffer.get(iPosition + 1));
                byteBufferM87668l.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i12 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferM87668l.put(byteBuffer.get(iPosition + 1));
                byteBufferM87668l.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else {
            if (i12 != 1610612736) {
                C11759a0.m64510a();
                return;
            }
            while (iPosition < iLimit) {
                byteBufferM87668l.put(byteBuffer.get(iPosition + 1));
                byteBufferM87668l.put(byteBuffer.get(iPosition));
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
        if (i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4) {
            return i10 != 2 ? new InterfaceC17979g.a(aVar.f92267a, aVar.f92268b, 2) : InterfaceC17979g.a.f92266e;
        }
        throw new InterfaceC17979g.b(aVar);
    }
}
