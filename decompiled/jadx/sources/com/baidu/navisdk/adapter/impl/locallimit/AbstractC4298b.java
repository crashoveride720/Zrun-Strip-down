package com.baidu.navisdk.adapter.impl.locallimit;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.entity.p068pb.Cars;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4299a;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4300b;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4301c;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4302d;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4303e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.pbprocess.C5408a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.platform.comapi.map.LocalLimitMapOverlay;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4298b implements InterfaceC4297a {

    /* JADX INFO: renamed from: a */
    private LocalLimitMapOverlay f21173a;

    /* JADX INFO: renamed from: b */
    private final AbstractC4307d f21174b;

    /* JADX INFO: renamed from: c */
    private final Object f21175c = new Object();

    /* JADX INFO: renamed from: d */
    AbstractC7421f f21176d = new b("CarNavi-autoHideLocalLimit", null);

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.b$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21177a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f21178b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f21179c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f21180d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, int i10, int i11, String str3, String str4) {
            super(str, str2);
            this.f21177a = i10;
            this.f21178b = i11;
            this.f21179c = str3;
            this.f21180d = str4;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            AbstractC4298b.this.m19047b(this.f21177a, this.f21178b, this.f21179c, this.f21180d);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.b$b */
    public class b extends AbstractC7421f<String, String> {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            LogUtil.m37974e(AbstractCallableC7422g.TAG, "mAutoHideTask start");
            AbstractC4298b.this.mo19042b();
            return null;
        }
    }

    public AbstractC4298b(AbstractC4307d abstractC4307d) {
        this.f21174b = abstractC4307d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m19047b(int i10, int i11, String str, String str2) {
        int i12;
        List<String> list;
        List<C4300b> listM19081i;
        C4308e c4308e = new C4308e();
        if (i10 == 0) {
            if (C5408a.m25975a() == null) {
                LogUtil.m37974e("NavBaseLocalLimitController", "requestLayerData getCars is null");
                return;
            }
            if (this.f21174b.f21201b[0] == null) {
                m19044a(C5408a.m25975a());
            }
            int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
            i12 = selectRouteIdx >= 0 ? selectRouteIdx : 0;
            C4309f c4309f = this.f21174b.f21201b[i12];
            if (c4309f == null) {
                LogUtil.m37974e("NavBaseLocalLimitController", "requestLayerData, item is null,idx:" + i12);
                return;
            }
            List<String> list2 = c4309f.f21215b;
            if ((list2 == null || list2.size() == 0) && ((list = c4309f.f21214a) == null || list.size() == 0)) {
                LogUtil.m37974e("NavBaseLocalLimitController", "requestLayerData hit avoid is null");
                return;
            }
            if (c4309f.f21216c == null) {
                boolean zM19084a = c4309f.m19084a();
                AbstractC4307d abstractC4307d = this.f21174b;
                if (zM19084a) {
                    c4309f.f21216c = abstractC4307d.m19067a(c4309f.f21215b);
                } else {
                    c4309f.f21216c = abstractC4307d.m19067a(c4309f.f21214a);
                }
            } else {
                LogUtil.m37974e("NavBaseLocalLimitController", "requestLayerData has mFirstHitCarRules");
            }
            c4308e.f21213c = c4309f;
            c4308e.f21212b = i10;
            c4308e.f21211a = i12;
            m19051a(c4308e);
            return;
        }
        if (i10 == 1) {
            if (C5408a.m25975a() == null) {
                LogUtil.m37974e("NavBaseLocalLimitController", "requestLayerData getCars is null");
                return;
            }
            if (this.f21174b.f21201b[0] == null) {
                m19044a(C5408a.m25975a());
            }
            int selectRouteIdx2 = JNIGuidanceControl.getInstance().getSelectRouteIdx();
            i12 = selectRouteIdx2 >= 0 ? selectRouteIdx2 : 0;
            AbstractC4307d abstractC4307d2 = this.f21174b;
            C4309f c4309f2 = abstractC4307d2.f21201b[i12];
            if (i11 == 0) {
                c4309f2.f21217d = abstractC4307d2.m19069a(c4309f2.f21215b, c4309f2.f21214a, i12);
            } else if (1 == i11) {
                C4301c c4301cM19066a = abstractC4307d2.m19066a(str, i12);
                if (!c4301cM19066a.f21190d.isEmpty()) {
                    c4309f2.f21218e.put(str, c4301cM19066a);
                }
            }
            c4308e.f21212b = i10;
            c4308e.f21211a = i12;
            C4751a.m21395a().m21403a(c4308e);
            return;
        }
        if (i10 == 2) {
            if (i11 == 0) {
                if (this.f21174b.f21202c.size() == 0 && (listM19081i = this.f21174b.m19081i()) != null) {
                    this.f21174b.f21202c.addAll(listM19081i);
                }
            } else if (1 == i11) {
                String strM19078f = this.f21174b.m19078f();
                if (this.f21174b.m19080h() != null && !strM19078f.equals(this.f21174b.m19080h())) {
                    this.f21174b.f21203d.clear();
                }
                this.f21174b.m19076d(strM19078f);
                C4301c c4301c = this.f21174b.f21203d.get(str);
                if (c4301c == null || c4301c.f21190d.size() == 0) {
                    this.f21174b.f21203d.put(str, this.f21174b.m19065a(str));
                }
            }
            c4308e.f21212b = i10;
            C4751a.m21395a().m21403a(c4308e);
            return;
        }
        if (i10 == 3) {
            m19048c(i10, i11, str, str2);
            return;
        }
        if (i10 != 4) {
            return;
        }
        AbstractC4307d abstractC4307d3 = this.f21174b;
        C4299a c4299a = abstractC4307d3.f21200a;
        if (i11 == 0) {
            List<C4303e> listM19073c = abstractC4307d3.m19073c(str2);
            c4299a.f21184b = listM19073c;
            if (listM19073c.isEmpty() && LogUtil.LOGGABLE) {
                LogUtil.m37974e("NavBaseLocalLimitController", "PAGE_CUSTOM cityList is null");
            }
        } else {
            C4301c c4301cM19071b = abstractC4307d3.m19071b(str);
            if (!c4301cM19071b.f21190d.isEmpty()) {
                c4299a.f21185c.put(str, c4301cM19071b);
            }
        }
        c4308e.f21212b = i10;
        C4751a.m21395a().m21403a(c4308e);
    }

    /* JADX INFO: renamed from: c */
    private void m19048c(int i10, int i11, String str, String str2) {
        C4308e c4308e = new C4308e();
        if (TextUtils.isEmpty(str2)) {
            LogUtil.m37974e("NavBaseLocalLimitController", "requestLayerData interveneId is empty");
            return;
        }
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        if (selectRouteIdx < 0) {
            selectRouteIdx = 0;
        }
        C4309f c4309f = new C4309f();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        c4309f.f21216c = this.f21174b.m19067a(arrayList);
        c4308e.f21213c = c4309f;
        c4308e.f21212b = i10;
        c4308e.f21211a = selectRouteIdx;
        C4751a.m21395a().m21403a(c4308e);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:38:0x0103  */
    /* JADX INFO: renamed from: a */
    public boolean m19052a(int i10, List<C4302d> list) {
        if (list == null || list.size() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        long jMin = Long.MAX_VALUE;
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MIN_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (C4302d c4302d : list) {
            String str = c4302d.f21195e.f21196a;
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(Base64.decode(str, 0));
                jMax2 = Math.max(jMax2, c4302d.f21191a);
                jMax = Math.max(jMax, c4302d.f21192b);
                jMin = Math.min(jMin, c4302d.f21193c);
                jMin2 = Math.min(jMin2, c4302d.f21194d);
            } else if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NavBaseLocalLimitController", "geom is null");
            }
        }
        if (arrayList.size() == 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NavBaseLocalLimitController", "byteList size is 0");
            }
            return false;
        }
        if (this.f21173a == null) {
            LocalLimitMapOverlay localLimitMapOverlay = (LocalLimitMapOverlay) C3584a.m15515h().m15518a(LocalLimitMapOverlay.class);
            this.f21173a = localLimitMapOverlay;
            if (localLimitMapOverlay == null) {
                this.f21173a = new LocalLimitMapOverlay(C3584a.m15515h().m15524b().getController().getBaseMap());
                C3584a.m15515h().m15524b().addOverlay(this.f21173a);
            }
        }
        this.f21173a.setLimitList(arrayList);
        C7504b c7504bM34422b = C6803d.m34416j().m34422b();
        this.f21173a.setLevel(c7504bM34422b.f36056a);
        long j10 = jMin;
        this.f21173a.setX(c7504bM34422b.f36059d);
        this.f21173a.setY(c7504bM34422b.f36060e);
        this.f21173a.setScene(5);
        this.f21173a.setIsAccShow(true);
        this.f21173a.SetOverlayShow(true);
        this.f21173a.UpdateOverlay();
        if (i10 == 0) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21176d, false);
        } else if (i10 == 1 || i10 == 2) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21176d, false);
            m19043a(jMax2, jMax, j10, jMin2);
        } else if (i10 == 3) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21176d, false);
        } else if (i10 == 4) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21176d, false);
            m19043a(jMax2, jMax, j10, jMin2);
        }
        LogUtil.m37974e("NavBaseLocalLimitController", "showLayer list update Layer end");
        return true;
    }

    @Override // com.baidu.navisdk.adapter.impl.locallimit.InterfaceC4297a
    /* JADX INFO: renamed from: a */
    public void mo19041a(int i10) {
        LogUtil.m37974e("NavBaseLocalLimitController", "clearLayerData type:" + i10);
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                this.f21174b.m19070a();
                return;
            } else if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                this.f21174b.m19072b();
                return;
            }
        }
        this.f21174b.m19074c();
    }

    /* JADX INFO: renamed from: a */
    public void m19051a(C4308e c4308e) {
        C4309f c4309f;
        LogUtil.m37974e("NavBaseLocalLimitController", "handleEvent");
        if (c4308e.f21212b == 3) {
            c4309f = c4308e.f21213c;
        } else {
            c4309f = this.f21174b.f21201b[c4308e.f21211a];
        }
        if (c4309f == null) {
            LogUtil.m37974e("NavBaseLocalLimitController", "handleEvent fail 1");
            return;
        }
        if (c4309f != c4308e.f21213c) {
            LogUtil.m37974e("NavBaseLocalLimitController", "handleEvent fail 2");
        }
        C4301c c4301c = c4309f.f21216c;
        if (c4301c != null && c4301c.f21190d.size() > 0) {
            m19052a(c4308e.f21212b, c4309f.f21216c.f21190d);
        } else {
            LogUtil.m37974e("NavBaseLocalLimitController", "handleEvent fail 3");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19044a(Cars cars) {
        if (cars != null && cars.hasContent()) {
            AbstractC4307d abstractC4307d = this.f21174b;
            abstractC4307d.m19074c();
            List<String> avoidCarRulesList = cars.getContent().getAvoidCarRulesList();
            int routesCount = cars.getContent().getRoutesCount();
            for (int i10 = 0; i10 < routesCount; i10++) {
                C4309f c4309f = new C4309f();
                c4309f.f21215b = cars.getContent().getRoutes(i10).getHitCarRulesList();
                c4309f.f21214a = avoidCarRulesList;
                abstractC4307d.f21201b[i10] = c4309f;
                LogUtil.m37974e("NavBaseLocalLimitController", "mHitCarRuleIds:" + c4309f.f21215b.size());
                LogUtil.m37974e("NavBaseLocalLimitController", "mAvoidCarRuleIds:" + c4309f.f21214a.size());
            }
        }
    }

    @Override // com.baidu.navisdk.adapter.impl.locallimit.InterfaceC4297a
    /* JADX INFO: renamed from: a */
    public void mo19040a() {
        m19046b(0);
    }

    /* JADX INFO: renamed from: a */
    public void m19049a(int i10, int i11, String str) {
        m19050a(i10, i11, str, "");
    }

    /* JADX INFO: renamed from: a */
    public void m19050a(int i10, int i11, String str, String str2) {
        LogUtil.m37974e("NavBaseLocalLimitController", "requestLayerData type:" + i10);
        C7418c.m39119a().mo39126c(new a("NavLocalLimitController", null, i10, i11, str, str2), new C7420e(99, 0));
    }

    /* JADX INFO: renamed from: a */
    private void m19043a(long j10, long j11, long j12, long j13) {
        long j14 = j10 / 100;
        long j15 = j11 / 100;
        long j16 = j12 / 100;
        long j17 = j13 / 100;
        Bundle bundle = new Bundle();
        bundle.putLong("left", j14);
        bundle.putLong("right", j16);
        bundle.putLong("top", j15);
        bundle.putLong("bottom", j17);
        Rect rect = new Rect(0, ScreenUtil.getInstance().getHeightPixels(), ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().dip2px(300));
        float fGetZoomToBound = BNMapController.getInstance().GetZoomToBound(bundle, rect.right - rect.left, rect.top - rect.bottom) - 0.35f;
        float f10 = (j14 + j16) / 2;
        float f11 = (j15 + j17) / 2;
        float heightPixels = ((rect.top + rect.bottom) - ScreenUtil.getInstance().getHeightPixels()) / 2;
        float widthPixels = ((rect.right + rect.left) - ScreenUtil.getInstance().getWidthPixels()) / 2;
        C7504b mapStatus = BNMapController.getInstance().getMapStatus();
        if (mapStatus == null) {
            LogUtil.m37974e("NavBaseLocalLimitController", "updateMapView fail st is null");
            return;
        }
        mapStatus.f36065j = (long) heightPixels;
        mapStatus.f36064i = (long) widthPixels;
        mapStatus.f36059d = (int) f10;
        mapStatus.f36060e = (int) f11;
        mapStatus.f36056a = fGetZoomToBound;
        mapStatus.f36057b = LlmConfig.TEMPERATURE_MIN;
        mapStatus.f36058c = 0;
        BNMapController.getInstance().setCarLogoOffsetXY((int) mapStatus.f36064i, (int) mapStatus.f36065j, false);
        BNMapController.getInstance().setMapStatus(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationAll, 300);
    }

    /* JADX INFO: renamed from: b */
    private void m19046b(int i10) {
        List<String> list;
        List<String> list2;
        if (C5408a.m25975a() == null) {
            LogUtil.m37974e("NavBaseLocalLimitController", "requestLayerData getCars is null");
            return;
        }
        if (this.f21174b.f21201b[0] != null) {
            int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
            C4309f c4309f = this.f21174b.f21201b[selectRouteIdx >= 0 ? selectRouteIdx : 0];
            if (c4309f == null || (((list = c4309f.f21215b) == null || list.size() == 0) && ((list2 = c4309f.f21214a) == null || list2.size() == 0))) {
                LogUtil.m37974e("NavBaseLocalLimitController", "requestLayerData hit avoid is null");
                return;
            }
        }
        m19049a(i10, -1, "0");
    }

    @Override // com.baidu.navisdk.adapter.impl.locallimit.InterfaceC4297a
    /* JADX INFO: renamed from: b */
    public void mo19042b() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21176d, false);
        if (this.f21173a == null) {
            return;
        }
        LogUtil.m37974e("NavBaseLocalLimitController", "clearLayer");
        synchronized (this.f21175c) {
            try {
                LocalLimitMapOverlay localLimitMapOverlay = this.f21173a;
                if (localLimitMapOverlay != null) {
                    localLimitMapOverlay.setRouteExtData(new byte[]{0});
                    this.f21173a.clear();
                    this.f21173a.UpdateOverlay();
                    this.f21173a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
