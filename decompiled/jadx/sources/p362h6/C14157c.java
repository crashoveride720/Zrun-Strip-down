package p362h6;

import android.database.Cursor;
import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1198h;
import androidx.room.C1211n0;
import java.util.ArrayList;
import java.util.List;
import p406j5.C14758b;
import p474m5.InterfaceC15911g;

/* JADX INFO: renamed from: h6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C14157c implements InterfaceC14156b {

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f78192a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1198h<C14155a> f78193b;

    /* JADX INFO: renamed from: h6.c$a */
    public class a extends AbstractC1198h<C14155a> {
        public a(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1198h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC15911g interfaceC15911g, C14155a c14155a) {
            String str = c14155a.f78190a;
            if (str == null) {
                interfaceC15911g.mo6544s(1);
            } else {
                interfaceC15911g.mo6535C0(1, str);
            }
            String str2 = c14155a.f78191b;
            if (str2 == null) {
                interfaceC15911g.mo6544s(2);
            } else {
                interfaceC15911g.mo6535C0(2, str2);
            }
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }
    }

    public C14157c(AbstractC1189c0 abstractC1189c0) {
        this.f78192a = abstractC1189c0;
        this.f78193b = new a(abstractC1189c0);
    }

    @Override // p362h6.InterfaceC14156b
    /* JADX INFO: renamed from: a */
    public void mo74541a(C14155a c14155a) {
        this.f78192a.assertNotSuspendingTransaction();
        this.f78192a.beginTransaction();
        try {
            this.f78193b.insert(c14155a);
            this.f78192a.setTransactionSuccessful();
        } finally {
            this.f78192a.endTransaction();
        }
    }

    @Override // p362h6.InterfaceC14156b
    /* JADX INFO: renamed from: b */
    public List<String> mo74542b(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78192a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78192a, c1211n0M6534d, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM76511g.getCount());
            while (cursorM76511g.moveToNext()) {
                arrayList.add(cursorM76511g.getString(0));
            }
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            return arrayList;
        } catch (Throwable th2) {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
            throw th2;
        }
    }

    @Override // p362h6.InterfaceC14156b
    /* JADX INFO: renamed from: c */
    public boolean mo74543c(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78192a.assertNotSuspendingTransaction();
        boolean z10 = false;
        Cursor cursorM76511g = C14758b.m76511g(this.f78192a, c1211n0M6534d, false, null);
        try {
            if (cursorM76511g.moveToFirst()) {
                z10 = cursorM76511g.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
        }
    }

    @Override // p362h6.InterfaceC14156b
    /* JADX INFO: renamed from: d */
    public boolean mo74544d(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78192a.assertNotSuspendingTransaction();
        boolean z10 = false;
        Cursor cursorM76511g = C14758b.m76511g(this.f78192a, c1211n0M6534d, false, null);
        try {
            if (cursorM76511g.moveToFirst()) {
                z10 = cursorM76511g.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
        }
    }
}
