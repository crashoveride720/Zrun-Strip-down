package p413jc;

import java.nio.ByteBuffer;
import p456ld.C15678a;
import p701wb.C19692g;

/* JADX INFO: renamed from: jc.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C14822h extends C19692g {

    /* JADX INFO: renamed from: i */
    public long f80766i;

    /* JADX INFO: renamed from: j */
    public int f80767j;

    /* JADX INFO: renamed from: k */
    public int f80768k;

    public C14822h() {
        super(2);
        this.f80768k = 32;
    }

    /* JADX INFO: renamed from: A */
    public long m76907A() {
        return this.f80766i;
    }

    /* JADX INFO: renamed from: B */
    public int m76908B() {
        return this.f80767j;
    }

    /* JADX INFO: renamed from: C */
    public boolean m76909C() {
        return this.f80767j > 0;
    }

    /* JADX INFO: renamed from: D */
    public void m76910D(int i10) {
        C15678a.m80389a(i10 > 0);
        this.f80768k = i10;
    }

    @Override // p701wb.C19692g, p701wb.AbstractC19686a
    /* JADX INFO: renamed from: f */
    public void mo76911f() {
        super.mo76911f();
        this.f80767j = 0;
    }

    /* JADX INFO: renamed from: x */
    public boolean m76912x(C19692g c19692g) {
        C15678a.m80389a(!c19692g.m94192u());
        C15678a.m80389a(!c19692g.m94172l());
        C15678a.m80389a(!c19692g.m94174n());
        if (!m76913y(c19692g)) {
            return false;
        }
        int i10 = this.f80767j;
        this.f80767j = i10 + 1;
        if (i10 == 0) {
            this.f98373e = c19692g.f98373e;
            if (c19692g.m94175o()) {
                m94176q(1);
            }
        }
        if (c19692g.m94173m()) {
            m94176q(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = c19692g.f98371c;
        if (byteBuffer != null) {
            m94190s(byteBuffer.remaining());
            this.f98371c.put(byteBuffer);
        }
        this.f80766i = c19692g.f98373e;
        return true;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m76913y(C19692g c19692g) {
        ByteBuffer byteBuffer;
        if (!m76909C()) {
            return true;
        }
        if (this.f80767j >= this.f80768k || c19692g.m94173m() != m94173m()) {
            return false;
        }
        ByteBuffer byteBuffer2 = c19692g.f98371c;
        return byteBuffer2 == null || (byteBuffer = this.f98371c) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* JADX INFO: renamed from: z */
    public long m76914z() {
        return this.f98373e;
    }
}
