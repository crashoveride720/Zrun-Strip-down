package p004a3;

import com.efs.sdk.memleaksdk.monitor.internal.C8375b0;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p593r2.AbstractC17981i;
import p593r2.InterfaceC17979g;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0074c0 extends AbstractC17981i {

    /* JADX INFO: renamed from: i */
    public int[] f246i;

    /* JADX INFO: renamed from: j */
    public int[] f247j;

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: c */
    public void mo330c(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C18598a.m90016e(this.f247j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM87668l = m87668l(((iLimit - iPosition) / this.f92272b.f92270d) * this.f92273c.f92270d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                int iM90378O = (C18643w0.m90378O(this.f92272b.f92269c) * i10) + iPosition;
                int i11 = this.f92272b.f92269c;
                if (i11 == 2) {
                    byteBufferM87668l.putShort(byteBuffer.getShort(iM90378O));
                } else if (i11 == 3) {
                    byteBufferM87668l.put(byteBuffer.get(iM90378O));
                } else if (i11 == 4) {
                    byteBufferM87668l.putFloat(byteBuffer.getFloat(iM90378O));
                } else if (i11 == 21) {
                    C18643w0.m90389T0(byteBufferM87668l, C18643w0.m90396X(byteBuffer, iM90378O));
                } else {
                    if (i11 != 22) {
                        if (i11 == 268435456) {
                            byteBufferM87668l.putShort(byteBuffer.getShort(iM90378O));
                        } else if (i11 == 1342177280) {
                            C18643w0.m90389T0(byteBufferM87668l, C18643w0.m90396X(byteBuffer, iM90378O));
                        } else if (i11 != 1610612736) {
                            C8375b0.m44340a("Unexpected encoding: ", this.f92272b.f92269c);
                            return;
                        }
                    }
                    byteBufferM87668l.putInt(byteBuffer.getInt(iM90378O));
                }
            }
            iPosition += this.f92272b.f92270d;
        }
        byteBuffer.position(iLimit);
        byteBufferM87668l.flip();
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: h */
    public InterfaceC17979g.a mo331h(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        int[] iArr = this.f246i;
        if (iArr == null) {
            return InterfaceC17979g.a.f92266e;
        }
        if (!C18643w0.m90457x0(aVar.f92269c)) {
            throw new InterfaceC17979g.b(aVar);
        }
        boolean z10 = aVar.f92268b != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= aVar.f92268b) {
                throw new InterfaceC17979g.b("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", aVar);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new InterfaceC17979g.a(aVar.f92267a, iArr.length, aVar.f92269c) : InterfaceC17979g.a.f92266e;
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: i */
    public void mo332i() {
        this.f247j = this.f246i;
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: k */
    public void mo333k() {
        this.f247j = null;
        this.f246i = null;
    }

    /* JADX INFO: renamed from: m */
    public void m334m(int[] iArr) {
        this.f246i = iArr;
    }
}
