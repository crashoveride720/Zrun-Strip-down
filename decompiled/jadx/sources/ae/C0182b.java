package ae;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: ae.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C0182b {

    /* JADX INFO: renamed from: a */
    public static final ThreadPoolExecutor f757a = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC0181a("ClientDefault"));

    /* JADX INFO: renamed from: b */
    public static final ExecutorService f758b = Executors.newSingleThreadExecutor(new ThreadFactoryC0181a("ClientSingle"));
}
