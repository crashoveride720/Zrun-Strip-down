package com.google.android.exoplayer2.p251ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import id.AbstractC14605s;
import id.C14598l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p414jd.C14849f;
import p414jd.InterfaceC14858j0;
import p456ld.C15678a;
import p603rc.C18077o0;
import p603rc.C18081q0;
import p640tb.C18822o1;

/* JADX INFO: loaded from: classes3.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final int f41974a;

    /* JADX INFO: renamed from: b */
    public final LayoutInflater f41975b;

    /* JADX INFO: renamed from: c */
    public final CheckedTextView f41976c;

    /* JADX INFO: renamed from: d */
    public final CheckedTextView f41977d;

    /* JADX INFO: renamed from: e */
    public final ViewOnClickListenerC8592b f41978e;

    /* JADX INFO: renamed from: f */
    public final SparseArray<C14598l.f> f41979f;

    /* JADX INFO: renamed from: g */
    public boolean f41980g;

    /* JADX INFO: renamed from: h */
    public boolean f41981h;

    /* JADX INFO: renamed from: i */
    public InterfaceC14858j0 f41982i;

    /* JADX INFO: renamed from: j */
    public CheckedTextView[][] f41983j;

    /* JADX INFO: renamed from: k */
    public AbstractC14605s.a f41984k;

    /* JADX INFO: renamed from: l */
    public int f41985l;

    /* JADX INFO: renamed from: m */
    public C18081q0 f41986m;

    /* JADX INFO: renamed from: n */
    public boolean f41987n;

    /* JADX INFO: renamed from: o */
    public Comparator<C8593c> f41988o;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$b */
    public class ViewOnClickListenerC8592b implements View.OnClickListener {
        public ViewOnClickListenerC8592b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m45371d(view);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$c */
    public static final class C8593c {

        /* JADX INFO: renamed from: a */
        public final int f41990a;

        /* JADX INFO: renamed from: b */
        public final int f41991b;

        /* JADX INFO: renamed from: c */
        public final C18822o1 f41992c;

        public C8593c(int i10, int i11, C18822o1 c18822o1) {
            this.f41990a = i10;
            this.f41991b = i11;
            this.f41992c = c18822o1;
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        this.f41979f = new SparseArray<>();
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f41974a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f41975b = layoutInflaterFrom;
        ViewOnClickListenerC8592b viewOnClickListenerC8592b = new ViewOnClickListenerC8592b();
        this.f41978e = viewOnClickListenerC8592b;
        this.f41982i = new C14849f(getResources());
        this.f41986m = C18081q0.f92966d;
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f41976c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R$string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(viewOnClickListenerC8592b);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f41977d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R$string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(viewOnClickListenerC8592b);
        addView(checkedTextView2);
    }

    /* JADX INFO: renamed from: b */
    public static int[] m45369b(int[] iArr, int i10) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArrCopyOf.length - 1] = i10;
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: c */
    public static int[] m45370c(int[] iArr, int i10) {
        int[] iArr2 = new int[iArr.length - 1];
        int i11 = 0;
        for (int i12 : iArr) {
            if (i12 != i10) {
                iArr2[i11] = i12;
                i11++;
            }
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: d */
    public final void m45371d(View view) {
        if (view == this.f41976c) {
            m45373f();
        } else if (view == this.f41977d) {
            m45372e();
        } else {
            m45374g(view);
        }
        m45377j();
    }

    /* JADX INFO: renamed from: e */
    public final void m45372e() {
        this.f41987n = false;
        this.f41979f.clear();
    }

    /* JADX INFO: renamed from: f */
    public final void m45373f() {
        this.f41987n = true;
        this.f41979f.clear();
    }

    /* JADX INFO: renamed from: g */
    public final void m45374g(View view) {
        this.f41987n = false;
        C8593c c8593c = (C8593c) C15678a.m80393e(view.getTag());
        int i10 = c8593c.f41990a;
        int i11 = c8593c.f41991b;
        C14598l.f fVar = this.f41979f.get(i10);
        C15678a.m80393e(this.f41984k);
        if (fVar == null) {
            if (!this.f41981h && this.f41979f.size() > 0) {
                this.f41979f.clear();
            }
            this.f41979f.put(i10, new C14598l.f(i10, i11));
            return;
        }
        int i12 = fVar.f79934c;
        int[] iArr = fVar.f79933b;
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zM45375h = m45375h(i10);
        boolean z10 = zM45375h || m45376i();
        if (zIsChecked && z10) {
            if (i12 == 1) {
                this.f41979f.remove(i10);
                return;
            } else {
                this.f41979f.put(i10, new C14598l.f(i10, m45370c(iArr, i11)));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (zM45375h) {
            this.f41979f.put(i10, new C14598l.f(i10, m45369b(iArr, i11)));
        } else {
            this.f41979f.put(i10, new C14598l.f(i10, i11));
        }
    }

    public boolean getIsDisabled() {
        return this.f41987n;
    }

    public List<C14598l.f> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f41979f.size());
        for (int i10 = 0; i10 < this.f41979f.size(); i10++) {
            arrayList.add(this.f41979f.valueAt(i10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m45375h(int i10) {
        return this.f41980g && this.f41986m.m88225b(i10).f92957a > 1 && this.f41984k.m76074a(this.f41985l, i10, false) != 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m45376i() {
        return this.f41981h && this.f41986m.f92968a > 1;
    }

    /* JADX INFO: renamed from: j */
    public final void m45377j() {
        this.f41976c.setChecked(this.f41987n);
        this.f41977d.setChecked(!this.f41987n && this.f41979f.size() == 0);
        for (int i10 = 0; i10 < this.f41983j.length; i10++) {
            C14598l.f fVar = this.f41979f.get(i10);
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f41983j[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (fVar != null) {
                        this.f41983j[i10][i11].setChecked(fVar.m76053b(((C8593c) C15678a.m80393e(checkedTextViewArr[i11].getTag())).f41991b));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m45378k() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        AbstractC14605s.a aVar = this.f41984k;
        CheckedTextView checkedTextView = this.f41976c;
        if (aVar == null) {
            checkedTextView.setEnabled(false);
            this.f41977d.setEnabled(false);
            return;
        }
        checkedTextView.setEnabled(true);
        this.f41977d.setEnabled(true);
        C18081q0 c18081q0M76079f = this.f41984k.m76079f(this.f41985l);
        this.f41986m = c18081q0M76079f;
        this.f41983j = new CheckedTextView[c18081q0M76079f.f92968a][];
        boolean zM45376i = m45376i();
        int i10 = 0;
        while (true) {
            C18081q0 c18081q0 = this.f41986m;
            if (i10 >= c18081q0.f92968a) {
                m45377j();
                return;
            }
            C18077o0 c18077o0M88225b = c18081q0.m88225b(i10);
            boolean zM45375h = m45375h(i10);
            CheckedTextView[][] checkedTextViewArr = this.f41983j;
            int i11 = c18077o0M88225b.f92957a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            C8593c[] c8593cArr = new C8593c[i11];
            for (int i12 = 0; i12 < c18077o0M88225b.f92957a; i12++) {
                c8593cArr[i12] = new C8593c(i10, i12, c18077o0M88225b.m88217b(i12));
            }
            Comparator<C8593c> comparator = this.f41988o;
            if (comparator != null) {
                Arrays.sort(c8593cArr, comparator);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                if (i13 == 0) {
                    addView(this.f41975b.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView2 = (CheckedTextView) this.f41975b.inflate((zM45375h || zM45376i) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView2.setBackgroundResource(this.f41974a);
                checkedTextView2.setText(this.f41982i.mo77151a(c8593cArr[i13].f41992c));
                checkedTextView2.setTag(c8593cArr[i13]);
                if (this.f41984k.m76080g(this.f41985l, i10, i13) == 4) {
                    checkedTextView2.setFocusable(true);
                    checkedTextView2.setOnClickListener(this.f41978e);
                } else {
                    checkedTextView2.setFocusable(false);
                    checkedTextView2.setEnabled(false);
                }
                this.f41983j[i10][i13] = checkedTextView2;
                addView(checkedTextView2);
            }
            i10++;
        }
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f41980g != z10) {
            this.f41980g = z10;
            m45378k();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f41981h != z10) {
            this.f41981h = z10;
            if (!z10 && this.f41979f.size() > 1) {
                for (int size = this.f41979f.size() - 1; size > 0; size--) {
                    this.f41979f.remove(size);
                }
            }
            m45378k();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.f41976c.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(InterfaceC14858j0 interfaceC14858j0) {
        this.f41982i = (InterfaceC14858j0) C15678a.m80393e(interfaceC14858j0);
        m45378k();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
