package p451l5;

import android.database.SQLException;
import p465lo.C15829a;

/* JADX INFO: renamed from: l5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15632a {
    /* JADX INFO: renamed from: a */
    public static final void m80246a(InterfaceC15633b interfaceC15633b, String str) throws Exception {
        interfaceC15633b.getClass();
        str.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73568r1();
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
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
    public static final Void m80247b(int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error code: " + i10);
        if (str != null) {
            sb2.append(", message: ".concat(str));
        }
        throw new SQLException(sb2.toString());
    }
}
