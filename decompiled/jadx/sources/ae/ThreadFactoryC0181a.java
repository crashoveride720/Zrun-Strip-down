package ae;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: ae.a */
/* JADX INFO: loaded from: classes3.dex */
public final class ThreadFactoryC0181a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f755a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f756b;

    public ThreadFactoryC0181a(String str) {
        this.f756b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int andIncrement = this.f755a.getAndIncrement();
        int length = String.valueOf(andIncrement).length();
        String str = this.f756b;
        StringBuilder sb2 = new StringBuilder(str.length() + 12 + length);
        sb2.append("AdWorker(");
        sb2.append(str);
        sb2.append(") #");
        sb2.append(andIncrement);
        return new Thread(runnable, sb2.toString());
    }
}
