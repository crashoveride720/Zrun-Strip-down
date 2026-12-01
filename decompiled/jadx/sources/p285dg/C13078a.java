package p285dg;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import eg.C13368a;
import p731xf.C20155b;
import p731xf.C20156c;

/* JADX INFO: renamed from: dg.a */
/* JADX INFO: loaded from: classes4.dex */
public class C13078a extends AppCompatTextView {
    public C13078a(Context context, AttributeSet attributeSet, int i10) {
        super(C13368a.m71801c(context, attributeSet, i10, 0), attributeSet, i10);
        m70359h(attributeSet, i10, 0);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m70354f(Context context) {
        return C20155b.m95356b(context, R$attr.textAppearanceLineHeightEnabled, true);
    }

    /* JADX INFO: renamed from: g */
    public static int m70355g(Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, R$styleable.MaterialTextView, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialTextView_android_textAppearance, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: i */
    public static int m70356i(Context context, TypedArray typedArray, int... iArr) {
        int iM95364d = -1;
        for (int i10 = 0; i10 < iArr.length && iM95364d < 0; i10++) {
            iM95364d = C20156c.m95364d(context, typedArray, iArr[i10], -1);
        }
        return iM95364d;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m70357j(Context context, Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, R$styleable.MaterialTextView, i10, i11);
        int iM70356i = m70356i(context, typedArrayObtainStyledAttributes, R$styleable.MaterialTextView_android_lineHeight, R$styleable.MaterialTextView_lineHeight);
        typedArrayObtainStyledAttributes.recycle();
        return iM70356i != -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m70358a(Resources.Theme theme, int i10) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i10, R$styleable.MaterialTextAppearance);
        int iM70356i = m70356i(getContext(), typedArrayObtainStyledAttributes, R$styleable.MaterialTextAppearance_android_lineHeight, R$styleable.MaterialTextAppearance_lineHeight);
        typedArrayObtainStyledAttributes.recycle();
        if (iM70356i >= 0) {
            setLineHeight(iM70356i);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m70359h(AttributeSet attributeSet, int i10, int i11) {
        int iM70355g;
        Context context = getContext();
        if (m70354f(context)) {
            Resources.Theme theme = context.getTheme();
            if (m70357j(context, theme, attributeSet, i10, i11) || (iM70355g = m70355g(theme, attributeSet, i10, i11)) == -1) {
                return;
            }
            m70358a(theme, iM70355g);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        if (m70354f(context)) {
            m70358a(context.getTheme(), i10);
        }
    }

    public C13078a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
