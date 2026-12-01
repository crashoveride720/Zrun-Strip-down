package com.zijun.zrun.p266ui.home.menstrualcycle;

import bo.InterfaceC2014e;
import co.C2524c;
import com.p259uc.crashsdk.export.ExitType;
import com.qix.library.bean.MensCycle;
import com.qix.library.sdk.BTCommandManager;
import java.util.Calendar;
import no.InterfaceC16567l;
import p020ap.EnumC1304a;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p789zl.C21275b0;
import zm.C21340e0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12723a extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<C21340e0> f71877s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<C21340e0> f71878t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2057v<AbstractC12724b> f71879u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2021a0<AbstractC12724b> f71880v;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.a$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingViewModel$saveSettings$1", m71961f = "MenstruationSettingViewModel.kt", m71962l = {94, ExitType.UNEXP_FOREGROUND_CRASH}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71881h;

        /* JADX INFO: renamed from: i */
        public Object f71882i;

        /* JADX INFO: renamed from: j */
        public Object f71883j;

        /* JADX INFO: renamed from: k */
        public int f71884k;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12723a.this.new a(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0099  */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
        
            if (r4.emit(r5, r8) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00b6, code lost:
        
            if (r4.emit(r5, r8) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00b8, code lost:
        
            return r0;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            MensCycle mensCycleM68849a0;
            C21340e0 c21340e0;
            Exception e10;
            String message;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71884k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21340e0 c21340e1 = (C21340e0) C12723a.this.f71877s.getValue();
                C12723a.this.m68847Y(c21340e1);
                mensCycleM68849a0 = C12723a.this.m68849a0(c21340e1);
                try {
                    BTCommandManager.getInstance().command_a2d_setMensCycle(mensCycleM68849a0);
                    InterfaceC2057v interfaceC2057v = C12723a.this.f71879u;
                    AbstractC12724b.a aVar = AbstractC12724b.a.f71886a;
                    this.f71881h = C13441l.m71974a(c21340e1);
                    this.f71882i = C13441l.m71974a(mensCycleM68849a0);
                    this.f71884k = 1;
                } catch (Exception e11) {
                    c21340e0 = c21340e1;
                    e10 = e11;
                    C15836a.f84054a.m80962q(C12723a.this.m8338O()).mo80955c(e10, "设置生理期失败", new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = C12723a.this.f71879u;
                    message = e10.getMessage();
                    if (message == null) {
                        message = "设置失败";
                    }
                    AbstractC12724b.b bVar = new AbstractC12724b.b(message);
                    this.f71881h = C13441l.m71974a(c21340e0);
                    this.f71882i = C13441l.m71974a(mensCycleM68849a0);
                    this.f71883j = C13441l.m71974a(e10);
                    this.f71884k = 2;
                }
            } else if (i10 == 1) {
                mensCycleM68849a0 = (MensCycle) this.f71882i;
                c21340e0 = (C21340e0) this.f71881h;
                try {
                    C20234p.m95621b(obj);
                } catch (Exception e12) {
                    e10 = e12;
                    C15836a.f84054a.m80962q(C12723a.this.m8338O()).mo80955c(e10, "设置生理期失败", new Object[0]);
                    InterfaceC2057v interfaceC2057v3 = C12723a.this.f71879u;
                    message = e10.getMessage();
                    if (message == null) {
                        message = "设置失败";
                    }
                    AbstractC12724b.b bVar2 = new AbstractC12724b.b(message);
                    this.f71881h = C13441l.m71974a(c21340e0);
                    this.f71882i = C13441l.m71974a(mensCycleM68849a0);
                    this.f71883j = C13441l.m71974a(e10);
                    this.f71884k = 2;
                }
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C12723a() {
        InterfaceC2058w<C21340e0> interfaceC2058wM8759a = C2045m0.m8759a(m68844V());
        this.f71877s = interfaceC2058wM8759a;
        this.f71878t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<AbstractC12724b> interfaceC2057vM8675a = C2025c0.m8675a(0, 4, EnumC1304a.SUSPEND);
        this.f71879u = interfaceC2057vM8675a;
        this.f71880v = C2030f.m8695a(interfaceC2057vM8675a);
        m68846X();
    }

    /* JADX INFO: renamed from: V */
    public final C21340e0 m68844V() {
        Calendar calendar = Calendar.getInstance();
        return new C21340e0(false, false, 5, 28, calendar.get(1), calendar.get(2) + 1, calendar.get(5), 0, 0, 0, 0);
    }

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<C21340e0> m68845W() {
        return this.f71878t;
    }

    /* JADX INFO: renamed from: X */
    public final void m68846X() {
        Calendar calendar = Calendar.getInstance();
        InterfaceC2058w<C21340e0> interfaceC2058w = this.f71877s;
        while (true) {
            C21340e0 value = interfaceC2058w.getValue();
            C21340e0 c21340e0 = value;
            C21275b0 c21275b0 = C21275b0.f103086a;
            Calendar calendar2 = calendar;
            if (interfaceC2058w.mo8749e(value, c21340e0.m99449a(c21275b0.m99171i("shared_mens_dev_disp_switch", 0) == 1, c21275b0.m99171i("shared_mens_remind_switch", 0) == 1, c21275b0.m99171i("shared_mens_length", c21340e0.m99455h()), c21275b0.m99171i("shared_mens_cycle_length", c21340e0.m99450c()), c21275b0.m99171i("shared_mens_last_end_date_y", calendar.get(1)), c21275b0.m99171i("shared_mens_last_end_date_m", calendar.get(2) + 1), c21275b0.m99171i("shared_mens_last_end_date_d", calendar.get(5)), c21275b0.m99171i("shared_mens_remind_day", 0), c21275b0.m99171i("shared_ovulation_remind_day", 0), c21275b0.m99171i("shared_mens_remind_time_h", 0), c21275b0.m99171i("shared_mens_remind_time_m", 0)))) {
                return;
            } else {
                calendar = calendar2;
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m68847Y(C21340e0 c21340e0) {
        C21275b0 c21275b0 = C21275b0.f103086a;
        c21275b0.m99175p("shared_mens_dev_disp_switch", Integer.valueOf(c21340e0.m99457j() ? 1 : 0));
        c21275b0.m99175p("shared_mens_remind_switch", Integer.valueOf(c21340e0.m99460m() ? 1 : 0));
        c21275b0.m99175p("shared_mens_length", Integer.valueOf(c21340e0.m99455h()));
        c21275b0.m99175p("shared_mens_cycle_length", Integer.valueOf(c21340e0.m99450c()));
        c21275b0.m99175p("shared_mens_last_end_date_y", Integer.valueOf(c21340e0.m99453f()));
        c21275b0.m99175p("shared_mens_last_end_date_m", Integer.valueOf(c21340e0.m99452e()));
        c21275b0.m99175p("shared_mens_last_end_date_d", Integer.valueOf(c21340e0.m99451d()));
        c21275b0.m99175p("shared_mens_remind_day", Integer.valueOf(c21340e0.m99456i()));
        c21275b0.m99175p("shared_ovulation_remind_day", Integer.valueOf(c21340e0.m99454g()));
        c21275b0.m99175p("shared_mens_remind_time_h", Integer.valueOf(c21340e0.m99458k()));
        c21275b0.m99175p("shared_mens_remind_time_m", Integer.valueOf(c21340e0.m99459l()));
    }

    /* JADX INFO: renamed from: Z */
    public final void m68848Z() {
        m8339P(new a(null));
    }

    /* JADX INFO: renamed from: a0 */
    public final MensCycle m68849a0(C21340e0 c21340e0) {
        MensCycle mensCycle = new MensCycle();
        mensCycle.setShowswitch(c21340e0.m99457j() ? (byte) 1 : (byte) 0);
        mensCycle.setRemindswitch(c21340e0.m99460m() ? (byte) 1 : (byte) 0);
        mensCycle.setMenslength((byte) c21340e0.m99455h());
        mensCycle.setCyclelength((byte) c21340e0.m99450c());
        mensCycle.setLastyear((short) c21340e0.m99453f());
        mensCycle.setLastmonth((byte) c21340e0.m99452e());
        mensCycle.setLastday((byte) c21340e0.m99451d());
        mensCycle.setMensremind((byte) c21340e0.m99456i());
        mensCycle.setOvulationremind((byte) c21340e0.m99454g());
        mensCycle.setRemindhour((byte) c21340e0.m99458k());
        mensCycle.setRemindminute((byte) c21340e0.m99459l());
        return mensCycle;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m68850b0(int i10) {
        C21340e0 value;
        InterfaceC2058w<C21340e0> interfaceC2058w = this.f71877s;
        do {
            value = interfaceC2058w.getValue();
        } while (!interfaceC2058w.mo8749e(value, C21340e0.m99448b(value, false, false, 0, i10, 0, 0, 0, 0, 0, 0, 0, 2039, null)));
    }

    /* JADX INFO: renamed from: c0 */
    public final void m68851c0(int i10, int i11, int i12) {
        C21340e0 value;
        InterfaceC2058w<C21340e0> interfaceC2058w = this.f71877s;
        do {
            value = interfaceC2058w.getValue();
        } while (!interfaceC2058w.mo8749e(value, C21340e0.m99448b(value, false, false, 0, 0, i10, i11, i12, 0, 0, 0, 0, 1935, null)));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m68852d0(int i10) {
        C21340e0 value;
        InterfaceC2058w<C21340e0> interfaceC2058w = this.f71877s;
        do {
            value = interfaceC2058w.getValue();
        } while (!interfaceC2058w.mo8749e(value, C21340e0.m99448b(value, false, false, 0, 0, 0, 0, 0, 0, i10, 0, 0, 1791, null)));
    }

    /* JADX INFO: renamed from: e0 */
    public final void m68853e0(int i10) {
        C21340e0 value;
        InterfaceC2058w<C21340e0> interfaceC2058w = this.f71877s;
        do {
            value = interfaceC2058w.getValue();
        } while (!interfaceC2058w.mo8749e(value, C21340e0.m99448b(value, false, false, i10, 0, 0, 0, 0, 0, 0, 0, 0, 2043, null)));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m68854f0(int i10) {
        C21340e0 value;
        InterfaceC2058w<C21340e0> interfaceC2058w = this.f71877s;
        do {
            value = interfaceC2058w.getValue();
        } while (!interfaceC2058w.mo8749e(value, C21340e0.m99448b(value, false, false, 0, 0, 0, 0, 0, i10, 0, 0, 0, 1919, null)));
    }

    /* JADX INFO: renamed from: g0 */
    public final void m68855g0(boolean z10) {
        C21340e0 value;
        InterfaceC2058w<C21340e0> interfaceC2058w = this.f71877s;
        do {
            value = interfaceC2058w.getValue();
        } while (!interfaceC2058w.mo8749e(value, C21340e0.m99448b(value, z10, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, null)));
    }

    public final InterfaceC2021a0<AbstractC12724b> getUiEvents() {
        return this.f71880v;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m68856h0(int i10, int i11) {
        C21340e0 value;
        InterfaceC2058w<C21340e0> interfaceC2058w = this.f71877s;
        do {
            value = interfaceC2058w.getValue();
        } while (!interfaceC2058w.mo8749e(value, C21340e0.m99448b(value, false, false, 0, 0, 0, 0, 0, 0, 0, i10, i11, 511, null)));
    }

    /* JADX INFO: renamed from: i0 */
    public final void m68857i0(boolean z10) {
        C21340e0 value;
        InterfaceC2058w<C21340e0> interfaceC2058w = this.f71877s;
        do {
            value = interfaceC2058w.getValue();
        } while (!interfaceC2058w.mo8749e(value, C21340e0.m99448b(value, false, z10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2045, null)));
    }
}
