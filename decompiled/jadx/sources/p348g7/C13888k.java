package p348g7;

import java.io.FileNotFoundException;
import java.io.IOException;
import p614rp.AbstractC18249s;
import p614rp.C18238m0;
import p687vo.C19614g0;
import p739xn.C20243y;
import ro.AbstractC18202c;
import ro.C18205f;

/* JADX INFO: renamed from: g7.k */
/* JADX INFO: loaded from: classes.dex */
public final class C13888k {
    /* JADX INFO: renamed from: a */
    public static final void m73665a(AbstractC18249s abstractC18249s, C18238m0 c18238m0, boolean z10) {
        if (z10) {
            C13882f0.m73637f(abstractC18249s.mo85139c0(c18238m0, true));
        } else {
            if (abstractC18249s.m88774D(c18238m0)) {
                return;
            }
            C13882f0.m73637f(abstractC18249s.m88776a0(c18238m0));
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m73666b(AbstractC18249s abstractC18249s, C18238m0 c18238m0, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        m73665a(abstractC18249s, c18238m0, z10);
    }

    /* JADX INFO: renamed from: c */
    public static final C18238m0 m73667c(AbstractC18249s abstractC18249s) {
        C18238m0 c18238m0M88698l;
        do {
            c18238m0M88698l = AbstractC18249s.f93390c.m88698l("tmp_" + ((Object) C20243y.m95679e(C18205f.m88510a(AbstractC18202c.f93315a))));
        } while (abstractC18249s.m88774D(c18238m0M88698l));
        m73665a(abstractC18249s, c18238m0M88698l, true);
        return c18238m0M88698l;
    }

    /* JADX INFO: renamed from: d */
    public static final void m73668d(AbstractC18249s abstractC18249s, C18238m0 c18238m0) throws IOException {
        try {
            IOException iOException = null;
            for (C18238m0 c18238m1 : abstractC18249s.mo88541F(c18238m0)) {
                try {
                    if (abstractC18249s.m88775P(c18238m1).m88771f()) {
                        m73668d(abstractC18249s, c18238m1);
                    }
                    abstractC18249s.m88780m(c18238m1);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m73669e(C18238m0 c18238m0) {
        return C19614g0.m93894Z0(c18238m0.m88694e(), '.', "");
    }
}
