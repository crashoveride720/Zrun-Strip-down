package p387i6;

import android.content.Context;
import androidx.work.C1285b;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
import p362h6.C14167m;
import p362h6.C14170p;
import p407j6.C14777d;
import p431k6.InterfaceC15243a;
import p518og.InterfaceFutureC16850n;
import p748y5.AbstractC20542j;
import p748y5.C20550r;
import p748y5.InterfaceC20547o;

/* JADX INFO: renamed from: i6.q */
/* JADX INFO: loaded from: classes.dex */
public class C14508q implements InterfaceC20547o {

    /* JADX INFO: renamed from: c */
    public static final String f79689c = AbstractC20542j.m96938f("WorkProgressUpdater");

    /* JADX INFO: renamed from: a */
    public final WorkDatabase f79690a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15243a f79691b;

    /* JADX INFO: renamed from: i6.q$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ UUID f79692a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C1285b f79693b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C14777d f79694c;

        public a(UUID uuid, C1285b c1285b, C14777d c14777d) {
            this.f79692a = uuid;
            this.f79693b = c1285b;
            this.f79694c = c14777d;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = this.f79692a.toString();
            AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
            String str = C14508q.f79689c;
            abstractC20542jM96936c.mo96939a(str, String.format("Updating progress for %s (%s)", this.f79692a, this.f79693b), new Throwable[0]);
            C14508q.this.f79690a.beginTransaction();
            try {
                C14170p c14170pMo74574h = C14508q.this.f79690a.mo6857n().mo74574h(string);
                if (c14170pMo74574h == null) {
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                if (c14170pMo74574h.f78224b == C20550r.a.RUNNING) {
                    C14508q.this.f79690a.mo6856m().mo74559c(new C14167m(string, this.f79693b));
                } else {
                    AbstractC20542j.m96936c().mo96943h(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", string), new Throwable[0]);
                }
                this.f79694c.mo76596p(null);
                C14508q.this.f79690a.setTransactionSuccessful();
            } catch (Throwable th2) {
                try {
                    AbstractC20542j.m96936c().mo96940b(C14508q.f79689c, "Error updating Worker progress", th2);
                    this.f79694c.mo76597q(th2);
                } finally {
                    C14508q.this.f79690a.endTransaction();
                }
            }
        }
    }

    public C14508q(WorkDatabase workDatabase, InterfaceC15243a interfaceC15243a) {
        this.f79690a = workDatabase;
        this.f79691b = interfaceC15243a;
    }

    @Override // p748y5.InterfaceC20547o
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC16850n<Void> mo75852a(Context context, UUID uuid, C1285b c1285b) {
        C14777d c14777dM76606t = C14777d.m76606t();
        this.f79691b.mo78890b(new a(uuid, c1285b, c14777dM76606t));
        return c14777dM76606t;
    }
}
