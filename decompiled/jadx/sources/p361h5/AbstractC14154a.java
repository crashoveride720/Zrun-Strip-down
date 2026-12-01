package p361h5;

import p451l5.InterfaceC15633b;
import p474m5.InterfaceC15907c;
import p507o5.C16649a;
import p739xn.C20231m;

/* JADX INFO: renamed from: h5.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14154a {
    public final int endVersion;
    public final int startVersion;

    public AbstractC14154a(int i10, int i11) {
        this.startVersion = i10;
        this.endVersion = i11;
    }

    public void migrate(InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        if (!(interfaceC15633b instanceof C16649a)) {
            throw new C20231m("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        migrate(((C16649a) interfaceC15633b).m83460g());
    }

    public void migrate(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        throw new C20231m("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
