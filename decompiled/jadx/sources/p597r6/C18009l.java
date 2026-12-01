package p597r6;

import android.graphics.Bitmap;
import android.graphics.Movie;
import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p029b7.C1530k;
import p029b7.C1536q;
import p348g7.C13873b;
import p465lo.C15829a;
import p490n6.C16427u;
import p490n6.InterfaceC16424r;
import p508o6.C16664g;
import p508o6.C16668i;
import p508o6.InterfaceC16670j;
import p508o6.InterfaceC16686t;
import p571q6.C17615q;
import p614rp.C18248r0;
import p622s6.C18405b;
import p622s6.C18408e;
import p739xn.C20221e0;
import p766yo.C20922y1;

/* JADX INFO: renamed from: r6.l */
/* JADX INFO: loaded from: classes.dex */
public final class C18009l implements InterfaceC16670j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16686t f92408a;

    /* JADX INFO: renamed from: b */
    public final C1536q f92409b;

    /* JADX INFO: renamed from: c */
    public final boolean f92410c;

    public C18009l(InterfaceC16686t interfaceC16686t, C1536q c1536q, boolean z10) {
        this.f92408a = interfaceC16686t;
        this.f92409b = c1536q;
        this.f92410c = z10;
    }

    /* JADX INFO: renamed from: b */
    public static C16664g m87782b(C18009l c18009l) throws Exception {
        Bitmap.Config configM8106j;
        InterfaceC16686t interfaceC16686tM89338a = C18405b.m89338a(c18009l.f92408a, c18009l.f92410c);
        try {
            Movie movieDecodeStream = Movie.decodeStream(interfaceC16686tM89338a.source().mo88662u1());
            C15829a.m80880a(interfaceC16686tM89338a, null);
            if (movieDecodeStream == null || movieDecodeStream.width() <= 0 || movieDecodeStream.height() <= 0) {
                C18248r0.m88772a("Failed to decode GIF.");
                return null;
            }
            if (movieDecodeStream.isOpaque() && C1530k.m8104h(c18009l.f92409b)) {
                configM8106j = Bitmap.Config.RGB_565;
            } else {
                configM8106j = C13873b.m73616d(C1530k.m8106j(c18009l.f92409b)) ? Bitmap.Config.ARGB_8888 : C1530k.m8106j(c18009l.f92409b);
            }
            C18011n c18011n = new C18011n(movieDecodeStream, configM8106j, c18009l.f92409b.m8128j());
            c18011n.m87791e(C18010m.m87786d(c18009l.f92409b));
            InterfaceC16556a<C20221e0> interfaceC16556aM87785c = C18010m.m87785c(c18009l.f92409b);
            InterfaceC16556a<C20221e0> interfaceC16556aM87784b = C18010m.m87784b(c18009l.f92409b);
            if (interfaceC16556aM87785c != null || interfaceC16556aM87784b != null) {
                c18011n.m87789c(C18408e.m89341c(interfaceC16556aM87785c, interfaceC16556aM87784b));
            }
            c18011n.m87790d(C18010m.m87783a(c18009l.f92409b));
            return new C16664g(C16427u.m82656c(c18011n), false);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC16686tM89338a, th2);
                throw th3;
            }
        }
    }

    @Override // p508o6.InterfaceC16670j
    /* JADX INFO: renamed from: a */
    public Object mo74612a(InterfaceC2014e<? super C16664g> interfaceC2014e) {
        return C20922y1.m98069c(null, new InterfaceC16556a() { // from class: r6.k
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C18009l.m87782b(this.f92407a);
            }
        }, interfaceC2014e, 1, null);
    }

    /* JADX INFO: renamed from: r6.l$a */
    public static final class a implements InterfaceC16670j.a {

        /* JADX INFO: renamed from: a */
        public final boolean f92411a;

        public /* synthetic */ a(boolean z10, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? true : z10);
        }

        @Override // p508o6.InterfaceC16670j.a
        /* JADX INFO: renamed from: a */
        public InterfaceC16670j mo74618a(C17615q c17615q, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            if (C18007j.m87779c(C16668i.f86606a, c17615q.m86025c().source())) {
                return new C18009l(c17615q.m86025c(), c1536q, this.f92411a);
            }
            return null;
        }

        public a(boolean z10) {
            this.f92411a = z10;
        }
    }
}
