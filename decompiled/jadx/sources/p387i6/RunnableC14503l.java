package p387i6;

import androidx.work.WorkerParameters;
import p774z5.C21081i;

/* JADX INFO: renamed from: i6.l */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC14503l implements Runnable {

    /* JADX INFO: renamed from: a */
    public C21081i f79660a;

    /* JADX INFO: renamed from: b */
    public String f79661b;

    /* JADX INFO: renamed from: c */
    public WorkerParameters.C1283a f79662c;

    public RunnableC14503l(C21081i c21081i, String str, WorkerParameters.C1283a c1283a) {
        this.f79660a = c21081i;
        this.f79661b = str;
        this.f79662c = c1283a;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.f79660a.m98468m().m98435k(this.f79661b, this.f79662c);
    }
}
