package re;

import android.database.AbstractWindowedCursor;
import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.CursorWrapper;
import p490n6.C16412h0;

/* JADX INFO: renamed from: re.a */
/* JADX INFO: loaded from: classes3.dex */
public class C18105a extends CursorWrapper implements CrossProcessCursor {

    /* JADX INFO: renamed from: a */
    public AbstractWindowedCursor f93015a;

    public C18105a(Cursor cursor) {
        super(cursor);
        for (int i10 = 0; i10 < 10 && (cursor instanceof CursorWrapper); i10++) {
            cursor = ((CursorWrapper) cursor).getWrappedCursor();
        }
        if (!(cursor instanceof AbstractWindowedCursor)) {
            C16412h0.m82600a("Unknown type: ".concat(cursor.getClass().getName()));
            throw null;
        }
        this.f93015a = (AbstractWindowedCursor) cursor;
    }

    /* JADX INFO: renamed from: c */
    public void m88271c(CursorWindow cursorWindow) {
        this.f93015a.setWindow(cursorWindow);
    }

    @Override // android.database.CrossProcessCursor
    public void fillWindow(int i10, CursorWindow cursorWindow) {
        this.f93015a.fillWindow(i10, cursorWindow);
    }

    @Override // android.database.CrossProcessCursor
    public CursorWindow getWindow() {
        return this.f93015a.getWindow();
    }

    @Override // android.database.CursorWrapper
    public final /* synthetic */ Cursor getWrappedCursor() {
        return this.f93015a;
    }

    @Override // android.database.CrossProcessCursor
    public final boolean onMove(int i10, int i11) {
        return this.f93015a.onMove(i10, i11);
    }
}
