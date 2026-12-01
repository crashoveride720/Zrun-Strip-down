package p508o6;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.util.Size;
import bo.InterfaceC2014e;
import co.C2524c;
import kotlin.jvm.internal.C15504g0;
import p029b7.C1527h;
import p029b7.C1530k;
import p029b7.C1536q;
import p045c7.EnumC2138c;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p348g7.C13873b;
import p348g7.C13894q;
import p378hp.InterfaceC14411h;
import p465lo.C15829a;
import p490n6.C16427u;
import p490n6.InterfaceC16424r;
import p562po.C17519b;
import p571q6.C17615q;
import p614rp.C18248r0;
import p739xn.C20234p;

/* JADX INFO: renamed from: o6.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C16663f0 implements InterfaceC16670j {

    /* JADX INFO: renamed from: a */
    public final ImageDecoder.Source f86593a;

    /* JADX INFO: renamed from: b */
    public final AutoCloseable f86594b;

    /* JADX INFO: renamed from: c */
    public final C1536q f86595c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC14411h f86596d;

    /* JADX INFO: renamed from: o6.f0$a */
    public static final class a implements InterfaceC16670j.a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC14411h f86597a;

        public a(InterfaceC14411h interfaceC14411h) {
            this.f86597a = interfaceC14411h;
        }

        @Override // p508o6.InterfaceC16670j.a
        /* JADX INFO: renamed from: a */
        public InterfaceC16670j mo74618a(C17615q c17615q, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            ImageDecoder.Source sourceM83521b;
            if (m83500b(c1536q) && (sourceM83521b = C16681o0.m83521b(c17615q.m86025c(), c1536q, false)) != null) {
                return new C16663f0(sourceM83521b, c17615q.m86025c(), c1536q, this.f86597a);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m83500b(C1536q c1536q) {
            Bitmap.Config configM8106j = C1530k.m8106j(c1536q);
            return configM8106j == Bitmap.Config.ARGB_8888 || configM8106j == Bitmap.Config.HARDWARE;
        }
    }

    /* JADX INFO: renamed from: o6.f0$b */
    @InterfaceC13435f(m71960c = "coil3.decode.StaticImageDecoder", m71961f = "StaticImageDecoder.kt", m71962l = {168}, m71963m = "decode")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f86598h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f86599i;

        /* JADX INFO: renamed from: k */
        public int f86601k;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f86599i = obj;
            this.f86601k |= Integer.MIN_VALUE;
            return C16663f0.this.mo74612a(this);
        }
    }

    /* JADX INFO: renamed from: o6.f0$c */
    public static final class c implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C15504g0 f86603b;

        public c(C15504g0 c15504g0) {
            this.f86603b = c15504g0;
        }

        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jM83507b = C16668i.m83507b(width, height, C16663f0.this.f86595c.m8129k(), C16663f0.this.f86595c.m8128j(), C1527h.m8093f(C16663f0.this.f86595c));
            int iM73677c = C13894q.m73677c(jM83507b);
            int iM73678d = C13894q.m73678d(jM83507b);
            if (width > 0 && height > 0 && (width != iM73677c || height != iM73678d)) {
                double dM83509d = C16668i.m83509d(width, height, iM73677c, iM73678d, C16663f0.this.f86595c.m8128j());
                C15504g0 c15504g0 = this.f86603b;
                boolean z10 = dM83509d < 1.0d;
                c15504g0.f83328a = z10;
                if (z10 || C16663f0.this.f86595c.m8127i() == EnumC2138c.EXACT) {
                    imageDecoder.setTargetSize(C17519b.m85530a(((double) width) * dM83509d), C17519b.m85530a(dM83509d * ((double) height)));
                }
            }
            C16663f0.this.m83499e(imageDecoder);
        }
    }

    public C16663f0(ImageDecoder.Source source, AutoCloseable autoCloseable, C1536q c1536q, InterfaceC14411h interfaceC14411h) {
        this.f86593a = source;
        this.f86594b = autoCloseable;
        this.f86595c = c1536q;
        this.f86596d = interfaceC14411h;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m83496b(ImageDecoder.DecodeException decodeException) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p508o6.InterfaceC16670j
    /* JADX INFO: renamed from: a */
    public Object mo74612a(InterfaceC2014e<? super C16664g> interfaceC2014e) throws Throwable {
        b bVar;
        InterfaceC14411h interfaceC14411h;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f86601k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f86601k = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object obj = bVar.f86599i;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar.f86601k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC14411h interfaceC14411h2 = this.f86596d;
            bVar.f86598h = interfaceC14411h2;
            bVar.f86601k = 1;
            if (interfaceC14411h2.m75293b(bVar) == objM10689f) {
                return objM10689f;
            }
            interfaceC14411h = interfaceC14411h2;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            interfaceC14411h = (InterfaceC14411h) bVar.f86598h;
            C20234p.m95621b(obj);
        }
        try {
            AutoCloseable autoCloseable = this.f86594b;
            try {
                C15504g0 c15504g0 = new C15504g0();
                C16664g c16664g = new C16664g(C16427u.m82657d(ImageDecoder.decodeBitmap(this.f86593a, C16690x.m83541a(new c(c15504g0))), false, 1, null), c15504g0.f83328a);
                C15829a.m80880a(autoCloseable, null);
                interfaceC14411h.release();
                return c16664g;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15829a.m80880a(autoCloseable, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            interfaceC14411h.release();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m83499e(ImageDecoder imageDecoder) {
        imageDecoder.setOnPartialImageListener(new ImageDecoder$OnPartialImageListener() { // from class: o6.e0
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return C16663f0.m83496b(decodeException);
            }
        });
        imageDecoder.setAllocator(C13873b.m73616d(C1530k.m8106j(this.f86595c)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!C1530k.m8104h(this.f86595c) ? 1 : 0);
        if (C1530k.m8108l(this.f86595c) != null) {
            imageDecoder.setTargetColorSpace(C1530k.m8108l(this.f86595c));
        }
        imageDecoder.setUnpremultipliedRequired(!C1530k.m8110n(this.f86595c));
    }
}
