package p777z8;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.C8208j;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.ComponentCallbacks2C8209k;
import com.bumptech.glide.request.target.AbstractC8230c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p302e9.C13318i;
import p327f9.InterfaceC13632f;
import p350g9.C13927d;
import p365h9.C14196k;
import p365h9.C14197l;
import p454l8.InterfaceC15654a;
import p477m8.InterfaceC15924f;
import p477m8.InterfaceC15931m;
import p510o8.AbstractC16711j;
import p555p8.InterfaceC17419d;
import p614rp.C18248r0;

/* JADX INFO: renamed from: z8.g */
/* JADX INFO: loaded from: classes3.dex */
public class C21109g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15654a f102587a;

    /* JADX INFO: renamed from: b */
    public final Handler f102588b;

    /* JADX INFO: renamed from: c */
    public final List<b> f102589c;

    /* JADX INFO: renamed from: d */
    public final ComponentCallbacks2C8209k f102590d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17419d f102591e;

    /* JADX INFO: renamed from: f */
    public boolean f102592f;

    /* JADX INFO: renamed from: g */
    public boolean f102593g;

    /* JADX INFO: renamed from: h */
    public boolean f102594h;

    /* JADX INFO: renamed from: i */
    public C8208j<Bitmap> f102595i;

    /* JADX INFO: renamed from: j */
    public a f102596j;

    /* JADX INFO: renamed from: k */
    public boolean f102597k;

    /* JADX INFO: renamed from: l */
    public a f102598l;

    /* JADX INFO: renamed from: m */
    public Bitmap f102599m;

    /* JADX INFO: renamed from: n */
    public InterfaceC15931m<Bitmap> f102600n;

    /* JADX INFO: renamed from: o */
    public a f102601o;

    /* JADX INFO: renamed from: p */
    public int f102602p;

    /* JADX INFO: renamed from: q */
    public int f102603q;

    /* JADX INFO: renamed from: r */
    public int f102604r;

    /* JADX INFO: renamed from: z8.g$a */
    public static class a extends AbstractC8230c<Bitmap> {

        /* JADX INFO: renamed from: d */
        public final Handler f102605d;

        /* JADX INFO: renamed from: e */
        public final int f102606e;

        /* JADX INFO: renamed from: f */
        public final long f102607f;

        /* JADX INFO: renamed from: g */
        public Bitmap f102608g;

        public a(Handler handler, int i10, long j10) {
            this.f102605d = handler;
            this.f102606e = i10;
            this.f102607f = j10;
        }

        /* JADX INFO: renamed from: a */
        public Bitmap m98623a() {
            return this.f102608g;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, InterfaceC13632f<? super Bitmap> interfaceC13632f) {
            this.f102608g = bitmap;
            this.f102605d.sendMessageAtTime(this.f102605d.obtainMessage(1, this), this.f102607f);
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(Drawable drawable) {
            this.f102608g = null;
        }
    }

    /* JADX INFO: renamed from: z8.g$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo98584a();
    }

    /* JADX INFO: renamed from: z8.g$c */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                C21109g.this.m98616n((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            C21109g.this.f102590d.m43638g((a) message.obj);
            return false;
        }
    }

    public C21109g(InterfaceC17419d interfaceC17419d, ComponentCallbacks2C8209k componentCallbacks2C8209k, InterfaceC15654a interfaceC15654a, Handler handler, C8208j<Bitmap> c8208j, InterfaceC15931m<Bitmap> interfaceC15931m, Bitmap bitmap) {
        this.f102589c = new ArrayList();
        this.f102590d = componentCallbacks2C8209k;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f102591e = interfaceC17419d;
        this.f102588b = handler;
        this.f102595i = c8208j;
        this.f102587a = interfaceC15654a;
        m98618p(interfaceC15931m, bitmap);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC15924f m98603g() {
        return new C13927d(Double.valueOf(Math.random()));
    }

    /* JADX INFO: renamed from: j */
    public static C8208j<Bitmap> m98604j(ComponentCallbacks2C8209k componentCallbacks2C8209k, int i10, int i11) {
        return componentCallbacks2C8209k.m43633b().mo43621a(C13318i.m71666s0(AbstractC16711j.f86784b).m71634q0(true).m71620j0(true).m71602Y(i10, i11));
    }

    /* JADX INFO: renamed from: a */
    public void m98605a() {
        this.f102589c.clear();
        m98617o();
        m98620r();
        a aVar = this.f102596j;
        if (aVar != null) {
            this.f102590d.m43638g(aVar);
            this.f102596j = null;
        }
        a aVar2 = this.f102598l;
        if (aVar2 != null) {
            this.f102590d.m43638g(aVar2);
            this.f102598l = null;
        }
        a aVar3 = this.f102601o;
        if (aVar3 != null) {
            this.f102590d.m43638g(aVar3);
            this.f102601o = null;
        }
        this.f102587a.clear();
        this.f102597k = true;
    }

    /* JADX INFO: renamed from: b */
    public ByteBuffer m98606b() {
        return this.f102587a.getData().asReadOnlyBuffer();
    }

    /* JADX INFO: renamed from: c */
    public Bitmap m98607c() {
        a aVar = this.f102596j;
        return aVar != null ? aVar.m98623a() : this.f102599m;
    }

    /* JADX INFO: renamed from: d */
    public int m98608d() {
        a aVar = this.f102596j;
        if (aVar != null) {
            return aVar.f102606e;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public Bitmap m98609e() {
        return this.f102599m;
    }

    /* JADX INFO: renamed from: f */
    public int m98610f() {
        return this.f102587a.mo80319c();
    }

    /* JADX INFO: renamed from: h */
    public int m98611h() {
        return this.f102604r;
    }

    /* JADX INFO: renamed from: i */
    public int m98612i() {
        return this.f102587a.mo80321e();
    }

    /* JADX INFO: renamed from: k */
    public int m98613k() {
        return this.f102587a.mo80325i() + this.f102602p;
    }

    /* JADX INFO: renamed from: l */
    public int m98614l() {
        return this.f102603q;
    }

    /* JADX INFO: renamed from: m */
    public final void m98615m() {
        if (!this.f102592f || this.f102593g) {
            return;
        }
        if (this.f102594h) {
            C14196k.m74653a(this.f102601o == null, "Pending target must be null when starting from the first frame");
            this.f102587a.mo80323g();
            this.f102594h = false;
        }
        a aVar = this.f102601o;
        if (aVar != null) {
            this.f102601o = null;
            m98616n(aVar);
            return;
        }
        this.f102593g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f102587a.mo80322f());
        this.f102587a.mo80318b();
        this.f102598l = new a(this.f102588b, this.f102587a.mo80324h(), jUptimeMillis);
        this.f102595i.mo43621a(C13318i.m71667t0(m98603g())).m43611I0(this.f102587a).m43603A0(this.f102598l);
    }

    /* JADX INFO: renamed from: n */
    public void m98616n(a aVar) {
        this.f102593g = false;
        if (this.f102597k) {
            this.f102588b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f102592f) {
            if (this.f102594h) {
                this.f102588b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f102601o = aVar;
                return;
            }
        }
        if (aVar.m98623a() != null) {
            m98617o();
            a aVar2 = this.f102596j;
            this.f102596j = aVar;
            for (int size = this.f102589c.size() - 1; size >= 0; size--) {
                this.f102589c.get(size).mo98584a();
            }
            if (aVar2 != null) {
                this.f102588b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m98615m();
    }

    /* JADX INFO: renamed from: o */
    public final void m98617o() {
        Bitmap bitmap = this.f102599m;
        if (bitmap != null) {
            this.f102591e.mo85182c(bitmap);
            this.f102599m = null;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m98618p(InterfaceC15931m<Bitmap> interfaceC15931m, Bitmap bitmap) {
        this.f102600n = (InterfaceC15931m) C14196k.m74656d(interfaceC15931m);
        this.f102599m = (Bitmap) C14196k.m74656d(bitmap);
        this.f102595i = this.f102595i.mo43621a(new C13318i().m71626m0(interfaceC15931m));
        this.f102602p = C14197l.m74666i(bitmap);
        this.f102603q = bitmap.getWidth();
        this.f102604r = bitmap.getHeight();
    }

    /* JADX INFO: renamed from: q */
    public final void m98619q() {
        if (this.f102592f) {
            return;
        }
        this.f102592f = true;
        this.f102597k = false;
        m98615m();
    }

    /* JADX INFO: renamed from: r */
    public final void m98620r() {
        this.f102592f = false;
    }

    /* JADX INFO: renamed from: s */
    public void m98621s(b bVar) {
        if (this.f102597k) {
            C18248r0.m88772a("Cannot subscribe to a cleared frame loader");
            return;
        }
        if (this.f102589c.contains(bVar)) {
            C18248r0.m88772a("Cannot subscribe twice in a row");
            return;
        }
        boolean zIsEmpty = this.f102589c.isEmpty();
        this.f102589c.add(bVar);
        if (zIsEmpty) {
            m98619q();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m98622t(b bVar) {
        this.f102589c.remove(bVar);
        if (this.f102589c.isEmpty()) {
            m98620r();
        }
    }

    public C21109g(ComponentCallbacks2C8200b componentCallbacks2C8200b, InterfaceC15654a interfaceC15654a, int i10, int i11, InterfaceC15931m<Bitmap> interfaceC15931m, Bitmap bitmap) {
        this(componentCallbacks2C8200b.m43554g(), ComponentCallbacks2C8200b.m43549u(componentCallbacks2C8200b.m43556i()), interfaceC15654a, null, m98604j(ComponentCallbacks2C8200b.m43549u(componentCallbacks2C8200b.m43556i()), i10, i11), interfaceC15931m, bitmap);
    }
}
