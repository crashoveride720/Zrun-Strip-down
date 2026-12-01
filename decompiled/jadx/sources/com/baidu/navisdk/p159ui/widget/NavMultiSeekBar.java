package com.baidu.navisdk.p159ui.widget;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p402j1.C14715a;
import p470m1.C15846a;

/* JADX INFO: loaded from: classes3.dex */
public class NavMultiSeekBar extends View {
    private static final int mTrackHeight = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_2dp);

    /* JADX INFO: renamed from: a */
    private final TypedArray f34600a;
    private int defRangeColor;
    private Drawable defRangeDrawable;
    private int defThumbColor;
    private Drawable defThumbDrawable;
    LinkedList<Thumb> exactTouched;
    private AccessibilityNodeProvider mAccessibilityNodeProvider;
    private final List<Thumb> mDraggingThumbs;
    private boolean mDrawThumbsApart;
    private int mKeyProgressIncrement;
    int mMaxHeight;
    int mMaxWidth;
    int mMinHeight;
    int mMinWidth;
    boolean mMirrorForRtl;
    private OnThumbValueChangeListener mOnThumbValueChangeListener;
    private int mScaleMax;
    private int mScaleMin;
    private int mScaledTouchSlop;
    private int mStep;
    private int mStepsThumbsApart;
    private final LinkedList<Thumb> mThumbs;
    private float mTouchDownX;
    private Drawable mTrack;

    public interface OnThumbValueChangeListener {
        void onValueChanged(NavMultiSeekBar navMultiSeekBar, Thumb thumb, int i10, int i11);
    }

    public static class SimpleChangeListener implements OnThumbValueChangeListener {
        @Override // com.baidu.navisdk.ui.widget.NavMultiSeekBar.OnThumbValueChangeListener
        public void onValueChanged(NavMultiSeekBar navMultiSeekBar, Thumb thumb, int i10, int i11) {
        }
    }

    public class Thumb {
        int max;
        int min;
        Drawable range;
        Drawable thumb;
        int thumbOffset;
        int value;
        String tag = "thumb";
        private boolean isInvisible = false;
        private boolean isEnabled = true;

        public Thumb() {
            this.min = NavMultiSeekBar.this.mScaleMin;
            int i10 = NavMultiSeekBar.this.mScaleMax;
            this.max = i10;
            this.value = i10;
        }

        public int getMax() {
            return this.max;
        }

        public int getMin() {
            return this.min;
        }

        public int getPossibleMax() {
            return this.max - (((NavMultiSeekBar.this.mThumbs.size() - 1) - NavMultiSeekBar.this.mThumbs.indexOf(this)) * NavMultiSeekBar.this.mStepsThumbsApart);
        }

        public int getPossibleMin() {
            return this.min + (NavMultiSeekBar.this.mThumbs.indexOf(this) * NavMultiSeekBar.this.mStepsThumbsApart);
        }

        public Drawable getRange() {
            return this.range;
        }

        public String getTag() {
            return this.tag;
        }

        public Drawable getThumb() {
            return this.thumb;
        }

        public int getThumbOffset() {
            return this.thumbOffset;
        }

        public int getValue() {
            return this.value;
        }

        public boolean isEnabled() {
            return !isInvisibleThumb() && this.isEnabled;
        }

        public boolean isInvisibleThumb() {
            return this.isInvisible;
        }

        public Thumb setEnabled(boolean z10) {
            this.isEnabled = z10;
            if (getThumb() != null) {
                if (isEnabled()) {
                    getThumb().setState(new int[]{R.attr.state_enabled});
                    return this;
                }
                getThumb().setState(new int[]{-16842910});
            }
            return this;
        }

        public void setInvisibleThumb(boolean z10) {
            this.isInvisible = z10;
        }

        public Thumb setMax(int i10) {
            int i11 = this.min;
            if (i10 < i11) {
                i10 = i11;
            }
            if (i10 > NavMultiSeekBar.this.mScaleMax) {
                i10 = NavMultiSeekBar.this.mScaleMax;
            }
            if (this.max != i10) {
                this.max = i10;
                if (this.value > i10) {
                    this.value = i10;
                    NavMultiSeekBar.this.invalidate();
                }
            }
            return this;
        }

        public Thumb setMin(int i10) {
            int i11 = this.max;
            if (i10 > i11) {
                i10 = i11;
            }
            if (i10 < NavMultiSeekBar.this.mScaleMin) {
                i10 = NavMultiSeekBar.this.mScaleMin;
            }
            if (this.min != i10) {
                this.min = i10;
                if (this.value < i10) {
                    this.value = i10;
                    NavMultiSeekBar.this.invalidate();
                }
            }
            return this;
        }

        public final Thumb setRange(Drawable drawable) {
            this.range = drawable;
            return this;
        }

        public Thumb setTag(String str) {
            this.tag = str;
            return this;
        }

        public Thumb setThumb(Drawable drawable) {
            this.thumb = drawable;
            return this;
        }

        public Thumb setThumbOffset(int i10) {
            this.thumbOffset = i10;
            return this;
        }

        public Thumb setValue(int i10) {
            if (NavMultiSeekBar.this.mThumbs.contains(this)) {
                NavMultiSeekBar.this.setThumbValue(this, i10, false);
                return this;
            }
            this.value = i10;
            return this;
        }
    }

    @TargetApi(16)
    public class VirtualTreeProvider extends AccessibilityNodeProvider {
        static final int ACT_SET_PROGRESS = 16908349;
        final AccessibilityNodeInfo.AccessibilityAction ACTION_SET_PROGRESS = new AccessibilityNodeInfo.AccessibilityAction(16908349, null);

        public VirtualTreeProvider() {
        }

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
        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            NavMultiSeekBar navMultiSeekBar;
            NavMultiSeekBar navMultiSeekBar2 = NavMultiSeekBar.this;
            int i11 = 0;
            if (i10 == -1) {
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(navMultiSeekBar2);
                NavMultiSeekBar.this.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
                int size = NavMultiSeekBar.this.mThumbs.size();
                while (true) {
                    navMultiSeekBar = NavMultiSeekBar.this;
                    if (i11 >= size) {
                        break;
                    }
                    accessibilityNodeInfoObtain.addChild(navMultiSeekBar, i11);
                    i11++;
                }
                if (navMultiSeekBar.mThumbs.size() == 1) {
                    accessibilityNodeInfoObtain.setScrollable(true);
                    accessibilityNodeInfoObtain.addAction(this.ACTION_SET_PROGRESS);
                    accessibilityNodeInfoObtain.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                    accessibilityNodeInfoObtain.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                }
                return accessibilityNodeInfoObtain;
            }
            Thumb thumb = (Thumb) navMultiSeekBar2.mThumbs.get(i10);
            if (thumb == null) {
                return null;
            }
            AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(NavMultiSeekBar.this, i10);
            accessibilityNodeInfoObtain2.setClassName(thumb.getClass().getName());
            accessibilityNodeInfoObtain2.setParent(NavMultiSeekBar.this);
            accessibilityNodeInfoObtain2.setSource(NavMultiSeekBar.this, i10);
            accessibilityNodeInfoObtain2.setContentDescription("Multi-Slider thumb no:" + i10);
            accessibilityNodeInfoObtain2.addAction(this.ACTION_SET_PROGRESS);
            if (thumb.getPossibleMax() > thumb.value) {
                accessibilityNodeInfoObtain2.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            }
            if (thumb.getPossibleMax() > thumb.value) {
                accessibilityNodeInfoObtain2.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            }
            if (thumb.getThumb() != null) {
                int[] iArr = new int[2];
                NavMultiSeekBar.this.getLocationOnScreen(iArr);
                Rect rectCopyBounds = thumb.getThumb().copyBounds();
                int i12 = rectCopyBounds.top;
                int i13 = iArr[1];
                rectCopyBounds.top = i12 + i13;
                int i14 = rectCopyBounds.left;
                int i15 = iArr[0];
                rectCopyBounds.left = i14 + i15;
                rectCopyBounds.right += i15;
                rectCopyBounds.bottom += i13;
                accessibilityNodeInfoObtain2.setBoundsInScreen(rectCopyBounds);
            }
            accessibilityNodeInfoObtain2.setText(thumb.tag + ": " + thumb.value);
            accessibilityNodeInfoObtain2.setEnabled(thumb.isEnabled());
            accessibilityNodeInfoObtain2.setImportantForAccessibility(true);
            accessibilityNodeInfoObtain2.setVisibleToUser(true);
            accessibilityNodeInfoObtain2.setScrollable(true);
            return accessibilityNodeInfoObtain2;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            if (TextUtils.isEmpty(str)) {
                return Collections.EMPTY_LIST;
            }
            String lowerCase = str.toLowerCase();
            NavMultiSeekBar navMultiSeekBar = NavMultiSeekBar.this;
            ArrayList arrayList = null;
            if (i10 == -1) {
                int size = navMultiSeekBar.mThumbs.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (((Thumb) NavMultiSeekBar.this.mThumbs.get(i11)).tag.toLowerCase().contains(lowerCase)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(createAccessibilityNodeInfo(i11));
                    }
                }
            } else {
                Thumb thumb = (Thumb) navMultiSeekBar.mThumbs.get(i10);
                if (thumb != null && thumb.tag.toLowerCase().contains(lowerCase)) {
                    arrayList = new ArrayList();
                    arrayList.add(createAccessibilityNodeInfo(i10));
                }
            }
            return arrayList == null ? Collections.EMPTY_LIST : arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            return super.findFocus(i10);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            Thumb thumb;
            if (i10 == -1 || i10 >= NavMultiSeekBar.this.mThumbs.size() || (thumb = (Thumb) NavMultiSeekBar.this.mThumbs.get(i10)) == null) {
                return false;
            }
            if (i11 == 4096) {
                thumb.setValue(thumb.value + NavMultiSeekBar.this.getStep());
                return true;
            }
            if (i11 == 8192) {
                thumb.setValue(thumb.value - NavMultiSeekBar.this.getStep());
                return true;
            }
            if (i11 != 16908349) {
                return false;
            }
            thumb.setValue(bundle.getInt("value"));
            return true;
        }
    }

    public NavMultiSeekBar(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.mMirrorForRtl = true;
        this.mThumbs = new LinkedList<>();
        this.mKeyProgressIncrement = 1;
        this.mDraggingThumbs = new LinkedList();
        this.exactTouched = null;
        this.defThumbColor = 0;
        this.defRangeColor = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.NavMultiSeekBar, i10, i11);
        this.f34600a = typedArrayObtainStyledAttributes;
        initMultiSlider(typedArrayObtainStyledAttributes.getInt(C4662R.styleable.NavMultiSeekBar_nsdk_thumbNumber, 2));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.NavMultiSeekBar_android_track);
        setTrackDrawable(getTintedDrawable(drawable == null ? C14715a.m76423d(getContext(), C4662R.drawable.bnav_common_seekbar_track_bg) : drawable, typedArrayObtainStyledAttributes.getColor(C4662R.styleable.NavMultiSeekBar_nsdk_trackColor, 0)));
        setStep(typedArrayObtainStyledAttributes.getInt(C4662R.styleable.NavMultiSeekBar_nsdk_scaleStep, this.mStep));
        setStepsThumbsApart(typedArrayObtainStyledAttributes.getInt(C4662R.styleable.NavMultiSeekBar_nsdk_stepsThumbsApart, this.mStepsThumbsApart));
        setDrawThumbsApart(typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.NavMultiSeekBar_nsdk_drawThumbsApart, this.mDrawThumbsApart));
        setMax(typedArrayObtainStyledAttributes.getInt(C4662R.styleable.NavMultiSeekBar_nsdk_scaleMax, this.mScaleMax), true);
        setMin(typedArrayObtainStyledAttributes.getInt(C4662R.styleable.NavMultiSeekBar_nsdk_scaleMin, this.mScaleMin), true);
        this.mMirrorForRtl = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.NavMultiSeekBar_nsdk_mirrorForRTL, this.mMirrorForRtl);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.NavMultiSeekBar_android_thumb);
        this.defThumbDrawable = drawable2;
        if (drawable2 == null) {
            this.defThumbDrawable = C14715a.m76423d(getContext(), C4662R.drawable.nsdk_drawable_seekbar_thumb);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.NavMultiSeekBar_nsdk_range);
        this.defRangeDrawable = drawable3;
        if (drawable3 == null) {
            this.defRangeDrawable = C14715a.m76423d(getContext(), C4662R.drawable.bnav_common_seekbar_track_bg);
        }
        Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.NavMultiSeekBar_nsdk_range1);
        Drawable drawable5 = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.NavMultiSeekBar_nsdk_range2);
        this.defRangeColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.NavMultiSeekBar_nsdk_rangeColor, 0);
        this.defThumbColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.NavMultiSeekBar_nsdk_thumbColor, 0);
        setThumbDrawables(this.defThumbDrawable, this.defRangeDrawable, drawable4, drawable5);
        setThumbOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.NavMultiSeekBar_android_thumbOffset, this.defThumbDrawable.getIntrinsicWidth() / 2));
        repositionThumbs();
        this.mScaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void attemptClaimDrag() {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    private int getAvailable() {
        int width = getWidth() - (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_25dp) * 2);
        LinkedList<Thumb> linkedList = this.mThumbs;
        if (linkedList == null || linkedList.size() <= 0) {
            return width;
        }
        return width - ((isLayoutRtl() && this.mMirrorForRtl) ? getThumbOptOffset(this.mThumbs.getFirst()) : getThumbOptOffset(this.mThumbs.getLast()));
    }

    private LinkedList<Thumb> getClosestThumb(int i10) {
        LinkedList<Thumb> linkedList = new LinkedList<>();
        int available = getAvailable() + 1;
        Thumb thumb = null;
        for (Thumb thumb2 : this.mThumbs) {
            if (thumb2.getThumb() != null && thumb2.isEnabled() && !this.mDraggingThumbs.contains(thumb2)) {
                int intrinsicWidth = i10 - thumb2.getThumb().getIntrinsicWidth();
                int intrinsicWidth2 = thumb2.getThumb().getIntrinsicWidth() + i10;
                if (thumb2.getThumb().getBounds().centerX() >= intrinsicWidth && thumb2.getThumb().getBounds().centerX() <= intrinsicWidth2) {
                    linkedList.add(thumb2);
                } else if (Math.abs(thumb2.getThumb().getBounds().centerX() - i10) <= available) {
                    if (Math.abs(thumb2.getThumb().getBounds().centerX() - i10) == available) {
                        if (i10 > getWidth() / 2) {
                            thumb = thumb2;
                        }
                    } else if (thumb2.getThumb() != null) {
                        available = Math.abs(thumb2.getThumb().getBounds().centerX() - i10);
                        thumb = thumb2;
                    }
                }
            }
        }
        if (linkedList.isEmpty() && thumb != null) {
            linkedList.add(thumb);
        }
        return linkedList;
    }

    private Thumb getMostMovable(LinkedList<Thumb> linkedList, MotionEvent motionEvent) {
        Thumb thumb = null;
        if (linkedList != null && !linkedList.isEmpty()) {
            if (linkedList.getFirst().getValue() == getValue(motionEvent, linkedList.getFirst())) {
                return null;
            }
            int i10 = 0;
            for (Thumb thumb2 : linkedList) {
                if (thumb2.getThumb() != null && thumb2.isEnabled() && !this.mDraggingThumbs.contains(thumb2)) {
                    int iAbs = Math.abs(thumb2.getValue() - optThumbValue(thumb2, getValue(motionEvent, linkedList.getFirst()) > thumb2.getValue() ? this.mScaleMax : this.mScaleMin));
                    if (iAbs > i10) {
                        thumb = thumb2;
                        i10 = iAbs;
                    }
                }
            }
        }
        return thumb;
    }

    private Thumb getMostMovableThumb(MotionEvent motionEvent) {
        LinkedList<Thumb> linkedList = this.exactTouched;
        if (linkedList == null || linkedList.size() < 1) {
            return null;
        }
        int size = this.exactTouched.size();
        LinkedList<Thumb> linkedList2 = this.exactTouched;
        return size == 1 ? linkedList2.getFirst() : getMostMovable(linkedList2, motionEvent);
    }

    private Drawable getTintedDrawable(Drawable drawable, int i10) {
        if (drawable == null || i10 == 0) {
            return drawable;
        }
        Drawable drawableM81062r = C15846a.m81062r(drawable.mutate());
        C15846a.m81058n(drawableM81062r, i10);
        return drawableM81062r;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    private int getValue(MotionEvent motionEvent, int i10, Thumb thumb) {
        float paddingLeft;
        int i11;
        int width = getWidth();
        int available = getAvailable();
        int thumbOptOffset = getThumbOptOffset(thumb);
        int x10 = (int) motionEvent.getX(i10);
        float f10 = this.mScaleMin;
        if (isLayoutRtl() && this.mMirrorForRtl) {
            if (x10 > width - getPaddingRight()) {
                paddingLeft = LlmConfig.TEMPERATURE_MIN;
            } else if (x10 < getPaddingLeft()) {
                paddingLeft = 1.0f;
            } else {
                paddingLeft = (((available - x10) + getPaddingLeft()) + thumbOptOffset) / available;
                i11 = this.mScaleMin;
                f10 = i11;
            }
        } else if (x10 < getPaddingLeft()) {
            paddingLeft = LlmConfig.TEMPERATURE_MIN;
        } else if (x10 > width - getPaddingRight()) {
            paddingLeft = 1.0f;
        } else {
            paddingLeft = ((x10 - getPaddingLeft()) - thumbOptOffset) / available;
            i11 = this.mScaleMin;
            f10 = i11;
        }
        return Math.round(f10 + (paddingLeft * getScaleSize()));
    }

    private boolean hasOnThumbValueChangeListener() {
        return this.mOnThumbValueChangeListener != null;
    }

    private void initMultiSlider(int i10) {
        this.mStep = 1;
        this.mStepsThumbsApart = 0;
        this.mDrawThumbsApart = false;
        this.mScaleMin = 0;
        this.mScaleMax = 100;
        this.mMinWidth = 24;
        this.mMaxWidth = 48;
        this.mMinHeight = 24;
        this.mMaxHeight = 48;
        for (int i11 = 0; i11 < i10; i11++) {
            this.mThumbs.add(new Thumb().setMin(this.mScaleMin).setMax(this.mScaleMax).setTag("thumb " + i11));
        }
    }

    private int optThumbValue(Thumb thumb, int i10) {
        if (thumb != null && thumb.getThumb() != null) {
            int iIndexOf = this.mThumbs.indexOf(thumb);
            int i11 = iIndexOf + 1;
            if (this.mThumbs.size() > i11 && i10 > this.mThumbs.get(i11).getValue() - (this.mStepsThumbsApart * this.mStep)) {
                i10 = this.mThumbs.get(i11).getValue() - (this.mStepsThumbsApart * this.mStep);
            }
            if (iIndexOf > 0) {
                int i12 = iIndexOf - 1;
                if (i10 < this.mThumbs.get(i12).getValue() + (this.mStepsThumbsApart * this.mStep)) {
                    i10 = this.mThumbs.get(i12).getValue() + (this.mStepsThumbsApart * this.mStep);
                }
            }
            int i13 = i10 - this.mScaleMin;
            int i14 = this.mStep;
            int i15 = i13 % i14;
            if (i15 != 0) {
                i10 += i14 - i15;
            }
            if (i10 < thumb.getMin()) {
                i10 = thumb.getMin();
            }
            if (i10 > thumb.getMax()) {
                return thumb.getMax();
            }
        }
        return i10;
    }

    private void setHotspot(float f10, float f11, Thumb thumb) {
        Drawable background;
        if (thumb == null || thumb.getThumb() == null || (background = getBackground()) == null) {
            return;
        }
        background.setHotspot(f10, f11);
        Rect bounds = thumb.getThumb().getBounds();
        int paddingTop = getPaddingTop();
        background.setHotspotBounds(bounds.left, bounds.top + paddingTop, bounds.right, bounds.bottom + paddingTop);
    }

    private void setRangeDrawable(Thumb thumb, Drawable drawable, int i10) {
        thumb.setRange(getTintedDrawable(drawable, i10));
    }

    private void setThumbDrawable(Thumb thumb, Drawable drawable, int i10) {
        Drawable tintedDrawable = getTintedDrawable(drawable.getConstantState().newDrawable(), i10);
        tintedDrawable.setCallback(this);
        thumb.setThumbOffset(drawable.getIntrinsicWidth() / 2);
        if (thumb.getThumb() != null && (tintedDrawable.getIntrinsicWidth() != thumb.getThumb().getIntrinsicWidth() || tintedDrawable.getIntrinsicHeight() != thumb.getThumb().getIntrinsicHeight())) {
            requestLayout();
        }
        thumb.setThumb(tintedDrawable);
        invalidate();
        if (tintedDrawable.isStateful()) {
            tintedDrawable.setState(getDrawableState());
        }
    }

    private void setThumbDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        int color;
        Drawable drawable5;
        if (drawable == null) {
            return;
        }
        int iMax = 0;
        int i10 = 0;
        for (Thumb thumb : this.mThumbs) {
            i10++;
            if (thumb.getThumb() != null && drawable != thumb.getThumb()) {
                thumb.getThumb().setCallback(null);
            }
            if (i10 == 1 && drawable3 != null) {
                color = this.f34600a.getColor(C4662R.styleable.NavMultiSeekBar_nsdk_range1Color, 0);
                drawable5 = drawable3;
            } else if (i10 != 2 || drawable4 == null) {
                color = this.defRangeColor;
                drawable5 = drawable2;
            } else {
                color = this.f34600a.getColor(C4662R.styleable.NavMultiSeekBar_nsdk_range2Color, 0);
                drawable5 = drawable4;
            }
            setRangeDrawable(thumb, drawable5, color);
            setThumbDrawable(thumb, drawable, this.defThumbColor);
            iMax = Math.max(iMax, thumb.getThumbOffset());
        }
        setPadding(iMax, getPaddingTop(), iMax, getPaddingBottom());
    }

    private void setThumbPos(int i10, int i11, Drawable drawable, Drawable drawable2, Drawable drawable3, float f10, int i12, int i13) {
        int i14;
        int available = getAvailable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float f11 = available;
        int scaleSize = (int) (((f10 * f11) - ((getScaleSize() > 0 ? this.mScaleMin / getScaleSize() : LlmConfig.TEMPERATURE_MIN) * f11)) + 0.5f);
        if (i12 == Integer.MIN_VALUE) {
            Rect bounds = drawable.getBounds();
            int i15 = bounds.top;
            i14 = bounds.bottom;
            i12 = i15;
        } else {
            i14 = intrinsicHeight + i12;
        }
        if (isLayoutRtl() && this.mMirrorForRtl) {
            scaleSize = available - scaleSize;
        }
        int i16 = scaleSize + i13;
        drawable.setBounds(i16, i12, intrinsicWidth + i16, i14);
        getPaddingTop();
        getPaddingBottom();
        if (!isLayoutRtl() || !this.mMirrorForRtl) {
            available = 0;
        }
        if (drawable2 != null) {
            available = drawable2.getBounds().left;
        }
        if (drawable3 != null) {
            if (isLayoutRtl() && this.mMirrorForRtl) {
                int i17 = i11 / 2;
                int i18 = mTrackHeight;
                drawable3.setBounds(i16, i17 - i18, available + i13, i17 + i18);
            } else {
                int i19 = i11 / 2;
                int i20 = mTrackHeight;
                drawable3.setBounds(available, i19 - i20, i16, i19 + i20);
            }
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setThumbValue(Thumb thumb, int i10, boolean z10) {
        if (thumb != null) {
            try {
                if (thumb.getThumb() != null) {
                    int iOptThumbValue = optThumbValue(thumb, i10);
                    if (iOptThumbValue != thumb.getValue()) {
                        thumb.value = iOptThumbValue;
                    }
                    if (hasOnThumbValueChangeListener()) {
                        this.mOnThumbValueChangeListener.onValueChanged(this, thumb, this.mThumbs.indexOf(thumb), thumb.getValue());
                    }
                    updateThumb(thumb, getWidth() - (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_25dp) * 2), getHeight());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void updateThumb(Thumb thumb, int i10, int i11) {
        if (thumb == null) {
            return;
        }
        int intrinsicHeight = thumb.getThumb().getIntrinsicHeight();
        int paddingTop = (i11 - getPaddingTop()) - getPaddingBottom();
        float value = getScaleSize() > 0 ? thumb.getValue() / getScaleSize() : 0.0f;
        int iIndexOf = this.mThumbs.indexOf(thumb);
        Drawable thumb2 = iIndexOf > 0 ? this.mThumbs.get(iIndexOf - 1).getThumb() : null;
        if (intrinsicHeight > paddingTop) {
            setThumbPos(i10, i11, thumb.getThumb(), thumb2, thumb.getRange(), value, 0, getThumbOptOffset(thumb));
            Drawable drawable = this.mTrack;
            if (drawable != null) {
                int i12 = i11 / 2;
                int i13 = mTrackHeight;
                drawable.setBounds(0, i12 - i13, i10, i12 + i13);
            }
        } else {
            Drawable drawable2 = this.mTrack;
            if (drawable2 != null) {
                int i14 = i11 / 2;
                int i15 = mTrackHeight;
                drawable2.setBounds(0, i14 - i15, i10, i14 + i15);
            }
            setThumbPos(i10, i11, thumb.getThumb(), thumb2, thumb.getRange(), value, (paddingTop - intrinsicHeight) / 2, getThumbOptOffset(thumb));
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.mThumbs.size()) {
                return;
            }
            setThumbPos(i10, i11, this.mThumbs.get(iIndexOf).getThumb(), this.mThumbs.get(iIndexOf - 1).getThumb(), this.mThumbs.get(iIndexOf).getRange(), getScaleSize() > 0 ? this.mThumbs.get(iIndexOf).getValue() / getScaleSize() : 0.0f, (paddingTop - intrinsicHeight) / 2, getThumbOptOffset(this.mThumbs.get(iIndexOf)));
        }
    }

    private void updateTrackBounds(int i10, int i11) {
        int paddingRight = i10 - (getPaddingRight() + getPaddingLeft());
        int paddingTop = i11 - (getPaddingTop() + getPaddingBottom());
        Drawable drawable = this.mTrack;
        if (drawable != null) {
            int i12 = paddingTop / 2;
            int i13 = mTrackHeight;
            drawable.setBounds(0, i12 - i13, paddingRight, i12 + i13);
        }
    }

    private void updateTrackState() {
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mTrack;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.mTrack.setState(drawableState);
    }

    public Thumb addThumb(int i10) {
        Thumb thumb = new Thumb();
        addThumb(thumb);
        thumb.setValue(i10);
        return thumb;
    }

    public boolean addThumbOnPos(Thumb thumb, int i10) {
        if (this.mThumbs.contains(thumb)) {
            return false;
        }
        if (thumb.getThumb() == null) {
            setThumbDrawable(thumb, this.defThumbDrawable, this.defThumbColor);
        }
        setPadding(Math.max(getPaddingLeft(), thumb.getThumbOffset()), getPaddingTop(), Math.max(getPaddingRight(), thumb.getThumbOffset()), getPaddingBottom());
        if (thumb.getRange() == null) {
            setRangeDrawable(thumb, this.defRangeDrawable, this.defRangeColor);
        }
        this.mThumbs.add(i10, thumb);
        setThumbValue(thumb, thumb.value, false);
        return true;
    }

    public void clearThumbs() {
        this.mThumbs.clear();
        this.mDraggingThumbs.clear();
        invalidate();
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        synchronized (this.mDraggingThumbs) {
            try {
                if (this.mDraggingThumbs.isEmpty()) {
                    for (Thumb thumb : this.mThumbs) {
                        if (thumb.getThumb() != null && thumb.getThumb().isStateful()) {
                            if (thumb.isEnabled()) {
                                thumb.getThumb().setState(new int[]{R.attr.state_enabled, -16842919});
                            } else {
                                thumb.getThumb().setState(new int[]{-16842910});
                            }
                        }
                    }
                } else {
                    int[] drawableState = getDrawableState();
                    for (Thumb thumb2 : this.mDraggingThumbs) {
                        if (thumb2.getThumb() != null) {
                            thumb2.getThumb().setState(drawableState);
                        }
                    }
                    for (Thumb thumb3 : this.mThumbs) {
                        if (!this.mDraggingThumbs.contains(thumb3) && thumb3.getThumb() != null && thumb3.getThumb().isStateful()) {
                            if (thumb3.isEnabled()) {
                                thumb3.getThumb().setState(new int[]{R.attr.state_enabled, -16842919});
                            } else {
                                thumb3.getThumb().setState(new int[]{-16842910});
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        super.drawableStateChanged();
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        if (this.mAccessibilityNodeProvider == null) {
            this.mAccessibilityNodeProvider = new VirtualTreeProvider();
        }
        return this.mAccessibilityNodeProvider;
    }

    public int getKeyProgressIncrement() {
        return this.mKeyProgressIncrement;
    }

    public int getMax() {
        return this.mScaleMax;
    }

    public int getMin() {
        return this.mScaleMin;
    }

    public int getScaleSize() {
        return this.mScaleMax - this.mScaleMin;
    }

    public int getStep() {
        return this.mStep;
    }

    public int getStepsThumbsApart() {
        return this.mStepsThumbsApart;
    }

    public Thumb getThumb(int i10) {
        return this.mThumbs.get(i10);
    }

    public int getThumbOptOffset(Thumb thumb) {
        int thumbOptOffset;
        int intrinsicWidth;
        if (!this.mDrawThumbsApart || thumb == null || thumb.getThumb() == null) {
            return 0;
        }
        int iIndexOf = this.mThumbs.indexOf(thumb);
        if (isLayoutRtl() && this.mMirrorForRtl) {
            if (iIndexOf == this.mThumbs.size() - 1) {
                return 0;
            }
            thumbOptOffset = getThumbOptOffset(this.mThumbs.get(iIndexOf + 1));
            intrinsicWidth = thumb.getThumb().getIntrinsicWidth();
        } else {
            if (iIndexOf == 0) {
                return 0;
            }
            thumbOptOffset = getThumbOptOffset(this.mThumbs.get(iIndexOf - 1));
            intrinsicWidth = thumb.getThumb().getIntrinsicWidth();
        }
        return thumbOptOffset + intrinsicWidth;
    }

    public boolean isDrawThumbsApart() {
        return this.mDrawThumbsApart;
    }

    public boolean isInScrollingContainer() {
        for (ViewParent parent = getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
            if (((ViewGroup) parent).shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        for (Thumb thumb : this.mThumbs) {
            if (thumb.getThumb() != null) {
                thumb.getThumb().jumpToCurrentState();
            }
        }
    }

    @Override // android.view.View
    public synchronized void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_25dp);
            if (this.mTrack != null) {
                canvas.save();
                canvas.translate(dimensionPixelSize, getPaddingTop());
                this.mTrack.draw(canvas);
                canvas.restore();
            }
            for (Thumb thumb : this.mThumbs) {
                if (thumb.getRange() != null) {
                    canvas.save();
                    canvas.translate(dimensionPixelSize, getPaddingTop() - getPaddingBottom());
                    thumb.getRange().draw(canvas);
                    canvas.restore();
                }
            }
            for (Thumb thumb2 : this.mThumbs) {
                if (thumb2.getThumb() != null && !thumb2.isInvisibleThumb()) {
                    canvas.save();
                    canvas.translate(dimensionPixelSize - thumb2.getThumbOffset(), getPaddingTop());
                    thumb2.getThumb().draw(canvas);
                    canvas.restore();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(NavMultiSeekBar.class.getName());
    }

    @Override // android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        int iMax;
        int iMax2;
        try {
            int iMax3 = 0;
            int iMax4 = 0;
            for (Thumb thumb : this.mThumbs) {
                if (thumb.getThumb() != null) {
                    iMax3 = Math.max(thumb.getThumb().getIntrinsicHeight(), iMax3);
                    iMax4 = Math.max(thumb.getThumb().getIntrinsicHeight(), iMax4);
                }
            }
            Drawable drawable = this.mTrack;
            if (drawable != null) {
                iMax = Math.max(this.mMinWidth, Math.min(this.mMaxWidth, drawable.getIntrinsicWidth()));
                iMax2 = Math.max(iMax3, Math.max(iMax4, Math.max(this.mMinHeight, Math.min(this.mMaxHeight, this.mTrack.getIntrinsicHeight()))));
            } else {
                iMax = 0;
                iMax2 = 0;
            }
            setMeasuredDimension(View.resolveSizeAndState(iMax + getPaddingLeft() + getPaddingRight(), i10, 0), View.resolveSizeAndState(iMax2 + getPaddingTop() + getPaddingBottom(), i11, 0));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        updateTrackBounds(i10, i11);
        Iterator<Thumb> it = this.mThumbs.iterator();
        while (it.hasNext()) {
            updateThumb(it.next(), i10 - (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_25dp) * 2), i11);
        }
    }

    public void onStartTrackingTouch(Thumb thumb) {
        if (thumb != null) {
            this.mDraggingThumbs.add(thumb);
            if (isPressed()) {
                drawableStateChanged();
            } else {
                setPressed(true);
            }
            if (thumb.getThumb() != null) {
                invalidate(thumb.getThumb().getBounds());
            }
            attemptClaimDrag();
        }
    }

    public void onStopTrackingTouch() {
        Iterator<Thumb> it = this.mDraggingThumbs.iterator();
        while (it.hasNext()) {
            this.mDraggingThumbs.remove(it.next());
        }
        setPressed(false);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x016f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:83:0x018b  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a0  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Thumb mostMovableThumb;
        LinkedList<Thumb> linkedList;
        if (!isEnabled()) {
            return false;
        }
        int iRound = Math.round(motionEvent.getX());
        int iRound2 = Math.round(motionEvent.getY());
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            LinkedList<Thumb> closestThumb = getClosestThumb((int) motionEvent.getX(actionIndex));
            if (isInScrollingContainer() && this.mDraggingThumbs.size() == 0 && (linkedList = this.exactTouched) != null && actionIndex > 0) {
                onStartTrackingTouch(linkedList.getFirst());
                this.exactTouched = null;
            }
            if (closestThumb == null || closestThumb.isEmpty()) {
                mostMovableThumb = null;
            } else if (closestThumb.size() == 1) {
                Thumb first = closestThumb.getFirst();
                if (isInScrollingContainer() && this.mDraggingThumbs.size() == 0) {
                    this.exactTouched = closestThumb;
                }
                mostMovableThumb = first;
            } else {
                this.exactTouched = closestThumb;
                mostMovableThumb = null;
            }
        } else if (motionEvent.getActionMasked() == 2) {
            LinkedList<Thumb> linkedList2 = this.exactTouched;
            if (linkedList2 != null && !linkedList2.isEmpty()) {
                mostMovableThumb = getMostMovableThumb(motionEvent);
            } else if (this.mDraggingThumbs.size() > actionIndex) {
                mostMovableThumb = this.mDraggingThumbs.get(actionIndex);
            } else {
                mostMovableThumb = null;
            }
        } else if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 6) {
            mostMovableThumb = null;
        } else if (this.mDraggingThumbs.size() > actionIndex) {
            mostMovableThumb = this.mDraggingThumbs.get(actionIndex);
        } else {
            LinkedList<Thumb> linkedList3 = this.exactTouched;
            if (linkedList3 == null || linkedList3.size() <= 0) {
                mostMovableThumb = null;
            } else {
                mostMovableThumb = getMostMovableThumb(motionEvent);
                this.exactTouched = null;
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (isInScrollingContainer() || this.mDraggingThumbs.size() != 0) {
                onStartTrackingTouch(mostMovableThumb);
                setThumbValue(mostMovableThumb, getValue(motionEvent, mostMovableThumb), true);
                setHotspot(iRound, iRound2, mostMovableThumb);
            } else {
                this.mTouchDownX = motionEvent.getX(actionIndex);
            }
        } else if (actionMasked == 1) {
            if (mostMovableThumb != null) {
                setThumbValue(mostMovableThumb, getValue(motionEvent, mostMovableThumb), true);
                setHotspot(iRound, iRound2, mostMovableThumb);
                if (!isPressed()) {
                    setPressed(true);
                }
                onStopTrackingTouch(mostMovableThumb);
            }
            invalidate();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                onStopTrackingTouch();
                invalidate();
            } else if (actionMasked != 5) {
                if (actionMasked == 6) {
                    if (mostMovableThumb != null) {
                        setThumbValue(mostMovableThumb, getValue(motionEvent, mostMovableThumb), true);
                        setHotspot(iRound, iRound2, mostMovableThumb);
                        if (!isPressed()) {
                            setPressed(true);
                        }
                        onStopTrackingTouch(mostMovableThumb);
                    }
                    invalidate();
                }
            } else if (isInScrollingContainer()) {
                onStartTrackingTouch(mostMovableThumb);
                setThumbValue(mostMovableThumb, getValue(motionEvent, mostMovableThumb), true);
                setHotspot(iRound, iRound2, mostMovableThumb);
            } else {
                onStartTrackingTouch(mostMovableThumb);
                setThumbValue(mostMovableThumb, getValue(motionEvent, mostMovableThumb), true);
                setHotspot(iRound, iRound2, mostMovableThumb);
            }
        } else if (this.mDraggingThumbs.contains(mostMovableThumb)) {
            for (int i10 = 0; i10 < this.mDraggingThumbs.size(); i10++) {
                if (this.mDraggingThumbs.get(i10) != null && this.mDraggingThumbs.get(i10).getThumb() != null) {
                    invalidate(this.mDraggingThumbs.get(i10).getThumb().getBounds());
                }
                setThumbValue(this.mDraggingThumbs.get(i10), getValue(motionEvent, i10, this.mDraggingThumbs.get(i10)), true);
            }
            setHotspot(iRound, iRound2, mostMovableThumb);
        } else if (Math.abs(motionEvent.getX(actionIndex) - this.mTouchDownX) > this.mScaledTouchSlop) {
            onStartTrackingTouch(mostMovableThumb);
            this.exactTouched = null;
            setThumbValue(mostMovableThumb, getValue(motionEvent, mostMovableThumb), true);
            setHotspot(iRound, iRound2, mostMovableThumb);
        }
        return true;
    }

    public Thumb removeThumb(int i10) {
        this.mDraggingThumbs.remove(this.mThumbs.get(i10));
        invalidate();
        Thumb thumbRemove = this.mThumbs.remove(i10);
        invalidate();
        return thumbRemove;
    }

    public void repositionThumbs() {
        LinkedList<Thumb> linkedList = this.mThumbs;
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        if (this.mThumbs.size() > 0) {
            this.mThumbs.getFirst().setValue(this.mScaleMin);
        }
        if (this.mThumbs.size() > 1) {
            this.mThumbs.getLast().setValue(this.mScaleMax);
        }
        if (this.mThumbs.size() > 2) {
            int size = (this.mScaleMax - this.mScaleMin) / (this.mThumbs.size() - 1);
            int i10 = this.mScaleMax - size;
            for (int size2 = this.mThumbs.size() - 2; size2 > 0; size2--) {
                this.mThumbs.get(size2).setValue(i10);
                i10 -= size;
            }
        }
    }

    public void setDrawThumbsApart(boolean z10) {
        this.mDrawThumbsApart = z10;
    }

    public void setKeyProgressIncrement(int i10) {
        if (i10 < 0) {
            i10 = -i10;
        }
        this.mKeyProgressIncrement = i10;
    }

    public synchronized void setMax(int i10, boolean z10, boolean z11) {
        try {
            if (i10 < this.mScaleMin) {
                throw new IllegalArgumentException(String.format("setMax(%d) < Min(%d)", Integer.valueOf(i10), Integer.valueOf(this.mScaleMin)));
            }
            if (i10 != this.mScaleMax) {
                this.mScaleMax = i10;
                Iterator<Thumb> it = this.mThumbs.iterator();
                while (it.hasNext()) {
                    Thumb next = it.next();
                    if (z10 || next.getMax() > i10) {
                        next.setMax(i10);
                    }
                    if (next.getValue() > i10) {
                        setThumbValue(next, i10, false);
                    }
                }
                if (z11) {
                    repositionThumbs();
                }
                postInvalidate();
            }
            int i11 = this.mKeyProgressIncrement;
            if (i11 == 0 || this.mScaleMax / i11 > 20) {
                setKeyProgressIncrement(Math.max(1, Math.round(this.mScaleMax / 20.0f)));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setMin(int i10, boolean z10, boolean z11) {
        try {
            if (i10 > this.mScaleMax) {
                throw new IllegalArgumentException(String.format("setMin(%d) > Max(%d)", Integer.valueOf(i10), Integer.valueOf(this.mScaleMax)));
            }
            if (i10 != this.mScaleMin) {
                this.mScaleMin = i10;
                Iterator<Thumb> it = this.mThumbs.iterator();
                while (it.hasNext()) {
                    Thumb next = it.next();
                    if (z10 || next.getMin() < i10) {
                        next.setMin(i10);
                    }
                    if (next.getValue() < i10) {
                        setThumbValue(next, i10, false);
                    }
                }
                if (z11) {
                    repositionThumbs();
                }
                postInvalidate();
            }
            int i11 = this.mKeyProgressIncrement;
            if (i11 == 0 || this.mScaleMax / i11 > 20) {
                setKeyProgressIncrement(Math.max(1, Math.round(this.mScaleMax / 20.0f)));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public NavMultiSeekBar setNumberOfThumbs(int i10, boolean z10) {
        clearThumbs();
        for (int i11 = 0; i11 < i10; i11++) {
            addThumb(0);
        }
        if (z10) {
            repositionThumbs();
        }
        return this;
    }

    public void setOnThumbValueChangeListener(OnThumbValueChangeListener onThumbValueChangeListener) {
        this.mOnThumbValueChangeListener = onThumbValueChangeListener;
    }

    public void setStep(int i10) {
        this.mStep = i10;
    }

    public void setStepsThumbsApart(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.mStepsThumbsApart = i10;
    }

    public void setThumbOffset(int i10) {
        Iterator<Thumb> it = this.mThumbs.iterator();
        while (it.hasNext()) {
            it.next().setThumbOffset(i10);
        }
        invalidate();
    }

    public void setTrackDrawable(Drawable drawable) {
        boolean z10;
        Drawable drawable2 = this.mTrack;
        if (drawable2 == null || drawable == drawable2) {
            z10 = false;
        } else {
            drawable2.setCallback(null);
            z10 = true;
        }
        if (drawable != null) {
            drawable.setCallback(this);
            int minimumHeight = drawable.getMinimumHeight();
            if (this.mMaxHeight < minimumHeight) {
                this.mMaxHeight = minimumHeight;
                requestLayout();
            }
        }
        this.mTrack = drawable;
        if (z10) {
            updateTrackBounds(getWidth(), getHeight());
            updateTrackState();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        for (Thumb thumb : this.mThumbs) {
            if (thumb.getThumb() != null && drawable == thumb.getThumb()) {
                return true;
            }
        }
        return drawable == this.mTrack || super.verifyDrawable(drawable);
    }

    public boolean addThumb(Thumb thumb) {
        return addThumbOnPos(thumb, this.mThumbs.size());
    }

    public Thumb addThumb() {
        Thumb thumb = new Thumb();
        addThumb(thumb);
        return thumb;
    }

    public NavMultiSeekBar setNumberOfThumbs(int i10) {
        return setNumberOfThumbs(i10, true);
    }

    public boolean removeThumb(Thumb thumb) {
        this.mDraggingThumbs.remove(thumb);
        boolean zRemove = this.mThumbs.remove(thumb);
        invalidate();
        return zRemove;
    }

    public void onStopTrackingTouch(Thumb thumb) {
        if (thumb != null) {
            this.mDraggingThumbs.remove(thumb);
            if (this.mDraggingThumbs.size() == 0) {
                setPressed(false);
            } else {
                drawableStateChanged();
            }
        }
    }

    private synchronized void setThumbValue(int i10, int i11, boolean z10) {
        setThumbValue(this.mThumbs.get(i10), i11, z10);
    }

    public Thumb addThumbOnPos(int i10, int i11) {
        Thumb thumb = new Thumb();
        addThumbOnPos(thumb, i10);
        thumb.setValue(i11);
        return thumb;
    }

    public Thumb addThumbOnPos(int i10) {
        Thumb thumb = new Thumb();
        addThumbOnPos(thumb, i10);
        return thumb;
    }

    private int getValue(MotionEvent motionEvent, Thumb thumb) {
        return getValue(motionEvent, motionEvent.getActionIndex(), thumb);
    }

    public synchronized void setMax(int i10, boolean z10) {
        setMax(i10, z10, false);
    }

    public synchronized void setMin(int i10, boolean z10) {
        setMin(i10, z10, false);
    }

    public synchronized void setMax(int i10) {
        setMax(i10, true, false);
    }

    public synchronized void setMin(int i10) {
        setMin(i10, true, false);
    }

    public NavMultiSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4662R.attr.nsdk_multiSeekBarStyle);
    }

    public NavMultiSeekBar(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public NavMultiSeekBar(Context context) {
        this(context, null);
    }
}
