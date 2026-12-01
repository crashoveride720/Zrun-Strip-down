package p387i6;

import androidx.work.impl.WorkDatabase;
import p362h6.InterfaceC14171q;
import p748y5.AbstractC20542j;
import p748y5.C20550r;
import p774z5.C21076d;
import p774z5.C21081i;

/* JADX INFO: renamed from: i6.m */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC14504m implements Runnable {

    /* JADX INFO: renamed from: d */
    public static final String f79663d = AbstractC20542j.m96938f("StopWorkRunnable");

    /* JADX INFO: renamed from: a */
    public final C21081i f79664a;

    /* JADX INFO: renamed from: b */
    public final String f79665b;

    /* JADX INFO: renamed from: c */
    public final boolean f79666c;

    public RunnableC14504m(C21081i c21081i, String str, boolean z10) {
        this.f79664a = c21081i;
        this.f79665b = str;
        this.f79666c = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM98439o;
        WorkDatabase workDatabaseM98470o = this.f79664a.m98470o();
        C21076d c21076dM98468m = this.f79664a.m98468m();
        InterfaceC14171q interfaceC14171qMo6857n = workDatabaseM98470o.mo6857n();
        workDatabaseM98470o.beginTransaction();
        try {
            boolean zM98432h = c21076dM98468m.m98432h(this.f79665b);
            if (this.f79666c) {
                zM98439o = this.f79664a.m98468m().m98438n(this.f79665b);
            } else {
                if (!zM98432h && interfaceC14171qMo6857n.mo74573g(this.f79665b) == C20550r.a.RUNNING) {
                    interfaceC14171qMo6857n.mo74568b(C20550r.a.ENQUEUED, this.f79665b);
                }
                zM98439o = this.f79664a.m98468m().m98439o(this.f79665b);
            }
            AbstractC20542j.m96936c().mo96939a(f79663d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f79665b, Boolean.valueOf(zM98439o)), new Throwable[0]);
            workDatabaseM98470o.setTransactionSuccessful();
        } finally {
            workDatabaseM98470o.endTransaction();
        }
    }
}
