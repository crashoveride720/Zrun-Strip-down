package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.internal.http2.Http2Connection;
import p023b1.C1451e;
import p294e1.C13244d;
import p294e1.C13245e;
import p294e1.C13246f;
import p294e1.C13248h;
import p294e1.C13251k;
import p294e1.C13253m;
import p319f1.C13471b;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    private static C0728h sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<AbstractC0722b> mConstraintHelpers;
    protected C0723c mConstraintLayoutSpec;
    private C0724d mConstraintSet;
    private int mConstraintSetId;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected C13246f mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    C0719c mMeasurer;
    private C1451e mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private ArrayList<InterfaceC0720d> mModifiers;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<C13245e> mTempMapIdToWidget;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    public static /* synthetic */ class C0717a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3324a;

        static {
            int[] iArr = new int[C13245e.b.values().length];
            f3324a = iArr;
            try {
                iArr[C13245e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3324a[C13245e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3324a[C13245e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3324a[C13245e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$c */
    public class C0719c implements C13471b.b {

        /* JADX INFO: renamed from: a */
        public ConstraintLayout f3401a;

        /* JADX INFO: renamed from: b */
        public int f3402b;

        /* JADX INFO: renamed from: c */
        public int f3403c;

        /* JADX INFO: renamed from: d */
        public int f3404d;

        /* JADX INFO: renamed from: e */
        public int f3405e;

        /* JADX INFO: renamed from: f */
        public int f3406f;

        /* JADX INFO: renamed from: g */
        public int f3407g;

        public C0719c(ConstraintLayout constraintLayout) {
            this.f3401a = constraintLayout;
        }

        @Override // p319f1.C13471b.b
        /* JADX INFO: renamed from: a */
        public final void mo3530a() {
            ConstraintLayout constraintLayout;
            int childCount = this.f3401a.getChildCount();
            int i10 = 0;
            while (true) {
                constraintLayout = this.f3401a;
                if (i10 >= childCount) {
                    break;
                }
                View childAt = constraintLayout.getChildAt(i10);
                if (childAt instanceof C0727g) {
                    ((C0727g) childAt).m3645a(this.f3401a);
                }
                i10++;
            }
            int size = constraintLayout.mConstraintHelpers.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((AbstractC0722b) this.f3401a.mConstraintHelpers.get(i11)).m3558s(this.f3401a);
                }
            }
        }

        @Override // p319f1.C13471b.b
        @SuppressLint({"WrongCall"})
        /* JADX INFO: renamed from: b */
        public final void mo3531b(C13245e c13245e, C13471b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i10;
            if (c13245e == null) {
                return;
            }
            if (c13245e.m71114X() == 8 && !c13245e.m71149l0()) {
                aVar.f75446e = 0;
                aVar.f75447f = 0;
                aVar.f75448g = 0;
                return;
            }
            if (c13245e.m71092M() == null) {
                return;
            }
            ConstraintLayout.access$000(ConstraintLayout.this);
            C13245e.b bVar = aVar.f75442a;
            C13245e.b bVar2 = aVar.f75443b;
            int i11 = aVar.f75444c;
            int i12 = aVar.f75445d;
            int i13 = this.f3402b + this.f3403c;
            int i14 = this.f3404d;
            View view = (View) c13245e.m71172u();
            int[] iArr = C0717a.f3324a;
            int i15 = iArr[bVar.ordinal()];
            if (i15 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, MemoryConstants.f12967GB);
            } else if (i15 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f3406f, i14, -2);
            } else if (i15 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f3406f, i14 + c13245e.m71074D(), -1);
            } else if (i15 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f3406f, i14, -2);
                boolean z10 = c13245e.f74541w == 1;
                int i16 = aVar.f75451j;
                if (i16 == C13471b.a.f75440l || i16 == C13471b.a.f75441m) {
                    boolean z11 = view.getMeasuredHeight() == c13245e.m71184z();
                    if (aVar.f75451j == C13471b.a.f75441m || !z10 || ((z10 && z11) || (view instanceof C0727g) || c13245e.mo71037p0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c13245e.m71116Y(), MemoryConstants.f12967GB);
                    }
                }
            }
            int i17 = iArr[bVar2.ordinal()];
            if (i17 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, MemoryConstants.f12967GB);
            } else if (i17 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3407g, i13, -2);
            } else if (i17 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3407g, i13 + c13245e.m71112W(), -1);
            } else if (i17 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3407g, i13, -2);
                boolean z12 = c13245e.f74543x == 1;
                int i18 = aVar.f75451j;
                if (i18 == C13471b.a.f75440l || i18 == C13471b.a.f75441m) {
                    boolean z13 = view.getMeasuredWidth() == c13245e.m71116Y();
                    if (aVar.f75451j == C13471b.a.f75441m || !z12 || ((z12 && z13) || (view instanceof C0727g) || c13245e.mo71038q0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c13245e.m71184z(), MemoryConstants.f12967GB);
                    }
                }
            }
            C13246f c13246f = (C13246f) c13245e.m71092M();
            if (c13246f != null && C13251k.m71294b(ConstraintLayout.this.mOptimizationLevel, 256) && view.getMeasuredWidth() == c13245e.m71116Y() && view.getMeasuredWidth() < c13246f.m71116Y() && view.getMeasuredHeight() == c13245e.m71184z() && view.getMeasuredHeight() < c13246f.m71184z() && view.getBaseline() == c13245e.m71163r() && !c13245e.m71157o0() && m3533d(c13245e.m71076E(), iMakeMeasureSpec, c13245e.m71116Y()) && m3533d(c13245e.m71078F(), iMakeMeasureSpec2, c13245e.m71184z())) {
                aVar.f75446e = c13245e.m71116Y();
                aVar.f75447f = c13245e.m71184z();
                aVar.f75448g = c13245e.m71163r();
                return;
            }
            C13245e.b bVar3 = C13245e.b.MATCH_CONSTRAINT;
            boolean z14 = bVar == bVar3;
            boolean z15 = bVar2 == bVar3;
            C13245e.b bVar4 = C13245e.b.MATCH_PARENT;
            boolean z16 = bVar2 == bVar4 || bVar2 == C13245e.b.FIXED;
            boolean z17 = bVar == bVar4 || bVar == C13245e.b.FIXED;
            boolean z18 = z14 && c13245e.f74508f0 > LlmConfig.TEMPERATURE_MIN;
            boolean z19 = z15 && c13245e.f74508f0 > LlmConfig.TEMPERATURE_MIN;
            if (view == null) {
                return;
            }
            C0718b c0718b = (C0718b) view.getLayoutParams();
            int i19 = aVar.f75451j;
            if (i19 != C13471b.a.f75440l && i19 != C13471b.a.f75441m && z14 && c13245e.f74541w == 0 && z15 && c13245e.f74543x == 0) {
                i10 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof AbstractC0730j) && (c13245e instanceof C13253m)) {
                    ((AbstractC0730j) view).mo3270x((C13253m) c13245e, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                c13245e.m71121a1(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i20 = c13245e.f74547z;
                iMax = i20 > 0 ? Math.max(i20, measuredWidth) : measuredWidth;
                int i21 = c13245e.f74451A;
                if (i21 > 0) {
                    iMax = Math.min(i21, iMax);
                }
                int i22 = c13245e.f74455C;
                iMax2 = i22 > 0 ? Math.max(i22, measuredHeight) : measuredHeight;
                boolean z20 = z17;
                int i23 = c13245e.f74457D;
                if (i23 > 0) {
                    iMax2 = Math.min(i23, iMax2);
                }
                boolean z21 = z16;
                if (!C13251k.m71294b(ConstraintLayout.this.mOptimizationLevel, 1)) {
                    if (z18 && z21) {
                        iMax = (int) ((iMax2 * c13245e.f74508f0) + 0.5f);
                    } else if (z19 && z20) {
                        iMax2 = (int) ((iMax / c13245e.f74508f0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, MemoryConstants.f12967GB);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, MemoryConstants.f12967GB);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    c13245e.m71121a1(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i10 = -1;
            }
            boolean z22 = baseline != i10;
            aVar.f75450i = (iMax == aVar.f75444c && iMax2 == aVar.f75445d) ? false : true;
            if (c0718b.f3364g0) {
                z22 = true;
            }
            if (z22 && baseline != -1 && c13245e.m71163r() != baseline) {
                aVar.f75450i = true;
            }
            aVar.f75446e = iMax;
            aVar.f75447f = iMax2;
            aVar.f75449h = z22;
            aVar.f75448g = baseline;
            ConstraintLayout.access$000(ConstraintLayout.this);
        }

        /* JADX INFO: renamed from: c */
        public void m3532c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f3402b = i12;
            this.f3403c = i13;
            this.f3404d = i14;
            this.f3405e = i15;
            this.f3406f = i10;
            this.f3407g = i11;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m3533d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$d */
    public interface InterfaceC0720d {
        /* JADX INFO: renamed from: a */
        boolean m3534a(int i10, int i11, int i12, View view, C0718b c0718b);
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new C13246f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new C0719c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(null, 0, 0);
    }

    public static /* synthetic */ C1451e access$000(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static C0728h getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new C0728h();
        }
        return sSharedValues;
    }

    private C13245e getTargetWidget(int i10) {
        if (i10 == 0) {
            return this.mLayoutWidget;
        }
        View viewFindViewById = this.mChildrenByIds.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((C0718b) viewFindViewById.getLayoutParams()).f3394v0;
    }

    private void init(AttributeSet attributeSet, int i10, int i11) {
        this.mLayoutWidget.m71081G0(this);
        this.mLayoutWidget.m71214b2(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == R$styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == R$styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == R$styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == R$styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C0724d c0724d = new C0724d();
                        this.mConstraintSet = c0724d;
                        c0724d.m3590E(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.m71215c2(this.mOptimizationLevel);
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void setChildrenConstraints() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            C13245e viewWidget = getViewWidget(getChildAt(i10));
            if (viewWidget != null) {
                viewWidget.mo71176v0();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    getTargetWidget(childAt.getId()).m71083H0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof C0725e)) {
                    this.mConstraintSet = ((C0725e) childAt2).getConstraintSet();
                }
            }
        }
        C0724d c0724d = this.mConstraintSet;
        if (c0724d != null) {
            c0724d.m3606k(this, true);
        }
        this.mLayoutWidget.m71319z1();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.mConstraintHelpers.get(i13).m3560u(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof C0727g) {
                ((C0727g) childAt3).m3646b(this);
            }
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt5 = getChildAt(i16);
            C13245e viewWidget2 = getViewWidget(childAt5);
            if (viewWidget2 != null) {
                C0718b c0718b = (C0718b) childAt5.getLayoutParams();
                this.mLayoutWidget.m71316a(viewWidget2);
                applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, c0718b, this.mTempMapIdToWidget);
            }
        }
    }

    private void setWidgetBaseline(C13245e c13245e, C0718b c0718b, SparseArray<C13245e> sparseArray, int i10, C13244d.a aVar) {
        View view = this.mChildrenByIds.get(i10);
        C13245e c13245e2 = sparseArray.get(i10);
        if (c13245e2 == null || view == null || !(view.getLayoutParams() instanceof C0718b)) {
            return;
        }
        c0718b.f3364g0 = true;
        C13244d.a aVar2 = C13244d.a.BASELINE;
        if (aVar == aVar2) {
            C0718b c0718b2 = (C0718b) view.getLayoutParams();
            c0718b2.f3364g0 = true;
            c0718b2.f3394v0.m71099P0(true);
        }
        c13245e.mo71161q(aVar2).m71047b(c13245e2.mo71161q(aVar), c0718b.f3328D, c0718b.f3327C, true);
        c13245e.m71099P0(true);
        c13245e.mo71161q(C13244d.a.TOP).m71062q();
        c13245e.mo71161q(C13244d.a.BOTTOM).m71062q();
    }

    private boolean updateHierarchy() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            setChildrenConstraints();
        }
        return z10;
    }

    public void addValueModifier(InterfaceC0720d interfaceC0720d) {
        if (this.mModifiers == null) {
            this.mModifiers = new ArrayList<>();
        }
        this.mModifiers.add(interfaceC0720d);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    public void applyConstraintsFromLayoutParams(boolean z10, View view, C13245e c13245e, C0718b c0718b, SparseArray<C13245e> sparseArray) {
        C13245e c13245e2;
        C13245e c13245e3;
        C13245e c13245e4;
        C13245e c13245e5;
        C0718b c0718b2;
        C13245e c13245e6;
        float f10;
        int i10;
        c0718b.m3529b();
        c0718b.f3396w0 = false;
        c13245e.m71158o1(view.getVisibility());
        if (c0718b.f3370j0) {
            c13245e.m71117Y0(true);
            c13245e.m71158o1(8);
        }
        c13245e.m71081G0(view);
        if (view instanceof AbstractC0722b) {
            ((AbstractC0722b) view).mo3269q(c13245e, this.mLayoutWidget.m71209V1());
        }
        if (c0718b.f3366h0) {
            C13248h c13248h = (C13248h) c13245e;
            int i11 = c0718b.f3388s0;
            int i12 = c0718b.f3390t0;
            float f11 = c0718b.f3392u0;
            if (f11 != -1.0f) {
                c13248h.m71282E1(f11);
                return;
            } else if (i11 != -1) {
                c13248h.m71280C1(i11);
                return;
            } else {
                if (i12 != -1) {
                    c13248h.m71281D1(i12);
                    return;
                }
                return;
            }
        }
        int i13 = c0718b.f3374l0;
        int i14 = c0718b.f3376m0;
        int i15 = c0718b.f3378n0;
        int i16 = c0718b.f3380o0;
        int i17 = c0718b.f3382p0;
        int i18 = c0718b.f3384q0;
        float f12 = c0718b.f3386r0;
        int i19 = c0718b.f3381p;
        if (i19 != -1) {
            C13245e c13245e7 = sparseArray.get(i19);
            if (c13245e7 != null) {
                c13245e.m71151m(c13245e7, c0718b.f3385r, c0718b.f3383q);
            }
            c13245e6 = c13245e;
            c0718b2 = c0718b;
        } else {
            if (i13 != -1) {
                C13245e c13245e8 = sparseArray.get(i13);
                if (c13245e8 != null) {
                    C13244d.a aVar = C13244d.a.LEFT;
                    c13245e.m71135g0(aVar, c13245e8, aVar, ((ViewGroup.MarginLayoutParams) c0718b).leftMargin, i17);
                }
            } else if (i14 != -1 && (c13245e2 = sparseArray.get(i14)) != null) {
                c13245e.m71135g0(C13244d.a.LEFT, c13245e2, C13244d.a.RIGHT, ((ViewGroup.MarginLayoutParams) c0718b).leftMargin, i17);
            }
            if (i15 != -1) {
                C13245e c13245e9 = sparseArray.get(i15);
                if (c13245e9 != null) {
                    c13245e.m71135g0(C13244d.a.RIGHT, c13245e9, C13244d.a.LEFT, ((ViewGroup.MarginLayoutParams) c0718b).rightMargin, i18);
                }
            } else if (i16 != -1 && (c13245e3 = sparseArray.get(i16)) != null) {
                C13244d.a aVar2 = C13244d.a.RIGHT;
                c13245e.m71135g0(aVar2, c13245e3, aVar2, ((ViewGroup.MarginLayoutParams) c0718b).rightMargin, i18);
            }
            int i20 = c0718b.f3367i;
            if (i20 != -1) {
                C13245e c13245e10 = sparseArray.get(i20);
                if (c13245e10 != null) {
                    C13244d.a aVar3 = C13244d.a.TOP;
                    c13245e.m71135g0(aVar3, c13245e10, aVar3, ((ViewGroup.MarginLayoutParams) c0718b).topMargin, c0718b.f3397x);
                }
            } else {
                int i21 = c0718b.f3369j;
                if (i21 != -1 && (c13245e4 = sparseArray.get(i21)) != null) {
                    c13245e.m71135g0(C13244d.a.TOP, c13245e4, C13244d.a.BOTTOM, ((ViewGroup.MarginLayoutParams) c0718b).topMargin, c0718b.f3397x);
                }
            }
            int i22 = c0718b.f3371k;
            if (i22 != -1) {
                C13245e c13245e11 = sparseArray.get(i22);
                if (c13245e11 != null) {
                    c13245e.m71135g0(C13244d.a.BOTTOM, c13245e11, C13244d.a.TOP, ((ViewGroup.MarginLayoutParams) c0718b).bottomMargin, c0718b.f3399z);
                }
            } else {
                int i23 = c0718b.f3373l;
                if (i23 != -1 && (c13245e5 = sparseArray.get(i23)) != null) {
                    C13244d.a aVar4 = C13244d.a.BOTTOM;
                    c13245e.m71135g0(aVar4, c13245e5, aVar4, ((ViewGroup.MarginLayoutParams) c0718b).bottomMargin, c0718b.f3399z);
                }
            }
            int i24 = c0718b.f3375m;
            if (i24 != -1) {
                c0718b2 = c0718b;
                setWidgetBaseline(c13245e, c0718b2, sparseArray, i24, C13244d.a.BASELINE);
            } else {
                c0718b2 = c0718b;
                int i25 = c0718b2.f3377n;
                if (i25 != -1) {
                    setWidgetBaseline(c13245e, c0718b2, sparseArray, i25, C13244d.a.TOP);
                } else {
                    int i26 = c0718b2.f3379o;
                    if (i26 != -1) {
                        setWidgetBaseline(c13245e, c0718b2, sparseArray, i26, C13244d.a.BOTTOM);
                        c13245e6 = c13245e;
                    }
                    if (f12 >= LlmConfig.TEMPERATURE_MIN) {
                        c13245e6.m71103R0(f12);
                    }
                    f10 = c0718b2.f3332H;
                    if (f10 >= LlmConfig.TEMPERATURE_MIN) {
                        c13245e6.m71141i1(f10);
                    }
                }
            }
            c13245e6 = c13245e;
            if (f12 >= LlmConfig.TEMPERATURE_MIN) {
                c13245e6.m71103R0(f12);
            }
            f10 = c0718b2.f3332H;
            if (f10 >= LlmConfig.TEMPERATURE_MIN) {
                c13245e6.m71141i1(f10);
            }
        }
        if (z10 && ((i10 = c0718b2.f3348X) != -1 || c0718b2.f3349Y != -1)) {
            c13245e6.m71136g1(i10, c0718b2.f3349Y);
        }
        if (c0718b2.f3360e0) {
            c13245e6.m71109U0(C13245e.b.FIXED);
            c13245e6.m71160p1(((ViewGroup.MarginLayoutParams) c0718b2).width);
            if (((ViewGroup.MarginLayoutParams) c0718b2).width == -2) {
                c13245e6.m71109U0(C13245e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c0718b2).width == -1) {
            if (c0718b2.f3352a0) {
                c13245e6.m71109U0(C13245e.b.MATCH_CONSTRAINT);
            } else {
                c13245e6.m71109U0(C13245e.b.MATCH_PARENT);
            }
            c13245e6.mo71161q(C13244d.a.LEFT).f74437g = ((ViewGroup.MarginLayoutParams) c0718b2).leftMargin;
            c13245e6.mo71161q(C13244d.a.RIGHT).f74437g = ((ViewGroup.MarginLayoutParams) c0718b2).rightMargin;
        } else {
            c13245e6.m71109U0(C13245e.b.MATCH_CONSTRAINT);
            c13245e6.m71160p1(0);
        }
        if (c0718b2.f3362f0) {
            c13245e6.m71150l1(C13245e.b.FIXED);
            c13245e6.m71101Q0(((ViewGroup.MarginLayoutParams) c0718b2).height);
            if (((ViewGroup.MarginLayoutParams) c0718b2).height == -2) {
                c13245e6.m71150l1(C13245e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c0718b2).height == -1) {
            if (c0718b2.f3354b0) {
                c13245e6.m71150l1(C13245e.b.MATCH_CONSTRAINT);
            } else {
                c13245e6.m71150l1(C13245e.b.MATCH_PARENT);
            }
            c13245e6.mo71161q(C13244d.a.TOP).f74437g = ((ViewGroup.MarginLayoutParams) c0718b2).topMargin;
            c13245e6.mo71161q(C13244d.a.BOTTOM).f74437g = ((ViewGroup.MarginLayoutParams) c0718b2).bottomMargin;
        } else {
            c13245e6.m71150l1(C13245e.b.MATCH_CONSTRAINT);
            c13245e6.m71101Q0(0);
        }
        c13245e6.m71085I0(c0718b2.f3333I);
        c13245e6.m71113W0(c0718b2.f3336L);
        c13245e6.m71155n1(c0718b2.f3337M);
        c13245e6.m71105S0(c0718b2.f3338N);
        c13245e6.m71144j1(c0718b2.f3339O);
        c13245e6.m71162q1(c0718b2.f3358d0);
        c13245e6.m71111V0(c0718b2.f3340P, c0718b2.f3342R, c0718b2.f3344T, c0718b2.f3346V);
        c13245e6.m71153m1(c0718b2.f3341Q, c0718b2.f3343S, c0718b2.f3345U, c0718b2.f3347W);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0718b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<AbstractC0722b> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.mConstraintHelpers.get(i10).m3559t(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(SystemInfoUtil.COMMA);
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    public boolean dynamicUpdateConstraints(int i10, int i11) {
        boolean zM3534a = false;
        if (this.mModifiers == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        for (InterfaceC0720d interfaceC0720d : this.mModifiers) {
            Iterator<C13245e> it = this.mLayoutWidget.m71317w1().iterator();
            while (it.hasNext()) {
                View view = (View) it.next().m71172u();
                zM3534a |= interfaceC0720d.m3534a(size, size2, view.getId(), view, (C0718b) view.getLayoutParams());
            }
        }
        return zM3534a;
    }

    public void fillMetrics(C1451e c1451e) {
        this.mLayoutWidget.m71201N1(c1451e);
    }

    @Override // android.view.View
    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public C0718b generateDefaultLayoutParams() {
        return new C0718b(-2, -2);
    }

    @Override // android.view.ViewGroup
    public C0718b generateLayoutParams(AttributeSet attributeSet) {
        return new C0718b(getContext(), attributeSet);
    }

    public Object getDesignInformation(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.m71203P1();
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        if (this.mLayoutWidget.f74525o == null) {
            int id3 = getId();
            if (id3 != -1) {
                this.mLayoutWidget.f74525o = getContext().getResources().getResourceEntryName(id3);
            } else {
                this.mLayoutWidget.f74525o = "parent";
            }
        }
        if (this.mLayoutWidget.m71175v() == null) {
            C13246f c13246f = this.mLayoutWidget;
            c13246f.m71083H0(c13246f.f74525o);
            Log.v(TAG, " setDebugName " + this.mLayoutWidget.m71175v());
        }
        for (C13245e c13245e : this.mLayoutWidget.m71317w1()) {
            View view = (View) c13245e.m71172u();
            if (view != null) {
                if (c13245e.f74525o == null && (id2 = view.getId()) != -1) {
                    c13245e.f74525o = getContext().getResources().getResourceEntryName(id2);
                }
                if (c13245e.m71175v() == null) {
                    c13245e.m71083H0(c13245e.f74525o);
                    Log.v(TAG, " setDebugName " + c13245e.m71175v());
                }
            }
        }
        this.mLayoutWidget.mo71100Q(sb2);
        return sb2.toString();
    }

    public View getViewById(int i10) {
        return this.mChildrenByIds.get(i10);
    }

    public final C13245e getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C0718b) {
            return ((C0718b) view.getLayoutParams()).f3394v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C0718b) {
            return ((C0718b) view.getLayoutParams()).f3394v0;
        }
        return null;
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & BmLocated.ALIGN_LEFT) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i10) {
        if (i10 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new C0723c(getContext(), this, i10);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            C0718b c0718b = (C0718b) childAt.getLayoutParams();
            C13245e c13245e = c0718b.f3394v0;
            if ((childAt.getVisibility() != 8 || c0718b.f3366h0 || c0718b.f3368i0 || c0718b.f3372k0 || zIsInEditMode) && !c0718b.f3370j0) {
                int iM71118Z = c13245e.m71118Z();
                int iM71120a0 = c13245e.m71120a0();
                int iM71116Y = c13245e.m71116Y() + iM71118Z;
                int iM71184z = c13245e.m71184z() + iM71120a0;
                childAt.layout(iM71118Z, iM71120a0, iM71116Y, iM71184z);
                if ((childAt instanceof C0727g) && (content = ((C0727g) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iM71118Z, iM71120a0, iM71116Y, iM71184z);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.mConstraintHelpers.get(i15).mo3536r(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        boolean zDynamicUpdateConstraints = this.mDirtyHierarchy | dynamicUpdateConstraints(i10, i11);
        this.mDirtyHierarchy = zDynamicUpdateConstraints;
        if (!zDynamicUpdateConstraints) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                if (getChildAt(i12).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
            }
        }
        this.mOnMeasureWidthMeasureSpec = i10;
        this.mOnMeasureHeightMeasureSpec = i11;
        this.mLayoutWidget.m71217e2(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (updateHierarchy()) {
                this.mLayoutWidget.m71219g2();
            }
        }
        this.mLayoutWidget.m71201N1(null);
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i10, i11);
        resolveMeasuredDimension(i10, i11, this.mLayoutWidget.m71116Y(), this.mLayoutWidget.m71184z(), this.mLayoutWidget.m71210W1(), this.mLayoutWidget.m71208U1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C13245e viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof C13248h)) {
            C0718b c0718b = (C0718b) view.getLayoutParams();
            C13248h c13248h = new C13248h();
            c0718b.f3394v0 = c13248h;
            c0718b.f3366h0 = true;
            c13248h.m71283F1(c0718b.f3350Z);
        }
        if (view instanceof AbstractC0722b) {
            AbstractC0722b abstractC0722b = (AbstractC0722b) view;
            abstractC0722b.m3562w();
            ((C0718b) view.getLayoutParams()).f3368i0 = true;
            if (!this.mConstraintHelpers.contains(abstractC0722b)) {
                this.mConstraintHelpers.add(abstractC0722b);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        this.mLayoutWidget.m71318y1(getViewWidget(view));
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = new C0723c(getContext(), this, i10);
    }

    public void removeValueModifier(InterfaceC0720d interfaceC0720d) {
        if (interfaceC0720d == null) {
            return;
        }
        this.mModifiers.remove(interfaceC0720d);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        C0719c c0719c = this.mMeasurer;
        int i14 = c0719c.f3405e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + c0719c.f3404d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z10) {
            iMin |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z11) {
            iMin2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    public void resolveSystem(C13246f c13246f, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i14 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.mMeasurer.m3532c(i11, i12, iMax, iMax2, paddingWidth, i14);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (isRtl()) {
                i13 = iMax4;
            }
            int i15 = size - paddingWidth;
            int i16 = size2 - i14;
            setSelfDimensionBehaviour(c13246f, mode, i15, mode2, i16);
            c13246f.m71211X1(i10, mode, i15, mode2, i16, this.mLastMeasureWidth, this.mLastMeasureHeight, i13, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i13 = iMax3;
        int i17 = size - paddingWidth;
        int i18 = size2 - i14;
        setSelfDimensionBehaviour(c13246f, mode, i17, mode2, i18);
        c13246f.m71211X1(i10, mode, i17, mode2, i18, this.mLastMeasureWidth, this.mLastMeasureHeight, i13, iMax);
    }

    public void setConstraintSet(C0724d c0724d) {
        this.mConstraintSet = c0724d;
    }

    public void setDesignInformation(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf(WatchConstant.FAT_FS_ROOT);
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.mDesignIds.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.mChildrenByIds.remove(getId());
        super.setId(i10);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC0726f abstractC0726f) {
        C0723c c0723c = this.mConstraintLayoutSpec;
        if (c0723c != null) {
            c0723c.m3565c(abstractC0726f);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.mOptimizationLevel = i10;
        this.mLayoutWidget.m71215c2(i10);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 e1.e$b) = (r2v3 e1.e$b), (r2v0 e1.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    public void setSelfDimensionBehaviour(C13246f c13246f, int i10, int i11, int i12, int i13) {
        C13245e.b bVar;
        C0719c c0719c = this.mMeasurer;
        int i14 = c0719c.f3405e;
        int i15 = c0719c.f3404d;
        C13245e.b bVar2 = C13245e.b.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            bVar = C13245e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.mMinWidth);
            }
        } else if (i10 == 0) {
            bVar = C13245e.b.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.mMinWidth) : 0;
        } else if (i10 != 1073741824) {
            bVar = bVar2;
        } else {
            i11 = Math.min(this.mMaxWidth - i15, i11);
            bVar = bVar2;
        }
        if (i12 == Integer.MIN_VALUE) {
            bVar2 = C13245e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.mMinHeight);
            }
        } else if (i12 == 0) {
            bVar2 = C13245e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.mMinHeight);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.mMaxHeight - i14, i13);
        }
        if (i11 != c13246f.m71116Y() || i13 != c13246f.m71184z()) {
            c13246f.m71207T1();
        }
        c13246f.m71165r1(0);
        c13246f.m71168s1(0);
        c13246f.m71125c1(this.mMaxWidth - i15);
        c13246f.m71123b1(this.mMaxHeight - i14);
        c13246f.m71134f1(0);
        c13246f.m71131e1(0);
        c13246f.m71109U0(bVar);
        c13246f.m71160p1(i11);
        c13246f.m71150l1(bVar2);
        c13246f.m71101Q0(i13);
        c13246f.m71134f1(this.mMinWidth - i15);
        c13246f.m71131e1(this.mMinHeight - i14);
    }

    public void setState(int i10, int i11, int i12) {
        C0723c c0723c = this.mConstraintLayoutSpec;
        if (c0723c != null) {
            c0723c.m3566d(i10, i11, i12);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0718b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new C13246f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new C0719c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new C13246f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new C0719c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i10, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new C13246f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new C0719c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i10, i11);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    public static class C0718b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A */
        public int f3325A;

        /* JADX INFO: renamed from: B */
        public int f3326B;

        /* JADX INFO: renamed from: C */
        public int f3327C;

        /* JADX INFO: renamed from: D */
        public int f3328D;

        /* JADX INFO: renamed from: E */
        public boolean f3329E;

        /* JADX INFO: renamed from: F */
        public boolean f3330F;

        /* JADX INFO: renamed from: G */
        public float f3331G;

        /* JADX INFO: renamed from: H */
        public float f3332H;

        /* JADX INFO: renamed from: I */
        public String f3333I;

        /* JADX INFO: renamed from: J */
        public float f3334J;

        /* JADX INFO: renamed from: K */
        public int f3335K;

        /* JADX INFO: renamed from: L */
        public float f3336L;

        /* JADX INFO: renamed from: M */
        public float f3337M;

        /* JADX INFO: renamed from: N */
        public int f3338N;

        /* JADX INFO: renamed from: O */
        public int f3339O;

        /* JADX INFO: renamed from: P */
        public int f3340P;

        /* JADX INFO: renamed from: Q */
        public int f3341Q;

        /* JADX INFO: renamed from: R */
        public int f3342R;

        /* JADX INFO: renamed from: S */
        public int f3343S;

        /* JADX INFO: renamed from: T */
        public int f3344T;

        /* JADX INFO: renamed from: U */
        public int f3345U;

        /* JADX INFO: renamed from: V */
        public float f3346V;

        /* JADX INFO: renamed from: W */
        public float f3347W;

        /* JADX INFO: renamed from: X */
        public int f3348X;

        /* JADX INFO: renamed from: Y */
        public int f3349Y;

        /* JADX INFO: renamed from: Z */
        public int f3350Z;

        /* JADX INFO: renamed from: a */
        public int f3351a;

        /* JADX INFO: renamed from: a0 */
        public boolean f3352a0;

        /* JADX INFO: renamed from: b */
        public int f3353b;

        /* JADX INFO: renamed from: b0 */
        public boolean f3354b0;

        /* JADX INFO: renamed from: c */
        public float f3355c;

        /* JADX INFO: renamed from: c0 */
        public String f3356c0;

        /* JADX INFO: renamed from: d */
        public boolean f3357d;

        /* JADX INFO: renamed from: d0 */
        public int f3358d0;

        /* JADX INFO: renamed from: e */
        public int f3359e;

        /* JADX INFO: renamed from: e0 */
        public boolean f3360e0;

        /* JADX INFO: renamed from: f */
        public int f3361f;

        /* JADX INFO: renamed from: f0 */
        public boolean f3362f0;

        /* JADX INFO: renamed from: g */
        public int f3363g;

        /* JADX INFO: renamed from: g0 */
        public boolean f3364g0;

        /* JADX INFO: renamed from: h */
        public int f3365h;

        /* JADX INFO: renamed from: h0 */
        public boolean f3366h0;

        /* JADX INFO: renamed from: i */
        public int f3367i;

        /* JADX INFO: renamed from: i0 */
        public boolean f3368i0;

        /* JADX INFO: renamed from: j */
        public int f3369j;

        /* JADX INFO: renamed from: j0 */
        public boolean f3370j0;

        /* JADX INFO: renamed from: k */
        public int f3371k;

        /* JADX INFO: renamed from: k0 */
        public boolean f3372k0;

        /* JADX INFO: renamed from: l */
        public int f3373l;

        /* JADX INFO: renamed from: l0 */
        public int f3374l0;

        /* JADX INFO: renamed from: m */
        public int f3375m;

        /* JADX INFO: renamed from: m0 */
        public int f3376m0;

        /* JADX INFO: renamed from: n */
        public int f3377n;

        /* JADX INFO: renamed from: n0 */
        public int f3378n0;

        /* JADX INFO: renamed from: o */
        public int f3379o;

        /* JADX INFO: renamed from: o0 */
        public int f3380o0;

        /* JADX INFO: renamed from: p */
        public int f3381p;

        /* JADX INFO: renamed from: p0 */
        public int f3382p0;

        /* JADX INFO: renamed from: q */
        public int f3383q;

        /* JADX INFO: renamed from: q0 */
        public int f3384q0;

        /* JADX INFO: renamed from: r */
        public float f3385r;

        /* JADX INFO: renamed from: r0 */
        public float f3386r0;

        /* JADX INFO: renamed from: s */
        public int f3387s;

        /* JADX INFO: renamed from: s0 */
        public int f3388s0;

        /* JADX INFO: renamed from: t */
        public int f3389t;

        /* JADX INFO: renamed from: t0 */
        public int f3390t0;

        /* JADX INFO: renamed from: u */
        public int f3391u;

        /* JADX INFO: renamed from: u0 */
        public float f3392u0;

        /* JADX INFO: renamed from: v */
        public int f3393v;

        /* JADX INFO: renamed from: v0 */
        public C13245e f3394v0;

        /* JADX INFO: renamed from: w */
        public int f3395w;

        /* JADX INFO: renamed from: w0 */
        public boolean f3396w0;

        /* JADX INFO: renamed from: x */
        public int f3397x;

        /* JADX INFO: renamed from: y */
        public int f3398y;

        /* JADX INFO: renamed from: z */
        public int f3399z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public static final SparseIntArray f3400a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f3400a = sparseIntArray;
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_guidelineUseRtl, 67);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }
        }

        public C0718b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3351a = -1;
            this.f3353b = -1;
            this.f3355c = -1.0f;
            this.f3357d = true;
            this.f3359e = -1;
            this.f3361f = -1;
            this.f3363g = -1;
            this.f3365h = -1;
            this.f3367i = -1;
            this.f3369j = -1;
            this.f3371k = -1;
            this.f3373l = -1;
            this.f3375m = -1;
            this.f3377n = -1;
            this.f3379o = -1;
            this.f3381p = -1;
            this.f3383q = 0;
            this.f3385r = LlmConfig.TEMPERATURE_MIN;
            this.f3387s = -1;
            this.f3389t = -1;
            this.f3391u = -1;
            this.f3393v = -1;
            this.f3395w = Integer.MIN_VALUE;
            this.f3397x = Integer.MIN_VALUE;
            this.f3398y = Integer.MIN_VALUE;
            this.f3399z = Integer.MIN_VALUE;
            this.f3325A = Integer.MIN_VALUE;
            this.f3326B = Integer.MIN_VALUE;
            this.f3327C = Integer.MIN_VALUE;
            this.f3328D = 0;
            this.f3329E = true;
            this.f3330F = true;
            this.f3331G = 0.5f;
            this.f3332H = 0.5f;
            this.f3333I = null;
            this.f3334J = LlmConfig.TEMPERATURE_MIN;
            this.f3335K = 1;
            this.f3336L = -1.0f;
            this.f3337M = -1.0f;
            this.f3338N = 0;
            this.f3339O = 0;
            this.f3340P = 0;
            this.f3341Q = 0;
            this.f3342R = 0;
            this.f3343S = 0;
            this.f3344T = 0;
            this.f3345U = 0;
            this.f3346V = 1.0f;
            this.f3347W = 1.0f;
            this.f3348X = -1;
            this.f3349Y = -1;
            this.f3350Z = -1;
            this.f3352a0 = false;
            this.f3354b0 = false;
            this.f3356c0 = null;
            this.f3358d0 = 0;
            this.f3360e0 = true;
            this.f3362f0 = true;
            this.f3364g0 = false;
            this.f3366h0 = false;
            this.f3368i0 = false;
            this.f3370j0 = false;
            this.f3372k0 = false;
            this.f3374l0 = -1;
            this.f3376m0 = -1;
            this.f3378n0 = -1;
            this.f3380o0 = -1;
            this.f3382p0 = Integer.MIN_VALUE;
            this.f3384q0 = Integer.MIN_VALUE;
            this.f3386r0 = 0.5f;
            this.f3394v0 = new C13245e();
            this.f3396w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f3400a.get(index);
                switch (i11) {
                    case 1:
                        this.f3350Z = typedArrayObtainStyledAttributes.getInt(index, this.f3350Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f3381p);
                        this.f3381p = resourceId;
                        if (resourceId == -1) {
                            this.f3381p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f3383q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3383q);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f3385r) % 360.0f;
                        this.f3385r = f10;
                        if (f10 < LlmConfig.TEMPERATURE_MIN) {
                            this.f3385r = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f3351a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3351a);
                        break;
                    case 6:
                        this.f3353b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3353b);
                        break;
                    case 7:
                        this.f3355c = typedArrayObtainStyledAttributes.getFloat(index, this.f3355c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3359e);
                        this.f3359e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f3359e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3361f);
                        this.f3361f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f3361f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3363g);
                        this.f3363g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f3363g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3365h);
                        this.f3365h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f3365h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3367i);
                        this.f3367i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f3367i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3369j);
                        this.f3369j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f3369j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3371k);
                        this.f3371k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f3371k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3373l);
                        this.f3373l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f3373l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3375m);
                        this.f3375m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f3375m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3387s);
                        this.f3387s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f3387s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3389t);
                        this.f3389t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f3389t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3391u);
                        this.f3391u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f3391u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3393v);
                        this.f3393v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f3393v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f3395w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3395w);
                        break;
                    case 22:
                        this.f3397x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3397x);
                        break;
                    case 23:
                        this.f3398y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3398y);
                        break;
                    case 24:
                        this.f3399z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3399z);
                        break;
                    case 25:
                        this.f3325A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3325A);
                        break;
                    case 26:
                        this.f3326B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3326B);
                        break;
                    case 27:
                        this.f3352a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3352a0);
                        break;
                    case 28:
                        this.f3354b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3354b0);
                        break;
                    case 29:
                        this.f3331G = typedArrayObtainStyledAttributes.getFloat(index, this.f3331G);
                        break;
                    case 30:
                        this.f3332H = typedArrayObtainStyledAttributes.getFloat(index, this.f3332H);
                        break;
                    case 31:
                        int i12 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f3340P = i12;
                        if (i12 == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f3341Q = i13;
                        if (i13 == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f3342R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3342R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f3342R) == -2) {
                                this.f3342R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f3344T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3344T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f3344T) == -2) {
                                this.f3344T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f3346V = Math.max(LlmConfig.TEMPERATURE_MIN, typedArrayObtainStyledAttributes.getFloat(index, this.f3346V));
                        this.f3340P = 2;
                        break;
                    case 36:
                        try {
                            this.f3343S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3343S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f3343S) == -2) {
                                this.f3343S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f3345U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3345U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f3345U) == -2) {
                                this.f3345U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f3347W = Math.max(LlmConfig.TEMPERATURE_MIN, typedArrayObtainStyledAttributes.getFloat(index, this.f3347W));
                        this.f3341Q = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                C0724d.m3573K(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f3336L = typedArrayObtainStyledAttributes.getFloat(index, this.f3336L);
                                break;
                            case 46:
                                this.f3337M = typedArrayObtainStyledAttributes.getFloat(index, this.f3337M);
                                break;
                            case 47:
                                this.f3338N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f3339O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f3348X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3348X);
                                break;
                            case 50:
                                this.f3349Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3349Y);
                                break;
                            case 51:
                                this.f3356c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3377n);
                                this.f3377n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f3377n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3379o);
                                this.f3379o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f3379o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.f3328D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3328D);
                                break;
                            case 55:
                                this.f3327C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3327C);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        C0724d.m3571I(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.f3329E = true;
                                        break;
                                    case 65:
                                        C0724d.m3571I(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.f3330F = true;
                                        break;
                                    case 66:
                                        this.f3358d0 = typedArrayObtainStyledAttributes.getInt(index, this.f3358d0);
                                        break;
                                    case 67:
                                        this.f3357d = typedArrayObtainStyledAttributes.getBoolean(index, this.f3357d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m3529b();
        }

        /* JADX INFO: renamed from: a */
        public String m3528a() {
            return this.f3356c0;
        }

        /* JADX INFO: renamed from: b */
        public void m3529b() {
            this.f3366h0 = false;
            this.f3360e0 = true;
            this.f3362f0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f3352a0) {
                this.f3360e0 = false;
                if (this.f3340P == 0) {
                    this.f3340P = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f3354b0) {
                this.f3362f0 = false;
                if (this.f3341Q == 0) {
                    this.f3341Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f3360e0 = false;
                if (i10 == 0 && this.f3340P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f3352a0 = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f3362f0 = false;
                if (i11 == 0 && this.f3341Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f3354b0 = true;
                }
            }
            if (this.f3355c == -1.0f && this.f3351a == -1 && this.f3353b == -1) {
                return;
            }
            this.f3366h0 = true;
            this.f3360e0 = true;
            this.f3362f0 = true;
            if (!(this.f3394v0 instanceof C13248h)) {
                this.f3394v0 = new C13248h();
            }
            ((C13248h) this.f3394v0).m71283F1(this.f3350Z);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004a  */
        /* JADX WARN: Code duplicated, block: B:19:0x0051  */
        /* JADX WARN: Code duplicated, block: B:22:0x0058  */
        /* JADX WARN: Code duplicated, block: B:25:0x005e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0064  */
        /* JADX WARN: Code duplicated, block: B:37:0x007a  */
        /* JADX WARN: Code duplicated, block: B:38:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:39:0x0084  */
        /* JADX WARN: Code duplicated, block: B:40:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:41:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f3378n0 = -1;
            this.f3380o0 = -1;
            this.f3374l0 = -1;
            this.f3376m0 = -1;
            this.f3382p0 = this.f3395w;
            this.f3384q0 = this.f3398y;
            float f10 = this.f3331G;
            this.f3386r0 = f10;
            int i17 = this.f3351a;
            this.f3388s0 = i17;
            int i18 = this.f3353b;
            this.f3390t0 = i18;
            float f11 = this.f3355c;
            this.f3392u0 = f11;
            int i19 = this.f3387s;
            if (z11) {
                if (i19 != -1) {
                    this.f3378n0 = i19;
                } else {
                    int i20 = this.f3389t;
                    if (i20 != -1) {
                        this.f3380o0 = i20;
                    } else {
                        i11 = this.f3391u;
                        if (i11 != -1) {
                            this.f3376m0 = i11;
                            z10 = true;
                        }
                        i12 = this.f3393v;
                        if (i12 != -1) {
                            this.f3374l0 = i12;
                            z10 = true;
                        }
                        i13 = this.f3325A;
                        if (i13 != Integer.MIN_VALUE) {
                            this.f3384q0 = i13;
                        }
                        i14 = this.f3326B;
                        if (i14 != Integer.MIN_VALUE) {
                            this.f3382p0 = i14;
                        }
                        if (z10) {
                            this.f3386r0 = 1.0f - f10;
                        }
                        if (this.f3366h0 && this.f3350Z == 1 && this.f3357d) {
                            if (f11 != -1.0f) {
                                this.f3392u0 = 1.0f - f11;
                                this.f3388s0 = -1;
                                this.f3390t0 = -1;
                            } else if (i17 != -1) {
                                this.f3390t0 = i17;
                                this.f3388s0 = -1;
                                this.f3392u0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f3388s0 = i18;
                                this.f3390t0 = -1;
                                this.f3392u0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f3391u;
                if (i11 != -1) {
                    this.f3376m0 = i11;
                    z10 = true;
                }
                i12 = this.f3393v;
                if (i12 != -1) {
                    this.f3374l0 = i12;
                    z10 = true;
                }
                i13 = this.f3325A;
                if (i13 != Integer.MIN_VALUE) {
                    this.f3384q0 = i13;
                }
                i14 = this.f3326B;
                if (i14 != Integer.MIN_VALUE) {
                    this.f3382p0 = i14;
                }
                if (z10) {
                    this.f3386r0 = 1.0f - f10;
                }
                if (this.f3366h0) {
                    if (f11 != -1.0f) {
                        this.f3392u0 = 1.0f - f11;
                        this.f3388s0 = -1;
                        this.f3390t0 = -1;
                    } else if (i17 != -1) {
                        this.f3390t0 = i17;
                        this.f3388s0 = -1;
                        this.f3392u0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f3388s0 = i18;
                        this.f3390t0 = -1;
                        this.f3392u0 = -1.0f;
                    }
                }
            } else {
                if (i19 != -1) {
                    this.f3376m0 = i19;
                }
                int i21 = this.f3389t;
                if (i21 != -1) {
                    this.f3374l0 = i21;
                }
                int i22 = this.f3391u;
                if (i22 != -1) {
                    this.f3378n0 = i22;
                }
                int i23 = this.f3393v;
                if (i23 != -1) {
                    this.f3380o0 = i23;
                }
                int i24 = this.f3325A;
                if (i24 != Integer.MIN_VALUE) {
                    this.f3382p0 = i24;
                }
                int i25 = this.f3326B;
                if (i25 != Integer.MIN_VALUE) {
                    this.f3384q0 = i25;
                }
            }
            if (this.f3391u == -1 && this.f3393v == -1 && this.f3389t == -1 && this.f3387s == -1) {
                int i26 = this.f3363g;
                if (i26 != -1) {
                    this.f3378n0 = i26;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i27 = this.f3365h;
                    if (i27 != -1) {
                        this.f3380o0 = i27;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i28 = this.f3359e;
                if (i28 != -1) {
                    this.f3374l0 = i28;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i29 = this.f3361f;
                if (i29 != -1) {
                    this.f3376m0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        @SuppressLint({"ClassVerificationFailure"})
        public C0718b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3351a = -1;
            this.f3353b = -1;
            this.f3355c = -1.0f;
            this.f3357d = true;
            this.f3359e = -1;
            this.f3361f = -1;
            this.f3363g = -1;
            this.f3365h = -1;
            this.f3367i = -1;
            this.f3369j = -1;
            this.f3371k = -1;
            this.f3373l = -1;
            this.f3375m = -1;
            this.f3377n = -1;
            this.f3379o = -1;
            this.f3381p = -1;
            this.f3383q = 0;
            this.f3385r = LlmConfig.TEMPERATURE_MIN;
            this.f3387s = -1;
            this.f3389t = -1;
            this.f3391u = -1;
            this.f3393v = -1;
            this.f3395w = Integer.MIN_VALUE;
            this.f3397x = Integer.MIN_VALUE;
            this.f3398y = Integer.MIN_VALUE;
            this.f3399z = Integer.MIN_VALUE;
            this.f3325A = Integer.MIN_VALUE;
            this.f3326B = Integer.MIN_VALUE;
            this.f3327C = Integer.MIN_VALUE;
            this.f3328D = 0;
            this.f3329E = true;
            this.f3330F = true;
            this.f3331G = 0.5f;
            this.f3332H = 0.5f;
            this.f3333I = null;
            this.f3334J = LlmConfig.TEMPERATURE_MIN;
            this.f3335K = 1;
            this.f3336L = -1.0f;
            this.f3337M = -1.0f;
            this.f3338N = 0;
            this.f3339O = 0;
            this.f3340P = 0;
            this.f3341Q = 0;
            this.f3342R = 0;
            this.f3343S = 0;
            this.f3344T = 0;
            this.f3345U = 0;
            this.f3346V = 1.0f;
            this.f3347W = 1.0f;
            this.f3348X = -1;
            this.f3349Y = -1;
            this.f3350Z = -1;
            this.f3352a0 = false;
            this.f3354b0 = false;
            this.f3356c0 = null;
            this.f3358d0 = 0;
            this.f3360e0 = true;
            this.f3362f0 = true;
            this.f3364g0 = false;
            this.f3366h0 = false;
            this.f3368i0 = false;
            this.f3370j0 = false;
            this.f3372k0 = false;
            this.f3374l0 = -1;
            this.f3376m0 = -1;
            this.f3378n0 = -1;
            this.f3380o0 = -1;
            this.f3382p0 = Integer.MIN_VALUE;
            this.f3384q0 = Integer.MIN_VALUE;
            this.f3386r0 = 0.5f;
            this.f3394v0 = new C13245e();
            this.f3396w0 = false;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof C0718b) {
                C0718b c0718b = (C0718b) layoutParams;
                this.f3351a = c0718b.f3351a;
                this.f3353b = c0718b.f3353b;
                this.f3355c = c0718b.f3355c;
                this.f3357d = c0718b.f3357d;
                this.f3359e = c0718b.f3359e;
                this.f3361f = c0718b.f3361f;
                this.f3363g = c0718b.f3363g;
                this.f3365h = c0718b.f3365h;
                this.f3367i = c0718b.f3367i;
                this.f3369j = c0718b.f3369j;
                this.f3371k = c0718b.f3371k;
                this.f3373l = c0718b.f3373l;
                this.f3375m = c0718b.f3375m;
                this.f3377n = c0718b.f3377n;
                this.f3379o = c0718b.f3379o;
                this.f3381p = c0718b.f3381p;
                this.f3383q = c0718b.f3383q;
                this.f3385r = c0718b.f3385r;
                this.f3387s = c0718b.f3387s;
                this.f3389t = c0718b.f3389t;
                this.f3391u = c0718b.f3391u;
                this.f3393v = c0718b.f3393v;
                this.f3395w = c0718b.f3395w;
                this.f3397x = c0718b.f3397x;
                this.f3398y = c0718b.f3398y;
                this.f3399z = c0718b.f3399z;
                this.f3325A = c0718b.f3325A;
                this.f3326B = c0718b.f3326B;
                this.f3327C = c0718b.f3327C;
                this.f3328D = c0718b.f3328D;
                this.f3331G = c0718b.f3331G;
                this.f3332H = c0718b.f3332H;
                this.f3333I = c0718b.f3333I;
                this.f3334J = c0718b.f3334J;
                this.f3335K = c0718b.f3335K;
                this.f3336L = c0718b.f3336L;
                this.f3337M = c0718b.f3337M;
                this.f3338N = c0718b.f3338N;
                this.f3339O = c0718b.f3339O;
                this.f3352a0 = c0718b.f3352a0;
                this.f3354b0 = c0718b.f3354b0;
                this.f3340P = c0718b.f3340P;
                this.f3341Q = c0718b.f3341Q;
                this.f3342R = c0718b.f3342R;
                this.f3344T = c0718b.f3344T;
                this.f3343S = c0718b.f3343S;
                this.f3345U = c0718b.f3345U;
                this.f3346V = c0718b.f3346V;
                this.f3347W = c0718b.f3347W;
                this.f3348X = c0718b.f3348X;
                this.f3349Y = c0718b.f3349Y;
                this.f3350Z = c0718b.f3350Z;
                this.f3360e0 = c0718b.f3360e0;
                this.f3362f0 = c0718b.f3362f0;
                this.f3364g0 = c0718b.f3364g0;
                this.f3366h0 = c0718b.f3366h0;
                this.f3374l0 = c0718b.f3374l0;
                this.f3376m0 = c0718b.f3376m0;
                this.f3378n0 = c0718b.f3378n0;
                this.f3380o0 = c0718b.f3380o0;
                this.f3382p0 = c0718b.f3382p0;
                this.f3384q0 = c0718b.f3384q0;
                this.f3386r0 = c0718b.f3386r0;
                this.f3356c0 = c0718b.f3356c0;
                this.f3358d0 = c0718b.f3358d0;
                this.f3394v0 = c0718b.f3394v0;
                this.f3329E = c0718b.f3329E;
                this.f3330F = c0718b.f3330F;
            }
        }

        public C0718b(int i10, int i11) {
            super(i10, i11);
            this.f3351a = -1;
            this.f3353b = -1;
            this.f3355c = -1.0f;
            this.f3357d = true;
            this.f3359e = -1;
            this.f3361f = -1;
            this.f3363g = -1;
            this.f3365h = -1;
            this.f3367i = -1;
            this.f3369j = -1;
            this.f3371k = -1;
            this.f3373l = -1;
            this.f3375m = -1;
            this.f3377n = -1;
            this.f3379o = -1;
            this.f3381p = -1;
            this.f3383q = 0;
            this.f3385r = LlmConfig.TEMPERATURE_MIN;
            this.f3387s = -1;
            this.f3389t = -1;
            this.f3391u = -1;
            this.f3393v = -1;
            this.f3395w = Integer.MIN_VALUE;
            this.f3397x = Integer.MIN_VALUE;
            this.f3398y = Integer.MIN_VALUE;
            this.f3399z = Integer.MIN_VALUE;
            this.f3325A = Integer.MIN_VALUE;
            this.f3326B = Integer.MIN_VALUE;
            this.f3327C = Integer.MIN_VALUE;
            this.f3328D = 0;
            this.f3329E = true;
            this.f3330F = true;
            this.f3331G = 0.5f;
            this.f3332H = 0.5f;
            this.f3333I = null;
            this.f3334J = LlmConfig.TEMPERATURE_MIN;
            this.f3335K = 1;
            this.f3336L = -1.0f;
            this.f3337M = -1.0f;
            this.f3338N = 0;
            this.f3339O = 0;
            this.f3340P = 0;
            this.f3341Q = 0;
            this.f3342R = 0;
            this.f3343S = 0;
            this.f3344T = 0;
            this.f3345U = 0;
            this.f3346V = 1.0f;
            this.f3347W = 1.0f;
            this.f3348X = -1;
            this.f3349Y = -1;
            this.f3350Z = -1;
            this.f3352a0 = false;
            this.f3354b0 = false;
            this.f3356c0 = null;
            this.f3358d0 = 0;
            this.f3360e0 = true;
            this.f3362f0 = true;
            this.f3364g0 = false;
            this.f3366h0 = false;
            this.f3368i0 = false;
            this.f3370j0 = false;
            this.f3372k0 = false;
            this.f3374l0 = -1;
            this.f3376m0 = -1;
            this.f3378n0 = -1;
            this.f3380o0 = -1;
            this.f3382p0 = Integer.MIN_VALUE;
            this.f3384q0 = Integer.MIN_VALUE;
            this.f3386r0 = 0.5f;
            this.f3394v0 = new C13245e();
            this.f3396w0 = false;
        }
    }
}
