package p001a0;

import android.util.Log;
import androidx.camera.core.AbstractC0665b;
import androidx.camera.core.InterfaceC0667d;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p038c0.C2082p;
import p270d0.C12936a;
import p293e0.C13238n;
import p293e0.InterfaceC13227c;
import p518og.InterfaceFutureC16850n;
import p630t1.C18590d;
import p630t1.C18595i;
import p742y.C20303h1;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.z0 */
/* JADX INFO: loaded from: classes.dex */
public class C0061z0 implements AbstractC0665b.a, AbstractC0021f1.a {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0058y f149b;

    /* JADX INFO: renamed from: c */
    public C0060z f150c;

    /* JADX INFO: renamed from: d */
    public C0049t0 f151d;

    /* JADX INFO: renamed from: e */
    public final List<C0049t0> f152e;

    /* JADX INFO: renamed from: a */
    public final Deque<AbstractC0021f1> f148a = new ArrayDeque();

    /* JADX INFO: renamed from: f */
    public boolean f153f = false;

    /* JADX INFO: renamed from: a0.z0$a */
    public class a implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0032l f154a;

        public a(C0032l c0032l) {
            this.f154a = c0032l;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            if (this.f154a.m100b()) {
                return;
            }
            int iM7519f = this.f154a.m99a().get(0).m7519f();
            boolean z10 = th2 instanceof C20355x0;
            C0061z0 c0061z0 = C0061z0.this;
            if (z10) {
                c0061z0.f150c.m217j(b.m234c(iM7519f, (C20355x0) th2));
            } else {
                c0061z0.f150c.m217j(b.m234c(iM7519f, new C20355x0(2, "Failed to submit capture request", th2)));
            }
            C0061z0.this.f149b.mo207c();
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C0061z0.this.f149b.mo207c();
        }
    }

    /* JADX INFO: renamed from: a0.z0$b */
    public static abstract class b {
        /* JADX INFO: renamed from: c */
        public static b m234c(int i10, C20355x0 c20355x0) {
            return new C0022g(i10, c20355x0);
        }

        /* JADX INFO: renamed from: a */
        public abstract C20355x0 mo83a();

        /* JADX INFO: renamed from: b */
        public abstract int mo84b();
    }

    public C0061z0(InterfaceC0058y interfaceC0058y) {
        C2082p.m8933a();
        this.f149b = interfaceC0058y;
        this.f152e = new ArrayList();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m221c(C0061z0 c0061z0) {
        c0061z0.f151d = null;
        c0061z0.m226g();
    }

    @Override // p001a0.AbstractC0021f1.a
    /* JADX INFO: renamed from: a */
    public void mo82a(AbstractC0021f1 abstractC0021f1) {
        C2082p.m8933a();
        C20303h1.m95784a("TakePictureManager", "Add a new request for retrying.");
        this.f148a.addFirst(abstractC0021f1);
        m226g();
    }

    @Override // androidx.camera.core.AbstractC0665b.a
    /* JADX INFO: renamed from: b */
    public void mo223b(InterfaceC0667d interfaceC0667d) {
        C12936a.m69827d().execute(new Runnable() { // from class: a0.y0
            @Override // java.lang.Runnable
            public final void run() {
                this.f140a.m226g();
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public void m224e() {
        C2082p.m8933a();
        C20355x0 c20355x0 = new C20355x0(3, "Camera is closed.", null);
        Iterator<AbstractC0021f1> it = this.f148a.iterator();
        while (it.hasNext()) {
            it.next().m78s(c20355x0);
        }
        this.f148a.clear();
        Iterator it2 = new ArrayList(this.f152e).iterator();
        while (it2.hasNext()) {
            ((C0049t0) it2.next()).m149k(c20355x0);
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m225f() {
        return this.f151d != null;
    }

    /* JADX INFO: renamed from: g */
    public void m226g() {
        C2082p.m8933a();
        Log.d("TakePictureManager", "Issue the next TakePictureRequest.");
        if (m225f()) {
            Log.d("TakePictureManager", "There is already a request in-flight.");
            return;
        }
        if (this.f153f) {
            Log.d("TakePictureManager", "The class is paused.");
            return;
        }
        if (this.f150c.m215h() == 0) {
            Log.d("TakePictureManager", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        AbstractC0021f1 abstractC0021f1Poll = this.f148a.poll();
        if (abstractC0021f1Poll == null) {
            Log.d("TakePictureManager", "No new request.");
            return;
        }
        C0049t0 c0049t0 = new C0049t0(abstractC0021f1Poll, this);
        m232m(c0049t0);
        C18590d<C0032l, C0043q0> c18590dM212e = this.f150c.m212e(abstractC0021f1Poll, c0049t0, c0049t0.m152n());
        C0032l c0032l = c18590dM212e.f94413a;
        Objects.requireNonNull(c0032l);
        C0043q0 c0043q0 = c18590dM212e.f94414b;
        Objects.requireNonNull(c0043q0);
        this.f150c.m220m(c0043q0);
        c0049t0.m156r(m231l(c0032l));
    }

    /* JADX INFO: renamed from: h */
    public void m227h(AbstractC0021f1 abstractC0021f1) {
        C2082p.m8933a();
        this.f148a.offer(abstractC0021f1);
        m226g();
    }

    /* JADX INFO: renamed from: i */
    public void m228i() {
        C2082p.m8933a();
        this.f153f = true;
        C0049t0 c0049t0 = this.f151d;
        if (c0049t0 != null) {
            c0049t0.m150l();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m229j() {
        C2082p.m8933a();
        this.f153f = false;
        m226g();
    }

    /* JADX INFO: renamed from: k */
    public void m230k(C0060z c0060z) {
        C2082p.m8933a();
        this.f150c = c0060z;
        c0060z.m218k(this);
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceFutureC16850n<Void> m231l(C0032l c0032l) {
        C2082p.m8933a();
        this.f149b.mo206b();
        InterfaceFutureC16850n<Void> interfaceFutureC16850nMo205a = this.f149b.mo205a(c0032l.m99a());
        C13238n.m71003j(interfaceFutureC16850nMo205a, new a(c0032l), C12936a.m69827d());
        return interfaceFutureC16850nMo205a;
    }

    /* JADX INFO: renamed from: m */
    public final void m232m(final C0049t0 c0049t0) {
        C18595i.m90009i(!m225f());
        this.f151d = c0049t0;
        c0049t0.m152n().mo245e(new Runnable() { // from class: a0.w0
            @Override // java.lang.Runnable
            public final void run() {
                C0061z0.m221c(this.f136a);
            }
        }, C12936a.m69824a());
        this.f152e.add(c0049t0);
        c0049t0.m153o().mo245e(new Runnable() { // from class: a0.x0
            @Override // java.lang.Runnable
            public final void run() {
                this.f138a.f152e.remove(c0049t0);
            }
        }, C12936a.m69824a());
    }
}
