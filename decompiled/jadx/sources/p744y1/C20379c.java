package p744y1;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.C0762c1;
import com.baidu.platform.comapi.UIMsg;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import p382i1.C14435a;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: y1.c */
/* JADX INFO: loaded from: classes.dex */
public class C20379c {

    /* JADX INFO: renamed from: x */
    public static final Interpolator f100426x = new a();

    /* JADX INFO: renamed from: a */
    public int f100427a;

    /* JADX INFO: renamed from: b */
    public int f100428b;

    /* JADX INFO: renamed from: d */
    public float[] f100430d;

    /* JADX INFO: renamed from: e */
    public float[] f100431e;

    /* JADX INFO: renamed from: f */
    public float[] f100432f;

    /* JADX INFO: renamed from: g */
    public float[] f100433g;

    /* JADX INFO: renamed from: h */
    public int[] f100434h;

    /* JADX INFO: renamed from: i */
    public int[] f100435i;

    /* JADX INFO: renamed from: j */
    public int[] f100436j;

    /* JADX INFO: renamed from: k */
    public int f100437k;

    /* JADX INFO: renamed from: l */
    public VelocityTracker f100438l;

    /* JADX INFO: renamed from: m */
    public float f100439m;

    /* JADX INFO: renamed from: n */
    public float f100440n;

    /* JADX INFO: renamed from: o */
    public int f100441o;

    /* JADX INFO: renamed from: p */
    public final int f100442p;

    /* JADX INFO: renamed from: q */
    public int f100443q;

    /* JADX INFO: renamed from: r */
    public OverScroller f100444r;

    /* JADX INFO: renamed from: s */
    public final c f100445s;

    /* JADX INFO: renamed from: t */
    public View f100446t;

    /* JADX INFO: renamed from: u */
    public boolean f100447u;

    /* JADX INFO: renamed from: v */
    public final ViewGroup f100448v;

    /* JADX INFO: renamed from: c */
    public int f100429c = -1;

    /* JADX INFO: renamed from: w */
    public final Runnable f100449w = new b();

    /* JADX INFO: renamed from: y1.c$a */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: y1.c$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20379c.this.m96123K(0);
        }
    }

    /* JADX INFO: renamed from: y1.c$c */
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract int mo4632a(View view, int i10, int i11);

        /* JADX INFO: renamed from: b */
        public abstract int mo4633b(View view, int i10, int i11);

        /* JADX INFO: renamed from: c */
        public int m96155c(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: d */
        public int mo4634d(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public int mo59887e(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: f */
        public void mo4635f(int i10, int i11) {
        }

        /* JADX INFO: renamed from: g */
        public boolean mo4636g(int i10) {
            return false;
        }

        /* JADX INFO: renamed from: h */
        public void mo4637h(int i10, int i11) {
        }

        /* JADX INFO: renamed from: i */
        public void mo4638i(View view, int i10) {
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo4639j(int i10);

        /* JADX INFO: renamed from: k */
        public abstract void mo4640k(View view, int i10, int i11, int i12, int i13);

        /* JADX INFO: renamed from: l */
        public abstract void mo4641l(View view, float f10, float f11);

        /* JADX INFO: renamed from: m */
        public abstract boolean mo4642m(View view, int i10);
    }

    public C20379c(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            C16412h0.m82600a("Parent view may not be null");
            throw null;
        }
        if (cVar == null) {
            C16412h0.m82600a("Callback may not be null");
            throw null;
        }
        this.f100448v = viewGroup;
        this.f100445s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f100442p = i10;
        this.f100441o = i10;
        this.f100428b = viewConfiguration.getScaledTouchSlop();
        this.f100439m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f100440n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f100444r = new OverScroller(context, f100426x);
    }

    /* JADX INFO: renamed from: n */
    public static C20379c m96111n(ViewGroup viewGroup, float f10, c cVar) {
        C20379c c20379cM96112o = m96112o(viewGroup, cVar);
        c20379cM96112o.f100428b = (int) (c20379cM96112o.f100428b * (1.0f / f10));
        return c20379cM96112o;
    }

    /* JADX INFO: renamed from: o */
    public static C20379c m96112o(ViewGroup viewGroup, c cVar) {
        return new C20379c(viewGroup.getContext(), viewGroup, cVar);
    }

    /* JADX INFO: renamed from: A */
    public int m96113A() {
        return this.f100427a;
    }

    /* JADX INFO: renamed from: B */
    public boolean m96114B(int i10, int i11) {
        return m96117E(this.f100446t, i10, i11);
    }

    /* JADX INFO: renamed from: C */
    public boolean m96115C(int i10) {
        return ((1 << i10) & this.f100437k) != 0;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m96116D(int i10) {
        if (m96115C(i10)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* JADX INFO: renamed from: E */
    public boolean m96117E(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    /* JADX INFO: renamed from: F */
    public void m96118F(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m96131a();
        }
        if (this.f100438l == null) {
            this.f100438l = VelocityTracker.obtain();
        }
        this.f100438l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM96148t = m96148t((int) x10, (int) y10);
            m96121I(x10, y10, pointerId);
            m96130R(viewM96148t, pointerId);
            int i12 = this.f100434h[pointerId];
            int i13 = this.f100443q;
            if ((i12 & i13) != 0) {
                this.f100445s.mo4637h(i12 & i13, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f100427a == 1) {
                m96119G();
            }
            m96131a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f100427a == 1) {
                if (m96116D(this.f100429c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f100429c);
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f100432f;
                    int i14 = this.f100429c;
                    int i15 = (int) (x11 - fArr[i14]);
                    int i16 = (int) (y11 - this.f100433g[i14]);
                    m96146r(this.f100446t.getLeft() + i15, this.f100446t.getTop() + i16, i15, i16);
                    m96122J(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i11 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i11);
                if (m96116D(pointerId2)) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f100430d[pointerId2];
                    float f11 = y12 - this.f100431e[pointerId2];
                    m96120H(f10, f11, pointerId2);
                    if (this.f100427a != 1) {
                        View viewM96148t2 = m96148t((int) x12, (int) y12);
                        if (m96136f(viewM96148t2, f10, f11) && m96130R(viewM96148t2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i11++;
            }
            m96122J(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f100427a == 1) {
                m96144p(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            }
            m96131a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            m96121I(x13, y13, pointerId3);
            if (this.f100427a != 0) {
                if (m96114B((int) x13, (int) y13)) {
                    m96130R(this.f100446t, pointerId3);
                    return;
                }
                return;
            } else {
                m96130R(m96148t((int) x13, (int) y13), pointerId3);
                int i17 = this.f100434h[pointerId3];
                int i18 = this.f100443q;
                if ((i17 & i18) != 0) {
                    this.f100445s.mo4637h(i17 & i18, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f100427a == 1 && pointerId4 == this.f100429c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f100429c) {
                    View viewM96148t3 = m96148t((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.f100446t;
                    if (viewM96148t3 == view && m96130R(view, pointerId5)) {
                        i10 = this.f100429c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                m96119G();
            }
        }
        m96140j(pointerId4);
    }

    /* JADX INFO: renamed from: G */
    public final void m96119G() {
        this.f100438l.computeCurrentVelocity(1000, this.f100439m);
        m96144p(m96137g(this.f100438l.getXVelocity(this.f100429c), this.f100440n, this.f100439m), m96137g(this.f100438l.getYVelocity(this.f100429c), this.f100440n, this.f100439m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [y1.c$c] */
    /* JADX WARN: Type inference failed for: r4v2 */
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
    /* JADX INFO: renamed from: H */
    public final void m96120H(float f10, float f11, int i10) {
        boolean zM96133c = m96133c(f10, f11, i10, 1);
        ?? r10 = zM96133c;
        if (m96133c(f11, f10, i10, 4)) {
            r10 = (zM96133c ? 1 : 0) | 4;
        }
        ?? r11 = r10;
        if (m96133c(f10, f11, i10, 2)) {
            r11 = (r10 == true ? 1 : 0) | 2;
        }
        ?? r12 = r11;
        if (m96133c(f11, f10, i10, 8)) {
            r12 = (r11 == true ? 1 : 0) | 8;
        }
        if (r12 != 0) {
            int[] iArr = this.f100435i;
            iArr[i10] = (iArr[i10] | r12) == true ? 1 : 0;
            this.f100445s.mo4635f(r12, i10);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m96121I(float f10, float f11, int i10) {
        m96147s(i10);
        float[] fArr = this.f100430d;
        this.f100432f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f100431e;
        this.f100433g[i10] = f11;
        fArr2[i10] = f11;
        this.f100434h[i10] = m96153y((int) f10, (int) f11);
        this.f100437k |= 1 << i10;
    }

    /* JADX INFO: renamed from: J */
    public final void m96122J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (m96116D(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f100432f[pointerId] = x10;
                this.f100433g[pointerId] = y10;
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public void m96123K(int i10) {
        this.f100448v.removeCallbacks(this.f100449w);
        if (this.f100427a != i10) {
            this.f100427a = i10;
            this.f100445s.mo4639j(i10);
            if (this.f100427a == 0) {
                this.f100446t = null;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public void m96124L(int i10) {
        this.f100441o = i10;
    }

    /* JADX INFO: renamed from: M */
    public void m96125M(int i10) {
        this.f100443q = i10;
    }

    /* JADX INFO: renamed from: N */
    public void m96126N(float f10) {
        this.f100440n = f10;
    }

    /* JADX INFO: renamed from: O */
    public boolean m96127O(int i10, int i11) {
        if (this.f100447u) {
            return m96149u(i10, i11, (int) this.f100438l.getXVelocity(this.f100429c), (int) this.f100438l.getYVelocity(this.f100429c));
        }
        C18248r0.m88772a("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX INFO: renamed from: P */
    public boolean m96128P(MotionEvent motionEvent) {
        View viewM96148t;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m96131a();
        }
        if (this.f100438l == null) {
            this.f100438l = VelocityTracker.obtain();
        }
        this.f100438l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            m96121I(x10, y10, pointerId);
            View viewM96148t2 = m96148t((int) x10, (int) y10);
            if (viewM96148t2 == this.f100446t && this.f100427a == 2) {
                m96130R(viewM96148t2, pointerId);
            }
            int i10 = this.f100434h[pointerId];
            int i11 = this.f100443q;
            if ((i10 & i11) != 0) {
                this.f100445s.mo4637h(i10 & i11, pointerId);
            }
        } else if (actionMasked == 1) {
            m96131a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                m96131a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                m96121I(x11, y11, pointerId2);
                int i12 = this.f100427a;
                if (i12 == 0) {
                    int i13 = this.f100434h[pointerId2];
                    int i14 = this.f100443q;
                    if ((i13 & i14) != 0) {
                        this.f100445s.mo4637h(i13 & i14, pointerId2);
                    }
                } else if (i12 == 2 && (viewM96148t = m96148t((int) x11, (int) y11)) == this.f100446t) {
                    m96130R(viewM96148t, pointerId2);
                }
            } else if (actionMasked == 6) {
                m96140j(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f100430d != null && this.f100431e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i15 = 0; i15 < pointerCount; i15++) {
                int pointerId3 = motionEvent.getPointerId(i15);
                if (m96116D(pointerId3)) {
                    float x12 = motionEvent.getX(i15);
                    float y12 = motionEvent.getY(i15);
                    float f10 = x12 - this.f100430d[pointerId3];
                    float f11 = y12 - this.f100431e[pointerId3];
                    View viewM96148t3 = m96148t((int) x12, (int) y12);
                    boolean z10 = viewM96148t3 != null && m96136f(viewM96148t3, f10, f11);
                    if (!z10) {
                        m96120H(f10, f11, pointerId3);
                        if (this.f100427a != 1) {
                            break;
                        }
                    } else {
                        int left = viewM96148t3.getLeft();
                        int i16 = (int) f10;
                        int iMo4632a = this.f100445s.mo4632a(viewM96148t3, left + i16, i16);
                        int top = viewM96148t3.getTop();
                        int i17 = (int) f11;
                        int iMo4633b = this.f100445s.mo4633b(viewM96148t3, top + i17, i17);
                        int iMo4634d = this.f100445s.mo4634d(viewM96148t3);
                        int iMo59887e = this.f100445s.mo59887e(viewM96148t3);
                        if ((iMo4634d == 0 || (iMo4634d > 0 && iMo4632a == left)) && (iMo59887e == 0 || (iMo59887e > 0 && iMo4633b == top))) {
                            break;
                        }
                        m96120H(f10, f11, pointerId3);
                        if (this.f100427a != 1 || (z10 && m96130R(viewM96148t3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m96122J(motionEvent);
        }
        return this.f100427a == 1;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m96129Q(View view, int i10, int i11) {
        this.f100446t = view;
        this.f100429c = -1;
        boolean zM96149u = m96149u(i10, i11, 0, 0);
        if (!zM96149u && this.f100427a == 0 && this.f100446t != null) {
            this.f100446t = null;
        }
        return zM96149u;
    }

    /* JADX INFO: renamed from: R */
    public boolean m96130R(View view, int i10) {
        if (view == this.f100446t && this.f100429c == i10) {
            return true;
        }
        if (view == null || !this.f100445s.mo4642m(view, i10)) {
            return false;
        }
        this.f100429c = i10;
        m96132b(view, i10);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m96131a() {
        this.f100429c = -1;
        m96139i();
        VelocityTracker velocityTracker = this.f100438l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f100438l = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m96132b(View view, int i10) {
        if (view.getParent() != this.f100448v) {
            C14435a.m75372a("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (", this.f100448v, ")");
            return;
        }
        this.f100446t = view;
        this.f100429c = i10;
        this.f100445s.mo4638i(view, i10);
        m96123K(1);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m96133c(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f100434h[i10] & i11) == i11 && (this.f100443q & i11) != 0 && (this.f100436j[i10] & i11) != i11 && (this.f100435i[i10] & i11) != i11) {
            int i12 = this.f100428b;
            if (fAbs > i12 || fAbs2 > i12) {
                if (fAbs < fAbs2 * 0.5f && this.f100445s.mo4636g(i11)) {
                    int[] iArr = this.f100436j;
                    iArr[i10] = iArr[i10] | i11;
                    return false;
                }
                if ((this.f100435i[i10] & i11) == 0 && fAbs > this.f100428b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m96134d(int i10) {
        int length = this.f100430d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (m96135e(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean m96135e(int i10, int i11) {
        if (!m96115C(i11)) {
            return false;
        }
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        float f10 = this.f100432f[i11] - this.f100430d[i11];
        float f11 = this.f100433g[i11] - this.f100431e[i11];
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i12 = this.f100428b;
            return f12 > ((float) (i12 * i12));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f100428b);
        }
        return z11 && Math.abs(f11) > ((float) this.f100428b);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m96136f(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f100445s.mo4634d(view) > 0;
        boolean z11 = this.f100445s.mo59887e(view) > 0;
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i10 = this.f100428b;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f100428b);
        }
        return z11 && Math.abs(f11) > ((float) this.f100428b);
    }

    /* JADX INFO: renamed from: g */
    public final float m96137g(float f10, float f11, float f12) {
        float fAbs = Math.abs(f10);
        if (fAbs < f11) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (fAbs > f12) {
            return f10 > LlmConfig.TEMPERATURE_MIN ? f12 : -f12;
        }
        return f10;
    }

    /* JADX INFO: renamed from: h */
    public final int m96138h(int i10, int i11, int i12) {
        int iAbs = Math.abs(i10);
        if (iAbs < i11) {
            return 0;
        }
        if (iAbs > i12) {
            return i10 > 0 ? i12 : -i12;
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final void m96139i() {
        float[] fArr = this.f100430d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, LlmConfig.TEMPERATURE_MIN);
        Arrays.fill(this.f100431e, LlmConfig.TEMPERATURE_MIN);
        Arrays.fill(this.f100432f, LlmConfig.TEMPERATURE_MIN);
        Arrays.fill(this.f100433g, LlmConfig.TEMPERATURE_MIN);
        Arrays.fill(this.f100434h, 0);
        Arrays.fill(this.f100435i, 0);
        Arrays.fill(this.f100436j, 0);
        this.f100437k = 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m96140j(int i10) {
        if (this.f100430d == null || !m96115C(i10)) {
            return;
        }
        this.f100430d[i10] = 0.0f;
        this.f100431e[i10] = 0.0f;
        this.f100432f[i10] = 0.0f;
        this.f100433g[i10] = 0.0f;
        this.f100434h[i10] = 0;
        this.f100435i[i10] = 0;
        this.f100436j[i10] = 0;
        this.f100437k = (~(1 << i10)) & this.f100437k;
    }

    /* JADX INFO: renamed from: k */
    public final int m96141k(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f100448v.getWidth();
        float f10 = width / 2;
        float fM96145q = f10 + (m96145q(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM96145q / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), UIMsg.MSG_MAP_PANO_DATA);
    }

    /* JADX INFO: renamed from: l */
    public final int m96142l(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int iM96138h = m96138h(i12, (int) this.f100440n, (int) this.f100439m);
        int iM96138h2 = m96138h(i13, (int) this.f100440n, (int) this.f100439m);
        int iAbs = Math.abs(i10);
        int iAbs2 = Math.abs(i11);
        int iAbs3 = Math.abs(iM96138h);
        int iAbs4 = Math.abs(iM96138h2);
        int i14 = iAbs3 + iAbs4;
        int i15 = iAbs + iAbs2;
        if (iM96138h != 0) {
            f10 = iAbs3;
            f11 = i14;
        } else {
            f10 = iAbs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (iM96138h2 != 0) {
            f12 = iAbs4;
            f13 = i14;
        } else {
            f12 = iAbs2;
            f13 = i15;
        }
        return (int) ((m96141k(i10, iM96138h, this.f100445s.mo4634d(view)) * f14) + (m96141k(i11, iM96138h2, this.f100445s.mo59887e(view)) * (f12 / f13)));
    }

    /* JADX INFO: renamed from: m */
    public boolean m96143m(boolean z10) {
        if (this.f100427a == 2) {
            boolean zComputeScrollOffset = this.f100444r.computeScrollOffset();
            int currX = this.f100444r.getCurrX();
            int currY = this.f100444r.getCurrY();
            int left = currX - this.f100446t.getLeft();
            int top = currY - this.f100446t.getTop();
            if (left != 0) {
                C0762c1.m3988Y(this.f100446t, left);
            }
            if (top != 0) {
                C0762c1.m3989Z(this.f100446t, top);
            }
            if (left != 0 || top != 0) {
                this.f100445s.mo4640k(this.f100446t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f100444r.getFinalX() && currY == this.f100444r.getFinalY()) {
                this.f100444r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.f100448v.post(this.f100449w);
                } else {
                    m96123K(0);
                }
            }
        }
        return this.f100427a == 2;
    }

    /* JADX INFO: renamed from: p */
    public final void m96144p(float f10, float f11) {
        this.f100447u = true;
        this.f100445s.mo4641l(this.f100446t, f10, f11);
        this.f100447u = false;
        if (this.f100427a == 1) {
            m96123K(0);
        }
    }

    /* JADX INFO: renamed from: q */
    public final float m96145q(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    /* JADX INFO: renamed from: r */
    public final void m96146r(int i10, int i11, int i12, int i13) {
        int left = this.f100446t.getLeft();
        int top = this.f100446t.getTop();
        if (i12 != 0) {
            i10 = this.f100445s.mo4632a(this.f100446t, i10, i12);
            C0762c1.m3988Y(this.f100446t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f100445s.mo4633b(this.f100446t, i11, i13);
            C0762c1.m3989Z(this.f100446t, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f100445s.mo4640k(this.f100446t, i14, i15, i14 - left, i15 - top);
    }

    /* JADX INFO: renamed from: s */
    public final void m96147s(int i10) {
        float[] fArr = this.f100430d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f100431e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f100432f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f100433g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f100434h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f100435i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f100436j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f100430d = fArr2;
            this.f100431e = fArr3;
            this.f100432f = fArr4;
            this.f100433g = fArr5;
            this.f100434h = iArr;
            this.f100435i = iArr2;
            this.f100436j = iArr3;
        }
    }

    /* JADX INFO: renamed from: t */
    public View m96148t(int i10, int i11) {
        for (int childCount = this.f100448v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f100448v.getChildAt(this.f100445s.m96155c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m96149u(int i10, int i11, int i12, int i13) {
        int left = this.f100446t.getLeft();
        int top = this.f100446t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f100444r.abortAnimation();
            m96123K(0);
            return false;
        }
        this.f100444r.startScroll(left, top, i14, i15, m96142l(this.f100446t, i14, i15, i12, i13));
        m96123K(2);
        return true;
    }

    /* JADX INFO: renamed from: v */
    public View m96150v() {
        return this.f100446t;
    }

    /* JADX INFO: renamed from: w */
    public int m96151w() {
        return this.f100442p;
    }

    /* JADX INFO: renamed from: x */
    public int m96152x() {
        return this.f100441o;
    }

    /* JADX INFO: renamed from: y */
    public final int m96153y(int i10, int i11) {
        int i12 = i10 < this.f100448v.getLeft() + this.f100441o ? 1 : 0;
        if (i11 < this.f100448v.getTop() + this.f100441o) {
            i12 |= 4;
        }
        if (i10 > this.f100448v.getRight() - this.f100441o) {
            i12 |= 2;
        }
        return i11 > this.f100448v.getBottom() - this.f100441o ? i12 | 8 : i12;
    }

    /* JADX INFO: renamed from: z */
    public int m96154z() {
        return this.f100428b;
    }
}
