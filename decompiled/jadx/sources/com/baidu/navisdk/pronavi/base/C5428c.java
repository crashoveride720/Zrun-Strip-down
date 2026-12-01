package com.baidu.navisdk.pronavi.base;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.context.support.service.InterfaceC4638a;
import com.baidu.navisdk.framework.data.C4668a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.module.pronavi.msg.C5257a;
import com.baidu.navisdk.module.pronavi.msg.InterfaceC5258b;
import com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pageframe.store.data.C5404c;
import com.baidu.navisdk.pageframe.store.p134i.InterfaceC5406b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.icar.p140ui.buttoncollect.dynamic.C5634a;
import com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a;
import com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5788c;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b;
import com.baidu.navisdk.pronavi.state.AbstractC5945b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.viewangle.InterfaceC6382a;
import com.baidu.navisdk.util.common.C7263f0;
import com.baidu.navisdk.util.common.C7298x;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.p168i.InterfaceC7346a;
import com.baidu.nplatform.comapi.map.InterfaceC7543h;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.base.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5428c extends AbstractC5945b {

    /* JADX INFO: renamed from: i */
    private C5252h f26473i;

    /* JADX INFO: renamed from: j */
    private InterfaceC5788c f26474j;

    /* JADX INFO: renamed from: k */
    private Activity f26475k;

    /* JADX INFO: renamed from: l */
    private InterfaceC7030a f26476l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC4704l f26477m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC5258b f26478n;

    /* JADX INFO: renamed from: o */
    private int f26479o;

    /* JADX INFO: renamed from: p */
    private int f26480p;

    /* JADX INFO: renamed from: q */
    private int f26481q;

    /* JADX INFO: renamed from: r */
    private int f26482r;

    /* JADX INFO: renamed from: s */
    private boolean f26483s;

    /* JADX INFO: renamed from: t */
    private final HashMap<Class<?>, Class<?>> f26484t;

    /* JADX INFO: renamed from: u */
    private InterfaceC6638b f26485u;

    /* JADX INFO: renamed from: v */
    protected InterfaceC5786a f26486v;

    /* JADX INFO: renamed from: w */
    private InterfaceC7543h f26487w;

    /* JADX INFO: renamed from: x */
    private InterfaceC6382a f26488x;

    /* JADX INFO: renamed from: y */
    private InterfaceC7346a f26489y;

    public C5428c(Activity activity, String str, C4668a c4668a, InterfaceC5406b interfaceC5406b, RGBaseLogicFrame rGBaseLogicFrame, C5252h c5252h, InterfaceC7030a interfaceC7030a) {
        super(activity, str, c4668a, interfaceC5406b, rGBaseLogicFrame);
        this.f26478n = new C5257a(80);
        this.f26483s = false;
        this.f26484t = new HashMap<>(4);
        this.f26473i = c5252h;
        this.f26475k = activity;
        this.f26476l = interfaceC7030a;
        this.f26477m = C4678c.m21147p().m21161k();
        C6378a c6378a = C6378a.f29433a;
        m26188a(c6378a.m31089a(), c6378a.m31095b());
        m26187L();
        boolean zM31110k = c6378a.m31110k();
        this.f26483s = zM31110k;
        if (zM31110k) {
            m26179D();
        }
    }

    /* JADX INFO: renamed from: A */
    public InterfaceC6638b m26176A() {
        return this.f26485u;
    }

    /* JADX INFO: renamed from: B */
    public View m26177B() {
        return C6828x.m34987a().m35159F();
    }

    /* JADX INFO: renamed from: C */
    public int m26178C() {
        C5252h c5252h = this.f26473i;
        if (c5252h != null) {
            return c5252h.m24975g();
        }
        return 1;
    }

    /* JADX INFO: renamed from: D */
    public void m26179D() {
        m26192a(C6085b.class, C5634a.class);
    }

    /* JADX INFO: renamed from: E */
    public boolean m26180E() {
        return C7050b.m37609q();
    }

    /* JADX INFO: renamed from: F */
    public boolean m26181F() {
        return C4627a.m20760i().m20768c();
    }

    /* JADX INFO: renamed from: G */
    public boolean m26182G() {
        return this.f26483s;
    }

    /* JADX INFO: renamed from: H */
    public boolean m26183H() {
        return C6813d.m34556K().m34633l();
    }

    /* JADX INFO: renamed from: I */
    public boolean m26184I() {
        return 2 == C5232a.f25532j;
    }

    /* JADX INFO: renamed from: J */
    public boolean m26185J() {
        C5252h c5252h = this.f26473i;
        return c5252h != null && c5252h.m24982n();
    }

    /* JADX INFO: renamed from: K */
    public boolean m26186K() {
        return mo26199o() == 1;
    }

    /* JADX INFO: renamed from: L */
    public void m26187L() {
    }

    /* JADX INFO: renamed from: a */
    public void m26192a(Class<?> cls, Class<?> cls2) {
        if (!EnumC7268i.PRO_NAV.m38120d() || cls.isAssignableFrom(cls2)) {
            this.f26484t.put(cls, cls2);
        } else {
            C3552j.m15396a("phoneVMClass not iCarVMClass parent class");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m26193b(InterfaceC5259c interfaceC5259c) {
        InterfaceC5258b interfaceC5258b = this.f26478n;
        if (interfaceC5258b == null || interfaceC5259c == null) {
            return;
        }
        interfaceC5258b.mo25021a(interfaceC5259c);
    }

    /* JADX INFO: renamed from: c */
    public boolean m26194c(String... strArr) {
        if (strArr == null) {
            return false;
        }
        String strM26197m = m26197m();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(getClass().getName(), "isCurrentState: " + strM26197m);
        }
        if (TextUtils.isEmpty(strM26197m)) {
            return false;
        }
        for (String str : strArr) {
            if (strM26197m.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m26196d(String... strArr) {
        if (strArr == null) {
            return false;
        }
        String strM26198n = m26198n();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(getClass().getName(), "isCurrentGlassState: " + strM26198n);
        }
        if (TextUtils.isEmpty(strM26198n)) {
            return false;
        }
        for (String str : strArr) {
            if (strM26198n.equals(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.navisdk.context.business.C4630a
    /* JADX INFO: renamed from: e */
    public Activity mo20781e() {
        return this.f26475k;
    }

    @Override // com.baidu.navisdk.context.business.C4630a
    /* JADX INFO: renamed from: i */
    public InterfaceC4638a mo20785i() {
        return this.f26474j;
    }

    /* JADX INFO: renamed from: m */
    public String m26197m() {
        return this.f26486v.getCurrentState();
    }

    /* JADX INFO: renamed from: n */
    public String m26198n() {
        return this.f26486v.getCurrentGlassState();
    }

    /* JADX INFO: renamed from: o */
    public int mo26199o() {
        return C6828x.m34987a().m35144A();
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC5786a m26200p() {
        return this.f26486v;
    }

    /* JADX INFO: renamed from: q */
    public int m26201q() {
        return this.f26481q;
    }

    /* JADX INFO: renamed from: r */
    public int m26202r() {
        return this.f26482r;
    }

    /* JADX INFO: renamed from: s */
    public InterfaceC5258b m26203s() {
        return this.f26478n;
    }

    /* JADX INFO: renamed from: t */
    public C4723c m26204t() {
        return C7050b.m37602j();
    }

    /* JADX INFO: renamed from: u */
    public InterfaceC7543h m26205u() {
        return this.f26487w;
    }

    /* JADX INFO: renamed from: v */
    public C5252h m26206v() {
        return this.f26473i;
    }

    /* JADX INFO: renamed from: w */
    public InterfaceC6382a m26207w() {
        return this.f26488x;
    }

    /* JADX INFO: renamed from: x */
    public InterfaceC4704l m26208x() {
        return this.f26477m;
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC7346a m26209y() {
        return this.f26489y;
    }

    /* JADX INFO: renamed from: z */
    public InterfaceC7030a m26210z() {
        return this.f26476l;
    }

    @Override // com.baidu.navisdk.context.C4632d, com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: b */
    public C7263f0 mo20775b() {
        return super.mo20775b();
    }

    @Override // com.baidu.navisdk.context.business.C4630a
    /* JADX INFO: renamed from: a */
    public <T> T mo20778a(Class<T> cls) {
        if (mo20785i() == null) {
            return null;
        }
        return (T) mo20785i().getService(cls);
    }

    @Override // com.baidu.navisdk.context.business.C4630a, com.baidu.navisdk.context.C4632d, com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: a */
    public Context mo20774a() {
        Activity activity = this.f26475k;
        if (activity == null) {
            return super.mo20774a();
        }
        return activity.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public void m26189a(InterfaceC5259c interfaceC5259c) {
        InterfaceC5258b interfaceC5258b = this.f26478n;
        if (interfaceC5258b == null || interfaceC5259c == null) {
            return;
        }
        interfaceC5258b.mo25023b(interfaceC5259c);
    }

    /* JADX INFO: renamed from: a */
    public void m26191a(InterfaceC7030a interfaceC7030a) {
        this.f26476l = interfaceC7030a;
    }

    /* JADX INFO: renamed from: a */
    public void m26188a(int i10, int i11) {
        this.f26479o = i10;
        this.f26480p = i11;
        this.f26481q = i10 / 2;
        this.f26482r = i11 / 2;
    }

    /* JADX INFO: renamed from: a */
    public void m26190a(InterfaceC6638b interfaceC6638b, InterfaceC5786a interfaceC5786a, InterfaceC7543h interfaceC7543h, InterfaceC6382a interfaceC6382a, InterfaceC7346a interfaceC7346a) {
        this.f26485u = interfaceC6638b;
        this.f26486v = interfaceC5786a;
        this.f26487w = interfaceC7543h;
        this.f26488x = interfaceC6382a;
        this.f26489y = interfaceC7346a;
    }

    @Override // com.baidu.navisdk.uiframe.framework.C7246a, com.baidu.navisdk.context.business.C4630a, com.baidu.navisdk.context.C4632d
    /* JADX INFO: renamed from: d */
    public void mo19461d() {
        super.mo19461d();
        this.f26475k = null;
        this.f26474j = null;
        this.f26473i = null;
        this.f26478n.mo25019a();
        C7298x.m38323b(this);
    }

    /* JADX INFO: renamed from: d */
    public <T extends C5404c> Class<T> m26195d(Class<T> cls) {
        Class<T> cls2;
        return (!this.f26483s || (cls2 = (Class) this.f26484t.get(cls)) == null) ? cls : cls2;
    }
}
