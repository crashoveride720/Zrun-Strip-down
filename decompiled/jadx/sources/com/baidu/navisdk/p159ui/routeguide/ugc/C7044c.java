package com.baidu.navisdk.p159ui.routeguide.ugc;

import android.content.Context;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i;
import com.baidu.navisdk.p159ui.routeguide.model.C6934e;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.AbstractC6577a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g;
import com.baidu.navisdk.ugc.report.p158ui.innavi.verifyevent.C6595b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C7044c extends AbstractC6577a {
    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7044c(InterfaceC6583g interfaceC6583g, C6595b c6595b) {
        super(interfaceC6583g, c6595b);
        c6595b.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final AbstractC6577a.a m37556b(int i10) {
        if (i10 == 0) {
            return AbstractC6577a.a.CLICK_EXIST;
        }
        if (i10 == 1) {
            return AbstractC6577a.a.CLICK_NONE_EXIST;
        }
        if (i10 != 2) {
            return null;
        }
        return AbstractC6577a.a.CLICK_ADD_PROGRESS;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6579c
    /* JADX INFO: renamed from: a */
    public boolean mo32920a(Context context, ViewGroup viewGroup) {
        context.getClass();
        viewGroup.getClass();
        String str = m32914a().f31152c;
        if (str == null) {
            str = "";
        }
        String str2 = m32914a().f31154e;
        String str3 = str2 != null ? str2 : "";
        C6934e c6934e = new C6934e();
        c6934e.m36505b(true);
        c6934e.m36497a(10000);
        c6934e.m36507c(2);
        c6934e.m36508c(C7080b.m37785a(C4662R.string.nsdk_ugc_event_verify_panel_title, str));
        c6934e.m36500a(str3);
        c6934e.m36501a(C20803r.m97728o(new C6888i.k(C7080b.m37807g(C4662R.string.nsdk_ugc_event_verify_panel_exist)), new C6888i.k(C7080b.m37807g(C4662R.string.nsdk_ugc_event_verify_panel_none_exist)), new C6888i.k(C7080b.m37807g(C4662R.string.nsdk_ugc_event_verify_panel_add_progress))));
        c6934e.m36498a(new b());
        C6888i c6888iM35222a = C6828x.m34987a().m35222a(c6934e);
        if (c6888iM35222a != null) {
            return c6888iM35222a.mo23955g();
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (!enumC7268i.m38117c()) {
            return false;
        }
        enumC7268i.m38116c("NewUgcEventVerifyPanel", "[show] view is null!");
        return false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.c$b */
    public static final class b implements C6888i.l {
        public b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34345a(int i10, C6888i.k kVar) {
            AbstractC6577a.a aVarM37556b = C7044c.this.m37556b(i10);
            if (aVarM37556b != null) {
                C7044c.this.m32917a(aVarM37556b);
            }
            C6823s.m34780f0().m34886c(2);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: b */
        public void mo34346b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34344a() {
            C7044c.this.m32917a(AbstractC6577a.a.CLICK_CLOSE);
        }
    }
}
