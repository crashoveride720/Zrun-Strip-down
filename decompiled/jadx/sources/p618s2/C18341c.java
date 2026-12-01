package p618s2;

import java.util.List;
import kg.AbstractC15400v0;
import kg.AbstractC15407z;
import p416jg.InterfaceC14884g;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C18341c {

    /* JADX INFO: renamed from: c */
    public static final AbstractC15400v0<C18339a> f93650c = AbstractC15400v0.m79694d().m79698f(new InterfaceC14884g() { // from class: s2.b
        @Override // p416jg.InterfaceC14884g
        public final Object apply(Object obj) {
            return Integer.valueOf(((C18339a) obj).f93631r);
        }
    });

    /* JADX INFO: renamed from: d */
    public static final C18341c f93651d = new C18341c(AbstractC15407z.m79719C(), 0);

    /* JADX INFO: renamed from: e */
    public static final String f93652e = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: f */
    public static final String f93653f = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: a */
    public final AbstractC15407z<C18339a> f93654a;

    /* JADX INFO: renamed from: b */
    public final long f93655b;

    public C18341c(List<C18339a> list, long j10) {
        this.f93654a = AbstractC15407z.m79728M(f93650c, list);
        this.f93655b = j10;
    }
}
