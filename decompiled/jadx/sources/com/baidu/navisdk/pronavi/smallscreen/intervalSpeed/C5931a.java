package com.baidu.navisdk.pronavi.smallscreen.intervalSpeed;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b;
import com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.intervalSpeed.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5931a extends C6197b {

    /* JADX INFO: renamed from: u */
    private final String f28125u;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5931a(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28125u = "interval_speed";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b
    /* JADX INFO: renamed from: a */
    public void mo28862a(C5618y.b bVar) {
        InterfaceC6638b interfaceC6638bM26176A;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSSIntervalSpeedView", "updateCurSpeed: " + bVar + ' ');
        }
        if (bVar != null) {
            C5978b c5978bM30285f = m30285f();
            int iMo26157a = (c5978bM30285f == null || (interfaceC6638bM26176A = c5978bM30285f.m26176A()) == null) ? 0 : interfaceC6638bM26176A.mo26157a(this.f28125u, C4662R.dimen.nsdk_rg_ss_2d_speed_text_size);
            C6358a c6358aM30286g = m30286g();
            if (c6358aM30286g != null) {
                c6358aM30286g.m30960a(bVar.m27394d(), bVar.m27397g(), iMo26157a, bVar.m27396f());
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b
    /* JADX INFO: renamed from: b */
    public int mo28863b() {
        InterfaceC6638b interfaceC6638bM26176A;
        int i10 = C4662R.dimen.nsdk_rg_ss_interval_speed_view_height;
        C5978b c5978bM30285f = m30285f();
        return (c5978bM30285f == null || (interfaceC6638bM26176A = c5978bM30285f.m26176A()) == null) ? C7080b.m37805e(i10) : interfaceC6638bM26176A.mo26157a(this.f28125u, i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b
    /* JADX INFO: renamed from: c */
    public C6358a mo28864c() {
        C5978b c5978bM30285f = m30285f();
        c5978bM30285f.getClass();
        return new C5933c(c5978bM30285f, null, 0, 6, null);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b
    /* JADX INFO: renamed from: d */
    public C6358a mo28865d() {
        C5978b c5978bM30285f = m30285f();
        c5978bM30285f.getClass();
        return new C5932b(c5978bM30285f, null, 0, 6, null);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b
    /* JADX INFO: renamed from: e */
    public int mo28866e() {
        return C4662R.layout.bnav_rg_ss_interval_speed_layout;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.intervalSpeed.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b
    /* JADX INFO: renamed from: a */
    public View mo28861a(C5978b c5978b, ViewGroup viewGroup) {
        c5978b.getClass();
        viewGroup.getClass();
        return c5978b.m26176A().mo26159a(c5978b.mo20774a(), mo28866e(), viewGroup, false, this.f28125u);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b
    /* JADX INFO: renamed from: a */
    public int mo28860a() {
        return C4662R.drawable.bnav_interval_speed_ss_bg;
    }
}
