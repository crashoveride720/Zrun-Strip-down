package p581qh;

import p732xg.C20165b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qh.c */
/* JADX INFO: loaded from: classes4.dex */
public abstract class EnumC17691c {

    /* JADX INFO: renamed from: a */
    public static final EnumC17691c f90365a;

    /* JADX INFO: renamed from: b */
    public static final EnumC17691c f90366b;

    /* JADX INFO: renamed from: c */
    public static final EnumC17691c f90367c;

    /* JADX INFO: renamed from: d */
    public static final EnumC17691c f90368d;

    /* JADX INFO: renamed from: e */
    public static final EnumC17691c f90369e;

    /* JADX INFO: renamed from: f */
    public static final EnumC17691c f90370f;

    /* JADX INFO: renamed from: g */
    public static final EnumC17691c f90371g;

    /* JADX INFO: renamed from: h */
    public static final EnumC17691c f90372h;

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ EnumC17691c[] f90373i;

    /* JADX INFO: renamed from: qh.c$a */
    public static enum a extends EnumC17691c {
        public a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // p581qh.EnumC17691c
        /* JADX INFO: renamed from: a */
        public boolean mo86277a(int i10, int i11) {
            return ((i10 + i11) & 1) == 0;
        }
    }

    static {
        a aVar = new a("DATA_MASK_000", 0);
        f90365a = aVar;
        EnumC17691c enumC17691c = new EnumC17691c("DATA_MASK_001", 1) { // from class: qh.c.b
            {
                a aVar2 = null;
            }

            @Override // p581qh.EnumC17691c
            /* JADX INFO: renamed from: a */
            public boolean mo86277a(int i10, int i11) {
                return (i10 & 1) == 0;
            }
        };
        f90366b = enumC17691c;
        EnumC17691c enumC17691c2 = new EnumC17691c("DATA_MASK_010", 2) { // from class: qh.c.c
            {
                a aVar2 = null;
            }

            @Override // p581qh.EnumC17691c
            /* JADX INFO: renamed from: a */
            public boolean mo86277a(int i10, int i11) {
                return i11 % 3 == 0;
            }
        };
        f90367c = enumC17691c2;
        EnumC17691c enumC17691c3 = new EnumC17691c("DATA_MASK_011", 3) { // from class: qh.c.d
            {
                a aVar2 = null;
            }

            @Override // p581qh.EnumC17691c
            /* JADX INFO: renamed from: a */
            public boolean mo86277a(int i10, int i11) {
                return (i10 + i11) % 3 == 0;
            }
        };
        f90368d = enumC17691c3;
        EnumC17691c enumC17691c4 = new EnumC17691c("DATA_MASK_100", 4) { // from class: qh.c.e
            {
                a aVar2 = null;
            }

            @Override // p581qh.EnumC17691c
            /* JADX INFO: renamed from: a */
            public boolean mo86277a(int i10, int i11) {
                return (((i10 / 2) + (i11 / 3)) & 1) == 0;
            }
        };
        f90369e = enumC17691c4;
        EnumC17691c enumC17691c5 = new EnumC17691c("DATA_MASK_101", 5) { // from class: qh.c.f
            {
                a aVar2 = null;
            }

            @Override // p581qh.EnumC17691c
            /* JADX INFO: renamed from: a */
            public boolean mo86277a(int i10, int i11) {
                return (i10 * i11) % 6 == 0;
            }
        };
        f90370f = enumC17691c5;
        EnumC17691c enumC17691c6 = new EnumC17691c("DATA_MASK_110", 6) { // from class: qh.c.g
            {
                a aVar2 = null;
            }

            @Override // p581qh.EnumC17691c
            /* JADX INFO: renamed from: a */
            public boolean mo86277a(int i10, int i11) {
                return (i10 * i11) % 6 < 3;
            }
        };
        f90371g = enumC17691c6;
        EnumC17691c enumC17691c7 = new EnumC17691c("DATA_MASK_111", 7) { // from class: qh.c.h
            {
                a aVar2 = null;
            }

            @Override // p581qh.EnumC17691c
            /* JADX INFO: renamed from: a */
            public boolean mo86277a(int i10, int i11) {
                return (((i10 + i11) + ((i10 * i11) % 3)) & 1) == 0;
            }
        };
        f90372h = enumC17691c7;
        f90373i = new EnumC17691c[]{aVar, enumC17691c, enumC17691c2, enumC17691c3, enumC17691c4, enumC17691c5, enumC17691c6, enumC17691c7};
    }

    public EnumC17691c(String str, int i10) {
        super(str, i10);
    }

    public static EnumC17691c valueOf(String str) {
        return (EnumC17691c) Enum.valueOf(EnumC17691c.class, str);
    }

    public static EnumC17691c[] values() {
        return (EnumC17691c[]) f90373i.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo86277a(int i10, int i11);

    /* JADX INFO: renamed from: b */
    public final void m86278b(C20165b c20165b, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            for (int i12 = 0; i12 < i10; i12++) {
                if (mo86277a(i11, i12)) {
                    c20165b.m95416d(i12, i11);
                }
            }
        }
    }

    public /* synthetic */ EnumC17691c(String str, int i10, a aVar) {
        this(str, i10);
    }
}
