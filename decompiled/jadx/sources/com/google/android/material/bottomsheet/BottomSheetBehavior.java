package com.google.android.material.bottomsheet;

import ag.C0214h;
import ag.C0218l;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.customview.view.AbsSavedState;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.p055ar.C3091e0;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10412w;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p269d.C12910b;
import p447l1.C15613h;
import p490n6.C16412h0;
import p503o1.C16638a;
import p646u1.C18939t;
import p646u1.InterfaceC18942w;
import p681vf.C19498f;
import p681vf.InterfaceC19494b;
import p731xf.C20156c;
import p744y1.C20379c;

/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0734c<V> implements InterfaceC19494b {

    /* JADX INFO: renamed from: i0 */
    public static final int f62433i0 = R$style.Widget_Design_BottomSheet_Modal;

    /* JADX INFO: renamed from: A */
    public boolean f62434A;

    /* JADX INFO: renamed from: B */
    public final BottomSheetBehavior<V>.C10310h f62435B;

    /* JADX INFO: renamed from: C */
    public ValueAnimator f62436C;

    /* JADX INFO: renamed from: D */
    public int f62437D;

    /* JADX INFO: renamed from: E */
    public int f62438E;

    /* JADX INFO: renamed from: F */
    public int f62439F;

    /* JADX INFO: renamed from: G */
    public float f62440G;

    /* JADX INFO: renamed from: H */
    public int f62441H;

    /* JADX INFO: renamed from: I */
    public float f62442I;

    /* JADX INFO: renamed from: J */
    public boolean f62443J;

    /* JADX INFO: renamed from: K */
    public boolean f62444K;

    /* JADX INFO: renamed from: L */
    public boolean f62445L;

    /* JADX INFO: renamed from: M */
    public int f62446M;

    /* JADX INFO: renamed from: N */
    public int f62447N;

    /* JADX INFO: renamed from: O */
    public C20379c f62448O;

    /* JADX INFO: renamed from: P */
    public boolean f62449P;

    /* JADX INFO: renamed from: Q */
    public int f62450Q;

    /* JADX INFO: renamed from: R */
    public boolean f62451R;

    /* JADX INFO: renamed from: S */
    public float f62452S;

    /* JADX INFO: renamed from: T */
    public int f62453T;

    /* JADX INFO: renamed from: U */
    public int f62454U;

    /* JADX INFO: renamed from: V */
    public int f62455V;

    /* JADX INFO: renamed from: W */
    public WeakReference<V> f62456W;

    /* JADX INFO: renamed from: X */
    public WeakReference<View> f62457X;

    /* JADX INFO: renamed from: Y */
    public WeakReference<View> f62458Y;

    /* JADX INFO: renamed from: Z */
    public final ArrayList<AbstractC10309g> f62459Z;

    /* JADX INFO: renamed from: a */
    public int f62460a;

    /* JADX INFO: renamed from: a0 */
    public VelocityTracker f62461a0;

    /* JADX INFO: renamed from: b */
    public boolean f62462b;

    /* JADX INFO: renamed from: b0 */
    public C19498f f62463b0;

    /* JADX INFO: renamed from: c */
    public boolean f62464c;

    /* JADX INFO: renamed from: c0 */
    public int f62465c0;

    /* JADX INFO: renamed from: d */
    public float f62466d;

    /* JADX INFO: renamed from: d0 */
    public int f62467d0;

    /* JADX INFO: renamed from: e */
    public int f62468e;

    /* JADX INFO: renamed from: e0 */
    public boolean f62469e0;

    /* JADX INFO: renamed from: f */
    public int f62470f;

    /* JADX INFO: renamed from: f0 */
    public Map<View, Integer> f62471f0;

    /* JADX INFO: renamed from: g */
    public boolean f62472g;

    /* JADX INFO: renamed from: g0 */
    public final SparseIntArray f62473g0;

    /* JADX INFO: renamed from: h */
    public int f62474h;

    /* JADX INFO: renamed from: h0 */
    public final C20379c.c f62475h0;

    /* JADX INFO: renamed from: i */
    public int f62476i;

    /* JADX INFO: renamed from: j */
    public C0214h f62477j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f62478k;

    /* JADX INFO: renamed from: l */
    public int f62479l;

    /* JADX INFO: renamed from: m */
    public int f62480m;

    /* JADX INFO: renamed from: n */
    public int f62481n;

    /* JADX INFO: renamed from: o */
    public boolean f62482o;

    /* JADX INFO: renamed from: p */
    public boolean f62483p;

    /* JADX INFO: renamed from: q */
    public boolean f62484q;

    /* JADX INFO: renamed from: r */
    public boolean f62485r;

    /* JADX INFO: renamed from: s */
    public boolean f62486s;

    /* JADX INFO: renamed from: t */
    public boolean f62487t;

    /* JADX INFO: renamed from: u */
    public boolean f62488u;

    /* JADX INFO: renamed from: v */
    public boolean f62489v;

    /* JADX INFO: renamed from: w */
    public int f62490w;

    /* JADX INFO: renamed from: x */
    public int f62491x;

    /* JADX INFO: renamed from: y */
    public boolean f62492y;

    /* JADX INFO: renamed from: z */
    public C0218l f62493z;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    public class RunnableC10303a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f62494a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f62495b;

        public RunnableC10303a(View view, int i10) {
            this.f62494a = view;
            this.f62495b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m59849Z0(this.f62494a, this.f62495b, false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    public class C10304b extends AnimatorListenerAdapter {
        public C10304b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.m59842S0(5);
            WeakReference<V> weakReference = BottomSheetBehavior.this.f62456W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            BottomSheetBehavior.this.f62456W.get().requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    public class C10305c implements ValueAnimator.AnimatorUpdateListener {
        public C10305c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f62477j != null) {
                BottomSheetBehavior.this.f62477j.m967c0(fFloatValue);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    public class C10306d implements C10412w.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f62499a;

        public C10306d(boolean z10) {
            this.f62499a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.C10412w.c
        /* JADX INFO: renamed from: a */
        public C0758b2 mo59804a(View view, C0758b2 c0758b2, C10412w.d dVar) {
            boolean z10;
            C15613h c15613hM3866f = c0758b2.m3866f(C0758b2.l.m3928g());
            C15613h c15613hM3866f2 = c0758b2.m3866f(C0758b2.l.m3925d());
            BottomSheetBehavior.this.f62491x = c15613hM3866f.f83545b;
            boolean zM60789h = C10412w.m60789h(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f62483p) {
                BottomSheetBehavior.this.f62490w = c0758b2.m3869i();
                paddingBottom = dVar.f63233d + BottomSheetBehavior.this.f62490w;
            }
            if (BottomSheetBehavior.this.f62484q) {
                paddingLeft = (zM60789h ? dVar.f63232c : dVar.f63230a) + c15613hM3866f.f83544a;
            }
            if (BottomSheetBehavior.this.f62485r) {
                paddingRight = (zM60789h ? dVar.f63230a : dVar.f63232c) + c15613hM3866f.f83546c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f62487t) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = c15613hM3866f.f83544a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.f62488u) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = c15613hM3866f.f83546c;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f62489v) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = c15613hM3866f.f83545b;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f62499a) {
                BottomSheetBehavior.this.f62481n = c15613hM3866f2.f83547d;
            }
            if (!BottomSheetBehavior.this.f62483p && !this.f62499a) {
                return c0758b2;
            }
            BottomSheetBehavior.this.m59862e1(false);
            return c0758b2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    public class C10307e extends C20379c.c {

        /* JADX INFO: renamed from: a */
        public long f62501a;

        public C10307e() {
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: a */
        public int mo4632a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: b */
        public int mo4633b(View view, int i10, int i11) {
            return C16638a.m83414b(i10, BottomSheetBehavior.this.m59874q0(), mo59887e(view));
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: e */
        public int mo59887e(View view) {
            boolean zM59866i0 = BottomSheetBehavior.this.m59866i0();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return zM59866i0 ? bottomSheetBehavior.f62455V : bottomSheetBehavior.f62441H;
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: j */
        public void mo4639j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.f62445L) {
                BottomSheetBehavior.this.m59842S0(1);
            }
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: k */
        public void mo4640k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.m59871n0(i11);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: l */
        public void mo4641l(View view, float f10, float f11) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i10 = 6;
            if (f11 < LlmConfig.TEMPERATURE_MIN) {
                if (bottomSheetBehavior.f62462b) {
                    i10 = 3;
                } else {
                    int top = view.getTop();
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f62501a;
                    boolean zM59847X0 = BottomSheetBehavior.this.m59847X0();
                    BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                    if (zM59847X0) {
                        if (!bottomSheetBehavior2.m59844U0(jCurrentTimeMillis, (top * 100.0f) / bottomSheetBehavior2.f62455V)) {
                            i10 = 4;
                        }
                    } else if (top <= bottomSheetBehavior2.f62439F) {
                    }
                    i10 = 3;
                }
            } else if (bottomSheetBehavior.f62443J && bottomSheetBehavior.m59846W0(view, f11)) {
                if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.f62468e) || m59888n(view)) {
                    i10 = 5;
                } else if (BottomSheetBehavior.this.f62462b || Math.abs(view.getTop() - BottomSheetBehavior.this.m59874q0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f62439F)) {
                    i10 = 3;
                }
            } else if (f11 == LlmConfig.TEMPERATURE_MIN || Math.abs(f10) > Math.abs(f11)) {
                int top2 = view.getTop();
                boolean z10 = BottomSheetBehavior.this.f62462b;
                BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                if (!z10) {
                    int i11 = bottomSheetBehavior3.f62439F;
                    if (top2 < i11) {
                        if (top2 < Math.abs(top2 - bottomSheetBehavior3.f62441H)) {
                            i10 = 3;
                        } else if (BottomSheetBehavior.this.m59847X0()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top2 - i11) >= Math.abs(top2 - BottomSheetBehavior.this.f62441H) || BottomSheetBehavior.this.m59847X0()) {
                        i10 = 4;
                    }
                } else if (Math.abs(top2 - bottomSheetBehavior3.f62438E) < Math.abs(top2 - BottomSheetBehavior.this.f62441H)) {
                    i10 = 3;
                } else {
                    i10 = 4;
                }
            } else if (BottomSheetBehavior.this.f62462b) {
                i10 = 4;
            } else {
                int top3 = view.getTop();
                if (Math.abs(top3 - BottomSheetBehavior.this.f62439F) >= Math.abs(top3 - BottomSheetBehavior.this.f62441H) || BottomSheetBehavior.this.m59847X0()) {
                    i10 = 4;
                }
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.m59849Z0(view, i10, bottomSheetBehavior4.m59848Y0());
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: m */
        public boolean mo4642m(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f62446M;
            if (i11 == 1 || bottomSheetBehavior.f62469e0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f62465c0 == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.f62458Y;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f62501a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f62456W;
            return weakReference2 != null && weakReference2.get() == view;
        }

        /* JADX INFO: renamed from: n */
        public final boolean m59888n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f62455V + bottomSheetBehavior.m59874q0()) / 2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    public class C10308f implements InterfaceC18942w {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f62503a;

        public C10308f(int i10) {
            this.f62503a = i10;
        }

        @Override // p646u1.InterfaceC18942w
        /* JADX INFO: renamed from: a */
        public boolean mo4625a(View view, InterfaceC18942w.a aVar) {
            BottomSheetBehavior.this.m59841R0(this.f62503a);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    public static abstract class AbstractC10309g {
        /* JADX INFO: renamed from: a */
        public void m59889a(View view) {
        }

        /* JADX INFO: renamed from: b */
        public abstract void m59890b(View view, float f10);

        /* JADX INFO: renamed from: c */
        public abstract void m59891c(View view, int i10);
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f62460a = 0;
        this.f62462b = true;
        this.f62464c = false;
        this.f62479l = -1;
        this.f62480m = -1;
        this.f62435B = new C10310h(this, null);
        this.f62440G = 0.5f;
        this.f62442I = -1.0f;
        this.f62445L = true;
        this.f62446M = 4;
        this.f62447N = 4;
        this.f62452S = 0.1f;
        this.f62459Z = new ArrayList<>();
        this.f62467d0 = -1;
        this.f62473g0 = new SparseIntArray();
        this.f62475h0 = new C10307e();
        this.f62476i = context.getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_backgroundTint)) {
            this.f62478k = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.BottomSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.f62493z = C0218l.m1013e(context, attributeSet, R$attr.bottomSheetStyle, f62433i0).m1053m();
        }
        m59869l0(context);
        m59870m0();
        this.f62442I = typedArrayObtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_android_maxWidth)) {
            m59835L0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_android_maxWidth, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_android_maxHeight)) {
            m59834K0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_android_maxHeight, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (typedValuePeekValue == null || (i10 = typedValuePeekValue.data) != -1) {
            m59836M0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        } else {
            m59836M0(i10);
        }
        m59833J0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        m59831H0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        m59830G0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        m59840Q0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        m59828E0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        m59838O0(typedArrayObtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        m59832I0(typedArrayObtainStyledAttributes.getFloat(R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            m59829F0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
        } else {
            m59829F0(typedValuePeekValue2.data);
        }
        m59839P0(typedArrayObtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, 500));
        this.f62483p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f62484q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.f62485r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.f62486s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.f62487t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.f62488u = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.f62489v = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        this.f62492y = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f62466d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: A0 */
    public final void m59824A0(View view, C18939t.a aVar, int i10) {
        C0762c1.m4011k0(view, aVar, null, m59868k0(i10));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: B */
    public void mo3704B(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.mo3704B(coordinatorLayout, v10, savedState.getSuperState());
        m59826C0(savedState);
        int i10 = savedState.state;
        if (i10 == 1 || i10 == 2) {
            this.f62446M = 4;
            this.f62447N = 4;
        } else {
            this.f62446M = i10;
            this.f62447N = i10;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final void m59825B0() {
        this.f62465c0 = -1;
        this.f62467d0 = -1;
        VelocityTracker velocityTracker = this.f62461a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f62461a0 = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: C */
    public Parcelable mo3705C(CoordinatorLayout coordinatorLayout, V v10) {
        return new SavedState(super.mo3705C(coordinatorLayout, v10), (BottomSheetBehavior<?>) this);
    }

    /* JADX INFO: renamed from: C0 */
    public final void m59826C0(SavedState savedState) {
        int i10 = this.f62460a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f62470f = savedState.peekHeight;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f62462b = savedState.fitToContents;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.f62443J = savedState.hideable;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.f62444K = savedState.skipCollapsed;
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m59827D0(V v10, Runnable runnable) {
        if (m59882y0(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: E */
    public boolean mo3707E(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
        this.f62450Q = 0;
        this.f62451R = false;
        return (i10 & 2) != 0;
    }

    /* JADX INFO: renamed from: E0 */
    public void m59828E0(boolean z10) {
        this.f62445L = z10;
    }

    /* JADX INFO: renamed from: F0 */
    public void m59829F0(int i10) {
        if (i10 < 0) {
            C16412h0.m82600a("offset must be greater than or equal to 0");
        } else {
            this.f62437D = i10;
            m59857c1(this.f62446M, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: G */
    public void mo3709G(CoordinatorLayout coordinatorLayout, V v10, View view, int i10) {
        WeakReference<View> weakReference;
        int i11 = 3;
        if (v10.getTop() == m59874q0()) {
            m59842S0(3);
            return;
        }
        if (!m59883z0() || ((weakReference = this.f62458Y) != null && view == weakReference.get() && this.f62451R)) {
            if (this.f62450Q > 0) {
                if (!this.f62462b && v10.getTop() > this.f62439F) {
                    i11 = 6;
                }
            } else if (this.f62443J && m59846W0(v10, m59876s0())) {
                i11 = 5;
            } else if (this.f62450Q == 0) {
                int top = v10.getTop();
                if (!this.f62462b) {
                    int i12 = this.f62439F;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.f62441H)) {
                            if (m59847X0()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.f62441H)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.f62438E) >= Math.abs(top - this.f62441H)) {
                    i11 = 4;
                }
            } else {
                if (!this.f62462b) {
                    int top2 = v10.getTop();
                    if (Math.abs(top2 - this.f62439F) < Math.abs(top2 - this.f62441H)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            m59849Z0(v10, i11, false);
            this.f62451R = false;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public void m59830G0(boolean z10) {
        if (this.f62462b == z10) {
            return;
        }
        this.f62462b = z10;
        if (this.f62456W != null) {
            m59856c0();
        }
        m59842S0((this.f62462b && this.f62446M == 6) ? 3 : this.f62446M);
        m59857c1(this.f62446M, true);
        m59851a1();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: H */
    public boolean mo3710H(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f62446M == 1 && actionMasked == 0) {
            return true;
        }
        if (m59845V0()) {
            this.f62448O.m96118F(motionEvent);
        }
        if (actionMasked == 0) {
            m59825B0();
        }
        if (this.f62461a0 == null) {
            this.f62461a0 = VelocityTracker.obtain();
        }
        this.f62461a0.addMovement(motionEvent);
        if (m59845V0() && actionMasked == 2 && !this.f62449P && Math.abs(this.f62467d0 - motionEvent.getY()) > this.f62448O.m96154z()) {
            this.f62448O.m96132b(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f62449P;
    }

    /* JADX INFO: renamed from: H0 */
    public void m59831H0(boolean z10) {
        this.f62482o = z10;
    }

    /* JADX INFO: renamed from: I0 */
    public void m59832I0(float f10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN || f10 >= 1.0f) {
            C16412h0.m82600a("ratio must be a float value between 0 and 1");
            return;
        }
        this.f62440G = f10;
        if (this.f62456W != null) {
            m59861e0();
        }
    }

    /* JADX INFO: renamed from: J0 */
    public void m59833J0(boolean z10) {
        if (this.f62443J != z10) {
            this.f62443J = z10;
            if (!z10 && this.f62446M == 5) {
                m59841R0(4);
            }
            m59851a1();
        }
    }

    /* JADX INFO: renamed from: K0 */
    public void m59834K0(int i10) {
        this.f62480m = i10;
    }

    /* JADX INFO: renamed from: L0 */
    public void m59835L0(int i10) {
        this.f62479l = i10;
    }

    /* JADX INFO: renamed from: M0 */
    public void m59836M0(int i10) {
        m59837N0(i10, false);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m59837N0(int i10, boolean z10) {
        boolean z11 = this.f62472g;
        if (i10 == -1) {
            if (z11) {
                return;
            } else {
                this.f62472g = true;
            }
        } else {
            if (!z11 && this.f62470f == i10) {
                return;
            }
            this.f62472g = false;
            this.f62470f = Math.max(0, i10);
        }
        m59862e1(z10);
    }

    /* JADX INFO: renamed from: O0 */
    public void m59838O0(int i10) {
        this.f62460a = i10;
    }

    /* JADX INFO: renamed from: P0 */
    public void m59839P0(int i10) {
        this.f62468e = i10;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m59840Q0(boolean z10) {
        this.f62444K = z10;
    }

    /* JADX INFO: renamed from: R0 */
    public void m59841R0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!this.f62443J && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f62462b && m59875r0(i10) <= this.f62438E) ? 3 : i10;
        WeakReference<V> weakReference = this.f62456W;
        if (weakReference == null || weakReference.get() == null) {
            m59842S0(i10);
        } else {
            V v10 = this.f62456W.get();
            m59827D0(v10, new RunnableC10303a(v10, i11));
        }
    }

    /* JADX INFO: renamed from: S0 */
    public void m59842S0(int i10) {
        V v10;
        if (this.f62446M == i10) {
            return;
        }
        this.f62446M = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.f62443J && i10 == 5)) {
            this.f62447N = i10;
        }
        WeakReference<V> weakReference = this.f62456W;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            m59860d1(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            m59860d1(false);
        }
        m59857c1(i10, true);
        for (int i11 = 0; i11 < this.f62459Z.size(); i11++) {
            this.f62459Z.get(i11).m59891c(v10, i10);
        }
        m59851a1();
    }

    /* JADX INFO: renamed from: T0 */
    public final void m59843T0(View view) {
        boolean z10 = (Build.VERSION.SDK_INT < 29 || m59879v0() || this.f62472g) ? false : true;
        if (this.f62483p || this.f62484q || this.f62485r || this.f62487t || this.f62488u || this.f62489v || z10) {
            C10412w.m60783b(view, new C10306d(z10));
        }
    }

    /* JADX INFO: renamed from: U0 */
    public boolean m59844U0(long j10, float f10) {
        return false;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m59845V0() {
        if (this.f62448O != null) {
            return this.f62445L || this.f62446M == 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m59846W0(View view, float f10) {
        if (this.f62444K) {
            return true;
        }
        if (m59881x0() && view.getTop() >= this.f62441H) {
            return Math.abs((((float) view.getTop()) + (f10 * this.f62452S)) - ((float) this.f62441H)) / ((float) m59864g0()) > 0.5f;
        }
        return false;
    }

    /* JADX INFO: renamed from: X0 */
    public boolean m59847X0() {
        return false;
    }

    /* JADX INFO: renamed from: Y0 */
    public boolean m59848Y0() {
        return true;
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m59849Z0(View view, int i10, boolean z10) {
        int iM59875r0 = m59875r0(i10);
        C20379c c20379c = this.f62448O;
        if (c20379c == null || (!z10 ? c20379c.m96129Q(view, view.getLeft(), iM59875r0) : c20379c.m96127O(view.getLeft(), iM59875r0))) {
            m59842S0(i10);
            return;
        }
        m59842S0(2);
        m59857c1(i10, true);
        this.f62435B.m59894c(i10);
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: a */
    public void mo59850a(C12910b c12910b) {
        C19498f c19498f = this.f62463b0;
        if (c19498f == null) {
            return;
        }
        c19498f.m93670l(c12910b);
    }

    /* JADX INFO: renamed from: a1 */
    public final void m59851a1() {
        WeakReference<V> weakReference = this.f62456W;
        if (weakReference != null) {
            m59854b1(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.f62457X;
        if (weakReference2 != null) {
            m59854b1(weakReference2.get(), 1);
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: b */
    public void mo59852b() {
        C19498f c19498f = this.f62463b0;
        if (c19498f == null) {
            return;
        }
        c19498f.m93664f();
    }

    /* JADX INFO: renamed from: b0 */
    public final int m59853b0(View view, int i10, int i11) {
        return C0762c1.m3994c(view, view.getResources().getString(i10), m59868k0(i11));
    }

    /* JADX INFO: renamed from: b1 */
    public final void m59854b1(View view, int i10) {
        if (view == null) {
            return;
        }
        m59867j0(view, i10);
        if (!this.f62462b && this.f62446M != 6) {
            this.f62473g0.put(i10, m59853b0(view, R$string.bottomsheet_action_expand_halfway, 6));
        }
        if (this.f62443J && m59881x0() && this.f62446M != 5) {
            m59824A0(view, C18939t.a.f96193y, 5);
        }
        int i11 = this.f62446M;
        if (i11 == 3) {
            m59824A0(view, C18939t.a.f96192x, this.f62462b ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            m59824A0(view, C18939t.a.f96191w, this.f62462b ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            m59824A0(view, C18939t.a.f96192x, 4);
            m59824A0(view, C18939t.a.f96191w, 3);
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: c */
    public void mo59855c() {
        C19498f c19498f = this.f62463b0;
        if (c19498f == null) {
            return;
        }
        C12910b c12910bM93650c = c19498f.m93650c();
        if (c12910bM93650c == null || Build.VERSION.SDK_INT < 34) {
            m59841R0(this.f62443J ? 5 : 4);
            return;
        }
        boolean z10 = this.f62443J;
        C19498f c19498f2 = this.f62463b0;
        if (z10) {
            c19498f2.m93666h(c12910bM93650c, new C10304b());
        } else {
            c19498f2.m93667i(c12910bM93650c, null);
            m59841R0(4);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m59856c0() {
        int iM59864g0 = m59864g0();
        boolean z10 = this.f62462b;
        int i10 = this.f62455V;
        if (z10) {
            this.f62441H = Math.max(i10 - iM59864g0, this.f62438E);
        } else {
            this.f62441H = i10 - iM59864g0;
        }
    }

    /* JADX INFO: renamed from: c1 */
    public final void m59857c1(int i10, boolean z10) {
        boolean zM59878u0;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.f62434A == (zM59878u0 = m59878u0()) || this.f62477j == null) {
            return;
        }
        this.f62434A = zM59878u0;
        if (!z10 || (valueAnimator = this.f62436C) == null) {
            ValueAnimator valueAnimator2 = this.f62436C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f62436C.cancel();
            }
            this.f62477j.m967c0(this.f62434A ? m59863f0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f62436C.reverse();
        } else {
            this.f62436C.setFloatValues(this.f62477j.m997y(), zM59878u0 ? m59863f0() : 1.0f);
            this.f62436C.start();
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: d */
    public void mo59858d(C12910b c12910b) {
        C19498f c19498f = this.f62463b0;
        if (c19498f == null) {
            return;
        }
        c19498f.m93668j(c12910b);
    }

    /* JADX INFO: renamed from: d0 */
    public final float m59859d0(float f10, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > LlmConfig.TEMPERATURE_MIN && f10 > LlmConfig.TEMPERATURE_MIN) {
                return radius / f10;
            }
        }
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m59860d1(boolean z10) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.f62456W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f62471f0 != null) {
                    return;
                } else {
                    this.f62471f0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f62456W.get()) {
                    if (z10) {
                        this.f62471f0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f62464c) {
                            C0762c1.m4037x0(childAt, 4);
                        }
                    } else if (this.f62464c && (map = this.f62471f0) != null && map.containsKey(childAt)) {
                        C0762c1.m4037x0(childAt, this.f62471f0.get(childAt).intValue());
                    }
                }
            }
            if (!z10) {
                this.f62471f0 = null;
            } else if (this.f62464c) {
                this.f62456W.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m59861e0() {
        this.f62439F = (int) (this.f62455V * (1.0f - this.f62440G));
    }

    /* JADX INFO: renamed from: e1 */
    public final void m59862e1(boolean z10) {
        V v10;
        if (this.f62456W != null) {
            m59856c0();
            if (this.f62446M != 4 || (v10 = this.f62456W.get()) == null) {
                return;
            }
            if (z10) {
                m59841R0(4);
            } else {
                v10.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final float m59863f0() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        if (this.f62477j == null || (weakReference = this.f62456W) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        return (!m59877t0() || (rootWindowInsets = this.f62456W.get().getRootWindowInsets()) == null) ? LlmConfig.TEMPERATURE_MIN : Math.max(m59859d0(this.f62477j.m949J(), rootWindowInsets.getRoundedCorner(0)), m59859d0(this.f62477j.m950K(), rootWindowInsets.getRoundedCorner(1)));
    }

    /* JADX INFO: renamed from: g0 */
    public final int m59864g0() {
        int i10;
        if (this.f62472g) {
            return Math.min(Math.max(this.f62474h, this.f62455V - ((this.f62454U * 9) / 16)), this.f62453T) + this.f62490w;
        }
        return (this.f62482o || this.f62483p || (i10 = this.f62481n) <= 0) ? this.f62470f + this.f62490w : Math.max(this.f62470f, i10 + this.f62476i);
    }

    /* JADX INFO: renamed from: h0 */
    public final float m59865h0(int i10) {
        float f10;
        float fM59874q0;
        int i11 = this.f62441H;
        if (i10 > i11 || i11 == m59874q0()) {
            int i12 = this.f62441H;
            f10 = i12 - i10;
            fM59874q0 = this.f62455V - i12;
        } else {
            int i13 = this.f62441H;
            f10 = i13 - i10;
            fM59874q0 = i13 - m59874q0();
        }
        return f10 / fM59874q0;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m59866i0() {
        return m59880w0() && m59881x0();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m59867j0(View view, int i10) {
        if (view == null) {
            return;
        }
        C0762c1.m4007i0(view, 524288);
        C0762c1.m4007i0(view, RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
        C0762c1.m4007i0(view, 1048576);
        int i11 = this.f62473g0.get(i10, -1);
        if (i11 != -1) {
            C0762c1.m4007i0(view, i11);
            this.f62473g0.delete(i10);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: k */
    public void mo3717k(CoordinatorLayout.C0737f c0737f) {
        super.mo3717k(c0737f);
        this.f62456W = null;
        this.f62448O = null;
        this.f62463b0 = null;
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC18942w m59868k0(int i10) {
        return new C10308f(i10);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m59869l0(Context context) {
        if (this.f62493z == null) {
            return;
        }
        C0214h c0214h = new C0214h(this.f62493z);
        this.f62477j = c0214h;
        c0214h.m956Q(context);
        ColorStateList colorStateList = this.f62478k;
        if (colorStateList != null) {
            this.f62477j.m966b0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f62477j.setTint(typedValue.data);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m59870m0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m59863f0(), 1.0f);
        this.f62436C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f62436C.addUpdateListener(new C10305c());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: n */
    public void mo3720n() {
        super.mo3720n();
        this.f62456W = null;
        this.f62448O = null;
        this.f62463b0 = null;
    }

    /* JADX INFO: renamed from: n0 */
    public void m59871n0(int i10) {
        V v10 = this.f62456W.get();
        if (v10 == null || this.f62459Z.isEmpty()) {
            return;
        }
        float fM59865h0 = m59865h0(i10);
        for (int i11 = 0; i11 < this.f62459Z.size(); i11++) {
            this.f62459Z.get(i11).m59890b(v10, fM59865h0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: o */
    public boolean mo3721o(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        int i10;
        C20379c c20379c;
        if (!v10.isShown() || !this.f62445L) {
            this.f62449P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m59825B0();
        }
        if (this.f62461a0 == null) {
            this.f62461a0 = VelocityTracker.obtain();
        }
        this.f62461a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f62467d0 = (int) motionEvent.getY();
            if (this.f62446M != 2) {
                WeakReference<View> weakReference = this.f62458Y;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.m3694u(view, x10, this.f62467d0)) {
                    this.f62465c0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f62469e0 = true;
                }
            }
            this.f62449P = this.f62465c0 == -1 && !coordinatorLayout.m3694u(v10, x10, this.f62467d0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f62469e0 = false;
            this.f62465c0 = -1;
            if (this.f62449P) {
                this.f62449P = false;
                return false;
            }
        }
        if (!this.f62449P && (c20379c = this.f62448O) != null && c20379c.m96128P(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f62458Y;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.f62449P || this.f62446M == 1 || coordinatorLayout.m3694u(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f62448O == null || (i10 = this.f62467d0) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.f62448O.m96154z())) ? false : true;
    }

    /* JADX INFO: renamed from: o0 */
    public View m59872o0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (C0762c1.m3984U(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewM59872o0 = m59872o0(viewGroup.getChildAt(i10));
                if (viewM59872o0 != null) {
                    return viewM59872o0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: p */
    public boolean mo3722p(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        if (C0762c1.m4036x(coordinatorLayout) && !C0762c1.m4036x(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.f62456W == null) {
            this.f62474h = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            m59843T0(v10);
            C0762c1.m3969I0(v10, new C10311a(v10));
            this.f62456W = new WeakReference<>(v10);
            this.f62463b0 = new C19498f(v10);
            C0214h c0214h = this.f62477j;
            if (c0214h != null) {
                C0762c1.m4027s0(v10, c0214h);
                C0214h c0214h2 = this.f62477j;
                float fM4032v = this.f62442I;
                if (fM4032v == -1.0f) {
                    fM4032v = C0762c1.m4032v(v10);
                }
                c0214h2.m965a0(fM4032v);
            } else {
                ColorStateList colorStateList = this.f62478k;
                if (colorStateList != null) {
                    C0762c1.m4029t0(v10, colorStateList);
                }
            }
            m59851a1();
            if (C0762c1.m4038y(v10) == 0) {
                C0762c1.m4037x0(v10, 1);
            }
        }
        if (this.f62448O == null) {
            this.f62448O = C20379c.m96112o(coordinatorLayout, this.f62475h0);
        }
        int top = v10.getTop();
        coordinatorLayout.m3664C(v10, i10);
        this.f62454U = coordinatorLayout.getWidth();
        this.f62455V = coordinatorLayout.getHeight();
        int height = v10.getHeight();
        this.f62453T = height;
        int iMin = this.f62455V;
        int i11 = iMin - height;
        int i12 = this.f62491x;
        if (i11 < i12) {
            boolean z10 = this.f62486s;
            int i13 = this.f62480m;
            if (z10) {
                if (i13 != -1) {
                    iMin = Math.min(iMin, i13);
                }
                this.f62453T = iMin;
            } else {
                int iMin2 = iMin - i12;
                if (i13 != -1) {
                    iMin2 = Math.min(iMin2, i13);
                }
                this.f62453T = iMin2;
            }
        }
        this.f62438E = Math.max(0, this.f62455V - this.f62453T);
        m59861e0();
        m59856c0();
        int i14 = this.f62446M;
        if (i14 == 3) {
            C0762c1.m3989Z(v10, m59874q0());
        } else if (i14 == 6) {
            C0762c1.m3989Z(v10, this.f62439F);
        } else if (this.f62443J && i14 == 5) {
            C0762c1.m3989Z(v10, this.f62455V);
        } else if (i14 == 4) {
            C0762c1.m3989Z(v10, this.f62441H);
        } else if (i14 == 1 || i14 == 2) {
            C0762c1.m3989Z(v10, top - v10.getTop());
        }
        m59857c1(this.f62446M, false);
        this.f62458Y = new WeakReference<>(m59872o0(v10));
        for (int i15 = 0; i15 < this.f62459Z.size(); i15++) {
            this.f62459Z.get(i15).m59889a(v10);
        }
        return true;
    }

    /* JADX INFO: renamed from: p0 */
    public final int m59873p0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), MemoryConstants.f12967GB);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: q */
    public boolean mo3723q(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(m59873p0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f62479l, marginLayoutParams.width), m59873p0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f62480m, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: q0 */
    public int m59874q0() {
        if (this.f62462b) {
            return this.f62438E;
        }
        return Math.max(this.f62437D, this.f62486s ? 0 : this.f62491x);
    }

    /* JADX INFO: renamed from: r0 */
    public final int m59875r0(int i10) {
        if (i10 == 3) {
            return m59874q0();
        }
        if (i10 == 4) {
            return this.f62441H;
        }
        if (i10 == 5) {
            return this.f62455V;
        }
        if (i10 == 6) {
            return this.f62439F;
        }
        C3091e0.m13616a("Invalid state to get top offset: ", i10);
        return 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: s */
    public boolean mo3725s(CoordinatorLayout coordinatorLayout, V v10, View view, float f10, float f11) {
        WeakReference<View> weakReference;
        return m59883z0() && (weakReference = this.f62458Y) != null && view == weakReference.get() && (this.f62446M != 3 || super.mo3725s(coordinatorLayout, v10, view, f10, f11));
    }

    /* JADX INFO: renamed from: s0 */
    public final float m59876s0() {
        VelocityTracker velocityTracker = this.f62461a0;
        if (velocityTracker == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f62466d);
        return this.f62461a0.getYVelocity(this.f62465c0);
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m59877t0() {
        WeakReference<V> weakReference = this.f62456W;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            this.f62456W.get().getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: u */
    public void mo3727u(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f62458Y;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!m59883z0() || view == view2) {
            int top = v10.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (i13 < m59874q0()) {
                    int iM59874q0 = top - m59874q0();
                    iArr[1] = iM59874q0;
                    C0762c1.m3989Z(v10, -iM59874q0);
                    m59842S0(3);
                } else {
                    if (!this.f62445L) {
                        return;
                    }
                    iArr[1] = i11;
                    C0762c1.m3989Z(v10, -i11);
                    m59842S0(1);
                }
            } else if (i11 < 0 && !view.canScrollVertically(-1)) {
                if (i13 > this.f62441H && !m59866i0()) {
                    int i14 = top - this.f62441H;
                    iArr[1] = i14;
                    C0762c1.m3989Z(v10, -i14);
                    m59842S0(4);
                } else {
                    if (!this.f62445L) {
                        return;
                    }
                    iArr[1] = i11;
                    C0762c1.m3989Z(v10, -i11);
                    m59842S0(1);
                }
            }
            m59871n0(v10.getTop());
            this.f62450Q = i11;
            this.f62451R = true;
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m59878u0() {
        if (this.f62446M == 3) {
            return this.f62492y || m59877t0();
        }
        return false;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m59879v0() {
        return this.f62482o;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m59880w0() {
        return this.f62443J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: x */
    public void mo3730x(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m59881x0() {
        return true;
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m59882y0(V v10) {
        ViewParent parent = v10.getParent();
        return parent != null && parent.isLayoutRequested() && C0762c1.m3982S(v10);
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m59883z0() {
        return true;
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$h */
    public class C10310h {

        /* JADX INFO: renamed from: a */
        public int f62505a;

        /* JADX INFO: renamed from: b */
        public boolean f62506b;

        /* JADX INFO: renamed from: c */
        public final Runnable f62507c;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$h$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C10310h.this.f62506b = false;
                C20379c c20379c = BottomSheetBehavior.this.f62448O;
                if (c20379c != null && c20379c.m96143m(true)) {
                    C10310h c10310h = C10310h.this;
                    c10310h.m59894c(c10310h.f62505a);
                    return;
                }
                C10310h c10310h2 = C10310h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f62446M == 2) {
                    bottomSheetBehavior.m59842S0(c10310h2.f62505a);
                }
            }
        }

        public C10310h() {
            this.f62507c = new a();
        }

        /* JADX INFO: renamed from: c */
        public void m59894c(int i10) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.f62456W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f62505a = i10;
            if (this.f62506b) {
                return;
            }
            C0762c1.m4003g0(BottomSheetBehavior.this.f62456W.get(), this.f62507c);
            this.f62506b = true;
        }

        public /* synthetic */ C10310h(BottomSheetBehavior bottomSheetBehavior, RunnableC10303a runnableC10303a) {
            this();
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10302a();
        boolean fitToContents;
        boolean hideable;
        int peekHeight;
        boolean skipCollapsed;
        final int state;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState$a */
        public class C10302a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.state = parcel.readInt();
            this.peekHeight = parcel.readInt();
            this.fitToContents = parcel.readInt() == 1;
            this.hideable = parcel.readInt() == 1;
            this.skipCollapsed = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.state);
            parcel.writeInt(this.peekHeight);
            parcel.writeInt(this.fitToContents ? 1 : 0);
            parcel.writeInt(this.hideable ? 1 : 0);
            parcel.writeInt(this.skipCollapsed ? 1 : 0);
        }

        public SavedState(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.state = bottomSheetBehavior.f62446M;
            this.peekHeight = bottomSheetBehavior.f62470f;
            this.fitToContents = bottomSheetBehavior.f62462b;
            this.hideable = bottomSheetBehavior.f62443J;
            this.skipCollapsed = bottomSheetBehavior.f62444K;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i10) {
            super(parcelable);
            this.state = i10;
        }
    }

    public BottomSheetBehavior() {
        this.f62460a = 0;
        this.f62462b = true;
        this.f62464c = false;
        this.f62479l = -1;
        this.f62480m = -1;
        this.f62435B = new C10310h(this, null);
        this.f62440G = 0.5f;
        this.f62442I = -1.0f;
        this.f62445L = true;
        this.f62446M = 4;
        this.f62447N = 4;
        this.f62452S = 0.1f;
        this.f62459Z = new ArrayList<>();
        this.f62467d0 = -1;
        this.f62473g0 = new SparseIntArray();
        this.f62475h0 = new C10307e();
    }
}
