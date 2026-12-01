package p555p8;

import java.util.Queue;
import p365h9.C14197l;
import p555p8.InterfaceC17427l;

/* JADX INFO: renamed from: p8.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC17418c<T extends InterfaceC17427l> {

    /* JADX INFO: renamed from: a */
    public final Queue<T> f88947a = C14197l.m74664g(20);

    /* JADX INFO: renamed from: a */
    public abstract T mo85177a();

    /* JADX INFO: renamed from: b */
    public T m85178b() {
        T tPoll = this.f88947a.poll();
        return tPoll == null ? (T) mo85177a() : tPoll;
    }

    /* JADX INFO: renamed from: c */
    public void m85179c(T t10) {
        if (this.f88947a.size() < 20) {
            this.f88947a.offer(t10);
        }
    }
}
