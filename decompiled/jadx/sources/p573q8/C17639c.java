package p573q8;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p365h9.C14196k;

/* JADX INFO: renamed from: q8.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C17639c {

    /* JADX INFO: renamed from: a */
    public final Map<String, a> f90164a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final b f90165b = new b();

    /* JADX INFO: renamed from: q8.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Lock f90166a = new ReentrantLock();

        /* JADX INFO: renamed from: b */
        public int f90167b;
    }

    /* JADX INFO: renamed from: q8.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final Queue<a> f90168a = new ArrayDeque();

        /* JADX INFO: renamed from: a */
        public a m86142a() {
            a aVarPoll;
            synchronized (this.f90168a) {
                aVarPoll = this.f90168a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        /* JADX INFO: renamed from: b */
        public void m86143b(a aVar) {
            synchronized (this.f90168a) {
                try {
                    if (this.f90168a.size() < 10) {
                        this.f90168a.offer(aVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86140a(String str) {
        a aVarM86142a;
        synchronized (this) {
            try {
                aVarM86142a = this.f90164a.get(str);
                if (aVarM86142a == null) {
                    aVarM86142a = this.f90165b.m86142a();
                    this.f90164a.put(str, aVarM86142a);
                }
                aVarM86142a.f90167b++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        aVarM86142a.f90166a.lock();
    }

    /* JADX INFO: renamed from: b */
    public void m86141b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) C14196k.m74656d(this.f90164a.get(str));
                int i10 = aVar.f90167b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f90167b);
                }
                int i11 = i10 - 1;
                aVar.f90167b = i11;
                if (i11 == 0) {
                    a aVarRemove = this.f90164a.remove(str);
                    if (!aVarRemove.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                    }
                    this.f90165b.m86143b(aVarRemove);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        aVar.f90166a.unlock();
    }
}
