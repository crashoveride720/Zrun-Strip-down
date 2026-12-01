package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.AbstractC0730j;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import p294e1.C13245e;
import p294e1.C13247g;
import p294e1.C13250j;
import p294e1.C13253m;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends AbstractC0730j {

    /* JADX INFO: renamed from: l */
    public C13247g f3034l;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.AbstractC0730j, androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: o */
    public void mo3267o(AttributeSet attributeSet) {
        super.mo3267o(attributeSet);
        this.f3034l = new C13247g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_android_orientation) {
                    this.f3034l.m71250I2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_padding) {
                    this.f3034l.m71307N1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingStart) {
                    this.f3034l.m71312S1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f3034l.m71309P1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f3034l.m71310Q1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.f3034l.m71313T1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.f3034l.m71311R1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f3034l.m71308O1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f3034l.m71255N2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f3034l.m71243C2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f3034l.m71254M2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f3034l.m71264w2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f3034l.m71245E2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f3034l.m71266y2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f3034l.m71247G2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f3034l.m71241A2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f3034l.m71263v2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f3034l.m71244D2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f3034l.m71265x2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f3034l.m71246F2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f3034l.m71252K2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f3034l.m71267z2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f3034l.m71251J2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f3034l.m71242B2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f3034l.m71253L2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f3034l.m71249H2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f3432d = this.f3034l;
        m3562w();
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b, android.view.View
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i10, int i11) {
        mo3270x(this.f3034l, i10, i11);
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: p */
    public void mo3268p(C0724d.a aVar, C13250j c13250j, ConstraintLayout.C0718b c0718b, SparseArray<C13245e> sparseArray) {
        super.mo3268p(aVar, c13250j, c0718b, sparseArray);
        if (c13250j instanceof C13247g) {
            C13247g c13247g = (C13247g) c13250j;
            int i10 = c0718b.f3350Z;
            if (i10 != -1) {
                c13247g.m71250I2(i10);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: q */
    public void mo3269q(C13245e c13245e, boolean z10) {
        this.f3034l.m71314y1(z10);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f3034l.m71263v2(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f3034l.m71264w2(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f3034l.m71265x2(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f3034l.m71266y2(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f3034l.m71267z2(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f3034l.m71241A2(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f3034l.m71242B2(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f3034l.m71243C2(i10);
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.f3034l.m71244D2(f10);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.f3034l.m71245E2(i10);
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.f3034l.m71246F2(f10);
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.f3034l.m71247G2(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f3034l.m71249H2(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f3034l.m71250I2(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f3034l.m71307N1(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f3034l.m71308O1(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f3034l.m71310Q1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f3034l.m71311R1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f3034l.m71313T1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f3034l.m71251J2(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f3034l.m71252K2(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f3034l.m71253L2(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f3034l.m71254M2(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f3034l.m71255N2(i10);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.AbstractC0730j
    /* JADX INFO: renamed from: x */
    public void mo3270x(C13253m c13253m, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (c13253m == null) {
            setMeasuredDimension(0, 0);
        } else {
            c13253m.mo71248H1(mode, size, mode2, size2);
            setMeasuredDimension(c13253m.m71297C1(), c13253m.m71296B1());
        }
    }
}
