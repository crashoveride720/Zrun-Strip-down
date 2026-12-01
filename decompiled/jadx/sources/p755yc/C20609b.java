package p755yc;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import p416jg.C14888k;
import p456ld.C15678a;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: yc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C20609b implements InterfaceC18790i {

    /* JADX INFO: renamed from: r */
    public static final C20609b f101388r = new b().m97174o("").m97160a();

    /* JADX INFO: renamed from: s */
    public static final InterfaceC18790i.a<C20609b> f101389s = new InterfaceC18790i.a() { // from class: yc.a
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C20609b.m97157c(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final CharSequence f101390a;

    /* JADX INFO: renamed from: b */
    public final Layout.Alignment f101391b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f101392c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f101393d;

    /* JADX INFO: renamed from: e */
    public final float f101394e;

    /* JADX INFO: renamed from: f */
    public final int f101395f;

    /* JADX INFO: renamed from: g */
    public final int f101396g;

    /* JADX INFO: renamed from: h */
    public final float f101397h;

    /* JADX INFO: renamed from: i */
    public final int f101398i;

    /* JADX INFO: renamed from: j */
    public final float f101399j;

    /* JADX INFO: renamed from: k */
    public final float f101400k;

    /* JADX INFO: renamed from: l */
    public final boolean f101401l;

    /* JADX INFO: renamed from: m */
    public final int f101402m;

    /* JADX INFO: renamed from: n */
    public final int f101403n;

    /* JADX INFO: renamed from: o */
    public final float f101404o;

    /* JADX INFO: renamed from: p */
    public final int f101405p;

    /* JADX INFO: renamed from: q */
    public final float f101406q;

    public C20609b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15) {
        if (charSequence == null) {
            C15678a.m80393e(bitmap);
        } else {
            C15678a.m80389a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f101390a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f101390a = charSequence.toString();
        } else {
            this.f101390a = null;
        }
        this.f101391b = alignment;
        this.f101392c = alignment2;
        this.f101393d = bitmap;
        this.f101394e = f10;
        this.f101395f = i10;
        this.f101396g = i11;
        this.f101397h = f11;
        this.f101398i = i12;
        this.f101399j = f13;
        this.f101400k = f14;
        this.f101401l = z10;
        this.f101402m = i14;
        this.f101403n = i13;
        this.f101404o = f12;
        this.f101405p = i15;
        this.f101406q = f15;
    }

    /* JADX INFO: renamed from: c */
    public static final C20609b m97157c(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(m97158d(0));
        if (charSequence != null) {
            bVar.m97174o(charSequence);
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(m97158d(1));
        if (alignment != null) {
            bVar.m97175p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(m97158d(2));
        if (alignment2 != null) {
            bVar.m97169j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(m97158d(3));
        if (bitmap != null) {
            bVar.m97165f(bitmap);
        }
        if (bundle.containsKey(m97158d(4)) && bundle.containsKey(m97158d(5))) {
            bVar.m97167h(bundle.getFloat(m97158d(4)), bundle.getInt(m97158d(5)));
        }
        if (bundle.containsKey(m97158d(6))) {
            bVar.m97168i(bundle.getInt(m97158d(6)));
        }
        if (bundle.containsKey(m97158d(7))) {
            bVar.m97170k(bundle.getFloat(m97158d(7)));
        }
        if (bundle.containsKey(m97158d(8))) {
            bVar.m97171l(bundle.getInt(m97158d(8)));
        }
        if (bundle.containsKey(m97158d(10)) && bundle.containsKey(m97158d(9))) {
            bVar.m97176q(bundle.getFloat(m97158d(10)), bundle.getInt(m97158d(9)));
        }
        if (bundle.containsKey(m97158d(11))) {
            bVar.m97173n(bundle.getFloat(m97158d(11)));
        }
        if (bundle.containsKey(m97158d(12))) {
            bVar.m97166g(bundle.getFloat(m97158d(12)));
        }
        if (bundle.containsKey(m97158d(13))) {
            bVar.m97178s(bundle.getInt(m97158d(13)));
        }
        if (!bundle.getBoolean(m97158d(14), false)) {
            bVar.m97161b();
        }
        if (bundle.containsKey(m97158d(15))) {
            bVar.m97177r(bundle.getInt(m97158d(15)));
        }
        if (bundle.containsKey(m97158d(16))) {
            bVar.m97172m(bundle.getFloat(m97158d(16)));
        }
        return bVar.m97160a();
    }

    /* JADX INFO: renamed from: d */
    private static String m97158d(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: b */
    public b m97159b() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20609b.class == obj.getClass()) {
            C20609b c20609b = (C20609b) obj;
            if (TextUtils.equals(this.f101390a, c20609b.f101390a) && this.f101391b == c20609b.f101391b && this.f101392c == c20609b.f101392c) {
                Bitmap bitmap = this.f101393d;
                Bitmap bitmap2 = c20609b.f101393d;
                if (bitmap != null ? !(bitmap2 == null || !bitmap.sameAs(bitmap2)) : bitmap2 == null) {
                    if (this.f101394e == c20609b.f101394e && this.f101395f == c20609b.f101395f && this.f101396g == c20609b.f101396g && this.f101397h == c20609b.f101397h && this.f101398i == c20609b.f101398i && this.f101399j == c20609b.f101399j && this.f101400k == c20609b.f101400k && this.f101401l == c20609b.f101401l && this.f101402m == c20609b.f101402m && this.f101403n == c20609b.f101403n && this.f101404o == c20609b.f101404o && this.f101405p == c20609b.f101405p && this.f101406q == c20609b.f101406q) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return C14888k.m77277b(this.f101390a, this.f101391b, this.f101392c, this.f101393d, Float.valueOf(this.f101394e), Integer.valueOf(this.f101395f), Integer.valueOf(this.f101396g), Float.valueOf(this.f101397h), Integer.valueOf(this.f101398i), Float.valueOf(this.f101399j), Float.valueOf(this.f101400k), Boolean.valueOf(this.f101401l), Integer.valueOf(this.f101402m), Integer.valueOf(this.f101403n), Float.valueOf(this.f101404o), Integer.valueOf(this.f101405p), Float.valueOf(this.f101406q));
    }

    /* JADX INFO: renamed from: yc.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public CharSequence f101407a;

        /* JADX INFO: renamed from: b */
        public Bitmap f101408b;

        /* JADX INFO: renamed from: c */
        public Layout.Alignment f101409c;

        /* JADX INFO: renamed from: d */
        public Layout.Alignment f101410d;

        /* JADX INFO: renamed from: e */
        public float f101411e;

        /* JADX INFO: renamed from: f */
        public int f101412f;

        /* JADX INFO: renamed from: g */
        public int f101413g;

        /* JADX INFO: renamed from: h */
        public float f101414h;

        /* JADX INFO: renamed from: i */
        public int f101415i;

        /* JADX INFO: renamed from: j */
        public int f101416j;

        /* JADX INFO: renamed from: k */
        public float f101417k;

        /* JADX INFO: renamed from: l */
        public float f101418l;

        /* JADX INFO: renamed from: m */
        public float f101419m;

        /* JADX INFO: renamed from: n */
        public boolean f101420n;

        /* JADX INFO: renamed from: o */
        public int f101421o;

        /* JADX INFO: renamed from: p */
        public int f101422p;

        /* JADX INFO: renamed from: q */
        public float f101423q;

        public b(C20609b c20609b) {
            this.f101407a = c20609b.f101390a;
            this.f101408b = c20609b.f101393d;
            this.f101409c = c20609b.f101391b;
            this.f101410d = c20609b.f101392c;
            this.f101411e = c20609b.f101394e;
            this.f101412f = c20609b.f101395f;
            this.f101413g = c20609b.f101396g;
            this.f101414h = c20609b.f101397h;
            this.f101415i = c20609b.f101398i;
            this.f101416j = c20609b.f101403n;
            this.f101417k = c20609b.f101404o;
            this.f101418l = c20609b.f101399j;
            this.f101419m = c20609b.f101400k;
            this.f101420n = c20609b.f101401l;
            this.f101421o = c20609b.f101402m;
            this.f101422p = c20609b.f101405p;
            this.f101423q = c20609b.f101406q;
        }

        /* JADX INFO: renamed from: a */
        public C20609b m97160a() {
            return new C20609b(this.f101407a, this.f101409c, this.f101410d, this.f101408b, this.f101411e, this.f101412f, this.f101413g, this.f101414h, this.f101415i, this.f101416j, this.f101417k, this.f101418l, this.f101419m, this.f101420n, this.f101421o, this.f101422p, this.f101423q);
        }

        /* JADX INFO: renamed from: b */
        public b m97161b() {
            this.f101420n = false;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public int m97162c() {
            return this.f101413g;
        }

        /* JADX INFO: renamed from: d */
        public int m97163d() {
            return this.f101415i;
        }

        /* JADX INFO: renamed from: e */
        public CharSequence m97164e() {
            return this.f101407a;
        }

        /* JADX INFO: renamed from: f */
        public b m97165f(Bitmap bitmap) {
            this.f101408b = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m97166g(float f10) {
            this.f101419m = f10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m97167h(float f10, int i10) {
            this.f101411e = f10;
            this.f101412f = i10;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m97168i(int i10) {
            this.f101413g = i10;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m97169j(Layout.Alignment alignment) {
            this.f101410d = alignment;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m97170k(float f10) {
            this.f101414h = f10;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m97171l(int i10) {
            this.f101415i = i10;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m97172m(float f10) {
            this.f101423q = f10;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m97173n(float f10) {
            this.f101418l = f10;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m97174o(CharSequence charSequence) {
            this.f101407a = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m97175p(Layout.Alignment alignment) {
            this.f101409c = alignment;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public b m97176q(float f10, int i10) {
            this.f101417k = f10;
            this.f101416j = i10;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public b m97177r(int i10) {
            this.f101422p = i10;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public b m97178s(int i10) {
            this.f101421o = i10;
            this.f101420n = true;
            return this;
        }

        public b() {
            this.f101407a = null;
            this.f101408b = null;
            this.f101409c = null;
            this.f101410d = null;
            this.f101411e = -3.4028235E38f;
            this.f101412f = Integer.MIN_VALUE;
            this.f101413g = Integer.MIN_VALUE;
            this.f101414h = -3.4028235E38f;
            this.f101415i = Integer.MIN_VALUE;
            this.f101416j = Integer.MIN_VALUE;
            this.f101417k = -3.4028235E38f;
            this.f101418l = -3.4028235E38f;
            this.f101419m = -3.4028235E38f;
            this.f101420n = false;
            this.f101421o = -16777216;
            this.f101422p = Integer.MIN_VALUE;
        }
    }
}
