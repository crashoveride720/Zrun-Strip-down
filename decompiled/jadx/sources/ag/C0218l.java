package ag;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.material.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: ag.l */
/* JADX INFO: loaded from: classes4.dex */
public class C0218l {

    /* JADX INFO: renamed from: m */
    public static final InterfaceC0210d f858m = new C0216j(0.5f);

    /* JADX INFO: renamed from: a */
    public C0211e f859a;

    /* JADX INFO: renamed from: b */
    public C0211e f860b;

    /* JADX INFO: renamed from: c */
    public C0211e f861c;

    /* JADX INFO: renamed from: d */
    public C0211e f862d;

    /* JADX INFO: renamed from: e */
    public InterfaceC0210d f863e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0210d f864f;

    /* JADX INFO: renamed from: g */
    public InterfaceC0210d f865g;

    /* JADX INFO: renamed from: h */
    public InterfaceC0210d f866h;

    /* JADX INFO: renamed from: i */
    public C0213g f867i;

    /* JADX INFO: renamed from: j */
    public C0213g f868j;

    /* JADX INFO: renamed from: k */
    public C0213g f869k;

    /* JADX INFO: renamed from: l */
    public C0213g f870l;

    /* JADX INFO: renamed from: ag.l$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC0210d mo1001a(InterfaceC0210d interfaceC0210d);
    }

    public C0218l() {
        this.f859a = C0215i.m1003b();
        this.f860b = C0215i.m1003b();
        this.f861c = C0215i.m1003b();
        this.f862d = C0215i.m1003b();
        this.f863e = new C0207a(LlmConfig.TEMPERATURE_MIN);
        this.f864f = new C0207a(LlmConfig.TEMPERATURE_MIN);
        this.f865g = new C0207a(LlmConfig.TEMPERATURE_MIN);
        this.f866h = new C0207a(LlmConfig.TEMPERATURE_MIN);
        this.f867i = C0215i.m1004c();
        this.f868j = C0215i.m1004c();
        this.f869k = C0215i.m1004c();
        this.f870l = C0215i.m1004c();
    }

    /* JADX INFO: renamed from: a */
    public static b m1009a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public static b m1010b(Context context, int i10, int i11) {
        return m1011c(context, i10, i11, 0);
    }

    /* JADX INFO: renamed from: c */
    public static b m1011c(Context context, int i10, int i11, int i12) {
        return m1012d(context, i10, i11, new C0207a(i12));
    }

    /* JADX INFO: renamed from: d */
    public static b m1012d(Context context, int i10, int i11, InterfaceC0210d interfaceC0210d) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(R$styleable.ShapeAppearance);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamily, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopLeft, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopRight, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomRight, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomLeft, i12);
            InterfaceC0210d interfaceC0210dM1016m = m1016m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSize, interfaceC0210d);
            InterfaceC0210d interfaceC0210dM1016m2 = m1016m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopLeft, interfaceC0210dM1016m);
            InterfaceC0210d interfaceC0210dM1016m3 = m1016m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopRight, interfaceC0210dM1016m);
            InterfaceC0210d interfaceC0210dM1016m4 = m1016m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomRight, interfaceC0210dM1016m);
            return new b().m1064y(i13, interfaceC0210dM1016m2).m1049C(i14, interfaceC0210dM1016m3).m1060u(i15, interfaceC0210dM1016m4).m1056q(i16, m1016m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomLeft, interfaceC0210dM1016m));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: e */
    public static b m1013e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return m1014f(context, attributeSet, i10, i11, 0);
    }

    /* JADX INFO: renamed from: f */
    public static b m1014f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return m1015g(context, attributeSet, i10, i11, new C0207a(i12));
    }

    /* JADX INFO: renamed from: g */
    public static b m1015g(Context context, AttributeSet attributeSet, int i10, int i11, InterfaceC0210d interfaceC0210d) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m1012d(context, resourceId, resourceId2, interfaceC0210d);
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC0210d m1016m(TypedArray typedArray, int i10, InterfaceC0210d interfaceC0210d) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new C0207a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new C0216j(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC0210d;
    }

    /* JADX INFO: renamed from: h */
    public C0213g m1017h() {
        return this.f869k;
    }

    /* JADX INFO: renamed from: i */
    public C0211e m1018i() {
        return this.f862d;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC0210d m1019j() {
        return this.f866h;
    }

    /* JADX INFO: renamed from: k */
    public C0211e m1020k() {
        return this.f861c;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC0210d m1021l() {
        return this.f865g;
    }

    /* JADX INFO: renamed from: n */
    public C0213g m1022n() {
        return this.f870l;
    }

    /* JADX INFO: renamed from: o */
    public C0213g m1023o() {
        return this.f868j;
    }

    /* JADX INFO: renamed from: p */
    public C0213g m1024p() {
        return this.f867i;
    }

    /* JADX INFO: renamed from: q */
    public C0211e m1025q() {
        return this.f859a;
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC0210d m1026r() {
        return this.f863e;
    }

    /* JADX INFO: renamed from: s */
    public C0211e m1027s() {
        return this.f860b;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC0210d m1028t() {
        return this.f864f;
    }

    /* JADX INFO: renamed from: u */
    public boolean m1029u(RectF rectF) {
        boolean z10 = this.f870l.getClass().equals(C0213g.class) && this.f868j.getClass().equals(C0213g.class) && this.f867i.getClass().equals(C0213g.class) && this.f869k.getClass().equals(C0213g.class);
        float fMo926a = this.f863e.mo926a(rectF);
        return z10 && ((this.f864f.mo926a(rectF) > fMo926a ? 1 : (this.f864f.mo926a(rectF) == fMo926a ? 0 : -1)) == 0 && (this.f866h.mo926a(rectF) > fMo926a ? 1 : (this.f866h.mo926a(rectF) == fMo926a ? 0 : -1)) == 0 && (this.f865g.mo926a(rectF) > fMo926a ? 1 : (this.f865g.mo926a(rectF) == fMo926a ? 0 : -1)) == 0) && ((this.f860b instanceof C0217k) && (this.f859a instanceof C0217k) && (this.f861c instanceof C0217k) && (this.f862d instanceof C0217k));
    }

    /* JADX INFO: renamed from: v */
    public b m1030v() {
        return new b(this);
    }

    /* JADX INFO: renamed from: w */
    public C0218l m1031w(float f10) {
        return m1030v().m1054o(f10).m1053m();
    }

    /* JADX INFO: renamed from: x */
    public C0218l m1032x(InterfaceC0210d interfaceC0210d) {
        return m1030v().m1055p(interfaceC0210d).m1053m();
    }

    /* JADX INFO: renamed from: y */
    public C0218l m1033y(c cVar) {
        return m1030v().m1048B(cVar.mo1001a(m1026r())).m1052F(cVar.mo1001a(m1028t())).m1059t(cVar.mo1001a(m1019j())).m1063x(cVar.mo1001a(m1021l())).m1053m();
    }

    public C0218l(b bVar) {
        this.f859a = bVar.f871a;
        this.f860b = bVar.f872b;
        this.f861c = bVar.f873c;
        this.f862d = bVar.f874d;
        this.f863e = bVar.f875e;
        this.f864f = bVar.f876f;
        this.f865g = bVar.f877g;
        this.f866h = bVar.f878h;
        this.f867i = bVar.f879i;
        this.f868j = bVar.f880j;
        this.f869k = bVar.f881k;
        this.f870l = bVar.f882l;
    }

    /* JADX INFO: renamed from: ag.l$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public C0211e f871a;

        /* JADX INFO: renamed from: b */
        public C0211e f872b;

        /* JADX INFO: renamed from: c */
        public C0211e f873c;

        /* JADX INFO: renamed from: d */
        public C0211e f874d;

        /* JADX INFO: renamed from: e */
        public InterfaceC0210d f875e;

        /* JADX INFO: renamed from: f */
        public InterfaceC0210d f876f;

        /* JADX INFO: renamed from: g */
        public InterfaceC0210d f877g;

        /* JADX INFO: renamed from: h */
        public InterfaceC0210d f878h;

        /* JADX INFO: renamed from: i */
        public C0213g f879i;

        /* JADX INFO: renamed from: j */
        public C0213g f880j;

        /* JADX INFO: renamed from: k */
        public C0213g f881k;

        /* JADX INFO: renamed from: l */
        public C0213g f882l;

        public b(C0218l c0218l) {
            this.f871a = C0215i.m1003b();
            this.f872b = C0215i.m1003b();
            this.f873c = C0215i.m1003b();
            this.f874d = C0215i.m1003b();
            this.f875e = new C0207a(LlmConfig.TEMPERATURE_MIN);
            this.f876f = new C0207a(LlmConfig.TEMPERATURE_MIN);
            this.f877g = new C0207a(LlmConfig.TEMPERATURE_MIN);
            this.f878h = new C0207a(LlmConfig.TEMPERATURE_MIN);
            this.f879i = C0215i.m1004c();
            this.f880j = C0215i.m1004c();
            this.f881k = C0215i.m1004c();
            this.f882l = C0215i.m1004c();
            this.f871a = c0218l.f859a;
            this.f872b = c0218l.f860b;
            this.f873c = c0218l.f861c;
            this.f874d = c0218l.f862d;
            this.f875e = c0218l.f863e;
            this.f876f = c0218l.f864f;
            this.f877g = c0218l.f865g;
            this.f878h = c0218l.f866h;
            this.f879i = c0218l.f867i;
            this.f880j = c0218l.f868j;
            this.f881k = c0218l.f869k;
            this.f882l = c0218l.f870l;
        }

        /* JADX INFO: renamed from: n */
        public static float m1046n(C0211e c0211e) {
            if (c0211e instanceof C0217k) {
                return ((C0217k) c0211e).f857a;
            }
            if (c0211e instanceof C0212f) {
                return ((C0212f) c0211e).f805a;
            }
            return -1.0f;
        }

        /* JADX INFO: renamed from: A */
        public b m1047A(float f10) {
            this.f875e = new C0207a(f10);
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m1048B(InterfaceC0210d interfaceC0210d) {
            this.f875e = interfaceC0210d;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m1049C(int i10, InterfaceC0210d interfaceC0210d) {
            return m1050D(C0215i.m1002a(i10)).m1052F(interfaceC0210d);
        }

        /* JADX INFO: renamed from: D */
        public b m1050D(C0211e c0211e) {
            this.f872b = c0211e;
            float fM1046n = m1046n(c0211e);
            if (fM1046n != -1.0f) {
                m1051E(fM1046n);
            }
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m1051E(float f10) {
            this.f876f = new C0207a(f10);
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m1052F(InterfaceC0210d interfaceC0210d) {
            this.f876f = interfaceC0210d;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public C0218l m1053m() {
            return new C0218l(this);
        }

        /* JADX INFO: renamed from: o */
        public b m1054o(float f10) {
            return m1047A(f10).m1051E(f10).m1062w(f10).m1058s(f10);
        }

        /* JADX INFO: renamed from: p */
        public b m1055p(InterfaceC0210d interfaceC0210d) {
            return m1048B(interfaceC0210d).m1052F(interfaceC0210d).m1063x(interfaceC0210d).m1059t(interfaceC0210d);
        }

        /* JADX INFO: renamed from: q */
        public b m1056q(int i10, InterfaceC0210d interfaceC0210d) {
            return m1057r(C0215i.m1002a(i10)).m1059t(interfaceC0210d);
        }

        /* JADX INFO: renamed from: r */
        public b m1057r(C0211e c0211e) {
            this.f874d = c0211e;
            float fM1046n = m1046n(c0211e);
            if (fM1046n != -1.0f) {
                m1058s(fM1046n);
            }
            return this;
        }

        /* JADX INFO: renamed from: s */
        public b m1058s(float f10) {
            this.f878h = new C0207a(f10);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public b m1059t(InterfaceC0210d interfaceC0210d) {
            this.f878h = interfaceC0210d;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public b m1060u(int i10, InterfaceC0210d interfaceC0210d) {
            return m1061v(C0215i.m1002a(i10)).m1063x(interfaceC0210d);
        }

        /* JADX INFO: renamed from: v */
        public b m1061v(C0211e c0211e) {
            this.f873c = c0211e;
            float fM1046n = m1046n(c0211e);
            if (fM1046n != -1.0f) {
                m1062w(fM1046n);
            }
            return this;
        }

        /* JADX INFO: renamed from: w */
        public b m1062w(float f10) {
            this.f877g = new C0207a(f10);
            return this;
        }

        /* JADX INFO: renamed from: x */
        public b m1063x(InterfaceC0210d interfaceC0210d) {
            this.f877g = interfaceC0210d;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m1064y(int i10, InterfaceC0210d interfaceC0210d) {
            return m1065z(C0215i.m1002a(i10)).m1048B(interfaceC0210d);
        }

        /* JADX INFO: renamed from: z */
        public b m1065z(C0211e c0211e) {
            this.f871a = c0211e;
            float fM1046n = m1046n(c0211e);
            if (fM1046n != -1.0f) {
                m1047A(fM1046n);
            }
            return this;
        }

        public b() {
            this.f871a = C0215i.m1003b();
            this.f872b = C0215i.m1003b();
            this.f873c = C0215i.m1003b();
            this.f874d = C0215i.m1003b();
            this.f875e = new C0207a(LlmConfig.TEMPERATURE_MIN);
            this.f876f = new C0207a(LlmConfig.TEMPERATURE_MIN);
            this.f877g = new C0207a(LlmConfig.TEMPERATURE_MIN);
            this.f878h = new C0207a(LlmConfig.TEMPERATURE_MIN);
            this.f879i = C0215i.m1004c();
            this.f880j = C0215i.m1004c();
            this.f881k = C0215i.m1004c();
            this.f882l = C0215i.m1004c();
        }
    }
}
