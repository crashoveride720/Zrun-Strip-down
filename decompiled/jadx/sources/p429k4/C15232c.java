package p429k4;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p057b.p058a.C3533o;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.command.CommandCode;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p405j4.AbstractC14751q;
import p405j4.C14747m;
import p405j4.C14750p;
import p405j4.InterfaceC14745k;
import p618s2.C18339a;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18616j;
import p631t2.C18642w;

/* JADX INFO: renamed from: k4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C15232c extends AbstractC15234e {

    /* JADX INFO: renamed from: h */
    public final C18615i0 f82306h = new C18615i0();

    /* JADX INFO: renamed from: i */
    public final C18613h0 f82307i = new C18613h0();

    /* JADX INFO: renamed from: j */
    public int f82308j = -1;

    /* JADX INFO: renamed from: k */
    public final boolean f82309k;

    /* JADX INFO: renamed from: l */
    public final int f82310l;

    /* JADX INFO: renamed from: m */
    public final b[] f82311m;

    /* JADX INFO: renamed from: n */
    public b f82312n;

    /* JADX INFO: renamed from: o */
    public List<C18339a> f82313o;

    /* JADX INFO: renamed from: p */
    public List<C18339a> f82314p;

    /* JADX INFO: renamed from: q */
    public c f82315q;

    /* JADX INFO: renamed from: r */
    public int f82316r;

    /* JADX INFO: renamed from: k4.c$a */
    public static final class a {

        /* JADX INFO: renamed from: c */
        public static final Comparator<a> f82317c = new Comparator() { // from class: k4.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((C15232c.a) obj2).f82319b, ((C15232c.a) obj).f82319b);
            }
        };

        /* JADX INFO: renamed from: a */
        public final C18339a f82318a;

        /* JADX INFO: renamed from: b */
        public final int f82319b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            C18339a.b bVarM89018n = new C18339a.b().m89019o(charSequence).m89020p(alignment).m89012h(f10, i10).m89013i(i11).m89015k(f11).m89016l(i12).m89018n(f12);
            if (z10) {
                bVarM89018n.m89023s(i13);
            }
            this.f82318a = bVarM89018n.m89005a();
            this.f82319b = i14;
        }
    }

    /* JADX INFO: renamed from: k4.c$b */
    public static final class b {

        /* JADX INFO: renamed from: A */
        public static final int[] f82320A;

        /* JADX INFO: renamed from: B */
        public static final boolean[] f82321B;

        /* JADX INFO: renamed from: C */
        public static final int[] f82322C;

        /* JADX INFO: renamed from: D */
        public static final int[] f82323D;

        /* JADX INFO: renamed from: E */
        public static final int[] f82324E;

        /* JADX INFO: renamed from: F */
        public static final int[] f82325F;

        /* JADX INFO: renamed from: v */
        public static final int f82326v = m78845h(2, 2, 2, 0);

        /* JADX INFO: renamed from: w */
        public static final int f82327w;

        /* JADX INFO: renamed from: x */
        public static final int f82328x;

        /* JADX INFO: renamed from: y */
        public static final int[] f82329y;

        /* JADX INFO: renamed from: z */
        public static final int[] f82330z;

        /* JADX INFO: renamed from: a */
        public final List<SpannableString> f82331a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final SpannableStringBuilder f82332b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c */
        public boolean f82333c;

        /* JADX INFO: renamed from: d */
        public boolean f82334d;

        /* JADX INFO: renamed from: e */
        public int f82335e;

        /* JADX INFO: renamed from: f */
        public boolean f82336f;

        /* JADX INFO: renamed from: g */
        public int f82337g;

        /* JADX INFO: renamed from: h */
        public int f82338h;

        /* JADX INFO: renamed from: i */
        public int f82339i;

        /* JADX INFO: renamed from: j */
        public int f82340j;

        /* JADX INFO: renamed from: k */
        public int f82341k;

        /* JADX INFO: renamed from: l */
        public int f82342l;

        /* JADX INFO: renamed from: m */
        public int f82343m;

        /* JADX INFO: renamed from: n */
        public int f82344n;

        /* JADX INFO: renamed from: o */
        public int f82345o;

        /* JADX INFO: renamed from: p */
        public int f82346p;

        /* JADX INFO: renamed from: q */
        public int f82347q;

        /* JADX INFO: renamed from: r */
        public int f82348r;

        /* JADX INFO: renamed from: s */
        public int f82349s;

        /* JADX INFO: renamed from: t */
        public int f82350t;

        /* JADX INFO: renamed from: u */
        public int f82351u;

        static {
            int iM78845h = m78845h(0, 0, 0, 0);
            f82327w = iM78845h;
            int iM78845h2 = m78845h(0, 0, 0, 3);
            f82328x = iM78845h2;
            f82329y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f82330z = new int[]{0, 0, 0, 0, 0, 0, 2};
            f82320A = new int[]{3, 3, 3, 3, 3, 3, 1};
            f82321B = new boolean[]{false, false, false, true, true, true, false};
            f82322C = new int[]{iM78845h, iM78845h2, iM78845h, iM78845h, iM78845h2, iM78845h, iM78845h};
            f82323D = new int[]{0, 1, 2, 3, 4, 3, 4};
            f82324E = new int[]{0, 0, 0, 0, 0, 3, 3};
            f82325F = new int[]{iM78845h, iM78845h, iM78845h, iM78845h, iM78845h, iM78845h2, iM78845h2};
        }

        public b() {
            m78855l();
        }

        /* JADX INFO: renamed from: g */
        public static int m78844g(int i10, int i11, int i12) {
            return m78845h(i10, i11, i12, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        /* JADX INFO: renamed from: h */
        public static int m78845h(int i10, int i11, int i12, int i13) {
            int i14;
            C18598a.m90014c(i10, 0, 4);
            C18598a.m90014c(i11, 0, 4);
            C18598a.m90014c(i12, 0, 4);
            C18598a.m90014c(i13, 0, 4);
            if (i13 == 0 || i13 == 1) {
                i14 = 255;
            } else if (i13 == 2) {
                i14 = 127;
            } else if (i13 != 3) {
                i14 = 255;
            } else {
                i14 = 0;
            }
            return Color.argb(i14, i10 > 1 ? 255 : 0, i11 > 1 ? 255 : 0, i12 > 1 ? 255 : 0);
        }

        /* JADX INFO: renamed from: a */
        public void m78846a(char c10) {
            if (c10 != '\n') {
                this.f82332b.append(c10);
                return;
            }
            this.f82331a.add(m78849d());
            this.f82332b.clear();
            if (this.f82345o != -1) {
                this.f82345o = 0;
            }
            if (this.f82346p != -1) {
                this.f82346p = 0;
            }
            if (this.f82347q != -1) {
                this.f82347q = 0;
            }
            if (this.f82349s != -1) {
                this.f82349s = 0;
            }
            while (true) {
                if (this.f82331a.size() < this.f82340j && this.f82331a.size() < 15) {
                    this.f82351u = this.f82331a.size();
                    return;
                }
                this.f82331a.remove(0);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m78847b() {
            int length = this.f82332b.length();
            if (length > 0) {
                this.f82332b.delete(length - 1, length);
            }
        }

        /* JADX INFO: renamed from: c */
        public a m78848c() {
            Layout.Alignment alignment;
            float f10;
            float f11;
            if (m78853j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i10 = 0; i10 < this.f82331a.size(); i10++) {
                spannableStringBuilder.append((CharSequence) this.f82331a.get(i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m78849d());
            int i11 = this.f82341k;
            int i12 = 2;
            if (i11 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i11 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    C3533o.m15302a("Unexpected justification value: ", this.f82341k);
                    return null;
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            boolean z10 = this.f82336f;
            int i13 = this.f82338h;
            if (z10) {
                f10 = i13 / 99.0f;
                f11 = this.f82337g / 99.0f;
            } else {
                f10 = i13 / 209.0f;
                f11 = this.f82337g / 74.0f;
            }
            float f12 = (f10 * 0.9f) + 0.05f;
            float f13 = (f11 * 0.9f) + 0.05f;
            int i14 = this.f82339i;
            int i15 = i14 / 3 == 0 ? 0 : i14 / 3 == 1 ? 1 : 2;
            if (i14 % 3 == 0) {
                i12 = 0;
            } else if (i14 % 3 == 1) {
                i12 = 1;
            }
            return new a(spannableStringBuilder, alignment, f13, 0, i15, f12, i12, -3.4028235E38f, this.f82344n != f82327w, this.f82344n, this.f82335e);
        }

        /* JADX INFO: renamed from: d */
        public SpannableString m78849d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f82332b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f82345o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f82345o, length, 33);
                }
                if (this.f82346p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f82346p, length, 33);
                }
                if (this.f82347q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f82348r), this.f82347q, length, 33);
                }
                if (this.f82349s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f82350t), this.f82349s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: e */
        public void m78850e() {
            this.f82331a.clear();
            this.f82332b.clear();
            this.f82345o = -1;
            this.f82346p = -1;
            this.f82347q = -1;
            this.f82349s = -1;
            this.f82351u = 0;
        }

        /* JADX INFO: renamed from: f */
        public void m78851f(boolean z10, int i10, boolean z11, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f82333c = true;
            this.f82334d = z10;
            this.f82335e = i10;
            this.f82336f = z11;
            this.f82337g = i11;
            this.f82338h = i12;
            this.f82339i = i14;
            int i17 = i13 + 1;
            if (this.f82340j != i17) {
                this.f82340j = i17;
                while (true) {
                    if (this.f82331a.size() < this.f82340j && this.f82331a.size() < 15) {
                        break;
                    } else {
                        this.f82331a.remove(0);
                    }
                }
            }
            if (i15 != 0 && this.f82342l != i15) {
                this.f82342l = i15;
                int i18 = i15 - 1;
                m78860q(f82322C[i18], f82328x, f82321B[i18], 0, f82330z[i18], f82320A[i18], f82329y[i18]);
            }
            if (i16 == 0 || this.f82343m == i16) {
                return;
            }
            this.f82343m = i16;
            int i19 = i16 - 1;
            m78856m(0, 1, 1, false, false, f82324E[i19], f82323D[i19]);
            m78857n(f82326v, f82325F[i19], f82327w);
        }

        /* JADX INFO: renamed from: i */
        public boolean m78852i() {
            return this.f82333c;
        }

        /* JADX INFO: renamed from: j */
        public boolean m78853j() {
            if (m78852i()) {
                return this.f82331a.isEmpty() && this.f82332b.length() == 0;
            }
            return true;
        }

        /* JADX INFO: renamed from: k */
        public boolean m78854k() {
            return this.f82334d;
        }

        /* JADX INFO: renamed from: l */
        public void m78855l() {
            m78850e();
            this.f82333c = false;
            this.f82334d = false;
            this.f82335e = 4;
            this.f82336f = false;
            this.f82337g = 0;
            this.f82338h = 0;
            this.f82339i = 0;
            this.f82340j = 15;
            this.f82341k = 0;
            this.f82342l = 0;
            this.f82343m = 0;
            int i10 = f82327w;
            this.f82344n = i10;
            this.f82348r = f82326v;
            this.f82350t = i10;
        }

        /* JADX INFO: renamed from: m */
        public void m78856m(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f82345o != -1) {
                if (!z10) {
                    this.f82332b.setSpan(new StyleSpan(2), this.f82345o, this.f82332b.length(), 33);
                    this.f82345o = -1;
                }
            } else if (z10) {
                this.f82345o = this.f82332b.length();
            }
            if (this.f82346p == -1) {
                if (z11) {
                    this.f82346p = this.f82332b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f82332b.setSpan(new UnderlineSpan(), this.f82346p, this.f82332b.length(), 33);
                this.f82346p = -1;
            }
        }

        /* JADX INFO: renamed from: n */
        public void m78857n(int i10, int i11, int i12) {
            if (this.f82347q != -1 && this.f82348r != i10) {
                this.f82332b.setSpan(new ForegroundColorSpan(this.f82348r), this.f82347q, this.f82332b.length(), 33);
            }
            if (i10 != f82326v) {
                this.f82347q = this.f82332b.length();
                this.f82348r = i10;
            }
            if (this.f82349s != -1 && this.f82350t != i11) {
                this.f82332b.setSpan(new BackgroundColorSpan(this.f82350t), this.f82349s, this.f82332b.length(), 33);
            }
            if (i11 != f82327w) {
                this.f82349s = this.f82332b.length();
                this.f82350t = i11;
            }
        }

        /* JADX INFO: renamed from: o */
        public void m78858o(int i10, int i11) {
            if (this.f82351u != i10) {
                m78846a('\n');
            }
            this.f82351u = i10;
        }

        /* JADX INFO: renamed from: p */
        public void m78859p(boolean z10) {
            this.f82334d = z10;
        }

        /* JADX INFO: renamed from: q */
        public void m78860q(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f82344n = i10;
            this.f82341k = i15;
        }
    }

    /* JADX INFO: renamed from: k4.c$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f82352a;

        /* JADX INFO: renamed from: b */
        public final int f82353b;

        /* JADX INFO: renamed from: c */
        public final byte[] f82354c;

        /* JADX INFO: renamed from: d */
        public int f82355d = 0;

        public c(int i10, int i11) {
            this.f82352a = i10;
            this.f82353b = i11;
            this.f82354c = new byte[(i11 * 2) - 1];
        }
    }

    public C15232c(int i10, List<byte[]> list) {
        this.f82310l = i10 == -1 ? 1 : i10;
        this.f82309k = list != null && C18616j.m90142E(list);
        this.f82311m = new b[8];
        int i11 = 0;
        while (true) {
            b[] bVarArr = this.f82311m;
            if (i11 >= 8) {
                this.f82312n = bVarArr[0];
                return;
            } else {
                bVarArr[i11] = new b();
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private void m78825G() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f82311m[i10].m78855l();
        }
    }

    /* JADX INFO: renamed from: r */
    private List<C18339a> m78826r() {
        a aVarM78848c;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f82311m[i10].m78853j() && this.f82311m[i10].m78854k() && (aVarM78848c = this.f82311m[i10].m78848c()) != null) {
                arrayList.add(aVarM78848c);
            }
        }
        Collections.sort(arrayList, a.f82317c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f82318a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: A */
    public final void m78827A(int i10) {
        if (i10 == 160) {
            this.f82312n.m78846a((char) 13252);
            return;
        }
        C18642w.m90344i("Cea708Decoder", "Invalid G3 character: " + i10);
        this.f82312n.m78846a('_');
    }

    /* JADX INFO: renamed from: B */
    public final void m78828B() {
        this.f82312n.m78856m(this.f82307i.m90065h(4), this.f82307i.m90065h(2), this.f82307i.m90065h(2), this.f82307i.m90064g(), this.f82307i.m90064g(), this.f82307i.m90065h(3), this.f82307i.m90065h(3));
    }

    /* JADX INFO: renamed from: C */
    public final void m78829C() {
        int iM78845h = b.m78845h(this.f82307i.m90065h(2), this.f82307i.m90065h(2), this.f82307i.m90065h(2), this.f82307i.m90065h(2));
        int iM78845h2 = b.m78845h(this.f82307i.m90065h(2), this.f82307i.m90065h(2), this.f82307i.m90065h(2), this.f82307i.m90065h(2));
        this.f82307i.m90075r(2);
        this.f82312n.m78857n(iM78845h, iM78845h2, b.m78844g(this.f82307i.m90065h(2), this.f82307i.m90065h(2), this.f82307i.m90065h(2)));
    }

    /* JADX INFO: renamed from: D */
    public final void m78830D() {
        this.f82307i.m90075r(4);
        int iM90065h = this.f82307i.m90065h(4);
        this.f82307i.m90075r(2);
        this.f82312n.m78858o(iM90065h, this.f82307i.m90065h(6));
    }

    /* JADX INFO: renamed from: E */
    public final void m78831E() {
        int iM78845h = b.m78845h(this.f82307i.m90065h(2), this.f82307i.m90065h(2), this.f82307i.m90065h(2), this.f82307i.m90065h(2));
        int iM90065h = this.f82307i.m90065h(2);
        int iM78844g = b.m78844g(this.f82307i.m90065h(2), this.f82307i.m90065h(2), this.f82307i.m90065h(2));
        if (this.f82307i.m90064g()) {
            iM90065h |= 4;
        }
        boolean zM90064g = this.f82307i.m90064g();
        int iM90065h2 = this.f82307i.m90065h(2);
        int iM90065h3 = this.f82307i.m90065h(2);
        int iM90065h4 = this.f82307i.m90065h(2);
        this.f82307i.m90075r(8);
        this.f82312n.m78860q(iM78845h, iM78844g, zM90064g, iM90065h, iM90065h2, iM90065h3, iM90065h4);
    }

    /* JADX INFO: renamed from: F */
    public final void m78832F() {
        c cVar = this.f82315q;
        if (cVar.f82355d != (cVar.f82353b * 2) - 1) {
            C18642w.m90337b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f82315q.f82353b * 2) - 1) + ", but current index is " + this.f82315q.f82355d + " (sequence number " + this.f82315q.f82352a + ");");
        }
        C18613h0 c18613h0 = this.f82307i;
        c cVar2 = this.f82315q;
        c18613h0.m90072o(cVar2.f82354c, cVar2.f82355d);
        boolean z10 = false;
        while (this.f82307i.m90059b() > 0) {
            int iM90065h = this.f82307i.m90065h(3);
            int iM90065h2 = this.f82307i.m90065h(5);
            if (iM90065h == 7) {
                this.f82307i.m90075r(2);
                iM90065h = this.f82307i.m90065h(6);
                if (iM90065h < 7) {
                    C18642w.m90344i("Cea708Decoder", "Invalid extended service number: " + iM90065h);
                }
            }
            if (iM90065h2 == 0) {
                if (iM90065h == 0) {
                    break;
                }
                C18642w.m90344i("Cea708Decoder", "serviceNumber is non-zero (" + iM90065h + ") when blockSize is 0");
                break;
            }
            int i10 = this.f82310l;
            C18613h0 c18613h1 = this.f82307i;
            if (iM90065h != i10) {
                c18613h1.m90076s(iM90065h2);
            } else {
                int iM90062e = c18613h1.m90062e() + (iM90065h2 * 8);
                while (this.f82307i.m90062e() < iM90062e) {
                    int iM90065h3 = this.f82307i.m90065h(8);
                    if (iM90065h3 == 16) {
                        int iM90065h4 = this.f82307i.m90065h(8);
                        if (iM90065h4 <= 31) {
                            m78836u(iM90065h4);
                        } else {
                            if (iM90065h4 <= 127) {
                                m78841z(iM90065h4);
                            } else if (iM90065h4 <= 159) {
                                m78837v(iM90065h4);
                            } else if (iM90065h4 <= 255) {
                                m78827A(iM90065h4);
                            } else {
                                C18642w.m90344i("Cea708Decoder", "Invalid extended command: " + iM90065h4);
                            }
                            z10 = true;
                        }
                    } else if (iM90065h3 <= 31) {
                        m78834s(iM90065h3);
                    } else {
                        if (iM90065h3 <= 127) {
                            m78839x(iM90065h3);
                        } else if (iM90065h3 <= 159) {
                            m78835t(iM90065h3);
                        } else if (iM90065h3 <= 255) {
                            m78840y(iM90065h3);
                        } else {
                            C18642w.m90344i("Cea708Decoder", "Invalid base command: " + iM90065h3);
                        }
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            this.f82313o = m78826r();
        }
    }

    @Override // p429k4.AbstractC15234e, p405j4.InterfaceC14746l
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo76478b(long j10) {
        super.mo76478b(j10);
    }

    @Override // p429k4.AbstractC15234e, p692w2.InterfaceC19650d
    public void flush() {
        super.flush();
        this.f82313o = null;
        this.f82314p = null;
        this.f82316r = 0;
        this.f82312n = this.f82311m[0];
        m78825G();
        this.f82315q = null;
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: g */
    public InterfaceC14745k mo78799g() {
        List<C18339a> list = this.f82313o;
        this.f82314p = list;
        return new C15235f((List) C18598a.m90016e(list));
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: h */
    public void mo78800h(C14750p c14750p) {
        ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(c14750p.f98245d);
        this.f82306h.m90109Y(byteBuffer.array(), byteBuffer.limit());
        while (this.f82306h.m90111a() >= 3) {
            int iM90096L = this.f82306h.m90096L();
            int i10 = iM90096L & 3;
            boolean z10 = (iM90096L & 4) == 4;
            byte bM90096L = (byte) this.f82306h.m90096L();
            byte bM90096L2 = (byte) this.f82306h.m90096L();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        m78833q();
                        int i11 = (bM90096L & CommandCode.COMMAND_REQ_UPDATE) >> 6;
                        int i12 = this.f82308j;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            m78825G();
                            C18642w.m90344i("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f82308j + " current=" + i11);
                        }
                        this.f82308j = i11;
                        int i13 = bM90096L & 63;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        c cVar = new c(i11, i13);
                        this.f82315q = cVar;
                        byte[] bArr = cVar.f82354c;
                        int i14 = cVar.f82355d;
                        cVar.f82355d = i14 + 1;
                        bArr[i14] = bM90096L2;
                    } else {
                        C18598a.m90012a(i10 == 2);
                        c cVar2 = this.f82315q;
                        if (cVar2 == null) {
                            C18642w.m90339d("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f82354c;
                            int i15 = cVar2.f82355d;
                            int i16 = i15 + 1;
                            cVar2.f82355d = i16;
                            bArr2[i15] = bM90096L;
                            cVar2.f82355d = i15 + 2;
                            bArr2[i16] = bM90096L2;
                        }
                    }
                    c cVar3 = this.f82315q;
                    if (cVar3.f82355d == (cVar3.f82353b * 2) - 1) {
                        m78833q();
                    }
                }
            }
        }
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ C14750p mo78863d() throws C14747m {
        return super.mo78863d();
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ AbstractC14751q mo9033a() throws C14747m {
        return super.mo9033a();
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: m */
    public boolean mo78803m() {
        return this.f82313o != this.f82314p;
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void mo78862c(C14750p c14750p) throws C14747m {
        super.mo78862c(c14750p);
    }

    /* JADX INFO: renamed from: q */
    public final void m78833q() {
        if (this.f82315q == null) {
            return;
        }
        m78832F();
        this.f82315q = null;
    }

    @Override // p429k4.AbstractC15234e, p692w2.InterfaceC19650d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    /* JADX INFO: renamed from: s */
    public final void m78834s(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f82313o = m78826r();
                return;
            }
            if (i10 == 8) {
                this.f82312n.m78847b();
                return;
            }
            switch (i10) {
                case 12:
                    m78825G();
                    break;
                case 13:
                    this.f82312n.m78846a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        C18642w.m90344i("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i10);
                        this.f82307i.m90075r(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        C18642w.m90344i("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i10);
                        this.f82307i.m90075r(16);
                    } else {
                        C18642w.m90344i("Cea708Decoder", "Invalid C0 command: " + i10);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: t */
    public final void m78835t(int i10) {
        int i11 = 1;
        switch (i10) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i12 = i10 + ErrorCode.ERR_OUTPUT_EXCEPTION;
                if (this.f82316r != i12) {
                    this.f82316r = i12;
                    this.f82312n = this.f82311m[i12];
                }
                break;
            case 136:
                while (i11 <= 8) {
                    if (this.f82307i.m90064g()) {
                        this.f82311m[8 - i11].m78850e();
                    }
                    i11++;
                }
                break;
            case 137:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f82307i.m90064g()) {
                        this.f82311m[8 - i13].m78859p(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f82307i.m90064g()) {
                        this.f82311m[8 - i11].m78859p(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f82307i.m90064g()) {
                        b bVar = this.f82311m[8 - i14];
                        bVar.m78859p(!bVar.m78854k());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f82307i.m90064g()) {
                        this.f82311m[8 - i11].m78855l();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f82307i.m90075r(8);
                break;
            case 142:
                break;
            case 143:
                m78825G();
                break;
            case 144:
                if (this.f82312n.m78852i()) {
                    m78828B();
                } else {
                    this.f82307i.m90075r(16);
                }
                break;
            case 145:
                if (this.f82312n.m78852i()) {
                    m78829C();
                } else {
                    this.f82307i.m90075r(24);
                }
                break;
            case 146:
                if (this.f82312n.m78852i()) {
                    m78830D();
                } else {
                    this.f82307i.m90075r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case BNExpandConstraintLayout.MIN_DISTANCE /* 150 */:
            default:
                C18642w.m90344i("Cea708Decoder", "Invalid C1 command: " + i10);
                break;
            case 151:
                if (this.f82312n.m78852i()) {
                    m78831E();
                } else {
                    this.f82307i.m90075r(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i15 = i10 - 152;
                m78838w(i15);
                if (this.f82316r != i15) {
                    this.f82316r = i15;
                    this.f82312n = this.f82311m[i15];
                }
                break;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m78836u(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f82307i.m90075r(8);
        } else if (i10 <= 23) {
            this.f82307i.m90075r(16);
        } else if (i10 <= 31) {
            this.f82307i.m90075r(24);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m78837v(int i10) {
        if (i10 <= 135) {
            this.f82307i.m90075r(32);
            return;
        }
        if (i10 <= 143) {
            this.f82307i.m90075r(40);
        } else if (i10 <= 159) {
            this.f82307i.m90075r(2);
            this.f82307i.m90075r(this.f82307i.m90065h(6) * 8);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m78838w(int i10) {
        b bVar = this.f82311m[i10];
        this.f82307i.m90075r(2);
        boolean zM90064g = this.f82307i.m90064g();
        this.f82307i.m90075r(2);
        int iM90065h = this.f82307i.m90065h(3);
        boolean zM90064g2 = this.f82307i.m90064g();
        int iM90065h2 = this.f82307i.m90065h(7);
        int iM90065h3 = this.f82307i.m90065h(8);
        int iM90065h4 = this.f82307i.m90065h(4);
        int iM90065h5 = this.f82307i.m90065h(4);
        this.f82307i.m90075r(2);
        this.f82307i.m90075r(6);
        this.f82307i.m90075r(2);
        bVar.m78851f(zM90064g, iM90065h, zM90064g2, iM90065h2, iM90065h3, iM90065h5, iM90065h4, this.f82307i.m90065h(3), this.f82307i.m90065h(3));
    }

    /* JADX INFO: renamed from: x */
    public final void m78839x(int i10) {
        b bVar = this.f82312n;
        if (i10 == 127) {
            bVar.m78846a((char) 9835);
        } else {
            bVar.m78846a((char) (i10 & 255));
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m78840y(int i10) {
        this.f82312n.m78846a((char) (i10 & 255));
    }

    /* JADX INFO: renamed from: z */
    public final void m78841z(int i10) {
        if (i10 == 32) {
            this.f82312n.m78846a(' ');
            return;
        }
        if (i10 == 33) {
            this.f82312n.m78846a((char) 160);
            return;
        }
        if (i10 == 37) {
            this.f82312n.m78846a((char) 8230);
            return;
        }
        if (i10 == 42) {
            this.f82312n.m78846a((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f82312n.m78846a((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f82312n.m78846a((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f82312n.m78846a((char) 8482);
            return;
        }
        if (i10 == 58) {
            this.f82312n.m78846a((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f82312n.m78846a((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f82312n.m78846a((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f82312n.m78846a((char) 9608);
                break;
            case 49:
                this.f82312n.m78846a((char) 8216);
                break;
            case 50:
                this.f82312n.m78846a((char) 8217);
                break;
            case 51:
                this.f82312n.m78846a((char) 8220);
                break;
            case 52:
                this.f82312n.m78846a((char) 8221);
                break;
            case 53:
                this.f82312n.m78846a((char) 8226);
                break;
            default:
                switch (i10) {
                    case 118:
                        this.f82312n.m78846a((char) 8539);
                        break;
                    case 119:
                        this.f82312n.m78846a((char) 8540);
                        break;
                    case UMErrorCode.E_UM_BE_NOT_MAINPROCESS /* 120 */:
                        this.f82312n.m78846a((char) 8541);
                        break;
                    case UMErrorCode.E_UM_BE_EMPTY_URL_PATH /* 121 */:
                        this.f82312n.m78846a((char) 8542);
                        break;
                    case UMErrorCode.E_UM_BE_ERROR_WORK_MODE /* 122 */:
                        this.f82312n.m78846a((char) 9474);
                        break;
                    case 123:
                        this.f82312n.m78846a((char) 9488);
                        break;
                    case 124:
                        this.f82312n.m78846a((char) 9492);
                        break;
                    case 125:
                        this.f82312n.m78846a((char) 9472);
                        break;
                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                        this.f82312n.m78846a((char) 9496);
                        break;
                    case 127:
                        this.f82312n.m78846a((char) 9484);
                        break;
                    default:
                        C18642w.m90344i("Cea708Decoder", "Invalid G2 character: " + i10);
                        break;
                }
                break;
        }
    }
}
