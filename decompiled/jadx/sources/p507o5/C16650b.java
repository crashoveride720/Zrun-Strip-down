package p507o5;

import kotlin.jvm.internal.C15526s;
import okhttp3.C16879c;
import p451l5.InterfaceC15634c;
import p474m5.InterfaceC15908d;
import p687vo.C19614g0;

/* JADX INFO: renamed from: o5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C16650b implements InterfaceC15634c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15908d f86545a;

    public C16650b(InterfaceC15908d interfaceC15908d) {
        interfaceC15908d.getClass();
        this.f86545a = interfaceC15908d;
    }

    @Override // p451l5.InterfaceC15634c
    /* JADX INFO: renamed from: b */
    public boolean mo6437b() {
        return true;
    }

    @Override // p451l5.InterfaceC15634c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C16649a mo6436a(String str) {
        str.getClass();
        String databaseName = this.f86545a.getDatabaseName();
        if (databaseName == null) {
            if (!C15526s.m79938b(str, ":memory:")) {
                C16879c.m84289a("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested.");
                return null;
            }
        } else if (!C15526s.m79938b(databaseName, str) && !C15526s.m79938b(C19614g0.m93898b1(databaseName, '/', null, 2, null), C19614g0.m93898b1(str, '/', null, 2, null))) {
            throw new IllegalArgumentException(("This driver is configured to open a database named '" + this.f86545a.getDatabaseName() + "' but '" + str + "' was requested.").toString());
        }
        return new C16649a(this.f86545a.mo75780V0());
    }
}
