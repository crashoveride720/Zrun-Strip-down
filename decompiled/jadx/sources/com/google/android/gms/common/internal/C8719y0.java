package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.y0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8719y0 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8721z0 f42373a;

    public /* synthetic */ C8719y0(C8721z0 c8721z0, byte[] bArr) {
        Objects.requireNonNull(c8721z0);
        this.f42373a = c8721z0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            C8721z0 c8721z0 = this.f42373a;
            synchronized (c8721z0.m45844f()) {
                try {
                    C8715w0 c8715w0 = (C8715w0) message.obj;
                    ServiceConnectionC8717x0 serviceConnectionC8717x0 = (ServiceConnectionC8717x0) c8721z0.m45844f().get(c8715w0);
                    if (serviceConnectionC8717x0 != null && serviceConnectionC8717x0.m45840g()) {
                        if (serviceConnectionC8717x0.m45837d()) {
                            serviceConnectionC8717x0.m45834a("GmsClientSupervisor");
                        }
                        c8721z0.m45844f().remove(c8715w0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        C8721z0 c8721z1 = this.f42373a;
        synchronized (c8721z1.m45844f()) {
            try {
                C8715w0 c8715w1 = (C8715w0) message.obj;
                ServiceConnectionC8717x0 serviceConnectionC8717x1 = (ServiceConnectionC8717x0) c8721z1.m45844f().get(c8715w1);
                if (serviceConnectionC8717x1 != null && serviceConnectionC8717x1.m45838e() == 3) {
                    String strValueOf = String.valueOf(c8715w1);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47);
                    sb2.append("Timeout waiting for ServiceConnection callback ");
                    sb2.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                    ComponentName componentNameM45842i = serviceConnectionC8717x1.m45842i();
                    if (componentNameM45842i == null) {
                        componentNameM45842i = c8715w1.m45830c();
                    }
                    if (componentNameM45842i == null) {
                        String strM45829b = c8715w1.m45829b();
                        C8690k.m45797i(strM45829b);
                        componentNameM45842i = new ComponentName(strM45829b, NetworkUtil.NETWORK_CLASS_UNKNOWN);
                    }
                    serviceConnectionC8717x1.onServiceDisconnected(componentNameM45842i);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }
}
