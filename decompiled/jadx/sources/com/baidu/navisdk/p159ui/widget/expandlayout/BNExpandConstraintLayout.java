package com.baidu.navisdk.p159ui.widget.expandlayout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.util.common.C7266h;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20808w;

/* JADX INFO: loaded from: classes3.dex */
public final class BNExpandConstraintLayout extends ConstraintLayout implements IExpandConstraintLayout {
    public static final Companion Companion = new Companion(null);
    public static final int HORIZONTAL = 1;
    public static final int MIN_DISTANCE = 150;
    public static final String TAG = "ExpandConstraintLayout";
    public static final int VERTICAL = 0;
    private Adapter adapter;
    private LinearLayout bottomFixedItemLy;
    private Rect bottomFixedLyBgPaddingRect;
    private GestureDetector detector;
    private int dynamicBg;
    private int dynamicLayoutMoveDownMargin;
    private Rect dynamicLyBgPaddingRect;
    private int fixBg;
    private final InterfaceC20227i horizontalSimpleOnGestureListener$delegate;
    private boolean isDynamicReverse;
    private boolean isFixationOpenStatus;
    private LifecycleOwner lifecycleOwner;
    private ArrayList<View> mBottomItemView;
    private ValueAnimator mCloseAnimator;
    private int mCurOrientation;
    private State mCurState;
    private final HashMap<Integer, ArrayList<AddedViewWrapper>> mDynamicAddedItemList;
    private final ArrayList<View> mDynamicItemAddedDividerList;
    private final ArrayList<View> mDynamicItemRemovedDividerList;
    private final InterfaceC20227i mDynamicLayoutChangeListener$delegate;
    private final HashMap<Integer, ArrayList<View>> mDynamicRemovedItemList;
    private int mDynamicScrollHeight;
    private int mDynamicScrollWidth;
    private View mFixedHeadView;
    private boolean mHasScroll;
    private ArrayList<WeakReference<IExpandLayoutChangeListener>> mLayoutChangeListenerList;
    private IExpandItemOnClickListener mOnClickItemListener;
    private ValueAnimator mOpenAnimator;
    private ArrayList<WeakReference<IExpandLayoutStatusCallback>> mStatusChangeListenerList;
    private View mTopDynamicParentLayout;
    private int mType;
    private int moveDownMargin;
    private final InterfaceC20227i simpleOnGestureListener$delegate;
    private Space space;
    private boolean supportNightMode;
    private LinearLayout topDynamicLayout;

    public static abstract class Adapter implements IExpandConstraintLayout {
        private WeakReference<IExpandConstraintLayout> iExpandConstraintLayout;

        public long getAnimationDuration() {
            return 500L;
        }

        public abstract int getDynamicItemSize();

        public int getItemViewType(int i10) {
            return 0;
        }

        public int getMoreItemPadding(int i10) {
            return 0;
        }

        public abstract ArrayList<View> onCreateBottomFixedView(Context context, ViewGroup viewGroup, View view, boolean z10, int i10);

        public abstract View onCreateDynamicHeadView(Context context, ViewGroup viewGroup, View view, boolean z10, int i10, boolean z11);

        public abstract View onCreateDynamicItemDivider(Context context, ViewGroup viewGroup, View view, boolean z10, int i10);

        public abstract View onCreateDynamicView(Context context, ViewGroup viewGroup, int i10, View view, boolean z10, int i11, int i12);

        public void onOrientationBottomFixedView(Context context, ViewGroup viewGroup, View view, int i10) {
            context.getClass();
            viewGroup.getClass();
        }

        public void onOrientationDynamicDivider(Context context, ViewGroup viewGroup, View view, int i10) {
            context.getClass();
            viewGroup.getClass();
        }

        public void onOrientationDynamicHeadView(Context context, ViewGroup viewGroup, View view, int i10) {
            context.getClass();
            viewGroup.getClass();
        }

        public void onOrientationDynamicView(Context context, ViewGroup viewGroup, View view, int i10, int i11) {
            context.getClass();
            viewGroup.getClass();
        }

        @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandConstraintLayout
        public void onUpdateAllDynamicItem(boolean z10) {
            IExpandConstraintLayout iExpandConstraintLayout;
            WeakReference<IExpandConstraintLayout> weakReference = this.iExpandConstraintLayout;
            if (weakReference == null || (iExpandConstraintLayout = weakReference.get()) == null) {
                return;
            }
            IExpandConstraintLayout.DefaultImpls.onUpdateAllDynamicItem$default(iExpandConstraintLayout, false, 1, null);
        }

        @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandConstraintLayout
        public void onUpdateBottomFixedView() {
            IExpandConstraintLayout iExpandConstraintLayout;
            WeakReference<IExpandConstraintLayout> weakReference = this.iExpandConstraintLayout;
            if (weakReference == null || (iExpandConstraintLayout = weakReference.get()) == null) {
                return;
            }
            iExpandConstraintLayout.onUpdateBottomFixedView();
        }

        @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandConstraintLayout
        public void onUpdateDynamicItem(String str, int i10) {
            IExpandConstraintLayout iExpandConstraintLayout;
            WeakReference<IExpandConstraintLayout> weakReference = this.iExpandConstraintLayout;
            if (weakReference == null || (iExpandConstraintLayout = weakReference.get()) == null) {
                return;
            }
            iExpandConstraintLayout.onUpdateDynamicItem(str, i10);
        }

        public final void setExpandConstraintLayout(IExpandConstraintLayout iExpandConstraintLayout) {
            if (iExpandConstraintLayout == null) {
                this.iExpandConstraintLayout = null;
            } else {
                this.iExpandConstraintLayout = new WeakReference<>(iExpandConstraintLayout);
            }
        }
    }

    public enum State {
        OPEN,
        CLOSE
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNExpandConstraintLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        context.getClass();
        this.mCurState = State.CLOSE;
        this.mBottomItemView = new ArrayList<>();
        this.mDynamicAddedItemList = new HashMap<>(4);
        this.mDynamicItemAddedDividerList = new ArrayList<>(4);
        this.mDynamicRemovedItemList = new HashMap<>(4);
        this.mDynamicItemRemovedDividerList = new ArrayList<>(4);
        this.bottomFixedLyBgPaddingRect = new Rect();
        this.dynamicLyBgPaddingRect = new Rect();
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.mDynamicLayoutChangeListener$delegate = C20228j.m95604b(enumC20229k, new BNExpandConstraintLayout$mDynamicLayoutChangeListener$2(this));
        this.simpleOnGestureListener$delegate = C20228j.m95604b(enumC20229k, new BNExpandConstraintLayout$simpleOnGestureListener$2(this));
        this.horizontalSimpleOnGestureListener$delegate = C20228j.m95604b(enumC20229k, new BNExpandConstraintLayout$horizontalSimpleOnGestureListener$2(this));
        this.detector = new GestureDetector(context, getSimpleOnGestureListener());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNExpandConstraintLayout);
            typedArrayObtainStyledAttributes.getClass();
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_type)) {
                this.mType = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_type, 0);
            }
            LinearLayout linearLayout = null;
            initView$default(this, 0, 1, null);
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.f22283xd7212397)) {
                this.supportNightMode = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.f22283xd7212397, false);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_dynamic_layout_bg)) {
                this.dynamicBg = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_dynamic_layout_bg, 0);
                boolean z10 = this.supportNightMode;
                View view = this.mTopDynamicParentLayout;
                if (z10) {
                    if (view == null) {
                        C15526s.m79949m("mTopDynamicParentLayout");
                        view = null;
                    }
                    C7080b.m37787a(view, this.dynamicBg);
                } else {
                    if (view == null) {
                        C15526s.m79949m("mTopDynamicParentLayout");
                        view = null;
                    }
                    view.setBackgroundResource(this.dynamicBg);
                }
                JarUtils.getResources().getDrawable(this.dynamicBg).getPadding(this.dynamicLyBgPaddingRect);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_bottom_fix_item_bg)) {
                this.fixBg = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_bottom_fix_item_bg, 0);
                boolean z11 = this.supportNightMode;
                LinearLayout linearLayout2 = this.bottomFixedItemLy;
                if (z11) {
                    if (linearLayout2 == null) {
                        C15526s.m79949m("bottomFixedItemLy");
                    } else {
                        linearLayout = linearLayout2;
                    }
                    C7080b.m37787a(linearLayout, this.fixBg);
                } else {
                    if (linearLayout2 == null) {
                        C15526s.m79949m("bottomFixedItemLy");
                    } else {
                        linearLayout = linearLayout2;
                    }
                    linearLayout.setBackgroundResource(this.fixBg);
                }
                JarUtils.getResources().getDrawable(this.fixBg).getPadding(this.bottomFixedLyBgPaddingRect);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_fixation_open_status)) {
                this.isFixationOpenStatus = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_fixation_open_status, false);
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.f22282xfaaa3e2e) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.f22282xfaaa3e2e, 0) : 0;
            this.moveDownMargin = dimensionPixelSize;
            updateMoveMargin(dimensionPixelSize);
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_default_is_open) && typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNExpandConstraintLayout_nsdk_expand_default_is_open, false)) {
                this.mCurState = State.OPEN;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final void addDynamicItemDividerIfNeed(int i10, int i11) {
        BNExpandConstraintLayout bNExpandConstraintLayout;
        View viewOnCreateDynamicItemDivider;
        if (i10 != i11 - 1) {
            View view = (View) C20808w.m97749J(this.mDynamicItemRemovedDividerList);
            Adapter adapter = this.adapter;
            LinearLayout linearLayout = null;
            if (adapter != null) {
                Context context = getContext();
                context.getClass();
                bNExpandConstraintLayout = this;
                viewOnCreateDynamicItemDivider = adapter.onCreateDynamicItemDivider(context, bNExpandConstraintLayout, view, this.supportNightMode, this.mCurOrientation);
            } else {
                bNExpandConstraintLayout = this;
                viewOnCreateDynamicItemDivider = null;
            }
            if (viewOnCreateDynamicItemDivider != null) {
                bNExpandConstraintLayout.mDynamicItemAddedDividerList.add(viewOnCreateDynamicItemDivider);
                LinearLayout linearLayout2 = bNExpandConstraintLayout.topDynamicLayout;
                if (linearLayout2 == null) {
                    C15526s.m79949m("topDynamicLayout");
                } else {
                    linearLayout = linearLayout2;
                }
                linearLayout.addView(viewOnCreateDynamicItemDivider);
            }
        }
    }

    private final void addVerHeadView() {
        BNExpandConstraintLayout bNExpandConstraintLayout;
        View viewOnCreateDynamicHeadView;
        Adapter adapter = this.adapter;
        LinearLayout linearLayout = null;
        if (adapter != null) {
            Context context = getContext();
            context.getClass();
            bNExpandConstraintLayout = this;
            viewOnCreateDynamicHeadView = adapter.onCreateDynamicHeadView(context, bNExpandConstraintLayout, null, this.supportNightMode, this.mCurOrientation, isOpen());
        } else {
            bNExpandConstraintLayout = this;
            viewOnCreateDynamicHeadView = null;
        }
        bNExpandConstraintLayout.mFixedHeadView = viewOnCreateDynamicHeadView;
        if (viewOnCreateDynamicHeadView != null) {
            C7266h.m38094a(viewOnCreateDynamicHeadView);
            LinearLayout linearLayout2 = bNExpandConstraintLayout.topDynamicLayout;
            if (linearLayout2 == null) {
                C15526s.m79949m("topDynamicLayout");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.addView(viewOnCreateDynamicHeadView);
            viewOnCreateDynamicHeadView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BNExpandConstraintLayout.m99659addVerHeadView$lambda5$lambda4(this.f34616a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addVerHeadView$lambda-5$lambda-4, reason: not valid java name */
    public static final void m99659addVerHeadView$lambda5$lambda4(BNExpandConstraintLayout bNExpandConstraintLayout, View view) {
        bNExpandConstraintLayout.getClass();
        if (C7084f.m37826a(TAG)) {
            return;
        }
        IExpandItemOnClickListener iExpandItemOnClickListener = bNExpandConstraintLayout.mOnClickItemListener;
        if (iExpandItemOnClickListener != null) {
            view.getClass();
            if (iExpandItemOnClickListener.onClickTopFixedItem(view)) {
                return;
            }
        }
        if (bNExpandConstraintLayout.mCurState == State.CLOSE) {
            open$default(bNExpandConstraintLayout, false, 1, null);
        } else {
            close$default(bNExpandConstraintLayout, false, 1, null);
        }
    }

    private final void addViewToDynamicAddedItemList(View view, int i10, int i11) {
        ArrayList<AddedViewWrapper> arrayList = this.mDynamicAddedItemList.get(Integer.valueOf(i10));
        if (arrayList == null) {
            arrayList = new ArrayList<>(4);
            this.mDynamicAddedItemList.put(Integer.valueOf(i10), arrayList);
        }
        arrayList.add(new AddedViewWrapper(view, i11));
    }

    private final void cancelAnimation() {
        ValueAnimator valueAnimator = this.mCloseAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.mOpenAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        updateSpaceMarginByState();
    }

    public static /* synthetic */ void close$default(BNExpandConstraintLayout bNExpandConstraintLayout, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        bNExpandConstraintLayout.close(z10);
    }

    private final long getAnimatorDuration() {
        Adapter adapter = this.adapter;
        if (adapter != null) {
            return adapter.getAnimationDuration();
        }
        return 500L;
    }

    private final GestureDetector.OnGestureListener getGestureListener() {
        return this.mType == 0 ? getSimpleOnGestureListener() : getHorizontalSimpleOnGestureListener();
    }

    private final BNExpandConstraintLayout$horizontalSimpleOnGestureListener$2.C72071 getHorizontalSimpleOnGestureListener() {
        return (BNExpandConstraintLayout$horizontalSimpleOnGestureListener$2.C72071) this.horizontalSimpleOnGestureListener$delegate.getValue();
    }

    private final View.OnLayoutChangeListener getMDynamicLayoutChangeListener() {
        return (View.OnLayoutChangeListener) this.mDynamicLayoutChangeListener$delegate.getValue();
    }

    private final BNExpandConstraintLayout$simpleOnGestureListener$2.C72081 getSimpleOnGestureListener() {
        return (BNExpandConstraintLayout$simpleOnGestureListener$2.C72081) this.simpleOnGestureListener$delegate.getValue();
    }

    private final View getViewFromAddedItemList(int i10, String str, int i11) {
        ArrayList<AddedViewWrapper> arrayList;
        if (str != null && str.length() != 0 && (arrayList = this.mDynamicAddedItemList.get(Integer.valueOf(i10))) != null) {
            for (AddedViewWrapper addedViewWrapper : arrayList) {
                if (addedViewWrapper.getIndex() == i11) {
                    return addedViewWrapper.getView();
                }
            }
        }
        return null;
    }

    public static /* synthetic */ void initView$default(BNExpandConstraintLayout bNExpandConstraintLayout, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        bNExpandConstraintLayout.initView(i10);
    }

    private final boolean isAnimating() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.mOpenAnimator;
        return (valueAnimator2 != null && valueAnimator2.isRunning()) || ((valueAnimator = this.mCloseAnimator) != null && valueAnimator.isRunning());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDynamicLayoutChange() {
        ArrayList<WeakReference<IExpandLayoutChangeListener>> arrayList = this.mLayoutChangeListenerList;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                IExpandLayoutChangeListener iExpandLayoutChangeListener = (IExpandLayoutChangeListener) ((WeakReference) it.next()).get();
                if (iExpandLayoutChangeListener != null) {
                    iExpandLayoutChangeListener.onDynamicLayoutChange();
                }
            }
        }
    }

    private final void notifyOnAnimStart4StatusChange(State state) {
        ArrayList<WeakReference<IExpandLayoutStatusCallback>> arrayList = this.mStatusChangeListenerList;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                IExpandLayoutStatusCallback iExpandLayoutStatusCallback = (IExpandLayoutStatusCallback) ((WeakReference) it.next()).get();
                if (iExpandLayoutStatusCallback != null) {
                    iExpandLayoutStatusCallback.onAnimStart4StatusChange(state);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyOnFlingStatusChange(State state) {
        ArrayList<WeakReference<IExpandLayoutStatusCallback>> arrayList = this.mStatusChangeListenerList;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                IExpandLayoutStatusCallback iExpandLayoutStatusCallback = (IExpandLayoutStatusCallback) ((WeakReference) it.next()).get();
                if (iExpandLayoutStatusCallback != null) {
                    iExpandLayoutStatusCallback.onFlingStatusChange(state);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyStatusChange(State state) {
        ArrayList<WeakReference<IExpandLayoutStatusCallback>> arrayList = this.mStatusChangeListenerList;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                IExpandLayoutStatusCallback iExpandLayoutStatusCallback = (IExpandLayoutStatusCallback) ((WeakReference) it.next()).get();
                if (iExpandLayoutStatusCallback != null) {
                    iExpandLayoutStatusCallback.onStatusChange(state);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: onUpdateAllDynamicItem$lambda-21, reason: not valid java name */
    public static final void m99660onUpdateAllDynamicItem$lambda21(BNExpandConstraintLayout bNExpandConstraintLayout, View view) {
        bNExpandConstraintLayout.getClass();
        if (!bNExpandConstraintLayout.isAnimating()) {
            IExpandItemOnClickListener iExpandItemOnClickListener = bNExpandConstraintLayout.mOnClickItemListener;
            if (iExpandItemOnClickListener != null) {
                Object tag = view.getTag();
                iExpandItemOnClickListener.onClickDynamicItem(tag instanceof String ? (String) tag : null, view);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onClick isAnimating:");
            ValueAnimator valueAnimator = bNExpandConstraintLayout.mOpenAnimator;
            sb2.append(valueAnimator != null ? Boolean.valueOf(valueAnimator.isRunning()) : null);
            sb2.append(", ");
            ValueAnimator valueAnimator2 = bNExpandConstraintLayout.mCloseAnimator;
            sb2.append(valueAnimator2 != null ? Boolean.valueOf(valueAnimator2.isRunning()) : null);
            enumC7268i.m38122e(TAG, sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: onUpdateAllDynamicItem$lambda-22, reason: not valid java name */
    public static final void m99661onUpdateAllDynamicItem$lambda22(BNExpandConstraintLayout bNExpandConstraintLayout, View view) {
        bNExpandConstraintLayout.getClass();
        if (!bNExpandConstraintLayout.isAnimating()) {
            IExpandItemOnClickListener iExpandItemOnClickListener = bNExpandConstraintLayout.mOnClickItemListener;
            if (iExpandItemOnClickListener != null) {
                Object tag = view.getTag();
                iExpandItemOnClickListener.onClickDynamicItem(tag instanceof String ? (String) tag : null, view);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onClick isAnimating:");
            ValueAnimator valueAnimator = bNExpandConstraintLayout.mOpenAnimator;
            sb2.append(valueAnimator != null ? Boolean.valueOf(valueAnimator.isRunning()) : null);
            sb2.append(", ");
            ValueAnimator valueAnimator2 = bNExpandConstraintLayout.mCloseAnimator;
            sb2.append(valueAnimator2 != null ? Boolean.valueOf(valueAnimator2.isRunning()) : null);
            enumC7268i.m38122e(TAG, sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: onUpdateAllDynamicItem$lambda-23, reason: not valid java name */
    public static final void m99662onUpdateAllDynamicItem$lambda23(BNExpandConstraintLayout bNExpandConstraintLayout, View view) {
        bNExpandConstraintLayout.getClass();
        if (!bNExpandConstraintLayout.isAnimating()) {
            IExpandItemOnClickListener iExpandItemOnClickListener = bNExpandConstraintLayout.mOnClickItemListener;
            if (iExpandItemOnClickListener != null) {
                Object tag = view.getTag();
                iExpandItemOnClickListener.onClickDynamicItem(tag instanceof String ? (String) tag : null, view);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onClick isAnimating:");
            ValueAnimator valueAnimator = bNExpandConstraintLayout.mOpenAnimator;
            sb2.append(valueAnimator != null ? Boolean.valueOf(valueAnimator.isRunning()) : null);
            sb2.append(", ");
            ValueAnimator valueAnimator2 = bNExpandConstraintLayout.mCloseAnimator;
            sb2.append(valueAnimator2 != null ? Boolean.valueOf(valueAnimator2.isRunning()) : null);
            enumC7268i.m38122e(TAG, sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onUpdateAllDynamicItem$lambda-24, reason: not valid java name */
    public static final void m99663onUpdateAllDynamicItem$lambda24(BNExpandConstraintLayout bNExpandConstraintLayout, View view) {
        bNExpandConstraintLayout.getClass();
        if (C7084f.m37826a(TAG)) {
            return;
        }
        IExpandItemOnClickListener iExpandItemOnClickListener = bNExpandConstraintLayout.mOnClickItemListener;
        if (iExpandItemOnClickListener != null) {
            view.getClass();
            if (iExpandItemOnClickListener.onClickTopFixedItem(view)) {
                return;
            }
        }
        if (bNExpandConstraintLayout.mCurState == State.CLOSE) {
            open$default(bNExpandConstraintLayout, false, 1, null);
        } else {
            close$default(bNExpandConstraintLayout, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onUpdateBottomFixedView$lambda-27, reason: not valid java name */
    public static final void m99664onUpdateBottomFixedView$lambda27(View view, BNExpandConstraintLayout bNExpandConstraintLayout, View view2) {
        IExpandItemOnClickListener iExpandItemOnClickListener;
        view.getClass();
        bNExpandConstraintLayout.getClass();
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        if (str != null) {
            if (C7084f.m37826a(str) || (iExpandItemOnClickListener = bNExpandConstraintLayout.mOnClickItemListener) == null) {
                return;
            }
            iExpandItemOnClickListener.onClickBottomFixedItem(str, view);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setOnClickListener:  tag is null");
        }
    }

    public static /* synthetic */ void open$default(BNExpandConstraintLayout bNExpandConstraintLayout, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        bNExpandConstraintLayout.open(z10);
    }

    private final void recycleDynamicItemDividerView(View view) {
        if (view != null) {
            C7266h.m38094a(view);
            this.mDynamicItemRemovedDividerList.add(view);
        }
    }

    private final void recycleDynamicItemView(View view, int i10) {
        if (view != null) {
            C7266h.m38094a(view);
            view.setTag(null);
            view.setOnClickListener(null);
            ArrayList<View> arrayList = this.mDynamicRemovedItemList.get(Integer.valueOf(i10));
            if (arrayList == null) {
                arrayList = new ArrayList<>(4);
                this.mDynamicRemovedItemList.put(Integer.valueOf(i10), arrayList);
            }
            arrayList.add(view);
        }
    }

    private final View removeLastOrNullFromRemovedItemList(int i10) {
        ArrayList<View> arrayList = this.mDynamicRemovedItemList.get(Integer.valueOf(i10));
        if (arrayList != null) {
            return (View) C20808w.m97749J(arrayList);
        }
        return null;
    }

    private final void topDynamicLayoutAddItem(View view, int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "topDynamicLayoutAddItem: " + i11 + ", " + i10);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LinearLayout linearLayout = null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (i11 > 1) {
                Adapter adapter = this.adapter;
                int moreItemPadding = adapter != null ? adapter.getMoreItemPadding(i10) : 0;
                if (i10 == 2) {
                    marginLayoutParams.leftMargin = moreItemPadding;
                    marginLayoutParams.rightMargin = moreItemPadding;
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.bottomMargin = 0;
                } else {
                    marginLayoutParams.topMargin = moreItemPadding;
                    marginLayoutParams.bottomMargin = moreItemPadding;
                    marginLayoutParams.leftMargin = 0;
                    marginLayoutParams.rightMargin = 0;
                }
            } else {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = 0;
            }
        }
        LinearLayout linearLayout2 = this.topDynamicLayout;
        if (linearLayout2 == null) {
            C15526s.m79949m("topDynamicLayout");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.addView(view);
    }

    private final void updateAnimation() {
        ValueAnimator valueAnimator = this.mCloseAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.mOpenAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimatorOfInt = this.mType == 0 ? ValueAnimator.ofInt(0, -this.mDynamicScrollHeight) : ValueAnimator.ofInt(0, -this.mDynamicScrollWidth);
        this.mCloseAnimator = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(getAnimatorDuration());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.f
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    BNExpandConstraintLayout.m99665updateAnimation$lambda13$lambda12(this.f34614a, valueAnimator3);
                }
            });
            valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout$updateAnimation$3$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    animator.getClass();
                    super.onAnimationCancel(animator);
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(BNExpandConstraintLayout.TAG, "mCloseAnimator: onAnimationCancel:" + this.this$0.mCurState);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    animator.getClass();
                    super.onAnimationEnd(animator);
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(BNExpandConstraintLayout.TAG, "mCloseAnimator: onAnimationEnd:" + this.this$0.mCurState);
                    }
                    if (this.this$0.mCurState == BNExpandConstraintLayout.State.CLOSE) {
                        BNExpandConstraintLayout bNExpandConstraintLayout = this.this$0;
                        bNExpandConstraintLayout.notifyStatusChange(bNExpandConstraintLayout.mCurState);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    animator.getClass();
                    super.onAnimationStart(animator);
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(BNExpandConstraintLayout.TAG, "mCloseAnimator: onAnimationStart:" + this.this$0.mCurState);
                    }
                }
            });
        }
        ValueAnimator valueAnimatorOfInt2 = this.mType == 0 ? ValueAnimator.ofInt(-this.mDynamicScrollHeight, 0) : ValueAnimator.ofInt(-this.mDynamicScrollWidth, 0);
        this.mOpenAnimator = valueAnimatorOfInt2;
        if (valueAnimatorOfInt2 != null) {
            valueAnimatorOfInt2.setDuration(getAnimatorDuration());
            valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.g
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    BNExpandConstraintLayout.m99666updateAnimation$lambda15$lambda14(this.f34615a, valueAnimator3);
                }
            });
            valueAnimatorOfInt2.addListener(new AnimatorListenerAdapter() { // from class: com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout$updateAnimation$4$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    animator.getClass();
                    super.onAnimationCancel(animator);
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(BNExpandConstraintLayout.TAG, "mOpenAnimator: onAnimationCancel:" + this.this$0.mCurState);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    animator.getClass();
                    super.onAnimationEnd(animator);
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(BNExpandConstraintLayout.TAG, "mOpenAnimator: onAnimationEnd:" + this.this$0.mCurState);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    animator.getClass();
                    super.onAnimationStart(animator);
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(BNExpandConstraintLayout.TAG, "mOpenAnimator: onAnimationStart:" + this.this$0.mCurState);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateAnimation$lambda-13$lambda-12, reason: not valid java name */
    public static final void m99665updateAnimation$lambda13$lambda12(BNExpandConstraintLayout bNExpandConstraintLayout, ValueAnimator valueAnimator) {
        bNExpandConstraintLayout.getClass();
        valueAnimator.getClass();
        if (bNExpandConstraintLayout.mCurState == State.CLOSE) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                C3582i.m15514a("null cannot be cast to non-null type kotlin.Int");
                return;
            }
            int iIntValue = ((Integer) animatedValue).intValue();
            if (bNExpandConstraintLayout.mType == 0) {
                bNExpandConstraintLayout.updateSpaceTopMargin(iIntValue);
            } else {
                bNExpandConstraintLayout.updateSpaceLeftMargin(iIntValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateAnimation$lambda-15$lambda-14, reason: not valid java name */
    public static final void m99666updateAnimation$lambda15$lambda14(BNExpandConstraintLayout bNExpandConstraintLayout, ValueAnimator valueAnimator) {
        bNExpandConstraintLayout.getClass();
        valueAnimator.getClass();
        if (bNExpandConstraintLayout.mCurState == State.OPEN) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                C3582i.m15514a("null cannot be cast to non-null type kotlin.Int");
                return;
            }
            int iIntValue = ((Integer) animatedValue).intValue();
            if (bNExpandConstraintLayout.mType == 0) {
                bNExpandConstraintLayout.updateSpaceTopMargin(iIntValue);
            } else {
                bNExpandConstraintLayout.updateSpaceLeftMargin(iIntValue);
            }
        }
    }

    private final void updateDynamicScrollHeight() {
        if (this.isFixationOpenStatus) {
            return;
        }
        Iterator<Map.Entry<Integer, ArrayList<AddedViewWrapper>>> it = this.mDynamicAddedItemList.entrySet().iterator();
        int iViewHeight = 0;
        while (it.hasNext()) {
            Iterator<T> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                iViewHeight += viewHeight(((AddedViewWrapper) it2.next()).getView());
            }
        }
        Iterator<T> it3 = this.mDynamicItemAddedDividerList.iterator();
        while (it3.hasNext()) {
            iViewHeight += viewHeight((View) it3.next());
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "updateDynamicScrollHeight: " + this.mDynamicScrollHeight + ", " + iViewHeight + ", " + this);
            StringBuilder sb2 = new StringBuilder("updateDynamicScrollHeight: ");
            sb2.append(this.mCurState);
            enumC7268i.m38122e(TAG, sb2.toString());
        }
        if (iViewHeight != this.mDynamicScrollHeight) {
            this.mDynamicScrollHeight = iViewHeight;
        }
        cancelAnimation();
        updateSpaceMarginByState();
        updateAnimation();
    }

    private final void updateDynamicScrollWidth() {
        if (this.isFixationOpenStatus) {
            return;
        }
        Iterator<Map.Entry<Integer, ArrayList<AddedViewWrapper>>> it = this.mDynamicAddedItemList.entrySet().iterator();
        int iViewWidth = 0;
        while (it.hasNext()) {
            Iterator<T> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                iViewWidth += viewWidth(((AddedViewWrapper) it2.next()).getView());
            }
        }
        Iterator<T> it3 = this.mDynamicItemAddedDividerList.iterator();
        while (it3.hasNext()) {
            iViewWidth += viewWidth((View) it3.next());
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "updateDynamicScrollWidth: " + this.mDynamicScrollWidth + ", " + iViewWidth);
            StringBuilder sb2 = new StringBuilder("updateDynamicScrollWidth: ");
            sb2.append(this.mCurState);
            enumC7268i.m38122e(TAG, sb2.toString());
        }
        if (iViewWidth != this.mDynamicScrollWidth) {
            this.mDynamicScrollWidth = iViewWidth;
        }
        cancelAnimation();
        updateSpaceMarginByState();
        updateAnimation();
    }

    private final void updateSpaceLeftMargin(int i10) {
        LinearLayout linearLayout = this.topDynamicLayout;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            C15526s.m79949m("topDynamicLayout");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.leftMargin != i10) {
            marginLayoutParams.leftMargin = i10;
            LinearLayout linearLayout3 = this.topDynamicLayout;
            if (linearLayout3 == null) {
                C15526s.m79949m("topDynamicLayout");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.requestLayout();
        }
    }

    private final void updateSpaceMarginByState() {
        int i10;
        if (this.mCurState == State.CLOSE) {
            i10 = -(this.mType == 0 ? this.mDynamicScrollHeight : this.mDynamicScrollWidth);
        } else {
            i10 = 0;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "updateSpaceMarginByState: margin = " + i10 + ", mType = " + this.mType);
        }
        if (this.mType == 0) {
            updateSpaceTopMargin(i10);
        } else {
            updateSpaceLeftMargin(i10);
        }
    }

    private final void updateSpaceTopMargin(int i10) {
        LinearLayout linearLayout = this.topDynamicLayout;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            C15526s.m79949m("topDynamicLayout");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.bottomMargin != i10) {
            marginLayoutParams.bottomMargin = i10;
            LinearLayout linearLayout3 = this.topDynamicLayout;
            if (linearLayout3 == null) {
                C15526s.m79949m("topDynamicLayout");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.requestLayout();
        }
    }

    private final int viewHeight(View view) {
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }
        return 0;
    }

    private final int viewWidth(View view) {
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        }
        return 0;
    }

    public final void attachAdapter(Adapter adapter, int i10) {
        if (C15526s.m79938b(this.adapter, adapter)) {
            return;
        }
        this.mCurOrientation = i10;
        this.adapter = adapter;
        if (adapter != null) {
            adapter.setExpandConstraintLayout(this);
        }
        LinearLayout linearLayout = this.topDynamicLayout;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            C15526s.m79949m("topDynamicLayout");
            linearLayout = null;
        }
        if (linearLayout.getChildCount() > 0) {
            LinearLayout linearLayout3 = this.topDynamicLayout;
            if (linearLayout3 == null) {
                C15526s.m79949m("topDynamicLayout");
                linearLayout3 = null;
            }
            linearLayout3.removeAllViews();
        }
        LinearLayout linearLayout4 = this.bottomFixedItemLy;
        if (linearLayout4 == null) {
            C15526s.m79949m("bottomFixedItemLy");
            linearLayout4 = null;
        }
        if (linearLayout4.getChildCount() > 0) {
            LinearLayout linearLayout5 = this.bottomFixedItemLy;
            if (linearLayout5 == null) {
                C15526s.m79949m("bottomFixedItemLy");
            } else {
                linearLayout2 = linearLayout5;
            }
            linearLayout2.removeAllViews();
        }
        for (Map.Entry<Integer, ArrayList<AddedViewWrapper>> entry : this.mDynamicAddedItemList.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Iterator<T> it = entry.getValue().iterator();
            while (it.hasNext()) {
                recycleDynamicItemView(((AddedViewWrapper) it.next()).getView(), iIntValue);
            }
        }
        Iterator<T> it2 = this.mDynamicItemAddedDividerList.iterator();
        while (it2.hasNext()) {
            recycleDynamicItemDividerView((View) it2.next());
        }
        this.mDynamicAddedItemList.clear();
        this.mDynamicItemAddedDividerList.clear();
        if (i10 == 1) {
            addVerHeadView();
        }
    }

    public final void close(boolean z10) {
        ValueAnimator valueAnimator;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "close: " + this.mCurState + ", " + z10 + ',' + this.isFixationOpenStatus);
        }
        if (this.isFixationOpenStatus) {
            return;
        }
        State state = this.mCurState;
        State state2 = State.CLOSE;
        if (state == state2) {
            return;
        }
        this.mCurState = state2;
        ValueAnimator valueAnimator2 = this.mOpenAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        notifyOnAnimStart4StatusChange(this.mCurState);
        if (z10 && (valueAnimator = this.mCloseAnimator) != null) {
            valueAnimator.start();
        } else {
            updateSpaceMarginByState();
            notifyStatusChange(this.mCurState);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.isFixationOpenStatus && motionEvent != null) {
            this.detector.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final Rect getBottomFixedLyBgPaddingRect() {
        return this.bottomFixedLyBgPaddingRect;
    }

    public final State getCurState() {
        return this.mCurState;
    }

    public final int getFixedViewBottomMargin(String str, int i10) {
        View next;
        Object tag;
        LinearLayout linearLayout;
        str.getClass();
        ListIterator<View> listIterator = this.mBottomItemView.listIterator();
        listIterator.getClass();
        do {
            if (!listIterator.hasNext()) {
                return 0;
            }
            next = listIterator.next();
            tag = next.getTag();
            linearLayout = null;
        } while (!C15526s.m79938b(str, tag instanceof String ? (String) tag : null));
        next.getBottom();
        LinearLayout linearLayout2 = this.bottomFixedItemLy;
        if (linearLayout2 == null) {
            C15526s.m79949m("bottomFixedItemLy");
        } else {
            linearLayout = linearLayout2;
        }
        int height = linearLayout.getHeight() - next.getBottom();
        Adapter adapter = this.adapter;
        return height - (adapter != null ? adapter.getMoreItemPadding(i10) : 0);
    }

    public final int getFixedViewLeftMargin(String str, int i10) {
        View next;
        Object tag;
        str.getClass();
        ListIterator<View> listIterator = this.mBottomItemView.listIterator();
        listIterator.getClass();
        do {
            if (!listIterator.hasNext()) {
                return 0;
            }
            next = listIterator.next();
            tag = next.getTag();
        } while (!C15526s.m79938b(str, tag instanceof String ? (String) tag : null));
        next.getBottom();
        int left = next.getLeft();
        Adapter adapter = this.adapter;
        return left - (adapter != null ? adapter.getMoreItemPadding(i10) : 0);
    }

    public final View getItemView(String str) {
        str.getClass();
        Iterator<Map.Entry<Integer, ArrayList<AddedViewWrapper>>> it = this.mDynamicAddedItemList.entrySet().iterator();
        while (it.hasNext()) {
            for (AddedViewWrapper addedViewWrapper : it.next().getValue()) {
                View view = addedViewWrapper.getView();
                Object tag = view != null ? view.getTag() : null;
                if (C15526s.m79938b(str, tag instanceof String ? (String) tag : null)) {
                    return addedViewWrapper.getView();
                }
            }
        }
        return null;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final int getMType() {
        return this.mType;
    }

    public final int getMoveDownMargin() {
        return this.moveDownMargin;
    }

    public final int getViewXForParentView(String str, int i10) {
        str.getClass();
        Iterator<Map.Entry<Integer, ArrayList<AddedViewWrapper>>> it = this.mDynamicAddedItemList.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                return 0;
            }
            for (AddedViewWrapper addedViewWrapper : it.next().getValue()) {
                View view = addedViewWrapper.getView();
                Space space = null;
                Object tag = view != null ? view.getTag() : null;
                if (C15526s.m79938b(str, tag instanceof String ? (String) tag : null)) {
                    Space space2 = this.space;
                    if (space2 == null) {
                        C15526s.m79949m("space");
                    } else {
                        space = space2;
                    }
                    int right = space.getRight();
                    View view2 = addedViewWrapper.getView();
                    int left = right + (view2 != null ? view2.getLeft() : 0);
                    Adapter adapter = this.adapter;
                    return left - (adapter != null ? adapter.getMoreItemPadding(i10) : 0);
                }
            }
        }
    }

    public final int getViewYForParentView(String str) {
        str.getClass();
        Iterator<Map.Entry<Integer, ArrayList<AddedViewWrapper>>> it = this.mDynamicAddedItemList.entrySet().iterator();
        loop0: while (it.hasNext()) {
            for (AddedViewWrapper addedViewWrapper : it.next().getValue()) {
                View view = addedViewWrapper.getView();
                Object tag = view != null ? view.getTag() : null;
                if (C15526s.m79938b(str, tag instanceof String ? (String) tag : null)) {
                    View view2 = addedViewWrapper.getView();
                    if (view2 == null) {
                        break loop0;
                    }
                    return view2.getTop();
                }
            }
        }
        return 0;
    }

    public final void initView(int i10) {
        if (i10 == 1) {
            removeAllViews();
            LayoutInflater.from(getContext()).inflate(C4662R.layout.bn_layout_expand_constraint_layout, (ViewGroup) this, true);
            View viewFindViewById = findViewById(C4662R.id.bn_expand_bottom_fix_item_ly);
            viewFindViewById.getClass();
            this.bottomFixedItemLy = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = findViewById(C4662R.id.bn_expand_bottom_fix_item_ly_space);
            viewFindViewById2.getClass();
            this.space = (Space) viewFindViewById2;
            View viewFindViewById3 = findViewById(C4662R.id.bn_expend_top_dynamic_ly);
            viewFindViewById3.getClass();
            this.topDynamicLayout = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = findViewById(C4662R.id.bn_expend_top_dynamic_parent);
            viewFindViewById4.getClass();
            this.mTopDynamicParentLayout = viewFindViewById4;
        } else {
            removeAllViews();
            LayoutInflater.from(getContext()).inflate(C4662R.layout.bn_layout_expand_horizontal_constraint_layout, (ViewGroup) this, true);
            View viewFindViewById5 = findViewById(C4662R.id.bn_expand_bottom_fix_item_ly);
            viewFindViewById5.getClass();
            this.bottomFixedItemLy = (LinearLayout) viewFindViewById5;
            View viewFindViewById6 = findViewById(C4662R.id.bn_expand_bottom_fix_item_ly_space);
            viewFindViewById6.getClass();
            this.space = (Space) viewFindViewById6;
            View viewFindViewById7 = findViewById(C4662R.id.bn_expend_top_dynamic_ly);
            viewFindViewById7.getClass();
            this.topDynamicLayout = (LinearLayout) viewFindViewById7;
            View viewFindViewById8 = findViewById(C4662R.id.bn_expend_top_dynamic_parent);
            viewFindViewById8.getClass();
            this.mTopDynamicParentLayout = viewFindViewById8;
        }
        View view = this.mTopDynamicParentLayout;
        LinearLayout linearLayout = null;
        if (view == null) {
            C15526s.m79949m("mTopDynamicParentLayout");
            view = null;
        }
        C7080b.m37787a(view, this.dynamicBg);
        LinearLayout linearLayout2 = this.bottomFixedItemLy;
        if (linearLayout2 == null) {
            C15526s.m79949m("bottomFixedItemLy");
        } else {
            linearLayout = linearLayout2;
        }
        C7080b.m37787a(linearLayout, this.fixBg);
        this.detector = new GestureDetector(getContext(), getGestureListener());
    }

    public final boolean isDynamicReverse() {
        return this.isDynamicReverse;
    }

    public final boolean isOpen() {
        return this.mCurState == State.OPEN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LinearLayout linearLayout = this.topDynamicLayout;
        if (linearLayout == null) {
            C15526s.m79949m("topDynamicLayout");
            linearLayout = null;
        }
        linearLayout.addOnLayoutChangeListener(getMDynamicLayoutChangeListener());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LinearLayout linearLayout = this.topDynamicLayout;
        if (linearLayout == null) {
            C15526s.m79949m("topDynamicLayout");
            linearLayout = null;
        }
        linearLayout.removeOnLayoutChangeListener(getMDynamicLayoutChangeListener());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.isFixationOpenStatus) {
            if (motionEvent != null && motionEvent.getAction() == 0) {
                this.mHasScroll = false;
            } else if (motionEvent != null && this.mHasScroll && motionEvent.getAction() == 1) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void onOrientationChange(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onOrientation:" + this.mCurOrientation + " -> " + i10);
        }
        this.mCurOrientation = i10;
        cancelAnimation();
        int i11 = this.mCurOrientation;
        this.mType = i11 == 2 ? 1 : 0;
        initView(i11);
        updateMoveMargin(this.moveDownMargin);
        onUpdateBottomFixedView();
        if (i10 == 1) {
            addVerHeadView();
        }
        onUpdateAllDynamicItem(true);
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandConstraintLayout
    public void onUpdateAllDynamicItem(boolean z10) {
        View viewOnCreateDynamicView;
        View viewOnCreateDynamicHeadView;
        View viewOnCreateDynamicView2;
        View viewOnCreateDynamicView3;
        cancelAnimation();
        Adapter adapter = this.adapter;
        int dynamicItemSize = adapter != null ? adapter.getDynamicItemSize() : 0;
        int size = this.mDynamicAddedItemList.size();
        View view = this.mTopDynamicParentLayout;
        LinearLayout linearLayout = null;
        if (view == null) {
            C15526s.m79949m("mTopDynamicParentLayout");
            view = null;
        }
        view.setVisibility(dynamicItemSize == 0 ? 8 : 0);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "refreshAllItem: " + dynamicItemSize + ',' + size);
        }
        for (Map.Entry<Integer, ArrayList<AddedViewWrapper>> entry : this.mDynamicAddedItemList.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Iterator<T> it = entry.getValue().iterator();
            while (it.hasNext()) {
                recycleDynamicItemView(((AddedViewWrapper) it.next()).getView(), iIntValue);
            }
        }
        Iterator<T> it2 = this.mDynamicItemAddedDividerList.iterator();
        while (it2.hasNext()) {
            recycleDynamicItemDividerView((View) it2.next());
        }
        this.mDynamicAddedItemList.clear();
        this.mDynamicItemAddedDividerList.clear();
        int i10 = this.mType;
        View viewRemoveLastOrNullFromRemovedItemList = null;
        if (i10 == 0) {
            for (int i11 = 0; i11 < dynamicItemSize; i11++) {
                Adapter adapter2 = this.adapter;
                int itemViewType = adapter2 != null ? adapter2.getItemViewType(i11) : 0;
                if (!z10) {
                    viewRemoveLastOrNullFromRemovedItemList = removeLastOrNullFromRemovedItemList(itemViewType);
                }
                Adapter adapter3 = this.adapter;
                if (adapter3 != null) {
                    Context context = getContext();
                    context.getClass();
                    viewOnCreateDynamicView3 = adapter3.onCreateDynamicView(context, this, i11, viewRemoveLastOrNullFromRemovedItemList, this.supportNightMode, this.mCurOrientation, itemViewType);
                } else {
                    viewOnCreateDynamicView3 = null;
                }
                if (viewOnCreateDynamicView3 != null) {
                    addViewToDynamicAddedItemList(viewOnCreateDynamicView3, itemViewType, i11);
                    topDynamicLayoutAddItem(viewOnCreateDynamicView3, 1, dynamicItemSize);
                    viewOnCreateDynamicView3.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            BNExpandConstraintLayout.m99660onUpdateAllDynamicItem$lambda21(this.f34608a, view2);
                        }
                    });
                    addDynamicItemDividerIfNeed(i11, dynamicItemSize);
                }
            }
            updateDynamicScrollHeight();
            return;
        }
        if (i10 == 1) {
            if (this.isDynamicReverse) {
                for (int i12 = dynamicItemSize - 1; -1 < i12; i12--) {
                    Adapter adapter4 = this.adapter;
                    int itemViewType2 = adapter4 != null ? adapter4.getItemViewType(i12) : 0;
                    Adapter adapter5 = this.adapter;
                    if (adapter5 != null) {
                        Context context2 = getContext();
                        context2.getClass();
                        viewOnCreateDynamicView2 = adapter5.onCreateDynamicView(context2, this, i12, null, this.supportNightMode, this.mCurOrientation, itemViewType2);
                    } else {
                        viewOnCreateDynamicView2 = null;
                    }
                    if (viewOnCreateDynamicView2 != null) {
                        addViewToDynamicAddedItemList(viewOnCreateDynamicView2, itemViewType2, i12);
                        addDynamicItemDividerIfNeed(i12, dynamicItemSize);
                        topDynamicLayoutAddItem(viewOnCreateDynamicView2, 2, dynamicItemSize);
                        viewOnCreateDynamicView2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                BNExpandConstraintLayout.m99661onUpdateAllDynamicItem$lambda22(this.f34609a, view2);
                            }
                        });
                    }
                }
            } else {
                for (int i13 = 0; i13 < dynamicItemSize; i13++) {
                    Adapter adapter6 = this.adapter;
                    int itemViewType3 = adapter6 != null ? adapter6.getItemViewType(i13) : 0;
                    Adapter adapter7 = this.adapter;
                    if (adapter7 != null) {
                        Context context3 = getContext();
                        context3.getClass();
                        viewOnCreateDynamicView = adapter7.onCreateDynamicView(context3, this, i13, null, this.supportNightMode, this.mCurOrientation, itemViewType3);
                    } else {
                        viewOnCreateDynamicView = null;
                    }
                    if (viewOnCreateDynamicView != null) {
                        addViewToDynamicAddedItemList(viewOnCreateDynamicView, itemViewType3, i13);
                        topDynamicLayoutAddItem(viewOnCreateDynamicView, 2, dynamicItemSize);
                        viewOnCreateDynamicView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.c
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                BNExpandConstraintLayout.m99662onUpdateAllDynamicItem$lambda23(this.f34610a, view2);
                            }
                        });
                        addDynamicItemDividerIfNeed(i13, dynamicItemSize);
                    }
                }
            }
            C7266h.m38094a(this.mFixedHeadView);
            Adapter adapter8 = this.adapter;
            if (adapter8 != null) {
                Context context4 = getContext();
                context4.getClass();
                viewOnCreateDynamicHeadView = adapter8.onCreateDynamicHeadView(context4, this, null, this.supportNightMode, this.mCurOrientation, isOpen());
            } else {
                viewOnCreateDynamicHeadView = null;
            }
            this.mFixedHeadView = viewOnCreateDynamicHeadView;
            if (viewOnCreateDynamicHeadView != null) {
                viewOnCreateDynamicHeadView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BNExpandConstraintLayout.m99663onUpdateAllDynamicItem$lambda24(this.f34611a, view2);
                    }
                });
                LinearLayout linearLayout2 = this.topDynamicLayout;
                if (linearLayout2 == null) {
                    C15526s.m79949m("topDynamicLayout");
                } else {
                    linearLayout = linearLayout2;
                }
                linearLayout.addView(this.mFixedHeadView);
            }
            updateDynamicScrollWidth();
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandConstraintLayout
    public void onUpdateBottomFixedView() {
        BNExpandConstraintLayout bNExpandConstraintLayout;
        ArrayList<View> arrayListOnCreateBottomFixedView;
        cancelAnimation();
        Adapter adapter = this.adapter;
        if (adapter != null) {
            Context context = getContext();
            context.getClass();
            bNExpandConstraintLayout = this;
            arrayListOnCreateBottomFixedView = adapter.onCreateBottomFixedView(context, bNExpandConstraintLayout, null, this.supportNightMode, this.mCurOrientation);
        } else {
            bNExpandConstraintLayout = this;
            arrayListOnCreateBottomFixedView = null;
        }
        arrayListOnCreateBottomFixedView.getClass();
        bNExpandConstraintLayout.mBottomItemView = arrayListOnCreateBottomFixedView;
        LinearLayout linearLayout = bNExpandConstraintLayout.bottomFixedItemLy;
        if (linearLayout == null) {
            C15526s.m79949m("bottomFixedItemLy");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        for (final View view : bNExpandConstraintLayout.mBottomItemView) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BNExpandConstraintLayout.m99664onUpdateBottomFixedView$lambda27(view, this, view2);
                }
            });
            LinearLayout linearLayout2 = bNExpandConstraintLayout.bottomFixedItemLy;
            if (linearLayout2 == null) {
                C15526s.m79949m("bottomFixedItemLy");
                linearLayout2 = null;
            }
            linearLayout2.addView(view);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandConstraintLayout
    public void onUpdateDynamicItem(String str, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "refreshDynamicItem:" + str + ',' + i10 + ' ');
        }
        Adapter adapter = this.adapter;
        int itemViewType = adapter != null ? adapter.getItemViewType(i10) : 0;
        View viewFromAddedItemList = getViewFromAddedItemList(itemViewType, str, i10);
        if (viewFromAddedItemList != null) {
            Adapter adapter2 = this.adapter;
            if (adapter2 != null) {
                Context context = getContext();
                context.getClass();
                adapter2.onCreateDynamicView(context, this, i10, viewFromAddedItemList, this.supportNightMode, this.mCurOrientation, itemViewType);
                return;
            }
            return;
        }
        if (enumC7268i.m38117c()) {
            enumC7268i.m38108a("refreshDynamicItem, viewTag:tag:" + str + ',' + i10, new Exception());
        }
    }

    public final void open(boolean z10) {
        ValueAnimator valueAnimator;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "open: " + this.mCurState + ", " + z10 + ',' + this.isFixationOpenStatus);
        }
        if (this.isFixationOpenStatus) {
            return;
        }
        State state = this.mCurState;
        State state2 = State.OPEN;
        if (state == state2) {
            return;
        }
        this.mCurState = state2;
        ValueAnimator valueAnimator2 = this.mCloseAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        notifyOnAnimStart4StatusChange(this.mCurState);
        if (!z10 || (valueAnimator = this.mOpenAnimator) == null) {
            updateSpaceMarginByState();
        } else {
            valueAnimator.start();
        }
        notifyStatusChange(this.mCurState);
    }

    public final void setBottomFixedLayoutBg(int i10) {
        boolean z10 = this.supportNightMode;
        LinearLayout linearLayout = this.bottomFixedItemLy;
        if (z10) {
            if (linearLayout == null) {
                C15526s.m79949m("bottomFixedItemLy");
                linearLayout = null;
            }
            C7080b.m37787a(linearLayout, i10);
            return;
        }
        if (linearLayout == null) {
            C15526s.m79949m("bottomFixedItemLy");
            linearLayout = null;
        }
        linearLayout.setBackgroundResource(i10);
    }

    public final void setDynamicLayoutBg(int i10) {
        boolean z10 = this.supportNightMode;
        View view = this.mTopDynamicParentLayout;
        if (z10) {
            if (view == null) {
                C15526s.m79949m("mTopDynamicParentLayout");
                view = null;
            }
            C7080b.m37787a(view, i10);
            return;
        }
        if (view == null) {
            C15526s.m79949m("mTopDynamicParentLayout");
            view = null;
        }
        view.setBackgroundResource(i10);
    }

    public final void setDynamicReverse(boolean z10) {
        this.isDynamicReverse = z10;
    }

    public final void setFixedViewIcon(int i10) {
        if (i10 != 0) {
            View view = this.mFixedHeadView;
            if (view instanceof ImageView) {
                if (this.supportNightMode) {
                    C7080b.m37789a((ImageView) view, i10);
                } else {
                    ((ImageView) view).setImageResource(i10);
                }
            }
        }
    }

    public final void setLayoutChangeCallback(IExpandLayoutChangeListener iExpandLayoutChangeListener) {
        if (iExpandLayoutChangeListener != null) {
            if (this.mLayoutChangeListenerList == null) {
                this.mLayoutChangeListenerList = new ArrayList<>(2);
            }
            ArrayList<WeakReference<IExpandLayoutChangeListener>> arrayList = this.mLayoutChangeListenerList;
            if (arrayList != null) {
                arrayList.add(new WeakReference<>(iExpandLayoutChangeListener));
            }
        }
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.lifecycleOwner = lifecycleOwner;
    }

    public final void setMType(int i10) {
        this.mType = i10;
    }

    public final void setMoveDownMargin(int i10) {
        this.moveDownMargin = i10;
    }

    public final void setOnClickItemListener(IExpandItemOnClickListener iExpandItemOnClickListener) {
        iExpandItemOnClickListener.getClass();
        this.mOnClickItemListener = iExpandItemOnClickListener;
    }

    public final void setStatusChangeCallback(IExpandLayoutStatusCallback iExpandLayoutStatusCallback) {
        if (iExpandLayoutStatusCallback != null) {
            if (this.mStatusChangeListenerList == null) {
                this.mStatusChangeListenerList = new ArrayList<>(2);
            }
            ArrayList<WeakReference<IExpandLayoutStatusCallback>> arrayList = this.mStatusChangeListenerList;
            if (arrayList != null) {
                arrayList.add(new WeakReference<>(iExpandLayoutStatusCallback));
            }
            iExpandLayoutStatusCallback.onStatusChange(this.mCurState);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (this.isFixationOpenStatus || i10 == 0) {
            return;
        }
        close(false);
    }

    public final void updateMoveMargin(int i10) {
        int i11 = this.mType;
        Rect rect = this.dynamicLyBgPaddingRect;
        LinearLayout linearLayout = null;
        if (i11 == 0) {
            int i12 = rect.bottom + i10 + this.bottomFixedLyBgPaddingRect.top;
            this.dynamicLayoutMoveDownMargin = i12;
            if (i12 <= 0 || this.isFixationOpenStatus) {
                return;
            }
            Space space = this.space;
            if (space == null) {
                C15526s.m79949m("space");
                space = null;
            }
            ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.dynamicLayoutMoveDownMargin;
            LinearLayout linearLayout2 = this.topDynamicLayout;
            if (linearLayout2 == null) {
                C15526s.m79949m("topDynamicLayout");
                linearLayout2 = null;
            }
            LinearLayout linearLayout3 = this.topDynamicLayout;
            if (linearLayout3 == null) {
                C15526s.m79949m("topDynamicLayout");
                linearLayout3 = null;
            }
            int paddingLeft = linearLayout3.getPaddingLeft();
            LinearLayout linearLayout4 = this.topDynamicLayout;
            if (linearLayout4 == null) {
                C15526s.m79949m("topDynamicLayout");
                linearLayout4 = null;
            }
            int paddingTop = linearLayout4.getPaddingTop();
            LinearLayout linearLayout5 = this.topDynamicLayout;
            if (linearLayout5 == null) {
                C15526s.m79949m("topDynamicLayout");
            } else {
                linearLayout = linearLayout5;
            }
            linearLayout2.setPadding(paddingLeft, paddingTop, linearLayout.getPaddingRight(), i10);
            return;
        }
        int i13 = rect.left + i10 + this.bottomFixedLyBgPaddingRect.right;
        this.dynamicLayoutMoveDownMargin = i13;
        if (i13 <= 0 || this.isFixationOpenStatus) {
            return;
        }
        Space space2 = this.space;
        if (space2 == null) {
            C15526s.m79949m("space");
            space2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = space2.getLayoutParams();
        if (layoutParams2 == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = this.dynamicLayoutMoveDownMargin;
        LinearLayout linearLayout6 = this.topDynamicLayout;
        if (linearLayout6 == null) {
            C15526s.m79949m("topDynamicLayout");
            linearLayout6 = null;
        }
        LinearLayout linearLayout7 = this.topDynamicLayout;
        if (linearLayout7 == null) {
            C15526s.m79949m("topDynamicLayout");
            linearLayout7 = null;
        }
        int paddingTop2 = linearLayout7.getPaddingTop();
        LinearLayout linearLayout8 = this.topDynamicLayout;
        if (linearLayout8 == null) {
            C15526s.m79949m("topDynamicLayout");
            linearLayout8 = null;
        }
        int paddingRight = linearLayout8.getPaddingRight();
        LinearLayout linearLayout9 = this.topDynamicLayout;
        if (linearLayout9 == null) {
            C15526s.m79949m("topDynamicLayout");
        } else {
            linearLayout = linearLayout9;
        }
        linearLayout6.setPadding(i10, paddingTop2, paddingRight, linearLayout.getPaddingBottom());
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    public static final class AddedViewWrapper {
        private int index;
        private View view;

        public /* synthetic */ AddedViewWrapper(View view, int i10, int i11, C15509j c15509j) {
            this(view, (i11 & 2) != 0 ? -1 : i10);
        }

        public static /* synthetic */ AddedViewWrapper copy$default(AddedViewWrapper addedViewWrapper, View view, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                view = addedViewWrapper.view;
            }
            if ((i11 & 2) != 0) {
                i10 = addedViewWrapper.index;
            }
            return addedViewWrapper.copy(view, i10);
        }

        public final View component1() {
            return this.view;
        }

        public final int component2() {
            return this.index;
        }

        public final AddedViewWrapper copy(View view, int i10) {
            return new AddedViewWrapper(view, i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AddedViewWrapper)) {
                return false;
            }
            AddedViewWrapper addedViewWrapper = (AddedViewWrapper) obj;
            return C15526s.m79938b(this.view, addedViewWrapper.view) && this.index == addedViewWrapper.index;
        }

        public final int getIndex() {
            return this.index;
        }

        public final View getView() {
            return this.view;
        }

        public int hashCode() {
            View view = this.view;
            return ((view == null ? 0 : view.hashCode()) * 31) + Integer.hashCode(this.index);
        }

        public final void setIndex(int i10) {
            this.index = i10;
        }

        public final void setView(View view) {
            this.view = view;
        }

        public String toString() {
            return "AddedViewWrapper(view=" + this.view + ", index=" + this.index + ')';
        }

        public AddedViewWrapper(View view, int i10) {
            this.view = view;
            this.index = i10;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNExpandConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        context.getClass();
    }

    public /* synthetic */ BNExpandConstraintLayout(Context context, AttributeSet attributeSet, int i10, int i11, int i12, C15509j c15509j) {
        this(context, attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNExpandConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }
}
