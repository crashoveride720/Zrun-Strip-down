package com.google.android.gms.internal.ads;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class e61 extends yz0 {
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: b */
    public final void mo48072b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f60611b.f57389c;
        if (i11 == 3) {
            i10 += i10;
        } else if (i11 == 4) {
            i10 /= 2;
        } else {
            if (i11 != 21) {
                if (i11 == 22) {
                    i10 /= 2;
                } else if (i11 != 268435456) {
                    if (i11 != 1342177280) {
                        if (i11 == 1610612736) {
                            i10 /= 2;
                        } else {
                            if (i11 != 1879048192) {
                                if (i11 == 1895825408) {
                                    i10 /= 2;
                                } else if (i11 != 1912602624) {
                                    C11759a0.m64510a();
                                    return;
                                }
                            }
                            i10 /= 4;
                        }
                    }
                }
            }
            i10 /= 3;
            i10 += i10;
        }
        ByteBuffer byteBufferM58441f = m58441f(i10);
        int i12 = this.f60611b.f57389c;
        if (i12 == 3) {
            while (iPosition < iLimit) {
                byteBufferM58441f.put((byte) 0);
                byteBufferM58441f.put((byte) ((byteBuffer.get(iPosition) & 255) + ErrorCode.ERR_OUTPUT_EXCEPTION));
                iPosition++;
            }
        } else if (i12 == 4) {
            while (iPosition < iLimit) {
                float f10 = byteBuffer.getFloat(iPosition);
                String str = m93.f52494a;
                short sMax = (short) (Math.max(-1.0f, Math.min(f10, 1.0f)) * 32767.0f);
                byteBufferM58441f.put((byte) (sMax & 255));
                byteBufferM58441f.put((byte) ((sMax >> 8) & 255));
                iPosition += 4;
            }
        } else if (i12 == 21) {
            while (iPosition < iLimit) {
                byteBufferM58441f.put(byteBuffer.get(iPosition + 1));
                byteBufferM58441f.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i12 == 22) {
            while (iPosition < iLimit) {
                byteBufferM58441f.put(byteBuffer.get(iPosition + 2));
                byteBufferM58441f.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i12 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM58441f.put(byteBuffer.get(iPosition + 1));
                byteBufferM58441f.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i12 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferM58441f.put(byteBuffer.get(iPosition + 1));
                byteBufferM58441f.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else if (i12 == 1610612736) {
            while (iPosition < iLimit) {
                byteBufferM58441f.put(byteBuffer.get(iPosition + 1));
                byteBufferM58441f.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        } else if (i12 == 1879048192) {
            while (iPosition < iLimit) {
                short sM52692M = (short) (m93.m52692M(byteBuffer.getDouble(iPosition), -1.0d, 1.0d) * 32767.0d);
                byteBufferM58441f.put((byte) (sM52692M & 255));
                byteBufferM58441f.put((byte) ((sM52692M >> 8) & 255));
                iPosition += 8;
            }
        } else if (i12 == 1895825408) {
            while (iPosition < iLimit) {
                float fIntBitsToFloat = Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition)));
                String str2 = m93.f52494a;
                short sMax2 = (short) (Math.max(-1.0f, Math.min(fIntBitsToFloat, 1.0f)) * 32767.0f);
                byteBufferM58441f.put((byte) (sMax2 & 255));
                byteBufferM58441f.put((byte) ((sMax2 >> 8) & 255));
                iPosition += 4;
            }
        } else {
            if (i12 != 1912602624) {
                C11759a0.m64510a();
                return;
            }
            while (iPosition < iLimit) {
                short sM52692M2 = (short) (m93.m52692M(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition))), -1.0d, 1.0d) * 32767.0d);
                byteBufferM58441f.put((byte) (sM52692M2 & 255));
                byteBufferM58441f.put((byte) ((sM52692M2 >> 8) & 255));
                iPosition += 8;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM58441f.flip();
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: h */
    public final tu0 mo48562h(tu0 tu0Var) throws wx0 {
        int i10 = tu0Var.f57389c;
        if (m93.m52710e(i10)) {
            return i10 != 2 ? new tu0(tu0Var.f57387a, tu0Var.f57388b, 2) : tu0.f57386e;
        }
        throw new wx0("Unhandled input format:", tu0Var);
    }
}
