package p489n5;

import android.database.sqlite.SQLiteProgram;
import p474m5.InterfaceC15909e;

/* JADX INFO: renamed from: n5.k */
/* JADX INFO: loaded from: classes.dex */
public class C16395k implements InterfaceC15909e {

    /* JADX INFO: renamed from: a */
    public final SQLiteProgram f85731a;

    public C16395k(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.f85731a = sQLiteProgram;
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: C0 */
    public void mo6535C0(int i10, String str) {
        str.getClass();
        this.f85731a.bindString(i10, str);
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: S0 */
    public void mo6536S0(int i10, byte[] bArr) {
        bArr.getClass();
        this.f85731a.bindBlob(i10, bArr);
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: b */
    public void mo6537b(int i10, double d10) {
        this.f85731a.bindDouble(i10, d10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f85731a.close();
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: i */
    public void mo6540i(int i10, long j10) {
        this.f85731a.bindLong(i10, j10);
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: s */
    public void mo6544s(int i10) {
        this.f85731a.bindNull(i10);
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: u */
    public void mo75810u() {
        this.f85731a.clearBindings();
    }
}
