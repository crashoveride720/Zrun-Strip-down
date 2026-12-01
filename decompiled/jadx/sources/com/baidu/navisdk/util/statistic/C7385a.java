package com.baidu.navisdk.util.statistic;

import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4692h;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.listener.NetworkListener;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7385a {

    /* JADX INFO: renamed from: a */
    private Handler f35405a = new a(this, "ES");

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.a$a */
    public class a extends HandlerC7426a {

        /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.a$a$a, reason: collision with other inner class name */
        public class C21541a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f35406a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21541a(a aVar, String str, String str2, int i10) {
                super(str, str2);
                this.f35406a = i10;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                try {
                    DefaultJniNavControl.sInstance.initNaviStatistics(this.f35406a);
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            }
        }

        public a(C7385a c7385a, String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message.what != 5555) {
                return;
            }
            LogUtil.m37974e("Handler", " in case NetworkListener.MSG_TYPE_NET_WORK_CHANGE");
            C7418c.m39119a().mo39126c(new C21541a(this, "performNetworkTypeChange", null, (message.arg2 == 1 && message.arg1 == 1) ? 2 : 0), new C7420e(200, 0));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38933a() {
        InterfaceC4692h interfaceC4692hM21153c;
        NetworkListener.m38602a(this.f35405a);
        if (VDeviceAPI.isWifiConnected() == 1 && (interfaceC4692hM21153c = C4678c.m21147p().m21153c()) != null && interfaceC4692hM21153c.mo21184e()) {
            DefaultJniNavControl.sInstance.initNaviStatistics(2);
        }
    }
}
