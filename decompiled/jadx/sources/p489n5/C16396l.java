package p489n5;

import android.database.sqlite.SQLiteStatement;
import p474m5.InterfaceC15911g;

/* JADX INFO: renamed from: n5.l */
/* JADX INFO: loaded from: classes.dex */
public final class C16396l extends C16395k implements InterfaceC15911g {

    /* JADX INFO: renamed from: b */
    public final SQLiteStatement f85732b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16396l(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        sQLiteStatement.getClass();
        this.f85732b = sQLiteStatement;
    }

    @Override // p474m5.InterfaceC15911g
    /* JADX INFO: renamed from: B */
    public int mo75807B() {
        return this.f85732b.executeUpdateDelete();
    }

    @Override // p474m5.InterfaceC15911g
    public void execute() {
        this.f85732b.execute();
    }

    @Override // p474m5.InterfaceC15911g
    /* JADX INFO: renamed from: v0 */
    public long mo75811v0() {
        return this.f85732b.executeInsert();
    }
}
