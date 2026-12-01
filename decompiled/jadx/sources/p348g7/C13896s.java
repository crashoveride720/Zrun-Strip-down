package p348g7;

import kotlin.jvm.internal.C15509j;
import p045c7.C2144i;
import p045c7.InterfaceC2136a;

/* JADX INFO: renamed from: g7.s */
/* JADX INFO: loaded from: classes.dex */
public final class C13896s implements InterfaceC13891n {

    /* JADX INFO: renamed from: a */
    public static final a f77210a = new a(null);

    public C13896s(InterfaceC13897t interfaceC13897t) {
    }

    @Override // p348g7.InterfaceC13891n
    /* JADX INFO: renamed from: a */
    public boolean mo73672a() {
        return C13887j.f77198a.m73664b(null);
    }

    @Override // p348g7.InterfaceC13891n
    /* JADX INFO: renamed from: b */
    public boolean mo73673b(C2144i c2144i) {
        InterfaceC2136a interfaceC2136aM9133d = c2144i.m9133d();
        if ((interfaceC2136aM9133d instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9133d).m9123f() : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        InterfaceC2136a interfaceC2136aM9132c = c2144i.m9132c();
        return (interfaceC2136aM9132c instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9132c).m9123f() : Integer.MAX_VALUE) > 100;
    }

    /* JADX INFO: renamed from: g7.s$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
