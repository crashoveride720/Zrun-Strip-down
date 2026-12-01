package com.baidu.navisdk.module.talos;

import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.module.routeresultbase.view.template.InterfaceC5331a;
import com.baidu.navisdk.module.routeresultbase.view.template.bubble.C5332a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.MapItem;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.talos.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5339a {

    /* JADX INFO: renamed from: a */
    private C5332a f26119a;

    /* JADX INFO: renamed from: b */
    private BNDynamicOverlay f26120b;

    /* JADX INFO: renamed from: c */
    private InterfaceC5331a f26121c;

    /* JADX INFO: renamed from: d */
    private boolean f26122d;

    /* JADX INFO: renamed from: e */
    private int f26123e;

    /* JADX INFO: renamed from: f */
    private final ArrayList<Integer> f26124f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private final BNDynamicOverlay.OnClickListener f26125g;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.talos.a$b */
    public static final class b extends AbstractRunnableC7425b {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            ArrayList<Integer> arrayList;
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "removeAllMapData --> curShowBusinessIdList = " + C5339a.this.f26124f);
            }
            try {
                ArrayList arrayList2 = C5339a.this.f26124f;
                C5339a c5339a = C5339a.this;
                synchronized (arrayList2) {
                    arrayList = new ArrayList(c5339a.f26124f);
                    c5339a.f26124f.clear();
                    C20221e0 c20221e0 = C20221e0.f100007a;
                }
                for (Integer num : arrayList) {
                    if (num != null) {
                        BNDynamicOverlay bNDynamicOverlay = C5339a.this.f26120b;
                        bNDynamicOverlay.getClass();
                        bNDynamicOverlay.clear(num.intValue());
                        BNDynamicOverlay bNDynamicOverlay2 = C5339a.this.f26120b;
                        bNDynamicOverlay2.getClass();
                        bNDynamicOverlay2.cancelFocusAll(num.intValue());
                        BNDynamicOverlay bNDynamicOverlay3 = C5339a.this.f26120b;
                        bNDynamicOverlay3.getClass();
                        bNDynamicOverlay3.hideAll(num.intValue());
                    }
                }
                if (C5339a.this.f26122d && C5339a.this.f26123e != 0) {
                    BNDynamicOverlay bNDynamicOverlay4 = C5339a.this.f26120b;
                    bNDynamicOverlay4.getClass();
                    bNDynamicOverlay4.cancelZoom(C5339a.this.f26123e);
                    C5339a.this.f26122d = false;
                    C5339a.this.f26123e = 0;
                }
                C5332a c5332a = C5339a.this.f26119a;
                c5332a.getClass();
                c5332a.m25437a();
            } catch (Exception unused) {
            }
        }
    }

    static {
        new a(null);
    }

    public C5339a() {
        BNDynamicOverlay.OnClickListener onClickListener = new BNDynamicOverlay.OnClickListener() { // from class: com.baidu.navisdk.module.talos.b
            @Override // com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay.OnClickListener
            public final void onClicked(int i10, int i11, String str, MapItem mapItem) {
                C5339a.m25466a(this.f26127a, i10, i11, str, mapItem);
            }
        };
        this.f26125g = onClickListener;
        this.f26119a = new C5332a();
        BNMapController.getInstance();
        this.f26120b = BNMapController.getDynamicOverlay();
        BNMapController.getDynamicOverlay().addClickedListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m25466a(C5339a c5339a, int i10, int i11, String str, MapItem mapItem) {
        if (c5339a.f26121c != null) {
            HashMap map = new HashMap();
            map.put("id", Integer.valueOf(i11));
            map.put(MapItem.KEY_ITEM_SID, str);
            map.put("businessId", Integer.valueOf(i10));
            InterfaceC5331a interfaceC5331a = c5339a.f26121c;
            interfaceC5331a.getClass();
            interfaceC5331a.mo25435a(i10, "map_mg_event", map);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m25475b() {
        BNDynamicOverlay bNDynamicOverlay = this.f26120b;
        if (bNDynamicOverlay != null) {
            bNDynamicOverlay.removeClickedListener(this.f26125g);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m25476c() {
        BNDynamicOverlay bNDynamicOverlay = this.f26120b;
        if (bNDynamicOverlay != null) {
            bNDynamicOverlay.addClickedListener(this.f26125g);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m25477d() {
        C7424a.m39136b(new b("DynamicCard111:ramd"), ErrorCode.ERROR_NO_NETWORK);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.talos.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m25474a(InterfaceC5331a interfaceC5331a) {
        this.f26121c = interfaceC5331a;
    }

    /* JADX INFO: renamed from: a */
    public final void m25473a() {
        m25477d();
    }
}
