package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import com.baidu.mapapi.UIMsg;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC8669c;
import com.zijun.voicelib.common.VoiceErrorCode;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class dk3 implements AbstractC8669c.a, AbstractC8669c.b {

    /* JADX INFO: renamed from: a */
    public final yk3 f46004a;

    /* JADX INFO: renamed from: b */
    public final String f46005b;

    /* JADX INFO: renamed from: c */
    public final String f46006c;

    /* JADX INFO: renamed from: d */
    public final EnumC9392qv f46007d;

    /* JADX INFO: renamed from: e */
    public final LinkedBlockingQueue f46008e;

    /* JADX INFO: renamed from: f */
    public final HandlerThread f46009f;

    /* JADX INFO: renamed from: g */
    public final tj3 f46010g;

    /* JADX INFO: renamed from: h */
    public final long f46011h;

    public dk3(Context context, int i10, EnumC9392qv enumC9392qv, String str, String str2, String str3, tj3 tj3Var) {
        this.f46005b = str;
        this.f46007d = enumC9392qv;
        this.f46006c = str2;
        this.f46010g = tj3Var;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.f46009f = handlerThread;
        handlerThread.start();
        this.f46011h = System.currentTimeMillis();
        yk3 yk3Var = new yk3(context, handlerThread.getLooper(), this, this, 19621000);
        this.f46004a = yk3Var;
        this.f46008e = new LinkedBlockingQueue();
        yk3Var.m45729l();
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: P */
    public final void mo45744P(Bundle bundle) {
        bl3 bl3VarM48260c = m48260c();
        if (bl3VarM48260c != null) {
            try {
                zzgbm zzgbmVarM47063o2 = bl3VarM48260c.m47063o2(new zzgbk(1, this.f46007d, this.f46005b, this.f46006c));
                m48261d(5011, this.f46011h, null);
                this.f46008e.put(zzgbmVarM47063o2);
            } catch (Throwable th2) {
                try {
                    m48261d(UIMsg.m_AppUI.V_WM_PERMCHECK, this.f46011h, new Exception(th2));
                } finally {
                    m48259b();
                    this.f46009f.quit();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: X */
    public final void mo45745X(int i10) {
        try {
            m48261d(4011, this.f46011h, null);
            this.f46008e.put(new zzgbm(null, 1));
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final zzgbm m48258a(int i10) {
        zzgbm zzgbmVar;
        try {
            zzgbmVar = (zzgbm) this.f46008e.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            m48261d(UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND_NAV_MODULE, this.f46011h, e10);
            zzgbmVar = null;
        }
        m48261d(VoiceErrorCode.LLM_RATE_LIMITED, this.f46011h, null);
        if (zzgbmVar != null) {
            if (zzgbmVar.zzc == 7) {
                tj3.m56154g(3);
            } else {
                tj3.m56154g(2);
            }
        }
        return zzgbmVar == null ? new zzgbm(null, 1) : zzgbmVar;
    }

    /* JADX INFO: renamed from: b */
    public final void m48259b() {
        yk3 yk3Var = this.f46004a;
        if (yk3Var != null) {
            if (yk3Var.isConnected() || yk3Var.isConnecting()) {
                yk3Var.disconnect();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final bl3 m48260c() {
        try {
            return this.f46004a.m58269e0();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m48261d(int i10, long j10, Exception exc) {
        tj3 tj3Var = this.f46010g;
        if (tj3Var != null) {
            tj3Var.mo56156c(i10, System.currentTimeMillis() - j10, exc);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.b
    /* JADX INFO: renamed from: z0 */
    public final void mo45746z0(ConnectionResult connectionResult) {
        try {
            m48261d(4012, this.f46011h, null);
            this.f46008e.put(new zzgbm(null, 1));
        } catch (InterruptedException unused) {
        }
    }
}
