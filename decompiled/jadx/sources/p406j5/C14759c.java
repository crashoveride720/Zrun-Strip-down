package p406j5;

import java.util.List;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p465lo.C15829a;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p765yn.C20802q;

/* JADX INFO: renamed from: j5.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C14759c {
    /* JADX INFO: renamed from: a */
    public static final void m76513a(InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        List listM97716c = C20802q.m97716c();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (interfaceC15635dMo73562t1.mo73568r1()) {
            try {
                listM97716c.add(interfaceC15635dMo73562t1.mo73565a1(0));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                    throw th3;
                }
            }
        }
        C20221e0 c20221e0 = C20221e0.f100007a;
        C15829a.m80880a(interfaceC15635dMo73562t1, null);
        for (String str : C20802q.m97714a(listM97716c)) {
            if (C19606c0.m93828U(str, "room_fts_content_sync_", false, 2, null)) {
                C15632a.m80246a(interfaceC15633b, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }
}
