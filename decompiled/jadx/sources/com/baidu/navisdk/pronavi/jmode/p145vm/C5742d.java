package com.baidu.navisdk.pronavi.jmode.p145vm;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.guide.C5448c;
import com.baidu.navisdk.pronavi.data.guide.EnumC5446a;
import com.baidu.navisdk.pronavi.data.model.C5478s;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5742d extends C5429d {

    /* JADX INFO: renamed from: b */
    private final C1065y<b> f27635b = new C1065y<>();

    /* JADX INFO: renamed from: c */
    private final b f27636c = new b();

    /* JADX INFO: renamed from: d */
    private final b f27637d = new b();

    /* JADX INFO: renamed from: e */
    private boolean f27638e;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.d$c */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27657a;

        static {
            int[] iArr = new int[EnumC5446a.values().length];
            iArr[EnumC5446a.VDR_FUZZY.ordinal()] = 1;
            iArr[EnumC5446a.FUZZY.ordinal()] = 2;
            iArr[EnumC5446a.VDR_LOW_PRECISION.ordinal()] = 3;
            iArr[EnumC5446a.HIGHWAY.ordinal()] = 4;
            iArr[EnumC5446a.NORMAL.ordinal()] = 5;
            iArr[EnumC5446a.HIDE_GUIDE.ordinal()] = 6;
            f27657a = iArr;
        }
    }

    static {
        new a(null);
    }

    public C5742d() {
        EnumC5446a enumC5446a = EnumC5446a.HIDE_GUIDE;
    }

    /* JADX INFO: renamed from: a */
    private final void m28004a(C5448c c5448c, EnumC5446a enumC5446a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGJGuideViewVM", "handleGuideData: " + c5448c);
        }
        if (c5448c != null) {
            this.f27636c.m28052s();
            if (!C6784b.m34169g0().m34171A() && !C6929b0.m36405D().f33557r) {
                this.f27636c.m28026b(true);
            } else if (C6929b0.m36405D().m36456y() && !C6929b0.m36405D().m36445n()) {
                this.f27636c.m28026b(true);
            } else if (!C6929b0.m36405D().m36444m()) {
                switch (c.f27657a[enumC5446a.ordinal()]) {
                    case 1:
                        m28010d(c5448c);
                        break;
                    case 2:
                        m28008b(c5448c);
                        break;
                    case 3:
                        m28012e(c5448c);
                        break;
                    case 4:
                        m28009c(c5448c);
                        break;
                    case 5:
                        m28003a(c5448c);
                        break;
                    case 6:
                        this.f27636c.m28035d(false);
                        break;
                }
            } else {
                this.f27636c.m28034d("当前行驶在");
                this.f27636c.m28025b("无数据道路上");
                this.f27636c.m28024b(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp)));
                this.f27636c.m28021a(false);
            }
            if (this.f27636c.m28049p()) {
                this.f27636c.m28018a(C7080b.m37806f(C4662R.drawable.bnav_j_icon_guide_loading));
                this.f27636c.m28028c(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_30dp));
            }
        }
        if (this.f27638e) {
            return;
        }
        m25964a(this.f27635b, this.f27636c);
    }

    /* JADX INFO: renamed from: b */
    private final void m28008b(C5448c c5448c) {
        this.f27636c.m28034d("请行驶到");
        this.f27636c.m28038e(c5448c.m26311d().m26297b());
        this.f27636c.m28037e(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp)));
    }

    /* JADX INFO: renamed from: c */
    private final void m28009c(C5448c c5448c) {
        this.f27636c.m28018a(C7080b.m37806f(C4662R.drawable.nsdk_drawable_rg_ic_turn_along));
        String strM36631j = c5448c.m26312e().m36631j();
        String strM36420b = C6929b0.m36405D().m36420b(strM36631j);
        String strM36413a = C6929b0.m36405D().m36413a(strM36631j);
        String strM36614a = c5448c.m26312e().m36614a(4);
        if (strM36614a == null || strM36614a.length() == 0) {
            this.f27636c.m28025b(strM36420b);
            this.f27636c.m28030c(strM36413a);
            return;
        }
        this.f27636c.m28025b(strM36420b);
        if (C15526s.m79938b("米", strM36413a)) {
            strM36413a = strM36413a + (char) 21518;
        }
        this.f27636c.m28030c(strM36413a);
    }

    /* JADX INFO: renamed from: d */
    private final void m28010d(C5448c c5448c) {
        this.f27636c.m28034d("请行驶到");
        this.f27636c.m28033d(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp)));
        this.f27636c.m28038e(c5448c.m26311d().m26300d());
        this.f27636c.m28037e(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp)));
    }

    /* JADX INFO: renamed from: e */
    private final void m28012e(C5448c c5448c) {
        this.f27636c.m28018a(C7080b.m37806f(C4662R.drawable.nsdk_drawable_rg_ic_turn_along));
        this.f27636c.m28034d("往");
        this.f27636c.m28033d(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp)));
        boolean zM26310c = c5448c.m26310c(EnumC5446a.HIGHWAY);
        b bVar = this.f27636c;
        if (zM26310c) {
            String strM36614a = c5448c.m26312e().m36614a(4);
            if (strM36614a == null) {
                strM36614a = c5448c.m26313f().m26328h();
            }
            bVar.m28038e(strM36614a);
        } else {
            bVar.m28038e(c5448c.m26313f().m26328h());
        }
        this.f27636c.m28037e(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp)));
        this.f27636c.m28023b(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_6dp));
        this.f27636c.m28020a("方向");
        this.f27636c.m28019a(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp)));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.d$b */
    public static final class b {

        /* JADX INFO: renamed from: b */
        private boolean f27640b;

        /* JADX INFO: renamed from: c */
        private Drawable f27641c;

        /* JADX INFO: renamed from: d */
        private int f27642d;

        /* JADX INFO: renamed from: e */
        private String f27643e;

        /* JADX INFO: renamed from: h */
        private String f27646h;

        /* JADX INFO: renamed from: j */
        private String f27648j;

        /* JADX INFO: renamed from: l */
        private String f27650l;

        /* JADX INFO: renamed from: n */
        private String f27652n;

        /* JADX INFO: renamed from: p */
        private int f27654p;

        /* JADX INFO: renamed from: q */
        private boolean f27655q;

        /* JADX INFO: renamed from: r */
        private int f27656r;

        /* JADX INFO: renamed from: a */
        private boolean f27639a = true;

        /* JADX INFO: renamed from: f */
        private boolean f27644f = true;

        /* JADX INFO: renamed from: g */
        private Integer f27645g = 0;

        /* JADX INFO: renamed from: i */
        private Integer f27647i = 0;

        /* JADX INFO: renamed from: k */
        private Integer f27649k = 0;

        /* JADX INFO: renamed from: m */
        private Integer f27651m = 0;

        /* JADX INFO: renamed from: o */
        private Integer f27653o = 0;

        /* JADX INFO: renamed from: a */
        public final void m28018a(Drawable drawable) {
            this.f27641c = drawable;
        }

        /* JADX INFO: renamed from: b */
        public final void m28026b(boolean z10) {
            this.f27640b = z10;
        }

        /* JADX INFO: renamed from: c */
        public final void m28028c(int i10) {
            this.f27642d = i10;
        }

        /* JADX INFO: renamed from: d */
        public final void m28035d(boolean z10) {
            this.f27639a = z10;
        }

        /* JADX INFO: renamed from: e */
        public final String m28036e() {
            return this.f27646h;
        }

        /* JADX INFO: renamed from: f */
        public final Integer m28039f() {
            return this.f27647i;
        }

        /* JADX INFO: renamed from: g */
        public final int m28040g() {
            return this.f27656r;
        }

        /* JADX INFO: renamed from: h */
        public final String m28041h() {
            return this.f27648j;
        }

        /* JADX INFO: renamed from: i */
        public final Integer m28042i() {
            return this.f27649k;
        }

        /* JADX INFO: renamed from: j */
        public final String m28043j() {
            return this.f27652n;
        }

        /* JADX INFO: renamed from: k */
        public final int m28044k() {
            return this.f27654p;
        }

        /* JADX INFO: renamed from: l */
        public final Integer m28045l() {
            return this.f27653o;
        }

        /* JADX INFO: renamed from: m */
        public final Drawable m28046m() {
            return this.f27641c;
        }

        /* JADX INFO: renamed from: n */
        public final int m28047n() {
            return this.f27642d;
        }

        /* JADX INFO: renamed from: o */
        public final boolean m28048o() {
            return this.f27644f;
        }

        /* JADX INFO: renamed from: p */
        public final boolean m28049p() {
            return this.f27640b;
        }

        /* JADX INFO: renamed from: q */
        public final boolean m28050q() {
            return this.f27655q;
        }

        /* JADX INFO: renamed from: r */
        public final boolean m28051r() {
            return this.f27639a;
        }

        /* JADX INFO: renamed from: s */
        public final void m28052s() {
            Resources resources = JarUtils.getResources();
            this.f27639a = true;
            this.f27640b = false;
            this.f27646h = null;
            this.f27641c = null;
            this.f27642d = resources.getDimensionPixelSize(C4662R.dimen.bnav_j_guide_turn_icon_size);
            this.f27650l = null;
            this.f27648j = null;
            this.f27643e = null;
            this.f27652n = null;
            this.f27645g = Integer.valueOf(resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_36dp));
            this.f27647i = Integer.valueOf(resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp));
            this.f27649k = Integer.valueOf(resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp));
            this.f27651m = Integer.valueOf(resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp));
            this.f27653o = Integer.valueOf(resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp));
            this.f27654p = 0;
            this.f27644f = true;
            this.f27655q = false;
            this.f27656r = 0;
        }

        public String toString() {
            return "RGJGuideViewModel(isShowGuidePanel=" + this.f27639a + ", isLoading=" + this.f27640b + ", turnIcon=" + this.f27641c + ", distContent=" + this.f27643e + ", isBold4DistContent=" + this.f27644f + ", distContentSize=" + this.f27645g + ", distUnit=" + this.f27646h + ", distUnitSize=" + this.f27647i + ", gotoContent=" + this.f27648j + ", gotoContentSize=" + this.f27649k + ", directionContent=" + this.f27650l + ", directionContentSize=" + this.f27651m + ", nextRoad=" + this.f27652n + ", nextRoadSize=" + this.f27653o + ", isShowEnlarge=" + this.f27655q + ", enlargeProgress=" + this.f27656r + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m28021a(boolean z10) {
            this.f27644f = z10;
        }

        /* JADX INFO: renamed from: b */
        public final void m28025b(String str) {
            this.f27643e = str;
        }

        /* JADX INFO: renamed from: c */
        public final String m28027c() {
            return this.f27643e;
        }

        /* JADX INFO: renamed from: d */
        public final Integer m28032d() {
            return this.f27645g;
        }

        /* JADX INFO: renamed from: e */
        public final void m28038e(String str) {
            this.f27652n = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m28016a() {
            return this.f27650l;
        }

        /* JADX INFO: renamed from: b */
        public final void m28024b(Integer num) {
            this.f27645g = num;
        }

        /* JADX INFO: renamed from: c */
        public final void m28030c(String str) {
            this.f27646h = str;
        }

        /* JADX INFO: renamed from: d */
        public final void m28034d(String str) {
            this.f27648j = str;
        }

        /* JADX INFO: renamed from: e */
        public final void m28037e(Integer num) {
            this.f27653o = num;
        }

        /* JADX INFO: renamed from: a */
        public final void m28020a(String str) {
            this.f27650l = str;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m28022b() {
            return this.f27651m;
        }

        /* JADX INFO: renamed from: c */
        public final void m28029c(Integer num) {
            this.f27647i = num;
        }

        /* JADX INFO: renamed from: d */
        public final void m28033d(Integer num) {
            this.f27649k = num;
        }

        /* JADX INFO: renamed from: a */
        public final void m28019a(Integer num) {
            this.f27651m = num;
        }

        /* JADX INFO: renamed from: b */
        public final void m28023b(int i10) {
            this.f27654p = i10;
        }

        /* JADX INFO: renamed from: c */
        public final void m28031c(boolean z10) {
            this.f27655q = z10;
        }

        /* JADX INFO: renamed from: a */
        public final void m28017a(int i10) {
            this.f27656r = i10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<b> m28015d() {
        return this.f27635b;
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: c */
    public void mo25967c() {
        super.mo25967c();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        super.mo25965a(c5978b);
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5478s c5478s = (C5478s) c5978bM25963a.m25968b(C5478s.class);
            if (c5478s != null) {
                this.f27635b.addSource(c5478s.m26627d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.vm.l
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5742d.m28006a(this.f27670a, (C5448c) obj);
                    }
                });
            }
            C5741c c5741c = (C5741c) c5978bM25963a.m25968b(C5741c.class);
            if (c5741c != null) {
                this.f27635b.addSource(c5741c.m27991b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.vm.m
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5742d.m28007a(this.f27671a, (C5741c.b) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28006a(C5742d c5742d, C5448c c5448c) {
        c5742d.getClass();
        c5742d.m28004a(c5448c, c5448c.m26307b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28007a(C5742d c5742d, C5741c.b bVar) {
        c5742d.getClass();
        c5742d.m28005a(bVar);
    }

    /* JADX INFO: renamed from: a */
    private final void m28003a(C5448c c5448c) {
        Drawable drawableM37806f;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGJGuideViewVM", "handleDefaultGuideInfo: " + c5448c.m26313f());
        }
        int iM26330j = c5448c.m26313f().m26330j();
        int iM26329i = c5448c.m26313f().m26329i();
        String strM26328h = c5448c.m26313f().m26328h();
        if (strM26328h == null || strM26328h.length() == 0) {
            strM26328h = JarUtils.getResources().getString(C4662R.string.nsdk_string_navi_no_name_road);
            strM26328h.getClass();
        }
        b bVar = this.f27636c;
        if (iM26330j != 0 && !c5448c.m26313f().m26332l()) {
            drawableM37806f = C7080b.m37806f(iM26330j);
        } else {
            drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_drawable_rg_ic_turn_along);
        }
        bVar.m28018a(drawableM37806f);
        boolean zM26331k = c5448c.m26313f().m26331k();
        String strM36412a = C6929b0.m36405D().m36412a(iM26329i);
        String strM36420b = C6929b0.m36405D().m36420b(strM36412a);
        String strM36413a = C6929b0.m36405D().m36413a(strM36412a);
        String str = "";
        if (strM36420b != null && strM36413a != null) {
            b bVar2 = this.f27636c;
            if (!zM26331k) {
                bVar2.m28025b(strM36420b);
                this.f27636c.m28030c(strM36413a);
            } else {
                bVar2.m28025b("现在");
                this.f27636c.m28030c("");
                strM36413a = null;
            }
        }
        if (C15526s.m79938b("目的地", strM26328h)) {
            if (strM36420b != null && strM36413a != null) {
                str = strM36413a;
            }
            this.f27636c.m28030c(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28005a(C5741c.b bVar) {
        C20221e0 c20221e0;
        boolean zM28002e = bVar != null ? bVar.m28002e() : false;
        this.f27638e = zM28002e;
        if (!zM28002e) {
            m25964a(this.f27635b, this.f27636c);
            return;
        }
        if (bVar != null) {
            this.f27637d.m28052s();
            this.f27637d.m28031c(true);
            this.f27637d.m28017a(bVar.m28000c());
            this.f27637d.m28018a(bVar.m28001d());
            this.f27637d.m28025b(bVar.m27993a());
            this.f27637d.m28030c(bVar.m27998b());
            String strM28036e = this.f27637d.m28036e();
            if ((strM28036e != null ? strM28036e.length() : 0) > 8) {
                this.f27637d.m28029c(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_16dp)));
            }
            m25964a(this.f27635b, this.f27637d);
            c20221e0 = C20221e0.f100007a;
        } else {
            c20221e0 = null;
        }
        if (c20221e0 == null) {
            m25964a(this.f27635b, this.f27636c);
        }
    }
}
