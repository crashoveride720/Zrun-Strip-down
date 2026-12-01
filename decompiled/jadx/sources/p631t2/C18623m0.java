package p631t2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: t2.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18623m0 implements InterfaceC18634s {

    /* JADX INFO: renamed from: b */
    public static final List<b> f94477b = new ArrayList(50);

    /* JADX INFO: renamed from: a */
    public final Handler f94478a;

    /* JADX INFO: renamed from: t2.m0$b */
    public static final class b implements InterfaceC18634s.a {

        /* JADX INFO: renamed from: a */
        public Message f94479a;

        /* JADX INFO: renamed from: b */
        public C18623m0 f94480b;

        public b() {
        }

        @Override // p631t2.InterfaceC18634s.a
        /* JADX INFO: renamed from: a */
        public void mo90204a() {
            ((Message) C18598a.m90016e(this.f94479a)).sendToTarget();
            m90205b();
        }

        /* JADX INFO: renamed from: b */
        public final void m90205b() {
            this.f94479a = null;
            this.f94480b = null;
            C18623m0.m90190p(this);
        }

        /* JADX INFO: renamed from: c */
        public boolean m90206c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) C18598a.m90016e(this.f94479a));
            m90205b();
            return zSendMessageAtFrontOfQueue;
        }

        /* JADX INFO: renamed from: d */
        public b m90207d(Message message, C18623m0 c18623m0) {
            this.f94479a = message;
            this.f94480b = c18623m0;
            return this;
        }
    }

    public C18623m0(Handler handler) {
        this.f94478a = handler;
    }

    /* JADX INFO: renamed from: o */
    public static b m90189o() {
        b bVar;
        List<b> list = f94477b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: p */
    public static void m90190p(b bVar) {
        List<b> list = f94477b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: a */
    public InterfaceC18634s.a mo90191a(int i10) {
        return m90189o().m90207d(this.f94478a.obtainMessage(i10), this);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: b */
    public boolean mo90192b(int i10) {
        C18598a.m90012a(i10 != 0);
        return this.f94478a.hasMessages(i10);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: c */
    public InterfaceC18634s.a mo90193c(int i10, int i11, int i12, Object obj) {
        return m90189o().m90207d(this.f94478a.obtainMessage(i10, i11, i12, obj), this);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: d */
    public InterfaceC18634s.a mo90194d(int i10, Object obj) {
        return m90189o().m90207d(this.f94478a.obtainMessage(i10, obj), this);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: e */
    public void mo90195e(Object obj) {
        this.f94478a.removeCallbacksAndMessages(obj);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: f */
    public InterfaceC18634s.a mo90196f(int i10, int i11, int i12) {
        return m90189o().m90207d(this.f94478a.obtainMessage(i10, i11, i12), this);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: g */
    public boolean mo90197g(Runnable runnable) {
        return this.f94478a.post(runnable);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: h */
    public boolean mo90198h(int i10) {
        return this.f94478a.sendEmptyMessage(i10);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: i */
    public boolean mo90199i(int i10, long j10) {
        return this.f94478a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: j */
    public void mo90200j(int i10) {
        C18598a.m90012a(i10 != 0);
        this.f94478a.removeMessages(i10);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: k */
    public boolean mo90201k(InterfaceC18634s.a aVar) {
        return ((b) aVar).m90206c(this.f94478a);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: l */
    public boolean mo90202l(int i10, int i11) {
        return this.f94478a.sendEmptyMessageDelayed(i10, i11);
    }

    @Override // p631t2.InterfaceC18634s
    /* JADX INFO: renamed from: m */
    public Looper mo90203m() {
        return this.f94478a.getLooper();
    }

    @Override // p631t2.InterfaceC18634s
    public boolean postDelayed(Runnable runnable, long j10) {
        return this.f94478a.postDelayed(runnable, j10);
    }
}
