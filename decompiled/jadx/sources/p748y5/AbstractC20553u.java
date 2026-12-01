package p748y5;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;

/* JADX INFO: renamed from: y5.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20553u {

    /* JADX INFO: renamed from: a */
    public static final String f101216a = AbstractC20542j.m96938f("WorkerFactory");

    /* JADX INFO: renamed from: y5.u$a */
    public class a extends AbstractC20553u {
        @Override // p748y5.AbstractC20553u
        /* JADX INFO: renamed from: a */
        public ListenableWorker mo96966a(Context context, String str, WorkerParameters workerParameters) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC20553u m96965c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public abstract ListenableWorker mo96966a(Context context, String str, WorkerParameters workerParameters);

    /* JADX INFO: renamed from: b */
    public final ListenableWorker m96967b(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        ListenableWorker listenableWorkerMo96966a = mo96966a(context, str, workerParameters);
        if (listenableWorkerMo96966a == null) {
            try {
                clsAsSubclass = Class.forName(str).asSubclass(ListenableWorker.class);
            } catch (Throwable th2) {
                AbstractC20542j.m96936c().mo96940b(f101216a, "Invalid class: " + str, th2);
                clsAsSubclass = null;
            }
            if (clsAsSubclass != null) {
                try {
                    listenableWorkerMo96966a = (ListenableWorker) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th3) {
                    AbstractC20542j.m96936c().mo96940b(f101216a, "Could not instantiate " + str, th3);
                }
            }
        }
        if (listenableWorkerMo96966a == null || !listenableWorkerMo96966a.isUsed()) {
            return listenableWorkerMo96966a;
        }
        throw new IllegalStateException(String.format("WorkerFactory (%s) returned an instance of a ListenableWorker (%s) which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.", getClass().getName(), str));
    }
}
