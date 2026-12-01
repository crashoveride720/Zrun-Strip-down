package p343g2;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: g2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13813a extends C13815c {
    /* JADX INFO: renamed from: f */
    public C13813a m73292f(int i10, ByteBuffer byteBuffer) {
        m73293g(i10, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m73293g(int i10, ByteBuffer byteBuffer) {
        m73310c(i10, byteBuffer);
    }

    /* JADX INFO: renamed from: h */
    public int m73294h(int i10) {
        int iM73309b = m73309b(16);
        if (iM73309b != 0) {
            return this.f76781b.getInt(m73311d(iM73309b) + (i10 * 4));
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public int m73295i() {
        int iM73309b = m73309b(16);
        if (iM73309b != 0) {
            return m73312e(iM73309b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public boolean m73296j() {
        int iM73309b = m73309b(6);
        return (iM73309b == 0 || this.f76781b.get(iM73309b + this.f76780a) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public short m73297k() {
        int iM73309b = m73309b(14);
        if (iM73309b != 0) {
            return this.f76781b.getShort(iM73309b + this.f76780a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: l */
    public int m73298l() {
        int iM73309b = m73309b(4);
        if (iM73309b != 0) {
            return this.f76781b.getInt(iM73309b + this.f76780a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public short m73299m() {
        int iM73309b = m73309b(8);
        if (iM73309b != 0) {
            return this.f76781b.getShort(iM73309b + this.f76780a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: n */
    public short m73300n() {
        int iM73309b = m73309b(12);
        if (iM73309b != 0) {
            return this.f76781b.getShort(iM73309b + this.f76780a);
        }
        return (short) 0;
    }
}
