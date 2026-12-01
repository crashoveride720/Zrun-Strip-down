package p640tb;

import android.os.Bundle;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import md.C15954c;
import p456ld.C15682c;
import p456ld.C15703m0;

/* JADX INFO: renamed from: tb.o1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18822o1 implements InterfaceC18790i {

    /* JADX INFO: renamed from: G */
    public static final C18822o1 f95595G = new b().m91448E();

    /* JADX INFO: renamed from: H */
    public static final InterfaceC18790i.a<C18822o1> f95596H = new InterfaceC18790i.a() { // from class: tb.n1
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18822o1.m91411e(bundle);
        }
    };

    /* JADX INFO: renamed from: A */
    public final int f95597A;

    /* JADX INFO: renamed from: B */
    public final int f95598B;

    /* JADX INFO: renamed from: C */
    public final int f95599C;

    /* JADX INFO: renamed from: D */
    public final int f95600D;

    /* JADX INFO: renamed from: E */
    public final int f95601E;

    /* JADX INFO: renamed from: F */
    public int f95602F;

    /* JADX INFO: renamed from: a */
    public final String f95603a;

    /* JADX INFO: renamed from: b */
    public final String f95604b;

    /* JADX INFO: renamed from: c */
    public final String f95605c;

    /* JADX INFO: renamed from: d */
    public final int f95606d;

    /* JADX INFO: renamed from: e */
    public final int f95607e;

    /* JADX INFO: renamed from: f */
    public final int f95608f;

    /* JADX INFO: renamed from: g */
    public final int f95609g;

    /* JADX INFO: renamed from: h */
    public final int f95610h;

    /* JADX INFO: renamed from: i */
    public final String f95611i;

    /* JADX INFO: renamed from: j */
    public final Metadata f95612j;

    /* JADX INFO: renamed from: k */
    public final String f95613k;

    /* JADX INFO: renamed from: l */
    public final String f95614l;

    /* JADX INFO: renamed from: m */
    public final int f95615m;

    /* JADX INFO: renamed from: n */
    public final List<byte[]> f95616n;

    /* JADX INFO: renamed from: o */
    public final DrmInitData f95617o;

    /* JADX INFO: renamed from: p */
    public final long f95618p;

    /* JADX INFO: renamed from: q */
    public final int f95619q;

    /* JADX INFO: renamed from: r */
    public final int f95620r;

    /* JADX INFO: renamed from: s */
    public final float f95621s;

    /* JADX INFO: renamed from: t */
    public final int f95622t;

    /* JADX INFO: renamed from: u */
    public final float f95623u;

    /* JADX INFO: renamed from: v */
    public final byte[] f95624v;

    /* JADX INFO: renamed from: w */
    public final int f95625w;

    /* JADX INFO: renamed from: x */
    public final C15954c f95626x;

    /* JADX INFO: renamed from: y */
    public final int f95627y;

    /* JADX INFO: renamed from: z */
    public final int f95628z;

    public C18822o1(b bVar) {
        this.f95603a = bVar.f95633a;
        this.f95604b = bVar.f95634b;
        this.f95605c = C15703m0.m80663x0(bVar.f95635c);
        this.f95606d = bVar.f95636d;
        this.f95607e = bVar.f95637e;
        int i10 = bVar.f95638f;
        this.f95608f = i10;
        int i11 = bVar.f95639g;
        this.f95609g = i11;
        this.f95610h = i11 != -1 ? i11 : i10;
        this.f95611i = bVar.f95640h;
        this.f95612j = bVar.f95641i;
        this.f95613k = bVar.f95642j;
        this.f95614l = bVar.f95643k;
        this.f95615m = bVar.f95644l;
        this.f95616n = bVar.f95645m == null ? Collections.EMPTY_LIST : bVar.f95645m;
        DrmInitData drmInitData = bVar.f95646n;
        this.f95617o = drmInitData;
        this.f95618p = bVar.f95647o;
        this.f95619q = bVar.f95648p;
        this.f95620r = bVar.f95649q;
        this.f95621s = bVar.f95650r;
        this.f95622t = bVar.f95651s == -1 ? 0 : bVar.f95651s;
        this.f95623u = bVar.f95652t == -1.0f ? 1.0f : bVar.f95652t;
        this.f95624v = bVar.f95653u;
        this.f95625w = bVar.f95654v;
        this.f95626x = bVar.f95655w;
        this.f95627y = bVar.f95656x;
        this.f95628z = bVar.f95657y;
        this.f95597A = bVar.f95658z;
        this.f95598B = bVar.f95629A == -1 ? 0 : bVar.f95629A;
        this.f95599C = bVar.f95630B != -1 ? bVar.f95630B : 0;
        this.f95600D = bVar.f95631C;
        if (bVar.f95632D != 0 || drmInitData == null) {
            this.f95601E = bVar.f95632D;
        } else {
            this.f95601E = 1;
        }
    }

    /* JADX INFO: renamed from: d */
    public static <T> T m91410d(T t10, T t11) {
        return t10 != null ? t10 : t11;
    }

    /* JADX INFO: renamed from: e */
    public static C18822o1 m91411e(Bundle bundle) {
        b bVar = new b();
        C15682c.m80462a(bundle);
        int i10 = 0;
        String string = bundle.getString(m91412h(0));
        C18822o1 c18822o1 = f95595G;
        bVar.m91462S((String) m91410d(string, c18822o1.f95603a)).m91464U((String) m91410d(bundle.getString(m91412h(1)), c18822o1.f95604b)).m91465V((String) m91410d(bundle.getString(m91412h(2)), c18822o1.f95605c)).m91476g0(bundle.getInt(m91412h(3), c18822o1.f95606d)).m91472c0(bundle.getInt(m91412h(4), c18822o1.f95607e)).m91450G(bundle.getInt(m91412h(5), c18822o1.f95608f)).m91469Z(bundle.getInt(m91412h(6), c18822o1.f95609g)).m91452I((String) m91410d(bundle.getString(m91412h(7)), c18822o1.f95611i)).m91467X((Metadata) m91410d((Metadata) bundle.getParcelable(m91412h(8)), c18822o1.f95612j)).m91454K((String) m91410d(bundle.getString(m91412h(9)), c18822o1.f95613k)).m91474e0((String) m91410d(bundle.getString(m91412h(10)), c18822o1.f95614l)).m91466W(bundle.getInt(m91412h(11), c18822o1.f95615m));
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(m91413i(i10));
            if (byteArray == null) {
                b bVarM91456M = bVar.m91463T(arrayList).m91456M((DrmInitData) bundle.getParcelable(m91412h(13)));
                String strM91412h = m91412h(14);
                C18822o1 c18822o2 = f95595G;
                bVarM91456M.m91478i0(bundle.getLong(strM91412h, c18822o2.f95618p)).m91479j0(bundle.getInt(m91412h(15), c18822o2.f95619q)).m91460Q(bundle.getInt(m91412h(16), c18822o2.f95620r)).m91459P(bundle.getFloat(m91412h(17), c18822o2.f95621s)).m91473d0(bundle.getInt(m91412h(18), c18822o2.f95622t)).m91470a0(bundle.getFloat(m91412h(19), c18822o2.f95623u)).m91471b0(bundle.getByteArray(m91412h(20))).m91477h0(bundle.getInt(m91412h(21), c18822o2.f95625w)).m91453J((C15954c) C15682c.m80466e(C15954c.f84493f, bundle.getBundle(m91412h(22)))).m91451H(bundle.getInt(m91412h(23), c18822o2.f95627y)).m91475f0(bundle.getInt(m91412h(24), c18822o2.f95628z)).m91468Y(bundle.getInt(m91412h(25), c18822o2.f95597A)).m91457N(bundle.getInt(m91412h(26), c18822o2.f95598B)).m91458O(bundle.getInt(m91412h(27), c18822o2.f95599C)).m91449F(bundle.getInt(m91412h(28), c18822o2.f95600D)).m91455L(bundle.getInt(m91412h(29), c18822o2.f95601E));
                return bVar.m91448E();
            }
            arrayList.add(byteArray);
            i10++;
        }
    }

    /* JADX INFO: renamed from: h */
    private static String m91412h(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: i */
    public static String m91413i(int i10) {
        String strM91412h = m91412h(12);
        String string = Integer.toString(i10, 36);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM91412h).length() + 1 + String.valueOf(string).length());
        sb2.append(strM91412h);
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb2.append(string);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public b m91414b() {
        return new b();
    }

    /* JADX INFO: renamed from: c */
    public C18822o1 m91415c(int i10) {
        return m91414b().m91455L(i10).m91448E();
    }

    public boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj != null && C18822o1.class == obj.getClass()) {
            C18822o1 c18822o1 = (C18822o1) obj;
            int i11 = this.f95602F;
            if ((i11 == 0 || (i10 = c18822o1.f95602F) == 0 || i11 == i10) && this.f95606d == c18822o1.f95606d && this.f95607e == c18822o1.f95607e && this.f95608f == c18822o1.f95608f && this.f95609g == c18822o1.f95609g && this.f95615m == c18822o1.f95615m && this.f95618p == c18822o1.f95618p && this.f95619q == c18822o1.f95619q && this.f95620r == c18822o1.f95620r && this.f95622t == c18822o1.f95622t && this.f95625w == c18822o1.f95625w && this.f95627y == c18822o1.f95627y && this.f95628z == c18822o1.f95628z && this.f95597A == c18822o1.f95597A && this.f95598B == c18822o1.f95598B && this.f95599C == c18822o1.f95599C && this.f95600D == c18822o1.f95600D && this.f95601E == c18822o1.f95601E && Float.compare(this.f95621s, c18822o1.f95621s) == 0 && Float.compare(this.f95623u, c18822o1.f95623u) == 0 && C15703m0.m80620c(this.f95603a, c18822o1.f95603a) && C15703m0.m80620c(this.f95604b, c18822o1.f95604b) && C15703m0.m80620c(this.f95611i, c18822o1.f95611i) && C15703m0.m80620c(this.f95613k, c18822o1.f95613k) && C15703m0.m80620c(this.f95614l, c18822o1.f95614l) && C15703m0.m80620c(this.f95605c, c18822o1.f95605c) && Arrays.equals(this.f95624v, c18822o1.f95624v) && C15703m0.m80620c(this.f95612j, c18822o1.f95612j) && C15703m0.m80620c(this.f95626x, c18822o1.f95626x) && C15703m0.m80620c(this.f95617o, c18822o1.f95617o) && m91417g(c18822o1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m91416f() {
        int i10;
        int i11 = this.f95619q;
        if (i11 == -1 || (i10 = this.f95620r) == -1) {
            return -1;
        }
        return i11 * i10;
    }

    /* JADX INFO: renamed from: g */
    public boolean m91417g(C18822o1 c18822o1) {
        if (this.f95616n.size() != c18822o1.f95616n.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f95616n.size(); i10++) {
            if (!Arrays.equals(this.f95616n.get(i10), c18822o1.f95616n.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.f95602F == 0) {
            String str = this.f95603a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f95604b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f95605c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f95606d) * 31) + this.f95607e) * 31) + this.f95608f) * 31) + this.f95609g) * 31;
            String str4 = this.f95611i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.f95612j;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.f95613k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f95614l;
            this.f95602F = ((((((((((((((((((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f95615m) * 31) + ((int) this.f95618p)) * 31) + this.f95619q) * 31) + this.f95620r) * 31) + Float.floatToIntBits(this.f95621s)) * 31) + this.f95622t) * 31) + Float.floatToIntBits(this.f95623u)) * 31) + this.f95625w) * 31) + this.f95627y) * 31) + this.f95628z) * 31) + this.f95597A) * 31) + this.f95598B) * 31) + this.f95599C) * 31) + this.f95600D) * 31) + this.f95601E;
        }
        return this.f95602F;
    }

    public String toString() {
        String str = this.f95603a;
        String str2 = this.f95604b;
        String str3 = this.f95613k;
        String str4 = this.f95614l;
        String str5 = this.f95611i;
        int i10 = this.f95610h;
        String str6 = this.f95605c;
        int i11 = this.f95619q;
        int i12 = this.f95620r;
        float f10 = this.f95621s;
        int i13 = this.f95627y;
        int i14 = this.f95628z;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 104 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length());
        sb2.append("Format(");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(str4);
        sb2.append(", ");
        sb2.append(str5);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(str6);
        sb2.append(", [");
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(i12);
        sb2.append(", ");
        sb2.append(f10);
        sb2.append("], [");
        sb2.append(i13);
        sb2.append(", ");
        sb2.append(i14);
        sb2.append("])");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: tb.o1$b */
    public static final class b {

        /* JADX INFO: renamed from: A */
        public int f95629A;

        /* JADX INFO: renamed from: B */
        public int f95630B;

        /* JADX INFO: renamed from: C */
        public int f95631C;

        /* JADX INFO: renamed from: D */
        public int f95632D;

        /* JADX INFO: renamed from: a */
        public String f95633a;

        /* JADX INFO: renamed from: b */
        public String f95634b;

        /* JADX INFO: renamed from: c */
        public String f95635c;

        /* JADX INFO: renamed from: d */
        public int f95636d;

        /* JADX INFO: renamed from: e */
        public int f95637e;

        /* JADX INFO: renamed from: f */
        public int f95638f;

        /* JADX INFO: renamed from: g */
        public int f95639g;

        /* JADX INFO: renamed from: h */
        public String f95640h;

        /* JADX INFO: renamed from: i */
        public Metadata f95641i;

        /* JADX INFO: renamed from: j */
        public String f95642j;

        /* JADX INFO: renamed from: k */
        public String f95643k;

        /* JADX INFO: renamed from: l */
        public int f95644l;

        /* JADX INFO: renamed from: m */
        public List<byte[]> f95645m;

        /* JADX INFO: renamed from: n */
        public DrmInitData f95646n;

        /* JADX INFO: renamed from: o */
        public long f95647o;

        /* JADX INFO: renamed from: p */
        public int f95648p;

        /* JADX INFO: renamed from: q */
        public int f95649q;

        /* JADX INFO: renamed from: r */
        public float f95650r;

        /* JADX INFO: renamed from: s */
        public int f95651s;

        /* JADX INFO: renamed from: t */
        public float f95652t;

        /* JADX INFO: renamed from: u */
        public byte[] f95653u;

        /* JADX INFO: renamed from: v */
        public int f95654v;

        /* JADX INFO: renamed from: w */
        public C15954c f95655w;

        /* JADX INFO: renamed from: x */
        public int f95656x;

        /* JADX INFO: renamed from: y */
        public int f95657y;

        /* JADX INFO: renamed from: z */
        public int f95658z;

        public b(C18822o1 c18822o1) {
            this.f95633a = c18822o1.f95603a;
            this.f95634b = c18822o1.f95604b;
            this.f95635c = c18822o1.f95605c;
            this.f95636d = c18822o1.f95606d;
            this.f95637e = c18822o1.f95607e;
            this.f95638f = c18822o1.f95608f;
            this.f95639g = c18822o1.f95609g;
            this.f95640h = c18822o1.f95611i;
            this.f95641i = c18822o1.f95612j;
            this.f95642j = c18822o1.f95613k;
            this.f95643k = c18822o1.f95614l;
            this.f95644l = c18822o1.f95615m;
            this.f95645m = c18822o1.f95616n;
            this.f95646n = c18822o1.f95617o;
            this.f95647o = c18822o1.f95618p;
            this.f95648p = c18822o1.f95619q;
            this.f95649q = c18822o1.f95620r;
            this.f95650r = c18822o1.f95621s;
            this.f95651s = c18822o1.f95622t;
            this.f95652t = c18822o1.f95623u;
            this.f95653u = c18822o1.f95624v;
            this.f95654v = c18822o1.f95625w;
            this.f95655w = c18822o1.f95626x;
            this.f95656x = c18822o1.f95627y;
            this.f95657y = c18822o1.f95628z;
            this.f95658z = c18822o1.f95597A;
            this.f95629A = c18822o1.f95598B;
            this.f95630B = c18822o1.f95599C;
            this.f95631C = c18822o1.f95600D;
            this.f95632D = c18822o1.f95601E;
        }

        /* JADX INFO: renamed from: E */
        public C18822o1 m91448E() {
            return new C18822o1(this);
        }

        /* JADX INFO: renamed from: F */
        public b m91449F(int i10) {
            this.f95631C = i10;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m91450G(int i10) {
            this.f95638f = i10;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m91451H(int i10) {
            this.f95656x = i10;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public b m91452I(String str) {
            this.f95640h = str;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public b m91453J(C15954c c15954c) {
            this.f95655w = c15954c;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public b m91454K(String str) {
            this.f95642j = str;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public b m91455L(int i10) {
            this.f95632D = i10;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public b m91456M(DrmInitData drmInitData) {
            this.f95646n = drmInitData;
            return this;
        }

        /* JADX INFO: renamed from: N */
        public b m91457N(int i10) {
            this.f95629A = i10;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public b m91458O(int i10) {
            this.f95630B = i10;
            return this;
        }

        /* JADX INFO: renamed from: P */
        public b m91459P(float f10) {
            this.f95650r = f10;
            return this;
        }

        /* JADX INFO: renamed from: Q */
        public b m91460Q(int i10) {
            this.f95649q = i10;
            return this;
        }

        /* JADX INFO: renamed from: R */
        public b m91461R(int i10) {
            this.f95633a = Integer.toString(i10);
            return this;
        }

        /* JADX INFO: renamed from: S */
        public b m91462S(String str) {
            this.f95633a = str;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public b m91463T(List<byte[]> list) {
            this.f95645m = list;
            return this;
        }

        /* JADX INFO: renamed from: U */
        public b m91464U(String str) {
            this.f95634b = str;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public b m91465V(String str) {
            this.f95635c = str;
            return this;
        }

        /* JADX INFO: renamed from: W */
        public b m91466W(int i10) {
            this.f95644l = i10;
            return this;
        }

        /* JADX INFO: renamed from: X */
        public b m91467X(Metadata metadata) {
            this.f95641i = metadata;
            return this;
        }

        /* JADX INFO: renamed from: Y */
        public b m91468Y(int i10) {
            this.f95658z = i10;
            return this;
        }

        /* JADX INFO: renamed from: Z */
        public b m91469Z(int i10) {
            this.f95639g = i10;
            return this;
        }

        /* JADX INFO: renamed from: a0 */
        public b m91470a0(float f10) {
            this.f95652t = f10;
            return this;
        }

        /* JADX INFO: renamed from: b0 */
        public b m91471b0(byte[] bArr) {
            this.f95653u = bArr;
            return this;
        }

        /* JADX INFO: renamed from: c0 */
        public b m91472c0(int i10) {
            this.f95637e = i10;
            return this;
        }

        /* JADX INFO: renamed from: d0 */
        public b m91473d0(int i10) {
            this.f95651s = i10;
            return this;
        }

        /* JADX INFO: renamed from: e0 */
        public b m91474e0(String str) {
            this.f95643k = str;
            return this;
        }

        /* JADX INFO: renamed from: f0 */
        public b m91475f0(int i10) {
            this.f95657y = i10;
            return this;
        }

        /* JADX INFO: renamed from: g0 */
        public b m91476g0(int i10) {
            this.f95636d = i10;
            return this;
        }

        /* JADX INFO: renamed from: h0 */
        public b m91477h0(int i10) {
            this.f95654v = i10;
            return this;
        }

        /* JADX INFO: renamed from: i0 */
        public b m91478i0(long j10) {
            this.f95647o = j10;
            return this;
        }

        /* JADX INFO: renamed from: j0 */
        public b m91479j0(int i10) {
            this.f95648p = i10;
            return this;
        }

        public b() {
            this.f95638f = -1;
            this.f95639g = -1;
            this.f95644l = -1;
            this.f95647o = Long.MAX_VALUE;
            this.f95648p = -1;
            this.f95649q = -1;
            this.f95650r = -1.0f;
            this.f95652t = 1.0f;
            this.f95654v = -1;
            this.f95656x = -1;
            this.f95657y = -1;
            this.f95658z = -1;
            this.f95631C = -1;
            this.f95632D = 0;
        }
    }
}
