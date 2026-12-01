package p362h6;

import android.database.Cursor;
import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1198h;
import androidx.room.C1211n0;
import java.util.ArrayList;
import java.util.List;
import p406j5.C14758b;
import p474m5.InterfaceC15911g;

/* JADX INFO: renamed from: h6.u */
/* JADX INFO: loaded from: classes.dex */
public final class C14175u implements InterfaceC14174t {

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f78270a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1198h<C14173s> f78271b;

    /* JADX INFO: renamed from: h6.u$a */
    public class a extends AbstractC1198h<C14173s> {
        public a(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1198h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC15911g interfaceC15911g, C14173s c14173s) {
            String str = c14173s.f78268a;
            if (str == null) {
                interfaceC15911g.mo6544s(1);
            } else {
                interfaceC15911g.mo6535C0(1, str);
            }
            String str2 = c14173s.f78269b;
            if (str2 == null) {
                interfaceC15911g.mo6544s(2);
            } else {
                interfaceC15911g.mo6535C0(2, str2);
            }
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public C14175u(AbstractC1189c0 abstractC1189c0) {
        this.f78270a = abstractC1189c0;
        this.f78271b = new a(abstractC1189c0);
    }

    @Override // p362h6.InterfaceC14174t
    /* JADX INFO: renamed from: a */
    public List<String> mo74589a(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78270a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78270a, c1211n0M6534d, false, null);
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

    @Override // p362h6.InterfaceC14174t
    /* JADX INFO: renamed from: b */
    public void mo74590b(C14173s c14173s) {
        this.f78270a.assertNotSuspendingTransaction();
        this.f78270a.beginTransaction();
        try {
            this.f78271b.insert(c14173s);
            this.f78270a.setTransactionSuccessful();
        } finally {
            this.f78270a.endTransaction();
        }
    }
}
