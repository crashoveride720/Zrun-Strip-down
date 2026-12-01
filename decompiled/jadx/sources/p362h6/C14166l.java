package p362h6;

import android.database.Cursor;
import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1198h;
import androidx.room.C1211n0;
import java.util.ArrayList;
import java.util.List;
import p406j5.C14758b;
import p474m5.InterfaceC15911g;

/* JADX INFO: renamed from: h6.l */
/* JADX INFO: loaded from: classes.dex */
public final class C14166l implements InterfaceC14165k {

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f78209a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1198h<C14164j> f78210b;

    /* JADX INFO: renamed from: h6.l$a */
    public class a extends AbstractC1198h<C14164j> {
        public a(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1198h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC15911g interfaceC15911g, C14164j c14164j) {
            String str = c14164j.f78207a;
            if (str == null) {
                interfaceC15911g.mo6544s(1);
            } else {
                interfaceC15911g.mo6535C0(1, str);
            }
            String str2 = c14164j.f78208b;
            if (str2 == null) {
                interfaceC15911g.mo6544s(2);
            } else {
                interfaceC15911g.mo6535C0(2, str2);
            }
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public C14166l(AbstractC1189c0 abstractC1189c0) {
        this.f78209a = abstractC1189c0;
        this.f78210b = new a(abstractC1189c0);
    }

    @Override // p362h6.InterfaceC14165k
    /* JADX INFO: renamed from: a */
    public List<String> mo74554a(String str) {
        C1211n0 c1211n0M6534d = C1211n0.m6534d("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            c1211n0M6534d.mo6544s(1);
        } else {
            c1211n0M6534d.mo6535C0(1, str);
        }
        this.f78209a.assertNotSuspendingTransaction();
        Cursor cursorM76511g = C14758b.m76511g(this.f78209a, c1211n0M6534d, false, null);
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

    @Override // p362h6.InterfaceC14165k
    /* JADX INFO: renamed from: b */
    public void mo74555b(C14164j c14164j) {
        this.f78209a.assertNotSuspendingTransaction();
        this.f78209a.beginTransaction();
        try {
            this.f78210b.insert(c14164j);
            this.f78209a.setTransactionSuccessful();
        } finally {
            this.f78209a.endTransaction();
        }
    }
}
