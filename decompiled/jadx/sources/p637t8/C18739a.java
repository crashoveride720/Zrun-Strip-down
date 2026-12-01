package p637t8;

import com.bumptech.glide.load.data.C8223j;
import java.io.InputStream;
import p477m8.C15926h;
import p477m8.C15927i;
import p624s8.C18424h;
import p624s8.C18430n;
import p624s8.C18435s;
import p624s8.InterfaceC18431o;
import p624s8.InterfaceC18432p;

/* JADX INFO: renamed from: t8.a */
/* JADX INFO: loaded from: classes3.dex */
public class C18739a implements InterfaceC18431o<C18424h, InputStream> {

    /* JADX INFO: renamed from: b */
    public static final C15926h<Integer> f95154b = C15926h.m81368f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a */
    public final C18430n<C18424h, C18424h> f95155a;

    /* JADX INFO: renamed from: t8.a$a */
    public static class a implements InterfaceC18432p<C18424h, InputStream> {

        /* JADX INFO: renamed from: a */
        public final C18430n<C18424h, C18424h> f95156a = new C18430n<>(500);

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<C18424h, InputStream> mo89371d(C18435s c18435s) {
            return new C18739a(this.f95156a);
        }
    }

    public C18739a(C18430n<C18424h, C18424h> c18430n) {
        this.f95155a = c18430n;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<InputStream> mo89367b(C18424h c18424h, int i10, int i11, C15927i c15927i) {
        C18430n<C18424h, C18424h> c18430n = this.f95155a;
        if (c18430n != null) {
            C18424h c18424hM89424a = c18430n.m89424a(c18424h, 0, 0);
            if (c18424hM89424a == null) {
                this.f95155a.m89425b(c18424h, 0, 0, c18424h);
            } else {
                c18424h = c18424hM89424a;
            }
        }
        return new InterfaceC18431o.a<>(c18424h, new C8223j(c18424h, ((Integer) c15927i.m81374a(f95154b)).intValue()));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(C18424h c18424h) {
        return true;
    }
}
