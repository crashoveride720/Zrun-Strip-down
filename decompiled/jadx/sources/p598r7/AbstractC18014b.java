package p598r7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.airbnb.lottie.C2537e;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p408j7.C14778a;
import p432k7.InterfaceC15247c;
import p432k7.InterfaceC15249e;
import p447l1.C15614i;
import p453l7.AbstractC15637a;
import p453l7.C15640d;
import p453l7.C15644h;
import p453l7.C15652p;
import p509o7.C16697e;
import p509o7.InterfaceC16698f;
import p572q7.C17616a;
import p572q7.C17624i;
import p572q7.C17630o;
import p572q7.EnumC17623h;
import p636t7.C18717j;
import p676v7.C19217b;
import p676v7.C19220e;
import p676v7.C19239x;
import p697w7.C19679c;

/* JADX INFO: renamed from: r7.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18014b implements InterfaceC15249e, AbstractC15637a.b, InterfaceC16698f {

    /* JADX INFO: renamed from: A */
    public Paint f92445A;

    /* JADX INFO: renamed from: B */
    public float f92446B;

    /* JADX INFO: renamed from: C */
    public BlurMaskFilter f92447C;

    /* JADX INFO: renamed from: D */
    public C14778a f92448D;

    /* JADX INFO: renamed from: a */
    public final Path f92449a = new Path();

    /* JADX INFO: renamed from: b */
    public final Matrix f92450b = new Matrix();

    /* JADX INFO: renamed from: c */
    public final Matrix f92451c = new Matrix();

    /* JADX INFO: renamed from: d */
    public final Paint f92452d = new C14778a(1);

    /* JADX INFO: renamed from: e */
    public final Paint f92453e;

    /* JADX INFO: renamed from: f */
    public final Paint f92454f;

    /* JADX INFO: renamed from: g */
    public final Paint f92455g;

    /* JADX INFO: renamed from: h */
    public final Paint f92456h;

    /* JADX INFO: renamed from: i */
    public final RectF f92457i;

    /* JADX INFO: renamed from: j */
    public final RectF f92458j;

    /* JADX INFO: renamed from: k */
    public final RectF f92459k;

    /* JADX INFO: renamed from: l */
    public final RectF f92460l;

    /* JADX INFO: renamed from: m */
    public final RectF f92461m;

    /* JADX INFO: renamed from: n */
    public final String f92462n;

    /* JADX INFO: renamed from: o */
    public final Matrix f92463o;

    /* JADX INFO: renamed from: p */
    public final C2546i0 f92464p;

    /* JADX INFO: renamed from: q */
    public final C18017e f92465q;

    /* JADX INFO: renamed from: r */
    public C15644h f92466r;

    /* JADX INFO: renamed from: s */
    public C15640d f92467s;

    /* JADX INFO: renamed from: t */
    public AbstractC18014b f92468t;

    /* JADX INFO: renamed from: u */
    public AbstractC18014b f92469u;

    /* JADX INFO: renamed from: v */
    public List<AbstractC18014b> f92470v;

    /* JADX INFO: renamed from: w */
    public final List<AbstractC15637a<?, ?>> f92471w;

    /* JADX INFO: renamed from: x */
    public final C15652p f92472x;

    /* JADX INFO: renamed from: y */
    public boolean f92473y;

    /* JADX INFO: renamed from: z */
    public boolean f92474z;

    /* JADX INFO: renamed from: r7.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f92475a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f92476b;

        static {
            int[] iArr = new int[C17624i.a.values().length];
            f92476b = iArr;
            try {
                iArr[C17624i.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92476b[C17624i.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92476b[C17624i.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92476b[C17624i.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C18017e.a.values().length];
            f92475a = iArr2;
            try {
                iArr2[C18017e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f92475a[C18017e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f92475a[C18017e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f92475a[C18017e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f92475a[C18017e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f92475a[C18017e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f92475a[C18017e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public AbstractC18014b(C2546i0 c2546i0, C18017e c18017e) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f92453e = new C14778a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f92454f = new C14778a(1, mode2);
        C14778a c14778a = new C14778a(1);
        this.f92455g = c14778a;
        this.f92456h = new C14778a(PorterDuff.Mode.CLEAR);
        this.f92457i = new RectF();
        this.f92458j = new RectF();
        this.f92459k = new RectF();
        this.f92460l = new RectF();
        this.f92461m = new RectF();
        this.f92463o = new Matrix();
        this.f92471w = new ArrayList();
        this.f92473y = true;
        this.f92446B = LlmConfig.TEMPERATURE_MIN;
        this.f92464p = c2546i0;
        this.f92465q = c18017e;
        this.f92462n = c18017e.m87840j() + "#draw";
        if (c18017e.m87839i() == C18017e.b.INVERT) {
            c14778a.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c14778a.setXfermode(new PorterDuffXfermode(mode));
        }
        C15652p c15652pM85158b = c18017e.m87854x().m85158b();
        this.f92472x = c15652pM85158b;
        c15652pM85158b.m80308b(this);
        if (c18017e.m87838h() != null && !c18017e.m87838h().isEmpty()) {
            C15644h c15644h = new C15644h(c18017e.m87838h());
            this.f92466r = c15644h;
            Iterator<AbstractC15637a<C17630o, Path>> it = c15644h.m80289a().iterator();
            while (it.hasNext()) {
                it.next().m80250a(this);
            }
            for (AbstractC15637a<Integer, Integer> abstractC15637a : this.f92466r.m80291c()) {
                m87812j(abstractC15637a);
                abstractC15637a.m80250a(this);
            }
        }
        m87811O();
    }

    /* JADX INFO: renamed from: v */
    public static AbstractC18014b m87796v(C18015c c18015c, C18017e c18017e, C2546i0 c2546i0, C2547j c2547j) {
        switch (a.f92475a[c18017e.m87837g().ordinal()]) {
            case 1:
                return new C18019g(c2546i0, c18017e, c18015c, c2547j);
            case 2:
                return new C18015c(c2546i0, c18017e, c2547j.m10847o(c18017e.m87844n()), c2547j);
            case 3:
                return new C18020h(c2546i0, c18017e);
            case 4:
                return new C18016d(c2546i0, c18017e);
            case 5:
                return new C18018f(c2546i0, c18017e);
            case 6:
                return new C18021i(c2546i0, c18017e);
            default:
                C19220e.m92798c("Unknown layer type " + c18017e.m87837g());
                return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public C18017e m87797A() {
        return this.f92465q;
    }

    /* JADX INFO: renamed from: B */
    public boolean m87798B() {
        C15644h c15644h = this.f92466r;
        return (c15644h == null || c15644h.m80289a().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: C */
    public boolean m87799C() {
        return this.f92468t != null;
    }

    /* JADX INFO: renamed from: D */
    public final void m87800D(RectF rectF, Matrix matrix) {
        this.f92459k.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        if (m87798B()) {
            int size = this.f92466r.m80290b().size();
            for (int i10 = 0; i10 < size; i10++) {
                C17624i c17624i = this.f92466r.m80290b().get(i10);
                Path pathMo80257h = this.f92466r.m80289a().get(i10).mo80257h();
                if (pathMo80257h != null) {
                    this.f92449a.set(pathMo80257h);
                    this.f92449a.transform(matrix);
                    int i11 = a.f92476b[c17624i.m86063a().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && c17624i.m86066d()) {
                        return;
                    }
                    this.f92449a.computeBounds(this.f92461m, false);
                    RectF rectF2 = this.f92459k;
                    if (i10 == 0) {
                        rectF2.set(this.f92461m);
                    } else {
                        rectF2.set(Math.min(rectF2.left, this.f92461m.left), Math.min(this.f92459k.top, this.f92461m.top), Math.max(this.f92459k.right, this.f92461m.right), Math.max(this.f92459k.bottom, this.f92461m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f92459k)) {
                return;
            }
            rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m87801E(RectF rectF, Matrix matrix) {
        if (m87799C() && this.f92465q.m87839i() != C18017e.b.INVERT) {
            this.f92460l.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            this.f92468t.mo78897g(this.f92460l, matrix, true);
            if (rectF.intersect(this.f92460l)) {
                return;
            }
            rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m87802F() {
        this.f92464p.invalidateSelf();
    }

    /* JADX INFO: renamed from: G */
    public final void m87803G(float f10) {
        this.f92464p.m10765J().m10846n().m10923a(this.f92465q.m87840j(), f10);
    }

    /* JADX INFO: renamed from: H */
    public void m87804H(AbstractC15637a<?, ?> abstractC15637a) {
        this.f92471w.remove(abstractC15637a);
    }

    /* JADX INFO: renamed from: I */
    public void mo87805I(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
    }

    /* JADX INFO: renamed from: J */
    public void m87806J(AbstractC18014b abstractC18014b) {
        this.f92468t = abstractC18014b;
    }

    /* JADX INFO: renamed from: K */
    public void mo87807K(boolean z10) {
        if (z10 && this.f92445A == null) {
            this.f92445A = new C14778a();
        }
        this.f92474z = z10;
    }

    /* JADX INFO: renamed from: L */
    public void m87808L(AbstractC18014b abstractC18014b) {
        this.f92469u = abstractC18014b;
    }

    /* JADX INFO: renamed from: M */
    public void mo87809M(float f10) {
        if (C2537e.m10728h()) {
            C2537e.m10722b("BaseLayer#setProgress");
            C2537e.m10722b("BaseLayer#setProgress.transform");
        }
        this.f92472x.m80316j(f10);
        if (C2537e.m10728h()) {
            C2537e.m10723c("BaseLayer#setProgress.transform");
        }
        if (this.f92466r != null) {
            if (C2537e.m10728h()) {
                C2537e.m10722b("BaseLayer#setProgress.mask");
            }
            for (int i10 = 0; i10 < this.f92466r.m80289a().size(); i10++) {
                this.f92466r.m80289a().get(i10).mo80263n(f10);
            }
            if (C2537e.m10728h()) {
                C2537e.m10723c("BaseLayer#setProgress.mask");
            }
        }
        if (this.f92467s != null) {
            if (C2537e.m10728h()) {
                C2537e.m10722b("BaseLayer#setProgress.inout");
            }
            this.f92467s.mo80263n(f10);
            if (C2537e.m10728h()) {
                C2537e.m10723c("BaseLayer#setProgress.inout");
            }
        }
        if (this.f92468t != null) {
            if (C2537e.m10728h()) {
                C2537e.m10722b("BaseLayer#setProgress.matte");
            }
            this.f92468t.mo87809M(f10);
            if (C2537e.m10728h()) {
                C2537e.m10723c("BaseLayer#setProgress.matte");
            }
        }
        if (C2537e.m10728h()) {
            C2537e.m10722b("BaseLayer#setProgress.animations." + this.f92471w.size());
        }
        for (int i11 = 0; i11 < this.f92471w.size(); i11++) {
            this.f92471w.get(i11).mo80263n(f10);
        }
        if (C2537e.m10728h()) {
            C2537e.m10723c("BaseLayer#setProgress.animations." + this.f92471w.size());
            C2537e.m10723c("BaseLayer#setProgress");
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m87810N(boolean z10) {
        if (z10 != this.f92473y) {
            this.f92473y = z10;
            m87802F();
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m87811O() {
        if (this.f92465q.m87836f().isEmpty()) {
            m87810N(true);
            return;
        }
        C15640d c15640d = new C15640d(this.f92465q.m87836f());
        this.f92467s = c15640d;
        c15640d.m80262m();
        this.f92467s.m80250a(new AbstractC15637a.b() { // from class: r7.a
            @Override // p453l7.AbstractC15637a.b
            /* JADX INFO: renamed from: a */
            public final void mo78893a() {
                AbstractC18014b abstractC18014b = this.f92444a;
                abstractC18014b.m87810N(abstractC18014b.f92467s.m80283r() == 1.0f);
            }
        });
        m87810N(this.f92467s.mo80257h().floatValue() == 1.0f);
        m87812j(this.f92467s);
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        m87802F();
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: c */
    public void mo78895c(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
        AbstractC18014b abstractC18014b = this.f92468t;
        if (abstractC18014b != null) {
            C16697e c16697eM83560a = c16697e2.m83560a(abstractC18014b.getName());
            if (c16697e.m83562c(this.f92468t.getName(), i10)) {
                list.add(c16697eM83560a.m83568i(this.f92468t));
            }
            if (c16697e.m83566g(this.f92468t.getName(), i10) && c16697e.m83567h(getName(), i10)) {
                this.f92468t.mo87805I(c16697e, c16697e.m83564e(this.f92468t.getName(), i10) + i10, list, c16697eM83560a);
            }
        }
        if (c16697e.m83566g(getName(), i10)) {
            if (!"__container".equals(getName())) {
                c16697e2 = c16697e2.m83560a(getName());
                if (c16697e.m83562c(getName(), i10)) {
                    list.add(c16697e2.m83568i(this));
                }
            }
            if (c16697e.m83567h(getName(), i10)) {
                mo87805I(c16697e, i10 + c16697e.m83564e(getName(), i10), list, c16697e2);
            }
        }
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: d */
    public void mo78896d(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        Paint paint;
        Integer numMo80257h;
        C2537e.m10722b(this.f92462n);
        if (!this.f92473y || this.f92465q.m87855y()) {
            C2537e.m10723c(this.f92462n);
            return;
        }
        m87821s();
        if (C2537e.m10728h()) {
            C2537e.m10722b("Layer#parentMatrix");
        }
        this.f92450b.reset();
        this.f92450b.set(matrix);
        for (int size = this.f92470v.size() - 1; size >= 0; size--) {
            this.f92450b.preConcat(this.f92470v.get(size).f92472x.m80312f());
        }
        if (C2537e.m10728h()) {
            C2537e.m10723c("Layer#parentMatrix");
        }
        AbstractC15637a<?, Integer> abstractC15637aM80314h = this.f92472x.m80314h();
        int iIntValue = (int) ((((i10 / 255.0f) * ((abstractC15637aM80314h == null || (numMo80257h = abstractC15637aM80314h.mo80257h()) == null) ? 100 : numMo80257h.intValue())) / 100.0f) * 255.0f);
        if (!m87799C() && !m87798B() && m87824w() == EnumC17623h.NORMAL) {
            this.f92450b.preConcat(this.f92472x.m80312f());
            if (C2537e.m10728h()) {
                C2537e.m10722b("Layer#drawLayer");
            }
            mo87823u(canvas, this.f92450b, iIntValue, c19217b);
            if (C2537e.m10728h()) {
                C2537e.m10723c("Layer#drawLayer");
            }
            m87803G(C2537e.m10723c(this.f92462n));
            return;
        }
        if (C2537e.m10728h()) {
            C2537e.m10722b("Layer#computeBounds");
        }
        mo78897g(this.f92457i, this.f92450b, false);
        m87801E(this.f92457i, matrix);
        this.f92450b.preConcat(this.f92472x.m80312f());
        m87800D(this.f92457i, this.f92450b);
        this.f92458j.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f92451c);
        if (!this.f92451c.isIdentity()) {
            Matrix matrix2 = this.f92451c;
            matrix2.invert(matrix2);
            this.f92451c.mapRect(this.f92458j);
        }
        if (!this.f92457i.intersect(this.f92458j)) {
            this.f92457i.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
        if (C2537e.m10728h()) {
            C2537e.m10723c("Layer#computeBounds");
        }
        if (this.f92457i.width() >= 1.0f && this.f92457i.height() >= 1.0f) {
            if (C2537e.m10728h()) {
                C2537e.m10722b("Layer#saveLayer");
            }
            this.f92452d.setAlpha(255);
            C15614i.m80142b(this.f92452d, m87824w().m86062b());
            C19239x.m92880n(canvas, this.f92457i, this.f92452d);
            if (C2537e.m10728h()) {
                C2537e.m10723c("Layer#saveLayer");
            }
            if (m87824w() != EnumC17623h.MULTIPLY) {
                m87822t(canvas);
            } else {
                if (this.f92448D == null) {
                    C14778a c14778a = new C14778a();
                    this.f92448D = c14778a;
                    c14778a.setColor(-1);
                }
                RectF rectF = this.f92457i;
                canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f92448D);
            }
            if (C2537e.m10728h()) {
                C2537e.m10722b("Layer#drawLayer");
            }
            mo87823u(canvas, this.f92450b, iIntValue, c19217b);
            if (C2537e.m10728h()) {
                C2537e.m10723c("Layer#drawLayer");
            }
            if (m87798B()) {
                m87818p(canvas, this.f92450b);
            }
            if (m87799C()) {
                if (C2537e.m10728h()) {
                    C2537e.m10722b("Layer#drawMatte");
                    C2537e.m10722b("Layer#saveLayer");
                }
                C19239x.m92881o(canvas, this.f92457i, this.f92455g, 19);
                if (C2537e.m10728h()) {
                    C2537e.m10723c("Layer#saveLayer");
                }
                m87822t(canvas);
                this.f92468t.mo78896d(canvas, matrix, i10, null);
                if (C2537e.m10728h()) {
                    C2537e.m10722b("Layer#restoreLayer");
                }
                canvas.restore();
                if (C2537e.m10728h()) {
                    C2537e.m10723c("Layer#restoreLayer");
                    C2537e.m10723c("Layer#drawMatte");
                }
            }
            if (C2537e.m10728h()) {
                C2537e.m10722b("Layer#restoreLayer");
            }
            canvas.restore();
            if (C2537e.m10728h()) {
                C2537e.m10723c("Layer#restoreLayer");
            }
        }
        if (this.f92474z && (paint = this.f92445A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f92445A.setColor(-251901);
            this.f92445A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f92457i, this.f92445A);
            this.f92445A.setStyle(Paint.Style.FILL);
            this.f92445A.setColor(1357638635);
            canvas.drawRect(this.f92457i, this.f92445A);
        }
        m87803G(C2537e.m10723c(this.f92462n));
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        this.f92457i.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        m87821s();
        this.f92463o.set(matrix);
        if (z10) {
            List<AbstractC18014b> list = this.f92470v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f92463o.preConcat(this.f92470v.get(size).f92472x.m80312f());
                }
            } else {
                AbstractC18014b abstractC18014b = this.f92469u;
                if (abstractC18014b != null) {
                    this.f92463o.preConcat(abstractC18014b.f92472x.m80312f());
                }
            }
        }
        this.f92463o.preConcat(this.f92472x.m80312f());
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f92465q.m87840j();
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        this.f92472x.m80309c(t10, c19679c);
    }

    /* JADX INFO: renamed from: j */
    public void m87812j(AbstractC15637a<?, ?> abstractC15637a) {
        if (abstractC15637a == null) {
            return;
        }
        this.f92471w.add(abstractC15637a);
    }

    /* JADX INFO: renamed from: k */
    public final void m87813k(Canvas canvas, Matrix matrix, AbstractC15637a<C17630o, Path> abstractC15637a, AbstractC15637a<Integer, Integer> abstractC15637a2) {
        this.f92449a.set(abstractC15637a.mo80257h());
        this.f92449a.transform(matrix);
        this.f92452d.setAlpha((int) (abstractC15637a2.mo80257h().intValue() * 2.55f));
        canvas.drawPath(this.f92449a, this.f92452d);
    }

    /* JADX INFO: renamed from: l */
    public final void m87814l(Canvas canvas, Matrix matrix, AbstractC15637a<C17630o, Path> abstractC15637a, AbstractC15637a<Integer, Integer> abstractC15637a2) {
        C19239x.m92880n(canvas, this.f92457i, this.f92453e);
        this.f92449a.set(abstractC15637a.mo80257h());
        this.f92449a.transform(matrix);
        this.f92452d.setAlpha((int) (abstractC15637a2.mo80257h().intValue() * 2.55f));
        canvas.drawPath(this.f92449a, this.f92452d);
        canvas.restore();
    }

    /* JADX INFO: renamed from: m */
    public final void m87815m(Canvas canvas, Matrix matrix, AbstractC15637a<C17630o, Path> abstractC15637a, AbstractC15637a<Integer, Integer> abstractC15637a2) {
        C19239x.m92880n(canvas, this.f92457i, this.f92452d);
        canvas.drawRect(this.f92457i, this.f92452d);
        this.f92449a.set(abstractC15637a.mo80257h());
        this.f92449a.transform(matrix);
        this.f92452d.setAlpha((int) (abstractC15637a2.mo80257h().intValue() * 2.55f));
        canvas.drawPath(this.f92449a, this.f92454f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: n */
    public final void m87816n(Canvas canvas, Matrix matrix, AbstractC15637a<C17630o, Path> abstractC15637a, AbstractC15637a<Integer, Integer> abstractC15637a2) {
        C19239x.m92880n(canvas, this.f92457i, this.f92453e);
        canvas.drawRect(this.f92457i, this.f92452d);
        this.f92454f.setAlpha((int) (abstractC15637a2.mo80257h().intValue() * 2.55f));
        this.f92449a.set(abstractC15637a.mo80257h());
        this.f92449a.transform(matrix);
        canvas.drawPath(this.f92449a, this.f92454f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: o */
    public final void m87817o(Canvas canvas, Matrix matrix, AbstractC15637a<C17630o, Path> abstractC15637a, AbstractC15637a<Integer, Integer> abstractC15637a2) {
        C19239x.m92880n(canvas, this.f92457i, this.f92454f);
        canvas.drawRect(this.f92457i, this.f92452d);
        this.f92454f.setAlpha((int) (abstractC15637a2.mo80257h().intValue() * 2.55f));
        this.f92449a.set(abstractC15637a.mo80257h());
        this.f92449a.transform(matrix);
        canvas.drawPath(this.f92449a, this.f92454f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: p */
    public final void m87818p(Canvas canvas, Matrix matrix) {
        if (C2537e.m10728h()) {
            C2537e.m10722b("Layer#saveLayer");
        }
        C19239x.m92881o(canvas, this.f92457i, this.f92453e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            m87822t(canvas);
        }
        if (C2537e.m10728h()) {
            C2537e.m10723c("Layer#saveLayer");
        }
        for (int i10 = 0; i10 < this.f92466r.m80290b().size(); i10++) {
            C17624i c17624i = this.f92466r.m80290b().get(i10);
            AbstractC15637a<C17630o, Path> abstractC15637a = this.f92466r.m80289a().get(i10);
            AbstractC15637a<Integer, Integer> abstractC15637a2 = this.f92466r.m80291c().get(i10);
            int i11 = a.f92476b[c17624i.m86063a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f92452d.setColor(-16777216);
                        this.f92452d.setAlpha(255);
                        canvas.drawRect(this.f92457i, this.f92452d);
                    }
                    if (c17624i.m86066d()) {
                        m87817o(canvas, matrix, abstractC15637a, abstractC15637a2);
                    } else {
                        m87819q(canvas, matrix, abstractC15637a);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (c17624i.m86066d()) {
                            m87815m(canvas, matrix, abstractC15637a, abstractC15637a2);
                        } else {
                            m87813k(canvas, matrix, abstractC15637a, abstractC15637a2);
                        }
                    }
                } else if (c17624i.m86066d()) {
                    m87816n(canvas, matrix, abstractC15637a, abstractC15637a2);
                } else {
                    m87814l(canvas, matrix, abstractC15637a, abstractC15637a2);
                }
            } else if (m87820r()) {
                this.f92452d.setAlpha(255);
                canvas.drawRect(this.f92457i, this.f92452d);
            }
        }
        if (C2537e.m10728h()) {
            C2537e.m10722b("Layer#restoreLayer");
        }
        canvas.restore();
        if (C2537e.m10728h()) {
            C2537e.m10723c("Layer#restoreLayer");
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m87819q(Canvas canvas, Matrix matrix, AbstractC15637a<C17630o, Path> abstractC15637a) {
        this.f92449a.set(abstractC15637a.mo80257h());
        this.f92449a.transform(matrix);
        canvas.drawPath(this.f92449a, this.f92454f);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m87820r() {
        if (this.f92466r.m80289a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f92466r.m80290b().size(); i10++) {
            if (this.f92466r.m80290b().get(i10).m86063a() != C17624i.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final void m87821s() {
        if (this.f92470v != null) {
            return;
        }
        if (this.f92469u == null) {
            this.f92470v = Collections.EMPTY_LIST;
            return;
        }
        this.f92470v = new ArrayList();
        for (AbstractC18014b abstractC18014b = this.f92469u; abstractC18014b != null; abstractC18014b = abstractC18014b.f92469u) {
            this.f92470v.add(abstractC18014b);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m87822t(Canvas canvas) {
        if (C2537e.m10728h()) {
            C2537e.m10722b("Layer#clearLayer");
        }
        RectF rectF = this.f92457i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f92456h);
        if (C2537e.m10728h()) {
            C2537e.m10723c("Layer#clearLayer");
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo87823u(Canvas canvas, Matrix matrix, int i10, C19217b c19217b);

    /* JADX INFO: renamed from: w */
    public EnumC17623h m87824w() {
        return this.f92465q.m87831a();
    }

    /* JADX INFO: renamed from: x */
    public C17616a mo87825x() {
        return this.f92465q.m87832b();
    }

    /* JADX INFO: renamed from: y */
    public BlurMaskFilter m87826y(float f10) {
        if (this.f92446B == f10) {
            return this.f92447C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f92447C = blurMaskFilter;
        this.f92446B = f10;
        return blurMaskFilter;
    }

    /* JADX INFO: renamed from: z */
    public C18717j m87827z() {
        return this.f92465q.m87834d();
    }
}
