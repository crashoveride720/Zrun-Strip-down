package com.baidu.navisdk.p159ui.routeguide.ugc;

import android.content.Context;
import android.util.Pair;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.ugc.C6463a;
import com.baidu.navisdk.ugc.external.C6509c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C7043b extends C6509c {

    /* JADX INFO: renamed from: j */
    private final boolean f34316j;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7043b(Context context, ViewGroup viewGroup, C6463a.b bVar, boolean z10) {
        super(context, viewGroup, bVar);
        context.getClass();
        viewGroup.getClass();
        bVar.getClass();
        this.f34316j = z10;
    }

    /* JADX INFO: renamed from: a */
    private final Pair<Integer, Integer> m37551a(int i10, C4723c c4723c) {
        int iM37607o;
        int iM37577a;
        if (i10 == 2) {
            iM37607o = C7050b.m37607o();
            iM37577a = C7050b.m37577a(false, c4723c);
        } else if (i10 != 3) {
            iM37607o = C7050b.m37578a(false, this.f34316j);
            iM37577a = C7050b.m37578a(false, this.f34316j);
        } else {
            iM37577a = C7050b.m37598f();
            iM37607o = C7050b.m37607o() + iM37577a;
        }
        return new Pair<>(Integer.valueOf(iM37607o), Integer.valueOf(iM37577a));
    }

    /* JADX INFO: renamed from: c */
    private final void m37552c(boolean z10) {
        C6828x.m34987a().m35258b(true, !z10, this.f30564d);
    }

    /* JADX INFO: renamed from: j */
    private final void m37553j() {
        ViewGroup viewGroup = this.f30565e;
        if (viewGroup == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = C7050b.m37599g();
        C4723c c4723cM37602j = C7050b.m37602j();
        c4723cM37602j.getClass();
        Pair<Integer, Integer> pairM37551a = m37551a(c4723cM37602j.f22389c, c4723cM37602j);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGUgcDetailView", "initLandPanelLocation: " + pairM37551a);
        }
        Integer num = (Integer) pairM37551a.first;
        int i10 = marginLayoutParams.leftMargin;
        if (num != null && num.intValue() == i10) {
            Integer num2 = (Integer) pairM37551a.second;
            int i11 = marginLayoutParams.rightMargin;
            if (num2 != null && num2.intValue() == i11) {
                return;
            }
        }
        Object obj = pairM37551a.first;
        obj.getClass();
        marginLayoutParams.leftMargin = ((Number) obj).intValue();
        Object obj2 = pairM37551a.second;
        obj2.getClass();
        marginLayoutParams.rightMargin = ((Number) obj2).intValue();
        this.f30565e.requestLayout();
    }

    @Override // com.baidu.navisdk.ugc.external.C6509c
    /* JADX INFO: renamed from: b */
    public void mo32305b() {
        m37552c(C7050b.m37602j().m21265a());
    }

    @Override // com.baidu.navisdk.ugc.external.C6509c
    /* JADX INFO: renamed from: i */
    public boolean mo32313i() {
        if (!C6828x.m34987a().m35163G0()) {
            m37553j();
        }
        return super.mo32313i();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
