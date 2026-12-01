package androidx.camera.core;

import androidx.camera.core.C0666c;
import androidx.camera.core.InterfaceC0667d;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import p022b0.InterfaceC1389l1;
import p270d0.C12936a;
import p293e0.C13238n;
import p293e0.InterfaceC13227c;
import p742y.AbstractC20328o0;

/* JADX INFO: renamed from: androidx.camera.core.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0666c extends AbstractC20328o0 {

    /* JADX INFO: renamed from: t */
    public final Executor f2883t;

    /* JADX INFO: renamed from: u */
    public final Object f2884u = new Object();

    /* JADX INFO: renamed from: v */
    public InterfaceC0667d f2885v;

    /* JADX INFO: renamed from: w */
    public b f2886w;

    /* JADX INFO: renamed from: androidx.camera.core.c$a */
    public class a implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f2887a;

        public a(b bVar) {
            this.f2887a = bVar;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            this.f2887a.close();
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.c$b */
    public static class b extends AbstractC0665b {

        /* JADX INFO: renamed from: d */
        public final WeakReference<C0666c> f2889d;

        public b(InterfaceC0667d interfaceC0667d, C0666c c0666c) {
            super(interfaceC0667d);
            this.f2889d = new WeakReference<>(c0666c);
            m3090c(new AbstractC0665b.a() { // from class: y.q0
                @Override // androidx.camera.core.AbstractC0665b.a
                /* JADX INFO: renamed from: b */
                public final void mo223b(InterfaceC0667d interfaceC0667d2) {
                    C0666c.b.m3097j(this.f100302a, interfaceC0667d2);
                }
            });
        }

        /* JADX INFO: renamed from: j */
        public static /* synthetic */ void m3097j(b bVar, InterfaceC0667d interfaceC0667d) {
            final C0666c c0666c = bVar.f2889d.get();
            if (c0666c != null) {
                c0666c.f2883t.execute(new Runnable() { // from class: y.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        c0666c.m3095x();
                    }
                });
            }
        }
    }

    public C0666c(Executor executor) {
        this.f2883t = executor;
    }

    @Override // p742y.AbstractC20328o0
    /* JADX INFO: renamed from: d */
    public InterfaceC0667d mo3092d(InterfaceC1389l1 interfaceC1389l1) {
        return interfaceC1389l1.mo51a();
    }

    @Override // p742y.AbstractC20328o0
    /* JADX INFO: renamed from: g */
    public void mo3093g() {
        synchronized (this.f2884u) {
            try {
                InterfaceC0667d interfaceC0667d = this.f2885v;
                if (interfaceC0667d != null) {
                    interfaceC0667d.close();
                    this.f2885v = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p742y.AbstractC20328o0
    /* JADX INFO: renamed from: m */
    public void mo3094m(InterfaceC0667d interfaceC0667d) {
        synchronized (this.f2884u) {
            try {
                if (!this.f100279s) {
                    interfaceC0667d.close();
                    return;
                }
                if (this.f2886w == null) {
                    b bVar = new b(interfaceC0667d, this);
                    this.f2886w = bVar;
                    C13238n.m71003j(m95925e(bVar), new a(bVar), C12936a.m69824a());
                } else {
                    if (interfaceC0667d.mo160e1().getTimestamp() <= this.f2886w.mo160e1().getTimestamp()) {
                        interfaceC0667d.close();
                    } else {
                        InterfaceC0667d interfaceC0667d2 = this.f2885v;
                        if (interfaceC0667d2 != null) {
                            interfaceC0667d2.close();
                        }
                        this.f2885v = interfaceC0667d;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m3095x() {
        synchronized (this.f2884u) {
            try {
                this.f2886w = null;
                InterfaceC0667d interfaceC0667d = this.f2885v;
                if (interfaceC0667d != null) {
                    this.f2885v = null;
                    mo3094m(interfaceC0667d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
