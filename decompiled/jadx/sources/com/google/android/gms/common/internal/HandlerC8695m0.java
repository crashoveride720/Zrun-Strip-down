package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;
import p782ze.HandlerC21239p;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.m0 */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC8695m0 extends HandlerC21239p {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC8669c f42338b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC8695m0(AbstractC8669c abstractC8669c, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC8669c);
        this.f42338b = abstractC8669c;
    }

    /* JADX INFO: renamed from: a */
    public static final void m45808a(Message message) {
        AbstractC8697n0 abstractC8697n0 = (AbstractC8697n0) message.obj;
        if (abstractC8697n0 != null) {
            abstractC8697n0.m45812c();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m45809b(Message message) {
        int i10 = message.what;
        return i10 == 2 || i10 == 1 || i10 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        AbstractC8669c abstractC8669c = this.f42338b;
        if (abstractC8669c.f42271C.get() != message.arg1) {
            if (m45809b(message)) {
                m45808a(message);
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || ((i10 == 4 && !abstractC8669c.m45732o()) || message.what == 5)) && !abstractC8669c.isConnecting()) {
            m45808a(message);
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            abstractC8669c.m45720b0(new ConnectionResult(message.arg2));
            if (abstractC8669c.m45711U() && !abstractC8669c.m45722c0()) {
                abstractC8669c.m45708R(3, null);
                return;
            }
            ConnectionResult connectionResultM45718a0 = abstractC8669c.m45718a0() != null ? abstractC8669c.m45718a0() : new ConnectionResult(8);
            abstractC8669c.f42287p.mo45747a(connectionResultM45718a0);
            abstractC8669c.m45697G(connectionResultM45718a0);
            return;
        }
        if (i11 == 5) {
            ConnectionResult connectionResultM45718a1 = abstractC8669c.m45718a0() != null ? abstractC8669c.m45718a0() : new ConnectionResult(8);
            abstractC8669c.f42287p.mo45747a(connectionResultM45718a1);
            abstractC8669c.m45697G(connectionResultM45718a1);
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            abstractC8669c.f42287p.mo45747a(connectionResult);
            abstractC8669c.m45697G(connectionResult);
            return;
        }
        if (i11 == 6) {
            abstractC8669c.m45708R(5, null);
            if (abstractC8669c.m45715Y() != null) {
                abstractC8669c.m45715Y().mo45745X(message.arg2);
            }
            abstractC8669c.m45698H(message.arg2);
            abstractC8669c.m45709S(5, 1, null);
            return;
        }
        if (i11 == 2 && !abstractC8669c.isConnected()) {
            m45808a(message);
            return;
        }
        if (m45809b(message)) {
            ((AbstractC8697n0) message.obj).m45811b();
            return;
        }
        int i12 = message.what;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 34);
        sb2.append("Don't know how to handle message: ");
        sb2.append(i12);
        Log.wtf("GmsClient", sb2.toString(), new Exception());
    }
}
