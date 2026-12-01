package p362h6;

import android.database.Cursor;
import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1198h;
import androidx.room.AbstractC1215p0;
import androidx.room.C1211n0;
import java.util.ArrayList;
import java.util.List;
import p406j5.C14757a;
import p406j5.C14758b;
import p474m5.InterfaceC15911g;

/* JADX INFO: renamed from: h6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C14163i implements InterfaceC14162h {

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f78202a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1198h<C14161g> f78203b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1215p0 f78204c;

    /* JADX INFO: renamed from: h6.i$a */
    public class a extends AbstractC1198h<C14161g> {
        public a(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1198h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC15911g interfaceC15911g, C14161g c14161g) {
            String str = c14161g.f78200a;
            if (str == null) {
                interfaceC15911g.mo6544s(1);
            } else {
                interfaceC15911g.mo6535C0(1, str);
            }
            interfaceC15911g.mo6540i(2, c14161g.f78201b);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }
    }

    /* JADX INFO: renamed from: h6.i$b */
    public class b extends AbstractC1215p0 {
        public b(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public C14163i(AbstractC1189c0 abstractC1189c0) {
        this.f78202a = abstractC1189c0;
        this.f78203b = new a(abstractC1189c0);
        this.f78204c = new b(abstractC1189c0);
    }

    @Override // p362h6.InterfaceC14162h
    /* JADX INFO: renamed from: a */
    public C14161g mo74549a(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78202a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78202a, c1211n0M6534d, false, null);
        try {
            return cursorM76511g.moveToFirst() ? new C14161g(cursorM76511g.getString(C14757a.m76504d(cursorM76511g, "work_spec_id")), cursorM76511g.getInt(C14757a.m76504d(cursorM76511g, "system_id"))) : null;
        } finally {
            cursorM76511g.close();
            c1211n0M6534d.m6543l();
        }
    }

    @Override // p362h6.InterfaceC14162h
    /* JADX INFO: renamed from: b */
    public List<String> mo74550b() {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f78202a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78202a, c1211n0M6534d, false, null);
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

    @Override // p362h6.InterfaceC14162h
    /* JADX INFO: renamed from: c */
    public void mo74551c(C14161g c14161g) {
        this.f78202a.assertNotSuspendingTransaction();
        this.f78202a.beginTransaction();
        try {
            this.f78203b.insert(c14161g);
            this.f78202a.setTransactionSuccessful();
        } finally {
            this.f78202a.endTransaction();
        }
    }

    @Override // p362h6.InterfaceC14162h
    /* JADX INFO: renamed from: d */
    public void mo74552d(String str) {
        this.f78202a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78204c.acquire();
        if (str == null) {
            interfaceC15911gAcquire.mo6544s(1);
        } else {
            interfaceC15911gAcquire.mo6535C0(1, str);
        }
        this.f78202a.beginTransaction();
        try {
            interfaceC15911gAcquire.mo75807B();
            this.f78202a.setTransactionSuccessful();
        } finally {
            this.f78202a.endTransaction();
            this.f78204c.release(interfaceC15911gAcquire);
        }
    }
}
