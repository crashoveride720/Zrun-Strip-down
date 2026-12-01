package com.baidu.navisdk.b4nav.func.maplayer;

import android.graphics.Rect;
import androidx.lifecycle.AbstractC1035j;
import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.navisdk.b4nav.C4366c;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.func.maplayer.C4408b;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.locationshare.InterfaceC4706a;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MapLayerFunc<R extends C4408b> extends CoreFunc<R> {

    /* JADX INFO: renamed from: m */
    protected InterfaceC4407a f21455m;

    /* JADX INFO: renamed from: n */
    private final AbstractRunnableC7425b f21456n;

    /* JADX INFO: renamed from: o */
    private final AbstractRunnableC7425b f21457o;

    /* JADX INFO: renamed from: p */
    private AbstractRunnableC7425b f21458p;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.maplayer.MapLayerFunc$a */
    public class C4399a extends AbstractC4456c {
        public C4399a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            return ((Func) MapLayerFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.maplayer.MapLayerFunc$b */
    public class C4400b extends AbstractC4456c {
        public C4400b() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            return ((Func) MapLayerFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.maplayer.MapLayerFunc$c */
    public class C4401c extends AbstractC4456c {
        public C4401c() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            return ((Func) MapLayerFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.maplayer.MapLayerFunc$d */
    public class C4402d extends AbstractC4456c {
        public C4402d() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            return ((Func) MapLayerFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.maplayer.MapLayerFunc$e */
    public class C4403e extends AbstractC4456c {
        public C4403e() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            return ((Func) MapLayerFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.maplayer.MapLayerFunc$f */
    public class C4404f extends AbstractC4456c {
        public C4404f() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            return ((Func) MapLayerFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.maplayer.MapLayerFunc$g */
    public class C4405g extends AbstractC4456c {
        public C4405g() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            return ((Func) MapLayerFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.maplayer.MapLayerFunc$h */
    public class C4406h extends AbstractC4456c {
        public C4406h() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            return ((Func) MapLayerFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: A */
    private void m19599A() {
        C7424a.m39130a(this.f21458p);
    }

    /* JADX INFO: renamed from: a */
    private Rect m19600a(Rect rect) {
        Rect rect2 = new Rect();
        if (rect != null) {
            rect2.left = rect.left;
            rect2.right = ((C4366c) this.f22320i).m19476m() - rect.right;
            rect2.top = rect.top;
            rect2.bottom = ((C4366c) this.f22320i).m19475l() - rect.bottom;
        }
        return rect2;
    }

    /* JADX INFO: renamed from: w */
    private void m19609w() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, "clearMapRouteLayer!!!");
        }
        InterfaceC4407a interfaceC4407a = this.f21455m;
        if (interfaceC4407a == null) {
            return;
        }
        interfaceC4407a.m19617a();
    }

    /* JADX INFO: renamed from: x */
    private void m19610x() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, "hideNavRouteLayer!!!");
        }
        BNMapController.getInstance().showCarResultLayer(false);
    }

    /* JADX INFO: renamed from: y */
    private void m19611y() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, "showMapRouteLayer!!!");
        }
        InterfaceC4407a interfaceC4407a = this.f21455m;
        if (interfaceC4407a == null) {
            return;
        }
        interfaceC4407a.m19618a(m19600a(((C4408b) this.f21397k).m19620b()), true);
    }

    /* JADX INFO: renamed from: z */
    private void m19612z() {
        boolean zM5305b = getLifecycle().mo5294b().m5305b(AbstractC1035j.b.STARTED);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, "showNavRouteLayer --> isPageExist = " + zM5305b);
        }
        if (zM5305b) {
            BNMapController.getInstance().showCarResultLayer(true);
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: c */
    public void mo19500c(boolean z10) {
        super.mo19500c(z10);
        if (this.f21455m != null) {
            this.f21398l.m19456p();
            throw null;
        }
        if (C5098a.m23421a()) {
            BNRouteGuider.getInstance().setFullViewState(false);
        }
        C7424a.m39130a(this.f21457o);
        InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
        if (interfaceC4706aM21159i != null) {
            interfaceC4706aM21159i.m21238g();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m19613d(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, "setMapRouteLayerVisible --> visible = " + z10);
        }
        m19609w();
        if (z10) {
            m19611y();
        }
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        InterfaceC4407a interfaceC4407a = this.f21455m;
        if (interfaceC4407a != null) {
            interfaceC4407a.m19619a(false);
        }
        if (C5098a.m23421a() && !((C4366c) this.f22320i).m19479p()) {
            m19614e(false);
        }
        m19613d(false);
        C7424a.m39130a(this.f21456n);
        this.f21455m = null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        this.f21398l.m19456p();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        C7424a.m39130a(this.f21456n);
        m19599A();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "MapLayerFunc";
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: n */
    public void mo19501n() {
        super.mo19501n();
        BNRouteGuider.getInstance().setFullViewState(true);
        C7424a.m39137c(this.f21457o);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: p */
    public void mo19544p() {
        super.mo19544p();
        this.f21398l.m19454n();
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public void m19615v() {
        m19482a(1000, new C4400b());
        m19482a(1002, new C4401c());
        m19482a(1003, new C4402d());
        m19482a(1014, new C4403e());
        m19482a(4001, new C4404f());
        m19482a(Constant.RESULT_CODE_4007, new C4405g());
        m19482a(4012, new C4406h());
        m19482a(4002, new C4399a());
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f21455m = (InterfaceC4407a) ((C4366c) this.f22320i).mo20778a(InterfaceC4407a.class);
        m19615v();
    }

    /* JADX INFO: renamed from: e */
    public void m19614e(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, "setNavRouteLayerVisible --> visible = " + z10);
        }
        if (z10) {
            m19612z();
        } else {
            m19610x();
        }
    }
}
