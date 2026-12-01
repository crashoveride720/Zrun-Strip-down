package com.google.android.gms.internal.ads;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class yu5 extends yz0 {
    /* JADX INFO: renamed from: m */
    public static void m58370m(int i10, ByteBuffer byteBuffer) {
        float f10 = (float) (((double) i10) * 4.656612875245797E-10d);
        byteBuffer.putInt(Float.isNaN(f10) ? 0 : Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: b */
    public final void mo48072b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM58441f;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f60611b.f57389c;
        if (i11 == 2) {
            byteBufferM58441f = m58441f(i10 + i10);
            while (iPosition < iLimit) {
                m58370m(byteBuffer.getShort(iPosition) << 16, byteBufferM58441f);
                iPosition += 2;
            }
        } else if (i11 == 3) {
            byteBufferM58441f = m58441f(i10 * 4);
            while (iPosition < iLimit) {
                m58370m(((byteBuffer.get(iPosition) & 255) + ErrorCode.ERR_OUTPUT_EXCEPTION) << 24, byteBufferM58441f);
                iPosition++;
            }
        } else if (i11 == 21) {
            byteBufferM58441f = m58441f((i10 / 3) * 4);
            while (iPosition < iLimit) {
                byte b10 = byteBuffer.get(iPosition + 2);
                byte b11 = byteBuffer.get(iPosition + 1);
                byte b12 = byteBuffer.get(iPosition);
                m58370m((b10 << BTConstants.NOTIFY_TYPE_MEITUAN) | ((b11 & 255) << 16) | ((b12 & 255) << 8), byteBufferM58441f);
                iPosition += 3;
            }
        } else if (i11 == 22) {
            byteBufferM58441f = m58441f(i10);
            while (iPosition < iLimit) {
                m58370m(byteBuffer.getInt(iPosition), byteBufferM58441f);
                iPosition += 4;
            }
        } else if (i11 == 268435456) {
            byteBufferM58441f = m58441f(i10 + i10);
            while (iPosition < iLimit) {
                m58370m(Short.reverseBytes(byteBuffer.getShort(iPosition)) << 16, byteBufferM58441f);
                iPosition += 2;
            }
        } else if (i11 == 1342177280) {
            byteBufferM58441f = m58441f((i10 / 3) * 4);
            while (iPosition < iLimit) {
                byte b13 = byteBuffer.get(iPosition);
                byte b14 = byteBuffer.get(iPosition + 1);
                byte b15 = byteBuffer.get(iPosition + 2);
                m58370m((b13 << BTConstants.NOTIFY_TYPE_MEITUAN) | ((b14 & 255) << 16) | ((b15 & 255) << 8), byteBufferM58441f);
                iPosition += 3;
            }
        } else if (i11 == 1610612736) {
            byteBufferM58441f = m58441f(i10);
            while (iPosition < iLimit) {
                m58370m(Integer.reverseBytes(byteBuffer.getInt(iPosition)), byteBufferM58441f);
                iPosition += 4;
            }
        } else if (i11 == 1879048192) {
            byteBufferM58441f = m58441f(i10 / 2);
            while (iPosition < iLimit) {
                byteBufferM58441f.putFloat((float) byteBuffer.getDouble(iPosition));
                iPosition += 8;
            }
        } else if (i11 == 1895825408) {
            byteBufferM58441f = m58441f(i10);
            while (iPosition < iLimit) {
                byteBufferM58441f.putFloat(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition))));
                iPosition += 4;
            }
        } else {
            if (i11 != 1912602624) {
                C11759a0.m64510a();
                return;
            }
            byteBufferM58441f = m58441f(i10 / 2);
            while (iPosition < iLimit) {
                byteBufferM58441f.putFloat((float) Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition))));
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
            return i10 != 4 ? new tu0(tu0Var.f57387a, tu0Var.f57388b, 4) : tu0.f57386e;
        }
        throw new wx0("Unhandled input format:", tu0Var);
    }
}
