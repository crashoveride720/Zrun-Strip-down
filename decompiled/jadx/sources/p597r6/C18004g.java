package p597r6;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Size;
import bo.InterfaceC2014e;
import co.C2524c;
import com.p259uc.crashsdk.export.ExitType;
import java.nio.ByteBuffer;
import jo.C15099c;
import kotlin.jvm.internal.C15504g0;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p029b7.C1527h;
import p029b7.C1530k;
import p029b7.C1536q;
import p045c7.C2143h;
import p045c7.EnumC2138c;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p348g7.C13873b;
import p348g7.C13894q;
import p465lo.C15829a;
import p490n6.C16427u;
import p490n6.InterfaceC16424r;
import p508o6.C16664g;
import p508o6.C16668i;
import p508o6.C16681o0;
import p508o6.C16690x;
import p508o6.InterfaceC16670j;
import p508o6.InterfaceC16686t;
import p562po.C17519b;
import p571q6.C17615q;
import p614rp.C18248r0;
import p614rp.InterfaceC18235l;
import p622s6.C18405b;
import p622s6.C18408e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20922y1;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: r6.g */
/* JADX INFO: loaded from: classes.dex */
public final class C18004g implements InterfaceC16670j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16686t f92378a;

    /* JADX INFO: renamed from: b */
    public final C1536q f92379b;

    /* JADX INFO: renamed from: c */
    public final boolean f92380c;

    /* JADX INFO: renamed from: r6.g$b */
    @InterfaceC13435f(m71960c = "coil3.gif.AnimatedImageDecoder", m71961f = "AnimatedImageDecoder.kt", m71962l = {57, ExitType.UNEXP_BACKGROUND_CRASH}, m71963m = "decode")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f92382h;

        /* JADX INFO: renamed from: i */
        public Object f92383i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f92384j;

        /* JADX INFO: renamed from: l */
        public int f92386l;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f92384j = obj;
            this.f92386l |= Integer.MIN_VALUE;
            return C18004g.this.mo74612a(this);
        }
    }

    /* JADX INFO: renamed from: r6.g$c */
    public static final class c implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C15504g0 f92388b;

        public c(C15504g0 c15504g0) {
            this.f92388b = c15504g0;
        }

        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jM83507b = C16668i.m83507b(width, height, C18004g.this.f92379b.m8129k(), C18004g.this.f92379b.m8128j(), C1527h.m8093f(C18004g.this.f92379b));
            int iM73677c = C13894q.m73677c(jM83507b);
            int iM73678d = C13894q.m73678d(jM83507b);
            if (width > 0 && height > 0 && (width != iM73677c || height != iM73678d)) {
                double dM83509d = C16668i.m83509d(width, height, iM73677c, iM73678d, C18004g.this.f92379b.m8128j());
                C15504g0 c15504g0 = this.f92388b;
                boolean z10 = dM83509d < 1.0d;
                c15504g0.f83328a = z10;
                if (z10 || C18004g.this.f92379b.m8127i() == EnumC2138c.EXACT) {
                    imageDecoder.setTargetSize(C17519b.m85530a(((double) width) * dM83509d), C17519b.m85530a(dM83509d * ((double) height)));
                }
            }
            C18004g.this.m87772f(imageDecoder);
        }
    }

    /* JADX INFO: renamed from: r6.g$d */
    @InterfaceC13435f(m71960c = "coil3.gif.AnimatedImageDecoder", m71961f = "AnimatedImageDecoder.kt", m71962l = {132}, m71963m = "wrapDrawable")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f92389h;

        /* JADX INFO: renamed from: i */
        public Object f92390i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f92391j;

        /* JADX INFO: renamed from: l */
        public int f92393l;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f92391j = obj;
            this.f92393l |= Integer.MIN_VALUE;
            return C18004g.this.m87773g(null, this);
        }
    }

    /* JADX INFO: renamed from: r6.g$e */
    @InterfaceC13435f(m71960c = "coil3.gif.AnimatedImageDecoder$wrapDrawable$2", m71961f = "AnimatedImageDecoder.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f92394h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Drawable f92395i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f92396j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f92397k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Drawable drawable, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f92395i = drawable;
            this.f92396j = interfaceC16556a;
            this.f92397k = interfaceC16556a2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f92395i, this.f92396j, this.f92397k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f92394h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C18000c.m87765a(this.f92395i).registerAnimationCallback(C18408e.m89340b(this.f92396j, this.f92397k));
            return C20221e0.f100007a;
        }
    }

    public C18004g(InterfaceC16686t interfaceC16686t, C1536q c1536q, boolean z10) {
        this.f92378a = interfaceC16686t;
        this.f92379b = c1536q;
        this.f92380c = z10;
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m87768b(C18004g c18004g, C15504g0 c15504g0) throws Exception {
        InterfaceC16686t interfaceC16686tM89338a = C18405b.m89338a(c18004g.f92378a, c18004g.f92380c);
        try {
            ImageDecoder.Source sourceM83521b = C16681o0.m83521b(interfaceC16686tM89338a, c18004g.f92379b, true);
            if (sourceM83521b == null) {
                InterfaceC18235l interfaceC18235lSource = interfaceC16686tM89338a.source();
                try {
                    ByteBuffer byteBufferM89344f = C18408e.m89344f(interfaceC18235lSource);
                    C15099c.m78093a(interfaceC18235lSource, null);
                    sourceM83521b = ImageDecoder.createSource(byteBufferM89344f);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(interfaceC18235lSource, th2);
                        throw th3;
                    }
                }
            }
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceM83521b, C16690x.m83541a(c18004g.new c(c15504g0)));
            C15829a.m80880a(interfaceC16686tM89338a, null);
            return drawableDecodeDrawable;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C15829a.m80880a(interfaceC16686tM89338a, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m87772f(ImageDecoder imageDecoder) {
        imageDecoder.setAllocator(C13873b.m73616d(C1530k.m8106j(this.f92379b)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!C1530k.m8104h(this.f92379b) ? 1 : 0);
        if (C1530k.m8108l(this.f92379b) != null) {
            imageDecoder.setTargetColorSpace(C1530k.m8108l(this.f92379b));
        }
        InterfaceC18006i interfaceC18006iM87783a = C18010m.m87783a(this.f92379b);
        imageDecoder.setPostProcessor(interfaceC18006iM87783a != null ? C18408e.m89342d(interfaceC18006iM87783a) : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p508o6.InterfaceC16670j
    /* JADX INFO: renamed from: a */
    public Object mo74612a(InterfaceC2014e<? super C16664g> interfaceC2014e) throws Throwable {
        b bVar;
        C15504g0 c15504g0;
        C18004g c18004g;
        C15504g0 c15504g1;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f92386l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f92386l = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object objM87773g = bVar.f92384j;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar.f92386l;
        if (i11 != 0) {
            if (i11 == 1) {
                c15504g0 = (C15504g0) bVar.f92383i;
                c18004g = (C18004g) bVar.f92382h;
                C20234p.m95621b(objM87773g);
            } else {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c15504g1 = (C15504g0) bVar.f92382h;
                C20234p.m95621b(objM87773g);
            }
            return new C16664g(C16427u.m82656c((Drawable) objM87773g), c15504g1.f83328a);
        }
        C20234p.m95621b(objM87773g);
        final C15504g0 c15504g2 = new C15504g0();
        InterfaceC16556a interfaceC16556a = new InterfaceC16556a() { // from class: r6.f
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C18004g.m87768b(this.f92376a, c15504g2);
            }
        };
        bVar.f92382h = this;
        bVar.f92383i = c15504g2;
        bVar.f92386l = 1;
        Object objM98069c = C20922y1.m98069c(null, interfaceC16556a, bVar, 1, null);
        if (objM98069c != objM10689f) {
            c15504g0 = c15504g2;
            objM87773g = objM98069c;
            c18004g = this;
        }
        return objM10689f;
        bVar.f92382h = c15504g0;
        bVar.f92383i = null;
        bVar.f92386l = 2;
        objM87773g = c18004g.m87773g((Drawable) objM87773g, bVar);
        if (objM87773g != objM10689f) {
            c15504g1 = c15504g0;
            return new C16664g(C16427u.m82656c((Drawable) objM87773g), c15504g1.f83328a);
        }
        return objM10689f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m87773g(Drawable drawable, InterfaceC2014e<? super Drawable> interfaceC2014e) throws Throwable {
        d dVar;
        C18004g c18004g;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f92393l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f92393l = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f92391j;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f92393l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            if (!C17999b.m87764a(drawable)) {
                return drawable;
            }
            C18000c.m87765a(drawable).setRepeatCount(C18010m.m87786d(this.f92379b));
            InterfaceC16556a<C20221e0> interfaceC16556aM87785c = C18010m.m87785c(this.f92379b);
            InterfaceC16556a<C20221e0> interfaceC16556aM87784b = C18010m.m87784b(this.f92379b);
            if (interfaceC16556aM87785c != null || interfaceC16556aM87784b != null) {
                AbstractC20875m2 abstractC20875m2Mo97983C1 = C20834e1.m97805c().mo97983C1();
                e eVar = new e(drawable, interfaceC16556aM87785c, interfaceC16556aM87784b, null);
                dVar.f92389h = this;
                dVar.f92390i = drawable;
                dVar.f92393l = 1;
                if (C20842g.m97842g(abstractC20875m2Mo97983C1, eVar, dVar) == objM10689f) {
                    return objM10689f;
                }
            }
            c18004g = this;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            drawable = (Drawable) dVar.f92390i;
            c18004g = (C18004g) dVar.f92389h;
            C20234p.m95621b(obj);
        }
        return new C2143h(drawable, c18004g.f92379b.m8128j());
    }

    /* JADX INFO: renamed from: r6.g$a */
    public static final class a implements InterfaceC16670j.a {

        /* JADX INFO: renamed from: a */
        public final boolean f92381a;

        public /* synthetic */ a(boolean z10, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? Build.VERSION.SDK_INT < 34 : z10);
        }

        @Override // p508o6.InterfaceC16670j.a
        /* JADX INFO: renamed from: a */
        public InterfaceC16670j mo74618a(C17615q c17615q, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            if (m87774b(c17615q.m86025c().source())) {
                return new C18004g(c17615q.m86025c(), c1536q, this.f92381a);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m87774b(InterfaceC18235l interfaceC18235l) {
            C16668i c16668i = C16668i.f86606a;
            if (C18007j.m87779c(c16668i, interfaceC18235l) || C18007j.m87778b(c16668i, interfaceC18235l)) {
                return true;
            }
            return Build.VERSION.SDK_INT >= 30 && C18007j.m87777a(c16668i, interfaceC18235l);
        }

        public a(boolean z10) {
            this.f92381a = z10;
        }
    }
}
