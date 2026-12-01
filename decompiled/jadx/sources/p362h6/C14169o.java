package p362h6;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1198h;
import androidx.room.AbstractC1215p0;
import androidx.work.C1285b;
import p474m5.InterfaceC15911g;

/* JADX INFO: renamed from: h6.o */
/* JADX INFO: loaded from: classes.dex */
public final class C14169o implements InterfaceC14168n {

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f78214a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1198h<C14167m> f78215b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1215p0 f78216c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1215p0 f78217d;

    /* JADX INFO: renamed from: h6.o$a */
    public class a extends AbstractC1198h<C14167m> {
        public a(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1198h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC15911g interfaceC15911g, C14167m c14167m) throws Throwable {
            String str = c14167m.f78212a;
            if (str == null) {
                interfaceC15911g.mo6544s(1);
            } else {
                interfaceC15911g.mo6535C0(1, str);
            }
            byte[] bArrM6840k = C1285b.m6840k(c14167m.f78213b);
            if (bArrM6840k == null) {
                interfaceC15911g.mo6544s(2);
            } else {
                interfaceC15911g.mo6536S0(2, bArrM6840k);
            }
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }
    }

    /* JADX INFO: renamed from: h6.o$b */
    public class b extends AbstractC1215p0 {
        public b(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: renamed from: h6.o$c */
    public class c extends AbstractC1215p0 {
        public c(AbstractC1189c0 abstractC1189c0) {
            super(abstractC1189c0);
        }

        @Override // androidx.room.AbstractC1215p0
        public String createQuery() {
            return "DELETE FROM WorkProgress";
        }
    }

    public C14169o(AbstractC1189c0 abstractC1189c0) {
        this.f78214a = abstractC1189c0;
        this.f78215b = new a(abstractC1189c0);
        this.f78216c = new b(abstractC1189c0);
        this.f78217d = new c(abstractC1189c0);
    }

    @Override // p362h6.InterfaceC14168n
    /* JADX INFO: renamed from: a */
    public void mo74557a(String str) {
        this.f78214a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78216c.acquire();
        if (str == null) {
            interfaceC15911gAcquire.mo6544s(1);
        } else {
            interfaceC15911gAcquire.mo6535C0(1, str);
        }
        this.f78214a.beginTransaction();
        try {
            interfaceC15911gAcquire.mo75807B();
            this.f78214a.setTransactionSuccessful();
        } finally {
            this.f78214a.endTransaction();
            this.f78216c.release(interfaceC15911gAcquire);
        }
    }

    @Override // p362h6.InterfaceC14168n
    /* JADX INFO: renamed from: b */
    public void mo74558b() {
        this.f78214a.assertNotSuspendingTransaction();
        InterfaceC15911g interfaceC15911gAcquire = this.f78217d.acquire();
        this.f78214a.beginTransaction();
        try {
            interfaceC15911gAcquire.mo75807B();
            this.f78214a.setTransactionSuccessful();
        } finally {
            this.f78214a.endTransaction();
            this.f78217d.release(interfaceC15911gAcquire);
        }
    }

    @Override // p362h6.InterfaceC14168n
    /* JADX INFO: renamed from: c */
    public void mo74559c(C14167m c14167m) {
        this.f78214a.assertNotSuspendingTransaction();
        this.f78214a.beginTransaction();
        try {
            this.f78215b.insert(c14167m);
            this.f78214a.setTransactionSuccessful();
        } finally {
            this.f78214a.endTransaction();
        }
    }
}
