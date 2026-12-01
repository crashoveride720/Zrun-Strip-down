package p387i6;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C1298a;
import java.util.UUID;
import p347g6.InterfaceC13869a;
import p362h6.InterfaceC14171q;
import p407j6.C14777d;
import p431k6.InterfaceC15243a;
import p518og.InterfaceFutureC16850n;
import p748y5.AbstractC20542j;
import p748y5.C20537e;
import p748y5.C20550r;
import p748y5.InterfaceC20538f;

/* JADX INFO: renamed from: i6.p */
/* JADX INFO: loaded from: classes.dex */
public class C14507p implements InterfaceC20538f {

    /* JADX INFO: renamed from: d */
    public static final String f79680d = AbstractC20542j.m96938f("WMFgUpdater");

    /* JADX INFO: renamed from: a */
    public final InterfaceC15243a f79681a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13869a f79682b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14171q f79683c;

    /* JADX INFO: renamed from: i6.p$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14777d f79684a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ UUID f79685b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20537e f79686c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Context f79687d;

        public a(C14777d c14777d, UUID uuid, C20537e c20537e, Context context) {
            this.f79684a = c14777d;
            this.f79685b = uuid;
            this.f79686c = c20537e;
            this.f79687d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f79684a.isCancelled()) {
                    String string = this.f79685b.toString();
                    C20550r.a aVarMo74573g = C14507p.this.f79683c.mo74573g(string);
                    if (aVarMo74573g == null || aVarMo74573g.m96952a()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    C14507p.this.f79682b.mo73604a(string, this.f79686c);
                    this.f79687d.startService(C1298a.m6911a(this.f79687d, string, this.f79686c));
                }
                this.f79684a.mo76596p(null);
            } catch (Throwable th2) {
                this.f79684a.mo76597q(th2);
            }
        }
    }

    public C14507p(WorkDatabase workDatabase, InterfaceC13869a interfaceC13869a, InterfaceC15243a interfaceC15243a) {
        this.f79682b = interfaceC13869a;
        this.f79681a = interfaceC15243a;
        this.f79683c = workDatabase.mo6857n();
    }

    @Override // p748y5.InterfaceC20538f
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC16850n<Void> mo75851a(Context context, UUID uuid, C20537e c20537e) {
        C14777d c14777dM76606t = C14777d.m76606t();
        this.f79681a.mo78890b(new a(c14777dM76606t, uuid, c20537e, context));
        return c14777dM76606t;
    }
}
