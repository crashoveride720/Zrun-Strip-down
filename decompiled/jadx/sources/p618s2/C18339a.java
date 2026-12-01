package p618s2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18339a {

    /* JADX INFO: renamed from: a */
    public final CharSequence f93614a;

    /* JADX INFO: renamed from: b */
    public final Layout.Alignment f93615b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f93616c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f93617d;

    /* JADX INFO: renamed from: e */
    public final float f93618e;

    /* JADX INFO: renamed from: f */
    public final int f93619f;

    /* JADX INFO: renamed from: g */
    public final int f93620g;

    /* JADX INFO: renamed from: h */
    public final float f93621h;

    /* JADX INFO: renamed from: i */
    public final int f93622i;

    /* JADX INFO: renamed from: j */
    public final float f93623j;

    /* JADX INFO: renamed from: k */
    public final float f93624k;

    /* JADX INFO: renamed from: l */
    public final boolean f93625l;

    /* JADX INFO: renamed from: m */
    public final int f93626m;

    /* JADX INFO: renamed from: n */
    public final int f93627n;

    /* JADX INFO: renamed from: o */
    public final float f93628o;

    /* JADX INFO: renamed from: p */
    public final int f93629p;

    /* JADX INFO: renamed from: q */
    public final float f93630q;

    /* JADX INFO: renamed from: r */
    public final int f93631r;

    /* JADX INFO: renamed from: s */
    @Deprecated
    public static final C18339a f93606s = new b().m89019o("").m89005a();

    /* JADX INFO: renamed from: t */
    public static final String f93607t = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: u */
    public static final String f93608u = C18643w0.m90449t0(17);

    /* JADX INFO: renamed from: v */
    public static final String f93609v = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: w */
    public static final String f93610w = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: x */
    public static final String f93611x = C18643w0.m90449t0(3);

    /* JADX INFO: renamed from: y */
    public static final String f93612y = C18643w0.m90449t0(18);

    /* JADX INFO: renamed from: z */
    public static final String f93613z = C18643w0.m90449t0(4);

    /* JADX INFO: renamed from: A */
    public static final String f93593A = C18643w0.m90449t0(5);

    /* JADX INFO: renamed from: B */
    public static final String f93594B = C18643w0.m90449t0(6);

    /* JADX INFO: renamed from: C */
    public static final String f93595C = C18643w0.m90449t0(7);

    /* JADX INFO: renamed from: D */
    public static final String f93596D = C18643w0.m90449t0(8);

    /* JADX INFO: renamed from: E */
    public static final String f93597E = C18643w0.m90449t0(9);

    /* JADX INFO: renamed from: F */
    public static final String f93598F = C18643w0.m90449t0(10);

    /* JADX INFO: renamed from: G */
    public static final String f93599G = C18643w0.m90449t0(11);

    /* JADX INFO: renamed from: H */
    public static final String f93600H = C18643w0.m90449t0(12);

    /* JADX INFO: renamed from: I */
    public static final String f93601I = C18643w0.m90449t0(13);

    /* JADX INFO: renamed from: J */
    public static final String f93602J = C18643w0.m90449t0(14);

    /* JADX INFO: renamed from: K */
    public static final String f93603K = C18643w0.m90449t0(15);

    /* JADX INFO: renamed from: L */
    public static final String f93604L = C18643w0.m90449t0(16);

    /* JADX INFO: renamed from: M */
    public static final String f93605M = C18643w0.m90449t0(19);

    public C18339a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15, int i16) {
        if (charSequence == null) {
            C18598a.m90016e(bitmap);
        } else {
            C18598a.m90012a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f93614a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f93614a = charSequence.toString();
        } else {
            this.f93614a = null;
        }
        this.f93615b = alignment;
        this.f93616c = alignment2;
        this.f93617d = bitmap;
        this.f93618e = f10;
        this.f93619f = i10;
        this.f93620g = i11;
        this.f93621h = f11;
        this.f93622i = i12;
        this.f93623j = f13;
        this.f93624k = f14;
        this.f93625l = z10;
        this.f93626m = i14;
        this.f93627n = i13;
        this.f93628o = f12;
        this.f93629p = i15;
        this.f93630q = f15;
        this.f93631r = i16;
    }

    /* JADX INFO: renamed from: b */
    public static C18339a m89001b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f93607t);
        if (charSequence != null) {
            bVar.m89019o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f93608u);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    C18342d.m89028c((Bundle) it.next(), spannableStringValueOf);
                }
                bVar.m89019o(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f93609v);
        if (alignment != null) {
            bVar.m89020p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f93610w);
        if (alignment2 != null) {
            bVar.m89014j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f93611x);
        if (bitmap != null) {
            bVar.m89010f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f93612y);
            if (byteArray != null) {
                bVar.m89010f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f93613z;
        if (bundle.containsKey(str)) {
            String str2 = f93593A;
            if (bundle.containsKey(str2)) {
                bVar.m89012h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f93594B;
        if (bundle.containsKey(str3)) {
            bVar.m89013i(bundle.getInt(str3));
        }
        String str4 = f93595C;
        if (bundle.containsKey(str4)) {
            bVar.m89015k(bundle.getFloat(str4));
        }
        String str5 = f93596D;
        if (bundle.containsKey(str5)) {
            bVar.m89016l(bundle.getInt(str5));
        }
        String str6 = f93598F;
        if (bundle.containsKey(str6)) {
            String str7 = f93597E;
            if (bundle.containsKey(str7)) {
                bVar.m89021q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f93599G;
        if (bundle.containsKey(str8)) {
            bVar.m89018n(bundle.getFloat(str8));
        }
        String str9 = f93600H;
        if (bundle.containsKey(str9)) {
            bVar.m89011g(bundle.getFloat(str9));
        }
        String str10 = f93601I;
        if (bundle.containsKey(str10)) {
            bVar.m89023s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f93602J, false)) {
            bVar.m89006b();
        }
        String str11 = f93603K;
        if (bundle.containsKey(str11)) {
            bVar.m89022r(bundle.getInt(str11));
        }
        String str12 = f93604L;
        if (bundle.containsKey(str12)) {
            bVar.m89017m(bundle.getFloat(str12));
        }
        String str13 = f93605M;
        if (bundle.containsKey(str13)) {
            bVar.m89024t(bundle.getInt(str13));
        }
        return bVar.m89005a();
    }

    /* JADX INFO: renamed from: a */
    public b m89002a() {
        return new b();
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m89003c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f93614a;
        if (charSequence != null) {
            bundle.putCharSequence(f93607t, charSequence);
            CharSequence charSequence2 = this.f93614a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListM89026a = C18342d.m89026a((Spanned) charSequence2);
                if (!arrayListM89026a.isEmpty()) {
                    bundle.putParcelableArrayList(f93608u, arrayListM89026a);
                }
            }
        }
        bundle.putSerializable(f93609v, this.f93615b);
        bundle.putSerializable(f93610w, this.f93616c);
        bundle.putFloat(f93613z, this.f93618e);
        bundle.putInt(f93593A, this.f93619f);
        bundle.putInt(f93594B, this.f93620g);
        bundle.putFloat(f93595C, this.f93621h);
        bundle.putInt(f93596D, this.f93622i);
        bundle.putInt(f93597E, this.f93627n);
        bundle.putFloat(f93598F, this.f93628o);
        bundle.putFloat(f93599G, this.f93623j);
        bundle.putFloat(f93600H, this.f93624k);
        bundle.putBoolean(f93602J, this.f93625l);
        bundle.putInt(f93601I, this.f93626m);
        bundle.putInt(f93603K, this.f93629p);
        bundle.putFloat(f93604L, this.f93630q);
        bundle.putInt(f93605M, this.f93631r);
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public Bundle m89004d() {
        Bundle bundleM89003c = m89003c();
        if (this.f93617d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C18598a.m90018g(this.f93617d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleM89003c.putByteArray(f93612y, byteArrayOutputStream.toByteArray());
        }
        return bundleM89003c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C18339a.class == obj.getClass()) {
            C18339a c18339a = (C18339a) obj;
            if (TextUtils.equals(this.f93614a, c18339a.f93614a) && this.f93615b == c18339a.f93615b && this.f93616c == c18339a.f93616c) {
                Bitmap bitmap = this.f93617d;
                Bitmap bitmap2 = c18339a.f93617d;
                if (bitmap != null ? !(bitmap2 == null || !bitmap.sameAs(bitmap2)) : bitmap2 == null) {
                    if (this.f93618e == c18339a.f93618e && this.f93619f == c18339a.f93619f && this.f93620g == c18339a.f93620g && this.f93621h == c18339a.f93621h && this.f93622i == c18339a.f93622i && this.f93623j == c18339a.f93623j && this.f93624k == c18339a.f93624k && this.f93625l == c18339a.f93625l && this.f93626m == c18339a.f93626m && this.f93627n == c18339a.f93627n && this.f93628o == c18339a.f93628o && this.f93629p == c18339a.f93629p && this.f93630q == c18339a.f93630q && this.f93631r == c18339a.f93631r) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f93614a, this.f93615b, this.f93616c, this.f93617d, Float.valueOf(this.f93618e), Integer.valueOf(this.f93619f), Integer.valueOf(this.f93620g), Float.valueOf(this.f93621h), Integer.valueOf(this.f93622i), Float.valueOf(this.f93623j), Float.valueOf(this.f93624k), Boolean.valueOf(this.f93625l), Integer.valueOf(this.f93626m), Integer.valueOf(this.f93627n), Float.valueOf(this.f93628o), Integer.valueOf(this.f93629p), Float.valueOf(this.f93630q), Integer.valueOf(this.f93631r));
    }

    /* JADX INFO: renamed from: s2.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public CharSequence f93632a;

        /* JADX INFO: renamed from: b */
        public Bitmap f93633b;

        /* JADX INFO: renamed from: c */
        public Layout.Alignment f93634c;

        /* JADX INFO: renamed from: d */
        public Layout.Alignment f93635d;

        /* JADX INFO: renamed from: e */
        public float f93636e;

        /* JADX INFO: renamed from: f */
        public int f93637f;

        /* JADX INFO: renamed from: g */
        public int f93638g;

        /* JADX INFO: renamed from: h */
        public float f93639h;

        /* JADX INFO: renamed from: i */
        public int f93640i;

        /* JADX INFO: renamed from: j */
        public int f93641j;

        /* JADX INFO: renamed from: k */
        public float f93642k;

        /* JADX INFO: renamed from: l */
        public float f93643l;

        /* JADX INFO: renamed from: m */
        public float f93644m;

        /* JADX INFO: renamed from: n */
        public boolean f93645n;

        /* JADX INFO: renamed from: o */
        public int f93646o;

        /* JADX INFO: renamed from: p */
        public int f93647p;

        /* JADX INFO: renamed from: q */
        public float f93648q;

        /* JADX INFO: renamed from: r */
        public int f93649r;

        public b(C18339a c18339a) {
            this.f93632a = c18339a.f93614a;
            this.f93633b = c18339a.f93617d;
            this.f93634c = c18339a.f93615b;
            this.f93635d = c18339a.f93616c;
            this.f93636e = c18339a.f93618e;
            this.f93637f = c18339a.f93619f;
            this.f93638g = c18339a.f93620g;
            this.f93639h = c18339a.f93621h;
            this.f93640i = c18339a.f93622i;
            this.f93641j = c18339a.f93627n;
            this.f93642k = c18339a.f93628o;
            this.f93643l = c18339a.f93623j;
            this.f93644m = c18339a.f93624k;
            this.f93645n = c18339a.f93625l;
            this.f93646o = c18339a.f93626m;
            this.f93647p = c18339a.f93629p;
            this.f93648q = c18339a.f93630q;
            this.f93649r = c18339a.f93631r;
        }

        /* JADX INFO: renamed from: a */
        public C18339a m89005a() {
            return new C18339a(this.f93632a, this.f93634c, this.f93635d, this.f93633b, this.f93636e, this.f93637f, this.f93638g, this.f93639h, this.f93640i, this.f93641j, this.f93642k, this.f93643l, this.f93644m, this.f93645n, this.f93646o, this.f93647p, this.f93648q, this.f93649r);
        }

        /* JADX INFO: renamed from: b */
        public b m89006b() {
            this.f93645n = false;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public int m89007c() {
            return this.f93638g;
        }

        /* JADX INFO: renamed from: d */
        public int m89008d() {
            return this.f93640i;
        }

        /* JADX INFO: renamed from: e */
        public CharSequence m89009e() {
            return this.f93632a;
        }

        /* JADX INFO: renamed from: f */
        public b m89010f(Bitmap bitmap) {
            this.f93633b = bitmap;
            this.f93632a = null;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m89011g(float f10) {
            this.f93644m = f10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m89012h(float f10, int i10) {
            this.f93636e = f10;
            this.f93637f = i10;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m89013i(int i10) {
            this.f93638g = i10;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m89014j(Layout.Alignment alignment) {
            this.f93635d = alignment;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m89015k(float f10) {
            this.f93639h = f10;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m89016l(int i10) {
            this.f93640i = i10;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m89017m(float f10) {
            this.f93648q = f10;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m89018n(float f10) {
            this.f93643l = f10;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m89019o(CharSequence charSequence) {
            this.f93632a = charSequence;
            this.f93633b = null;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m89020p(Layout.Alignment alignment) {
            this.f93634c = alignment;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public b m89021q(float f10, int i10) {
            this.f93642k = f10;
            this.f93641j = i10;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public b m89022r(int i10) {
            this.f93647p = i10;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public b m89023s(int i10) {
            this.f93646o = i10;
            this.f93645n = true;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public b m89024t(int i10) {
            this.f93649r = i10;
            return this;
        }

        public b() {
            this.f93632a = null;
            this.f93633b = null;
            this.f93634c = null;
            this.f93635d = null;
            this.f93636e = -3.4028235E38f;
            this.f93637f = Integer.MIN_VALUE;
            this.f93638g = Integer.MIN_VALUE;
            this.f93639h = -3.4028235E38f;
            this.f93640i = Integer.MIN_VALUE;
            this.f93641j = Integer.MIN_VALUE;
            this.f93642k = -3.4028235E38f;
            this.f93643l = -3.4028235E38f;
            this.f93644m = -3.4028235E38f;
            this.f93645n = false;
            this.f93646o = -16777216;
            this.f93647p = Integer.MIN_VALUE;
        }
    }
}
