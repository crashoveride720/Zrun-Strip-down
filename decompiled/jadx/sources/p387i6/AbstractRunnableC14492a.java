package p387i6;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import p362h6.InterfaceC14156b;
import p362h6.InterfaceC14171q;
import p748y5.C20550r;
import p748y5.InterfaceC20545m;
import p774z5.C21075c;
import p774z5.C21078f;
import p774z5.C21081i;
import p774z5.InterfaceC21077e;

/* JADX INFO: renamed from: i6.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC14492a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C21075c f79639a = new C21075c();

    /* JADX INFO: renamed from: i6.a$a */
    public class a extends AbstractRunnableC14492a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C21081i f79640b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ UUID f79641c;

        public a(C21081i c21081i, UUID uuid) {
            this.f79640b = c21081i;
            this.f79641c = uuid;
        }

        @Override // p387i6.AbstractRunnableC14492a
        /* JADX INFO: renamed from: h */
        public void mo75824h() {
            WorkDatabase workDatabaseM98470o = this.f79640b.m98470o();
            workDatabaseM98470o.beginTransaction();
            try {
                m75820a(this.f79640b, this.f79641c.toString());
                workDatabaseM98470o.setTransactionSuccessful();
                workDatabaseM98470o.endTransaction();
                m75823g(this.f79640b);
            } catch (Throwable th2) {
                workDatabaseM98470o.endTransaction();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i6.a$b */
    public class b extends AbstractRunnableC14492a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C21081i f79642b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f79643c;

        public b(C21081i c21081i, String str) {
            this.f79642b = c21081i;
            this.f79643c = str;
        }

        @Override // p387i6.AbstractRunnableC14492a
        /* JADX INFO: renamed from: h */
        public void mo75824h() {
            WorkDatabase workDatabaseM98470o = this.f79642b.m98470o();
            workDatabaseM98470o.beginTransaction();
            try {
                Iterator<String> it = workDatabaseM98470o.mo6857n().mo74575i(this.f79643c).iterator();
                while (it.hasNext()) {
                    m75820a(this.f79642b, it.next());
                }
                workDatabaseM98470o.setTransactionSuccessful();
                workDatabaseM98470o.endTransaction();
                m75823g(this.f79642b);
            } catch (Throwable th2) {
                workDatabaseM98470o.endTransaction();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i6.a$c */
    public class c extends AbstractRunnableC14492a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C21081i f79644b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f79645c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f79646d;

        public c(C21081i c21081i, String str, boolean z10) {
            this.f79644b = c21081i;
            this.f79645c = str;
            this.f79646d = z10;
        }

        @Override // p387i6.AbstractRunnableC14492a
        /* JADX INFO: renamed from: h */
        public void mo75824h() {
            WorkDatabase workDatabaseM98470o = this.f79644b.m98470o();
            workDatabaseM98470o.beginTransaction();
            try {
                Iterator<String> it = workDatabaseM98470o.mo6857n().mo74572f(this.f79645c).iterator();
                while (it.hasNext()) {
                    m75820a(this.f79644b, it.next());
                }
                workDatabaseM98470o.setTransactionSuccessful();
                workDatabaseM98470o.endTransaction();
                if (this.f79646d) {
                    m75823g(this.f79644b);
                }
            } catch (Throwable th2) {
                workDatabaseM98470o.endTransaction();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractRunnableC14492a m75817b(UUID uuid, C21081i c21081i) {
        return new a(c21081i, uuid);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractRunnableC14492a m75818c(String str, C21081i c21081i, boolean z10) {
        return new c(c21081i, str, z10);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractRunnableC14492a m75819d(String str, C21081i c21081i) {
        return new b(c21081i, str);
    }

    /* JADX INFO: renamed from: a */
    public void m75820a(C21081i c21081i, String str) {
        m75822f(c21081i.m98470o(), str);
        c21081i.m98468m().m98436l(str);
        Iterator<InterfaceC21077e> it = c21081i.m98469n().iterator();
        while (it.hasNext()) {
            it.next().mo705a(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC20545m m75821e() {
        return this.f79639a;
    }

    /* JADX INFO: renamed from: f */
    public final void m75822f(WorkDatabase workDatabase, String str) {
        InterfaceC14171q interfaceC14171qMo6857n = workDatabase.mo6857n();
        InterfaceC14156b interfaceC14156bMo6852f = workDatabase.mo6852f();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            C20550r.a aVarMo74573g = interfaceC14171qMo6857n.mo74573g(str2);
            if (aVarMo74573g != C20550r.a.SUCCEEDED && aVarMo74573g != C20550r.a.FAILED) {
                interfaceC14171qMo6857n.mo74568b(C20550r.a.CANCELLED, str2);
            }
            linkedList.addAll(interfaceC14156bMo6852f.mo74542b(str2));
        }
    }

    /* JADX INFO: renamed from: g */
    public void m75823g(C21081i c21081i) {
        C21078f.m98441b(c21081i.m98466i(), c21081i.m98470o(), c21081i.m98469n());
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo75824h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo75824h();
            this.f79639a.m98427a(InterfaceC20545m.f101189a);
        } catch (Throwable th2) {
            this.f79639a.m98427a(new InterfaceC20545m.b.a(th2));
        }
    }
}
