package p406j5;

import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p465lo.C15829a;

/* JADX INFO: renamed from: j5.j */
/* JADX INFO: loaded from: classes.dex */
public final class C14766j {
    /* JADX INFO: renamed from: a */
    public static final long m76541a(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        if (m76542b(interfaceC15633b) == 0) {
            return -1L;
        }
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("SELECT last_insert_rowid()");
        try {
            interfaceC15635dMo73562t1.mo73568r1();
            long j10 = interfaceC15635dMo73562t1.getLong(0);
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return j10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m76542b(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("SELECT changes()");
        try {
            interfaceC15635dMo73562t1.mo73568r1();
            int i10 = (int) interfaceC15635dMo73562t1.getLong(0);
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return i10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }
}
