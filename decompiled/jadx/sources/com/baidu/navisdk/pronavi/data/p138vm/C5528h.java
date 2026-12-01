package com.baidu.navisdk.pronavi.data.p138vm;

import android.annotation.SuppressLint;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.artillery.ctc.uitls.TimeConstants;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.p159ui.routeguide.model.C6931c0;
import com.baidu.navisdk.p159ui.routeguide.model.C6937h;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.C5440b;
import com.baidu.navisdk.pronavi.data.C5456l;
import com.baidu.navisdk.pronavi.data.model.C5464g;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7288s;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.C3582i;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p687vo.C19626o;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5528h extends C5429d {

    /* JADX INFO: renamed from: b */
    private final C1065y<C5440b> f26939b = new C1065y<>();

    /* JADX INFO: renamed from: c */
    private final C1065y<C5456l> f26940c = new C1065y<>();

    /* JADX INFO: renamed from: d */
    private C5456l f26941d = new C5456l();

    /* JADX INFO: renamed from: e */
    private C5440b f26942e = new C5440b();

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f26943f = C20228j.m95603a(b.f26945a);

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f26944g = C20228j.m95603a(c.f26946a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.h$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f26945a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.h$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f26946a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>(Boolean.FALSE);
        }
    }

    static {
        new a(null);
    }

    @SuppressLint({"SimpleDateFormat"})
    /* JADX INFO: renamed from: a */
    private final String m26876a(long j10) {
        Date date = new Date(System.currentTimeMillis());
        Date date2 = new Date(j10);
        String str = new SimpleDateFormat("HH:mm").format(date2);
        str.getClass();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTime(date2);
        if (gregorianCalendar.get(5) == gregorianCalendar2.get(5)) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            String strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time);
            strM37807g.getClass();
            return String.format(strM37807g, Arrays.copyOf(new Object[]{str}, 1));
        }
        int iM26875a = m26875a(date, date2);
        if (iM26875a == 1) {
            C15518n0 c15518n1 = C15518n0.f83341a;
            String strM37807g2 = C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time_at_tomorrow);
            strM37807g2.getClass();
            return String.format(strM37807g2, Arrays.copyOf(new Object[]{str}, 1));
        }
        if (iM26875a == 2) {
            C15518n0 c15518n2 = C15518n0.f83341a;
            String strM37807g3 = C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time_at_after_tomorrow);
            strM37807g3.getClass();
            return String.format(strM37807g3, Arrays.copyOf(new Object[]{str}, 1));
        }
        if (iM26875a <= 2) {
            C15518n0 c15518n3 = C15518n0.f83341a;
            String strM37807g4 = C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time);
            strM37807g4.getClass();
            return String.format(strM37807g4, Arrays.copyOf(new Object[]{str}, 1));
        }
        String strM38271a = C7288s.m38271a(date2);
        C15518n0 c15518n4 = C15518n0.f83341a;
        String strM37807g5 = C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time_at_week_day);
        strM37807g5.getClass();
        return String.format(strM37807g5, Arrays.copyOf(new Object[]{strM38271a, str}, 2));
    }

    /* JADX INFO: renamed from: m */
    private final void m26883m() {
        C5464g c5464g;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5464g = (C5464g) c5978bM25963a.m25968b(C5464g.class)) == null) {
            return;
        }
        this.f26939b.addSource(c5464g.m26452c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.s0
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5528h.m26878a(this.f27186a, (C6937h) obj);
            }
        });
        this.f26940c.addSource(c5464g.m26449b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.t0
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5528h.m26877a(this.f27190a, (C6931c0) obj);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    private final C4750d<Boolean> m26884n() {
        return (C4750d) this.f26943f.getValue();
    }

    /* JADX INFO: renamed from: o */
    private final C4750d<Boolean> m26885o() {
        return (C4750d) this.f26944g.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m26888b(boolean z10) {
        m26884n().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: d */
    public final String m26889d() {
        String strM26892g = m26892g();
        if (strM26892g.length() > 0) {
            Object[] array = new C19626o(SystemInfoUtil.COLON).m93977i(strM26892g.substring(0, 5), 0).toArray(new String[0]);
            if (array == null) {
                C3582i.m15514a("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                return null;
            }
            String[] strArr = (String[]) array;
            if (strArr.length >= 2) {
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(C7283p0.m38209a(Integer.parseInt(strArr[0])));
                    stringBuffer.append("点");
                    stringBuffer.append(C7283p0.m38209a(Integer.parseInt(strArr[1])));
                    stringBuffer.append("分到达");
                    return stringBuffer.toString();
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Boolean> m26890e() {
        return m26884n();
    }

    /* JADX INFO: renamed from: f */
    public final C1065y<C5440b> m26891f() {
        return this.f26939b;
    }

    /* JADX INFO: renamed from: g */
    public final String m26892g() {
        return this.f26942e.m26238a();
    }

    /* JADX INFO: renamed from: h */
    public final String m26893h() {
        return this.f26942e.m26243c();
    }

    /* JADX INFO: renamed from: i */
    public final int m26894i() {
        C5978b c5978bM25963a;
        C4723c c4723cM37602j = C7050b.m37602j();
        c4723cM37602j.getClass();
        if (C7050b.m37595d(c4723cM37602j.f22389c)) {
            return 0;
        }
        if (C15526s.m79938b(m26884n().getValue(), Boolean.TRUE)) {
            return 1;
        }
        return (BNSettingManager.getNavPreferMode() == 1 && (c5978bM25963a = m25963a()) != null && c5978bM25963a.m26178C() == 1) ? 2 : 0;
    }

    /* JADX INFO: renamed from: j */
    public final C4750d<Boolean> m26895j() {
        return m26885o();
    }

    /* JADX INFO: renamed from: k */
    public final C1065y<C5456l> m26896k() {
        return this.f26940c;
    }

    /* JADX INFO: renamed from: l */
    public final void m26897l() {
        this.f26939b.setValue(this.f26942e);
        this.f26940c.setValue(this.f26941d);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        super.mo25965a(c5978b);
        m26883m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26878a(C5528h c5528h, C6937h c6937h) {
        c5528h.getClass();
        c5528h.m26880a(c6937h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26877a(C5528h c5528h, C6931c0 c6931c0) {
        c5528h.getClass();
        c5528h.m26879a(c6931c0);
    }

    /* JADX INFO: renamed from: a */
    private final void m26879a(C6931c0 c6931c0) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEtaVM", "handlerViaPointModel: " + c6931c0);
        }
        if (c6931c0 != null && c6931c0.m36461a()) {
            int iM23681f = EnumC5120b.INSTANCE.m23681f();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGEtaVM", "handlerViaPointModel viaCount: " + iM23681f);
            }
            C5456l c5456l = this.f26941d;
            if (iM23681f <= 0) {
                if (c5456l != null) {
                    this.f26941d = null;
                    return;
                }
                return;
            }
            if (c5456l == null) {
                this.f26941d = new C5456l();
            }
            C5456l c5456l2 = this.f26941d;
            if (iM23681f > 1) {
                if (c5456l2 != null) {
                    c5456l2.m26384c("距最近途经点");
                }
            } else if (c5456l2 != null) {
                c5456l2.m26384c("距途经点");
            }
            StringBuilder sb2 = new StringBuilder();
            C7283p0.m38219a(c6931c0.f33568a, C7283p0.a.ZH, sb2);
            C5456l c5456l3 = this.f26941d;
            if (c5456l3 != null) {
                c5456l3.m26380a(sb2.toString());
            }
            C5456l c5456l4 = this.f26941d;
            if (c5456l4 != null) {
                String strM38213a = C7283p0.m38213a(c6931c0.f33569b);
                strM38213a.getClass();
                c5456l4.m26382b(strM38213a);
            }
            C5456l c5456l5 = this.f26941d;
            if (c5456l5 != null) {
                c5456l5.m26379a(c6931c0.f33570c);
            }
            m25964a(this.f26940c, this.f26941d);
            return;
        }
        if (this.f26941d != null) {
            this.f26941d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m26880a(C6937h c6937h) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEtaVM", "handlerDestinationModel: " + c6937h);
        }
        C5440b c5440b = this.f26942e;
        if (c6937h == null) {
            c5440b.m26246e();
            return;
        }
        c5440b.m26239a(c6937h.f33643c);
        this.f26942e.m26240a(m26876a(c6937h.f33644d));
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(c6937h.f33641a, C7283p0.a.ZH, sb2);
        this.f26942e.m26242b(sb2.toString());
        C5440b c5440b2 = this.f26942e;
        String strM38213a = C7283p0.m38213a(c6937h.f33642b);
        strM38213a.getClass();
        c5440b2.m26244c(strM38213a);
        m25964a(this.f26939b, this.f26942e);
    }

    @SuppressLint({"SimpleDateFormat"})
    /* JADX INFO: renamed from: a */
    private final int m26875a(Date date, Date date2) {
        if (date == null || date2 == null) {
            return 0;
        }
        long time = date2.getTime() - date.getTime();
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            time = simpleDateFormat.parse(simpleDateFormat.format(date2)).getTime() - simpleDateFormat.parse(simpleDateFormat.format(date)).getTime();
        } catch (Exception unused) {
        }
        return (int) (time / ((long) TimeConstants.DAY));
    }

    /* JADX INFO: renamed from: a */
    public final void m26887a(boolean z10) {
        m26885o().setValue(Boolean.valueOf(z10));
    }
}
