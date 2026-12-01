package p780zc;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.command.CommandCode;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15686e;
import p456ld.C15710s;
import p640tb.C18860w2;
import p755yc.AbstractC20618k;
import p755yc.C20609b;
import p755yc.C20615h;
import p755yc.C20617j;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: zc.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C21129c extends AbstractC21131e {

    /* JADX INFO: renamed from: g */
    public final C15681b0 f102701g = new C15681b0();

    /* JADX INFO: renamed from: h */
    public final C15679a0 f102702h = new C15679a0();

    /* JADX INFO: renamed from: i */
    public int f102703i = -1;

    /* JADX INFO: renamed from: j */
    public final boolean f102704j;

    /* JADX INFO: renamed from: k */
    public final int f102705k;

    /* JADX INFO: renamed from: l */
    public final b[] f102706l;

    /* JADX INFO: renamed from: m */
    public b f102707m;

    /* JADX INFO: renamed from: n */
    public List<C20609b> f102708n;

    /* JADX INFO: renamed from: o */
    public List<C20609b> f102709o;

    /* JADX INFO: renamed from: p */
    public c f102710p;

    /* JADX INFO: renamed from: q */
    public int f102711q;

    /* JADX INFO: renamed from: zc.c$a */
    public static final class a {

        /* JADX INFO: renamed from: c */
        public static final Comparator<a> f102712c = new Comparator() { // from class: zc.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((C21129c.a) obj2).f102714b, ((C21129c.a) obj).f102714b);
            }
        };

        /* JADX INFO: renamed from: a */
        public final C20609b f102713a;

        /* JADX INFO: renamed from: b */
        public final int f102714b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            C20609b.b bVarM97173n = new C20609b.b().m97174o(charSequence).m97175p(alignment).m97167h(f10, i10).m97168i(i11).m97170k(f11).m97171l(i12).m97173n(f12);
            if (z10) {
                bVarM97173n.m97178s(i13);
            }
            this.f102713a = bVarM97173n.m97160a();
            this.f102714b = i14;
        }
    }

    /* JADX INFO: renamed from: zc.c$b */
    public static final class b {

        /* JADX INFO: renamed from: A */
        public static final int[] f102715A;

        /* JADX INFO: renamed from: B */
        public static final int[] f102716B;

        /* JADX INFO: renamed from: C */
        public static final boolean[] f102717C;

        /* JADX INFO: renamed from: D */
        public static final int[] f102718D;

        /* JADX INFO: renamed from: E */
        public static final int[] f102719E;

        /* JADX INFO: renamed from: F */
        public static final int[] f102720F;

        /* JADX INFO: renamed from: G */
        public static final int[] f102721G;

        /* JADX INFO: renamed from: w */
        public static final int f102722w = m98753h(2, 2, 2, 0);

        /* JADX INFO: renamed from: x */
        public static final int f102723x;

        /* JADX INFO: renamed from: y */
        public static final int f102724y;

        /* JADX INFO: renamed from: z */
        public static final int[] f102725z;

        /* JADX INFO: renamed from: a */
        public final List<SpannableString> f102726a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final SpannableStringBuilder f102727b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c */
        public boolean f102728c;

        /* JADX INFO: renamed from: d */
        public boolean f102729d;

        /* JADX INFO: renamed from: e */
        public int f102730e;

        /* JADX INFO: renamed from: f */
        public boolean f102731f;

        /* JADX INFO: renamed from: g */
        public int f102732g;

        /* JADX INFO: renamed from: h */
        public int f102733h;

        /* JADX INFO: renamed from: i */
        public int f102734i;

        /* JADX INFO: renamed from: j */
        public int f102735j;

        /* JADX INFO: renamed from: k */
        public boolean f102736k;

        /* JADX INFO: renamed from: l */
        public int f102737l;

        /* JADX INFO: renamed from: m */
        public int f102738m;

        /* JADX INFO: renamed from: n */
        public int f102739n;

        /* JADX INFO: renamed from: o */
        public int f102740o;

        /* JADX INFO: renamed from: p */
        public int f102741p;

        /* JADX INFO: renamed from: q */
        public int f102742q;

        /* JADX INFO: renamed from: r */
        public int f102743r;

        /* JADX INFO: renamed from: s */
        public int f102744s;

        /* JADX INFO: renamed from: t */
        public int f102745t;

        /* JADX INFO: renamed from: u */
        public int f102746u;

        /* JADX INFO: renamed from: v */
        public int f102747v;

        static {
            int iM98753h = m98753h(0, 0, 0, 0);
            f102723x = iM98753h;
            int iM98753h2 = m98753h(0, 0, 0, 3);
            f102724y = iM98753h2;
            f102725z = new int[]{0, 0, 0, 0, 0, 2, 0};
            f102715A = new int[]{0, 0, 0, 0, 0, 0, 2};
            f102716B = new int[]{3, 3, 3, 3, 3, 3, 1};
            f102717C = new boolean[]{false, false, false, true, true, true, false};
            f102718D = new int[]{iM98753h, iM98753h2, iM98753h, iM98753h, iM98753h2, iM98753h, iM98753h};
            f102719E = new int[]{0, 1, 2, 3, 4, 3, 4};
            f102720F = new int[]{0, 0, 0, 0, 0, 3, 3};
            f102721G = new int[]{iM98753h, iM98753h, iM98753h, iM98753h, iM98753h, iM98753h2, iM98753h2};
        }

        public b() {
            m98763l();
        }

        /* JADX INFO: renamed from: g */
        public static int m98752g(int i10, int i11, int i12) {
            return m98753h(i10, i11, i12, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        /* JADX INFO: renamed from: h */
        public static int m98753h(int i10, int i11, int i12, int i13) {
            int i14;
            C15678a.m80391c(i10, 0, 4);
            C15678a.m80391c(i11, 0, 4);
            C15678a.m80391c(i12, 0, 4);
            C15678a.m80391c(i13, 0, 4);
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
        public void m98754a(char c10) {
            if (c10 != '\n') {
                this.f102727b.append(c10);
                return;
            }
            this.f102726a.add(m98757d());
            this.f102727b.clear();
            if (this.f102741p != -1) {
                this.f102741p = 0;
            }
            if (this.f102742q != -1) {
                this.f102742q = 0;
            }
            if (this.f102743r != -1) {
                this.f102743r = 0;
            }
            if (this.f102745t != -1) {
                this.f102745t = 0;
            }
            while (true) {
                if ((!this.f102736k || this.f102726a.size() < this.f102735j) && this.f102726a.size() < 15) {
                    return;
                } else {
                    this.f102726a.remove(0);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m98755b() {
            int length = this.f102727b.length();
            if (length > 0) {
                this.f102727b.delete(length - 1, length);
            }
        }

        /* JADX INFO: renamed from: c */
        public a m98756c() {
            Layout.Alignment alignment;
            float f10;
            float f11;
            if (m98761j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i10 = 0; i10 < this.f102726a.size(); i10++) {
                spannableStringBuilder.append((CharSequence) this.f102726a.get(i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m98757d());
            int i11 = this.f102737l;
            int i12 = 2;
            if (i11 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i11 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    C18860w2.m91605a(43, "Unexpected justification value: ", i11);
                    return null;
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            boolean z10 = this.f102731f;
            int i13 = this.f102733h;
            if (z10) {
                f10 = i13 / 99.0f;
                f11 = this.f102732g / 99.0f;
            } else {
                f10 = i13 / 209.0f;
                f11 = this.f102732g / 74.0f;
            }
            float f12 = (f10 * 0.9f) + 0.05f;
            float f13 = (f11 * 0.9f) + 0.05f;
            int i14 = this.f102734i;
            int i15 = i14 / 3 == 0 ? 0 : i14 / 3 == 1 ? 1 : 2;
            if (i14 % 3 == 0) {
                i12 = 0;
            } else if (i14 % 3 == 1) {
                i12 = 1;
            }
            return new a(spannableStringBuilder, alignment, f13, 0, i15, f12, i12, -3.4028235E38f, this.f102740o != f102723x, this.f102740o, this.f102730e);
        }

        /* JADX INFO: renamed from: d */
        public SpannableString m98757d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f102727b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f102741p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f102741p, length, 33);
                }
                if (this.f102742q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f102742q, length, 33);
                }
                if (this.f102743r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f102744s), this.f102743r, length, 33);
                }
                if (this.f102745t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f102746u), this.f102745t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: e */
        public void m98758e() {
            this.f102726a.clear();
            this.f102727b.clear();
            this.f102741p = -1;
            this.f102742q = -1;
            this.f102743r = -1;
            this.f102745t = -1;
            this.f102747v = 0;
        }

        /* JADX INFO: renamed from: f */
        public void m98759f(boolean z10, boolean z11, boolean z12, int i10, boolean z13, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f102728c = true;
            this.f102729d = z10;
            this.f102736k = z11;
            this.f102730e = i10;
            this.f102731f = z13;
            this.f102732g = i11;
            this.f102733h = i12;
            this.f102734i = i15;
            int i18 = i13 + 1;
            if (this.f102735j != i18) {
                this.f102735j = i18;
                while (true) {
                    if ((!z11 || this.f102726a.size() < this.f102735j) && this.f102726a.size() < 15) {
                        break;
                    } else {
                        this.f102726a.remove(0);
                    }
                }
            }
            if (i16 != 0 && this.f102738m != i16) {
                this.f102738m = i16;
                int i19 = i16 - 1;
                m98768q(f102718D[i19], f102724y, f102717C[i19], 0, f102715A[i19], f102716B[i19], f102725z[i19]);
            }
            if (i17 == 0 || this.f102739n == i17) {
                return;
            }
            this.f102739n = i17;
            int i20 = i17 - 1;
            m98764m(0, 1, 1, false, false, f102720F[i20], f102719E[i20]);
            m98765n(f102722w, f102721G[i20], f102723x);
        }

        /* JADX INFO: renamed from: i */
        public boolean m98760i() {
            return this.f102728c;
        }

        /* JADX INFO: renamed from: j */
        public boolean m98761j() {
            if (m98760i()) {
                return this.f102726a.isEmpty() && this.f102727b.length() == 0;
            }
            return true;
        }

        /* JADX INFO: renamed from: k */
        public boolean m98762k() {
            return this.f102729d;
        }

        /* JADX INFO: renamed from: l */
        public void m98763l() {
            m98758e();
            this.f102728c = false;
            this.f102729d = false;
            this.f102730e = 4;
            this.f102731f = false;
            this.f102732g = 0;
            this.f102733h = 0;
            this.f102734i = 0;
            this.f102735j = 15;
            this.f102736k = true;
            this.f102737l = 0;
            this.f102738m = 0;
            this.f102739n = 0;
            int i10 = f102723x;
            this.f102740o = i10;
            this.f102744s = f102722w;
            this.f102746u = i10;
        }

        /* JADX INFO: renamed from: m */
        public void m98764m(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f102741p != -1) {
                if (!z10) {
                    this.f102727b.setSpan(new StyleSpan(2), this.f102741p, this.f102727b.length(), 33);
                    this.f102741p = -1;
                }
            } else if (z10) {
                this.f102741p = this.f102727b.length();
            }
            if (this.f102742q == -1) {
                if (z11) {
                    this.f102742q = this.f102727b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f102727b.setSpan(new UnderlineSpan(), this.f102742q, this.f102727b.length(), 33);
                this.f102742q = -1;
            }
        }

        /* JADX INFO: renamed from: n */
        public void m98765n(int i10, int i11, int i12) {
            if (this.f102743r != -1 && this.f102744s != i10) {
                this.f102727b.setSpan(new ForegroundColorSpan(this.f102744s), this.f102743r, this.f102727b.length(), 33);
            }
            if (i10 != f102722w) {
                this.f102743r = this.f102727b.length();
                this.f102744s = i10;
            }
            if (this.f102745t != -1 && this.f102746u != i11) {
                this.f102727b.setSpan(new BackgroundColorSpan(this.f102746u), this.f102745t, this.f102727b.length(), 33);
            }
            if (i11 != f102723x) {
                this.f102745t = this.f102727b.length();
                this.f102746u = i11;
            }
        }

        /* JADX INFO: renamed from: o */
        public void m98766o(int i10, int i11) {
            if (this.f102747v != i10) {
                m98754a('\n');
            }
            this.f102747v = i10;
        }

        /* JADX INFO: renamed from: p */
        public void m98767p(boolean z10) {
            this.f102729d = z10;
        }

        /* JADX INFO: renamed from: q */
        public void m98768q(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f102740o = i10;
            this.f102737l = i15;
        }
    }

    /* JADX INFO: renamed from: zc.c$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f102748a;

        /* JADX INFO: renamed from: b */
        public final int f102749b;

        /* JADX INFO: renamed from: c */
        public final byte[] f102750c;

        /* JADX INFO: renamed from: d */
        public int f102751d = 0;

        public c(int i10, int i11) {
            this.f102748a = i10;
            this.f102749b = i11;
            this.f102750c = new byte[(i11 * 2) - 1];
        }
    }

    public C21129c(int i10, List<byte[]> list) {
        this.f102705k = i10 == -1 ? 1 : i10;
        this.f102704j = list != null && C15686e.m80491f(list);
        this.f102706l = new b[8];
        int i11 = 0;
        while (true) {
            b[] bVarArr = this.f102706l;
            if (i11 >= 8) {
                this.f102707m = bVarArr[0];
                return;
            } else {
                bVarArr[i11] = new b();
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private void m98733E() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f102706l[i10].m98763l();
        }
    }

    /* JADX INFO: renamed from: p */
    private List<C20609b> m98734p() {
        a aVarM98756c;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f102706l[i10].m98761j() && this.f102706l[i10].m98762k() && (aVarM98756c = this.f102706l[i10].m98756c()) != null) {
                arrayList.add(aVarM98756c);
            }
        }
        Collections.sort(arrayList, a.f102712c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f102713a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: A */
    public final void m98735A() {
        int iM98753h = b.m98753h(this.f102702h.m80405h(2), this.f102702h.m80405h(2), this.f102702h.m80405h(2), this.f102702h.m80405h(2));
        int iM98753h2 = b.m98753h(this.f102702h.m80405h(2), this.f102702h.m80405h(2), this.f102702h.m80405h(2), this.f102702h.m80405h(2));
        this.f102702h.m80415r(2);
        this.f102707m.m98765n(iM98753h, iM98753h2, b.m98752g(this.f102702h.m80405h(2), this.f102702h.m80405h(2), this.f102702h.m80405h(2)));
    }

    /* JADX INFO: renamed from: B */
    public final void m98736B() {
        this.f102702h.m80415r(4);
        int iM80405h = this.f102702h.m80405h(4);
        this.f102702h.m80415r(2);
        this.f102707m.m98766o(iM80405h, this.f102702h.m80405h(6));
    }

    /* JADX INFO: renamed from: C */
    public final void m98737C() {
        int iM98753h = b.m98753h(this.f102702h.m80405h(2), this.f102702h.m80405h(2), this.f102702h.m80405h(2), this.f102702h.m80405h(2));
        int iM80405h = this.f102702h.m80405h(2);
        int iM98752g = b.m98752g(this.f102702h.m80405h(2), this.f102702h.m80405h(2), this.f102702h.m80405h(2));
        if (this.f102702h.m80404g()) {
            iM80405h |= 4;
        }
        boolean zM80404g = this.f102702h.m80404g();
        int iM80405h2 = this.f102702h.m80405h(2);
        int iM80405h3 = this.f102702h.m80405h(2);
        int iM80405h4 = this.f102702h.m80405h(2);
        this.f102702h.m80415r(8);
        this.f102707m.m98768q(iM98753h, iM98752g, zM80404g, iM80405h, iM80405h2, iM80405h3, iM80405h4);
    }

    /* JADX INFO: renamed from: D */
    public final void m98738D() {
        c cVar = this.f102710p;
        int i10 = cVar.f102751d;
        int i11 = cVar.f102749b;
        if (i10 != (i11 * 2) - 1) {
            int i12 = cVar.f102748a;
            StringBuilder sb2 = new StringBuilder(115);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append((i11 * 2) - 1);
            sb2.append(", but current index is ");
            sb2.append(i10);
            sb2.append(" (sequence number ");
            sb2.append(i12);
            sb2.append(");");
            C15710s.m80710b("Cea708Decoder", sb2.toString());
        }
        C15679a0 c15679a0 = this.f102702h;
        c cVar2 = this.f102710p;
        c15679a0.m80412o(cVar2.f102750c, cVar2.f102751d);
        int iM80405h = this.f102702h.m80405h(3);
        int iM80405h2 = this.f102702h.m80405h(5);
        if (iM80405h == 7) {
            this.f102702h.m80415r(2);
            iM80405h = this.f102702h.m80405h(6);
            if (iM80405h < 7) {
                StringBuilder sb3 = new StringBuilder(44);
                sb3.append("Invalid extended service number: ");
                sb3.append(iM80405h);
                C15710s.m80717i("Cea708Decoder", sb3.toString());
            }
        }
        if (iM80405h2 == 0) {
            if (iM80405h != 0) {
                StringBuilder sb4 = new StringBuilder(59);
                sb4.append("serviceNumber is non-zero (");
                sb4.append(iM80405h);
                sb4.append(") when blockSize is 0");
                C15710s.m80717i("Cea708Decoder", sb4.toString());
                return;
            }
            return;
        }
        if (iM80405h != this.f102705k) {
            return;
        }
        int iM80402e = this.f102702h.m80402e() + (iM80405h2 * 8);
        boolean z10 = false;
        while (this.f102702h.m80399b() > 0 && this.f102702h.m80402e() < iM80402e) {
            int iM80405h3 = this.f102702h.m80405h(8);
            if (iM80405h3 == 16) {
                int iM80405h4 = this.f102702h.m80405h(8);
                if (iM80405h4 <= 31) {
                    m98742s(iM80405h4);
                } else {
                    if (iM80405h4 <= 127) {
                        m98747x(iM80405h4);
                    } else if (iM80405h4 <= 159) {
                        m98743t(iM80405h4);
                    } else if (iM80405h4 <= 255) {
                        m98748y(iM80405h4);
                    } else {
                        StringBuilder sb5 = new StringBuilder(37);
                        sb5.append("Invalid extended command: ");
                        sb5.append(iM80405h4);
                        C15710s.m80717i("Cea708Decoder", sb5.toString());
                    }
                    z10 = true;
                }
            } else if (iM80405h3 <= 31) {
                m98740q(iM80405h3);
            } else {
                if (iM80405h3 <= 127) {
                    m98745v(iM80405h3);
                } else if (iM80405h3 <= 159) {
                    m98741r(iM80405h3);
                } else if (iM80405h3 <= 255) {
                    m98746w(iM80405h3);
                } else {
                    StringBuilder sb6 = new StringBuilder(33);
                    sb6.append("Invalid base command: ");
                    sb6.append(iM80405h3);
                    C15710s.m80717i("Cea708Decoder", sb6.toString());
                }
                z10 = true;
            }
        }
        if (z10) {
            this.f102708n = m98734p();
        }
    }

    @Override // p780zc.AbstractC21131e, p755yc.InterfaceC20614g
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo97182b(long j10) {
        super.mo97182b(j10);
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: e */
    public InterfaceC20613f mo98706e() {
        List<C20609b> list = this.f102708n;
        this.f102709o = list;
        return new C21132f((List) C15678a.m80393e(list));
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: f */
    public void mo98707f(C20617j c20617j) {
        ByteBuffer byteBuffer = (ByteBuffer) C15678a.m80393e(c20617j.f98371c);
        this.f102701g.m80432N(byteBuffer.array(), byteBuffer.limit());
        while (this.f102701g.m80436a() >= 3) {
            int iM80422D = this.f102701g.m80422D();
            int i10 = iM80422D & 3;
            boolean z10 = (iM80422D & 4) == 4;
            byte bM80422D = (byte) this.f102701g.m80422D();
            byte bM80422D2 = (byte) this.f102701g.m80422D();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        m98739o();
                        int i11 = (bM80422D & CommandCode.COMMAND_REQ_UPDATE) >> 6;
                        int i12 = this.f102703i;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            m98733E();
                            int i13 = this.f102703i;
                            StringBuilder sb2 = new StringBuilder(71);
                            sb2.append("Sequence number discontinuity. previous=");
                            sb2.append(i13);
                            sb2.append(" current=");
                            sb2.append(i11);
                            C15710s.m80717i("Cea708Decoder", sb2.toString());
                        }
                        this.f102703i = i11;
                        int i14 = bM80422D & 63;
                        if (i14 == 0) {
                            i14 = 64;
                        }
                        c cVar = new c(i11, i14);
                        this.f102710p = cVar;
                        byte[] bArr = cVar.f102750c;
                        int i15 = cVar.f102751d;
                        cVar.f102751d = i15 + 1;
                        bArr[i15] = bM80422D2;
                    } else {
                        C15678a.m80389a(i10 == 2);
                        c cVar2 = this.f102710p;
                        if (cVar2 == null) {
                            C15710s.m80711c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f102750c;
                            int i16 = cVar2.f102751d;
                            int i17 = i16 + 1;
                            cVar2.f102751d = i17;
                            bArr2[i16] = bM80422D;
                            cVar2.f102751d = i16 + 2;
                            bArr2[i17] = bM80422D2;
                        }
                    }
                    c cVar3 = this.f102710p;
                    if (cVar3.f102751d == (cVar3.f102749b * 2) - 1) {
                        m98739o();
                    }
                }
            }
        }
    }

    @Override // p780zc.AbstractC21131e, p701wb.InterfaceC19689d
    public void flush() {
        super.flush();
        this.f102708n = null;
        this.f102709o = null;
        this.f102711q = 0;
        this.f102707m = this.f102706l[0];
        m98733E();
        this.f102710p = null;
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ C20617j mo94184d() throws C20615h {
        return super.mo94184d();
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ AbstractC20618k mo94182a() throws C20615h {
        return super.mo94182a();
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: k */
    public boolean mo98710k() {
        return this.f102708n != this.f102709o;
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ void mo94183c(C20617j c20617j) throws C20615h {
        super.mo94183c(c20617j);
    }

    /* JADX INFO: renamed from: o */
    public final void m98739o() {
        if (this.f102710p == null) {
            return;
        }
        m98738D();
        this.f102710p = null;
    }

    /* JADX INFO: renamed from: q */
    public final void m98740q(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f102708n = m98734p();
                return;
            }
            if (i10 == 8) {
                this.f102707m.m98755b();
                return;
            }
            switch (i10) {
                case 12:
                    m98733E();
                    break;
                case 13:
                    this.f102707m.m98754a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        StringBuilder sb2 = new StringBuilder(55);
                        sb2.append("Currently unsupported COMMAND_EXT1 Command: ");
                        sb2.append(i10);
                        C15710s.m80717i("Cea708Decoder", sb2.toString());
                        this.f102702h.m80415r(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        StringBuilder sb3 = new StringBuilder(54);
                        sb3.append("Currently unsupported COMMAND_P16 Command: ");
                        sb3.append(i10);
                        C15710s.m80717i("Cea708Decoder", sb3.toString());
                        this.f102702h.m80415r(16);
                    } else {
                        StringBuilder sb4 = new StringBuilder(31);
                        sb4.append("Invalid C0 command: ");
                        sb4.append(i10);
                        C15710s.m80717i("Cea708Decoder", sb4.toString());
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: r */
    public final void m98741r(int i10) {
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
                if (this.f102711q != i12) {
                    this.f102711q = i12;
                    this.f102707m = this.f102706l[i12];
                }
                break;
            case 136:
                while (i11 <= 8) {
                    if (this.f102702h.m80404g()) {
                        this.f102706l[8 - i11].m98758e();
                    }
                    i11++;
                }
                break;
            case 137:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f102702h.m80404g()) {
                        this.f102706l[8 - i13].m98767p(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f102702h.m80404g()) {
                        this.f102706l[8 - i11].m98767p(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f102702h.m80404g()) {
                        b bVar = this.f102706l[8 - i14];
                        bVar.m98767p(!bVar.m98762k());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f102702h.m80404g()) {
                        this.f102706l[8 - i11].m98763l();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f102702h.m80415r(8);
                break;
            case 142:
                break;
            case 143:
                m98733E();
                break;
            case 144:
                if (this.f102707m.m98760i()) {
                    m98749z();
                } else {
                    this.f102702h.m80415r(16);
                }
                break;
            case 145:
                if (this.f102707m.m98760i()) {
                    m98735A();
                } else {
                    this.f102702h.m80415r(24);
                }
                break;
            case 146:
                if (this.f102707m.m98760i()) {
                    m98736B();
                } else {
                    this.f102702h.m80415r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case BNExpandConstraintLayout.MIN_DISTANCE /* 150 */:
            default:
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("Invalid C1 command: ");
                sb2.append(i10);
                C15710s.m80717i("Cea708Decoder", sb2.toString());
                break;
            case 151:
                if (this.f102707m.m98760i()) {
                    m98737C();
                } else {
                    this.f102702h.m80415r(32);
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
                m98744u(i15);
                if (this.f102711q != i15) {
                    this.f102711q = i15;
                    this.f102707m = this.f102706l[i15];
                }
                break;
        }
    }

    @Override // p780zc.AbstractC21131e, p701wb.InterfaceC19689d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    /* JADX INFO: renamed from: s */
    public final void m98742s(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f102702h.m80415r(8);
        } else if (i10 <= 23) {
            this.f102702h.m80415r(16);
        } else if (i10 <= 31) {
            this.f102702h.m80415r(24);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m98743t(int i10) {
        if (i10 <= 135) {
            this.f102702h.m80415r(32);
            return;
        }
        if (i10 <= 143) {
            this.f102702h.m80415r(40);
        } else if (i10 <= 159) {
            this.f102702h.m80415r(2);
            this.f102702h.m80415r(this.f102702h.m80405h(6) * 8);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m98744u(int i10) {
        b bVar = this.f102706l[i10];
        this.f102702h.m80415r(2);
        boolean zM80404g = this.f102702h.m80404g();
        boolean zM80404g2 = this.f102702h.m80404g();
        boolean zM80404g3 = this.f102702h.m80404g();
        int iM80405h = this.f102702h.m80405h(3);
        boolean zM80404g4 = this.f102702h.m80404g();
        int iM80405h2 = this.f102702h.m80405h(7);
        int iM80405h3 = this.f102702h.m80405h(8);
        int iM80405h4 = this.f102702h.m80405h(4);
        int iM80405h5 = this.f102702h.m80405h(4);
        this.f102702h.m80415r(2);
        int iM80405h6 = this.f102702h.m80405h(6);
        this.f102702h.m80415r(2);
        bVar.m98759f(zM80404g, zM80404g2, zM80404g3, iM80405h, zM80404g4, iM80405h2, iM80405h3, iM80405h5, iM80405h6, iM80405h4, this.f102702h.m80405h(3), this.f102702h.m80405h(3));
    }

    /* JADX INFO: renamed from: v */
    public final void m98745v(int i10) {
        b bVar = this.f102707m;
        if (i10 == 127) {
            bVar.m98754a((char) 9835);
        } else {
            bVar.m98754a((char) (i10 & 255));
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m98746w(int i10) {
        this.f102707m.m98754a((char) (i10 & 255));
    }

    /* JADX INFO: renamed from: x */
    public final void m98747x(int i10) {
        if (i10 == 32) {
            this.f102707m.m98754a(' ');
            return;
        }
        if (i10 == 33) {
            this.f102707m.m98754a((char) 160);
            return;
        }
        if (i10 == 37) {
            this.f102707m.m98754a((char) 8230);
            return;
        }
        if (i10 == 42) {
            this.f102707m.m98754a((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f102707m.m98754a((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f102707m.m98754a((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f102707m.m98754a((char) 8482);
            return;
        }
        if (i10 == 58) {
            this.f102707m.m98754a((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f102707m.m98754a((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f102707m.m98754a((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f102707m.m98754a((char) 9608);
                break;
            case 49:
                this.f102707m.m98754a((char) 8216);
                break;
            case 50:
                this.f102707m.m98754a((char) 8217);
                break;
            case 51:
                this.f102707m.m98754a((char) 8220);
                break;
            case 52:
                this.f102707m.m98754a((char) 8221);
                break;
            case 53:
                this.f102707m.m98754a((char) 8226);
                break;
            default:
                switch (i10) {
                    case 118:
                        this.f102707m.m98754a((char) 8539);
                        break;
                    case 119:
                        this.f102707m.m98754a((char) 8540);
                        break;
                    case UMErrorCode.E_UM_BE_NOT_MAINPROCESS /* 120 */:
                        this.f102707m.m98754a((char) 8541);
                        break;
                    case UMErrorCode.E_UM_BE_EMPTY_URL_PATH /* 121 */:
                        this.f102707m.m98754a((char) 8542);
                        break;
                    case UMErrorCode.E_UM_BE_ERROR_WORK_MODE /* 122 */:
                        this.f102707m.m98754a((char) 9474);
                        break;
                    case 123:
                        this.f102707m.m98754a((char) 9488);
                        break;
                    case 124:
                        this.f102707m.m98754a((char) 9492);
                        break;
                    case 125:
                        this.f102707m.m98754a((char) 9472);
                        break;
                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                        this.f102707m.m98754a((char) 9496);
                        break;
                    case 127:
                        this.f102707m.m98754a((char) 9484);
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(33);
                        sb2.append("Invalid G2 character: ");
                        sb2.append(i10);
                        C15710s.m80717i("Cea708Decoder", sb2.toString());
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m98748y(int i10) {
        if (i10 == 160) {
            this.f102707m.m98754a((char) 13252);
            return;
        }
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("Invalid G3 character: ");
        sb2.append(i10);
        C15710s.m80717i("Cea708Decoder", sb2.toString());
        this.f102707m.m98754a('_');
    }

    /* JADX INFO: renamed from: z */
    public final void m98749z() {
        this.f102707m.m98764m(this.f102702h.m80405h(4), this.f102702h.m80405h(2), this.f102702h.m80405h(2), this.f102702h.m80404g(), this.f102702h.m80404g(), this.f102702h.m80405h(3), this.f102702h.m80405h(3));
    }
}
