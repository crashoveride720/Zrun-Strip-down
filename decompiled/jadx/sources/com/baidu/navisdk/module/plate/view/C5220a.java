package com.baidu.navisdk.module.plate.view;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.account.InterfaceC4674a;
import com.baidu.navisdk.module.plate.InterfaceC5211c;
import com.baidu.navisdk.module.plate.adapter.C5208a;
import com.baidu.navisdk.module.plate.base.C5210a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5220a extends C5221b<C5222c> implements C5208a.e {

    /* JADX INFO: renamed from: E */
    protected final Context f25463E;

    /* JADX INFO: renamed from: F */
    protected ArrayList<C5210a> f25464F;

    /* JADX INFO: renamed from: G */
    protected ArrayList<C5210a> f25465G;

    /* JADX INFO: renamed from: H */
    protected InterfaceC5211c f25466H;

    /* JADX INFO: renamed from: I */
    protected C5208a f25467I;

    /* JADX INFO: renamed from: J */
    public boolean f25468J;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.a$a */
    public class a implements InterfaceC5211c {
        public a(C5220a c5220a) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.a$b */
    public class b implements InterfaceC4674a {
        public b(C5220a c5220a) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.a$c */
    public interface c {
    }

    public C5220a(Context context, C5222c c5222c) {
        super(context, c5222c);
        this.f25468J = true;
        this.f25463E = context;
    }

    /* JADX INFO: renamed from: t */
    private void m24720t() {
        C4666b.m21008a((InterfaceC4674a) new b(this));
    }

    @Override // com.baidu.navisdk.module.plate.adapter.C5208a.e
    /* JADX INFO: renamed from: a */
    public void mo24686a(String str) {
        C7411b.m39083r().m39087a("11.9.7", String.valueOf(this.f25474q), null, null);
        if (this.f25470B != null) {
            Bundle bundle = new Bundle();
            bundle.putString("plate", str);
            if (C4666b.m21082m0()) {
                for (int i10 = 0; i10 < this.f25464F.size(); i10++) {
                    C5210a c5210a = this.f25464F.get(i10);
                    if (TextUtils.equals(str, c5210a.m24698b())) {
                        bundle.putParcelable("limit_plate_info", c5210a);
                    }
                }
            } else {
                ArrayList<C5210a> arrayList = this.f25465G;
                if (arrayList != null && arrayList.size() > 0) {
                    bundle.putParcelable("limit_plate_info", this.f25465G.get(0));
                }
            }
            this.f25470B.mo24664a(1, 4, bundle);
        }
    }

    @Override // com.baidu.navisdk.module.plate.view.C5221b, com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: e */
    public void mo24723e() {
        super.mo24723e();
        C5208a c5208a = this.f25467I;
        if (c5208a != null) {
            c5208a.m24680a();
        }
    }

    @Override // com.baidu.navisdk.module.plate.view.C5221b, com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: g */
    public void mo24724g() {
        super.mo24724g();
        m24759d(m24727p());
        m24729r();
        m24730s();
    }

    /* JADX INFO: renamed from: n */
    public String m24725n() {
        return "CarHomeLimitSettingView";
    }

    /* JADX INFO: renamed from: o */
    public int m24726o() {
        return 1;
    }

    /* JADX INFO: renamed from: p */
    public int m24727p() {
        return 1;
    }

    /* JADX INFO: renamed from: q */
    public int mo24728q() {
        throw null;
    }

    /* JADX INFO: renamed from: r */
    public void m24729r() {
        this.f25466H = new a(this);
    }

    /* JADX INFO: renamed from: s */
    public void m24730s() {
        if (!C7257c0.m38017d(this.f25463E)) {
            TipTool.onCreateToastDialog(this.f25463E, "网络异常，请稍后再试");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("vehicle_type", m24726o());
        bundle.putInt("electric_plate_type", mo24728q());
        C4666b.m21005a(bundle, this.f25466H);
    }

    @Override // com.baidu.navisdk.module.plate.view.C5221b, com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: a */
    public void mo24721a(Bundle bundle) {
        super.mo24721a(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m24722a(c cVar) {
    }

    @Override // com.baidu.navisdk.module.plate.adapter.C5208a.e
    /* JADX INFO: renamed from: a */
    public void mo24684a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.CAR_PLATE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(m24725n(), "gotoAddCarPage: ");
        }
        C7411b.m39083r().m39087a("11.9.8", String.valueOf(this.f25474q), null, null);
        if (!C4666b.m21082m0()) {
            m24720t();
        } else if (this.f25470B != null) {
            C7411b.m39083r().m39087a("11.9.1", null, null, null);
            this.f25470B.mo24664a(1, 0, null);
        }
    }
}
