package p597r6;

import p508o6.C16668i;
import p614rp.C18241o;
import p614rp.InterfaceC18235l;

/* JADX INFO: renamed from: r6.j */
/* JADX INFO: loaded from: classes.dex */
public final class C18007j {

    /* JADX INFO: renamed from: a */
    public static final C18241o f92398a;

    /* JADX INFO: renamed from: b */
    public static final C18241o f92399b;

    /* JADX INFO: renamed from: c */
    public static final C18241o f92400c;

    /* JADX INFO: renamed from: d */
    public static final C18241o f92401d;

    /* JADX INFO: renamed from: e */
    public static final C18241o f92402e;

    /* JADX INFO: renamed from: f */
    public static final C18241o f92403f;

    /* JADX INFO: renamed from: g */
    public static final C18241o f92404g;

    /* JADX INFO: renamed from: h */
    public static final C18241o f92405h;

    /* JADX INFO: renamed from: i */
    public static final C18241o f92406i;

    static {
        C18241o.a aVar = C18241o.f93358d;
        f92398a = aVar.m88748d("GIF87a");
        f92399b = aVar.m88748d("GIF89a");
        f92400c = aVar.m88748d("RIFF");
        f92401d = aVar.m88748d("WEBP");
        f92402e = aVar.m88748d("VP8X");
        f92403f = aVar.m88748d("ftyp");
        f92404g = aVar.m88748d("msf1");
        f92405h = aVar.m88748d("hevc");
        f92406i = aVar.m88748d("hevx");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m87777a(C16668i c16668i, InterfaceC18235l interfaceC18235l) {
        if (m87780d(c16668i, interfaceC18235l)) {
            return interfaceC18235l.mo88619N0(8L, f92404g) || interfaceC18235l.mo88619N0(8L, f92405h) || interfaceC18235l.mo88619N0(8L, f92406i);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m87778b(C16668i c16668i, InterfaceC18235l interfaceC18235l) {
        return m87781e(c16668i, interfaceC18235l) && interfaceC18235l.mo88619N0(12L, f92402e) && interfaceC18235l.mo88625X(21L) && ((byte) (interfaceC18235l.mo88656q().m88610F(20L) & 2)) > 0;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m87779c(C16668i c16668i, InterfaceC18235l interfaceC18235l) {
        return interfaceC18235l.mo88619N0(0L, f92399b) || interfaceC18235l.mo88619N0(0L, f92398a);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m87780d(C16668i c16668i, InterfaceC18235l interfaceC18235l) {
        return interfaceC18235l.mo88619N0(4L, f92403f);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m87781e(C16668i c16668i, InterfaceC18235l interfaceC18235l) {
        return interfaceC18235l.mo88619N0(0L, f92400c) && interfaceC18235l.mo88619N0(8L, f92401d);
    }
}
