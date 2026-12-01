package p687vo;

import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: vo.q */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC19628q {
    IGNORE_CASE(2, 0, 2, null),
    MULTILINE(8, 0, 2, null),
    LITERAL(16, 0, 2, null),
    UNIX_LINES(1, 0, 2, null),
    COMMENTS(4, 0, 2, null),
    DOT_MATCHES_ALL(32, 0, 2, null),
    CANON_EQ(128, 0, 2, null);


    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ InterfaceC13781a f98205k = C13782b.m73170a(m93990a());

    /* JADX INFO: renamed from: a */
    public final int f98206a;

    /* JADX INFO: renamed from: b */
    public final int f98207b;

    /* synthetic */ EnumC19628q(int i10, int i11, int i12, C15509j c15509j) {
        this(i10, (i12 & 2) != 0 ? i10 : i11);
    }

    /* JADX INFO: renamed from: b */
    public int m93991b() {
        return this.f98206a;
    }

    EnumC19628q(int i10, int i11) {
        this.f98206a = i10;
        this.f98207b = i11;
    }
}
