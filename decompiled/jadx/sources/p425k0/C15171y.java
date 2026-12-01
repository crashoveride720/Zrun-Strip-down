package p425k0;

import java.util.Objects;
import java.util.concurrent.Executor;
import p002a1.C0064c;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p742y.AbstractC20324n;
import p742y.C20355x0;
import p742y.InterfaceC20279b1;

/* JADX INFO: renamed from: k0.y */
/* JADX INFO: loaded from: classes.dex */
public class C15171y {

    /* JADX INFO: renamed from: a */
    public final Executor f81931a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20279b1 f81932b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18587a<Throwable> f81933c;

    public C15171y(AbstractC20324n abstractC20324n) {
        C18595i.m90001a(abstractC20324n.m95918g() == 4);
        this.f81931a = abstractC20324n.m95914c();
        InterfaceC20279b1 interfaceC20279b1M95915d = abstractC20324n.m95915d();
        Objects.requireNonNull(interfaceC20279b1M95915d);
        this.f81932b = interfaceC20279b1M95915d;
        this.f81933c = abstractC20324n.m95913b();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m78297a(final C15171y c15171y, final InterfaceC20279b1.a aVar, final C0064c.a aVar2) {
        c15171y.f81931a.execute(new Runnable() { // from class: k0.w
            @Override // java.lang.Runnable
            public final void run() {
                C15171y c15171y2 = this.f81922a;
                aVar2.m264c(c15171y2.f81932b.m95746a(aVar));
            }
        });
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC20279b1.b m78299c(final InterfaceC20279b1.a aVar) throws C20355x0 {
        try {
            return (InterfaceC20279b1.b) C0064c.m261a(new C0064c.c() { // from class: k0.x
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar2) {
                    return C15171y.m78297a(this.f81927a, aVar, aVar2);
                }
            }).get();
        } catch (Exception e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new C20355x0(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
