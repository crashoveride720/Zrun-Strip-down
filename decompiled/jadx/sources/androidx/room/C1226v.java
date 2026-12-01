package androidx.room;

import android.content.Context;
import kotlin.jvm.internal.C15526s;
import p490n6.C16412h0;
import p687vo.C19614g0;

/* JADX INFO: renamed from: androidx.room.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1226v {

    /* JADX INFO: renamed from: a */
    public static final C1226v f5700a = new C1226v();

    /* JADX INFO: renamed from: a */
    public static final <T extends AbstractC1189c0> AbstractC1189c0.a<T> m6615a(Context context, Class<T> cls, String str) {
        context.getClass();
        cls.getClass();
        if (str == null || C19614g0.m93923o0(str)) {
            C16412h0.m82600a("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            return null;
        }
        if (!C15526s.m79938b(str, ":memory:")) {
            return new AbstractC1189c0.a<>(context, cls, str);
        }
        C16412h0.m82600a("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final <T extends AbstractC1189c0> AbstractC1189c0.a<T> m6616b(Context context, Class<T> cls) {
        context.getClass();
        cls.getClass();
        return new AbstractC1189c0.a<>(context, cls, null);
    }
}
