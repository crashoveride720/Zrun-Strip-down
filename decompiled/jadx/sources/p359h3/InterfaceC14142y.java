package p359h3;

import androidx.media3.common.C1072a;
import p321f3.InterfaceC13505c0;
import p384i3.InterfaceC14466d;
import p567q2.AbstractC17569k0;
import p567q2.C17571l0;
import p631t2.C18642w;

/* JADX INFO: renamed from: h3.y */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC14142y extends InterfaceC14117c0 {

    /* JADX INFO: renamed from: h3.y$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        InterfaceC14142y[] mo74339a(a[] aVarArr, InterfaceC14466d interfaceC14466d, InterfaceC13505c0.b bVar, AbstractC17569k0 abstractC17569k0);
    }

    /* JADX INFO: renamed from: d */
    void mo74335d();

    /* JADX INFO: renamed from: e */
    int mo74336e();

    /* JADX INFO: renamed from: f */
    void mo74337f(float f10);

    /* JADX INFO: renamed from: g */
    default void mo74343g() {
    }

    /* JADX INFO: renamed from: i */
    default void mo74344i(boolean z10) {
    }

    /* JADX INFO: renamed from: j */
    void mo74338j();

    /* JADX INFO: renamed from: k */
    C1072a mo72416k();

    /* JADX INFO: renamed from: l */
    default void mo74345l() {
    }

    /* JADX INFO: renamed from: m */
    int mo74346m();

    /* JADX INFO: renamed from: h3.y$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C17571l0 f78118a;

        /* JADX INFO: renamed from: b */
        public final int[] f78119b;

        /* JADX INFO: renamed from: c */
        public final int f78120c;

        public a(C17571l0 c17571l0, int[] iArr, int i10) {
            if (iArr.length == 0) {
                C18642w.m90340e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f78118a = c17571l0;
            this.f78119b = iArr;
            this.f78120c = i10;
        }

        public a(C17571l0 c17571l0, int... iArr) {
            this(c17571l0, iArr, 0);
        }
    }
}
