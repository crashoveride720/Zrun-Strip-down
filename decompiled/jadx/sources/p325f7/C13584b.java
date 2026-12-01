package p325f7;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.C15509j;
import p029b7.C1524e;
import p029b7.C1540u;
import p029b7.InterfaceC1531l;
import p045c7.EnumC2141f;
import p490n6.C16412h0;
import p490n6.C16427u;
import p490n6.InterfaceC16420n;
import p508o6.C16666h;
import p508o6.EnumC16662f;

/* JADX INFO: renamed from: f7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13584b implements InterfaceC13586d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13587e f76090a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1531l f76091b;

    /* JADX INFO: renamed from: c */
    public final int f76092c;

    /* JADX INFO: renamed from: d */
    public final boolean f76093d;

    public C13584b(InterfaceC13587e interfaceC13587e, InterfaceC1531l interfaceC1531l, int i10, boolean z10) {
        this.f76090a = interfaceC13587e;
        this.f76091b = interfaceC1531l;
        this.f76092c = i10;
        this.f76093d = z10;
        if (i10 > 0) {
            return;
        }
        C16412h0.m82600a("durationMillis must be > 0.");
        throw null;
    }

    @Override // p325f7.InterfaceC13586d
    /* JADX INFO: renamed from: a */
    public void mo72696a() {
        Drawable drawableMo70168e = this.f76090a.mo70168e();
        InterfaceC16420n image = this.f76091b.getImage();
        Drawable drawableM82654a = image != null ? C16427u.m82654a(image, this.f76090a.getView().getResources()) : null;
        EnumC2141f enumC2141fM8035w = this.f76091b.getRequest().m8035w();
        int i10 = this.f76092c;
        InterfaceC1531l interfaceC1531l = this.f76091b;
        C13583a c13583a = new C13583a(drawableMo70168e, drawableM82654a, enumC2141fM8035w, i10, ((interfaceC1531l instanceof C1540u) && ((C1540u) interfaceC1531l).m8134b()) ? false : true, this.f76093d);
        InterfaceC1531l interfaceC1531l2 = this.f76091b;
        if (interfaceC1531l2 instanceof C1540u) {
            this.f76090a.mo70165a(C16427u.m82656c(c13583a));
        } else if (interfaceC1531l2 instanceof C1524e) {
            this.f76090a.mo70167d(C16427u.m82656c(c13583a));
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: f7.b$a */
    public static final class a implements InterfaceC13586d.a {

        /* JADX INFO: renamed from: c */
        public final int f76094c;

        /* JADX INFO: renamed from: d */
        public final boolean f76095d;

        public a(int i10, boolean z10) {
            this.f76094c = i10;
            this.f76095d = z10;
            if (i10 > 0) {
                return;
            }
            C16412h0.m82600a("durationMillis must be > 0.");
            throw null;
        }

        @Override // p325f7.InterfaceC13586d.a
        /* JADX INFO: renamed from: a */
        public InterfaceC13586d mo72697a(InterfaceC13587e interfaceC13587e, InterfaceC1531l interfaceC1531l) {
            if ((interfaceC1531l instanceof C1540u) && ((C1540u) interfaceC1531l).m8133a() != EnumC16662f.MEMORY_CACHE) {
                return new C13584b(interfaceC13587e, interfaceC1531l, this.f76094c, this.f76095d);
            }
            return InterfaceC13586d.a.f76099b.mo72697a(interfaceC13587e, interfaceC1531l);
        }

        public /* synthetic */ a(int i10, boolean z10, int i11, C15509j c15509j) {
            this((i11 & 1) != 0 ? 200 : i10, (i11 & 2) != 0 ? false : z10);
        }
    }
}
