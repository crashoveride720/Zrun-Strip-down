package sj;

import kotlin.jvm.internal.C15509j;
import p583qj.C17709h;
import p583qj.C17710i;

/* JADX INFO: renamed from: sj.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C18504h extends C18503g {

    /* JADX INFO: renamed from: f */
    public volatile boolean f94225f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18504h(String str, String str2) {
        super(true, str, str2, null);
        str.getClass();
        str2.getClass();
    }

    @Override // sj.C18503g
    /* JADX INFO: renamed from: i */
    public void mo89780i() {
        this.f94225f = true;
        if (m89776e() == 2 || !m89782k()) {
            return;
        }
        C17710i.m86351d("FlowTask", "Virtual Flow Task " + m89777f() + " done", null, 4, null);
        m89781j(2);
        C17709h c17709h = C17709h.f90429a;
        c17709h.m86346e().m89766l();
        c17709h.m86346e().m89765k(m89777f());
    }

    /* JADX INFO: renamed from: k */
    public final boolean m89782k() {
        while (true) {
            boolean z10 = true;
            for (String str : m89775d()) {
                if (!z10 || !C17709h.f90429a.m86346e().m89762h(str).m89778g()) {
                    z10 = false;
                }
            }
            return z10;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m89783l() {
        if (this.f94225f) {
            mo89780i();
        }
    }

    public /* synthetic */ C18504h(String str, String str2, int i10, C15509j c15509j) {
        this(str, (i10 & 2) != 0 ? "" : str2);
    }
}
