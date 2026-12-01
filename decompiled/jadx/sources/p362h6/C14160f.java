package p362h6;

import android.database.Cursor;
import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1198h;
import androidx.room.C1211n0;
import p406j5.C14758b;
import p474m5.InterfaceC15911g;

/* JADX INFO: renamed from: h6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C14160f implements InterfaceC14159e {

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f78197a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1198h<C14158d> f78198b;

    /* JADX INFO: renamed from: h6.f$a */
    public class a extends AbstractC1198h<C14158d> {
        public a(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1198h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC15911g interfaceC15911g, C14158d c14158d) {
            String str = c14158d.f78195a;
            if (str == null) {
                interfaceC15911g.mo6544s(1);
            } else {
                interfaceC15911g.mo6535C0(1, str);
            }
            Long l10 = c14158d.f78196b;
            if (l10 == null) {
                interfaceC15911g.mo6544s(2);
            } else {
                interfaceC15911g.mo6540i(2, l10.longValue());
            }
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }
    }

    public C14160f(AbstractC1189c0 abstractC1189c0) {
        this.f78197a = abstractC1189c0;
        this.f78198b = new a(abstractC1189c0);
    }

    @Override // p362h6.InterfaceC14159e
    /* JADX INFO: renamed from: a */
    public void mo74546a(C14158d c14158d) {
        this.f78197a.assertNotSuspendingTransaction();
        this.f78197a.beginTransaction();
        try {
            this.f78198b.insert(c14158d);
            this.f78197a.setTransactionSuccessful();
        } finally {
            this.f78197a.endTransaction();
        }
    }

    @Override // p362h6.InterfaceC14159e
    /* JADX INFO: renamed from: b */
    public Long mo74547b(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78197a.assertNotSuspendingTransaction();
        Long lValueOf = null;
        Cursor cursorM76511g = C14758b.m76511g(this.f78197a, c1211n0M6534d, false, null);
        try {
            if (cursorM76511g.moveToFirst() && !cursorM76511g.isNull(0)) {
                lValueOf = Long.valueOf(cursorM76511g.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
        }
    }
}
