package p602rb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import gb.C13929a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import lb.AbstractC15676e;
import p436kb.C15280h;
import p436kb.C15281i;
import p479mb.C15943c;
import p494nb.InterfaceC16448d;
import p513ob.InterfaceC16736d;
import p513ob.InterfaceC16737e;
import sb.AbstractC18453i;
import sb.C18448d;
import sb.C18449e;
import sb.C18451g;
import sb.C18454j;

/* JADX INFO: renamed from: rb.g */
/* JADX INFO: loaded from: classes3.dex */
public class C18036g extends AbstractC18037h {

    /* JADX INFO: renamed from: i */
    public InterfaceC16448d f92651i;

    /* JADX INFO: renamed from: j */
    public Paint f92652j;

    /* JADX INFO: renamed from: k */
    public WeakReference<Bitmap> f92653k;

    /* JADX INFO: renamed from: l */
    public Canvas f92654l;

    /* JADX INFO: renamed from: m */
    public Bitmap.Config f92655m;

    /* JADX INFO: renamed from: n */
    public Path f92656n;

    /* JADX INFO: renamed from: o */
    public Path f92657o;

    /* JADX INFO: renamed from: p */
    public float[] f92658p;

    /* JADX INFO: renamed from: q */
    public Path f92659q;

    /* JADX INFO: renamed from: r */
    public HashMap<InterfaceC16736d, b> f92660r;

    /* JADX INFO: renamed from: s */
    public float[] f92661s;

    /* JADX INFO: renamed from: rb.g$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f92662a;

        static {
            int[] iArr = new int[C15281i.a.values().length];
            f92662a = iArr;
            try {
                iArr[C15281i.a.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92662a[C15281i.a.STEPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92662a[C15281i.a.CUBIC_BEZIER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92662a[C15281i.a.HORIZONTAL_BEZIER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C18036g(InterfaceC16448d interfaceC16448d, C13929a c13929a, C18454j c18454j) {
        super(c13929a, c18454j);
        this.f92655m = Bitmap.Config.ARGB_8888;
        this.f92656n = new Path();
        this.f92657o = new Path();
        this.f92658p = new float[4];
        this.f92659q = new Path();
        this.f92660r = new HashMap<>();
        this.f92661s = new float[2];
        this.f92651i = interfaceC16448d;
        Paint paint = new Paint(1);
        this.f92652j = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f92652j.setColor(-1);
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: b */
    public void mo87909b(Canvas canvas) {
        int iM89572m = (int) this.f92689a.m89572m();
        int iM89571l = (int) this.f92689a.m89571l();
        WeakReference<Bitmap> weakReference = this.f92653k;
        Bitmap bitmapCreateBitmap = weakReference == null ? null : weakReference.get();
        if (bitmapCreateBitmap == null || bitmapCreateBitmap.getWidth() != iM89572m || bitmapCreateBitmap.getHeight() != iM89571l) {
            if (iM89572m <= 0 || iM89571l <= 0) {
                return;
            }
            bitmapCreateBitmap = Bitmap.createBitmap(iM89572m, iM89571l, this.f92655m);
            this.f92653k = new WeakReference<>(bitmapCreateBitmap);
            this.f92654l = new Canvas(bitmapCreateBitmap);
        }
        bitmapCreateBitmap.eraseColor(0);
        for (T t10 : this.f92651i.getLineData().m79072h()) {
            if (t10.isVisible()) {
                m87931q(canvas, t10);
            }
        }
        canvas.drawBitmap(bitmapCreateBitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f92636c);
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: c */
    public void mo87910c(Canvas canvas) {
        m87928n(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: d */
    public void mo87911d(Canvas canvas, C15943c[] c15943cArr) {
        C15280h lineData = this.f92651i.getLineData();
        for (C15943c c15943c : c15943cArr) {
            InterfaceC16737e interfaceC16737e = (InterfaceC16737e) lineData.mo79069e(c15943c.m81450c());
            if (interfaceC16737e != null && interfaceC16737e.mo79064y0()) {
                ?? Mo79095U = interfaceC16737e.mo79095U(c15943c.m81452e(), c15943c.m81454g());
                if (m87918h(Mo79095U, interfaceC16737e)) {
                    C18448d c18448dM89504b = this.f92651i.getTransformer(interfaceC16737e.mo79046H()).m89504b(Mo79095U.getX(), Mo79095U.getY() * this.f92635b.m73709d());
                    c15943c.m81456i((float) c18448dM89504b.f94074c, (float) c18448dM89504b.f94075d);
                    m87944j(canvas, (float) c18448dM89504b.f94074c, (float) c18448dM89504b.f94075d, interfaceC16737e);
                }
            }
        }
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: e */
    public void mo87912e(Canvas canvas) {
        Entry entry;
        C18036g c18036g = this;
        if (c18036g.mo87922g(c18036g.f92651i)) {
            List<T> listM79072h = c18036g.f92651i.getLineData().m79072h();
            int i10 = 0;
            while (i10 < listM79072h.size()) {
                InterfaceC16737e interfaceC16737e = (InterfaceC16737e) listM79072h.get(i10);
                if (c18036g.m87919i(interfaceC16737e) && interfaceC16737e.mo79101v0() >= 1) {
                    c18036g.m87921a(interfaceC16737e);
                    C18451g transformer = c18036g.f92651i.getTransformer(interfaceC16737e.mo79046H());
                    int iMo79108d0 = (int) (interfaceC16737e.mo79108d0() * 1.75f);
                    if (!interfaceC16737e.mo79113x0()) {
                        iMo79108d0 /= 2;
                    }
                    int i11 = iMo79108d0;
                    c18036g.f92630g.m87920a(c18036g.f92651i, interfaceC16737e);
                    float fM73708c = c18036g.f92635b.m73708c();
                    float fM73709d = c18036g.f92635b.m73709d();
                    AbstractC18032c.a aVar = c18036g.f92630g;
                    float[] fArrM89503a = transformer.m89503a(interfaceC16737e, fM73708c, fM73709d, aVar.f92631a, aVar.f92632b);
                    AbstractC15676e abstractC15676eMo79058q = interfaceC16737e.mo79058q();
                    C18449e c18449eM89491d = C18449e.m89491d(interfaceC16737e.mo79061w0());
                    c18449eM89491d.f94078c = AbstractC18453i.m89520e(c18449eM89491d.f94078c);
                    c18449eM89491d.f94079d = AbstractC18453i.m89520e(c18449eM89491d.f94079d);
                    int i12 = 0;
                    while (i12 < fArrM89503a.length) {
                        float f10 = fArrM89503a[i12];
                        float f11 = fArrM89503a[i12 + 1];
                        if (!c18036g.f92689a.m89585z(f10)) {
                            break;
                        }
                        if (c18036g.f92689a.m89584y(f10) && c18036g.f92689a.m89544C(f11)) {
                            int i13 = i12 / 2;
                            Entry entryMo79100s = interfaceC16737e.mo79100s(c18036g.f92630g.f92631a + i13);
                            if (interfaceC16737e.mo79043F()) {
                                entry = entryMo79100s;
                                c18036g.m87935u(canvas, abstractC15676eMo79058q.m80386f(entryMo79100s), f10, f11 - i11, interfaceC16737e.mo79062x(i13));
                            } else {
                                entry = entryMo79100s;
                            }
                            if (entry.getIcon() != null && interfaceC16737e.mo79050W()) {
                                Drawable icon = entry.getIcon();
                                AbstractC18453i.m89521f(canvas, icon, (int) (f10 + c18449eM89491d.f94078c), (int) (f11 + c18449eM89491d.f94079d), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                            }
                        }
                        i12 += 2;
                        c18036g = this;
                    }
                    C18449e.m89492f(c18449eM89491d);
                }
                i10++;
                c18036g = this;
            }
        }
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: f */
    public void mo87913f() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX INFO: renamed from: n */
    public void m87928n(Canvas canvas) {
        b bVar;
        Bitmap bitmapM87939b;
        this.f92636c.setStyle(Paint.Style.FILL);
        float fM73709d = this.f92635b.m73709d();
        float[] fArr = this.f92661s;
        char c10 = 0;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        List<T> listM79072h = this.f92651i.getLineData().m79072h();
        int i10 = 0;
        while (i10 < listM79072h.size()) {
            InterfaceC16737e interfaceC16737e = (InterfaceC16737e) listM79072h.get(i10);
            if (interfaceC16737e.isVisible() && interfaceC16737e.mo79113x0() && interfaceC16737e.mo79101v0() != 0) {
                this.f92652j.setColor(interfaceC16737e.mo79110k());
                C18451g transformer = this.f92651i.getTransformer(interfaceC16737e.mo79046H());
                this.f92630g.m87920a(this.f92651i, interfaceC16737e);
                float fMo79108d0 = interfaceC16737e.mo79108d0();
                float fMo79114z0 = interfaceC16737e.mo79114z0();
                boolean z10 = (!interfaceC16737e.mo79102D0() || fMo79114z0 >= fMo79108d0 || fMo79114z0 <= f10) ? c10 : 1;
                boolean z11 = (z10 == 0 || interfaceC16737e.mo79110k() != 1122867) ? c10 : 1;
                a aVar = null;
                if (this.f92660r.containsKey(interfaceC16737e)) {
                    bVar = this.f92660r.get(interfaceC16737e);
                } else {
                    b bVar2 = new b(this, aVar);
                    this.f92660r.put(interfaceC16737e, bVar2);
                    bVar = bVar2;
                }
                if (bVar.m87940c(interfaceC16737e)) {
                    bVar.m87938a(interfaceC16737e, z10, z11);
                }
                AbstractC18032c.a aVar2 = this.f92630g;
                int i11 = aVar2.f92633c;
                int i12 = aVar2.f92631a;
                int i13 = i11 + i12;
                while (i12 <= i13) {
                    ?? Mo79100s = interfaceC16737e.mo79100s(i12);
                    if (Mo79100s == 0) {
                        break;
                    }
                    this.f92661s[c10] = Mo79100s.getX();
                    this.f92661s[1] = Mo79100s.getY() * fM73709d;
                    transformer.m89510h(this.f92661s);
                    if (!this.f92689a.m89585z(this.f92661s[c10])) {
                        break;
                    }
                    if (this.f92689a.m89584y(this.f92661s[c10]) && this.f92689a.m89544C(this.f92661s[1]) && (bitmapM87939b = bVar.m87939b(i12)) != null) {
                        float[] fArr2 = this.f92661s;
                        canvas.drawBitmap(bitmapM87939b, fArr2[c10] - fMo79108d0, fArr2[1] - fMo79108d0, (Paint) null);
                    }
                    i12++;
                    c10 = 0;
                }
            }
            i10++;
            c10 = 0;
            f10 = LlmConfig.TEMPERATURE_MIN;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX INFO: renamed from: o */
    public void m87929o(InterfaceC16737e interfaceC16737e) {
        float fM73709d = this.f92635b.m73709d();
        C18451g transformer = this.f92651i.getTransformer(interfaceC16737e.mo79046H());
        this.f92630g.m87920a(this.f92651i, interfaceC16737e);
        float fMo79111o = interfaceC16737e.mo79111o();
        this.f92656n.reset();
        AbstractC18032c.a aVar = this.f92630g;
        if (aVar.f92633c >= 1) {
            int i10 = aVar.f92631a;
            Object objMo79100s = interfaceC16737e.mo79100s(Math.max(i10 - 1, 0));
            ?? Mo79100s = interfaceC16737e.mo79100s(Math.max(i10, 0));
            if (Mo79100s != 0) {
                this.f92656n.moveTo(Mo79100s.getX(), Mo79100s.getY() * fM73709d);
                int i11 = this.f92630g.f92631a + 1;
                int i12 = -1;
                ?? r10 = Mo79100s;
                ?? r11 = Mo79100s;
                ?? r12 = objMo79100s;
                while (true) {
                    AbstractC18032c.a aVar2 = this.f92630g;
                    ?? Mo79100s2 = r11;
                    if (i11 > aVar2.f92633c + aVar2.f92631a) {
                        break;
                    }
                    if (i12 != i11) {
                        Mo79100s2 = interfaceC16737e.mo79100s(i11);
                    }
                    int i13 = i11 + 1;
                    if (i13 < interfaceC16737e.mo79101v0()) {
                        i11 = i13;
                    }
                    ?? Mo79100s3 = interfaceC16737e.mo79100s(i11);
                    this.f92656n.cubicTo(r10.getX() + ((Mo79100s2.getX() - r12.getX()) * fMo79111o), (r10.getY() + ((Mo79100s2.getY() - r12.getY()) * fMo79111o)) * fM73709d, Mo79100s2.getX() - ((Mo79100s3.getX() - r10.getX()) * fMo79111o), (Mo79100s2.getY() - ((Mo79100s3.getY() - r10.getY()) * fMo79111o)) * fM73709d, Mo79100s2.getX(), Mo79100s2.getY() * fM73709d);
                    int i14 = i11;
                    i11 = i13;
                    i12 = i14;
                    r12 = r10;
                    r10 = Mo79100s2;
                    r11 = Mo79100s3;
                }
            } else {
                return;
            }
        }
        if (interfaceC16737e.mo79121e0()) {
            this.f92657o.reset();
            this.f92657o.addPath(this.f92656n);
            m87930p(this.f92654l, interfaceC16737e, this.f92657o, transformer, this.f92630g);
        }
        this.f92636c.setColor(interfaceC16737e.mo79048I());
        this.f92636c.setStyle(Paint.Style.STROKE);
        transformer.m89508f(this.f92656n);
        this.f92654l.drawPath(this.f92656n, this.f92636c);
        this.f92636c.setPathEffect(null);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX INFO: renamed from: p */
    public void m87930p(Canvas canvas, InterfaceC16737e interfaceC16737e, Path path, C18451g c18451g, AbstractC18032c.a aVar) {
        float fMo80380a = interfaceC16737e.mo79104S().mo80380a(interfaceC16737e, this.f92651i);
        path.lineTo(interfaceC16737e.mo79100s(aVar.f92631a + aVar.f92633c).getX(), fMo80380a);
        path.lineTo(interfaceC16737e.mo79100s(aVar.f92631a).getX(), fMo80380a);
        path.close();
        c18451g.m89508f(path);
        Drawable drawableMo79123p = interfaceC16737e.mo79123p();
        if (drawableMo79123p != null) {
            m87943m(canvas, path, drawableMo79123p);
        } else {
            m87942l(canvas, path, interfaceC16737e.mo79115M(), interfaceC16737e.mo79120c());
        }
    }

    /* JADX INFO: renamed from: q */
    public void m87931q(Canvas canvas, InterfaceC16737e interfaceC16737e) {
        if (interfaceC16737e.mo79101v0() < 1) {
            return;
        }
        this.f92636c.setStrokeWidth(interfaceC16737e.mo79122g());
        this.f92636c.setPathEffect(interfaceC16737e.mo79107a0());
        int i10 = a.f92662a[interfaceC16737e.getMode().ordinal()];
        if (i10 == 3) {
            m87929o(interfaceC16737e);
        } else if (i10 != 4) {
            m87933s(canvas, interfaceC16737e);
        } else {
            m87932r(interfaceC16737e);
        }
        this.f92636c.setPathEffect(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX INFO: renamed from: r */
    public void m87932r(InterfaceC16737e interfaceC16737e) {
        float fM73709d = this.f92635b.m73709d();
        C18451g transformer = this.f92651i.getTransformer(interfaceC16737e.mo79046H());
        this.f92630g.m87920a(this.f92651i, interfaceC16737e);
        this.f92656n.reset();
        AbstractC18032c.a aVar = this.f92630g;
        if (aVar.f92633c >= 1) {
            ?? Mo79100s = interfaceC16737e.mo79100s(aVar.f92631a);
            this.f92656n.moveTo(Mo79100s.getX(), Mo79100s.getY() * fM73709d);
            int i10 = this.f92630g.f92631a + 1;
            ?? r10 = Mo79100s;
            while (true) {
                AbstractC18032c.a aVar2 = this.f92630g;
                if (i10 > aVar2.f92633c + aVar2.f92631a) {
                    break;
                }
                ?? Mo79100s2 = interfaceC16737e.mo79100s(i10);
                float x10 = r10.getX() + ((Mo79100s2.getX() - r10.getX()) / 2.0f);
                this.f92656n.cubicTo(x10, r10.getY() * fM73709d, x10, Mo79100s2.getY() * fM73709d, Mo79100s2.getX(), Mo79100s2.getY() * fM73709d);
                i10++;
                r10 = Mo79100s2;
            }
        }
        if (interfaceC16737e.mo79121e0()) {
            this.f92657o.reset();
            this.f92657o.addPath(this.f92656n);
            m87930p(this.f92654l, interfaceC16737e, this.f92657o, transformer, this.f92630g);
        }
        this.f92636c.setColor(interfaceC16737e.mo79048I());
        this.f92636c.setStyle(Paint.Style.STROKE);
        transformer.m89508f(this.f92656n);
        this.f92654l.drawPath(this.f92656n, this.f92636c);
        this.f92636c.setPathEffect(null);
    }

    /* JADX WARN: Type inference failed for: r12v10, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r8v22, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX INFO: renamed from: s */
    public void m87933s(Canvas canvas, InterfaceC16737e interfaceC16737e) {
        int iMo79101v0 = interfaceC16737e.mo79101v0();
        boolean z10 = interfaceC16737e.getMode() == C15281i.a.STEPPED;
        int i10 = z10 ? 4 : 2;
        C18451g transformer = this.f92651i.getTransformer(interfaceC16737e.mo79046H());
        float fM73709d = this.f92635b.m73709d();
        this.f92636c.setStyle(Paint.Style.STROKE);
        Canvas canvas2 = interfaceC16737e.mo79109i() ? this.f92654l : canvas;
        this.f92630g.m87920a(this.f92651i, interfaceC16737e);
        if (interfaceC16737e.mo79121e0() && iMo79101v0 > 0) {
            m87934t(canvas, interfaceC16737e, transformer, this.f92630g);
        }
        int size = interfaceC16737e.mo79063y().size();
        float[] fArr = this.f92658p;
        if (size > 1) {
            int i11 = i10 * 2;
            if (fArr.length <= i11) {
                this.f92658p = new float[i10 * 4];
            }
            int i12 = this.f92630g.f92631a;
            while (true) {
                AbstractC18032c.a aVar = this.f92630g;
                if (i12 > aVar.f92633c + aVar.f92631a) {
                    break;
                }
                ?? Mo79100s = interfaceC16737e.mo79100s(i12);
                if (Mo79100s != 0) {
                    this.f92658p[0] = Mo79100s.getX();
                    this.f92658p[1] = Mo79100s.getY() * fM73709d;
                    if (i12 < this.f92630g.f92632b) {
                        ?? Mo79100s2 = interfaceC16737e.mo79100s(i12 + 1);
                        if (Mo79100s2 == 0) {
                            break;
                        }
                        float[] fArr2 = this.f92658p;
                        if (z10) {
                            fArr2[2] = Mo79100s2.getX();
                            float[] fArr3 = this.f92658p;
                            float f10 = fArr3[1];
                            fArr3[3] = f10;
                            fArr3[4] = fArr3[2];
                            fArr3[5] = f10;
                            fArr3[6] = Mo79100s2.getX();
                            this.f92658p[7] = Mo79100s2.getY() * fM73709d;
                        } else {
                            fArr2[2] = Mo79100s2.getX();
                            this.f92658p[3] = Mo79100s2.getY() * fM73709d;
                        }
                    } else {
                        float[] fArr4 = this.f92658p;
                        fArr4[2] = fArr4[0];
                        fArr4[3] = fArr4[1];
                    }
                    transformer.m89510h(this.f92658p);
                    if (!this.f92689a.m89585z(this.f92658p[0])) {
                        break;
                    }
                    if (this.f92689a.m89584y(this.f92658p[2]) && (this.f92689a.m89542A(this.f92658p[1]) || this.f92689a.m89583x(this.f92658p[3]))) {
                        this.f92636c.setColor(interfaceC16737e.mo79054g0(i12));
                        canvas2.drawLines(this.f92658p, 0, i11, this.f92636c);
                    }
                }
                i12++;
            }
        } else {
            int i13 = iMo79101v0 * i10;
            if (fArr.length < Math.max(i13, i10) * 2) {
                this.f92658p = new float[Math.max(i13, i10) * 4];
            }
            if (interfaceC16737e.mo79100s(this.f92630g.f92631a) != 0) {
                int i14 = this.f92630g.f92631a;
                int i15 = 0;
                while (true) {
                    AbstractC18032c.a aVar2 = this.f92630g;
                    if (i14 > aVar2.f92633c + aVar2.f92631a) {
                        break;
                    }
                    ?? Mo79100s3 = interfaceC16737e.mo79100s(i14 == 0 ? 0 : i14 - 1);
                    ?? Mo79100s4 = interfaceC16737e.mo79100s(i14);
                    if (Mo79100s3 != 0 && Mo79100s4 != 0) {
                        this.f92658p[i15] = Mo79100s3.getX();
                        int i16 = i15 + 2;
                        this.f92658p[i15 + 1] = Mo79100s3.getY() * fM73709d;
                        if (z10) {
                            this.f92658p[i16] = Mo79100s4.getX();
                            this.f92658p[i15 + 3] = Mo79100s3.getY() * fM73709d;
                            this.f92658p[i15 + 4] = Mo79100s4.getX();
                            i16 = i15 + 6;
                            this.f92658p[i15 + 5] = Mo79100s3.getY() * fM73709d;
                        }
                        this.f92658p[i16] = Mo79100s4.getX();
                        this.f92658p[i16 + 1] = Mo79100s4.getY() * fM73709d;
                        i15 = i16 + 2;
                    }
                    i14++;
                }
                if (i15 > 0) {
                    transformer.m89510h(this.f92658p);
                    int iMax = Math.max((this.f92630g.f92633c + 1) * i10, i10) * 2;
                    this.f92636c.setColor(interfaceC16737e.mo79048I());
                    canvas2.drawLines(this.f92658p, 0, iMax, this.f92636c);
                }
            }
        }
        this.f92636c.setPathEffect(null);
    }

    /* JADX INFO: renamed from: t */
    public void m87934t(Canvas canvas, InterfaceC16737e interfaceC16737e, C18451g c18451g, AbstractC18032c.a aVar) {
        int i10;
        int i11;
        Path path = this.f92659q;
        int i12 = aVar.f92631a;
        int i13 = aVar.f92633c + i12;
        int i14 = 0;
        do {
            i10 = (i14 * 128) + i12;
            i11 = i10 + 128;
            if (i11 > i13) {
                i11 = i13;
            }
            if (i10 <= i11) {
                m87936v(interfaceC16737e, i10, i11, path);
                c18451g.m89508f(path);
                Drawable drawableMo79123p = interfaceC16737e.mo79123p();
                if (drawableMo79123p != null) {
                    m87943m(canvas, path, drawableMo79123p);
                } else {
                    m87942l(canvas, path, interfaceC16737e.mo79115M(), interfaceC16737e.mo79120c());
                }
            }
            i14++;
        } while (i10 <= i11);
    }

    /* JADX INFO: renamed from: u */
    public void m87935u(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f92639f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f92639f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r3v2, types: [kb.e] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX INFO: renamed from: v */
    public final void m87936v(InterfaceC16737e interfaceC16737e, int i10, int i11, Path path) {
        float fMo80380a = interfaceC16737e.mo79104S().mo80380a(interfaceC16737e, this.f92651i);
        float fM73709d = this.f92635b.m73709d();
        boolean z10 = interfaceC16737e.getMode() == C15281i.a.STEPPED;
        path.reset();
        ?? Mo79100s = interfaceC16737e.mo79100s(i10);
        path.moveTo(Mo79100s.getX(), fMo80380a);
        path.lineTo(Mo79100s.getX(), Mo79100s.getY() * fM73709d);
        int i12 = i10 + 1;
        ?? r10 = 0;
        ?? r11 = Mo79100s;
        while (i12 <= i11) {
            ?? Mo79100s2 = interfaceC16737e.mo79100s(i12);
            if (z10) {
                path.lineTo(Mo79100s2.getX(), r11.getY() * fM73709d);
            }
            path.lineTo(Mo79100s2.getX(), Mo79100s2.getY() * fM73709d);
            i12++;
            r11 = Mo79100s2;
            r10 = Mo79100s2;
        }
        if (r10 != 0) {
            path.lineTo(r10.getX(), fMo80380a);
        }
        path.close();
    }

    /* JADX INFO: renamed from: w */
    public void m87937w() {
        Canvas canvas = this.f92654l;
        if (canvas != null) {
            canvas.setBitmap(null);
            this.f92654l = null;
        }
        WeakReference<Bitmap> weakReference = this.f92653k;
        if (weakReference != null) {
            Bitmap bitmap = weakReference.get();
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.f92653k.clear();
            this.f92653k = null;
        }
    }

    /* JADX INFO: renamed from: rb.g$b */
    public class b {

        /* JADX INFO: renamed from: a */
        public Path f92663a;

        /* JADX INFO: renamed from: b */
        public Bitmap[] f92664b;

        public b() {
            this.f92663a = new Path();
        }

        /* JADX INFO: renamed from: a */
        public void m87938a(InterfaceC16737e interfaceC16737e, boolean z10, boolean z11) {
            int iMo79103L = interfaceC16737e.mo79103L();
            float fMo79108d0 = interfaceC16737e.mo79108d0();
            float fMo79114z0 = interfaceC16737e.mo79114z0();
            for (int i10 = 0; i10 < iMo79103L; i10++) {
                int i11 = (int) (((double) fMo79108d0) * 2.1d);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i11, Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                this.f92664b[i10] = bitmapCreateBitmap;
                C18036g.this.f92636c.setColor(interfaceC16737e.mo79112u0(i10));
                if (z11) {
                    this.f92663a.reset();
                    this.f92663a.addCircle(fMo79108d0, fMo79108d0, fMo79108d0, Path.Direction.CW);
                    this.f92663a.addCircle(fMo79108d0, fMo79108d0, fMo79114z0, Path.Direction.CCW);
                    canvas.drawPath(this.f92663a, C18036g.this.f92636c);
                } else {
                    canvas.drawCircle(fMo79108d0, fMo79108d0, fMo79108d0, C18036g.this.f92636c);
                    if (z10) {
                        canvas.drawCircle(fMo79108d0, fMo79108d0, fMo79114z0, C18036g.this.f92652j);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public Bitmap m87939b(int i10) {
            Bitmap[] bitmapArr = this.f92664b;
            return bitmapArr[i10 % bitmapArr.length];
        }

        /* JADX INFO: renamed from: c */
        public boolean m87940c(InterfaceC16737e interfaceC16737e) {
            int iMo79103L = interfaceC16737e.mo79103L();
            Bitmap[] bitmapArr = this.f92664b;
            if (bitmapArr == null) {
                this.f92664b = new Bitmap[iMo79103L];
                return true;
            }
            if (bitmapArr.length == iMo79103L) {
                return false;
            }
            this.f92664b = new Bitmap[iMo79103L];
            return true;
        }

        public /* synthetic */ b(C18036g c18036g, a aVar) {
            this();
        }
    }
}
