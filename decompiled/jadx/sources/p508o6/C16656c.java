package p508o6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import bo.InterfaceC2014e;
import co.C2524c;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p029b7.C1527h;
import p029b7.C1530k;
import p029b7.C1536q;
import p045c7.EnumC2138c;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p348g7.C13873b;
import p348g7.C13894q;
import p378hp.InterfaceC14411h;
import p490n6.C16427u;
import p490n6.InterfaceC16420n;
import p490n6.InterfaceC16424r;
import p562po.C17519b;
import p571q6.C17615q;
import p614rp.AbstractC18255v;
import p614rp.C18219e0;
import p614rp.C18231j;
import p614rp.C18248r0;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18262y0;
import p739xn.C20234p;
import p766yo.C20922y1;
import to.C18912h;

/* JADX INFO: renamed from: o6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C16656c implements InterfaceC16670j {

    /* JADX INFO: renamed from: e */
    public static final a f86572e = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC16686t f86573a;

    /* JADX INFO: renamed from: b */
    public final C1536q f86574b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14411h f86575c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC16682p f86576d;

    /* JADX INFO: renamed from: o6.c$b */
    public static final class b extends AbstractC18255v {

        /* JADX INFO: renamed from: a */
        public Exception f86577a;

        public b(InterfaceC18262y0 interfaceC18262y0) {
            super(interfaceC18262y0);
        }

        /* JADX INFO: renamed from: g */
        public final Exception m83489g() {
            return this.f86577a;
        }

        @Override // p614rp.AbstractC18255v, p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws Exception {
            try {
                return super.read(c18231j, j10);
            } catch (Exception e10) {
                this.f86577a = e10;
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: o6.c$c */
    public static final class c implements InterfaceC16670j.a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC14411h f86578a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC16682p f86579b;

        public c(InterfaceC14411h interfaceC14411h, InterfaceC16682p interfaceC16682p) {
            this.f86578a = interfaceC14411h;
            this.f86579b = interfaceC16682p;
        }

        @Override // p508o6.InterfaceC16670j.a
        /* JADX INFO: renamed from: a */
        public InterfaceC16670j mo74618a(C17615q c17615q, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            return new C16656c(c17615q.m86025c(), c1536q, this.f86578a, this.f86579b);
        }
    }

    /* JADX INFO: renamed from: o6.c$d */
    @InterfaceC13435f(m71960c = "coil3.decode.BitmapFactoryDecoder", m71961f = "BitmapFactoryDecoder.kt", m71962l = {212, 40}, m71963m = "decode")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f86580h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f86581i;

        /* JADX INFO: renamed from: k */
        public int f86583k;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f86581i = obj;
            this.f86583k |= Integer.MIN_VALUE;
            return C16656c.this.mo74612a(this);
        }
    }

    public C16656c(InterfaceC16686t interfaceC16686t, C1536q c1536q, InterfaceC14411h interfaceC14411h, InterfaceC16682p interfaceC16682p) {
        this.f86573a = interfaceC16686t;
        this.f86574b = c1536q;
        this.f86575c = interfaceC14411h;
        this.f86576d = interfaceC16682p;
    }

    /* JADX INFO: renamed from: b */
    public static C16664g m83485b(C16656c c16656c) {
        return c16656c.m83488e(new BitmapFactory.Options());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p508o6.InterfaceC16670j
    /* JADX INFO: renamed from: a */
    public Object mo74612a(InterfaceC2014e<? super C16664g> interfaceC2014e) throws Throwable {
        d dVar;
        InterfaceC14411h interfaceC14411h;
        InterfaceC14411h interfaceC14411h2;
        Throwable th2;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f86583k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f86583k = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f86581i;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f86583k;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                interfaceC14411h = this.f86575c;
                dVar.f86580h = interfaceC14411h;
                dVar.f86583k = 1;
                if (interfaceC14411h.m75293b(dVar) != objM10689f) {
                }
                return objM10689f;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                interfaceC14411h2 = (InterfaceC14411h) dVar.f86580h;
                try {
                    C20234p.m95621b(obj);
                    C16664g c16664g = (C16664g) obj;
                    interfaceC14411h2.release();
                    return c16664g;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC14411h2.release();
                    throw th2;
                }
            }
            InterfaceC14411h interfaceC14411h3 = (InterfaceC14411h) dVar.f86580h;
            C20234p.m95621b(obj);
            interfaceC14411h = interfaceC14411h3;
            InterfaceC16556a interfaceC16556a = new InterfaceC16556a() { // from class: o6.b
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C16656c.m83485b(this.f86571a);
                }
            };
            dVar.f86580h = interfaceC14411h;
            dVar.f86583k = 2;
            Object objM98069c = C20922y1.m98069c(null, interfaceC16556a, dVar, 1, null);
            if (objM98069c != objM10689f) {
                interfaceC14411h2 = interfaceC14411h;
                obj = objM98069c;
                C16664g c16664g2 = (C16664g) obj;
                interfaceC14411h2.release();
                return c16664g2;
            }
            return objM10689f;
        } catch (Throwable th4) {
            interfaceC14411h2 = interfaceC14411h;
            th2 = th4;
            interfaceC14411h2.release();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m83486c(BitmapFactory.Options options, C16672k c16672k) {
        Bitmap.Config configM8106j = C1530k.m8106j(this.f86574b);
        if (c16672k.m83514b() || C16684r.m83527a(c16672k)) {
            configM8106j = C13873b.m73617e(configM8106j);
        }
        if (C1530k.m8104h(this.f86574b) && configM8106j == Bitmap.Config.ARGB_8888 && C15526s.m79938b(options.outMimeType, "image/jpeg")) {
            configM8106j = Bitmap.Config.RGB_565;
        }
        Bitmap.Config config = options.outConfig;
        Bitmap.Config config2 = Bitmap.Config.RGBA_F16;
        if (config == config2 && configM8106j != Bitmap.Config.HARDWARE) {
            configM8106j = config2;
        }
        options.inPreferredConfig = configM8106j;
    }

    /* JADX INFO: renamed from: d */
    public final void m83487d(BitmapFactory.Options options, C16672k c16672k) {
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i10 = C16684r.m83528b(c16672k) ? options.outHeight : options.outWidth;
        int i11 = C16684r.m83528b(c16672k) ? options.outWidth : options.outHeight;
        long jM83507b = C16668i.m83507b(i10, i11, this.f86574b.m8129k(), this.f86574b.m8128j(), C1527h.m8093f(this.f86574b));
        int iM73677c = C13894q.m73677c(jM83507b);
        int iM73678d = C13894q.m73678d(jM83507b);
        int iM83506a = C16668i.m83506a(i10, i11, iM73677c, iM73678d, this.f86574b.m8128j());
        options.inSampleSize = iM83506a;
        double dM83508c = C16668i.m83508c(((double) i10) / ((double) iM83506a), ((double) i11) / ((double) iM83506a), iM73677c, iM73678d, this.f86574b.m8128j());
        if (this.f86574b.m8127i() == EnumC2138c.INEXACT) {
            dM83508c = C18912h.m91894f(dM83508c, 1.0d);
        }
        boolean z10 = dM83508c == 1.0d;
        options.inScaled = !z10;
        if (z10) {
            return;
        }
        if (dM83508c > 1.0d) {
            options.inDensity = C17519b.m85530a(((double) Integer.MAX_VALUE) / dM83508c);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = C17519b.m85530a(((double) Integer.MAX_VALUE) * dM83508c);
        }
    }

    /* JADX INFO: renamed from: e */
    public final C16664g m83488e(BitmapFactory.Options options) throws Exception {
        b bVar = new b(this.f86573a.source());
        InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(bVar);
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(interfaceC18235lM88561d.peek().mo88662u1(), null, options);
        Exception excM83489g = bVar.m83489g();
        if (excM83489g != null) {
            throw excM83489g;
        }
        options.inJustDecodeBounds = false;
        C16683q c16683q = C16683q.f86620a;
        C16672k c16672kM83525a = c16683q.m83525a(options.outMimeType, interfaceC18235lM88561d, this.f86576d);
        Exception excM83489g2 = bVar.m83489g();
        if (excM83489g2 != null) {
            throw excM83489g2;
        }
        options.inMutable = false;
        if (C1530k.m8108l(this.f86574b) != null) {
            options.inPreferredColorSpace = C1530k.m8108l(this.f86574b);
        }
        options.inPremultiplied = C1530k.m8110n(this.f86574b);
        m83486c(options, c16672kM83525a);
        m83487d(options, c16672kM83525a);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(interfaceC18235lM88561d.mo88662u1(), null, options);
            C15099c.m78093a(interfaceC18235lM88561d, null);
            Exception excM83489g3 = bVar.m83489g();
            if (excM83489g3 != null) {
                throw excM83489g3;
            }
            if (bitmapDecodeStream == null) {
                C18248r0.m88772a("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                return null;
            }
            bitmapDecodeStream.setDensity(this.f86574b.m8121c().getResources().getDisplayMetrics().densityDpi);
            InterfaceC16420n interfaceC16420nM82656c = C16427u.m82656c(new BitmapDrawable(this.f86574b.m8121c().getResources(), c16683q.m83526b(bitmapDecodeStream, c16672kM83525a)));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z10 = false;
            }
            return new C16664g(interfaceC16420nM82656c, z10);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(interfaceC18235lM88561d, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: o6.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
