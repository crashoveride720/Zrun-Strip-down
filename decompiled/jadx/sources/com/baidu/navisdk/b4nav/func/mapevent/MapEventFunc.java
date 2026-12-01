package com.baidu.navisdk.b4nav.func.mapevent;

import android.os.Bundle;
import android.view.MotionEvent;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.InterfaceC3585b;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.b4nav.C4365b;
import com.baidu.navisdk.b4nav.C4366c;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.map.C7527a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MapEventFunc<R> extends CoreFunc<R> {

    /* JADX INFO: renamed from: m */
    private BNMapObserver f21447m;

    /* JADX INFO: renamed from: n */
    private InterfaceC3585b f21448n;

    /* JADX INFO: renamed from: o */
    private BNDynamicOverlay.OnClickListener f21449o;

    /* JADX INFO: renamed from: p */
    private final BNDynamicOverlay f21450p;

    /* JADX INFO: renamed from: q */
    private final Set<InterfaceC4398a> f21451q;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.mapevent.MapEventFunc$a */
    public class C4394a extends AbstractC4454a {
        public C4394a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) MapEventFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.mapevent.MapEventFunc$b */
    public class C4395b implements BNMapObserver {
        public C4395b() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            EnumC7268i enumC7268i = EnumC7268i.B4NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) MapEventFunc.this).f22318g, "NavMapEvent::update --> type = " + i10 + ", event = " + i11 + ", arg = " + obj);
            }
            if (enumC7268i.m38114b()) {
                ((C4366c) ((Func) MapEventFunc.this).f22320i).mo19473b(((Func) MapEventFunc.this).f22318g, "NavMapEvent", "update", String.valueOf(i10), String.valueOf(i11));
            }
            if (1 == i10) {
                if (i11 == 265) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(((Func) MapEventFunc.this).f22318g, "NavMapEvent::update --> EVENT_CLICKED_POI_BKG_LAYER");
                    }
                    if (obj instanceof MapItem) {
                        MapItem mapItem = (MapItem) obj;
                        Iterator it = MapEventFunc.this.f21451q.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC4398a) it.next()).m19597a(mapItem.mUid, mapItem.mBundleParams);
                        }
                    }
                } else if (i11 == 517) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(((Func) MapEventFunc.this).f22318g, "NavMapEvent::update --> EVENT_CLICKED_THROUGH_NODE_LAYER");
                    }
                    if (obj instanceof Bundle) {
                        Serializable serializable = ((Bundle) obj).getSerializable("item");
                        if (serializable instanceof MapItem) {
                            MapItem mapItem2 = (MapItem) serializable;
                            int i12 = mapItem2.mItemID - 1;
                            Iterator it2 = MapEventFunc.this.f21451q.iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC4398a) it2.next()).m19593a(i12, new C7505c(mapItem2.mLongitudeMc, mapItem2.mLatitudeMc), "", 0);
                            }
                        }
                    }
                } else if (i11 == 520) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(((Func) MapEventFunc.this).f22318g, "NavMapEvent::update --> EVENT_CLICKED_RC_PREDICTION_BUBBLE");
                    }
                    Iterator it3 = MapEventFunc.this.f21451q.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC4398a) it3.next()).m19589a();
                    }
                } else if (i11 == 529) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(((Func) MapEventFunc.this).f22318g, "NavMapEvent::update --> EVENT_CLICKED_DEST_NODE_BUBBLE");
                    }
                    if (obj instanceof MapItem) {
                        String string = ((MapItem) obj).mBundleParams.getString("eta", "");
                        Iterator it4 = MapEventFunc.this.f21451q.iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC4398a) it4.next()).m19596a(string);
                        }
                    }
                } else if (i11 == 514) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(((Func) MapEventFunc.this).f22318g, "NavMapEvent::update --> EVENT_CLICKED_ROUTE");
                    }
                    if (obj instanceof MapItem) {
                        MapItem mapItem3 = (MapItem) obj;
                        C4365b c4365b = ((CoreFunc) MapEventFunc.this).f21398l;
                        if (c4365b != null) {
                            c4365b.m19443d();
                            throw null;
                        }
                        if (mapItem3.mItemID == 0) {
                            C3588e.m15545k().m15568j();
                            return;
                        } else {
                            Iterator it5 = MapEventFunc.this.f21451q.iterator();
                            while (it5.hasNext()) {
                                ((InterfaceC4398a) it5.next()).m19590a(mapItem3.mItemID);
                            }
                        }
                    }
                } else if (i11 != 515) {
                    Iterator it6 = MapEventFunc.this.f21451q.iterator();
                    while (it6.hasNext()) {
                        ((InterfaceC4398a) it6.next()).m19594a(i11, obj);
                    }
                } else {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(((Func) MapEventFunc.this).f22318g, "NavMapEvent::update --> EVENT_CLICKED_ROUTE_UGC_ITEM");
                    }
                    if (obj instanceof MapItem) {
                        MapItem mapItem4 = (MapItem) obj;
                        int i13 = mapItem4.mBzid;
                        boolean z10 = i13 == 999;
                        boolean z11 = i13 == 992;
                        Iterator it7 = MapEventFunc.this.f21451q.iterator();
                        while (it7.hasNext()) {
                            ((InterfaceC4398a) it7.next()).m19598a(mapItem4.mUid, true, mapItem4.mBundleParams, true, z11 || z10, mapItem4.mBzid);
                        }
                    }
                }
            } else if (2 == i10) {
                Iterator it8 = MapEventFunc.this.f21451q.iterator();
                while (it8.hasNext()) {
                    ((InterfaceC4398a) it8.next()).m19592a(i11, obj instanceof MotionEvent ? (MotionEvent) obj : null);
                }
                if (i11 == 517) {
                    EnumC7268i enumC7268i2 = EnumC7268i.B4NAV;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e(((Func) MapEventFunc.this).f22318g, "NavMapEvent::update --> EVENT_LONGPRESS");
                    }
                    if (obj == null) {
                        return;
                    }
                    MotionEvent motionEvent = (MotionEvent) obj;
                    if (motionEvent.getPointerCount() > 1 || motionEvent.getAction() != 0) {
                        return;
                    }
                    int x10 = (int) motionEvent.getX();
                    int y10 = (int) motionEvent.getY();
                    LogUtil.m37974e(((Func) MapEventFunc.this).f22318g, "update: TYPE_GESTURE --> x = " + x10 + ", y = " + y10);
                    C7505c c7505cM15548a = C3588e.m15545k().m15548a(x10, y10);
                    if (c7505cM15548a != null) {
                        Iterator it9 = MapEventFunc.this.f21451q.iterator();
                        while (it9.hasNext()) {
                            ((InterfaceC4398a) it9.next()).m19595a(c7505cM15548a);
                        }
                    }
                }
            }
            if (EnumC7268i.B4NAV.m38114b()) {
                ((C4366c) ((Func) MapEventFunc.this).f22320i).mo19471a(((Func) MapEventFunc.this).f22318g, "NavMapEvent", "update", String.valueOf(i10), String.valueOf(i11));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.mapevent.MapEventFunc$c */
    public class C4396c implements InterfaceC3585b {
        public C4396c(MapEventFunc mapEventFunc) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.mapevent.MapEventFunc$d */
    public class C4397d implements BNDynamicOverlay.OnClickListener {
        public C4397d() {
        }

        @Override // com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay.OnClickListener
        public void onClicked(int i10, int i11, String str, MapItem mapItem) {
            EnumC7268i enumC7268i = EnumC7268i.B4NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) MapEventFunc.this).f22318g, "DynamicOverlay::onClicked --> key = " + i10 + ", id = " + i11 + ", sid = " + str);
            }
            if (enumC7268i.m38114b()) {
                ((C4366c) ((Func) MapEventFunc.this).f22320i).mo19473b(((Func) MapEventFunc.this).f22318g, "DynamicOverlay", "onClicked");
            }
            if (i10 != 100) {
                Iterator it = MapEventFunc.this.f21451q.iterator();
                while (it.hasNext()) {
                    ((InterfaceC4398a) it.next()).m19591a(i10, i11, str, mapItem);
                }
            } else {
                int i12 = mapItem.mItemID - 1;
                Iterator it2 = MapEventFunc.this.f21451q.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC4398a) it2.next()).m19593a(i12, new C7505c(mapItem.mLongitudeMc, mapItem.mLatitudeMc), mapItem.mItemSID, 1);
                }
            }
            if (EnumC7268i.B4NAV.m38114b()) {
                ((C4366c) ((Func) MapEventFunc.this).f22320i).mo19471a(((Func) MapEventFunc.this).f22318g, "DynamicOverlay", "onClicked");
            }
        }
    }

    /* JADX INFO: renamed from: A */
    private void m19558A() {
        BNDynamicOverlay.OnClickListener onClickListener = this.f21449o;
        if (onClickListener != null) {
            this.f21450p.addClickedListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m19559B() {
        this.f21447m = null;
        this.f21448n = null;
    }

    /* JADX INFO: renamed from: C */
    private void m19560C() {
        C7527a.m39924c().m39932b(this.f21447m);
    }

    /* JADX INFO: renamed from: D */
    private void m19561D() {
        C3584a.m15515h().m15531g();
    }

    /* JADX INFO: renamed from: E */
    private void m19562E() {
        BNDynamicOverlay.OnClickListener onClickListener = this.f21449o;
        if (onClickListener != null) {
            this.f21450p.removeClickedListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m19584v() {
        m19587y();
        m19586x();
        m19585w();
    }

    /* JADX INFO: renamed from: w */
    private void m19585w() {
        this.f21449o = new C4397d();
    }

    /* JADX INFO: renamed from: x */
    private void m19586x() {
        this.f21448n = new C4396c(this);
    }

    /* JADX INFO: renamed from: y */
    private void m19587y() {
        this.f21447m = new C4395b();
    }

    /* JADX INFO: renamed from: z */
    private void m19588z() {
        if (this.f21448n == null || !C4820j.m21710e()) {
            return;
        }
        C3584a.m15515h().m15520a(this.f21448n);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19584v();
        m19480a(1002, new C4394a());
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f21451q.clear();
        m19559B();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
        m19561D();
        m19560C();
        m19562E();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        m19588z();
        m19558A();
        this.f21398l.m19456p();
        throw null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "MapEventFunc";
    }
}
