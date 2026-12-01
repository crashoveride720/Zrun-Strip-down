package p343g2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: g2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13814b extends C13815c {
    /* JADX INFO: renamed from: h */
    public static C13814b m73301h(ByteBuffer byteBuffer) {
        return m73302i(byteBuffer, new C13814b());
    }

    /* JADX INFO: renamed from: i */
    public static C13814b m73302i(ByteBuffer byteBuffer, C13814b c13814b) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return c13814b.m73303f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    /* JADX INFO: renamed from: f */
    public C13814b m73303f(int i10, ByteBuffer byteBuffer) {
        m73304g(i10, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m73304g(int i10, ByteBuffer byteBuffer) {
        m73310c(i10, byteBuffer);
    }

    /* JADX INFO: renamed from: j */
    public C13813a m73305j(C13813a c13813a, int i10) {
        int iM73309b = m73309b(6);
        if (iM73309b != 0) {
            return c13813a.m73292f(m73308a(m73311d(iM73309b) + (i10 * 4)), this.f76781b);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public int m73306k() {
        int iM73309b = m73309b(6);
        if (iM73309b != 0) {
            return m73312e(iM73309b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public int m73307l() {
        int iM73309b = m73309b(4);
        if (iM73309b != 0) {
            return this.f76781b.getInt(iM73309b + this.f76780a);
        }
        return 0;
    }
}
