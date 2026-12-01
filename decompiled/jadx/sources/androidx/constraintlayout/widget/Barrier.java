package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import p294e1.C13241a;
import p294e1.C13245e;
import p294e1.C13246f;
import p294e1.C13250j;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends AbstractC0722b {

    /* JADX INFO: renamed from: j */
    public int f3321j;

    /* JADX INFO: renamed from: k */
    public int f3322k;

    /* JADX INFO: renamed from: l */
    public C13241a f3323l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f3323l.m71040z1();
    }

    public int getMargin() {
        return this.f3323l.m71028B1();
    }

    public int getType() {
        return this.f3321j;
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: o */
    public void mo3267o(AttributeSet attributeSet) {
        super.mo3267o(attributeSet);
        this.f3323l = new C13241a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f3323l.m71031E1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f3323l.m71033G1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f3432d = this.f3323l;
        m3562w();
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: p */
    public void mo3268p(C0724d.a aVar, C13250j c13250j, ConstraintLayout.C0718b c0718b, SparseArray<C13245e> sparseArray) {
        super.mo3268p(aVar, c13250j, c0718b, sparseArray);
        if (c13250j instanceof C13241a) {
            C13241a c13241a = (C13241a) c13250j;
            m3527x(c13241a, aVar.f3469e.f3527h0, ((C13246f) c13250j.m71092M()).m71209V1());
            c13241a.m71031E1(aVar.f3469e.f3543p0);
            c13241a.m71033G1(aVar.f3469e.f3529i0);
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC0722b
    /* JADX INFO: renamed from: q */
    public void mo3269q(C13245e c13245e, boolean z10) {
        m3527x(c13245e, this.f3321j, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f3323l.m71031E1(z10);
    }

    public void setDpMargin(int i10) {
        this.f3323l.m71033G1((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f3323l.m71033G1(i10);
    }

    public void setType(int i10) {
        this.f3321j = i10;
    }

    /* JADX INFO: renamed from: x */
    public final void m3527x(C13245e c13245e, int i10, boolean z10) {
        this.f3322k = i10;
        int i11 = this.f3321j;
        if (z10) {
            if (i11 == 5) {
                this.f3322k = 1;
            } else if (i11 == 6) {
                this.f3322k = 0;
            }
        } else if (i11 == 5) {
            this.f3322k = 0;
        } else if (i11 == 6) {
            this.f3322k = 1;
        }
        if (c13245e instanceof C13241a) {
            ((C13241a) c13245e).m71032F1(this.f3322k);
        }
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
