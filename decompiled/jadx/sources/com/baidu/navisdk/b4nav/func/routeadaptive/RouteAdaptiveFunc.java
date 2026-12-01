package com.baidu.navisdk.b4nav.func.routeadaptive;

import android.graphics.Rect;
import android.os.Bundle;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.func.routeadaptive.C4444b;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.data.C4669b;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.viewbound.C5378a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RouteAdaptiveFunc<R extends C4444b> extends CoreFunc<R> {

    /* JADX INFO: renamed from: m */
    private final C1014a0<C4669b> f21514m;

    /* JADX INFO: renamed from: n */
    private InterfaceC4443a f21515n;

    /* JADX INFO: renamed from: o */
    private final List<Rect> f21516o;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.routeadaptive.RouteAdaptiveFunc$a */
    public class C4442a implements InterfaceC1017b0<C4669b> {
        public C4442a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C4669b c4669b) {
            int i10 = (c4669b != null && (c4669b.m21123a() instanceof List) && ((List) c4669b.m21123a()).size() == 0) ? 0 : 300;
            RouteAdaptiveFunc routeAdaptiveFunc = RouteAdaptiveFunc.this;
            routeAdaptiveFunc.m19685a(((C4444b) routeAdaptiveFunc.m19483t()).m19702e(), ((C4444b) RouteAdaptiveFunc.this.m19483t()).m19701d(), i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19685a(boolean z10, List<Rect> list, int i10) {
        if (z10) {
            if (list == null) {
                list = m19483t().m19700c();
            }
            if (!this.f21516o.equals(list) || i10 == -1) {
                this.f21516o.clear();
                this.f21516o.addAll(list);
                ArrayList<Bundle> arrayList = new ArrayList<>();
                Iterator<Rect> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(m19687a(0, it.next()));
                }
                m19689a(arrayList, i10);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private void m19686y() {
        List<Rect> listM19694a;
        InterfaceC4443a interfaceC4443a = this.f21515n;
        if (interfaceC4443a == null || (listM19694a = interfaceC4443a.m19694a()) == null || listM19694a.isEmpty()) {
            return;
        }
        this.f21515n.m19695b();
        m19685a(true, listM19694a, -1);
        m19688a(listM19694a);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: c */
    public void mo19500c(boolean z10) {
        super.mo19500c(z10);
        if (C5098a.m23421a()) {
            m19691w();
            m19692x();
        }
        ((C4444b) this.f21397k).m19698a(false);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f21514m.observe(this, new C4442a());
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f21515n = null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RouteAdaptiveFunc";
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: n */
    public void mo19501n() {
        super.mo19501n();
        m19686y();
        ((C4444b) this.f21397k).m19698a(true);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: p */
    public void mo19544p() {
        super.mo19544p();
        m19690v();
    }

    /* JADX INFO: renamed from: v */
    public void m19690v() {
        C5378a.m25801e().m25808a();
    }

    /* JADX INFO: renamed from: w */
    public void m19691w() {
        C5378a.m25801e().m25810b();
    }

    /* JADX INFO: renamed from: x */
    public void m19692x() {
        C5378a.m25801e().m25811c();
    }

    /* JADX INFO: renamed from: a */
    public void m19688a(List<Rect> list) {
        ((C4444b) this.f21397k).m19696a(list);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m19687a(int i10, Rect rect) {
        return C5378a.m25801e().m25805a(i10, rect);
    }

    /* JADX INFO: renamed from: a */
    public boolean m19689a(ArrayList<Bundle> arrayList, int i10) {
        return BNMapController.getInstance().setUIViewBound(arrayList, i10);
    }
}
