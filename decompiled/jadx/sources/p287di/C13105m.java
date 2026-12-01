package p287di;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.google.zxing.client.android.R$id;
import p308ei.C13376g;
import p308ei.InterfaceC13385p;
import p580qg.AbstractC17675j;
import p580qg.C17683r;

/* JADX INFO: renamed from: di.m */
/* JADX INFO: loaded from: classes4.dex */
public class C13105m {

    /* JADX INFO: renamed from: k */
    public static final String f73778k = "m";

    /* JADX INFO: renamed from: a */
    public C13376g f73779a;

    /* JADX INFO: renamed from: b */
    public HandlerThread f73780b;

    /* JADX INFO: renamed from: c */
    public Handler f73781c;

    /* JADX INFO: renamed from: d */
    public C13102j f73782d;

    /* JADX INFO: renamed from: e */
    public Handler f73783e;

    /* JADX INFO: renamed from: f */
    public Rect f73784f;

    /* JADX INFO: renamed from: g */
    public boolean f73785g = false;

    /* JADX INFO: renamed from: h */
    public final Object f73786h = new Object();

    /* JADX INFO: renamed from: i */
    public final Handler.Callback f73787i = new a();

    /* JADX INFO: renamed from: j */
    public final InterfaceC13385p f73788j = new b();

    /* JADX INFO: renamed from: di.m$a */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == R$id.zxing_decode) {
                C13105m.this.m70452g((C13113u) message.obj);
                return true;
            }
            if (i10 != R$id.zxing_preview_failed) {
                return true;
            }
            C13105m.this.m70453h();
            return true;
        }
    }

    /* JADX INFO: renamed from: di.m$b */
    public class b implements InterfaceC13385p {
        public b() {
        }

        @Override // p308ei.InterfaceC13385p
        /* JADX INFO: renamed from: a */
        public void mo70458a(C13113u c13113u) {
            synchronized (C13105m.this.f73786h) {
                try {
                    if (C13105m.this.f73785g) {
                        C13105m.this.f73781c.obtainMessage(R$id.zxing_decode, c13113u).sendToTarget();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p308ei.InterfaceC13385p
        /* JADX INFO: renamed from: b */
        public void mo70459b(Exception exc) {
            synchronized (C13105m.this.f73786h) {
                try {
                    if (C13105m.this.f73785g) {
                        C13105m.this.f73781c.obtainMessage(R$id.zxing_preview_failed).sendToTarget();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C13105m(C13376g c13376g, C13102j c13102j, Handler handler) {
        C13114v.m70484a();
        this.f73779a = c13376g;
        this.f73782d = c13102j;
        this.f73783e = handler;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC17675j m70451f(C13113u c13113u) {
        if (this.f73784f == null) {
            return null;
        }
        return c13113u.m70478a();
    }

    /* JADX INFO: renamed from: g */
    public final void m70452g(C13113u c13113u) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c13113u.m70481d(this.f73784f);
        AbstractC17675j abstractC17675jM70451f = m70451f(c13113u);
        C17683r c17683rM70441c = abstractC17675jM70451f != null ? this.f73782d.m70441c(abstractC17675jM70451f) : null;
        if (c17683rM70441c != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Log.d(f73778k, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (this.f73783e != null) {
                Message messageObtain = Message.obtain(this.f73783e, R$id.zxing_decode_succeeded, new C13095c(c17683rM70441c, c13113u));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.f73783e;
            if (handler != null) {
                Message.obtain(handler, R$id.zxing_decode_failed).sendToTarget();
            }
        }
        if (this.f73783e != null) {
            Message.obtain(this.f73783e, R$id.zxing_possible_result_points, C13095c.m70434e(this.f73782d.m70442d(), c13113u)).sendToTarget();
        }
        m70453h();
    }

    /* JADX INFO: renamed from: h */
    public final void m70453h() {
        this.f73779a.m71846s(this.f73788j);
    }

    /* JADX INFO: renamed from: i */
    public void m70454i(Rect rect) {
        this.f73784f = rect;
    }

    /* JADX INFO: renamed from: j */
    public void m70455j(C13102j c13102j) {
        this.f73782d = c13102j;
    }

    /* JADX INFO: renamed from: k */
    public void m70456k() {
        C13114v.m70484a();
        HandlerThread handlerThread = new HandlerThread(f73778k);
        this.f73780b = handlerThread;
        handlerThread.start();
        this.f73781c = new Handler(this.f73780b.getLooper(), this.f73787i);
        this.f73785g = true;
        m70453h();
    }

    /* JADX INFO: renamed from: l */
    public void m70457l() {
        C13114v.m70484a();
        synchronized (this.f73786h) {
            this.f73785g = false;
            this.f73781c.removeCallbacksAndMessages(null);
            this.f73780b.quit();
        }
    }
}
