package wf;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C0637s;
import androidx.core.widget.C0866c;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10409t;
import eg.C13368a;
import p517of.C16836a;
import p731xf.C20156c;

/* JADX INFO: renamed from: wf.a */
/* JADX INFO: loaded from: classes4.dex */
public class C19713a extends C0637s {

    /* JADX INFO: renamed from: g */
    public static final int f98413g = R$style.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* JADX INFO: renamed from: h */
    public static final int[][] f98414h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e */
    public ColorStateList f98415e;

    /* JADX INFO: renamed from: f */
    public boolean f98416f;

    /* JADX WARN: Illegal instructions before constructor call */
    public C19713a(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f98413g;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayM60772i = C10409t.m60772i(context2, attributeSet, R$styleable.MaterialRadioButton, i10, i11, new int[0]);
        if (typedArrayM60772i.hasValue(R$styleable.MaterialRadioButton_buttonTint)) {
            C0866c.m4384d(this, C20156c.m95361a(context2, typedArrayM60772i, R$styleable.MaterialRadioButton_buttonTint));
        }
        this.f98416f = typedArrayM60772i.getBoolean(R$styleable.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayM60772i.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f98415e == null) {
            int iM84141d = C16836a.m84141d(this, R$attr.colorControlActivated);
            int iM84141d2 = C16836a.m84141d(this, R$attr.colorOnSurface);
            int iM84141d3 = C16836a.m84141d(this, R$attr.colorSurface);
            int[][] iArr = f98414h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C16836a.m84147j(iM84141d3, iM84141d, 1.0f);
            iArr2[1] = C16836a.m84147j(iM84141d3, iM84141d2, 0.54f);
            iArr2[2] = C16836a.m84147j(iM84141d3, iM84141d2, 0.38f);
            iArr2[3] = C16836a.m84147j(iM84141d3, iM84141d2, 0.38f);
            this.f98415e = new ColorStateList(iArr, iArr2);
        }
        return this.f98415e;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f98416f && C0866c.m4382b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f98416f = z10;
        if (z10) {
            C0866c.m4384d(this, getMaterialThemeColorsTintList());
        } else {
            C0866c.m4384d(this, null);
        }
    }

    public C19713a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.radioButtonStyle);
    }
}
