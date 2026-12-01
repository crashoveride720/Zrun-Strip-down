package com.baidu.navisdk.pronavi.logic.ugc;

import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.ugc.replenishdetails.C6554g;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.ugc.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5882b {

    /* JADX INFO: renamed from: a */
    private int f28018a;

    /* JADX INFO: renamed from: b */
    private String f28019b;

    /* JADX INFO: renamed from: c */
    private int f28020c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f28021d = C20228j.m95604b(EnumC20229k.NONE, b.f28023a);

    /* JADX INFO: renamed from: e */
    private final C4751a.a f28022e = new c();

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.ugc.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<ArrayList<InterfaceC5881a>> {

        /* JADX INFO: renamed from: a */
        public static final b f28023a = new b();

        public b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final ArrayList<InterfaceC5881a> invoke() {
            return new ArrayList<>(4);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.ugc.b$c */
    public static final class c implements C4751a.a {
        public c() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            obj.getClass();
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGUgcReportBtnLogic", "onEvent: " + obj);
            }
            if (obj instanceof C6554g) {
                C6554g c6554g = (C6554g) obj;
                if (c6554g.f30805b == 2) {
                    if (c6554g.f30804a || C5882b.this.f28018a == c6554g.f30808e) {
                        int i10 = C4662R.drawable.nsdk_rg_ic_ugc_report_innavi;
                        boolean z10 = c6554g.f30804a;
                        C5882b c5882b = C5882b.this;
                        String str = "上报";
                        if (z10) {
                            c5882b.f28018a = c6554g.f30808e;
                            int i11 = c6554g.f30806c;
                            if (i11 > 0) {
                                i10 = i11;
                            }
                            if (!TextUtils.isEmpty(c6554g.f30807d)) {
                                str = c6554g.f30807d;
                                str.getClass();
                            }
                            if (c6554g.f30808e == 1) {
                                C7411b.m39083r().m39087a("e.1.4", c6554g.f30805b + "", "6", null);
                            } else {
                                C7411b.m39083r().m39087a("e.1.2", c6554g.f30805b + "", "3", null);
                            }
                        } else {
                            c5882b.f28018a = 0;
                        }
                        C5882b.this.m28612a(!c6554g.f30804a, str, i10);
                    }
                }
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28612a(boolean z10, String str, int i10) {
        if (C15526s.m79938b(str, this.f28019b) || i10 == this.f28020c) {
            return;
        }
        this.f28019b = str;
        this.f28020c = i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGUgcReportBtnLogic", "changeBtnState: " + this.f28018a + ", " + z10 + ", " + str + ", " + i10);
        }
        m28614d();
    }

    /* JADX INFO: renamed from: c */
    private final ArrayList<InterfaceC5881a> m28613c() {
        return (ArrayList) this.f28021d.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final void m28614d() {
        for (InterfaceC5881a interfaceC5881a : m28613c()) {
            int i10 = this.f28018a;
            String str = this.f28019b;
            str.getClass();
            interfaceC5881a.mo28608a(i10, str, this.f28020c);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m28617b() {
        C4751a.m21395a().m21400a(this.f28022e, C6554g.class, new Class[0]);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.ugc.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28615a() {
        C4751a.m21395a().m21399a(this.f28022e);
        m28613c().clear();
    }

    /* JADX INFO: renamed from: a */
    public final void m28616a(InterfaceC5881a interfaceC5881a) {
        if (interfaceC5881a == null || m28613c().contains(interfaceC5881a)) {
            return;
        }
        m28613c().add(interfaceC5881a);
        String str = this.f28019b;
        if (str == null || str.length() == 0 || this.f28020c == 0) {
            return;
        }
        int i10 = this.f28018a;
        String str2 = this.f28019b;
        str2.getClass();
        interfaceC5881a.mo28608a(i10, str2, this.f28020c);
    }
}
