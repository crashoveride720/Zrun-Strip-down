package p511o9;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import com.clj.fastble.data.BleDevice;
import java.util.List;
import java.util.UUID;
import p410j9.C14804a;
import p455l9.AbstractC15666h;
import p455l9.AbstractC15667i;
import p455l9.InterfaceC15668j;
import p478m9.EnumC15933b;
import p556p9.C17429a;

/* JADX INFO: renamed from: o9.c */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(18)
public class C16730c {

    /* JADX INFO: renamed from: a */
    public EnumC15933b f86946a = EnumC15933b.STATE_IDLE;

    /* JADX INFO: renamed from: b */
    public final AbstractC16728a f86947b = new a();

    /* JADX INFO: renamed from: o9.c$a */
    public class a extends AbstractC16728a {

        /* JADX INFO: renamed from: o9.c$a$a, reason: collision with other inner class name */
        public class RunnableC21752a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ List f86949a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC15666h f86950b;

            public RunnableC21752a(List list, AbstractC15666h abstractC15666h) {
                this.f86949a = list;
                this.f86950b = abstractC15666h;
            }

            @Override // java.lang.Runnable
            public void run() {
                C14804a.m76725g().m76727b((BleDevice) this.f86949a.get(0), this.f86950b);
            }
        }

        public a() {
        }

        @Override // p511o9.AbstractC16728a
        /* JADX INFO: renamed from: j */
        public void mo83750j(BleDevice bleDevice) {
            boolean zM83747g = C16730c.this.f86947b.m83747g();
            C16730c c16730c = C16730c.this;
            if (zM83747g) {
                AbstractC15666h abstractC15666h = (AbstractC15666h) c16730c.f86947b.m83745e();
                if (abstractC15666h != null) {
                    abstractC15666h.m80370g(bleDevice);
                    return;
                }
                return;
            }
            AbstractC15667i abstractC15667i = (AbstractC15667i) c16730c.f86947b.m83745e();
            if (abstractC15667i != null) {
                abstractC15667i.m80372c(bleDevice);
            }
        }

        @Override // p511o9.AbstractC16728a
        /* JADX INFO: renamed from: k */
        public void mo83751k(List<BleDevice> list) {
            boolean zM83747g = C16730c.this.f86947b.m83747g();
            C16730c c16730c = C16730c.this;
            if (!zM83747g) {
                AbstractC15667i abstractC15667i = (AbstractC15667i) c16730c.f86947b.m83745e();
                if (abstractC15667i != null) {
                    abstractC15667i.mo67514d(list);
                    return;
                }
                return;
            }
            AbstractC15666h abstractC15666h = (AbstractC15666h) c16730c.f86947b.m83745e();
            if (list == null || list.size() < 1) {
                if (abstractC15666h != null) {
                    abstractC15666h.m80371h(null);
                }
            } else {
                if (abstractC15666h != null) {
                    abstractC15666h.m80371h(list.get(0));
                }
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC21752a(list, abstractC15666h), 100L);
            }
        }

        @Override // p511o9.AbstractC16728a
        /* JADX INFO: renamed from: l */
        public void mo83752l(boolean z10) {
            InterfaceC15668j interfaceC15668jM83745e = C16730c.this.f86947b.m83745e();
            if (interfaceC15668jM83745e != null) {
                interfaceC15668jM83745e.mo67512a(z10);
            }
        }

        @Override // p511o9.AbstractC16728a
        /* JADX INFO: renamed from: m */
        public void mo83753m(BleDevice bleDevice) {
            InterfaceC15668j interfaceC15668jM83745e = C16730c.this.f86947b.m83745e();
            if (interfaceC15668jM83745e != null) {
                interfaceC15668jM83745e.mo67513b(bleDevice);
            }
        }
    }

    /* JADX INFO: renamed from: o9.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C16730c f86952a = new C16730c();
    }

    /* JADX INFO: renamed from: b */
    public static C16730c m83773b() {
        return b.f86952a;
    }

    /* JADX INFO: renamed from: c */
    public void m83774c(UUID[] uuidArr, String[] strArr, String str, boolean z10, long j10, AbstractC15667i abstractC15667i) {
        m83775d(uuidArr, strArr, str, z10, false, j10, abstractC15667i);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m83775d(UUID[] uuidArr, String[] strArr, String str, boolean z10, boolean z11, long j10, InterfaceC15668j interfaceC15668j) {
        EnumC15933b enumC15933b = this.f86946a;
        EnumC15933b enumC15933b2 = EnumC15933b.STATE_IDLE;
        if (enumC15933b != enumC15933b2) {
            C17429a.m85243c("scan action already exists, complete the previous scan action first");
            if (interfaceC15668j != null) {
                interfaceC15668j.mo67512a(false);
            }
        } else {
            this.f86947b.m83754n(strArr, str, z10, z11, j10, interfaceC15668j);
            boolean zStartLeScan = C14804a.m76725g().m76729d().startLeScan(uuidArr, this.f86947b);
            if (zStartLeScan) {
                enumC15933b2 = EnumC15933b.STATE_SCANNING;
            }
            this.f86946a = enumC15933b2;
            this.f86947b.m83748h(zStartLeScan);
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m83776e() {
        C14804a.m76725g().m76729d().stopLeScan(this.f86947b);
        this.f86946a = EnumC15933b.STATE_IDLE;
        this.f86947b.m83749i();
    }
}
