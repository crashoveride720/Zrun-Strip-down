package com.baidu.navisdk.pronavi.jmode.asr.view;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6759f;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.EnumC6760g;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5691c {

    /* JADX INFO: renamed from: f */
    public static final a f27480f = new a(null);

    /* JADX INFO: renamed from: g */
    private static final b f27481g = new b("xdman/first_listen/first_listen.json", "xdman/first_listen/images", false);

    /* JADX INFO: renamed from: h */
    private static final b f27482h = new b("xdman/second_listen/second_listen.json", "xdman/second_listen/images", false, 4, null);

    /* JADX INFO: renamed from: i */
    private static final b f27483i = new b("xdman/recognize/recognize.json", "xdman/recognize/images", false, 4, null);

    /* JADX INFO: renamed from: j */
    private static final b f27484j;

    /* JADX INFO: renamed from: k */
    private static final b f27485k;

    /* JADX INFO: renamed from: l */
    private static final b f27486l;

    /* JADX INFO: renamed from: m */
    private static final b f27487m;

    /* JADX INFO: renamed from: n */
    private static final b f27488n;

    /* JADX INFO: renamed from: o */
    private static final b f27489o;

    /* JADX INFO: renamed from: p */
    private static final b f27490p;

    /* JADX INFO: renamed from: q */
    private static final b f27491q;

    /* JADX INFO: renamed from: r */
    private static final b f27492r;

    /* JADX INFO: renamed from: s */
    private static final b f27493s;

    /* JADX INFO: renamed from: t */
    private static final b f27494t;

    /* JADX INFO: renamed from: a */
    private b f27495a;

    /* JADX INFO: renamed from: b */
    private b f27496b;

    /* JADX INFO: renamed from: c */
    private b f27497c;

    /* JADX INFO: renamed from: d */
    private b f27498d;

    /* JADX INFO: renamed from: e */
    private b f27499e;

    static {
        C15509j c15509j = null;
        f27484j = new b("xdman/positive_speak/positive_speak.json", "xdman/positive_speak/images", false, 4, c15509j);
        b bVar = new b("xdman/negative_speak/negative_speak.json", "xdman/negative_speak/images", false, 4, null);
        f27485k = bVar;
        f27486l = bVar;
        f27487m = new b("xdman/bigpanel/wave/wave.json", "xdman/bigpanel/wave/images", false, 4, null);
        f27488n = new b("xdman/bigpanel/ball/ball.json", "xdman/bigpanel/ball/images", false, 4, null);
        f27489o = new b("xdman/bigpanel/enter/enter.json", "xdman/bigpanel/enter/images", false, 4, null);
        b bVar2 = new b("xdman/manbg/listen/listen.json", "xdman/manbg/listen/images", false, 4, null);
        f27490p = bVar2;
        b bVar3 = new b("xdman/manbg/speak/speak.json", "xdman/manbg/speak/images", false, 4, null);
        f27491q = bVar3;
        f27492r = bVar2;
        f27493s = bVar3;
        f27494t = new b("xdman/default/default.json", "xdman/default/images", false, 4, c15509j);
    }

    /* JADX INFO: renamed from: a */
    public final b m27792a() {
        return this.f27497c;
    }

    /* JADX INFO: renamed from: b */
    public final b m27794b() {
        return this.f27499e;
    }

    /* JADX INFO: renamed from: c */
    public final b m27796c() {
        return this.f27495a;
    }

    /* JADX INFO: renamed from: d */
    public final b m27798d() {
        return this.f27498d;
    }

    /* JADX INFO: renamed from: e */
    public final b m27800e() {
        return this.f27496b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.c$a */
    public static final class a {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.c$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C21524a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f27500a;

            static {
                int[] iArr = new int[EnumC6760g.values().length];
                iArr[EnumC6760g.START.ordinal()] = 1;
                iArr[EnumC6760g.RELISTEN.ordinal()] = 2;
                iArr[EnumC6760g.LISTEN.ordinal()] = 3;
                iArr[EnumC6760g.RECOGNIZE.ordinal()] = 4;
                iArr[EnumC6760g.PLAY.ordinal()] = 5;
                iArr[EnumC6760g.MUTIPLY_PLAY.ordinal()] = 6;
                iArr[EnumC6760g.REJECT.ordinal()] = 7;
                f27500a = iArr;
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: o */
        private final boolean m27803o() {
            return C5032a.m23099b().m23105a("xd_man_bg_en", true);
        }

        /* JADX INFO: renamed from: p */
        private final boolean m27804p() {
            return C5032a.m23099b().m23105a("xd_ball_en", true);
        }

        /* JADX INFO: renamed from: q */
        private final boolean m27805q() {
            return C5032a.m23099b().m23105a("xd_enter_en", true);
        }

        /* JADX INFO: renamed from: r */
        private final boolean m27806r() {
            return C5032a.m23099b().m23105a("xd_man_en", true);
        }

        /* JADX INFO: renamed from: s */
        private final boolean m27807s() {
            return C5032a.m23099b().m23105a("xd_start_en", true);
        }

        /* JADX INFO: renamed from: t */
        private final boolean m27808t() {
            return C5032a.m23099b().m23105a("xd_wave_en", true);
        }

        /* JADX INFO: renamed from: a */
        public final C5691c m27810a(C6759f c6759f, boolean z10, boolean z11) {
            C5691c c5691c = new C5691c();
            if ((c6759f != null ? c6759f.m34055d() : null) == EnumC6760g.INVALID) {
                return c5691c;
            }
            c5691c.m27801e(m27824n());
            c5691c.m27793a(m27809a());
            EnumC6760g enumC6760gM34055d = c6759f != null ? c6759f.m34055d() : null;
            switch (enumC6760gM34055d == null ? -1 : C21524a.f27500a[enumC6760gM34055d.ordinal()]) {
                case 1:
                    c5691c.m27797c((z10 && m27807s()) ? m27823m() : m27822l());
                    c5691c.m27799d((z10 && m27805q()) ? null : m27817g());
                    c5691c.m27795b(m27805q() ? m27813c() : null);
                    break;
                case 2:
                    c5691c.m27797c(m27822l());
                    c5691c.m27799d(m27817g());
                    break;
                case 3:
                    c5691c.m27797c(m27822l());
                    c5691c.m27799d(m27814d());
                    break;
                case 4:
                    c5691c.m27797c(m27820j());
                    c5691c.m27799d(m27814d());
                    break;
                case 5:
                case 6:
                    c5691c.m27799d(m27816f());
                    C4866b c4866bM19245f = C4338e.m19198E().m19245f();
                    c5691c.m27797c((c4866bM19245f == null || c4866bM19245f.f22961M0 != 2) ? m27819i() : m27818h());
                    break;
                case 7:
                    c5691c.m27797c(m27821k());
                    c5691c.m27799d(m27815e());
                    break;
            }
            m27802a(c5691c);
            return c5691c;
        }

        /* JADX INFO: renamed from: b */
        public final b m27812b() {
            return C5691c.f27494t;
        }

        /* JADX INFO: renamed from: c */
        public final b m27813c() {
            return C5691c.f27489o;
        }

        /* JADX INFO: renamed from: d */
        public final b m27814d() {
            return C5691c.f27490p;
        }

        /* JADX INFO: renamed from: e */
        public final b m27815e() {
            return C5691c.f27493s;
        }

        /* JADX INFO: renamed from: f */
        public final b m27816f() {
            return C5691c.f27491q;
        }

        /* JADX INFO: renamed from: g */
        public final b m27817g() {
            return C5691c.f27492r;
        }

        /* JADX INFO: renamed from: h */
        public final b m27818h() {
            return C5691c.f27485k;
        }

        /* JADX INFO: renamed from: i */
        public final b m27819i() {
            return C5691c.f27484j;
        }

        /* JADX INFO: renamed from: j */
        public final b m27820j() {
            return C5691c.f27483i;
        }

        /* JADX INFO: renamed from: k */
        public final b m27821k() {
            return C5691c.f27486l;
        }

        /* JADX INFO: renamed from: l */
        public final b m27822l() {
            return C5691c.f27482h;
        }

        /* JADX INFO: renamed from: m */
        public final b m27823m() {
            return C5691c.f27481g;
        }

        /* JADX INFO: renamed from: n */
        public final b m27824n() {
            return C5691c.f27487m;
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C5691c m27811a(boolean z10) {
            C5691c c5691c = new C5691c();
            c5691c.m27795b(m27813c());
            m27802a(c5691c);
            return c5691c;
        }

        /* JADX INFO: renamed from: a */
        private final void m27802a(C5691c c5691c) {
            if (!m27808t() && c5691c.m27800e() != null) {
                c5691c.m27801e(null);
            }
            if (!m27804p() && c5691c.m27792a() != null) {
                c5691c.m27793a(null);
            }
            if (!m27806r() && c5691c.m27796c() != null) {
                c5691c.m27797c(m27812b());
            }
            if (m27803o() || c5691c.m27798d() == null) {
                return;
            }
            c5691c.m27799d(null);
        }

        /* JADX INFO: renamed from: a */
        public final b m27809a() {
            return C5691c.f27488n;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27793a(b bVar) {
        this.f27497c = bVar;
    }

    /* JADX INFO: renamed from: b */
    public final void m27795b(b bVar) {
        this.f27499e = bVar;
    }

    /* JADX INFO: renamed from: c */
    public final void m27797c(b bVar) {
        this.f27495a = bVar;
    }

    /* JADX INFO: renamed from: d */
    public final void m27799d(b bVar) {
        this.f27498d = bVar;
    }

    /* JADX INFO: renamed from: e */
    public final void m27801e(b bVar) {
        this.f27496b = bVar;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private String f27501a;

        /* JADX INFO: renamed from: b */
        private String f27502b;

        /* JADX INFO: renamed from: c */
        private boolean f27503c;

        public /* synthetic */ b(String str, String str2, boolean z10, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? true : z10);
        }

        /* JADX INFO: renamed from: a */
        public final String m27825a() {
            return this.f27501a;
        }

        /* JADX INFO: renamed from: b */
        public final String m27826b() {
            return this.f27502b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f27501a, bVar.f27501a) && C15526s.m79938b(this.f27502b, bVar.f27502b) && this.f27503c == bVar.f27503c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public int hashCode() {
            String str = this.f27501a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f27502b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z10 = this.f27503c;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            return iHashCode2 + r10;
        }

        public String toString() {
            return "Item(animatePath=" + this.f27501a + ", imagePath=" + this.f27502b + ", isManRepeat=" + this.f27503c + ')';
        }

        public b(String str, String str2, boolean z10) {
            this.f27501a = str;
            this.f27502b = str2;
            this.f27503c = z10;
        }

        public b() {
            this(null, null, false, 7, null);
        }
    }
}
