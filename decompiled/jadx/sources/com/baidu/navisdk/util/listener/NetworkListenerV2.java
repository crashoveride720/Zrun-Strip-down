package com.baidu.navisdk.util.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4766n;
import com.baidu.navisdk.framework.message.bean.C4767o;
import com.baidu.navisdk.framework.message.bean.C4774v;
import com.baidu.navisdk.network.InterfaceC5394b;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkListenerV2 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private InterfaceC5394b f35076a;

    /* JADX INFO: renamed from: b */
    private C4766n f35077b;

    /* JADX INFO: renamed from: c */
    private C4774v f35078c;

    /* JADX INFO: renamed from: d */
    private C4767o f35079d = new C4767o();

    /* JADX INFO: renamed from: e */
    private AbstractC7421f f35080e = new C7350a("NetworkListenerV2", null);

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.NetworkListenerV2$a */
    public class C7350a extends AbstractC7421f<String, String> {
        public C7350a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            NetworkListenerV2.this.m38607a(C4665a.m20958c().m20959a());
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.NetworkListenerV2$b */
    public class C7351b implements InterfaceC5394b.a {
        public C7351b(NetworkListenerV2 networkListenerV2, int[] iArr) {
        }
    }

    public NetworkListenerV2() {
        m38605a();
    }

    /* JADX INFO: renamed from: a */
    private void m38606a(int i10) {
        int i11 = C7259d0.f34689a;
        int i12 = C7259d0.f34690b;
        int i13 = i10 == 0 ? 1 : 2;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NetworkListenerV2", "cur network type is " + i10 + ", last network type is " + i11);
            LogUtil.m37974e("NetworkListenerV2", "cur connectType type is " + i13 + ", last connectType type is " + i12);
        }
        C7259d0.f34689a = i10;
        C7259d0.f34690b = i13;
        if (i10 != i11) {
            if (i11 == 0) {
                this.f35079d.f22450a = 0;
                C4751a.m21395a().m21403a(this.f35079d);
            } else if (i10 == 0) {
                this.f35079d.f22450a = 1;
                C4751a.m21395a().m21403a(this.f35079d);
            }
            if (this.f35077b == null) {
                this.f35077b = new C4766n(i10);
            }
            this.f35077b.f22449a = i10;
            C4751a.m21395a().m21403a(this.f35077b);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m38605a();
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f35080e, false);
        C7418c.m39119a().mo39127c(this.f35080e, new C7420e(200, 0), 200L);
        if ("android.net.wifi.WIFI_STATE_CHANGED".equalsIgnoreCase(intent.getAction())) {
            this.f35078c = new C4774v(intent.getExtras().getInt("wifi_state", 4));
            C4751a.m21395a().m21403a(this.f35078c);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38605a() {
        if (this.f35076a != null) {
            return;
        }
        this.f35076a = C4666b.m21089t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38607a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            int[] iArr = {-1};
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NetworkListenerV2", "updateNetworkStatus --> activeNetInfo = " + activeNetworkInfo);
            }
            if (activeNetworkInfo != null) {
                if (!activeNetworkInfo.isConnected()) {
                    iArr[0] = 0;
                    m38606a(0);
                    return;
                } else {
                    if (activeNetworkInfo.getType() == 1) {
                        InterfaceC5394b interfaceC5394b = this.f35076a;
                        if (interfaceC5394b != null) {
                            interfaceC5394b.m25946a(new C7351b(this, iArr));
                            return;
                        } else {
                            iArr[0] = 2;
                            m38606a(2);
                            return;
                        }
                    }
                    iArr[0] = 1;
                    m38606a(1);
                    return;
                }
            }
            iArr[0] = 0;
            m38606a(0);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38108a(e10.getMessage(), e10);
            }
        }
    }
}
