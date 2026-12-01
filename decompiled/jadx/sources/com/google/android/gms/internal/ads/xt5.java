package com.google.android.gms.internal.ads;

import com.qix.library.sdk.BTConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class xt5 extends yz0 {

    /* JADX INFO: renamed from: i */
    public bd4 f59887i;

    /* JADX INFO: renamed from: j */
    public bd4 f59888j;

    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x010b  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: b */
    public final void mo48072b(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i10;
        int i11;
        int i12;
        boolean z10;
        int i13;
        int i14;
        bd4 bd4Var = this.f59888j;
        bd4Var.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM58441f = m58441f(((iLimit - iPosition) / this.f60611b.f57390d) * this.f60612c.f57390d);
        while (iPosition < iLimit) {
            for (int i15 = 0; i15 < bd4Var.m46927g(); i15++) {
                int iM52714i = (m93.m52714i(this.f60611b.f57389c) * bd4Var.m46928h(i15)) + iPosition;
                int i16 = this.f60611b.f57389c;
                if (i16 == 2) {
                    byteBufferM58441f.putShort(byteBuffer.getShort(iM52714i));
                } else if (i16 == 3) {
                    byteBufferM58441f.put(byteBuffer.get(iM52714i));
                } else if (i16 == 4) {
                    byteBufferM58441f.putFloat(byteBuffer.getFloat(iM52714i));
                } else if (i16 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i10 = iM52714i;
                    } else {
                        i10 = iM52714i + 2;
                    }
                    byte b10 = byteBuffer.get(i10);
                    byte b11 = byteBuffer.get(iM52714i + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iM52714i += 2;
                    }
                    i11 = ((b10 << BTConstants.NOTIFY_TYPE_MEITUAN) & (-16777216)) | ((b11 << 16) & 16711680) | ((byteBuffer.get(iM52714i) << 8) & 65280);
                    i12 = i11 >> 8;
                    if ((i12 & (-16777216)) != 0 || (i12 & (-8388608)) == -8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    g64.m49635f(z10, "Value out of range of 24-bit integer: %s", Integer.toHexString(i12));
                    g64.m49630a(byteBufferM58441f.remaining() >= 3);
                    if (byteBufferM58441f.order() == byteOrder) {
                        i13 = (i11 >> 24) & 255;
                    } else {
                        i13 = i12 & 255;
                    }
                    byte b12 = (byte) i13;
                    int i17 = (i11 >> 16) & 255;
                    if (byteBufferM58441f.order() == byteOrder) {
                        i14 = i12 & 255;
                    } else {
                        i14 = (i11 >> 24) & 255;
                    }
                    byteBufferM58441f.put(b12).put((byte) i17).put((byte) i14);
                } else if (i16 == 22) {
                    byteBufferM58441f.putInt(byteBuffer.getInt(iM52714i));
                } else if (i16 == 268435456) {
                    byteBufferM58441f.putShort(byteBuffer.getShort(iM52714i));
                } else if (i16 == 1342177280) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i10 = iM52714i;
                    } else {
                        i10 = iM52714i + 2;
                    }
                    byte b13 = byteBuffer.get(i10);
                    byte b14 = byteBuffer.get(iM52714i + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iM52714i += 2;
                    }
                    i11 = ((b13 << BTConstants.NOTIFY_TYPE_MEITUAN) & (-16777216)) | ((b14 << 16) & 16711680) | ((byteBuffer.get(iM52714i) << 8) & 65280);
                    i12 = i11 >> 8;
                    if ((i12 & (-16777216)) != 0) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    g64.m49635f(z10, "Value out of range of 24-bit integer: %s", Integer.toHexString(i12));
                    g64.m49630a(byteBufferM58441f.remaining() >= 3);
                    if (byteBufferM58441f.order() == byteOrder) {
                        i13 = (i11 >> 24) & 255;
                    } else {
                        i13 = i12 & 255;
                    }
                    byte b15 = (byte) i13;
                    int i18 = (i11 >> 16) & 255;
                    if (byteBufferM58441f.order() == byteOrder) {
                        i14 = i12 & 255;
                    } else {
                        i14 = (i11 >> 24) & 255;
                    }
                    byteBufferM58441f.put(b15).put((byte) i18).put((byte) i14);
                } else if (i16 != 1610612736) {
                    if (i16 != 1879048192) {
                        if (i16 == 1895825408) {
                            byteBufferM58441f.putFloat(byteBuffer.getFloat(iM52714i));
                        } else if (i16 != 1912602624) {
                            qq2.m54794a(String.valueOf(i16).length() + 21, "Unexpected encoding: ", i16);
                            return;
                        }
                    }
                    byteBufferM58441f.putDouble(byteBuffer.getDouble(iM52714i));
                } else {
                    byteBufferM58441f.putInt(byteBuffer.getInt(iM52714i));
                }
            }
            iPosition += this.f60611b.f57390d;
        }
        byteBuffer.position(iLimit);
        byteBufferM58441f.flip();
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: h */
    public final tu0 mo48562h(tu0 tu0Var) throws wx0 {
        bd4 bd4Var = this.f59887i;
        if (bd4Var == null) {
            return tu0.f57386e;
        }
        int i10 = tu0Var.f57389c;
        if (!m93.m52710e(i10)) {
            throw new wx0("Unhandled input format:", tu0Var);
        }
        int iM46927g = bd4Var.m46927g();
        int i11 = tu0Var.f57388b;
        boolean z10 = i11 != iM46927g;
        int i12 = 0;
        while (i12 < iM46927g) {
            int iM46928h = bd4Var.m46928h(i12);
            if (iM46928h >= i11) {
                String string = bd4Var.toString();
                StringBuilder sb2 = new StringBuilder(string.length() + 59);
                sb2.append("Channel map (");
                sb2.append(string);
                sb2.append(") trying to access non-existent input channel.");
                throw new wx0(sb2.toString(), tu0Var);
            }
            z10 |= iM46928h != i12;
            i12++;
        }
        return z10 ? new tu0(tu0Var.f57387a, iM46927g, i10) : tu0.f57386e;
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: k */
    public final void mo55853k(vw0 vw0Var) {
        this.f59888j = this.f59887i;
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: l */
    public final void mo55854l() {
        this.f59888j = null;
        this.f59887i = null;
    }

    /* JADX INFO: renamed from: m */
    public final void m57976m(bd4 bd4Var) {
        this.f59887i = bd4Var;
    }
}
