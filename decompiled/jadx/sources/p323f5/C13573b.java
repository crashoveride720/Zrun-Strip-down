package p323f5;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p739xn.C20224g;

/* JADX INFO: renamed from: f5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13573b {

    /* JADX INFO: renamed from: c */
    public static final a f76046c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final Map<String, ReentrantLock> f76047d = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f76048a;

    /* JADX INFO: renamed from: b */
    public final C13574c f76049b;

    public C13573b(String str, boolean z10) {
        str.getClass();
        a aVar = f76046c;
        this.f76048a = aVar.m72667d(str);
        this.f76049b = z10 ? aVar.m72666c(str) : null;
    }

    /* JADX INFO: renamed from: b */
    public final <T> T m72663b(InterfaceC16556a<? extends T> interfaceC16556a, InterfaceC16567l interfaceC16567l) {
        interfaceC16556a.getClass();
        interfaceC16567l.getClass();
        this.f76048a.lock();
        boolean z10 = false;
        try {
            C13574c c13574c = this.f76049b;
            if (c13574c != null) {
                c13574c.m72668a();
            }
            z10 = true;
            try {
                T tInvoke = interfaceC16556a.invoke();
                C13574c c13574c2 = this.f76049b;
                if (c13574c2 != null) {
                    c13574c2.m72669b();
                }
                this.f76048a.unlock();
                return tInvoke;
            } catch (Throwable th2) {
                C13574c c13574c3 = this.f76049b;
                if (c13574c3 != null) {
                    c13574c3.m72669b();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (z10) {
                    throw th3;
                }
                interfaceC16567l.invoke(th3);
                throw new C20224g();
            } catch (Throwable th4) {
                this.f76048a.unlock();
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: f5.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final C13574c m72666c(String str) {
            return new C13574c(str);
        }

        /* JADX INFO: renamed from: d */
        public final ReentrantLock m72667d(String str) {
            ReentrantLock reentrantLock;
            synchronized (this) {
                try {
                    Map map = C13573b.f76047d;
                    Object reentrantLock2 = map.get(str);
                    if (reentrantLock2 == null) {
                        reentrantLock2 = new ReentrantLock();
                        map.put(str, reentrantLock2);
                    }
                    reentrantLock = (ReentrantLock) reentrantLock2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return reentrantLock;
        }

        public a() {
        }
    }
}
