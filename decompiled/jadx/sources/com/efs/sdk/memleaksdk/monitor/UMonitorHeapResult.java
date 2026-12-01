package com.efs.sdk.memleaksdk.monitor;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.efs.sdk.memleaksdk.monitor.internal.C8438g;

/* JADX INFO: loaded from: classes3.dex */
public class UMonitorHeapResult extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    private InterfaceC8341a f40315a;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult$a */
    public interface InterfaceC8341a {
        /* JADX INFO: renamed from: a */
        void mo44110a();

        /* JADX INFO: renamed from: b */
        void mo44111b();
    }

    public UMonitorHeapResult() {
        super(null);
    }

    /* JADX INFO: renamed from: a */
    public void m44109a(InterfaceC8341a interfaceC8341a) {
        this.f40315a = interfaceC8341a;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i10, Bundle bundle) {
        super.onReceiveResult(i10, bundle);
        try {
            InterfaceC8341a interfaceC8341a = this.f40315a;
            if (interfaceC8341a != null) {
                if (i10 == 1001) {
                    interfaceC8341a.mo44110a();
                } else {
                    interfaceC8341a.mo44111b();
                }
            }
        } catch (Throwable th2) {
            C8438g.m44644b("UMonitorHeapResult", "onReceiveResult", th2);
        }
    }
}
