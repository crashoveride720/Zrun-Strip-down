package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.view.C0762c1;
import androidx.core.view.C0826s;
import androidx.recyclerview.R$dimen;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.l */
/* JADX INFO: loaded from: classes.dex */
public class C1167l extends RecyclerView.AbstractC1133o implements RecyclerView.InterfaceC1136r {

    /* JADX INFO: renamed from: B */
    public C0826s f5406B;

    /* JADX INFO: renamed from: C */
    public f f5407C;

    /* JADX INFO: renamed from: E */
    public Rect f5409E;

    /* JADX INFO: renamed from: F */
    public long f5410F;

    /* JADX INFO: renamed from: g */
    public float f5414g;

    /* JADX INFO: renamed from: h */
    public float f5415h;

    /* JADX INFO: renamed from: i */
    public float f5416i;

    /* JADX INFO: renamed from: j */
    public float f5417j;

    /* JADX INFO: renamed from: k */
    public float f5418k;

    /* JADX INFO: renamed from: l */
    public float f5419l;

    /* JADX INFO: renamed from: m */
    public float f5420m;

    /* JADX INFO: renamed from: n */
    public float f5421n;

    /* JADX INFO: renamed from: p */
    public e f5423p;

    /* JADX INFO: renamed from: r */
    public int f5425r;

    /* JADX INFO: renamed from: t */
    public int f5427t;

    /* JADX INFO: renamed from: u */
    public RecyclerView f5428u;

    /* JADX INFO: renamed from: w */
    public VelocityTracker f5430w;

    /* JADX INFO: renamed from: x */
    public List<RecyclerView.AbstractC1122d0> f5431x;

    /* JADX INFO: renamed from: y */
    public List<Integer> f5432y;

    /* JADX INFO: renamed from: d */
    public final List<View> f5411d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final float[] f5412e = new float[2];

    /* JADX INFO: renamed from: f */
    public RecyclerView.AbstractC1122d0 f5413f = null;

    /* JADX INFO: renamed from: o */
    public int f5422o = -1;

    /* JADX INFO: renamed from: q */
    public int f5424q = 0;

    /* JADX INFO: renamed from: s */
    public List<g> f5426s = new ArrayList();

    /* JADX INFO: renamed from: v */
    public final Runnable f5429v = new a();

    /* JADX INFO: renamed from: z */
    public View f5433z = null;

    /* JADX INFO: renamed from: A */
    public int f5405A = -1;

    /* JADX INFO: renamed from: D */
    public final RecyclerView.InterfaceC1138t f5408D = new b();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.l$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1167l c1167l = C1167l.this;
            if (c1167l.f5413f == null || !c1167l.m6340v()) {
                return;
            }
            C1167l c1167l2 = C1167l.this;
            RecyclerView.AbstractC1122d0 abstractC1122d0 = c1167l2.f5413f;
            if (abstractC1122d0 != null) {
                c1167l2.m6335q(abstractC1122d0);
            }
            C1167l c1167l3 = C1167l.this;
            c1167l3.f5428u.removeCallbacks(c1167l3.f5429v);
            C0762c1.m4003g0(C1167l.this.f5428u, this);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.l$b */
    public class b implements RecyclerView.InterfaceC1138t {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1138t
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            g gVarM6329j;
            C1167l.this.f5406B.m4295a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                C1167l.this.f5422o = motionEvent.getPointerId(0);
                C1167l.this.f5414g = motionEvent.getX();
                C1167l.this.f5415h = motionEvent.getY();
                C1167l.this.m6336r();
                C1167l c1167l = C1167l.this;
                if (c1167l.f5413f == null && (gVarM6329j = c1167l.m6329j(motionEvent)) != null) {
                    C1167l c1167l2 = C1167l.this;
                    c1167l2.f5414g -= gVarM6329j.f5453j;
                    c1167l2.f5415h -= gVarM6329j.f5454k;
                    c1167l2.m6328i(gVarM6329j.f5448e, true);
                    if (C1167l.this.f5411d.remove(gVarM6329j.f5448e.itemView)) {
                        C1167l c1167l3 = C1167l.this;
                        c1167l3.f5423p.clearView(c1167l3.f5428u, gVarM6329j.f5448e);
                    }
                    C1167l.this.m6341w(gVarM6329j.f5448e, gVarM6329j.f5449f);
                    C1167l c1167l4 = C1167l.this;
                    c1167l4.m6322B(motionEvent, c1167l4.f5425r, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                C1167l c1167l5 = C1167l.this;
                c1167l5.f5422o = -1;
                c1167l5.m6341w(null, 0);
            } else {
                int i10 = C1167l.this.f5422o;
                if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                    C1167l.this.m6326f(actionMasked, motionEvent, iFindPointerIndex);
                }
            }
            VelocityTracker velocityTracker = C1167l.this.f5430w;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return C1167l.this.f5413f != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1138t
        public void onRequestDisallowInterceptTouchEvent(boolean z10) {
            if (z10) {
                C1167l.this.m6341w(null, 0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1138t
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            C1167l.this.f5406B.m4295a(motionEvent);
            VelocityTracker velocityTracker = C1167l.this.f5430w;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (C1167l.this.f5422o == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(C1167l.this.f5422o);
            if (iFindPointerIndex >= 0) {
                C1167l.this.m6326f(actionMasked, motionEvent, iFindPointerIndex);
            }
            C1167l c1167l = C1167l.this;
            RecyclerView.AbstractC1122d0 abstractC1122d0 = c1167l.f5413f;
            if (abstractC1122d0 == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        c1167l.m6322B(motionEvent, c1167l.f5425r, iFindPointerIndex);
                        C1167l.this.m6335q(abstractC1122d0);
                        C1167l c1167l2 = C1167l.this;
                        c1167l2.f5428u.removeCallbacks(c1167l2.f5429v);
                        C1167l.this.f5429v.run();
                        C1167l.this.f5428u.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    C1167l c1167l3 = C1167l.this;
                    if (pointerId == c1167l3.f5422o) {
                        c1167l3.f5422o = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        C1167l c1167l4 = C1167l.this;
                        c1167l4.m6322B(motionEvent, c1167l4.f5425r, actionIndex);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = c1167l.f5430w;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            C1167l.this.m6341w(null, 0);
            C1167l.this.f5422o = -1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.l$c */
    public class c extends g {

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ int f5436o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ RecyclerView.AbstractC1122d0 f5437p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10, int i11, float f10, float f11, float f12, float f13, int i12, RecyclerView.AbstractC1122d0 abstractC1122d1) {
            super(abstractC1122d0, i10, i11, f10, f11, f12, f13);
            this.f5436o = i12;
            this.f5437p = abstractC1122d1;
        }

        @Override // androidx.recyclerview.widget.C1167l.g, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f5455l) {
                return;
            }
            int i10 = this.f5436o;
            C1167l c1167l = C1167l.this;
            if (i10 <= 0) {
                c1167l.f5423p.clearView(c1167l.f5428u, this.f5437p);
            } else {
                c1167l.f5411d.add(this.f5437p.itemView);
                this.f5452i = true;
                int i11 = this.f5436o;
                if (i11 > 0) {
                    C1167l.this.m6337s(this, i11);
                }
            }
            C1167l c1167l2 = C1167l.this;
            View view = c1167l2.f5433z;
            View view2 = this.f5437p.itemView;
            if (view == view2) {
                c1167l2.m6339u(view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.l$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ g f5439a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f5440b;

        public d(g gVar, int i10) {
            this.f5439a = gVar;
            this.f5440b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = C1167l.this.f5428u;
            if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            g gVar = this.f5439a;
            if (gVar.f5455l || gVar.f5448e.getAbsoluteAdapterPosition() == -1) {
                return;
            }
            RecyclerView.AbstractC1131m itemAnimator = C1167l.this.f5428u.getItemAnimator();
            if ((itemAnimator == null || !itemAnimator.m5929q(null)) && !C1167l.this.m6334o()) {
                C1167l.this.f5423p.onSwiped(this.f5439a.f5448e, this.f5440b);
            } else {
                C1167l.this.f5428u.post(this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.l$e */
    public static abstract class e {
        private static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;
        public static final int DEFAULT_DRAG_ANIMATION_DURATION = 200;
        public static final int DEFAULT_SWIPE_ANIMATION_DURATION = 250;
        private static final long DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS = 2000;
        static final int RELATIVE_DIR_FLAGS = 3158064;
        private static final Interpolator sDragScrollInterpolator = new a();
        private static final Interpolator sDragViewScrollCapInterpolator = new b();
        private int mCachedMaxScrollSpeed = -1;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.l$e$a */
        public class a implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f10) {
                return f10 * f10 * f10 * f10 * f10;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.l$e$b */
        public class b implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f10) {
                float f11 = f10 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
            }
        }

        public static int convertToRelativeDirection(int i10, int i11) {
            int i12;
            int i13 = i10 & ABS_HORIZONTAL_DIR_FLAGS;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 << 2;
            } else {
                int i15 = i13 << 1;
                i14 |= (-789517) & i15;
                i12 = (i15 & ABS_HORIZONTAL_DIR_FLAGS) << 2;
            }
            return i14 | i12;
        }

        public static InterfaceC1168m getDefaultUIUtil() {
            return C1169n.f5459a;
        }

        private int getMaxDragScroll(RecyclerView recyclerView) {
            if (this.mCachedMaxScrollSpeed == -1) {
                this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(R$dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.mCachedMaxScrollSpeed;
        }

        public static int makeFlag(int i10, int i11) {
            return i11 << (i10 * 8);
        }

        public static int makeMovementFlags(int i10, int i11) {
            return makeFlag(2, i10) | makeFlag(1, i11) | makeFlag(0, i11 | i10);
        }

        public boolean canDropOver(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1) {
            return true;
        }

        public RecyclerView.AbstractC1122d0 chooseDropTarget(RecyclerView.AbstractC1122d0 abstractC1122d0, List<RecyclerView.AbstractC1122d0> list, int i10, int i11) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = abstractC1122d0.itemView.getWidth() + i10;
            int height = i11 + abstractC1122d0.itemView.getHeight();
            int left2 = i10 - abstractC1122d0.itemView.getLeft();
            int top2 = i11 - abstractC1122d0.itemView.getTop();
            int size = list.size();
            RecyclerView.AbstractC1122d0 abstractC1122d1 = null;
            int i12 = -1;
            for (int i13 = 0; i13 < size; i13++) {
                RecyclerView.AbstractC1122d0 abstractC1122d2 = list.get(i13);
                if (left2 > 0 && (right = abstractC1122d2.itemView.getRight() - width) < 0 && abstractC1122d2.itemView.getRight() > abstractC1122d0.itemView.getRight() && (iAbs4 = Math.abs(right)) > i12) {
                    abstractC1122d1 = abstractC1122d2;
                    i12 = iAbs4;
                }
                if (left2 < 0 && (left = abstractC1122d2.itemView.getLeft() - i10) > 0 && abstractC1122d2.itemView.getLeft() < abstractC1122d0.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i12) {
                    abstractC1122d1 = abstractC1122d2;
                    i12 = iAbs3;
                }
                if (top2 < 0 && (top = abstractC1122d2.itemView.getTop() - i11) > 0 && abstractC1122d2.itemView.getTop() < abstractC1122d0.itemView.getTop() && (iAbs2 = Math.abs(top)) > i12) {
                    abstractC1122d1 = abstractC1122d2;
                    i12 = iAbs2;
                }
                if (top2 > 0 && (bottom = abstractC1122d2.itemView.getBottom() - height) < 0 && abstractC1122d2.itemView.getBottom() > abstractC1122d0.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i12) {
                    abstractC1122d1 = abstractC1122d2;
                    i12 = iAbs;
                }
            }
            return abstractC1122d1;
        }

        public void clearView(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
            C1169n.f5459a.mo6350a(abstractC1122d0.itemView);
        }

        public int convertToAbsoluteDirection(int i10, int i11) {
            int i12;
            int i13 = i10 & RELATIVE_DIR_FLAGS;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 >> 2;
            } else {
                int i15 = i13 >> 1;
                i14 |= (-3158065) & i15;
                i12 = (i15 & RELATIVE_DIR_FLAGS) >> 2;
            }
            return i14 | i12;
        }

        public final int getAbsoluteMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
            return convertToAbsoluteDirection(getMovementFlags(recyclerView, abstractC1122d0), C0762c1.m3952A(recyclerView));
        }

        public long getAnimationDuration(RecyclerView recyclerView, int i10, float f10, float f11) {
            RecyclerView.AbstractC1131m itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i10 == 8 ? 200L : 250L;
            }
            return i10 == 8 ? itemAnimator.m5926n() : itemAnimator.m5927o();
        }

        public int getBoundingBoxMargin() {
            return 0;
        }

        public float getMoveThreshold(RecyclerView.AbstractC1122d0 abstractC1122d0) {
            return 0.5f;
        }

        public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0);

        public float getSwipeEscapeVelocity(float f10) {
            return f10;
        }

        public float getSwipeThreshold(RecyclerView.AbstractC1122d0 abstractC1122d0) {
            return 0.5f;
        }

        public float getSwipeVelocityThreshold(float f10) {
            return f10;
        }

        public boolean hasDragFlag(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
            return (getAbsoluteMovementFlags(recyclerView, abstractC1122d0) & 16711680) != 0;
        }

        public boolean hasSwipeFlag(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
            return (getAbsoluteMovementFlags(recyclerView, abstractC1122d0) & 65280) != 0;
        }

        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
            int iSignum = (int) (((int) (((int) Math.signum(i11)) * getMaxDragScroll(recyclerView) * sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i11) * 1.0f) / i10)))) * sDragScrollInterpolator.getInterpolation(j10 <= DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS ? j10 / 2000.0f : 1.0f));
            if (iSignum == 0) {
                return i11 > 0 ? 1 : -1;
            }
            return iSignum;
        }

        public boolean isItemViewSwipeEnabled() {
            return true;
        }

        public boolean isLongPressDragEnabled() {
            return true;
        }

        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, float f10, float f11, int i10, boolean z10) {
            C1169n.f5459a.mo6352c(canvas, recyclerView, abstractC1122d0.itemView, f10, f11, i10, z10);
        }

        public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, float f10, float f11, int i10, boolean z10) {
            C1169n.f5459a.mo6353d(canvas, recyclerView, abstractC1122d0.itemView, f10, f11, i10, z10);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, List<g> list, int i10, float f10, float f11) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                g gVar = list.get(i11);
                gVar.m6349e();
                int iSave = canvas.save();
                onChildDraw(canvas, recyclerView, gVar.f5448e, gVar.f5453j, gVar.f5454k, gVar.f5449f, false);
                canvas.restoreToCount(iSave);
            }
            if (abstractC1122d0 != null) {
                int iSave2 = canvas.save();
                onChildDraw(canvas, recyclerView, abstractC1122d0, f10, f11, i10, true);
                canvas.restoreToCount(iSave2);
            }
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, List<g> list, int i10, float f10, float f11) {
            int size = list.size();
            boolean z10 = false;
            for (int i11 = 0; i11 < size; i11++) {
                g gVar = list.get(i11);
                int iSave = canvas.save();
                onChildDrawOver(canvas, recyclerView, gVar.f5448e, gVar.f5453j, gVar.f5454k, gVar.f5449f, false);
                canvas.restoreToCount(iSave);
            }
            if (abstractC1122d0 != null) {
                int iSave2 = canvas.save();
                onChildDrawOver(canvas, recyclerView, abstractC1122d0, f10, f11, i10, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i12 = size - 1; i12 >= 0; i12--) {
                g gVar2 = list.get(i12);
                boolean z11 = gVar2.f5456m;
                if (z11 && !gVar2.f5452i) {
                    list.remove(i12);
                } else if (!z11) {
                    z10 = true;
                }
            }
            if (z10) {
                recyclerView.invalidate();
            }
        }

        public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1);

        /* JADX WARN: Multi-variable type inference failed */
        public void onMoved(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, int i10, RecyclerView.AbstractC1122d0 abstractC1122d1, int i11, int i12, int i13) {
            RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof h) {
                ((h) layoutManager).prepareForDrop(abstractC1122d0.itemView, abstractC1122d1.itemView, i12, i13);
                return;
            }
            if (layoutManager.canScrollHorizontally()) {
                if (layoutManager.getDecoratedLeft(abstractC1122d1.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.scrollToPosition(i11);
                }
                if (layoutManager.getDecoratedRight(abstractC1122d1.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.scrollToPosition(i11);
                }
            }
            if (layoutManager.canScrollVertically()) {
                if (layoutManager.getDecoratedTop(abstractC1122d1.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.scrollToPosition(i11);
                }
                if (layoutManager.getDecoratedBottom(abstractC1122d1.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.scrollToPosition(i11);
                }
            }
        }

        public void onSelectedChanged(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
            if (abstractC1122d0 != null) {
                C1169n.f5459a.mo6351b(abstractC1122d0.itemView);
            }
        }

        public abstract void onSwiped(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.l$f */
    public class f extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a */
        public boolean f5442a = true;

        public f() {
        }

        /* JADX INFO: renamed from: a */
        public void m6344a() {
            this.f5442a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewM6330k;
            RecyclerView.AbstractC1122d0 childViewHolder;
            if (!this.f5442a || (viewM6330k = C1167l.this.m6330k(motionEvent)) == null || (childViewHolder = C1167l.this.f5428u.getChildViewHolder(viewM6330k)) == null) {
                return;
            }
            C1167l c1167l = C1167l.this;
            if (c1167l.f5423p.hasDragFlag(c1167l.f5428u, childViewHolder)) {
                int pointerId = motionEvent.getPointerId(0);
                int i10 = C1167l.this.f5422o;
                if (pointerId == i10) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                    float x10 = motionEvent.getX(iFindPointerIndex);
                    float y10 = motionEvent.getY(iFindPointerIndex);
                    C1167l c1167l2 = C1167l.this;
                    c1167l2.f5414g = x10;
                    c1167l2.f5415h = y10;
                    c1167l2.f5419l = LlmConfig.TEMPERATURE_MIN;
                    c1167l2.f5418k = LlmConfig.TEMPERATURE_MIN;
                    if (c1167l2.f5423p.isLongPressDragEnabled()) {
                        C1167l.this.m6341w(childViewHolder, 2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.l$g */
    public static class g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final float f5444a;

        /* JADX INFO: renamed from: b */
        public final float f5445b;

        /* JADX INFO: renamed from: c */
        public final float f5446c;

        /* JADX INFO: renamed from: d */
        public final float f5447d;

        /* JADX INFO: renamed from: e */
        public final RecyclerView.AbstractC1122d0 f5448e;

        /* JADX INFO: renamed from: f */
        public final int f5449f;

        /* JADX INFO: renamed from: g */
        public final ValueAnimator f5450g;

        /* JADX INFO: renamed from: h */
        public final int f5451h;

        /* JADX INFO: renamed from: i */
        public boolean f5452i;

        /* JADX INFO: renamed from: j */
        public float f5453j;

        /* JADX INFO: renamed from: k */
        public float f5454k;

        /* JADX INFO: renamed from: l */
        public boolean f5455l = false;

        /* JADX INFO: renamed from: m */
        public boolean f5456m = false;

        /* JADX INFO: renamed from: n */
        public float f5457n;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.l$g$a */
        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.this.m6347c(valueAnimator.getAnimatedFraction());
            }
        }

        public g(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f5449f = i11;
            this.f5451h = i10;
            this.f5448e = abstractC1122d0;
            this.f5444a = f10;
            this.f5445b = f11;
            this.f5446c = f12;
            this.f5447d = f13;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
            this.f5450g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new a());
            valueAnimatorOfFloat.setTarget(abstractC1122d0.itemView);
            valueAnimatorOfFloat.addListener(this);
            m6347c(LlmConfig.TEMPERATURE_MIN);
        }

        /* JADX INFO: renamed from: a */
        public void m6345a() {
            this.f5450g.cancel();
        }

        /* JADX INFO: renamed from: b */
        public void m6346b(long j10) {
            this.f5450g.setDuration(j10);
        }

        /* JADX INFO: renamed from: c */
        public void m6347c(float f10) {
            this.f5457n = f10;
        }

        /* JADX INFO: renamed from: d */
        public void m6348d() {
            this.f5448e.setIsRecyclable(false);
            this.f5450g.start();
        }

        /* JADX INFO: renamed from: e */
        public void m6349e() {
            float f10 = this.f5444a;
            float f11 = this.f5446c;
            if (f10 == f11) {
                this.f5453j = this.f5448e.itemView.getTranslationX();
            } else {
                this.f5453j = f10 + (this.f5457n * (f11 - f10));
            }
            float f12 = this.f5445b;
            float f13 = this.f5447d;
            if (f12 == f13) {
                this.f5454k = this.f5448e.itemView.getTranslationY();
            } else {
                this.f5454k = f12 + (this.f5457n * (f13 - f12));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            m6347c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f5456m) {
                this.f5448e.setIsRecyclable(true);
            }
            this.f5456m = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.l$h */
    public interface h {
        void prepareForDrop(View view, View view2, int i10, int i11);
    }

    public C1167l(e eVar) {
        this.f5423p = eVar;
    }

    /* JADX INFO: renamed from: h */
    private void m6318h() {
        this.f5428u.removeItemDecoration(this);
        this.f5428u.removeOnItemTouchListener(this.f5408D);
        this.f5428u.removeOnChildAttachStateChangeListener(this);
        int size = this.f5426s.size();
        while (true) {
            size--;
            List<g> list = this.f5426s;
            if (size < 0) {
                list.clear();
                this.f5433z = null;
                this.f5405A = -1;
                m6338t();
                m6343z();
                return;
            }
            g gVar = list.get(0);
            gVar.m6345a();
            this.f5423p.clearView(this.f5428u, gVar.f5448e);
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m6319p(View view, float f10, float f11, float f12, float f13) {
        return f10 >= f12 && f10 <= f12 + ((float) view.getWidth()) && f11 >= f13 && f11 <= f13 + ((float) view.getHeight());
    }

    /* JADX INFO: renamed from: x */
    private void m6320x() {
        this.f5427t = ViewConfiguration.get(this.f5428u.getContext()).getScaledTouchSlop();
        this.f5428u.addItemDecoration(this);
        this.f5428u.addOnItemTouchListener(this.f5408D);
        this.f5428u.addOnChildAttachStateChangeListener(this);
        m6342y();
    }

    /* JADX INFO: renamed from: A */
    public final int m6321A(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        if (this.f5424q == 2) {
            return 0;
        }
        int movementFlags = this.f5423p.getMovementFlags(this.f5428u, abstractC1122d0);
        int iConvertToAbsoluteDirection = (this.f5423p.convertToAbsoluteDirection(movementFlags, C0762c1.m3952A(this.f5428u)) & 65280) >> 8;
        if (iConvertToAbsoluteDirection == 0) {
            return 0;
        }
        int i10 = (movementFlags & 65280) >> 8;
        if (Math.abs(this.f5418k) > Math.abs(this.f5419l)) {
            int iM6325e = m6325e(abstractC1122d0, iConvertToAbsoluteDirection);
            if (iM6325e > 0) {
                return (i10 & iM6325e) == 0 ? e.convertToRelativeDirection(iM6325e, C0762c1.m3952A(this.f5428u)) : iM6325e;
            }
            int iM6327g = m6327g(abstractC1122d0, iConvertToAbsoluteDirection);
            if (iM6327g > 0) {
                return iM6327g;
            }
        } else {
            int iM6327g2 = m6327g(abstractC1122d0, iConvertToAbsoluteDirection);
            if (iM6327g2 > 0) {
                return iM6327g2;
            }
            int iM6325e2 = m6325e(abstractC1122d0, iConvertToAbsoluteDirection);
            if (iM6325e2 > 0) {
                return (i10 & iM6325e2) == 0 ? e.convertToRelativeDirection(iM6325e2, C0762c1.m3952A(this.f5428u)) : iM6325e2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: B */
    public void m6322B(MotionEvent motionEvent, int i10, int i11) {
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f10 = x10 - this.f5414g;
        this.f5418k = f10;
        this.f5419l = y10 - this.f5415h;
        if ((i10 & 4) == 0) {
            this.f5418k = Math.max(LlmConfig.TEMPERATURE_MIN, f10);
        }
        if ((i10 & 8) == 0) {
            this.f5418k = Math.min(LlmConfig.TEMPERATURE_MIN, this.f5418k);
        }
        if ((i10 & 1) == 0) {
            this.f5419l = Math.max(LlmConfig.TEMPERATURE_MIN, this.f5419l);
        }
        if ((i10 & 2) == 0) {
            this.f5419l = Math.min(LlmConfig.TEMPERATURE_MIN, this.f5419l);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1136r
    /* JADX INFO: renamed from: a */
    public void mo5952a(View view) {
        m6339u(view);
        RecyclerView.AbstractC1122d0 childViewHolder = this.f5428u.getChildViewHolder(view);
        if (childViewHolder == null) {
            return;
        }
        RecyclerView.AbstractC1122d0 abstractC1122d0 = this.f5413f;
        if (abstractC1122d0 != null && childViewHolder == abstractC1122d0) {
            m6341w(null, 0);
            return;
        }
        m6328i(childViewHolder, false);
        if (this.f5411d.remove(childViewHolder.itemView)) {
            this.f5423p.clearView(this.f5428u, childViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1136r
    /* JADX INFO: renamed from: b */
    public void mo5953b(View view) {
    }

    /* JADX INFO: renamed from: c */
    public final void m6323c() {
    }

    /* JADX INFO: renamed from: d */
    public void m6324d(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5428u;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m6318h();
        }
        this.f5428u = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f5416i = resources.getDimension(R$dimen.item_touch_helper_swipe_escape_velocity);
            this.f5417j = resources.getDimension(R$dimen.item_touch_helper_swipe_escape_max_velocity);
            m6320x();
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m6325e(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        if ((i10 & 12) == 0) {
            return 0;
        }
        int i11 = this.f5418k > LlmConfig.TEMPERATURE_MIN ? 8 : 4;
        VelocityTracker velocityTracker = this.f5430w;
        if (velocityTracker != null && this.f5422o > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f5423p.getSwipeVelocityThreshold(this.f5417j));
            float xVelocity = this.f5430w.getXVelocity(this.f5422o);
            float yVelocity = this.f5430w.getYVelocity(this.f5422o);
            int i12 = xVelocity > LlmConfig.TEMPERATURE_MIN ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i12 & i10) != 0 && i11 == i12 && fAbs >= this.f5423p.getSwipeEscapeVelocity(this.f5416i) && fAbs > Math.abs(yVelocity)) {
                return i12;
            }
        }
        float width = this.f5428u.getWidth() * this.f5423p.getSwipeThreshold(abstractC1122d0);
        if ((i10 & i11) == 0 || Math.abs(this.f5418k) <= width) {
            return 0;
        }
        return i11;
    }

    /* JADX INFO: renamed from: f */
    public void m6326f(int i10, MotionEvent motionEvent, int i11) {
        RecyclerView.AbstractC1122d0 abstractC1122d0M6332m;
        int absoluteMovementFlags;
        if (this.f5413f != null || i10 != 2 || this.f5424q == 2 || !this.f5423p.isItemViewSwipeEnabled() || this.f5428u.getScrollState() == 1 || (abstractC1122d0M6332m = m6332m(motionEvent)) == null || (absoluteMovementFlags = (this.f5423p.getAbsoluteMovementFlags(this.f5428u, abstractC1122d0M6332m) & 65280) >> 8) == 0) {
            return;
        }
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f10 = x10 - this.f5414g;
        float f11 = y10 - this.f5415h;
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        int i12 = this.f5427t;
        if (fAbs >= i12 || fAbs2 >= i12) {
            if (fAbs > fAbs2) {
                if (f10 < LlmConfig.TEMPERATURE_MIN && (absoluteMovementFlags & 4) == 0) {
                    return;
                }
                if (f10 > LlmConfig.TEMPERATURE_MIN && (absoluteMovementFlags & 8) == 0) {
                    return;
                }
            } else {
                if (f11 < LlmConfig.TEMPERATURE_MIN && (absoluteMovementFlags & 1) == 0) {
                    return;
                }
                if (f11 > LlmConfig.TEMPERATURE_MIN && (absoluteMovementFlags & 2) == 0) {
                    return;
                }
            }
            this.f5419l = LlmConfig.TEMPERATURE_MIN;
            this.f5418k = LlmConfig.TEMPERATURE_MIN;
            this.f5422o = motionEvent.getPointerId(0);
            m6341w(abstractC1122d0M6332m, 1);
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m6327g(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        if ((i10 & 3) == 0) {
            return 0;
        }
        int i11 = this.f5419l > LlmConfig.TEMPERATURE_MIN ? 2 : 1;
        VelocityTracker velocityTracker = this.f5430w;
        if (velocityTracker != null && this.f5422o > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f5423p.getSwipeVelocityThreshold(this.f5417j));
            float xVelocity = this.f5430w.getXVelocity(this.f5422o);
            float yVelocity = this.f5430w.getYVelocity(this.f5422o);
            int i12 = yVelocity > LlmConfig.TEMPERATURE_MIN ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i12 & i10) != 0 && i12 == i11 && fAbs >= this.f5423p.getSwipeEscapeVelocity(this.f5416i) && fAbs > Math.abs(xVelocity)) {
                return i12;
            }
        }
        float height = this.f5428u.getHeight() * this.f5423p.getSwipeThreshold(abstractC1122d0);
        if ((i10 & i11) == 0 || Math.abs(this.f5419l) <= height) {
            return 0;
        }
        return i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        rect.setEmpty();
    }

    /* JADX INFO: renamed from: i */
    public void m6328i(RecyclerView.AbstractC1122d0 abstractC1122d0, boolean z10) {
        for (int size = this.f5426s.size() - 1; size >= 0; size--) {
            g gVar = this.f5426s.get(size);
            if (gVar.f5448e == abstractC1122d0) {
                gVar.f5455l |= z10;
                if (!gVar.f5456m) {
                    gVar.m6345a();
                }
                this.f5426s.remove(size);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public g m6329j(MotionEvent motionEvent) {
        if (this.f5426s.isEmpty()) {
            return null;
        }
        View viewM6330k = m6330k(motionEvent);
        for (int size = this.f5426s.size() - 1; size >= 0; size--) {
            g gVar = this.f5426s.get(size);
            if (gVar.f5448e.itemView == viewM6330k) {
                return gVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public View m6330k(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        RecyclerView.AbstractC1122d0 abstractC1122d0 = this.f5413f;
        if (abstractC1122d0 != null) {
            View view = abstractC1122d0.itemView;
            if (m6319p(view, x10, y10, this.f5420m + this.f5418k, this.f5421n + this.f5419l)) {
                return view;
            }
        }
        for (int size = this.f5426s.size() - 1; size >= 0; size--) {
            g gVar = this.f5426s.get(size);
            View view2 = gVar.f5448e.itemView;
            if (m6319p(view2, x10, y10, gVar.f5453j, gVar.f5454k)) {
                return view2;
            }
        }
        return this.f5428u.findChildViewUnder(x10, y10);
    }

    /* JADX INFO: renamed from: l */
    public final List<RecyclerView.AbstractC1122d0> m6331l(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        RecyclerView.AbstractC1122d0 abstractC1122d1 = abstractC1122d0;
        List<RecyclerView.AbstractC1122d0> list = this.f5431x;
        if (list == null) {
            this.f5431x = new ArrayList();
            this.f5432y = new ArrayList();
        } else {
            list.clear();
            this.f5432y.clear();
        }
        int boundingBoxMargin = this.f5423p.getBoundingBoxMargin();
        int iRound = Math.round(this.f5420m + this.f5418k) - boundingBoxMargin;
        int iRound2 = Math.round(this.f5421n + this.f5419l) - boundingBoxMargin;
        int i10 = boundingBoxMargin * 2;
        int width = abstractC1122d1.itemView.getWidth() + iRound + i10;
        int height = abstractC1122d1.itemView.getHeight() + iRound2 + i10;
        int i11 = (iRound + width) / 2;
        int i12 = (iRound2 + height) / 2;
        RecyclerView.AbstractC1134p layoutManager = this.f5428u.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = layoutManager.getChildAt(i13);
            if (childAt != abstractC1122d1.itemView && childAt.getBottom() >= iRound2 && childAt.getTop() <= height && childAt.getRight() >= iRound && childAt.getLeft() <= width) {
                RecyclerView.AbstractC1122d0 childViewHolder = this.f5428u.getChildViewHolder(childAt);
                if (this.f5423p.canDropOver(this.f5428u, this.f5413f, childViewHolder)) {
                    int iAbs = Math.abs(i11 - ((childAt.getLeft() + childAt.getRight()) / 2));
                    int iAbs2 = Math.abs(i12 - ((childAt.getTop() + childAt.getBottom()) / 2));
                    int i14 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                    int size = this.f5431x.size();
                    int i15 = 0;
                    for (int i16 = 0; i16 < size && i14 > this.f5432y.get(i16).intValue(); i16++) {
                        i15++;
                    }
                    this.f5431x.add(i15, childViewHolder);
                    this.f5432y.add(i15, Integer.valueOf(i14));
                }
            }
            i13++;
            abstractC1122d1 = abstractC1122d0;
        }
        return this.f5431x;
    }

    /* JADX INFO: renamed from: m */
    public final RecyclerView.AbstractC1122d0 m6332m(MotionEvent motionEvent) {
        View viewM6330k;
        RecyclerView.AbstractC1134p layoutManager = this.f5428u.getLayoutManager();
        int i10 = this.f5422o;
        if (i10 == -1) {
            return null;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        float x10 = motionEvent.getX(iFindPointerIndex) - this.f5414g;
        float y10 = motionEvent.getY(iFindPointerIndex) - this.f5415h;
        float fAbs = Math.abs(x10);
        float fAbs2 = Math.abs(y10);
        int i11 = this.f5427t;
        if (fAbs < i11 && fAbs2 < i11) {
            return null;
        }
        if (fAbs > fAbs2 && layoutManager.canScrollHorizontally()) {
            return null;
        }
        if ((fAbs2 <= fAbs || !layoutManager.canScrollVertically()) && (viewM6330k = m6330k(motionEvent)) != null) {
            return this.f5428u.getChildViewHolder(viewM6330k);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final void m6333n(float[] fArr) {
        if ((this.f5425r & 12) != 0) {
            fArr[0] = (this.f5420m + this.f5418k) - this.f5413f.itemView.getLeft();
        } else {
            fArr[0] = this.f5413f.itemView.getTranslationX();
        }
        if ((this.f5425r & 3) != 0) {
            fArr[1] = (this.f5421n + this.f5419l) - this.f5413f.itemView.getTop();
        } else {
            fArr[1] = this.f5413f.itemView.getTranslationY();
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m6334o() {
        int size = this.f5426s.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f5426s.get(i10).f5456m) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        float f10;
        float f11;
        this.f5405A = -1;
        if (this.f5413f != null) {
            m6333n(this.f5412e);
            float[] fArr = this.f5412e;
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f5423p.onDraw(canvas, recyclerView, this.f5413f, this.f5426s, this.f5424q, f10, f11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        float f10;
        float f11;
        if (this.f5413f != null) {
            m6333n(this.f5412e);
            float[] fArr = this.f5412e;
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f5423p.onDrawOver(canvas, recyclerView, this.f5413f, this.f5426s, this.f5424q, f10, f11);
    }

    /* JADX INFO: renamed from: q */
    public void m6335q(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        if (!this.f5428u.isLayoutRequested() && this.f5424q == 2) {
            float moveThreshold = this.f5423p.getMoveThreshold(abstractC1122d0);
            int i10 = (int) (this.f5420m + this.f5418k);
            int i11 = (int) (this.f5421n + this.f5419l);
            if (Math.abs(i11 - abstractC1122d0.itemView.getTop()) >= abstractC1122d0.itemView.getHeight() * moveThreshold || Math.abs(i10 - abstractC1122d0.itemView.getLeft()) >= abstractC1122d0.itemView.getWidth() * moveThreshold) {
                List<RecyclerView.AbstractC1122d0> listM6331l = m6331l(abstractC1122d0);
                if (listM6331l.size() == 0) {
                    return;
                }
                RecyclerView.AbstractC1122d0 abstractC1122d0ChooseDropTarget = this.f5423p.chooseDropTarget(abstractC1122d0, listM6331l, i10, i11);
                if (abstractC1122d0ChooseDropTarget == null) {
                    this.f5431x.clear();
                    this.f5432y.clear();
                    return;
                }
                int absoluteAdapterPosition = abstractC1122d0ChooseDropTarget.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = abstractC1122d0.getAbsoluteAdapterPosition();
                if (this.f5423p.onMove(this.f5428u, abstractC1122d0, abstractC1122d0ChooseDropTarget)) {
                    this.f5423p.onMoved(this.f5428u, abstractC1122d0, absoluteAdapterPosition2, abstractC1122d0ChooseDropTarget, absoluteAdapterPosition, i10, i11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m6336r() {
        VelocityTracker velocityTracker = this.f5430w;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f5430w = VelocityTracker.obtain();
    }

    /* JADX INFO: renamed from: s */
    public void m6337s(g gVar, int i10) {
        this.f5428u.post(new d(gVar, i10));
    }

    /* JADX INFO: renamed from: t */
    public final void m6338t() {
        VelocityTracker velocityTracker = this.f5430w;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5430w = null;
        }
    }

    /* JADX INFO: renamed from: u */
    public void m6339u(View view) {
        if (view == this.f5433z) {
            this.f5433z = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX INFO: renamed from: v */
    public boolean m6340v() {
        int iInterpolateOutOfBoundsScroll;
        int iInterpolateOutOfBoundsScroll2;
        if (this.f5413f == null) {
            this.f5410F = Long.MIN_VALUE;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f5410F;
        long j11 = j10 == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j10;
        RecyclerView.AbstractC1134p layoutManager = this.f5428u.getLayoutManager();
        if (this.f5409E == null) {
            this.f5409E = new Rect();
        }
        layoutManager.calculateItemDecorationsForChild(this.f5413f.itemView, this.f5409E);
        if (layoutManager.canScrollHorizontally()) {
            int i10 = (int) (this.f5420m + this.f5418k);
            int paddingLeft = (i10 - this.f5409E.left) - this.f5428u.getPaddingLeft();
            float f10 = this.f5418k;
            if ((f10 >= LlmConfig.TEMPERATURE_MIN || paddingLeft >= 0) && (f10 <= LlmConfig.TEMPERATURE_MIN || (paddingLeft = ((i10 + this.f5413f.itemView.getWidth()) + this.f5409E.right) - (this.f5428u.getWidth() - this.f5428u.getPaddingRight())) <= 0)) {
                iInterpolateOutOfBoundsScroll = 0;
            } else {
                iInterpolateOutOfBoundsScroll = paddingLeft;
            }
        } else {
            iInterpolateOutOfBoundsScroll = 0;
        }
        if (layoutManager.canScrollVertically()) {
            int i11 = (int) (this.f5421n + this.f5419l);
            iInterpolateOutOfBoundsScroll2 = (i11 - this.f5409E.top) - this.f5428u.getPaddingTop();
            float f11 = this.f5419l;
            if ((f11 >= LlmConfig.TEMPERATURE_MIN || iInterpolateOutOfBoundsScroll2 >= 0) && (f11 <= LlmConfig.TEMPERATURE_MIN || (iInterpolateOutOfBoundsScroll2 = ((i11 + this.f5413f.itemView.getHeight()) + this.f5409E.bottom) - (this.f5428u.getHeight() - this.f5428u.getPaddingBottom())) <= 0)) {
                iInterpolateOutOfBoundsScroll2 = 0;
            }
        } else {
            iInterpolateOutOfBoundsScroll2 = 0;
        }
        if (iInterpolateOutOfBoundsScroll != 0) {
            iInterpolateOutOfBoundsScroll = this.f5423p.interpolateOutOfBoundsScroll(this.f5428u, this.f5413f.itemView.getWidth(), iInterpolateOutOfBoundsScroll, this.f5428u.getWidth(), j11);
        }
        int i12 = iInterpolateOutOfBoundsScroll;
        if (iInterpolateOutOfBoundsScroll2 != 0) {
            iInterpolateOutOfBoundsScroll2 = this.f5423p.interpolateOutOfBoundsScroll(this.f5428u, this.f5413f.itemView.getHeight(), iInterpolateOutOfBoundsScroll2, this.f5428u.getHeight(), j11);
        }
        if (i12 == 0 && iInterpolateOutOfBoundsScroll2 == 0) {
            this.f5410F = Long.MIN_VALUE;
            return false;
        }
        if (this.f5410F == Long.MIN_VALUE) {
            this.f5410F = jCurrentTimeMillis;
        }
        this.f5428u.scrollBy(i12, iInterpolateOutOfBoundsScroll2);
        return true;
    }

    /* JADX INFO: renamed from: w */
    public void m6341w(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        boolean z10;
        float fSignum;
        float fSignum2;
        if (abstractC1122d0 == this.f5413f && i10 == this.f5424q) {
            return;
        }
        this.f5410F = Long.MIN_VALUE;
        int i11 = this.f5424q;
        m6328i(abstractC1122d0, true);
        this.f5424q = i10;
        if (i10 == 2) {
            if (abstractC1122d0 == null) {
                C16412h0.m82600a("Must pass a ViewHolder when dragging");
                return;
            } else {
                this.f5433z = abstractC1122d0.itemView;
                m6323c();
            }
        }
        int i12 = (1 << ((i10 * 8) + 8)) - 1;
        RecyclerView.AbstractC1122d0 abstractC1122d1 = this.f5413f;
        boolean z11 = false;
        if (abstractC1122d1 != null) {
            if (abstractC1122d1.itemView.getParent() != null) {
                int iM6321A = i11 == 2 ? 0 : m6321A(abstractC1122d1);
                m6338t();
                int i13 = 4;
                if (iM6321A == 1 || iM6321A == 2) {
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f5419l) * this.f5428u.getHeight();
                } else if (iM6321A == 4 || iM6321A == 8 || iM6321A == 16 || iM6321A == 32) {
                    fSignum2 = 0.0f;
                    fSignum = Math.signum(this.f5418k) * this.f5428u.getWidth();
                } else {
                    fSignum = 0.0f;
                    fSignum2 = 0.0f;
                }
                if (i11 == 2) {
                    i13 = 8;
                } else if (iM6321A > 0) {
                    i13 = 2;
                }
                m6333n(this.f5412e);
                float[] fArr = this.f5412e;
                float f10 = fArr[0];
                float f11 = fArr[1];
                z10 = false;
                c cVar = new c(abstractC1122d1, i13, i11, f10, f11, fSignum, fSignum2, iM6321A, abstractC1122d1);
                cVar.m6346b(this.f5423p.getAnimationDuration(this.f5428u, i13, fSignum - f10, fSignum2 - f11));
                this.f5426s.add(cVar);
                cVar.m6348d();
                z11 = true;
            } else {
                z10 = false;
                m6339u(abstractC1122d1.itemView);
                this.f5423p.clearView(this.f5428u, abstractC1122d1);
                z11 = false;
            }
            this.f5413f = null;
        } else {
            z10 = false;
        }
        if (abstractC1122d0 != null) {
            this.f5425r = (this.f5423p.getAbsoluteMovementFlags(this.f5428u, abstractC1122d0) & i12) >> (this.f5424q * 8);
            this.f5420m = abstractC1122d0.itemView.getLeft();
            this.f5421n = abstractC1122d0.itemView.getTop();
            this.f5413f = abstractC1122d0;
            if (i10 == 2) {
                abstractC1122d0.itemView.performHapticFeedback(z10 ? 1 : 0);
            }
        }
        ViewParent parent = this.f5428u.getParent();
        if (parent != null) {
            if (this.f5413f != null) {
                z10 = true;
            }
            parent.requestDisallowInterceptTouchEvent(z10);
        }
        if (!z11) {
            this.f5428u.getLayoutManager().requestSimpleAnimationsInNextLayout();
        }
        this.f5423p.onSelectedChanged(this.f5413f, this.f5424q);
        this.f5428u.invalidate();
    }

    /* JADX INFO: renamed from: y */
    public final void m6342y() {
        this.f5407C = new f();
        this.f5406B = new C0826s(this.f5428u.getContext(), this.f5407C);
    }

    /* JADX INFO: renamed from: z */
    public final void m6343z() {
        f fVar = this.f5407C;
        if (fVar != null) {
            fVar.m6344a();
            this.f5407C = null;
        }
        if (this.f5406B != null) {
            this.f5406B = null;
        }
    }
}
