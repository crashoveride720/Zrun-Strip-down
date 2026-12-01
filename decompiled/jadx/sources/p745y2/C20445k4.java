package p745y2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import com.jieli.component.audio.AudioConfig;
import p416jg.InterfaceC14884g;
import p593r2.C17976d;
import p631t2.C18598a;
import p631t2.C18608f;
import p631t2.C18642w;
import p631t2.InterfaceC18614i;

/* JADX INFO: renamed from: y2.k4 */
/* JADX INFO: loaded from: classes.dex */
public final class C20445k4 {

    /* JADX INFO: renamed from: a */
    public final Context f100717a;

    /* JADX INFO: renamed from: b */
    public final b f100718b;

    /* JADX INFO: renamed from: c */
    public final C18608f<c> f100719c;

    /* JADX INFO: renamed from: d */
    public AudioManager f100720d;

    /* JADX INFO: renamed from: e */
    public d f100721e;

    /* JADX INFO: renamed from: f */
    public int f100722f;

    /* JADX INFO: renamed from: y2.k4$b */
    public interface b {
        /* JADX INFO: renamed from: p */
        void mo96327p(int i10);

        /* JADX INFO: renamed from: w */
        void mo96329w(int i10, boolean z10);
    }

    /* JADX INFO: renamed from: y2.k4$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f100723a;

        /* JADX INFO: renamed from: b */
        public final int f100724b;

        /* JADX INFO: renamed from: c */
        public final boolean f100725c;

        /* JADX INFO: renamed from: d */
        public final int f100726d;

        /* JADX INFO: renamed from: e */
        public final int f100727e;

        public c(int i10, int i11, boolean z10, int i12, int i13) {
            this.f100723a = i10;
            this.f100724b = i11;
            this.f100725c = z10;
            this.f100726d = i12;
            this.f100727e = i13;
        }
    }

    /* JADX INFO: renamed from: y2.k4$d */
    public final class d extends BroadcastReceiver {
        public d() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m96470a(d dVar) {
            if (C20445k4.this.f100721e == null) {
                return;
            }
            C20445k4.this.f100719c.m90050g(C20445k4.this.m96464j(((c) C20445k4.this.f100719c.m90047d()).f100723a));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C20445k4.this.f100719c.m90048e(new Runnable() { // from class: y2.l4
                @Override // java.lang.Runnable
                public final void run() {
                    C20445k4.d.m96470a(this.f100762a);
                }
            });
        }
    }

    public C20445k4(Context context, b bVar, final int i10, Looper looper, Looper looper2, InterfaceC18614i interfaceC18614i) {
        this.f100717a = context.getApplicationContext();
        this.f100718b = bVar;
        C18608f<c> c18608f = new C18608f<>(new c(i10, 0, false, 0, 0), looper, looper2, interfaceC18614i, new C18608f.a() { // from class: y2.e4
            @Override // p631t2.C18608f.a
            /* JADX INFO: renamed from: a */
            public final void mo90053a(Object obj, Object obj2) {
                this.f100637a.m96467m((C20445k4.c) obj, (C20445k4.c) obj2);
            }
        });
        this.f100719c = c18608f;
        c18608f.m90048e(new Runnable() { // from class: y2.f4
            @Override // java.lang.Runnable
            public final void run() {
                C20445k4.m96460f(this.f100642a, i10);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ c m96455a(int i10, c cVar) {
        return new c(i10, cVar.f100724b, cVar.f100725c, cVar.f100726d, cVar.f100727e);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ c m96456b(c cVar) {
        return cVar;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ c m96457c(C20445k4 c20445k4, int i10, c cVar) {
        c20445k4.getClass();
        return cVar.f100723a == i10 ? cVar : c20445k4.m96464j(i10);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ c m96458d(C20445k4 c20445k4, c cVar) {
        d dVar = c20445k4.f100721e;
        if (dVar != null) {
            try {
                c20445k4.f100717a.unregisterReceiver(dVar);
            } catch (RuntimeException e10) {
                C18642w.m90345j("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            c20445k4.f100721e = null;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m96460f(C20445k4 c20445k4, int i10) {
        c20445k4.f100720d = (AudioManager) C18598a.m90020i((AudioManager) c20445k4.f100717a.getSystemService(AudioConfig.DIR_AUDIO));
        d dVar = new d();
        try {
            c20445k4.f100717a.registerReceiver(dVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            c20445k4.f100721e = dVar;
        } catch (RuntimeException e10) {
            C18642w.m90345j("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
        c20445k4.f100719c.m90050g(c20445k4.m96464j(i10));
    }

    /* JADX INFO: renamed from: j */
    public final c m96464j(int i10) {
        C18598a.m90016e(this.f100720d);
        return new c(i10, C17976d.m87645f(this.f100720d, i10), C17976d.m87646g(this.f100720d, i10), C17976d.m87644e(this.f100720d, i10), C17976d.m87643d(this.f100720d, i10));
    }

    /* JADX INFO: renamed from: k */
    public int m96465k() {
        return this.f100719c.m90047d().f100727e;
    }

    /* JADX INFO: renamed from: l */
    public int m96466l() {
        return this.f100719c.m90047d().f100726d;
    }

    /* JADX INFO: renamed from: m */
    public final void m96467m(c cVar, c cVar2) {
        boolean z10 = cVar.f100725c;
        if (!z10 && cVar2.f100725c) {
            this.f100722f = cVar.f100724b;
        }
        int i10 = cVar.f100724b;
        int i11 = cVar2.f100724b;
        if (i10 != i11 || z10 != cVar2.f100725c) {
            this.f100718b.mo96329w(i11, cVar2.f100725c);
        }
        int i12 = cVar.f100723a;
        int i13 = cVar2.f100723a;
        if (i12 == i13 && cVar.f100726d == cVar2.f100726d && cVar.f100727e == cVar2.f100727e) {
            return;
        }
        this.f100718b.mo96327p(i13);
    }

    /* JADX INFO: renamed from: n */
    public void m96468n() {
        this.f100719c.m90051h(new InterfaceC14884g() { // from class: y2.g4
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return C20445k4.m96456b((C20445k4.c) obj);
            }
        }, new InterfaceC14884g() { // from class: y2.h4
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return C20445k4.m96458d(this.f100663a, (C20445k4.c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public void m96469o(final int i10) {
        this.f100719c.m90051h(new InterfaceC14884g() { // from class: y2.i4
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return C20445k4.m96455a(i10, (C20445k4.c) obj);
            }
        }, new InterfaceC14884g() { // from class: y2.j4
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return C20445k4.m96457c(this.f100706a, i10, (C20445k4.c) obj);
            }
        });
    }
}
