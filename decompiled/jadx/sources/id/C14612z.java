package id;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import java.util.Locale;
import java.util.Set;
import kg.AbstractC15357e0;
import kg.AbstractC15407z;
import ng.C16475f;
import p416jg.C14886i;
import p456ld.C15678a;
import p456ld.C15682c;
import p456ld.C15703m0;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: id.z */
/* JADX INFO: loaded from: classes3.dex */
public class C14612z implements InterfaceC18790i {

    /* JADX INFO: renamed from: A */
    @Deprecated
    public static final C14612z f79986A;

    /* JADX INFO: renamed from: B */
    public static final InterfaceC18790i.a<C14612z> f79987B;

    /* JADX INFO: renamed from: z */
    public static final C14612z f79988z;

    /* JADX INFO: renamed from: a */
    public final int f79989a;

    /* JADX INFO: renamed from: b */
    public final int f79990b;

    /* JADX INFO: renamed from: c */
    public final int f79991c;

    /* JADX INFO: renamed from: d */
    public final int f79992d;

    /* JADX INFO: renamed from: e */
    public final int f79993e;

    /* JADX INFO: renamed from: f */
    public final int f79994f;

    /* JADX INFO: renamed from: g */
    public final int f79995g;

    /* JADX INFO: renamed from: h */
    public final int f79996h;

    /* JADX INFO: renamed from: i */
    public final int f79997i;

    /* JADX INFO: renamed from: j */
    public final int f79998j;

    /* JADX INFO: renamed from: k */
    public final boolean f79999k;

    /* JADX INFO: renamed from: l */
    public final AbstractC15407z<String> f80000l;

    /* JADX INFO: renamed from: m */
    public final int f80001m;

    /* JADX INFO: renamed from: n */
    public final AbstractC15407z<String> f80002n;

    /* JADX INFO: renamed from: o */
    public final int f80003o;

    /* JADX INFO: renamed from: p */
    public final int f80004p;

    /* JADX INFO: renamed from: q */
    public final int f80005q;

    /* JADX INFO: renamed from: r */
    public final AbstractC15407z<String> f80006r;

    /* JADX INFO: renamed from: s */
    public final AbstractC15407z<String> f80007s;

    /* JADX INFO: renamed from: t */
    public final int f80008t;

    /* JADX INFO: renamed from: u */
    public final boolean f80009u;

    /* JADX INFO: renamed from: v */
    public final boolean f80010v;

    /* JADX INFO: renamed from: w */
    public final boolean f80011w;

    /* JADX INFO: renamed from: x */
    public final C14609w f80012x;

    /* JADX INFO: renamed from: y */
    public final AbstractC15357e0<Integer> f80013y;

    static {
        C14612z c14612zMo76050z = new a().mo76050z();
        f79988z = c14612zMo76050z;
        f79986A = c14612zMo76050z;
        f79987B = new InterfaceC18790i.a() { // from class: id.y
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return new C14612z.a(bundle).mo76050z();
            }
        };
    }

    public C14612z(a aVar) {
        this.f79989a = aVar.f80014a;
        this.f79990b = aVar.f80015b;
        this.f79991c = aVar.f80016c;
        this.f79992d = aVar.f80017d;
        this.f79993e = aVar.f80018e;
        this.f79994f = aVar.f80019f;
        this.f79995g = aVar.f80020g;
        this.f79996h = aVar.f80021h;
        this.f79997i = aVar.f80022i;
        this.f79998j = aVar.f80023j;
        this.f79999k = aVar.f80024k;
        this.f80000l = aVar.f80025l;
        this.f80001m = aVar.f80026m;
        this.f80002n = aVar.f80027n;
        this.f80003o = aVar.f80028o;
        this.f80004p = aVar.f80029p;
        this.f80005q = aVar.f80030q;
        this.f80006r = aVar.f80031r;
        this.f80007s = aVar.f80032s;
        this.f80008t = aVar.f80033t;
        this.f80009u = aVar.f80034u;
        this.f80010v = aVar.f80035v;
        this.f80011w = aVar.f80036w;
        this.f80012x = aVar.f80037x;
        this.f80013y = aVar.f80038y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static String m76094d(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: c */
    public a mo76000c() {
        return new a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C14612z c14612z = (C14612z) obj;
            if (this.f79989a == c14612z.f79989a && this.f79990b == c14612z.f79990b && this.f79991c == c14612z.f79991c && this.f79992d == c14612z.f79992d && this.f79993e == c14612z.f79993e && this.f79994f == c14612z.f79994f && this.f79995g == c14612z.f79995g && this.f79996h == c14612z.f79996h && this.f79999k == c14612z.f79999k && this.f79997i == c14612z.f79997i && this.f79998j == c14612z.f79998j && this.f80000l.equals(c14612z.f80000l) && this.f80001m == c14612z.f80001m && this.f80002n.equals(c14612z.f80002n) && this.f80003o == c14612z.f80003o && this.f80004p == c14612z.f80004p && this.f80005q == c14612z.f80005q && this.f80006r.equals(c14612z.f80006r) && this.f80007s.equals(c14612z.f80007s) && this.f80008t == c14612z.f80008t && this.f80009u == c14612z.f80009u && this.f80010v == c14612z.f80010v && this.f80011w == c14612z.f80011w && this.f80012x.equals(c14612z.f80012x) && this.f80013y.equals(c14612z.f80013y)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((this.f79989a + 31) * 31) + this.f79990b) * 31) + this.f79991c) * 31) + this.f79992d) * 31) + this.f79993e) * 31) + this.f79994f) * 31) + this.f79995g) * 31) + this.f79996h) * 31) + (this.f79999k ? 1 : 0)) * 31) + this.f79997i) * 31) + this.f79998j) * 31) + this.f80000l.hashCode()) * 31) + this.f80001m) * 31) + this.f80002n.hashCode()) * 31) + this.f80003o) * 31) + this.f80004p) * 31) + this.f80005q) * 31) + this.f80006r.hashCode()) * 31) + this.f80007s.hashCode()) * 31) + this.f80008t) * 31) + (this.f80009u ? 1 : 0)) * 31) + (this.f80010v ? 1 : 0)) * 31) + (this.f80011w ? 1 : 0)) * 31) + this.f80012x.hashCode()) * 31) + this.f80013y.hashCode();
    }

    /* JADX INFO: renamed from: id.z$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f80014a;

        /* JADX INFO: renamed from: b */
        public int f80015b;

        /* JADX INFO: renamed from: c */
        public int f80016c;

        /* JADX INFO: renamed from: d */
        public int f80017d;

        /* JADX INFO: renamed from: e */
        public int f80018e;

        /* JADX INFO: renamed from: f */
        public int f80019f;

        /* JADX INFO: renamed from: g */
        public int f80020g;

        /* JADX INFO: renamed from: h */
        public int f80021h;

        /* JADX INFO: renamed from: i */
        public int f80022i;

        /* JADX INFO: renamed from: j */
        public int f80023j;

        /* JADX INFO: renamed from: k */
        public boolean f80024k;

        /* JADX INFO: renamed from: l */
        public AbstractC15407z<String> f80025l;

        /* JADX INFO: renamed from: m */
        public int f80026m;

        /* JADX INFO: renamed from: n */
        public AbstractC15407z<String> f80027n;

        /* JADX INFO: renamed from: o */
        public int f80028o;

        /* JADX INFO: renamed from: p */
        public int f80029p;

        /* JADX INFO: renamed from: q */
        public int f80030q;

        /* JADX INFO: renamed from: r */
        public AbstractC15407z<String> f80031r;

        /* JADX INFO: renamed from: s */
        public AbstractC15407z<String> f80032s;

        /* JADX INFO: renamed from: t */
        public int f80033t;

        /* JADX INFO: renamed from: u */
        public boolean f80034u;

        /* JADX INFO: renamed from: v */
        public boolean f80035v;

        /* JADX INFO: renamed from: w */
        public boolean f80036w;

        /* JADX INFO: renamed from: x */
        public C14609w f80037x;

        /* JADX INFO: renamed from: y */
        public AbstractC15357e0<Integer> f80038y;

        public a(Bundle bundle) {
            String strM76094d = C14612z.m76094d(6);
            C14612z c14612z = C14612z.f79988z;
            this.f80014a = bundle.getInt(strM76094d, c14612z.f79989a);
            this.f80015b = bundle.getInt(C14612z.m76094d(7), c14612z.f79990b);
            this.f80016c = bundle.getInt(C14612z.m76094d(8), c14612z.f79991c);
            this.f80017d = bundle.getInt(C14612z.m76094d(9), c14612z.f79992d);
            this.f80018e = bundle.getInt(C14612z.m76094d(10), c14612z.f79993e);
            this.f80019f = bundle.getInt(C14612z.m76094d(11), c14612z.f79994f);
            this.f80020g = bundle.getInt(C14612z.m76094d(12), c14612z.f79995g);
            this.f80021h = bundle.getInt(C14612z.m76094d(13), c14612z.f79996h);
            this.f80022i = bundle.getInt(C14612z.m76094d(14), c14612z.f79997i);
            this.f80023j = bundle.getInt(C14612z.m76094d(15), c14612z.f79998j);
            this.f80024k = bundle.getBoolean(C14612z.m76094d(16), c14612z.f79999k);
            this.f80025l = AbstractC15407z.m79737y((String[]) C14886i.m77269a(bundle.getStringArray(C14612z.m76094d(17)), new String[0]));
            this.f80026m = bundle.getInt(C14612z.m76094d(26), c14612z.f80001m);
            this.f80027n = m76095B((String[]) C14886i.m77269a(bundle.getStringArray(C14612z.m76094d(1)), new String[0]));
            this.f80028o = bundle.getInt(C14612z.m76094d(2), c14612z.f80003o);
            this.f80029p = bundle.getInt(C14612z.m76094d(18), c14612z.f80004p);
            this.f80030q = bundle.getInt(C14612z.m76094d(19), c14612z.f80005q);
            this.f80031r = AbstractC15407z.m79737y((String[]) C14886i.m77269a(bundle.getStringArray(C14612z.m76094d(20)), new String[0]));
            this.f80032s = m76095B((String[]) C14886i.m77269a(bundle.getStringArray(C14612z.m76094d(3)), new String[0]));
            this.f80033t = bundle.getInt(C14612z.m76094d(4), c14612z.f80008t);
            this.f80034u = bundle.getBoolean(C14612z.m76094d(5), c14612z.f80009u);
            this.f80035v = bundle.getBoolean(C14612z.m76094d(21), c14612z.f80010v);
            this.f80036w = bundle.getBoolean(C14612z.m76094d(22), c14612z.f80011w);
            this.f80037x = (C14609w) C15682c.m80467f(C14609w.f79980c, bundle.getBundle(C14612z.m76094d(23)), C14609w.f79979b);
            this.f80038y = AbstractC15357e0.m79450u(C16475f.m82780c((int[]) C14886i.m77269a(bundle.getIntArray(C14612z.m76094d(25)), new int[0])));
        }

        /* JADX INFO: renamed from: B */
        public static AbstractC15407z<String> m76095B(String[] strArr) {
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (String str : (String[]) C15678a.m80393e(strArr)) {
                aVarM79731s.mo79454a(C15703m0.m80663x0((String) C15678a.m80393e(str)));
            }
            return aVarM79731s.m79747m();
        }

        /* JADX INFO: renamed from: A */
        public final void m76121A(C14612z c14612z) {
            this.f80014a = c14612z.f79989a;
            this.f80015b = c14612z.f79990b;
            this.f80016c = c14612z.f79991c;
            this.f80017d = c14612z.f79992d;
            this.f80018e = c14612z.f79993e;
            this.f80019f = c14612z.f79994f;
            this.f80020g = c14612z.f79995g;
            this.f80021h = c14612z.f79996h;
            this.f80022i = c14612z.f79997i;
            this.f80023j = c14612z.f79998j;
            this.f80024k = c14612z.f79999k;
            this.f80025l = c14612z.f80000l;
            this.f80026m = c14612z.f80001m;
            this.f80027n = c14612z.f80002n;
            this.f80028o = c14612z.f80003o;
            this.f80029p = c14612z.f80004p;
            this.f80030q = c14612z.f80005q;
            this.f80031r = c14612z.f80006r;
            this.f80032s = c14612z.f80007s;
            this.f80033t = c14612z.f80008t;
            this.f80034u = c14612z.f80009u;
            this.f80035v = c14612z.f80010v;
            this.f80036w = c14612z.f80011w;
            this.f80037x = c14612z.f80012x;
            this.f80038y = c14612z.f80013y;
        }

        /* JADX INFO: renamed from: C */
        public a m76122C(C14612z c14612z) {
            m76121A(c14612z);
            return this;
        }

        /* JADX INFO: renamed from: D */
        public a mo76021D(Set<Integer> set) {
            this.f80038y = AbstractC15357e0.m79450u(set);
            return this;
        }

        /* JADX INFO: renamed from: E */
        public a mo76022E(Context context) {
            if (C15703m0.f83822a >= 19) {
                m76123F(context);
            }
            return this;
        }

        /* JADX INFO: renamed from: F */
        public final void m76123F(Context context) {
            CaptioningManager captioningManager;
            if ((C15703m0.f83822a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f80033t = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f80032s = AbstractC15407z.m79720D(C15703m0.m80608S(locale));
                }
            }
        }

        /* JADX INFO: renamed from: G */
        public a mo76023G(C14609w c14609w) {
            this.f80037x = c14609w;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public a mo76024H(int i10, int i11, boolean z10) {
            this.f80022i = i10;
            this.f80023j = i11;
            this.f80024k = z10;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public a mo76025I(Context context, boolean z10) {
            Point pointM80591I = C15703m0.m80591I(context);
            return mo76024H(pointM80591I.x, pointM80591I.y, z10);
        }

        /* JADX INFO: renamed from: z */
        public C14612z mo76050z() {
            return new C14612z(this);
        }

        public a(Context context) {
            this();
            mo76022E(context);
            mo76025I(context, true);
        }

        public a(C14612z c14612z) {
            m76121A(c14612z);
        }

        @Deprecated
        public a() {
            this.f80014a = Integer.MAX_VALUE;
            this.f80015b = Integer.MAX_VALUE;
            this.f80016c = Integer.MAX_VALUE;
            this.f80017d = Integer.MAX_VALUE;
            this.f80022i = Integer.MAX_VALUE;
            this.f80023j = Integer.MAX_VALUE;
            this.f80024k = true;
            this.f80025l = AbstractC15407z.m79719C();
            this.f80026m = 0;
            this.f80027n = AbstractC15407z.m79719C();
            this.f80028o = 0;
            this.f80029p = Integer.MAX_VALUE;
            this.f80030q = Integer.MAX_VALUE;
            this.f80031r = AbstractC15407z.m79719C();
            this.f80032s = AbstractC15407z.m79719C();
            this.f80033t = 0;
            this.f80034u = false;
            this.f80035v = false;
            this.f80036w = false;
            this.f80037x = C14609w.f79979b;
            this.f80038y = AbstractC15357e0.m79452y();
        }
    }
}
