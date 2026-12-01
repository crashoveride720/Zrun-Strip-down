package pk;

import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: pk.d */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC17471d {
    WATCH(185, "手表"),
    PHONE_CASE(176, "手机壳"),
    ALARM_CLOCK(177, "闹钟"),
    SPEAKER(178, "音响"),
    BAJI(179, "吧唧");


    /* JADX INFO: renamed from: a */
    public final int f89089a;

    /* JADX INFO: renamed from: b */
    public final String f89090b;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ InterfaceC13781a f89088j = C13782b.m73170a(m85420a());

    /* JADX INFO: renamed from: c */
    public static final a f89081c = new a(null);

    EnumC17471d(int i10, String str) {
        this.f89089a = i10;
        this.f89090b = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m85421b() {
        return this.f89090b;
    }

    /* JADX INFO: renamed from: c */
    public final int m85422c() {
        return this.f89089a;
    }

    /* JADX INFO: renamed from: pk.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        /* JADX INFO: renamed from: a */
        public final EnumC17471d m85423a(int i10) {
            for (EnumC17471d enumC17471d : EnumC17471d.values()) {
                if (enumC17471d.m85422c() == i10) {
                    if (enumC17471d == null) {
                        return EnumC17471d.WATCH;
                    }
                    return enumC17471d;
                }
            }
            enumC17471d = null;
            if (enumC17471d == null) {
                return EnumC17471d.WATCH;
            }
            return enumC17471d;
        }

        public a() {
        }
    }
}
