package com.baidu.navisdk.pronavi.icar.viewmodel;

import android.view.View;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5475p;
import com.baidu.navisdk.pronavi.data.model.C5484y;
import com.baidu.navisdk.pronavi.data.model.multiroute.C5471a;
import com.baidu.navisdk.pronavi.icar.p140ui.buttoncollect.btnlogic.C5633b;
import com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.view.C5647a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6066b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6068d;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6071g;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6076j;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.viewmodel.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5676a extends C5429d {

    /* JADX INFO: renamed from: g */
    public static final a f27394g = new a(null);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27395b = C20228j.m95603a(c.f27402a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27396c = C20228j.m95603a(new e());

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27397d = C20228j.m95603a(f.f27405a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f27398e = C20228j.m95603a(d.f27403a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27399f = C20228j.m95603a(new g());

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.viewmodel.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final int f27400a;

        /* JADX INFO: renamed from: b */
        private final AbstractC6065a f27401b;

        public b(int i10, AbstractC6065a abstractC6065a) {
            abstractC6065a.getClass();
            this.f27400a = i10;
            this.f27401b = abstractC6065a;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC6065a m27692a() {
            return this.f27401b;
        }

        /* JADX INFO: renamed from: b */
        public final int m27693b() {
            return this.f27400a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f27400a == bVar.f27400a && C15526s.m79938b(this.f27401b, bVar.f27401b);
        }

        public int hashCode() {
            return (Integer.hashCode(this.f27400a) * 31) + this.f27401b.hashCode();
        }

        public String toString() {
            return "ItemOriginData(id=" + this.f27400a + ", btnLogic=" + this.f27401b + ')';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.viewmodel.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<ArrayList<C5647a>>> {

        /* JADX INFO: renamed from: a */
        public static final c f27402a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<ArrayList<C5647a>> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.viewmodel.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<C5647a>> {

        /* JADX INFO: renamed from: a */
        public static final d f27403a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C5647a> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.viewmodel.a$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4749c<ArrayList<C5647a>>> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<ArrayList<C5647a>> invoke() {
            return C5676a.this.m27683j();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.viewmodel.a$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<ArrayList<b>> {

        /* JADX INFO: renamed from: a */
        public static final f f27405a = new f();

        public f() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final ArrayList<b> invoke() {
            return new ArrayList<>(5);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.viewmodel.a$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C4750d<C5647a>> {
        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C5647a> invoke() {
            return C5676a.this.m27684k();
        }
    }

    /* JADX INFO: renamed from: c */
    private final int m27674c(int i10) {
        if (i10 != 2) {
            return i10 != 3 ? C4662R.drawable.nsdk_drawable_rg_cp_voice_open_off : C4662R.drawable.nsdk_drawable_rg_cp_voice_warning_off;
        }
        return C4662R.drawable.nsdk_drawable_rg_cp_voice_quiet_red;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m27676d(int i10) {
        if (i10 != 2) {
            return false;
        }
        if (!EnumC4802b.FUNC_REFRESH.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGICarLandBottomFixedBtnVM", "isInterceptClickEvent refresh: not isEnable");
            }
            return true;
        }
        if (BNRoutePlaner.getInstance().m20332B()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGICarLandBottomFixedBtnVM", "isInterceptClickEvent refresh: isCurDriveRouteOnline");
            }
            return true;
        }
        if (C6784b.m34169g0().m34183M()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGICarLandBottomFixedBtnVM", "isInterceptClickEvent refresh: isTrajectoryRestoreGuide");
            }
            return true;
        }
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null && c5978bM25963a.m26184I()) {
            return true;
        }
        if (C5256l.m25012f().m25016c() && JNIGuidanceControl.getInstance().getViaCnt() == 0) {
            return false;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGICarLandBottomFixedBtnVM", "isInterceptClickEvent refresh: viaCnt > 0");
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private final void m27677e(int i10) {
        Object next;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGICarLandBottomFixedBtnVM", "updateNaviPlayItem: " + i10);
        }
        ArrayList<C5647a> value = m27683j().getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((C5647a) next).m27534c() != 4);
            C5647a c5647a = (C5647a) next;
            if (c5647a != null) {
                c5647a.m27532a(m27674c(i10));
                m27684k().setValue(c5647a);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private final int m27680g() {
        C5484y c5484y;
        C4750d<Integer> c4750dM26681c;
        C5978b c5978bM25963a = m25963a();
        Integer value = (c5978bM25963a == null || (c5484y = (C5484y) c5978bM25963a.m25968b(C5484y.class)) == null || (c4750dM26681c = c5484y.m26681c()) == null) ? null : c4750dM26681c.getValue();
        return value == null ? BNCommSettingManager.getInstance().getVoiceMode() : value.intValue();
    }

    /* JADX INFO: renamed from: h */
    private final int m27681h() {
        if (C6066b.f28464b.m29551a()) {
            return C4662R.drawable.nsdk_drawable_common_ic_fullview_exit;
        }
        if (f27394g.m27691a()) {
            return -100;
        }
        return C4662R.drawable.nsdk_drawable_common_ic_fullview_mode;
    }

    /* JADX INFO: renamed from: i */
    private final ArrayList<b> m27682i() {
        return (ArrayList) this.f27397d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final C4749c<ArrayList<C5647a>> m27683j() {
        return (C4749c) this.f27395b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final C4750d<C5647a> m27684k() {
        return (C4750d) this.f27398e.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final void m27685l() {
        m27682i().add(new b(0, new C5633b()));
        m27682i().add(new b(1, new C6066b()));
        m27682i().add(new b(2, new C6071g()));
        C6378a c6378a = C6378a.f29433a;
        if (!c6378a.m31107h()) {
            m27682i().add(new b(3, new C6076j(true)));
        }
        if (!c6378a.m31108i()) {
            m27682i().add(new b(4, new C6068d()));
        }
        ArrayList<C5647a> arrayList = new ArrayList<>(5);
        for (b bVar : m27682i()) {
            arrayList.add(new C5647a(bVar.m27693b(), m27667a(bVar.m27693b()), m27671b(bVar.m27693b())));
        }
        m27683j().setValue(arrayList);
    }

    /* JADX INFO: renamed from: m */
    private final void m27686m() {
        Object next;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGICarLandBottomFixedBtnVM", "updateFullItem");
        }
        ArrayList<C5647a> value = m27683j().getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((C5647a) next).m27534c() != 1);
            C5647a c5647a = (C5647a) next;
            if (c5647a != null) {
                c5647a.m27532a(m27681h());
                m27684k().setValue(c5647a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27687a(int i10, View view) {
        Object next;
        AbstractC6065a abstractC6065aM27692a;
        view.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGICarLandBottomFixedBtnVM", "onClickItem: " + i10 + ' ');
        }
        if (m27676d(i10)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGICarLandBottomFixedBtnVM", "isInterceptClickEvent: " + i10);
                return;
            }
            return;
        }
        Iterator<T> it = m27682i().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((b) next).m27693b() != i10);
        b bVar = (b) next;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || bVar == null || (abstractC6065aM27692a = bVar.m27692a()) == null) {
            return;
        }
        abstractC6065aM27692a.mo27487a(c5978bM25963a, view, null);
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C4750d<Integer> c4750dM26533f;
        C4750d<Boolean> c4750dM26575b;
        C4750d<Integer> c4750dM26681c;
        super.mo25966b();
        m27685l();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5484y c5484y = (C5484y) c5978bM25963a.m25968b(C5484y.class);
            if (c5484y != null && (c4750dM26681c = c5484y.m26681c()) != null) {
                m27683j().addSource(c4750dM26681c, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.viewmodel.b
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5676a.m27670a(this.f27407a, (Integer) obj);
                    }
                });
            }
            C5475p c5475p = (C5475p) c5978bM25963a.m25968b(C5475p.class);
            if (c5475p != null && (c4750dM26575b = c5475p.m26575b()) != null) {
                m27683j().addSource(c4750dM26575b, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.viewmodel.c
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5676a.m27669a(this.f27408a, (Boolean) obj);
                    }
                });
            }
            C5471a c5471a = (C5471a) c5978bM25963a.m25968b(C5471a.class);
            if (c5471a == null || (c4750dM26533f = c5471a.m26533f()) == null) {
                return;
            }
            m27683j().addSource(c4750dM26533f, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.viewmodel.d
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5676a.m27673b(this.f27409a, (Integer) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1063x<C5647a> m27690f() {
        return (AbstractC1063x) this.f27399f.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.viewmodel.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m27691a() {
            C5471a c5471a;
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v == null || (c5471a = (C5471a) c5978bM34245v.m25968b(C5471a.class)) == null) {
                return false;
            }
            return c5471a.m26534g();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1063x<ArrayList<C5647a>> m27689e() {
        return (AbstractC1063x) this.f27396c.getValue();
    }

    /* JADX INFO: renamed from: b */
    private final int m27671b(int i10) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27673b(C5676a c5676a, Integer num) {
        c5676a.getClass();
        c5676a.m27686m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27670a(C5676a c5676a, Integer num) {
        c5676a.getClass();
        num.getClass();
        c5676a.m27677e(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27669a(C5676a c5676a, Boolean bool) {
        c5676a.getClass();
        c5676a.m27686m();
    }

    /* JADX INFO: renamed from: a */
    private final int m27667a(int i10) {
        if (i10 == 1) {
            return m27681h();
        }
        if (i10 == 2) {
            return C4662R.drawable.nsdk_drawable_common_ic_avoid_traffic_refresh;
        }
        if (i10 == 3) {
            return C4662R.drawable.bnav_ic_ugc_report_new;
        }
        if (i10 != 4) {
            return C4662R.drawable.bnav_rg_ic_setting;
        }
        return m27674c(m27680g());
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<C5647a> m27688d() {
        return m27683j().getValue();
    }
}
