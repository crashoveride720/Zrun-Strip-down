package p456ld;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ld.h0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15693h0 implements InterfaceC15706o {

    /* JADX INFO: renamed from: b */
    public static final List<b> f83795b = new ArrayList(50);

    /* JADX INFO: renamed from: a */
    public final Handler f83796a;

    /* JADX INFO: renamed from: ld.h0$b */
    public static final class b implements InterfaceC15706o.a {

        /* JADX INFO: renamed from: a */
        public Message f83797a;

        /* JADX INFO: renamed from: b */
        public C15693h0 f83798b;

        public b() {
        }

        @Override // p456ld.InterfaceC15706o.a
        /* JADX INFO: renamed from: a */
        public void mo80522a() {
            ((Message) C15678a.m80393e(this.f83797a)).sendToTarget();
            m80523b();
        }

        /* JADX INFO: renamed from: b */
        public final void m80523b() {
            this.f83797a = null;
            this.f83798b = null;
            C15693h0.m80510n(this);
        }

        /* JADX INFO: renamed from: c */
        public boolean m80524c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) C15678a.m80393e(this.f83797a));
            m80523b();
            return zSendMessageAtFrontOfQueue;
        }

        /* JADX INFO: renamed from: d */
        public b m80525d(Message message, C15693h0 c15693h0) {
            this.f83797a = message;
            this.f83798b = c15693h0;
            return this;
        }
    }

    public C15693h0(Handler handler) {
        this.f83796a = handler;
    }

    /* JADX INFO: renamed from: m */
    public static b m80509m() {
        b bVar;
        List<b> list = f83795b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: n */
    public static void m80510n(b bVar) {
        List<b> list = f83795b;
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

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: a */
    public InterfaceC15706o.a mo80511a(int i10) {
        return m80509m().m80525d(this.f83796a.obtainMessage(i10), this);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: b */
    public boolean mo80512b(int i10) {
        return this.f83796a.hasMessages(i10);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: c */
    public InterfaceC15706o.a mo80513c(int i10, int i11, int i12, Object obj) {
        return m80509m().m80525d(this.f83796a.obtainMessage(i10, i11, i12, obj), this);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: d */
    public InterfaceC15706o.a mo80514d(int i10, Object obj) {
        return m80509m().m80525d(this.f83796a.obtainMessage(i10, obj), this);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: e */
    public void mo80515e(Object obj) {
        this.f83796a.removeCallbacksAndMessages(obj);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: f */
    public InterfaceC15706o.a mo80516f(int i10, int i11, int i12) {
        return m80509m().m80525d(this.f83796a.obtainMessage(i10, i11, i12), this);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: g */
    public boolean mo80517g(Runnable runnable) {
        return this.f83796a.post(runnable);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: h */
    public boolean mo80518h(int i10) {
        return this.f83796a.sendEmptyMessage(i10);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: i */
    public boolean mo80519i(int i10, long j10) {
        return this.f83796a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: j */
    public void mo80520j(int i10) {
        this.f83796a.removeMessages(i10);
    }

    @Override // p456ld.InterfaceC15706o
    /* JADX INFO: renamed from: k */
    public boolean mo80521k(InterfaceC15706o.a aVar) {
        return ((b) aVar).m80524c(this.f83796a);
    }
}
