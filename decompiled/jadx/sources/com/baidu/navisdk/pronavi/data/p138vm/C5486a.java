package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.framework.lifecycle.C4748b;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.module.ace.EnumC4949c;
import com.baidu.navisdk.p159ui.routeguide.ace.C6723a;
import com.baidu.navisdk.p159ui.routeguide.ace.C6726d;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p483n.InterfaceC16370a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5486a extends C5429d {

    /* JADX INFO: renamed from: b */
    private final a f26818b = new a(false, null, null, null, false, 31, null);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26819c = C20228j.m95603a(d.f26828a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26820d = C20228j.m95603a(c.f26827a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.a$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26826a;

        static {
            int[] iArr = new int[EnumC4949c.values().length];
            iArr[EnumC4949c.LIGHT_SHOW_REMAIN.ordinal()] = 1;
            iArr[EnumC4949c.LIGHT_PASS.ordinal()] = 2;
            iArr[EnumC4949c.LIGHT_SHOW_PASS_COUNT.ordinal()] = 3;
            iArr[EnumC4949c.LIGHT_SHOW_PASS_COUNT_LABEL.ordinal()] = 4;
            f26826a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4748b> {

        /* JADX INFO: renamed from: a */
        public static final c f26827a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4748b invoke() {
            return new C4748b("RGACETrafficLight3D");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4749c<a>> {

        /* JADX INFO: renamed from: a */
        public static final d f26828a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<a> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m26688a(C6723a c6723a) {
        this.f26818b.m26700a(c6723a != null ? c6723a.m33832b() : null);
        EnumC4949c enumC4949cM33832b = c6723a != null ? c6723a.m33832b() : null;
        int i10 = enumC4949cM33832b == null ? -1 : b.f26826a[enumC4949cM33832b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.f26818b.m26705b(m26694g());
            this.f26818b.m26704b("剩余绿灯");
            if (c6723a.m33831a() == 0) {
                this.f26818b.m26700a(EnumC4949c.LIGHT_SHOW_PASS_COUNT);
                this.f26818b.m26704b("通过绿灯");
            }
            this.f26818b.m26702a(c6723a.m33832b() == EnumC4949c.LIGHT_PASS);
        } else if (i10 == 3 || i10 == 4) {
            this.f26818b.m26705b(m26694g());
            this.f26818b.m26704b("通过绿灯");
            this.f26818b.m26702a(c6723a.m33832b() == EnumC4949c.LIGHT_SHOW_PASS_COUNT_LABEL);
        } else {
            this.f26818b.m26705b(false);
        }
        if (c6723a != null) {
            int iM33831a = c6723a.m33831a();
            if (1 > iM33831a || iM33831a >= 1000) {
                int iM33831a2 = c6723a.m33831a();
                a aVar = this.f26818b;
                if (iM33831a2 > 999) {
                    aVar.m26701a("999");
                } else {
                    aVar.m26701a("");
                }
            } else {
                this.f26818b.m26701a(String.valueOf(c6723a.m33831a()));
            }
        }
        m26697e().setValue(this.f26818b);
    }

    /* JADX INFO: renamed from: g */
    private final boolean m26694g() {
        C5458a c5458a;
        C1014a0<C6726d> c1014a0M26399f;
        C5978b c5978bM25963a = m25963a();
        C6726d value = (c5978bM25963a == null || (c5458a = (C5458a) c5978bM25963a.m25968b(C5458a.class)) == null || (c1014a0M26399f = c5458a.m26399f()) == null) ? null : c1014a0M26399f.getValue();
        if (value != null) {
            return (!value.m33841c() || value.m33837a() || BNRouteGuider.getInstance().getIsCrossRoadGreenWave()) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final C4749c<a> m26697e() {
        return (C4749c) this.f26819c.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final C4748b m26698f() {
        return (C4748b) this.f26820d.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f26821a;

        /* JADX INFO: renamed from: b */
        private String f26822b;

        /* JADX INFO: renamed from: c */
        private EnumC4949c f26823c;

        /* JADX INFO: renamed from: d */
        private String f26824d;

        /* JADX INFO: renamed from: e */
        private boolean f26825e;

        public /* synthetic */ a(boolean z10, String str, EnumC4949c enumC4949c, String str2, boolean z11, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : enumC4949c, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? false : z11);
        }

        /* JADX INFO: renamed from: a */
        public final void m26701a(String str) {
            str.getClass();
            this.f26824d = str;
        }

        /* JADX INFO: renamed from: b */
        public final void m26705b(boolean z10) {
            this.f26821a = z10;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC4949c m26706c() {
            return this.f26823c;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m26707d() {
            return this.f26821a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26821a == aVar.f26821a && C15526s.m79938b(this.f26822b, aVar.f26822b) && this.f26823c == aVar.f26823c && C15526s.m79938b(this.f26824d, aVar.f26824d) && this.f26825e == aVar.f26825e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v11 */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean z10 = this.f26821a;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            int i10 = r10 * 31;
            String str = this.f26822b;
            int iHashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
            EnumC4949c enumC4949c = this.f26823c;
            int iHashCode2 = (((iHashCode + (enumC4949c != null ? enumC4949c.hashCode() : 0)) * 31) + this.f26824d.hashCode()) * 31;
            boolean z11 = this.f26825e;
            return iHashCode2 + (z11 ? 1 : z11);
        }

        public String toString() {
            return "Model(isShow=" + this.f26821a + ", prefix=" + this.f26822b + ", status=" + this.f26823c + ", lightNum=" + this.f26824d + ", isNeedAnim=" + this.f26825e + ')';
        }

        /* JADX INFO: renamed from: b */
        public final String m26703b() {
            return this.f26822b;
        }

        /* JADX INFO: renamed from: b */
        public final void m26704b(String str) {
            this.f26822b = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m26699a() {
            return this.f26824d;
        }

        /* JADX INFO: renamed from: a */
        public final void m26700a(EnumC4949c enumC4949c) {
            this.f26823c = enumC4949c;
        }

        /* JADX INFO: renamed from: a */
        public final void m26702a(boolean z10) {
            this.f26825e = z10;
        }

        public a(boolean z10, String str, EnumC4949c enumC4949c, String str2, boolean z11) {
            str2.getClass();
            this.f26821a = z10;
            this.f26822b = str;
            this.f26823c = enumC4949c;
            this.f26824d = str2;
            this.f26825e = z11;
        }

        public a() {
            this(false, null, null, null, false, 31, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final a m26696d() {
        return this.f26818b;
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        C1014a0<C6723a> c1014a0M26395b;
        C1014a0<C6726d> c1014a0M26399f;
        super.mo25965a(c5978b);
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5458a c5458a = (C5458a) c5978bM25963a.m25968b(C5458a.class);
            if (c5458a != null && (c1014a0M26399f = c5458a.m26399f()) != null) {
                m26697e().addSource(c1014a0M26399f, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.b0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5486a.m26687a(this.f26844a, (C6726d) obj);
                    }
                });
            }
            C5458a c5458a2 = (C5458a) c5978bM25963a.m25968b(C5458a.class);
            if (c5458a2 != null && (c1014a0M26395b = c5458a2.m26395b()) != null) {
                m26697e().addSource(c1014a0M26395b, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.c0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5486a.m26686a(this.f26861a, (C6723a) obj);
                    }
                });
            }
            m26698f().m21385a("aceData", m26697e(), new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.d0
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return C5486a.m26684a((C5486a.a) obj);
                }
            });
            C5588d c5588d = (C5588d) c5978bM25963a.mo25969c(C5588d.class);
            if (c5588d != null) {
                m26698f().m21385a("3DGuidePanel", c5588d.m27261e(), new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.e0
                    @Override // p483n.InterfaceC16370a
                    public final Object apply(Object obj) {
                        return C5486a.m26685a((Integer) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26687a(C5486a c5486a, C6726d c6726d) {
        c5486a.getClass();
        c5486a.m26689a(c6726d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26686a(C5486a c5486a, C6723a c6723a) {
        c5486a.getClass();
        c5486a.m26688a(c6723a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Boolean m26684a(a aVar) {
        return Boolean.valueOf(aVar.m26707d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Boolean m26685a(Integer num) {
        return Boolean.valueOf(num != null && num.intValue() == 2);
    }

    /* JADX INFO: renamed from: a */
    private final void m26689a(C6726d c6726d) {
        if (c6726d != null) {
            boolean isCrossRoadGreenWave = BNRouteGuider.getInstance().getIsCrossRoadGreenWave();
            if (!c6726d.m33841c() || c6726d.m33837a() || isCrossRoadGreenWave) {
                this.f26818b.m26705b(false);
            }
            m26697e().setValue(this.f26818b);
        }
    }
}
