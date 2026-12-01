package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4748b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.C5455k;
import com.baidu.navisdk.pronavi.data.model.C5480u;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p483n.InterfaceC16370a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.y */
/* JADX INFO: loaded from: classes2.dex */
public class C5618y extends C5429d {

    /* JADX INFO: renamed from: b */
    private final C1065y<b> f27234b = new C1065y<>();

    /* JADX INFO: renamed from: c */
    private final b f27235c = new b(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27236d = C20228j.m95603a(c.f27244a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.y$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4748b> {

        /* JADX INFO: renamed from: a */
        public static final c f27244a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4748b invoke() {
            return new C4748b("RGSpeedViewVM");
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: f */
    private final void m27379f() {
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5480u c5480u = (C5480u) c5978bM25963a.m25968b(C5480u.class);
            if (c5480u != null) {
                this.f27234b.addSource(c5480u.m26657e(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.a2
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5618y.m27376a(this.f26834a, (C5455k) obj);
                    }
                });
            }
            C5588d c5588d = (C5588d) c5978bM25963a.mo25969c(C5588d.class);
            if (c5588d != null) {
                m27384e().m21385a("3DGuidePanel", c5588d.m27261e(), new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.b2
                    @Override // p483n.InterfaceC16370a
                    public final Object apply(Object obj) {
                        return C5618y.m27375a((Integer) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo27380a(C5455k c5455k) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSpeedViewVM", "handleSpeed: " + c5455k);
        }
        if (c5455k != null) {
            this.f27235c.m27387a(c5455k.m26376f() ? String.valueOf(c5455k.m26371c()) : HttpClient.ENDFLAG);
            this.f27235c.m27390b(c5455k.m26371c());
            this.f27235c.m27386a(c5455k.m26368b());
            boolean z10 = false;
            this.f27235c.m27388a(c5455k.m26368b() > 0 && (!c5455k.m26377g() ? !c5455k.m26376f() || c5455k.m26371c() <= c5455k.m26368b() : c5455k.m26375e() <= c5455k.m26368b()));
            b bVar = this.f27235c;
            if (bVar.m27397g() && (!c5455k.m26377g() ? !(!c5455k.m26376f() || c5455k.m26371c() <= c5455k.m26373d()) : c5455k.m26375e() > c5455k.m26373d())) {
                z10 = true;
            }
            bVar.m27391b(z10);
            this.f27235c.m27393c(C6378a.f29433a.m31110k() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_speed_text_size) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_speed_text_size));
            m25964a(this.f27234b, this.f27235c);
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        m27379f();
    }

    /* JADX INFO: renamed from: e */
    public final C4748b m27384e() {
        return (C4748b) this.f27236d.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.y$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final String f27237a;

        /* JADX INFO: renamed from: b */
        private String f27238b;

        /* JADX INFO: renamed from: c */
        private boolean f27239c;

        /* JADX INFO: renamed from: d */
        private boolean f27240d;

        /* JADX INFO: renamed from: e */
        private int f27241e;

        /* JADX INFO: renamed from: f */
        private int f27242f;

        /* JADX INFO: renamed from: g */
        private int f27243g;

        public b(String str) {
            str.getClass();
            this.f27237a = str;
            this.f27238b = "0";
            this.f27241e = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_speed_text_size);
            this.f27243g = -1;
            m27385a();
        }

        /* JADX INFO: renamed from: a */
        public final void m27385a() {
            this.f27238b = "0";
            this.f27239c = false;
            this.f27242f = 0;
            this.f27243g = -1;
        }

        /* JADX INFO: renamed from: b */
        public final void m27391b(boolean z10) {
            this.f27240d = z10;
        }

        /* JADX INFO: renamed from: c */
        public final void m27393c(int i10) {
            this.f27241e = i10;
        }

        /* JADX INFO: renamed from: d */
        public final String m27394d() {
            return this.f27238b;
        }

        /* JADX INFO: renamed from: e */
        public final int m27395e() {
            return this.f27241e;
        }

        /* JADX INFO: renamed from: f */
        public final String m27396f() {
            return this.f27237a;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m27397g() {
            return this.f27239c;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m27398h() {
            return this.f27240d;
        }

        public String toString() {
            return "RGSpeedViewShowModel{speedUnit:" + this.f27237a + ",speedContent:" + this.f27238b + ",isOverSpeed:" + this.f27239c + ",isSuperOverSpeed:" + this.f27240d + '}';
        }

        /* JADX INFO: renamed from: b */
        public final void m27390b(int i10) {
            this.f27242f = i10;
        }

        /* JADX INFO: renamed from: c */
        public final int m27392c() {
            return this.f27242f;
        }

        /* JADX INFO: renamed from: b */
        public final int m27389b() {
            return this.f27243g;
        }

        /* JADX INFO: renamed from: a */
        public final void m27388a(boolean z10) {
            this.f27239c = z10;
        }

        /* JADX INFO: renamed from: a */
        public final void m27386a(int i10) {
            this.f27243g = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m27387a(String str) {
            str.getClass();
            this.f27238b = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ b(String str, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? "km/h" : str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.y$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: d */
    public final C1065y<b> m27382d() {
        return this.f27234b;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<b> m27381d() {
        return this.f27234b;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1063x<Boolean> m27383e() {
        return m27384e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Boolean m27375a(Integer num) {
        return Boolean.valueOf(num == null || num.intValue() != 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27376a(C5618y c5618y, C5455k c5455k) {
        c5618y.getClass();
        c5618y.mo27380a(c5455k);
    }
}
