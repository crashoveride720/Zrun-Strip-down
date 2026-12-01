package com.baidu.navisdk.p159ui.routeguide.ugc;

import android.app.Activity;
import android.util.Pair;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.ugc.C6464b;
import com.baidu.navisdk.ugc.external.C6510d;
import com.baidu.navisdk.ugc.report.data.datarepository.C6563e;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7045d extends C6510d {

    /* JADX INFO: renamed from: o */
    private boolean f34318o;

    public C7045d(Activity activity, ViewGroup viewGroup, C6464b.b bVar, int i10, int i11, C6563e c6563e, C6563e c6563e2, boolean z10) {
        super(activity, viewGroup, bVar, i10, i11, c6563e, c6563e2, new C7042a());
        this.f34318o = z10;
    }

    /* JADX INFO: renamed from: a */
    private Pair<Integer, Integer> m37557a(int i10, int i11) {
        int iM37578a;
        if (i10 == 2) {
            iM37578a = C7050b.m37607o();
        } else if (i10 == 3) {
            i11 = C7050b.m37598f();
            iM37578a = C7050b.m37607o() + i11;
        } else {
            iM37578a = C7050b.m37578a(false, this.f34318o);
            i11 = C7050b.m37578a(false, this.f34318o);
        }
        return new Pair<>(Integer.valueOf(iM37578a), Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: f */
    private void m37558f(boolean z10) {
        C6828x.m34987a().m35240a(true, !z10, this.f30580e);
    }

    /* JADX INFO: renamed from: v */
    private void m37559v() {
        if (this.f30587l == null) {
            return;
        }
        C4723c c4723cM37602j = C7050b.m37602j();
        Pair<Integer, Integer> pairM37557a = m37557a(c4723cM37602j.f22389c, C7050b.m37577a(false, c4723cM37602j));
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGUgcReportView", "initLandPanelLocation: " + pairM37557a);
        }
        if (((Integer) pairM37557a.first).intValue() == this.f30587l.getPaddingLeft() && ((Integer) pairM37557a.second).intValue() == this.f30587l.getPaddingRight()) {
            return;
        }
        this.f30587l.m32851a(((Integer) pairM37557a.first).intValue(), ((Integer) pairM37557a.second).intValue());
    }

    @Override // com.baidu.navisdk.ugc.external.C6510d
    /* JADX INFO: renamed from: s */
    public boolean mo32346s() {
        if (!m32340m()) {
            m37559v();
            m37560u();
            ViewGroup viewGroup = this.f30580e;
            if (viewGroup != null && viewGroup.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = this.f30580e.getLayoutParams();
                layoutParams.width = C7050b.m37599g();
                this.f30580e.setLayoutParams(layoutParams);
            }
        }
        return super.mo32346s();
    }

    /* JADX INFO: renamed from: u */
    public void m37560u() {
        m37558f(C7050b.m37602j().m21265a());
    }
}
