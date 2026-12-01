package p308ei;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.google.zxing.client.android.R$id;
import p287di.C13112t;
import p287di.C13114v;
import p614rp.C18248r0;

/* JADX INFO: renamed from: ei.g */
/* JADX INFO: loaded from: classes4.dex */
public class C13376g {

    /* JADX INFO: renamed from: n */
    public static final String f75217n = "g";

    /* JADX INFO: renamed from: a */
    public C13380k f75218a;

    /* JADX INFO: renamed from: b */
    public C13379j f75219b;

    /* JADX INFO: renamed from: c */
    public C13377h f75220c;

    /* JADX INFO: renamed from: d */
    public Handler f75221d;

    /* JADX INFO: renamed from: e */
    public C13382m f75222e;

    /* JADX INFO: renamed from: h */
    public Handler f75225h;

    /* JADX INFO: renamed from: f */
    public boolean f75223f = false;

    /* JADX INFO: renamed from: g */
    public boolean f75224g = true;

    /* JADX INFO: renamed from: i */
    public C13378i f75226i = new C13378i();

    /* JADX INFO: renamed from: j */
    public Runnable f75227j = new a();

    /* JADX INFO: renamed from: k */
    public Runnable f75228k = new b();

    /* JADX INFO: renamed from: l */
    public Runnable f75229l = new c();

    /* JADX INFO: renamed from: m */
    public Runnable f75230m = new d();

    /* JADX INFO: renamed from: ei.g$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(C13376g.f75217n, "Opening camera");
                C13376g.this.f75220c.m71865l();
            } catch (Exception e10) {
                C13376g.this.m71844q(e10);
                Log.e(C13376g.f75217n, "Failed to open camera", e10);
            }
        }
    }

    /* JADX INFO: renamed from: ei.g$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(C13376g.f75217n, "Configuring camera");
                C13376g.this.f75220c.m71859e();
                if (C13376g.this.f75221d != null) {
                    C13376g.this.f75221d.obtainMessage(R$id.zxing_prewiew_size_ready, C13376g.this.m71842o()).sendToTarget();
                }
            } catch (Exception e10) {
                C13376g.this.m71844q(e10);
                Log.e(C13376g.f75217n, "Failed to configure camera", e10);
            }
        }
    }

    /* JADX INFO: renamed from: ei.g$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(C13376g.f75217n, "Starting preview");
                C13376g.this.f75220c.m71872s(C13376g.this.f75219b);
                C13376g.this.f75220c.m71874u();
            } catch (Exception e10) {
                C13376g.this.m71844q(e10);
                Log.e(C13376g.f75217n, "Failed to start preview", e10);
            }
        }
    }

    /* JADX INFO: renamed from: ei.g$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(C13376g.f75217n, "Closing camera");
                C13376g.this.f75220c.m71875v();
                C13376g.this.f75220c.m71858d();
            } catch (Exception e10) {
                Log.e(C13376g.f75217n, "Failed to close camera", e10);
            }
            C13376g.this.f75224g = true;
            C13376g.this.f75221d.sendEmptyMessage(R$id.zxing_camera_closed);
            C13376g.this.f75218a.m71891b();
        }
    }

    public C13376g(Context context) {
        C13114v.m70484a();
        this.f75218a = C13380k.m71889d();
        C13377h c13377h = new C13377h(context);
        this.f75220c = c13377h;
        c13377h.m71868o(this.f75226i);
        this.f75225h = new Handler();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m71830c(final C13376g c13376g, final InterfaceC13385p interfaceC13385p) {
        if (c13376g.f75223f) {
            c13376g.f75218a.m71892c(new Runnable() { // from class: ei.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75215a.f75220c.m71866m(interfaceC13385p);
                }
            });
        } else {
            Log.d(f75217n, "Camera is closed, not requesting preview");
        }
    }

    /* JADX INFO: renamed from: l */
    public void m71839l() {
        C13114v.m70484a();
        if (this.f75223f) {
            this.f75218a.m71892c(this.f75230m);
        } else {
            this.f75224g = true;
        }
        this.f75223f = false;
    }

    /* JADX INFO: renamed from: m */
    public void m71840m() {
        C13114v.m70484a();
        m71853z();
        this.f75218a.m71892c(this.f75228k);
    }

    /* JADX INFO: renamed from: n */
    public C13382m m71841n() {
        return this.f75222e;
    }

    /* JADX INFO: renamed from: o */
    public final C13112t m71842o() {
        return this.f75220c.m71862h();
    }

    /* JADX INFO: renamed from: p */
    public boolean m71843p() {
        return this.f75224g;
    }

    /* JADX INFO: renamed from: q */
    public final void m71844q(Exception exc) {
        Handler handler = this.f75221d;
        if (handler != null) {
            handler.obtainMessage(R$id.zxing_camera_error, exc).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: r */
    public void m71845r() {
        C13114v.m70484a();
        this.f75223f = true;
        this.f75224g = false;
        this.f75218a.m71893e(this.f75227j);
    }

    /* JADX INFO: renamed from: s */
    public void m71846s(final InterfaceC13385p interfaceC13385p) {
        this.f75225h.post(new Runnable() { // from class: ei.d
            @Override // java.lang.Runnable
            public final void run() {
                C13376g.m71830c(this.f75211a, interfaceC13385p);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m71847t(C13378i c13378i) {
        if (this.f75223f) {
            return;
        }
        this.f75226i = c13378i;
        this.f75220c.m71868o(c13378i);
    }

    /* JADX INFO: renamed from: u */
    public void m71848u(C13382m c13382m) {
        this.f75222e = c13382m;
        this.f75220c.m71870q(c13382m);
    }

    /* JADX INFO: renamed from: v */
    public void m71849v(Handler handler) {
        this.f75221d = handler;
    }

    /* JADX INFO: renamed from: w */
    public void m71850w(C13379j c13379j) {
        this.f75219b = c13379j;
    }

    /* JADX INFO: renamed from: x */
    public void m71851x(final boolean z10) {
        C13114v.m70484a();
        if (this.f75223f) {
            this.f75218a.m71892c(new Runnable() { // from class: ei.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75213a.f75220c.m71873t(z10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y */
    public void m71852y() {
        C13114v.m70484a();
        m71853z();
        this.f75218a.m71892c(this.f75229l);
    }

    /* JADX INFO: renamed from: z */
    public final void m71853z() {
        if (this.f75223f) {
            return;
        }
        C18248r0.m88772a("CameraInstance is not open");
    }
}
