package com.baidu.nplatform.comapi.map.gesture;

import android.view.MotionEvent;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.nplatform.comapi.map.gesture.detector.C7537a;
import com.baidu.nplatform.comapi.map.gesture.detector.C7538b;
import com.baidu.nplatform.comapi.map.gesture.opt.C7540b;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7535b {

    /* JADX INFO: renamed from: a */
    private ViewOnKeyListenerC7547l f36252a;

    /* JADX INFO: renamed from: b */
    private C7538b f36253b;

    /* JADX INFO: renamed from: d */
    C7537a.a f36255d = new a();

    /* JADX INFO: renamed from: c */
    private C7537a f36254c = new C7537a(this.f36255d);

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.b$a */
    public class a implements C7537a.a {
        public a() {
        }

        @Override // com.baidu.nplatform.comapi.map.gesture.detector.C7537a.a
        /* JADX INFO: renamed from: a */
        public boolean mo39963a(C7537a c7537a) {
            LogUtil.m37974e("MapGesture", "onTwoTouchClick");
            C4591b.m20535f().m20541a(Math.max((int) (C7535b.this.f36252a.getMapStatus().f36056a - 1.0f), 3));
            C4591b.m20535f().m20553d("sd");
            C7535b.this.f36252a.m40029a(8193, 4, 0);
            if (BNMapController.getInstance().getMapController() == null) {
                return true;
            }
            BNMapController.getInstance().getMapController().m40160y();
            return true;
        }
    }

    public C7535b(ViewOnKeyListenerC7547l viewOnKeyListenerC7547l) {
        this.f36252a = viewOnKeyListenerC7547l;
        this.f36253b = new C7538b(new C7540b(viewOnKeyListenerC7547l));
    }

    /* JADX INFO: renamed from: a */
    public void m39962a(MotionEvent motionEvent) {
        this.f36253b.m39976a(motionEvent);
        this.f36254c.m39971a(motionEvent);
    }
}
