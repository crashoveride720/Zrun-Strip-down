package p627sp;

import java.io.IOException;
import java.util.Iterator;
import p614rp.AbstractC18249s;
import p614rp.C18210b0;
import p614rp.C18220e1;
import p614rp.C18238m0;
import p614rp.C18247r;
import p765yn.C20786i;

/* JADX INFO: renamed from: sp.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C18530d {
    /* JADX INFO: renamed from: a */
    public static final void m89850a(AbstractC18249s abstractC18249s, C18238m0 c18238m0, boolean z10) throws IOException {
        abstractC18249s.getClass();
        c18238m0.getClass();
        C20786i c20786i = new C20786i();
        for (C18238m0 c18238m0M88696g = c18238m0; c18238m0M88696g != null && !abstractC18249s.m88774D(c18238m0M88696g); c18238m0M88696g = c18238m0M88696g.m88696g()) {
            c20786i.addFirst(c18238m0M88696g);
        }
        if (z10 && c20786i.isEmpty()) {
            C18210b0.m88530a(c18238m0, " already exists.");
            return;
        }
        Iterator<E> it = c20786i.iterator();
        while (it.hasNext()) {
            AbstractC18249s.m88773l(abstractC18249s, (C18238m0) it.next(), false, 2, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m89851b(AbstractC18249s abstractC18249s, C18238m0 c18238m0) throws IOException {
        abstractC18249s.getClass();
        c18238m0.getClass();
        return abstractC18249s.mo88542W(c18238m0) != null;
    }

    /* JADX INFO: renamed from: c */
    public static final C18247r m89852c(AbstractC18249s abstractC18249s, C18238m0 c18238m0) throws IOException {
        abstractC18249s.getClass();
        c18238m0.getClass();
        C18247r c18247rMo88542W = abstractC18249s.mo88542W(c18238m0);
        if (c18247rMo88542W != null) {
            return c18247rMo88542W;
        }
        C18220e1.m88572a("no such file: ", c18238m0);
        return null;
    }
}
