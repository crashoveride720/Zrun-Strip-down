package com.baidu.navisdk.pronavi.data.p138vm;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4748b;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.C5445g;
import com.baidu.navisdk.pronavi.data.C5452h;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.data.model.C5461d;
import com.baidu.navisdk.pronavi.data.model.C5467j;
import com.baidu.navisdk.pronavi.data.p138vm.roadname.C5580a;
import com.baidu.navisdk.pronavi.data.p138vm.roadname.C5581b;
import com.baidu.navisdk.pronavi.logic.roadname.C5791a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7262f;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p483n.InterfaceC16370a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5498d extends C5429d {

    /* JADX INFO: renamed from: f */
    private boolean f26868f;

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26864b = C20228j.m95603a(b.f26870a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26865c = C20228j.m95603a(new c());

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26866d = C20228j.m95603a(new d());

    /* JADX INFO: renamed from: e */
    private final C4748b f26867e = new C4748b("isShowRoadName");

    /* JADX INFO: renamed from: g */
    private boolean f26869g = true;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.d$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C5791a> {

        /* JADX INFO: renamed from: a */
        public static final b f26870a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5791a invoke() {
            return new C5791a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.d$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C5461d> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5461d invoke() {
            C5978b c5978bM26752a = C5498d.m26752a(C5498d.this);
            c5978bM26752a.getClass();
            C5403b c5403bM25968b = c5978bM26752a.m25968b((Class<C5403b>) C5461d.class);
            c5403bM25968b.getClass();
            return (C5461d) c5403bM25968b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.d$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return C5498d.this.m26774i().m26432f();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final SpannableStringBuilder m26751a(int i10) {
        String string;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i10 <= (C5044f.m23195c().f24119c.f24277Y > 0 ? C5044f.m23195c().f24119c.f24277Y : 100)) {
            SpannableString spannableString = new SpannableString("即将出隧道");
            spannableString.setSpan(new AbsoluteSizeSpan(C7080b.m37804d(C4662R.dimen.navi_dimens_17dp)), 0, spannableString.length(), 17);
            spannableString.setSpan(new ForegroundColorSpan(C7080b.m37796b(C4662R.color.nsdk_color_road_name_tunnel)), 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            return spannableStringBuilder;
        }
        SpannableString spannableString2 = new SpannableString("距隧道出口");
        spannableString2.setSpan(new AbsoluteSizeSpan(C7080b.m37804d(C4662R.dimen.navi_dimens_17dp)), 0, spannableString2.length(), 17);
        spannableString2.setSpan(new ForegroundColorSpan(C7080b.m37796b(C4662R.color.bnav_cur_roadname_text_color)), 0, spannableString2.length(), 17);
        spannableStringBuilder.append((CharSequence) spannableString2);
        if (i10 >= 1000) {
            int i11 = i10 / 1000;
            int iRound = Math.round((i10 % 1000) / 100.0f) * 100;
            if (iRound == 1000) {
                i11++;
                iRound = 0;
            }
            if (iRound > 0) {
                string = i11 + '.' + (iRound / 100) + "公里";
            } else {
                string = i11 + "公里";
            }
        } else if (i10 % 50 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append((char) 31859);
            string = sb2.toString();
        } else {
            int i12 = ((i10 / 50) + 1) * 50;
            if (i12 == 1000) {
                string = "1公里";
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i12);
                sb3.append((char) 31859);
                string = sb3.toString();
            }
        }
        SpannableString spannableString3 = new SpannableString(string);
        spannableString3.setSpan(new AbsoluteSizeSpan(C7080b.m37804d(C4662R.dimen.navi_dimens_17dp)), 0, spannableString3.length(), 17);
        spannableString3.setSpan(new ForegroundColorSpan(C7080b.m37796b(C4662R.color.nsdk_color_road_name_tunnel)), 0, spannableString3.length(), 17);
        spannableStringBuilder.append((CharSequence) spannableString3);
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m26767c(C5498d c5498d) {
        c5498d.getClass();
        return !c5498d.f26868f;
    }

    /* JADX INFO: renamed from: h */
    private final C5791a m26772h() {
        return (C5791a) this.f26864b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final C5461d m26774i() {
        return (C5461d) this.f26865c.getValue();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C4750d<Boolean> c4750dM26433g;
        C4750d<C5581b> c4750dM26431e;
        C4750d<String> c4750dM26429c;
        C4750d<C5580a> c4750dM26430d;
        C1014a0<ArrayList<CharSequence>> c1014a0M26400g;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5458a c5458a = (C5458a) c5978bM25963a.m25968b(C5458a.class);
            if (c5458a != null && (c1014a0M26400g = c5458a.m26400g()) != null) {
                this.f26867e.addSource(c1014a0M26400g, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.k0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5498d.m26760a(this.f26975a, (ArrayList) obj);
                    }
                });
            }
            C5461d c5461d = (C5461d) c5978bM25963a.m25968b(C5461d.class);
            if (c5461d != null && (c4750dM26430d = c5461d.m26430d()) != null) {
                this.f26867e.addSource(c4750dM26430d, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.l0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5498d.m26756a(this.f26994a, (C5580a) obj);
                    }
                });
            }
            C5461d c5461d2 = (C5461d) c5978bM25963a.m25968b(C5461d.class);
            if (c5461d2 != null && (c4750dM26429c = c5461d2.m26429c()) != null) {
                this.f26867e.addSource(c4750dM26429c, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.m0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5498d.m26759a(this.f27007a, (String) obj);
                    }
                });
            }
            C5461d c5461d3 = (C5461d) c5978bM25963a.m25968b(C5461d.class);
            if (c5461d3 != null && (c4750dM26431e = c5461d3.m26431e()) != null) {
                this.f26867e.addSource(c4750dM26431e, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.n0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5498d.m26757a(this.f27075a, (C5581b) obj);
                    }
                });
            }
            final C5467j c5467j = (C5467j) c5978bM25963a.m25968b(C5467j.class);
            if (c5467j != null) {
                this.f26867e.addSource(c5467j.m26501b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.o0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5498d.m26755a(this.f27087a, c5467j, (C5467j.a) obj);
                    }
                });
            }
            C5461d c5461d4 = (C5461d) c5978bM25963a.m25968b(C5461d.class);
            if (c5461d4 != null && (c4750dM26433g = c5461d4.m26433g()) != null) {
                this.f26867e.addSource(c4750dM26433g, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.p0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5498d.m26758a(this.f27090a, (Boolean) obj);
                    }
                });
            }
            this.f26867e.m21386a("curShowData", m26772h().m28275b(), false, new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.q0
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return C5498d.m26753a(this.f27101a, (C5791a.b) obj);
                }
            });
            this.f26867e.m21387a("showNotifyPanel", new C4748b.e() { // from class: com.baidu.navisdk.pronavi.data.vm.r0
                @Override // com.baidu.navisdk.framework.lifecycle.C4748b.e
                /* JADX INFO: renamed from: a */
                public final boolean mo21393a() {
                    return C5498d.m26767c(this.f27109a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m26779d() {
        return m26772h().m28271a();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Integer> m26780e() {
        return (C4750d) this.f26866d.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final C1014a0<C5791a.b> m26781f() {
        return m26772h().m28275b();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: g */
    public final C4748b m26782g() {
        return this.f26867e;
    }

    /* JADX INFO: renamed from: b */
    private final void m26766b(String str) {
        if (str == null || str.length() == 0) {
            str = C7080b.m37807g(C4662R.string.nsdk_string_rg_sg_cur_road_word);
        }
        C5791a c5791aM26772h = m26772h();
        str.getClass();
        c5791aM26772h.m28274a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26760a(C5498d c5498d, ArrayList arrayList) {
        c5498d.getClass();
        arrayList.getClass();
        c5498d.m26763a((ArrayList<CharSequence>) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26756a(C5498d c5498d, C5580a c5580a) {
        c5498d.getClass();
        c5580a.getClass();
        c5498d.m26761a(c5580a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26759a(C5498d c5498d, String str) {
        c5498d.getClass();
        c5498d.m26766b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26757a(C5498d c5498d, C5581b c5581b) {
        c5498d.getClass();
        c5581b.getClass();
        c5498d.m26762a(c5581b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26755a(C5498d c5498d, C5467j c5467j, C5467j.a aVar) {
        c5498d.getClass();
        c5467j.getClass();
        aVar.getClass();
        c5498d.m26754a(aVar, c5467j.m26502c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26758a(C5498d c5498d, Boolean bool) {
        c5498d.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameVM", "isShowRoadName4UserSetting: " + bool);
        }
        bool.getClass();
        c5498d.f26869g = bool.booleanValue();
        if (c5498d.m26772h().m28275b().getValue() != null) {
            c5498d.m26772h().m28276c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x002d  */
    /* JADX INFO: renamed from: a */
    public static final Boolean m26753a(C5498d c5498d, C5791a.b bVar) {
        boolean z10;
        c5498d.getClass();
        if (bVar == null) {
            return Boolean.FALSE;
        }
        int iM28285e = bVar.m28285e();
        if (iM28285e == 2) {
            z10 = true;
        } else if (iM28285e != 3) {
            if (c5498d.f26869g && !(bVar.m28286f() && c5498d.m26764a(bVar.m28283c()))) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = c5498d.f26869g;
        }
        return Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m26764a(String str) {
        return str == null || str.length() == 0 || C15526s.m79938b("无名路", str) || C15526s.m79938b("当前道路", str) || C15526s.m79938b("无数据道路", str);
    }

    /* JADX INFO: renamed from: a */
    public final void m26778a(Boolean bool) {
        if (bool == null || C15526s.m79938b(Boolean.valueOf(this.f26868f), bool)) {
            return;
        }
        this.f26868f = bool.booleanValue();
        this.f26867e.m21390c();
    }

    /* JADX INFO: renamed from: a */
    private final void m26762a(C5581b c5581b) {
        if (c5581b.m27170b() != -1 && c5581b.m27170b() != 0) {
            m26772h().m28273a(2, null, null, false, c5581b);
        } else {
            m26772h().m28272a(2);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m26754a(C5467j.a aVar, C5445g c5445g) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameVM", "updateRoadNameHighwayState-->state:" + aVar + ", data:" + c5445g);
        }
        if (aVar == C5467j.a.ENTER && c5445g != null && c5445g.m26290d()) {
            m26772h().m28273a(5, c5445g.m26287b(), c5445g.m26286b(C4662R.color.nsdk_color_road_name_highway), true, null);
        } else {
            m26772h().m28272a(5);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m26761a(C5580a c5580a) {
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || c5978bM25963a.m26178C() != 3) {
            C5978b c5978bM25963a2 = m25963a();
            if (c5978bM25963a2 == null || c5978bM25963a2.m26178C() != 2) {
                if (!c5580a.m27168b()) {
                    m26772h().m28272a(3);
                } else {
                    m26772h().m28273a(3, null, null, false, m26751a(c5580a.m27167a()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C5978b m26752a(C5498d c5498d) {
        return c5498d.m25963a();
    }

    /* JADX INFO: renamed from: a */
    private final void m26763a(ArrayList<CharSequence> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameVM", "upDateGreenSubText: textList = " + arrayList);
        }
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<CharSequence> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CharSequence next = it.next();
                if (next.length() > 4) {
                    arrayList2.add(next.subSequence(0, 3).toString() + "...");
                } else {
                    arrayList2.add(next);
                }
            }
            C5044f.y yVar = C5044f.m23195c().f24138l0.get(Integer.valueOf(C7262f.m38067a()));
            C5791a.m28267a(m26772h(), 4, m26772h().m28271a(), new C5452h(arrayList2, (yVar != null ? yVar.f24431b : 3) * 1000, C4662R.color.bnav_rg_road_name_greed_light), true, null, 16, null);
            return;
        }
        m26772h().m28272a(4);
    }
}
