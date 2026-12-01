package p745y2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.jieli.component.audio.AudioConfig;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import kg.AbstractC15407z;
import p631t2.C18598a;
import p631t2.C18608f;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;

/* JADX INFO: renamed from: y2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C20470p implements InterfaceC20457m4 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20457m4 f100832a;

    /* JADX INFO: renamed from: y2.p$b */
    public static final class b implements InterfaceC20457m4 {

        /* JADX INFO: renamed from: a */
        public AudioManager f100833a;

        /* JADX INFO: renamed from: b */
        public AudioDeviceCallback f100834b;

        /* JADX INFO: renamed from: c */
        public C18608f<Boolean> f100835c;

        /* JADX INFO: renamed from: y2.p$b$a */
        public class a extends AudioDeviceCallback {
            public a() {
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f100835c.m90050g(Boolean.valueOf(b.this.m96531i()));
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f100835c.m90050g(Boolean.valueOf(b.this.m96531i()));
            }
        }

        public b() {
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m96527e(b bVar, Context context) {
            AudioManager audioManager;
            C18598a.m90016e(bVar.f100835c);
            if (C18643w0.m90357D0(context) && (audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO)) != null) {
                bVar.f100833a = audioManager;
                a aVar = bVar.new a();
                bVar.f100834b = aVar;
                audioManager.registerAudioDeviceCallback(aVar, new Handler((Looper) C18598a.m90016e(Looper.myLooper())));
                bVar.f100835c.m90050g(Boolean.valueOf(bVar.m96531i()));
            }
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m96528f(b bVar) {
            AudioManager audioManager = bVar.f100833a;
            if (audioManager != null) {
                audioManager.unregisterAudioDeviceCallback((AudioDeviceCallback) C18598a.m90016e(bVar.f100834b));
            }
        }

        @Override // p745y2.InterfaceC20457m4
        /* JADX INFO: renamed from: a */
        public void mo96502a(final InterfaceC20457m4.a aVar, final Context context, Looper looper, Looper looper2, InterfaceC18614i interfaceC18614i) {
            C18608f<Boolean> c18608f = new C18608f<>(Boolean.TRUE, looper2, looper, interfaceC18614i, new C18608f.a() { // from class: y2.r
                @Override // p631t2.C18608f.a
                /* JADX INFO: renamed from: a */
                public final void mo90053a(Object obj, Object obj2) {
                    aVar.mo96501a(((Boolean) obj2).booleanValue());
                }
            });
            this.f100835c = c18608f;
            c18608f.m90048e(new Runnable() { // from class: y2.s
                @Override // java.lang.Runnable
                public final void run() {
                    C20470p.b.m96527e(this.f100941a, context);
                }
            });
        }

        @Override // p745y2.InterfaceC20457m4
        /* JADX INFO: renamed from: b */
        public boolean mo96503b() {
            C18608f<Boolean> c18608f = this.f100835c;
            if (c18608f == null) {
                return true;
            }
            return c18608f.m90047d().booleanValue();
        }

        @Override // p745y2.InterfaceC20457m4
        /* JADX INFO: renamed from: d */
        public void mo96504d() {
            ((C18608f) C18598a.m90016e(this.f100835c)).m90048e(new Runnable() { // from class: y2.q
                @Override // java.lang.Runnable
                public final void run() {
                    C20470p.b.m96528f(this.f100864a);
                }
            });
        }

        /* JADX INFO: renamed from: i */
        public final boolean m96531i() {
            for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) C18598a.m90020i(this.f100833a)).getDevices(2)) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 22) {
                    return true;
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i10 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i10 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: y2.p$c */
    public static final class c implements InterfaceC20457m4 {

        /* JADX INFO: renamed from: e */
        public static final RouteDiscoveryPreference f100837e;

        /* JADX INFO: renamed from: a */
        public MediaRouter2 f100838a;

        /* JADX INFO: renamed from: b */
        public MediaRouter2$RouteCallback f100839b;

        /* JADX INFO: renamed from: c */
        public MediaRouter2$ControllerCallback f100840c;

        /* JADX INFO: renamed from: d */
        public C18608f<Boolean> f100841d;

        /* JADX INFO: renamed from: y2.p$c$a */
        public class a extends MediaRouter2$RouteCallback {
            public a() {
            }
        }

        /* JADX INFO: renamed from: y2.p$c$b */
        public class b extends MediaRouter2$ControllerCallback {
            public b() {
            }

            public void onControllerUpdated(MediaRouter2.RoutingController routingController) {
                c.this.f100841d.m90050g(Boolean.valueOf(c.m96539k(c.this.f100838a)));
            }
        }

        static {
            C20393c0.m96213a();
            f100837e = C20494t.m96633a(AbstractC15407z.m79719C(), false).build();
        }

        public c() {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m96532c(c cVar) {
            C20423h0.m96415a(C18598a.m90016e(cVar.f100838a)).unregisterControllerCallback(C20429i0.m96448a(C18598a.m90016e(cVar.f100840c)));
            cVar.f100840c = null;
            cVar.f100838a.unregisterRouteCallback(C20441k0.m96454a(C18598a.m90016e(cVar.f100839b)));
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m96534f(c cVar, Context context) {
            C18598a.m90016e(cVar.f100841d);
            cVar.f100838a = MediaRouter2.getInstance(context);
            cVar.f100839b = cVar.new a();
            final C18608f<Boolean> c18608f = cVar.f100841d;
            Objects.requireNonNull(c18608f);
            Executor executor = new Executor() { // from class: y2.o0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    c18608f.m90048e(runnable);
                }
            };
            cVar.f100838a.registerRouteCallback(executor, cVar.f100839b, f100837e);
            b bVar = cVar.new b();
            cVar.f100840c = bVar;
            cVar.f100838a.registerControllerCallback(executor, bVar);
            cVar.f100841d.m90050g(Boolean.valueOf(m96539k(cVar.f100838a)));
        }

        /* JADX INFO: renamed from: j */
        public static boolean m96538j(MediaRoute2Info mediaRoute2Info, int i10, boolean z10) {
            int suitabilityStatus = mediaRoute2Info.getSuitabilityStatus();
            if (suitabilityStatus == 1) {
                return (i10 == 1 || i10 == 2) && z10;
            }
            return suitabilityStatus == 0;
        }

        /* JADX INFO: renamed from: k */
        public static boolean m96539k(MediaRouter2 mediaRouter2) {
            int transferReason = C20423h0.m96415a(C18598a.m90016e(mediaRouter2)).getSystemController().getRoutingSessionInfo().getTransferReason();
            boolean zWasTransferInitiatedBySelf = mediaRouter2.getSystemController().wasTransferInitiatedBySelf();
            Iterator it = mediaRouter2.getSystemController().getSelectedRoutes().iterator();
            while (it.hasNext()) {
                if (m96538j(C20381a0.m96168a(it.next()), transferReason, zWasTransferInitiatedBySelf)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p745y2.InterfaceC20457m4
        @SuppressLint({"ThreadSafe"})
        /* JADX INFO: renamed from: a */
        public void mo96502a(final InterfaceC20457m4.a aVar, final Context context, Looper looper, Looper looper2, InterfaceC18614i interfaceC18614i) {
            C18608f<Boolean> c18608f = new C18608f<>(Boolean.TRUE, looper2, looper, interfaceC18614i, new C18608f.a() { // from class: y2.m0
                @Override // p631t2.C18608f.a
                /* JADX INFO: renamed from: a */
                public final void mo90053a(Object obj, Object obj2) {
                    aVar.mo96501a(((Boolean) obj2).booleanValue());
                }
            });
            this.f100841d = c18608f;
            c18608f.m90048e(new Runnable() { // from class: y2.n0
                @Override // java.lang.Runnable
                public final void run() {
                    C20470p.c.m96534f(this.f100797a, context);
                }
            });
        }

        @Override // p745y2.InterfaceC20457m4
        /* JADX INFO: renamed from: b */
        public boolean mo96503b() {
            C18608f<Boolean> c18608f = this.f100841d;
            if (c18608f == null) {
                return true;
            }
            return c18608f.m90047d().booleanValue();
        }

        @Override // p745y2.InterfaceC20457m4
        /* JADX INFO: renamed from: d */
        public void mo96504d() {
            ((C18608f) C18598a.m90020i(this.f100841d)).m90048e(new Runnable() { // from class: y2.l0
                @Override // java.lang.Runnable
                public final void run() {
                    C20470p.c.m96532c(this.f100755a);
                }
            });
        }
    }

    public C20470p() {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f100832a = new c();
        } else {
            this.f100832a = new b();
        }
    }

    @Override // p745y2.InterfaceC20457m4
    /* JADX INFO: renamed from: a */
    public void mo96502a(InterfaceC20457m4.a aVar, Context context, Looper looper, Looper looper2, InterfaceC18614i interfaceC18614i) {
        InterfaceC20457m4 interfaceC20457m4 = this.f100832a;
        if (interfaceC20457m4 != null) {
            interfaceC20457m4.mo96502a(aVar, context, looper, looper2, interfaceC18614i);
        }
    }

    @Override // p745y2.InterfaceC20457m4
    /* JADX INFO: renamed from: b */
    public boolean mo96503b() {
        InterfaceC20457m4 interfaceC20457m4 = this.f100832a;
        return interfaceC20457m4 == null || interfaceC20457m4.mo96503b();
    }

    @Override // p745y2.InterfaceC20457m4
    /* JADX INFO: renamed from: d */
    public void mo96504d() {
        InterfaceC20457m4 interfaceC20457m4 = this.f100832a;
        if (interfaceC20457m4 != null) {
            interfaceC20457m4.mo96504d();
        }
    }
}
