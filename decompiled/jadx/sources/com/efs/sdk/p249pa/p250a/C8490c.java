package com.efs.sdk.p249pa.p250a;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.p249pa.InterfaceC8485PA;
import com.efs.sdk.p249pa.PAANRListener;
import com.efs.sdk.p249pa.PAMsgListener;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.efs.sdk.pa.a.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8490c implements InterfaceC8485PA {

    /* JADX INFO: renamed from: a */
    private boolean f41368a;

    /* JADX INFO: renamed from: c */
    private C8492e f41370c;

    /* JADX INFO: renamed from: d */
    private C8493f f41371d;

    /* JADX INFO: renamed from: e */
    private C8488a f41372e;

    /* JADX INFO: renamed from: h */
    private boolean f41375h;

    /* JADX INFO: renamed from: i */
    private boolean f41376i;

    /* JADX INFO: renamed from: b */
    private Looper f41369b = Looper.myLooper();

    /* JADX INFO: renamed from: f */
    private C8489b f41373f = new C8489b();

    /* JADX INFO: renamed from: g */
    private C8494g f41374g = new C8494g();

    public C8490c(boolean z10) {
        this.f41376i = z10;
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void enableDumpToFile(String str) {
        FileOutputStream fileOutputStream;
        C8493f c8493f = this.f41371d;
        if (c8493f == null || str == null || str.trim().length() == 0) {
            return;
        }
        c8493f.f41385c = str;
        if (c8493f.f41386d != null) {
            return;
        }
        try {
            fileOutputStream = new FileOutputStream(str);
            try {
                c8493f.f41386d = new BufferedOutputStream(fileOutputStream);
            } catch (Exception unused) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused2) {
                    }
                }
            }
        } catch (Exception unused3) {
            fileOutputStream = null;
        }
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void enableLog(boolean z10) {
        this.f41368a = z10;
        this.f41373f.f41362b = z10;
        this.f41374g.f41388b = z10;
        C8493f c8493f = this.f41371d;
        if (c8493f != null) {
            c8493f.f41384b = z10;
        }
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final int endCalFPS(String str) {
        if (!this.f41375h) {
            return -1;
        }
        C8489b c8489b = this.f41373f;
        int i10 = 0;
        if (str != null && str.trim().length() != 0) {
            C8489b.a aVar = c8489b.f41361a.get(str);
            if (aVar == null) {
                return 0;
            }
            View view = aVar.f41366d;
            if (view != null && aVar.f41365c != null) {
                view.getViewTreeObserver().removeOnPreDrawListener(aVar.f41365c);
            }
            c8489b.f41361a.remove(str);
            int iCurrentTimeMillis = (int) (aVar.f41364b / ((System.currentTimeMillis() - aVar.f41363a) / 1000.0f));
            i10 = iCurrentTimeMillis > 0 ? iCurrentTimeMillis : 0;
            if (c8489b.f41362b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",fps=" + i10);
            }
        }
        return i10;
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final long endCalTime(String str) {
        if (!this.f41375h) {
            return -1L;
        }
        C8494g c8494g = this.f41374g;
        long jCurrentTimeMillis = 0;
        if (str != null && str.trim().length() != 0) {
            C8494g.a aVar = c8494g.f41387a.get(str);
            if (aVar == null) {
                return 0L;
            }
            c8494g.f41387a.remove(str);
            jCurrentTimeMillis = System.currentTimeMillis() - aVar.f41389a;
            if (c8494g.f41388b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",consumeTime=" + jCurrentTimeMillis);
            }
        }
        return jCurrentTimeMillis;
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j10, Thread thread) {
        if (this.f41372e == null) {
            if (thread != null) {
                this.f41372e = new C8488a((Application) context.getApplicationContext(), j10);
            } else {
                this.f41372e = new C8488a((Application) context.getApplicationContext(), j10, false);
            }
        }
        this.f41372e.f41350h = pAANRListener;
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void registerPAMsgListener(PAMsgListener pAMsgListener) {
        if (this.f41370c == null) {
            this.f41370c = new C8492e();
        }
        this.f41369b.setMessageLogging(this.f41370c);
        if (this.f41371d == null) {
            this.f41371d = new C8493f();
        }
        C8493f c8493f = this.f41371d;
        c8493f.f41384b = this.f41368a;
        c8493f.f41383a = pAMsgListener;
        this.f41370c.f41377a.add(c8493f);
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void start() {
        if (this.f41376i || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            this.f41375h = true;
            C8492e c8492e = this.f41370c;
            if (c8492e != null) {
                this.f41369b.setMessageLogging(c8492e);
            }
            C8488a c8488a = this.f41372e;
            if (c8488a == null || !c8488a.f41348f) {
                return;
            }
            c8488a.f41348f = false;
            c8488a.f41349g.post(c8488a.f41355m);
            c8488a.f41352j = SystemClock.uptimeMillis();
        }
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void startCalFPS(String str, View view) {
        if (this.f41375h) {
            C8489b c8489b = this.f41373f;
            if (str == null || str.trim().length() == 0 || view == null || c8489b.f41361a.get(str) != null) {
                return;
            }
            C8489b.a aVar = new C8489b.a((byte) 0);
            aVar.f41366d = view;
            C8489b.a.AnonymousClass1 anonymousClass1 = new ViewTreeObserver.OnPreDrawListener() { // from class: com.efs.sdk.pa.a.b.a.1
                public AnonymousClass1() {
                }

                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    a.this.f41364b++;
                    return true;
                }
            };
            aVar.f41365c = anonymousClass1;
            aVar.f41366d.getViewTreeObserver().addOnPreDrawListener(anonymousClass1);
            aVar.f41363a = System.currentTimeMillis();
            c8489b.f41361a.put(str, aVar);
        }
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void startCalTime(String str) {
        if (this.f41375h) {
            C8494g c8494g = this.f41374g;
            if (str == null || str.trim().length() == 0 || c8494g.f41387a.get(str) != null) {
                return;
            }
            C8494g.a aVar = new C8494g.a((byte) 0);
            aVar.f41389a = System.currentTimeMillis();
            c8494g.f41387a.put(str, aVar);
        }
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void stop() {
        this.f41375h = false;
        this.f41369b.setMessageLogging(null);
        C8488a c8488a = this.f41372e;
        if (c8488a != null) {
            c8488a.f41348f = true;
            c8488a.f41349g.removeCallbacksAndMessages(null);
            c8488a.f41343a = true;
        }
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void unRegisterPAMsgListener() {
        C8493f c8493f = this.f41371d;
        if (c8493f != null) {
            c8493f.f41383a = null;
        }
        C8492e c8492e = this.f41370c;
        if (c8492e != null) {
            c8492e.f41377a.remove(c8493f);
        }
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void unregisterPAANRListener() {
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j10) {
        registerPAANRListener(context, pAANRListener, j10, Looper.getMainLooper().getThread());
    }

    @Override // com.efs.sdk.p249pa.InterfaceC8485PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener) {
        registerPAANRListener(context, pAANRListener, 2000L);
    }
}
