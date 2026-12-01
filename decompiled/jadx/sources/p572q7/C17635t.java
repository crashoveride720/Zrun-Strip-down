package p572q7;

import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import com.baidu.p055ar.C3091e0;
import p432k7.C15265u;
import p432k7.InterfaceC15247c;
import p554p7.C17401b;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.t */
/* JADX INFO: loaded from: classes.dex */
public class C17635t implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90152a;

    /* JADX INFO: renamed from: b */
    public final a f90153b;

    /* JADX INFO: renamed from: c */
    public final C17401b f90154c;

    /* JADX INFO: renamed from: d */
    public final C17401b f90155d;

    /* JADX INFO: renamed from: e */
    public final C17401b f90156e;

    /* JADX INFO: renamed from: f */
    public final boolean f90157f;

    /* JADX INFO: renamed from: q7.t$a */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        /* JADX INFO: renamed from: b */
        public static a m86136b(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            C3091e0.m13616a("Unknown trim path type ", i10);
            return null;
        }
    }

    public C17635t(String str, a aVar, C17401b c17401b, C17401b c17401b2, C17401b c17401b3, boolean z10) {
        this.f90152a = str;
        this.f90153b = aVar;
        this.f90154c = c17401b;
        this.f90155d = c17401b2;
        this.f90156e = c17401b3;
        this.f90157f = z10;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15265u(abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public C17401b m86129b() {
        return this.f90155d;
    }

    /* JADX INFO: renamed from: c */
    public String m86130c() {
        return this.f90152a;
    }

    /* JADX INFO: renamed from: d */
    public C17401b m86131d() {
        return this.f90156e;
    }

    /* JADX INFO: renamed from: e */
    public C17401b m86132e() {
        return this.f90154c;
    }

    /* JADX INFO: renamed from: f */
    public a m86133f() {
        return this.f90153b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m86134g() {
        return this.f90157f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f90154c + ", end: " + this.f90155d + ", offset: " + this.f90156e + "}";
    }
}
