package p637t8;

import java.io.InputStream;
import java.net.URL;
import p477m8.C15927i;
import p624s8.C18424h;
import p624s8.C18435s;
import p624s8.InterfaceC18431o;
import p624s8.InterfaceC18432p;

/* JADX INFO: renamed from: t8.g */
/* JADX INFO: loaded from: classes3.dex */
public class C18745g implements InterfaceC18431o<URL, InputStream> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18431o<C18424h, InputStream> f95178a;

    /* JADX INFO: renamed from: t8.g$a */
    public static class a implements InterfaceC18432p<URL, InputStream> {
        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<URL, InputStream> mo89371d(C18435s c18435s) {
            return new C18745g(c18435s.m89443d(C18424h.class, InputStream.class));
        }
    }

    public C18745g(InterfaceC18431o<C18424h, InputStream> interfaceC18431o) {
        this.f95178a = interfaceC18431o;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<InputStream> mo89367b(URL url, int i10, int i11, C15927i c15927i) {
        return this.f95178a.mo89367b(new C18424h(url), i10, i11, c15927i);
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(URL url) {
        return true;
    }
}
