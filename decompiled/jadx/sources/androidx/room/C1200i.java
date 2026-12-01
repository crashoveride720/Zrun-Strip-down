package androidx.room;

import android.database.SQLException;
import kotlin.jvm.internal.C15509j;
import p451l5.InterfaceC15633b;
import p687vo.C19614g0;

/* JADX INFO: renamed from: androidx.room.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1200i<T> {

    /* JADX INFO: renamed from: c */
    public static final a f5587c = new a(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1196g<T> f5588a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1192e<T> f5589b;

    public C1200i(AbstractC1196g<T> abstractC1196g, AbstractC1192e<T> abstractC1192e) {
        abstractC1196g.getClass();
        abstractC1192e.getClass();
        this.f5588a = abstractC1196g;
        this.f5589b = abstractC1192e;
    }

    /* JADX INFO: renamed from: a */
    public final void m6506a(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message == null) {
            throw sQLException;
        }
        if (!C19614g0.m93891Y(message, "unique", true) && !C19614g0.m93895a0(message, "2067", false, 2, null) && !C19614g0.m93895a0(message, "1555", false, 2, null)) {
            throw sQLException;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6507b(InterfaceC15633b interfaceC15633b, T t10) throws Exception {
        interfaceC15633b.getClass();
        try {
            this.f5588a.m6499d(interfaceC15633b, t10);
        } catch (SQLException e10) {
            m6506a(e10);
            this.f5589b.m6486c(interfaceC15633b, t10);
        }
    }

    /* JADX INFO: renamed from: androidx.room.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
