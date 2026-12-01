package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.C1060v0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.C5441c;
import com.baidu.navisdk.pronavi.data.model.C5470m;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7296w;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p483n.InterfaceC16370a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.l */
/* JADX INFO: loaded from: classes2.dex */
public class C5540l extends C5429d {

    /* JADX INFO: renamed from: b */
    private final b f26978b = new b();

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26979c = C20228j.m95604b(EnumC20229k.NONE, new c());

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26980d = C20228j.m95603a(new d());

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.l$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C1014a0<b>> {
        public c() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final b m26992a(C5540l c5540l, C5441c c5441c) {
            c5540l.getClass();
            return c5540l.m26965b(c5441c);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<b> invoke() {
            C5978b c5978bM26964a = C5540l.m26964a(C5540l.this);
            if (c5978bM26964a == null) {
                return null;
            }
            final C5540l c5540l = C5540l.this;
            C5470m c5470m = (C5470m) c5978bM26964a.m25968b(C5470m.class);
            if (c5470m != null) {
                return (C1014a0) C1060v0.m5367a(c5470m.m26517c(), new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.d1
                    @Override // p483n.InterfaceC16370a
                    public final Object apply(Object obj) {
                        return C5540l.c.m26992a(c5540l, (C5441c) obj);
                    }
                });
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.l$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<AbstractC1063x<Boolean>> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final AbstractC1063x<Boolean> invoke() {
            C5470m c5470m;
            AbstractC1063x<Boolean> abstractC1063xM26518d;
            C5978b c5978bM26964a = C5540l.m26964a(C5540l.this);
            return (c5978bM26964a == null || (c5470m = (C5470m) c5978bM26964a.m25968b(C5470m.class)) == null || (abstractC1063xM26518d = c5470m.m26518d()) == null) ? new C4750d() : abstractC1063xM26518d;
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final b m26965b(C5441c c5441c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIntervalSpeedViewVM", "handleIntervalSpeedData: " + c5441c);
        }
        if (c5441c == null || !c5441c.m26256e()) {
            this.f26978b.m26970a();
        } else {
            m26967a(c5441c);
        }
        return this.f26978b;
    }

    /* JADX INFO: renamed from: f */
    private final C1014a0<b> m26966f() {
        return (C1014a0) this.f26979c.getValue();
    }

    /* JADX INFO: renamed from: a */
    public void m26967a(C5441c c5441c) {
        c5441c.getClass();
        b bVar = this.f26978b;
        bVar.m26981d(c5441c.m26251c());
        bVar.m26971a(c5441c.m26249b());
        String strM38319a = C7296w.m38319a(c5441c.m26253d());
        strM38319a.getClass();
        bVar.m26976b(strM38319a);
        bVar.m26979c(c5441c.m26253d() > 999 ? "剩余公里" : "剩余米");
        bVar.m26983e(C4662R.color.nsdk_interval_avge_speed_color);
        bVar.m26985f(C4662R.color.nsdk_interval_avge_speed_second_color);
        bVar.m26973a(c5441c.m26249b() > c5441c.m26251c());
        if (bVar.m26991l()) {
            bVar.m26975b(C4662R.color.nsdk_interval_avge_over_speed_color);
            bVar.m26978c(C4662R.color.nsdk_interval_avge_over_speed_color);
        } else {
            bVar.m26975b(C4662R.color.nsdk_interval_avge_speed_color);
            bVar.m26978c(C4662R.color.nsdk_interval_avge_speed_second_color);
        }
        bVar.m26972a("平均车速");
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<b> m26968d() {
        return m26966f();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1063x<Boolean> m26969e() {
        return (AbstractC1063x) this.f26980d.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.l$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f26981a;

        /* JADX INFO: renamed from: b */
        private String f26982b = "限速";

        /* JADX INFO: renamed from: c */
        private String f26983c = "";

        /* JADX INFO: renamed from: d */
        private int f26984d;

        /* JADX INFO: renamed from: e */
        private String f26985e;

        /* JADX INFO: renamed from: f */
        private int f26986f;

        /* JADX INFO: renamed from: g */
        private int f26987g;

        /* JADX INFO: renamed from: h */
        private boolean f26988h;

        /* JADX INFO: renamed from: i */
        private int f26989i;

        /* JADX INFO: renamed from: j */
        private int f26990j;

        /* JADX INFO: renamed from: k */
        private String f26991k;

        public b() {
            int i10 = C4662R.color.nsdk_cl_text_b_mm;
            this.f26984d = i10;
            this.f26985e = "剩余公里";
            this.f26986f = i10;
            int i11 = C4662R.color.nsdk_cl_link_a;
            this.f26989i = i11;
            this.f26990j = i11;
            this.f26991k = "平均时速";
        }

        /* JADX INFO: renamed from: a */
        public final void m26970a() {
            this.f26981a = 0;
            this.f26983c = "";
            this.f26987g = 0;
        }

        /* JADX INFO: renamed from: b */
        public final void m26976b(String str) {
            str.getClass();
            this.f26983c = str;
        }

        /* JADX INFO: renamed from: c */
        public final void m26979c(String str) {
            str.getClass();
            this.f26985e = str;
        }

        /* JADX INFO: renamed from: d */
        public final void m26981d(int i10) {
            this.f26981a = i10;
        }

        /* JADX INFO: renamed from: e */
        public final void m26983e(int i10) {
            this.f26984d = i10;
        }

        /* JADX INFO: renamed from: f */
        public final int m26984f() {
            return this.f26981a;
        }

        /* JADX INFO: renamed from: g */
        public final String m26986g() {
            return this.f26982b;
        }

        /* JADX INFO: renamed from: h */
        public final String m26987h() {
            return this.f26983c;
        }

        /* JADX INFO: renamed from: i */
        public final int m26988i() {
            return this.f26984d;
        }

        /* JADX INFO: renamed from: j */
        public final String m26989j() {
            return this.f26985e;
        }

        /* JADX INFO: renamed from: k */
        public final int m26990k() {
            return this.f26986f;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m26991l() {
            return this.f26988h;
        }

        public String toString() {
            return "RGIntervalSpeedViewModel(limitSpeed=" + this.f26981a + ", limitSpeedUnit='" + this.f26982b + "', remainDist=" + this.f26983c + ", remainDistUnit='" + this.f26985e + "', averageSpeed=" + this.f26987g + ", averageSpeedUnit='" + this.f26991k + "')";
        }

        /* JADX INFO: renamed from: d */
        public final String m26980d() {
            return this.f26991k;
        }

        /* JADX INFO: renamed from: e */
        public final int m26982e() {
            return this.f26990j;
        }

        /* JADX INFO: renamed from: f */
        public final void m26985f(int i10) {
            this.f26986f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final int m26974b() {
            return this.f26987g;
        }

        /* JADX INFO: renamed from: c */
        public final int m26977c() {
            return this.f26989i;
        }

        /* JADX INFO: renamed from: b */
        public final void m26975b(int i10) {
            this.f26989i = i10;
        }

        /* JADX INFO: renamed from: c */
        public final void m26978c(int i10) {
            this.f26990j = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m26973a(boolean z10) {
            this.f26988h = z10;
        }

        /* JADX INFO: renamed from: a */
        public final void m26972a(String str) {
            str.getClass();
            this.f26991k = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m26971a(int i10) {
            this.f26987g = i10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.l$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C5978b m26964a(C5540l c5540l) {
        return c5540l.m25963a();
    }
}
