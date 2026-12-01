package p029b7;

import java.util.List;
import kotlin.jvm.internal.C15506h0;
import no.InterfaceC16567l;
import p045c7.C2144i;
import p045c7.C2145j;
import p300e7.AbstractC13292c;
import p348g7.C13875c;
import p490n6.C16418l;
import p490n6.C16419m;
import p765yn.C20771a0;
import p765yn.C20796n;
import p765yn.C20803r;

/* JADX INFO: renamed from: b7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1527h {

    /* JADX INFO: renamed from: a */
    public static final C16418l.c<List<AbstractC13292c>> f7100a = new C16418l.c<>(C20803r.m97725l());

    /* JADX INFO: renamed from: b */
    public static final C16418l.c<C2144i> f7101b = new C16418l.c<>(C2145j.m9134a(4096, 4096));

    /* JADX INFO: renamed from: c */
    public static final C16418l.c<Boolean> f7102c = new C16418l.c<>(Boolean.FALSE);

    /* JADX INFO: renamed from: d */
    public static final C16418l.c<Boolean> f7103d = new C16418l.c<>(Boolean.TRUE);

    /* JADX INFO: renamed from: a */
    public static CharSequence m8088a(C15506h0 c15506h0, AbstractC13292c abstractC13292c) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = c15506h0.f83332a;
        c15506h0.f83332a = i10 + 1;
        sb2.append(i10);
        sb2.append(':');
        sb2.append(abstractC13292c.mo71556a());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final C1525f.a m8089b(C1525f.a aVar, boolean z10) {
        return C1530k.m8099c(aVar, z10 ? 200 : 0);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m8090c(C1536q c1536q) {
        return ((Boolean) C16419m.m82638b(c1536q, f7102c)).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m8091d(C1525f c1525f) {
        return ((Boolean) C16419m.m82637a(c1525f, f7103d)).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public static final C2144i m8092e(C1525f c1525f) {
        return (C2144i) C16419m.m82637a(c1525f, f7101b);
    }

    /* JADX INFO: renamed from: f */
    public static final C2144i m8093f(C1536q c1536q) {
        return (C2144i) C16419m.m82638b(c1536q, f7101b);
    }

    /* JADX INFO: renamed from: g */
    public static final List<AbstractC13292c> m8094g(C1525f c1525f) {
        return (List) C16419m.m82637a(c1525f, f7100a);
    }

    /* JADX INFO: renamed from: h */
    public static final C1525f.a m8095h(C1525f.a aVar, List<? extends AbstractC13292c> list) {
        aVar.m8044f().m82635b(f7100a, C13875c.m73620c(list));
        final C15506h0 c15506h0 = new C15506h0();
        aVar.m8046h("coil#transformations", C20771a0.m97542h0(list, null, null, null, 0, null, new InterfaceC16567l() { // from class: b7.g
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C1527h.m8088a(c15506h0, (AbstractC13292c) obj);
            }
        }, 31, null));
        return aVar;
    }

    /* JADX INFO: renamed from: i */
    public static final C1525f.a m8096i(C1525f.a aVar, AbstractC13292c... abstractC13292cArr) {
        return m8095h(aVar, C20796n.m97695k0(abstractC13292cArr));
    }
}
