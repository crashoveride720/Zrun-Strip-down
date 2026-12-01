package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import p355h.C14083a;
import p426k1.C15182h;

/* JADX INFO: renamed from: androidx.appcompat.widget.w0 */
/* JADX INFO: loaded from: classes.dex */
public class C0646w0 {

    /* JADX INFO: renamed from: a */
    public final Context f2758a;

    /* JADX INFO: renamed from: b */
    public final TypedArray f2759b;

    /* JADX INFO: renamed from: c */
    public TypedValue f2760c;

    public C0646w0(Context context, TypedArray typedArray) {
        this.f2758a = context;
        this.f2759b = typedArray;
    }

    /* JADX INFO: renamed from: t */
    public static C0646w0 m2773t(Context context, int i10, int[] iArr) {
        return new C0646w0(context, context.obtainStyledAttributes(i10, iArr));
    }

    /* JADX INFO: renamed from: u */
    public static C0646w0 m2774u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C0646w0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* JADX INFO: renamed from: v */
    public static C0646w0 m2775v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new C0646w0(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    /* JADX INFO: renamed from: a */
    public boolean m2776a(int i10, boolean z10) {
        return this.f2759b.getBoolean(i10, z10);
    }

    /* JADX INFO: renamed from: b */
    public int m2777b(int i10, int i11) {
        return this.f2759b.getColor(i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public ColorStateList m2778c(int i10) {
        int resourceId;
        ColorStateList colorStateListM74068a;
        return (!this.f2759b.hasValue(i10) || (resourceId = this.f2759b.getResourceId(i10, 0)) == 0 || (colorStateListM74068a = C14083a.m74068a(this.f2758a, resourceId)) == null) ? this.f2759b.getColorStateList(i10) : colorStateListM74068a;
    }

    /* JADX INFO: renamed from: d */
    public float m2779d(int i10, float f10) {
        return this.f2759b.getDimension(i10, f10);
    }

    /* JADX INFO: renamed from: e */
    public int m2780e(int i10, int i11) {
        return this.f2759b.getDimensionPixelOffset(i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public int m2781f(int i10, int i11) {
        return this.f2759b.getDimensionPixelSize(i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public Drawable m2782g(int i10) {
        int resourceId;
        return (!this.f2759b.hasValue(i10) || (resourceId = this.f2759b.getResourceId(i10, 0)) == 0) ? this.f2759b.getDrawable(i10) : C14083a.m74069b(this.f2758a, resourceId);
    }

    /* JADX INFO: renamed from: h */
    public Drawable m2783h(int i10) {
        int resourceId;
        if (!this.f2759b.hasValue(i10) || (resourceId = this.f2759b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return C0617i.m2578b().m2583d(this.f2758a, resourceId, true);
    }

    /* JADX INFO: renamed from: i */
    public float m2784i(int i10, float f10) {
        return this.f2759b.getFloat(i10, f10);
    }

    /* JADX INFO: renamed from: j */
    public Typeface m2785j(int i10, int i11, C15182h.e eVar) {
        int resourceId = this.f2759b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f2760c == null) {
            this.f2760c = new TypedValue();
        }
        return C15182h.m78404i(this.f2758a, resourceId, this.f2760c, i11, eVar);
    }

    /* JADX INFO: renamed from: k */
    public int m2786k(int i10, int i11) {
        return this.f2759b.getInt(i10, i11);
    }

    /* JADX INFO: renamed from: l */
    public int m2787l(int i10, int i11) {
        return this.f2759b.getInteger(i10, i11);
    }

    /* JADX INFO: renamed from: m */
    public int m2788m(int i10, int i11) {
        return this.f2759b.getLayoutDimension(i10, i11);
    }

    /* JADX INFO: renamed from: n */
    public int m2789n(int i10, int i11) {
        return this.f2759b.getResourceId(i10, i11);
    }

    /* JADX INFO: renamed from: o */
    public String m2790o(int i10) {
        return this.f2759b.getString(i10);
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m2791p(int i10) {
        return this.f2759b.getText(i10);
    }

    /* JADX INFO: renamed from: q */
    public CharSequence[] m2792q(int i10) {
        return this.f2759b.getTextArray(i10);
    }

    /* JADX INFO: renamed from: r */
    public TypedArray m2793r() {
        return this.f2759b;
    }

    /* JADX INFO: renamed from: s */
    public boolean m2794s(int i10) {
        return this.f2759b.hasValue(i10);
    }

    /* JADX INFO: renamed from: w */
    public TypedValue m2795w(int i10) {
        return this.f2759b.peekValue(i10);
    }

    /* JADX INFO: renamed from: x */
    public void m2796x() {
        this.f2759b.recycle();
    }
}
