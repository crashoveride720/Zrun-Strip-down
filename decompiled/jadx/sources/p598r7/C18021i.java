package p598r7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p432k7.C15248d;
import p453l7.AbstractC15637a;
import p453l7.C15640d;
import p453l7.C15651o;
import p453l7.C15653q;
import p509o7.C16694b;
import p509o7.C16695c;
import p509o7.C16696d;
import p554p7.C17400a;
import p554p7.C17401b;
import p554p7.C17403d;
import p554p7.C17410k;
import p554p7.C17411l;
import p554p7.C17412m;
import p572q7.C17632q;
import p572q7.EnumC17636u;
import p676v7.C19217b;
import p676v7.C19239x;
import p697w7.C19679c;
import p743y0.C20371i;

/* JADX INFO: renamed from: r7.i */
/* JADX INFO: loaded from: classes.dex */
public class C18021i extends AbstractC18014b {

    /* JADX INFO: renamed from: E */
    public final StringBuilder f92548E;

    /* JADX INFO: renamed from: F */
    public final RectF f92549F;

    /* JADX INFO: renamed from: G */
    public final Matrix f92550G;

    /* JADX INFO: renamed from: H */
    public final Paint f92551H;

    /* JADX INFO: renamed from: I */
    public final Paint f92552I;

    /* JADX INFO: renamed from: J */
    public final Map<C16696d, List<C15248d>> f92553J;

    /* JADX INFO: renamed from: K */
    public final C20371i<String> f92554K;

    /* JADX INFO: renamed from: L */
    public final List<d> f92555L;

    /* JADX INFO: renamed from: M */
    public final C15651o f92556M;

    /* JADX INFO: renamed from: N */
    public final C2546i0 f92557N;

    /* JADX INFO: renamed from: O */
    public final C2547j f92558O;

    /* JADX INFO: renamed from: P */
    public EnumC17636u f92559P;

    /* JADX INFO: renamed from: Q */
    public AbstractC15637a<Integer, Integer> f92560Q;

    /* JADX INFO: renamed from: R */
    public AbstractC15637a<Integer, Integer> f92561R;

    /* JADX INFO: renamed from: S */
    public AbstractC15637a<Integer, Integer> f92562S;

    /* JADX INFO: renamed from: T */
    public AbstractC15637a<Integer, Integer> f92563T;

    /* JADX INFO: renamed from: U */
    public AbstractC15637a<Float, Float> f92564U;

    /* JADX INFO: renamed from: V */
    public AbstractC15637a<Float, Float> f92565V;

    /* JADX INFO: renamed from: W */
    public AbstractC15637a<Float, Float> f92566W;

    /* JADX INFO: renamed from: X */
    public AbstractC15637a<Float, Float> f92567X;

    /* JADX INFO: renamed from: Y */
    public AbstractC15637a<Integer, Integer> f92568Y;

    /* JADX INFO: renamed from: Z */
    public AbstractC15637a<Float, Float> f92569Z;

    /* JADX INFO: renamed from: a0 */
    public AbstractC15637a<Typeface, Typeface> f92570a0;

    /* JADX INFO: renamed from: b0 */
    public AbstractC15637a<Integer, Integer> f92571b0;

    /* JADX INFO: renamed from: c0 */
    public AbstractC15637a<Integer, Integer> f92572c0;

    /* JADX INFO: renamed from: d0 */
    public AbstractC15637a<Integer, Integer> f92573d0;

    /* JADX INFO: renamed from: r7.i$a */
    public class a extends Paint {
        public a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: renamed from: r7.i$b */
    public class b extends Paint {
        public b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: renamed from: r7.i$c */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f92576a;

        static {
            int[] iArr = new int[C16694b.a.values().length];
            f92576a = iArr;
            try {
                iArr[C16694b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92576a[C16694b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92576a[C16694b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C18021i(C2546i0 c2546i0, C18017e c18017e) {
        C17411l c17411l;
        C17411l c17411l2;
        C17403d c17403d;
        C17411l c17411l3;
        C17403d c17403d2;
        C17411l c17411l4;
        C17403d c17403d3;
        C17412m c17412m;
        C17403d c17403d4;
        C17412m c17412m2;
        C17401b c17401b;
        C17412m c17412m3;
        C17401b c17401b2;
        C17412m c17412m4;
        C17400a c17400a;
        C17412m c17412m5;
        C17400a c17400a2;
        super(c2546i0, c18017e);
        this.f92548E = new StringBuilder(2);
        this.f92549F = new RectF();
        this.f92550G = new Matrix();
        this.f92551H = new a(1);
        this.f92552I = new b(1);
        this.f92553J = new HashMap();
        this.f92554K = new C20371i<>();
        this.f92555L = new ArrayList();
        this.f92559P = EnumC17636u.INDEX;
        this.f92557N = c2546i0;
        this.f92558O = c18017e.m87833c();
        C15651o c15651oMo85148a = c18017e.m87850t().mo85148a();
        this.f92556M = c15651oMo85148a;
        c15651oMo85148a.m80250a(this);
        m87812j(c15651oMo85148a);
        C17410k c17410kM87851u = c18017e.m87851u();
        if (c17410kM87851u != null && (c17412m5 = c17410kM87851u.f88925a) != null && (c17400a2 = c17412m5.f88931a) != null) {
            AbstractC15637a<Integer, Integer> abstractC15637aMo85148a = c17400a2.mo85148a();
            this.f92560Q = abstractC15637aMo85148a;
            abstractC15637aMo85148a.m80250a(this);
            m87812j(this.f92560Q);
        }
        if (c17410kM87851u != null && (c17412m4 = c17410kM87851u.f88925a) != null && (c17400a = c17412m4.f88932b) != null) {
            AbstractC15637a<Integer, Integer> abstractC15637aMo85148a2 = c17400a.mo85148a();
            this.f92562S = abstractC15637aMo85148a2;
            abstractC15637aMo85148a2.m80250a(this);
            m87812j(this.f92562S);
        }
        if (c17410kM87851u != null && (c17412m3 = c17410kM87851u.f88925a) != null && (c17401b2 = c17412m3.f88933c) != null) {
            C15640d c15640dMo85148a = c17401b2.mo85148a();
            this.f92564U = c15640dMo85148a;
            c15640dMo85148a.m80250a(this);
            m87812j(this.f92564U);
        }
        if (c17410kM87851u != null && (c17412m2 = c17410kM87851u.f88925a) != null && (c17401b = c17412m2.f88934d) != null) {
            C15640d c15640dMo85148a2 = c17401b.mo85148a();
            this.f92566W = c15640dMo85148a2;
            c15640dMo85148a2.m80250a(this);
            m87812j(this.f92566W);
        }
        if (c17410kM87851u != null && (c17412m = c17410kM87851u.f88925a) != null && (c17403d4 = c17412m.f88935e) != null) {
            AbstractC15637a<Integer, Integer> abstractC15637aMo85148a3 = c17403d4.mo85148a();
            this.f92568Y = abstractC15637aMo85148a3;
            abstractC15637aMo85148a3.m80250a(this);
            m87812j(this.f92568Y);
        }
        if (c17410kM87851u != null && (c17411l4 = c17410kM87851u.f88926b) != null && (c17403d3 = c17411l4.f88927a) != null) {
            AbstractC15637a<Integer, Integer> abstractC15637aMo85148a4 = c17403d3.mo85148a();
            this.f92571b0 = abstractC15637aMo85148a4;
            abstractC15637aMo85148a4.m80250a(this);
            m87812j(this.f92571b0);
        }
        if (c17410kM87851u != null && (c17411l3 = c17410kM87851u.f88926b) != null && (c17403d2 = c17411l3.f88928b) != null) {
            AbstractC15637a<Integer, Integer> abstractC15637aMo85148a5 = c17403d2.mo85148a();
            this.f92572c0 = abstractC15637aMo85148a5;
            abstractC15637aMo85148a5.m80250a(this);
            m87812j(this.f92572c0);
        }
        if (c17410kM87851u != null && (c17411l2 = c17410kM87851u.f88926b) != null && (c17403d = c17411l2.f88929c) != null) {
            AbstractC15637a<Integer, Integer> abstractC15637aMo85148a6 = c17403d.mo85148a();
            this.f92573d0 = abstractC15637aMo85148a6;
            abstractC15637aMo85148a6.m80250a(this);
            m87812j(this.f92573d0);
        }
        if (c17410kM87851u == null || (c17411l = c17410kM87851u.f88926b) == null) {
            return;
        }
        this.f92559P = c17411l.f88930d;
    }

    /* JADX INFO: renamed from: P */
    public final String m87859P(String str, int i10) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m87874e0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        if (this.f92554K.m96023c(j10)) {
            return this.f92554K.m96024d(j10);
        }
        this.f92548E.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            this.f92548E.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = this.f92548E.toString();
        this.f92554K.m96028i(j10, string);
        return string;
    }

    /* JADX INFO: renamed from: Q */
    public final void m87860Q(C16694b c16694b, int i10, int i11) {
        AbstractC15637a<Integer, Integer> abstractC15637a = this.f92561R;
        if (abstractC15637a != null) {
            this.f92551H.setColor(abstractC15637a.mo80257h().intValue());
        } else if (this.f92560Q == null || !m87873d0(i11)) {
            this.f92551H.setColor(c16694b.f86649h);
        } else {
            this.f92551H.setColor(this.f92560Q.mo80257h().intValue());
        }
        AbstractC15637a<Integer, Integer> abstractC15637a2 = this.f92563T;
        if (abstractC15637a2 != null) {
            this.f92552I.setColor(abstractC15637a2.mo80257h().intValue());
        } else if (this.f92562S == null || !m87873d0(i11)) {
            this.f92552I.setColor(c16694b.f86650i);
        } else {
            this.f92552I.setColor(this.f92562S.mo80257h().intValue());
        }
        int iIntValue = 100;
        int iIntValue2 = this.f92472x.m80314h() == null ? 100 : this.f92472x.m80314h().mo80257h().intValue();
        if (this.f92568Y != null && m87873d0(i11)) {
            iIntValue = this.f92568Y.mo80257h().intValue();
        }
        int iRound = Math.round(((((iIntValue2 * 255.0f) / 100.0f) * (iIntValue / 100.0f)) * i10) / 255.0f);
        this.f92551H.setAlpha(iRound);
        this.f92552I.setAlpha(iRound);
        AbstractC15637a<Float, Float> abstractC15637a3 = this.f92565V;
        if (abstractC15637a3 != null) {
            this.f92552I.setStrokeWidth(abstractC15637a3.mo80257h().floatValue());
        } else if (this.f92564U == null || !m87873d0(i11)) {
            this.f92552I.setStrokeWidth(c16694b.f86651j * C19239x.m92871e());
        } else {
            this.f92552I.setStrokeWidth(this.f92564U.mo80257h().floatValue());
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m87861R(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        canvas.drawText(str, 0, str.length(), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, paint);
    }

    /* JADX INFO: renamed from: S */
    public final void m87862S(C16696d c16696d, float f10, C16694b c16694b, Canvas canvas, int i10, int i11) {
        m87860Q(c16694b, i11, i10);
        List<C15248d> listM87870a0 = m87870a0(c16696d);
        for (int i12 = 0; i12 < listM87870a0.size(); i12++) {
            Path path = listM87870a0.get(i12).getPath();
            path.computeBounds(this.f92549F, false);
            this.f92550G.reset();
            this.f92550G.preTranslate(LlmConfig.TEMPERATURE_MIN, (-c16694b.f86648g) * C19239x.m92871e());
            this.f92550G.preScale(f10, f10);
            path.transform(this.f92550G);
            if (c16694b.f86652k) {
                m87865V(path, this.f92551H, canvas);
                m87865V(path, this.f92552I, canvas);
            } else {
                m87865V(path, this.f92552I, canvas);
                m87865V(path, this.f92551H, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m87863T(String str, C16694b c16694b, Canvas canvas, int i10, int i11) {
        m87860Q(c16694b, i11, i10);
        if (c16694b.f86652k) {
            m87861R(str, this.f92551H, canvas);
            m87861R(str, this.f92552I, canvas);
        } else {
            m87861R(str, this.f92552I, canvas);
            m87861R(str, this.f92551H, canvas);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m87864U(String str, C16694b c16694b, Canvas canvas, float f10, int i10, int i11) {
        int length = 0;
        while (length < str.length()) {
            String strM87859P = m87859P(str, length);
            C16694b c16694b2 = c16694b;
            Canvas canvas2 = canvas;
            m87863T(strM87859P, c16694b2, canvas2, i10 + length, i11);
            canvas2.translate(this.f92551H.measureText(strM87859P) + f10, LlmConfig.TEMPERATURE_MIN);
            length += strM87859P.length();
            c16694b = c16694b2;
            canvas = canvas2;
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m87865V(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: renamed from: W */
    public final void m87866W(String str, C16694b c16694b, C16695c c16695c, Canvas canvas, float f10, float f11, float f12, int i10) {
        C16694b c16694b2;
        Canvas canvas2;
        float f13;
        int i11;
        int i12 = 0;
        while (i12 < str.length()) {
            C16696d c16696dM96051d = this.f92558O.m10835c().m96051d(C16696d.m83557c(str.charAt(i12), c16695c.m83552a(), c16695c.m83554c()));
            if (c16696dM96051d == null) {
                c16694b2 = c16694b;
                canvas2 = canvas;
                f13 = f11;
                i11 = i10;
            } else {
                c16694b2 = c16694b;
                canvas2 = canvas;
                f13 = f11;
                i11 = i10;
                m87862S(c16696dM96051d, f13, c16694b2, canvas2, i12, i11);
                canvas2.translate((((float) c16696dM96051d.m83559b()) * f13 * C19239x.m92871e()) + f12, LlmConfig.TEMPERATURE_MIN);
            }
            i12++;
            f11 = f13;
            c16694b = c16694b2;
            canvas = canvas2;
            i10 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x0095  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX INFO: renamed from: X */
    public final void m87867X(C16694b c16694b, C16695c c16695c, Canvas canvas, int i10) {
        float fFloatValue;
        float fM92871e;
        List<String> listM87871b0;
        int size;
        int i11;
        int i12;
        int length;
        PointF pointF;
        float f10;
        float f11;
        List<d> listM87876g0;
        int i13;
        d dVar;
        float fMeasureText;
        float f12;
        int i14;
        C18021i c18021i = this;
        C16694b c16694b2 = c16694b;
        C16695c c16695c2 = c16695c;
        Typeface typefaceM87872c0 = c18021i.m87872c0(c16695c2);
        if (typefaceM87872c0 == null) {
            return;
        }
        String str = c16694b2.f86642a;
        c18021i.f92557N.m10796a0();
        c18021i.f92551H.setTypeface(typefaceM87872c0);
        AbstractC15637a<Float, Float> abstractC15637a = c18021i.f92569Z;
        float fFloatValue2 = abstractC15637a != null ? abstractC15637a.mo80257h().floatValue() : c16694b2.f86644c;
        c18021i.f92551H.setTextSize(C19239x.m92871e() * fFloatValue2);
        c18021i.f92552I.setTypeface(c18021i.f92551H.getTypeface());
        c18021i.f92552I.setTextSize(c18021i.f92551H.getTextSize());
        float f13 = c16694b2.f86646e / 10.0f;
        AbstractC15637a<Float, Float> abstractC15637a2 = c18021i.f92567X;
        if (abstractC15637a2 == null) {
            AbstractC15637a<Float, Float> abstractC15637a3 = c18021i.f92566W;
            if (abstractC15637a3 != null) {
                fFloatValue = abstractC15637a3.mo80257h().floatValue();
            }
            fM92871e = ((f13 * C19239x.m92871e()) * fFloatValue2) / 100.0f;
            listM87871b0 = c18021i.m87871b0(str);
            size = listM87871b0.size();
            i11 = -1;
            i12 = 0;
            length = 0;
            while (i12 < size) {
                String str2 = listM87871b0.get(i12);
                pointF = c16694b2.f86654m;
                if (pointF == null) {
                    f10 = LlmConfig.TEMPERATURE_MIN;
                } else {
                    f10 = pointF.x;
                }
                f11 = fM92871e;
                listM87876g0 = c18021i.m87876g0(str2, f10, c16695c2, LlmConfig.TEMPERATURE_MIN, f11, false);
                i13 = 0;
                while (i13 < listM87876g0.size()) {
                    dVar = listM87876g0.get(i13);
                    i11++;
                    canvas.save();
                    if (c18021i.f92556M != null && c18021i.f92569Z == null && c18021i.f92567X == null) {
                        fMeasureText = dVar.f92578b;
                    } else {
                        fMeasureText = c18021i.f92551H.measureText(dVar.f92577a);
                    }
                    if (c18021i.m87875f0(canvas, c16694b2, i11, fMeasureText)) {
                        f12 = f11;
                        i14 = length;
                        c18021i.m87864U(dVar.f92577a, c16694b2, canvas, f12, i14, i10);
                    } else {
                        f12 = f11;
                        i14 = length;
                    }
                    length = i14 + dVar.f92577a.length();
                    canvas.restore();
                    i13++;
                    c18021i = this;
                    c16694b2 = c16694b;
                    f11 = f12;
                }
                fM92871e = f11;
                i12++;
                c18021i = this;
                c16694b2 = c16694b;
                c16695c2 = c16695c;
            }
        }
        fFloatValue = abstractC15637a2.mo80257h().floatValue();
        f13 += fFloatValue;
        fM92871e = ((f13 * C19239x.m92871e()) * fFloatValue2) / 100.0f;
        listM87871b0 = c18021i.m87871b0(str);
        size = listM87871b0.size();
        i11 = -1;
        i12 = 0;
        length = 0;
        while (i12 < size) {
            String str3 = listM87871b0.get(i12);
            pointF = c16694b2.f86654m;
            if (pointF == null) {
                f10 = LlmConfig.TEMPERATURE_MIN;
            } else {
                f10 = pointF.x;
            }
            f11 = fM92871e;
            listM87876g0 = c18021i.m87876g0(str3, f10, c16695c2, LlmConfig.TEMPERATURE_MIN, f11, false);
            i13 = 0;
            while (i13 < listM87876g0.size()) {
                dVar = listM87876g0.get(i13);
                i11++;
                canvas.save();
                if (c18021i.f92556M != null) {
                    fMeasureText = c18021i.f92551H.measureText(dVar.f92577a);
                } else {
                    fMeasureText = c18021i.f92551H.measureText(dVar.f92577a);
                }
                if (c18021i.m87875f0(canvas, c16694b2, i11, fMeasureText)) {
                    f12 = f11;
                    i14 = length;
                    c18021i.m87864U(dVar.f92577a, c16694b2, canvas, f12, i14, i10);
                } else {
                    f12 = f11;
                    i14 = length;
                }
                length = i14 + dVar.f92577a.length();
                canvas.restore();
                i13++;
                c18021i = this;
                c16694b2 = c16694b;
                f11 = f12;
            }
            fM92871e = f11;
            i12++;
            c18021i = this;
            c16694b2 = c16694b;
            c16695c2 = c16695c;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX INFO: renamed from: Y */
    public final void m87868Y(C16694b c16694b, Matrix matrix, C16695c c16695c, Canvas canvas, int i10) {
        float fFloatValue;
        float f10;
        int i11;
        int i12;
        PointF pointF;
        float f11;
        List<d> listM87876g0;
        int i13;
        d dVar;
        float f12;
        float f13;
        C18021i c18021i = this;
        C16694b c16694b2 = c16694b;
        AbstractC15637a<Float, Float> abstractC15637a = c18021i.f92569Z;
        float fFloatValue2 = (abstractC15637a != null ? abstractC15637a.mo80257h().floatValue() : c16694b2.f86644c) / 100.0f;
        float fM92873g = C19239x.m92873g(matrix);
        List<String> listM87871b0 = c18021i.m87871b0(c16694b2.f86642a);
        int size = listM87871b0.size();
        float f14 = c16694b2.f86646e / 10.0f;
        AbstractC15637a<Float, Float> abstractC15637a2 = c18021i.f92567X;
        if (abstractC15637a2 == null) {
            AbstractC15637a<Float, Float> abstractC15637a3 = c18021i.f92566W;
            if (abstractC15637a3 != null) {
                fFloatValue = abstractC15637a3.mo80257h().floatValue();
            }
            f10 = f14;
            i11 = -1;
            i12 = 0;
            while (i12 < size) {
                String str = listM87871b0.get(i12);
                pointF = c16694b2.f86654m;
                if (pointF == null) {
                    f11 = LlmConfig.TEMPERATURE_MIN;
                } else {
                    f11 = pointF.x;
                }
                listM87876g0 = c18021i.m87876g0(str, f11, c16695c, fFloatValue2, f10, true);
                i13 = 0;
                while (i13 < listM87876g0.size()) {
                    dVar = listM87876g0.get(i13);
                    i11++;
                    canvas.save();
                    if (c18021i.m87875f0(canvas, c16694b2, i11, dVar.f92578b)) {
                        float f15 = fFloatValue2;
                        C16694b c16694b3 = c16694b2;
                        f12 = f10;
                        f13 = fM92873g;
                        c18021i.m87866W(dVar.f92577a, c16694b3, c16695c, canvas, f13, f15, f12, i10);
                        fFloatValue2 = f15;
                    } else {
                        f12 = f10;
                        f13 = fM92873g;
                    }
                    canvas.restore();
                    i13++;
                    c18021i = this;
                    fM92873g = f13;
                    f10 = f12;
                    c16694b2 = c16694b;
                }
                i12++;
                c18021i = this;
                f10 = f10;
                c16694b2 = c16694b;
            }
        }
        fFloatValue = abstractC15637a2.mo80257h().floatValue();
        f14 += fFloatValue;
        f10 = f14;
        i11 = -1;
        i12 = 0;
        while (i12 < size) {
            String str2 = listM87871b0.get(i12);
            pointF = c16694b2.f86654m;
            if (pointF == null) {
                f11 = LlmConfig.TEMPERATURE_MIN;
            } else {
                f11 = pointF.x;
            }
            listM87876g0 = c18021i.m87876g0(str2, f11, c16695c, fFloatValue2, f10, true);
            i13 = 0;
            while (i13 < listM87876g0.size()) {
                dVar = listM87876g0.get(i13);
                i11++;
                canvas.save();
                if (c18021i.m87875f0(canvas, c16694b2, i11, dVar.f92578b)) {
                    float f16 = fFloatValue2;
                    C16694b c16694b4 = c16694b2;
                    f12 = f10;
                    f13 = fM92873g;
                    c18021i.m87866W(dVar.f92577a, c16694b4, c16695c, canvas, f13, f16, f12, i10);
                    fFloatValue2 = f16;
                } else {
                    f12 = f10;
                    f13 = fM92873g;
                }
                canvas.restore();
                i13++;
                c18021i = this;
                fM92873g = f13;
                f10 = f12;
                c16694b2 = c16694b;
            }
            i12++;
            c18021i = this;
            f10 = f10;
            c16694b2 = c16694b;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final d m87869Z(int i10) {
        int size = this.f92555L.size();
        while (true) {
            List<d> list = this.f92555L;
            if (size >= i10) {
                return list.get(i10 - 1);
            }
            list.add(new d(null));
            size++;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final List<C15248d> m87870a0(C16696d c16696d) {
        if (this.f92553J.containsKey(c16696d)) {
            return this.f92553J.get(c16696d);
        }
        List<C17632q> listM83558a = c16696d.m83558a();
        int size = listM83558a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new C15248d(this.f92557N, this, listM83558a.get(i10), this.f92558O));
        }
        this.f92553J.put(c16696d, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b0 */
    public final List<String> m87871b0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    /* JADX INFO: renamed from: c0 */
    public final Typeface m87872c0(C16695c c16695c) {
        Typeface typefaceMo80257h;
        AbstractC15637a<Typeface, Typeface> abstractC15637a = this.f92570a0;
        if (abstractC15637a != null && (typefaceMo80257h = abstractC15637a.mo80257h()) != null) {
            return typefaceMo80257h;
        }
        Typeface typefaceM10797b0 = this.f92557N.m10797b0(c16695c);
        return typefaceM10797b0 != null ? typefaceM10797b0 : c16695c.m83555d();
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m87873d0(int i10) {
        int length = this.f92556M.mo80257h().f86642a.length();
        AbstractC15637a<Integer, Integer> abstractC15637a = this.f92571b0;
        if (abstractC15637a == null || this.f92572c0 == null) {
            return true;
        }
        int iMin = Math.min(abstractC15637a.mo80257h().intValue(), this.f92572c0.mo80257h().intValue());
        int iMax = Math.max(this.f92571b0.mo80257h().intValue(), this.f92572c0.mo80257h().intValue());
        AbstractC15637a<Integer, Integer> abstractC15637a2 = this.f92573d0;
        if (abstractC15637a2 != null) {
            int iIntValue = abstractC15637a2.mo80257h().intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.f92559P == EnumC17636u.INDEX) {
            return i10 >= iMin && i10 < iMax;
        }
        float f10 = (i10 / length) * 100.0f;
        return f10 >= ((float) iMin) && f10 < ((float) iMax);
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m87874e0(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 8 || Character.getType(i10) == 19;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m87875f0(Canvas canvas, C16694b c16694b, int i10, float f10) {
        PointF pointF = c16694b.f86653l;
        PointF pointF2 = c16694b.f86654m;
        float fM92871e = C19239x.m92871e();
        float f11 = LlmConfig.TEMPERATURE_MIN;
        float f12 = (i10 * c16694b.f86647f * fM92871e) + (pointF == null ? 0.0f : (c16694b.f86647f * fM92871e) + pointF.y);
        if (this.f92557N.m10761H() && pointF2 != null && pointF != null && f12 >= pointF.y + pointF2.y + c16694b.f86644c) {
            return false;
        }
        float f13 = pointF == null ? 0.0f : pointF.x;
        if (pointF2 != null) {
            f11 = pointF2.x;
        }
        int i11 = c.f92576a[c16694b.f86645d.ordinal()];
        if (i11 == 1) {
            canvas.translate(f13, f12);
        } else if (i11 == 2) {
            canvas.translate((f13 + f11) - f10, f12);
        } else if (i11 == 3) {
            canvas.translate((f13 + (f11 / 2.0f)) - (f10 / 2.0f), f12);
        }
        return true;
    }

    @Override // p598r7.AbstractC18014b, p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        super.mo78897g(rectF, matrix, z10);
        rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f92558O.m10834b().width(), this.f92558O.m10834b().height());
    }

    /* JADX INFO: renamed from: g0 */
    public final List<d> m87876g0(String str, float f10, C16695c c16695c, float f11, float f12, boolean z10) {
        float fMeasureText;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char cCharAt = str.charAt(i13);
            if (z10) {
                C16696d c16696dM96051d = this.f92558O.m10835c().m96051d(C16696d.m83557c(cCharAt, c16695c.m83552a(), c16695c.m83554c()));
                if (c16696dM96051d != null) {
                    fMeasureText = ((float) c16696dM96051d.m83559b()) * f11 * C19239x.m92871e();
                }
            } else {
                fMeasureText = this.f92551H.measureText(str.substring(i13, i13 + 1));
            }
            float f16 = fMeasureText + f12;
            if (cCharAt == ' ') {
                z11 = true;
                f15 = f16;
            } else if (z11) {
                z11 = false;
                i12 = i13;
                f14 = f16;
            } else {
                f14 += f16;
            }
            f13 += f16;
            if (f10 > LlmConfig.TEMPERATURE_MIN && f13 >= f10 && cCharAt != ' ') {
                i10++;
                d dVarM87869Z = m87869Z(i10);
                if (i12 == i11) {
                    String strSubstring = str.substring(i11, i13);
                    String strTrim = strSubstring.trim();
                    dVarM87869Z.m87879c(strTrim, (f13 - f16) - ((strTrim.length() - strSubstring.length()) * f15));
                    i11 = i13;
                    i12 = i11;
                    f13 = f16;
                    f14 = f13;
                } else {
                    String strSubstring2 = str.substring(i11, i12 - 1);
                    String strTrim2 = strSubstring2.trim();
                    dVarM87869Z.m87879c(strTrim2, ((f13 - f14) - ((strSubstring2.length() - strTrim2.length()) * f15)) - f15);
                    f13 = f14;
                    i11 = i12;
                }
            }
        }
        if (f13 > LlmConfig.TEMPERATURE_MIN) {
            i10++;
            m87869Z(i10).m87879c(str.substring(i11), f13);
        }
        return this.f92555L.subList(0, i10);
    }

    @Override // p598r7.AbstractC18014b, p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        super.mo78899i(t10, c19679c);
        if (t10 == InterfaceC2560p0.f12063a) {
            AbstractC15637a<Integer, Integer> abstractC15637a = this.f92561R;
            if (abstractC15637a != null) {
                m87804H(abstractC15637a);
            }
            if (c19679c == null) {
                this.f92561R = null;
                return;
            }
            C15653q c15653q = new C15653q(c19679c);
            this.f92561R = c15653q;
            c15653q.m80250a(this);
            m87812j(this.f92561R);
            return;
        }
        if (t10 == InterfaceC2560p0.f12064b) {
            AbstractC15637a<Integer, Integer> abstractC15637a2 = this.f92563T;
            if (abstractC15637a2 != null) {
                m87804H(abstractC15637a2);
            }
            if (c19679c == null) {
                this.f92563T = null;
                return;
            }
            C15653q c15653q2 = new C15653q(c19679c);
            this.f92563T = c15653q2;
            c15653q2.m80250a(this);
            m87812j(this.f92563T);
            return;
        }
        if (t10 == InterfaceC2560p0.f12081s) {
            AbstractC15637a<Float, Float> abstractC15637a3 = this.f92565V;
            if (abstractC15637a3 != null) {
                m87804H(abstractC15637a3);
            }
            if (c19679c == null) {
                this.f92565V = null;
                return;
            }
            C15653q c15653q3 = new C15653q(c19679c);
            this.f92565V = c15653q3;
            c15653q3.m80250a(this);
            m87812j(this.f92565V);
            return;
        }
        if (t10 == InterfaceC2560p0.f12082t) {
            AbstractC15637a<Float, Float> abstractC15637a4 = this.f92567X;
            if (abstractC15637a4 != null) {
                m87804H(abstractC15637a4);
            }
            if (c19679c == null) {
                this.f92567X = null;
                return;
            }
            C15653q c15653q4 = new C15653q(c19679c);
            this.f92567X = c15653q4;
            c15653q4.m80250a(this);
            m87812j(this.f92567X);
            return;
        }
        if (t10 == InterfaceC2560p0.f12052F) {
            AbstractC15637a<Float, Float> abstractC15637a5 = this.f92569Z;
            if (abstractC15637a5 != null) {
                m87804H(abstractC15637a5);
            }
            if (c19679c == null) {
                this.f92569Z = null;
                return;
            }
            C15653q c15653q5 = new C15653q(c19679c);
            this.f92569Z = c15653q5;
            c15653q5.m80250a(this);
            m87812j(this.f92569Z);
            return;
        }
        if (t10 != InterfaceC2560p0.f12059M) {
            if (t10 == InterfaceC2560p0.f12061O) {
                this.f92556M.m80305s(c19679c);
                return;
            }
            return;
        }
        AbstractC15637a<Typeface, Typeface> abstractC15637a6 = this.f92570a0;
        if (abstractC15637a6 != null) {
            m87804H(abstractC15637a6);
        }
        if (c19679c == null) {
            this.f92570a0 = null;
            return;
        }
        C15653q c15653q6 = new C15653q(c19679c);
        this.f92570a0 = c15653q6;
        c15653q6.m80250a(this);
        m87812j(this.f92570a0);
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: u */
    public void mo87823u(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        Canvas canvas2;
        C16694b c16694bMo80257h = this.f92556M.mo80257h();
        C16695c c16695c = this.f92558O.m10839g().get(c16694bMo80257h.f86643b);
        if (c16695c == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m87860Q(c16694bMo80257h, i10, 0);
        if (this.f92557N.m10792W0()) {
            canvas2 = canvas;
            m87868Y(c16694bMo80257h, matrix, c16695c, canvas2, i10);
        } else {
            canvas2 = canvas;
            m87867X(c16694bMo80257h, c16695c, canvas2, i10);
        }
        canvas2.restore();
    }

    /* JADX INFO: renamed from: r7.i$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public String f92577a;

        /* JADX INFO: renamed from: b */
        public float f92578b;

        public d() {
            this.f92577a = "";
            this.f92578b = LlmConfig.TEMPERATURE_MIN;
        }

        /* JADX INFO: renamed from: c */
        public void m87879c(String str, float f10) {
            this.f92577a = str;
            this.f92578b = f10;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }
}
