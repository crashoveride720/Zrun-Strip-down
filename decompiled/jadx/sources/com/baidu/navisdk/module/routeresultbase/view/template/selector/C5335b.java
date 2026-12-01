package com.baidu.navisdk.module.routeresultbase.view.template.selector;

import com.baidu.baidunavis.maplayer.InterfaceC3592i;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.module.routeresultbase.view.template.InterfaceC5331a;
import com.baidu.navisdk.module.routeresultbase.view.template.bubble.C5332a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.platform.comapi.map.OverlayItem;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.template.selector.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5335b {

    /* JADX INFO: renamed from: a */
    private int f26112a;

    /* JADX INFO: renamed from: b */
    private final C5332a f26113b;

    /* JADX INFO: renamed from: c */
    private final BNDynamicOverlay f26114c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5331a f26115d;

    /* JADX INFO: renamed from: e */
    BNDynamicOverlay.OnClickListener f26116e;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.template.selector.b$b */
    public class b implements BNDynamicOverlay.OnClickListener {
        public b() {
        }

        @Override // com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay.OnClickListener
        public void onClicked(int i10, int i11, String str, MapItem mapItem) {
            if (C5335b.this.f26115d == null || i10 != C5335b.this.f26112a) {
                return;
            }
            HashMap map = new HashMap();
            map.put("mgDataId", Integer.valueOf(i11));
            C5335b.this.f26115d.mo25435a(i10, "idss_click_mgdata_id", map);
        }
    }

    static {
        new HashMap();
    }

    public C5335b() {
        new ArrayList();
        new a();
        this.f26116e = new b();
        this.f26113b = new C5332a();
        BNMapController.getInstance();
        this.f26114c = BNMapController.getDynamicOverlay();
        BNMapController.getDynamicOverlay().addClickedListener(this.f26116e);
    }

    /* JADX INFO: renamed from: a */
    public void m25461a() {
        BNDynamicOverlay bNDynamicOverlay = this.f26114c;
        if (bNDynamicOverlay != null) {
            bNDynamicOverlay.removeClickedListener(this.f26116e);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25463b() {
        BNDynamicOverlay bNDynamicOverlay = this.f26114c;
        if (bNDynamicOverlay != null) {
            bNDynamicOverlay.addClickedListener(this.f26116e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25462a(InterfaceC5331a interfaceC5331a) {
        this.f26115d = interfaceC5331a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.template.selector.b$a */
    public class a implements InterfaceC3592i {
        public a() {
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15576a(int i10, int i11, C7505c c7505c) {
            OverlayItem overlayItemM25436a = C5335b.this.f26113b.m25436a(i10);
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("DynamicCard111", "onTap " + i10);
                enumC7268i.m38122e("DynamicCard111", overlayItemM25436a.toString());
            }
            if (overlayItemM25436a == null || overlayItemM25436a.getSnippet() == null || C5335b.this.f26115d == null) {
                return false;
            }
            HashMap map = new HashMap();
            map.put("bubbleId", overlayItemM25436a.getSnippet());
            C5335b.this.f26115d.mo25435a(-1, "idss_click_bubble_id", map);
            return false;
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15577a(C7505c c7505c) {
            return false;
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15575a(int i10) {
            return false;
        }
    }
}
