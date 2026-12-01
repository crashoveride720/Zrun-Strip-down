package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.HashMap;
import p294e1.C13245e;
import p294e1.C13246f;
import p294e1.C13250j;
import p294e1.InterfaceC13249i;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0722b extends View {

    /* JADX INFO: renamed from: a */
    public int[] f3429a;

    /* JADX INFO: renamed from: b */
    public int f3430b;

    /* JADX INFO: renamed from: c */
    public Context f3431c;

    /* JADX INFO: renamed from: d */
    public InterfaceC13249i f3432d;

    /* JADX INFO: renamed from: e */
    public boolean f3433e;

    /* JADX INFO: renamed from: f */
    public String f3434f;

    /* JADX INFO: renamed from: g */
    public String f3435g;

    /* JADX INFO: renamed from: h */
    public View[] f3436h;

    /* JADX INFO: renamed from: i */
    public HashMap<Integer, String> f3437i;

    public AbstractC0722b(Context context) {
        super(context);
        this.f3429a = new int[32];
        this.f3433e = false;
        this.f3436h = null;
        this.f3437i = new HashMap<>();
        this.f3431c = context;
        mo3267o(null);
    }

    /* JADX INFO: renamed from: e */
    public final void m3549e(String str) {
        if (str == null || str.length() == 0 || this.f3431c == null) {
            return;
        }
        String strTrim = str.trim();
        int iM3556m = m3556m(strTrim);
        if (iM3556m != 0) {
            this.f3437i.put(Integer.valueOf(iM3556m), strTrim);
            m3550f(iM3556m);
        } else {
            Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3550f(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f3430b + 1;
        int[] iArr = this.f3429a;
        if (i11 > iArr.length) {
            this.f3429a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f3429a;
        int i12 = this.f3430b;
        iArr2[i12] = i10;
        this.f3430b = i12 + 1;
    }

    /* JADX INFO: renamed from: g */
    public final void m3551g(String str) {
        if (str == null || str.length() == 0 || this.f3431c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.C0718b) && strTrim.equals(((ConstraintLayout.C0718b) layoutParams).f3356c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m3550f(childAt.getId());
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f3429a, this.f3430b);
    }

    /* JADX INFO: renamed from: h */
    public void m3552h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m3553i((ConstraintLayout) parent);
    }

    /* JADX INFO: renamed from: i */
    public void m3553i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f3430b; i10++) {
            View viewById = constraintLayout.getViewById(this.f3429a[i10]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > LlmConfig.TEMPERATURE_MIN) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo3535j(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: k */
    public final int[] m3554k(String str) {
        String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        for (String str2 : strArrSplit) {
            int iM3556m = m3556m(str2.trim());
            if (iM3556m != 0) {
                iArr[i10] = iM3556m;
                i10++;
            }
        }
        return i10 != strArrSplit.length ? Arrays.copyOf(iArr, i10) : iArr;
    }

    /* JADX INFO: renamed from: l */
    public final int m3555l(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f3431c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public final int m3556m(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM3555l = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iM3555l = ((Integer) designInformation).intValue();
            }
        }
        if (iM3555l == 0 && constraintLayout != null) {
            iM3555l = m3555l(constraintLayout, str);
        }
        if (iM3555l == 0) {
            try {
                iM3555l = R$id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM3555l == 0 ? this.f3431c.getResources().getIdentifier(str, "id", this.f3431c.getPackageName()) : iM3555l;
    }

    /* JADX INFO: renamed from: n */
    public View[] m3557n(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f3436h;
        if (viewArr == null || viewArr.length != this.f3430b) {
            this.f3436h = new View[this.f3430b];
        }
        for (int i10 = 0; i10 < this.f3430b; i10++) {
            this.f3436h[i10] = constraintLayout.getViewById(this.f3429a[i10]);
        }
        return this.f3436h;
    }

    /* JADX INFO: renamed from: o */
    public void mo3267o(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f3434f = string;
                    setIds(string);
                } else if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f3435g = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f3434f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f3435g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f3433e) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo3268p(C0724d.a aVar, C13250j c13250j, ConstraintLayout.C0718b c0718b, SparseArray<C13245e> sparseArray) {
        C0724d.b bVar = aVar.f3469e;
        int[] iArr = bVar.f3533k0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.f3535l0;
            if (str != null) {
                int length = str.length();
                C0724d.b bVar2 = aVar.f3469e;
                if (length > 0) {
                    bVar2.f3533k0 = m3554k(bVar2.f3535l0);
                } else {
                    bVar2.f3533k0 = null;
                }
            }
        }
        if (c13250j == null) {
            return;
        }
        c13250j.mo71289b();
        if (aVar.f3469e.f3533k0 == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            int[] iArr2 = aVar.f3469e.f3533k0;
            if (i10 >= iArr2.length) {
                return;
            }
            C13245e c13245e = sparseArray.get(iArr2[i10]);
            if (c13245e != null) {
                c13250j.mo71288a(c13245e);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo3269q(C13245e c13245e, boolean z10) {
    }

    /* JADX INFO: renamed from: r */
    public void mo3536r(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: s */
    public void m3558s(ConstraintLayout constraintLayout) {
    }

    public void setIds(String str) {
        this.f3434f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f3430b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                m3549e(str.substring(i10));
                return;
            } else {
                m3549e(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f3435g = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f3430b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                m3551g(str.substring(i10));
                return;
            } else {
                m3551g(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f3434f = null;
        this.f3430b = 0;
        for (int i10 : iArr) {
            m3550f(i10);
        }
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f3434f == null) {
            m3550f(i10);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m3559t(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: u */
    public void m3560u(ConstraintLayout constraintLayout) {
        String str;
        int iM3555l;
        if (isInEditMode()) {
            setIds(this.f3434f);
        }
        InterfaceC13249i interfaceC13249i = this.f3432d;
        if (interfaceC13249i == null) {
            return;
        }
        interfaceC13249i.mo71289b();
        for (int i10 = 0; i10 < this.f3430b; i10++) {
            int i11 = this.f3429a[i10];
            View viewById = constraintLayout.getViewById(i11);
            if (viewById == null && (iM3555l = m3555l(constraintLayout, (str = this.f3437i.get(Integer.valueOf(i11))))) != 0) {
                this.f3429a[i10] = iM3555l;
                this.f3437i.put(Integer.valueOf(iM3555l), str);
                viewById = constraintLayout.getViewById(iM3555l);
            }
            if (viewById != null) {
                this.f3432d.mo71288a(constraintLayout.getViewWidget(viewById));
            }
        }
        this.f3432d.mo71290c(constraintLayout.mLayoutWidget);
    }

    /* JADX INFO: renamed from: v */
    public void m3561v(C13246f c13246f, InterfaceC13249i interfaceC13249i, SparseArray<C13245e> sparseArray) {
        interfaceC13249i.mo71289b();
        for (int i10 = 0; i10 < this.f3430b; i10++) {
            interfaceC13249i.mo71288a(sparseArray.get(this.f3429a[i10]));
        }
    }

    /* JADX INFO: renamed from: w */
    public void m3562w() {
        if (this.f3432d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C0718b) {
            ((ConstraintLayout.C0718b) layoutParams).f3394v0 = (C13245e) this.f3432d;
        }
    }

    public AbstractC0722b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3429a = new int[32];
        this.f3433e = false;
        this.f3436h = null;
        this.f3437i = new HashMap<>();
        this.f3431c = context;
        mo3267o(attributeSet);
    }
}
