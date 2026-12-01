package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6877b {

    /* JADX INFO: renamed from: a */
    protected ViewGroup f32839a;

    /* JADX INFO: renamed from: b */
    protected C5249e f32840b;

    /* JADX INFO: renamed from: c */
    protected ArrayList<ImageView> f32841c;

    /* JADX INFO: renamed from: d */
    protected boolean f32842d = true;

    /* JADX INFO: renamed from: e */
    protected C5978b f32843e;

    public AbstractC6877b(C5978b c5978b, int i10, ViewGroup viewGroup) {
        this.f32843e = c5978b;
        int iMo35672e = mo35672e();
        if (iMo35672e > 0) {
            this.f32839a = (ViewGroup) c5978b.m26176A().mo26159a(c5978b.mo20774a(), iMo35672e, viewGroup, false, "high_way");
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo35670c(), "BNServiceAreaBasePanel: " + this.f32839a);
            }
            mo35669a(this.f32839a);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo35669a(View view);

    /* JADX INFO: renamed from: a */
    public boolean m35676a(C5249e c5249e) {
        C5249e c5249e2 = this.f32840b;
        return (c5249e2 != null && c5249e2.m24878i().equals(c5249e.m24878i()) && this.f32840b.m24889s() == c5249e.m24889s() && TextUtils.equals(this.f32840b.m24880j(), c5249e.m24880j())) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public void mo35678b(C5249e c5249e) {
        C6882g.f32871a.m35701a(new ArrayList(c5249e.m24887q()), this.f32841c, C6784b.m34169g0().m34181K() ? new C6882g.e() : new C6882g.c());
    }

    /* JADX INFO: renamed from: c */
    public int m35679c(C5249e c5249e) {
        if (c5249e.m24889s() == 1) {
            return C4662R.drawable.nsdk_drawable_rg_hw_service_toll_station;
        }
        int iM35674a = !c5249e.m24887q().isEmpty() ? m35674a(c5249e.m24887q().get(0).intValue()) : -1;
        return iM35674a == -1 ? C4662R.drawable.nsdk_drawable_rg_hw_service_park : iM35674a;
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo35670c();

    /* JADX INFO: renamed from: d */
    public View m35680d() {
        return this.f32839a;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo35671d(C5249e c5249e);

    /* JADX INFO: renamed from: e */
    public abstract int mo35672e();

    /* JADX INFO: renamed from: f */
    public void m35681f() {
        ImageView imageView = (ImageView) this.f32839a.findViewById(C4662R.id.bnavi_hw_service_normal_panel_ic_1);
        ImageView imageView2 = (ImageView) this.f32839a.findViewById(C4662R.id.bnavi_hw_service_normal_panel_ic_2);
        ImageView imageView3 = (ImageView) this.f32839a.findViewById(C4662R.id.bnavi_hw_service_normal_panel_ic_3);
        ImageView imageView4 = (ImageView) this.f32839a.findViewById(C4662R.id.bnavi_hw_service_normal_panel_ic_4);
        ArrayList<ImageView> arrayList = new ArrayList<>(9);
        this.f32841c = arrayList;
        if (imageView != null) {
            arrayList.add(imageView);
        }
        if (imageView2 != null) {
            this.f32841c.add(imageView2);
        }
        if (imageView3 != null) {
            this.f32841c.add(imageView3);
        }
        if (imageView4 != null) {
            this.f32841c.add(imageView4);
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m35682g() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C5249e m35677b() {
        return this.f32840b;
    }

    /* JADX INFO: renamed from: a */
    public int m35674a(int i10) {
        return C6885j.m35714a(i10, C6784b.m34169g0().m34181K() ? C6885j.f32890b : C6885j.f32889a);
    }

    /* JADX INFO: renamed from: a */
    public void m35675a() {
        this.f32840b = null;
    }
}
