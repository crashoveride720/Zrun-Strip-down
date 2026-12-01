package pk;

import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: pk.c */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC17470c {
    SQUARE((byte) 108, "方形"),
    CIRCLE((byte) 109, "圆形");


    /* JADX INFO: renamed from: a */
    public final byte f89079a;

    /* JADX INFO: renamed from: b */
    public final String f89080b;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ InterfaceC13781a f89078g = C13782b.m73170a(m85416a());

    /* JADX INFO: renamed from: c */
    public static final a f89074c = new a(null);

    EnumC17470c(byte b10, String str) {
        this.f89079a = b10;
        this.f89080b = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m85417b() {
        return this.f89080b;
    }

    /* JADX INFO: renamed from: c */
    public final byte m85418c() {
        return this.f89079a;
    }

    /* JADX INFO: renamed from: pk.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        /* JADX INFO: renamed from: a */
        public final EnumC17470c m85419a(byte b10) {
            for (EnumC17470c enumC17470c : EnumC17470c.values()) {
                if (enumC17470c.m85418c() == b10) {
                    if (enumC17470c == null) {
                        return EnumC17470c.SQUARE;
                    }
                    return enumC17470c;
                }
            }
            enumC17470c = null;
            if (enumC17470c == null) {
                return EnumC17470c.SQUARE;
            }
            return enumC17470c;
        }

        public a() {
        }
    }
}
