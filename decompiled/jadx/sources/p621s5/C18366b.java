package p621s5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.R$id;
import java.util.Map;

/* JADX INFO: renamed from: s5.b */
/* JADX INFO: loaded from: classes.dex */
public class C18366b extends AbstractC18382j {

    /* JADX INFO: renamed from: Q */
    public static final String[] f93762Q = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: R */
    public static final Property<i, PointF> f93763R = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: S */
    public static final Property<i, PointF> f93764S = new b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: T */
    public static final Property<View, PointF> f93765T = new c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: U */
    public static final Property<View, PointF> f93766U = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: V */
    public static final Property<View, PointF> f93767V = new e(PointF.class, "position");

    /* JADX INFO: renamed from: W */
    public static final C18378h f93768W = new C18378h();

    /* JADX INFO: renamed from: P */
    public boolean f93769P = false;

    /* JADX INFO: renamed from: s5.b$a */
    public class a extends Property<i, PointF> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.m89182c(pointF);
        }
    }

    /* JADX INFO: renamed from: s5.b$b */
    public class b extends Property<i, PointF> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.m89180a(pointF);
        }
    }

    /* JADX INFO: renamed from: s5.b$c */
    public class c extends Property<View, PointF> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C18365a0.m89153d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: s5.b$d */
    public class d extends Property<View, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C18365a0.m89153d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: s5.b$e */
    public class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            C18365a0.m89153d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: s5.b$f */
    public class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ i f93770a;
        private final i mViewBounds;

        public f(i iVar) {
            this.f93770a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: renamed from: s5.b$h */
    public static class h extends C18394q {

        /* JADX INFO: renamed from: a */
        public boolean f93786a = false;

        /* JADX INFO: renamed from: b */
        public final ViewGroup f93787b;

        public h(ViewGroup viewGroup) {
            this.f93787b = viewGroup;
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: a */
        public void mo89175a(AbstractC18382j abstractC18382j) {
            C18403z.m89332b(this.f93787b, false);
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: b */
        public void mo89176b(AbstractC18382j abstractC18382j) {
            C18403z.m89332b(this.f93787b, false);
            this.f93786a = true;
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
            if (!this.f93786a) {
                C18403z.m89332b(this.f93787b, false);
            }
            abstractC18382j.mo89243a0(this);
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: l */
        public void mo89179l(AbstractC18382j abstractC18382j) {
            C18403z.m89332b(this.f93787b, true);
        }
    }

    /* JADX INFO: renamed from: s5.b$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public int f93788a;

        /* JADX INFO: renamed from: b */
        public int f93789b;

        /* JADX INFO: renamed from: c */
        public int f93790c;

        /* JADX INFO: renamed from: d */
        public int f93791d;

        /* JADX INFO: renamed from: e */
        public final View f93792e;

        /* JADX INFO: renamed from: f */
        public int f93793f;

        /* JADX INFO: renamed from: g */
        public int f93794g;

        public i(View view) {
            this.f93792e = view;
        }

        /* JADX INFO: renamed from: a */
        public void m89180a(PointF pointF) {
            this.f93790c = Math.round(pointF.x);
            this.f93791d = Math.round(pointF.y);
            int i10 = this.f93794g + 1;
            this.f93794g = i10;
            if (this.f93793f == i10) {
                m89181b();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m89181b() {
            C18365a0.m89153d(this.f93792e, this.f93788a, this.f93789b, this.f93790c, this.f93791d);
            this.f93793f = 0;
            this.f93794g = 0;
        }

        /* JADX INFO: renamed from: c */
        public void m89182c(PointF pointF) {
            this.f93788a = Math.round(pointF.x);
            this.f93789b = Math.round(pointF.y);
            int i10 = this.f93793f + 1;
            this.f93793f = i10;
            if (i10 == this.f93794g) {
                m89181b();
            }
        }
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: I */
    public String[] mo89162I() {
        return f93762Q;
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: L */
    public boolean mo89163L() {
        return true;
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: i */
    public void mo60761i(C18400w c18400w) {
        m89164o0(c18400w);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: l */
    public void mo60762l(C18400w c18400w) {
        Rect rect;
        m89164o0(c18400w);
        if (!this.f93769P || (rect = (Rect) c18400w.f93929b.getTag(R$id.transition_clip)) == null) {
            return;
        }
        c18400w.f93928a.put("android:changeBounds:clip", rect);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m89164o0(C18400w c18400w) {
        View view = c18400w.f93929b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c18400w.f93928a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c18400w.f93928a.put("android:changeBounds:parent", c18400w.f93929b.getParent());
        if (this.f93769P) {
            c18400w.f93928a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: p */
    public Animator mo60763p(ViewGroup viewGroup, C18400w c18400w, C18400w c18400w2) {
        int i10;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorM89326c;
        if (c18400w == null || c18400w2 == null) {
            return null;
        }
        Map<String, Object> map = c18400w.f93928a;
        Map<String, Object> map2 = c18400w2.f93928a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = c18400w2.f93929b;
        Rect rect2 = (Rect) c18400w.f93928a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) c18400w2.f93928a.get("android:changeBounds:bounds");
        int i12 = rect2.left;
        int i13 = rect3.left;
        int i14 = rect2.top;
        int i15 = rect3.top;
        int i16 = rect2.right;
        int i17 = rect3.right;
        int i18 = rect2.bottom;
        int i19 = rect3.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect4 = (Rect) c18400w.f93928a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) c18400w2.f93928a.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        int i24 = i10;
        if (i24 <= 0) {
            return null;
        }
        if (this.f93769P) {
            C18365a0.m89153d(view, i12, i14, Math.max(i20, i22) + i12, i14 + Math.max(i21, i23));
            ObjectAnimator objectAnimatorM89204a = (i12 == i13 && i14 == i15) ? null : C18374f.m89204a(view, f93767V, m89274y().mo89207a(i12, i14, i13, i15));
            boolean z10 = rect4 == null;
            if (z10) {
                i11 = 0;
                rect = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
                rect = rect4;
            }
            int i25 = rect5 == null ? 1 : i11;
            Rect rect6 = i25 != 0 ? new Rect(i11, i11, i22, i23) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", f93768W, rect, rect6);
                g gVar = new g(view, rect, z10, rect6, i25, i12, i14, i16, i18, i13, i15, i17, i19);
                objectAnimatorOfObject.addListener(gVar);
                mo89245c(gVar);
            }
            animatorM89326c = C18399v.m89326c(objectAnimatorM89204a, objectAnimatorOfObject);
        } else {
            C18365a0.m89153d(view, i12, i14, i16, i18);
            if (i24 != 2) {
                animatorM89326c = (i12 == i13 && i14 == i15) ? C18374f.m89204a(view, f93765T, m89274y().mo89207a(i16, i18, i17, i19)) : C18374f.m89204a(view, f93766U, m89274y().mo89207a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorM89326c = C18374f.m89204a(view, f93767V, m89274y().mo89207a(i12, i14, i13, i15));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorM89204a2 = C18374f.m89204a(iVar, f93763R, m89274y().mo89207a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorM89204a3 = C18374f.m89204a(iVar, f93764S, m89274y().mo89207a(i16, i18, i17, i19));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorM89204a2, objectAnimatorM89204a3);
                animatorSet.addListener(new f(iVar));
                animatorM89326c = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            C18403z.m89332b(viewGroup4, true);
            m89222A().mo89245c(new h(viewGroup4));
        }
        return animatorM89326c;
    }

    /* JADX INFO: renamed from: s5.b$g */
    public static class g extends AnimatorListenerAdapter implements AbstractC18382j.h {

        /* JADX INFO: renamed from: a */
        public final View f93772a;

        /* JADX INFO: renamed from: b */
        public final Rect f93773b;

        /* JADX INFO: renamed from: c */
        public final boolean f93774c;

        /* JADX INFO: renamed from: d */
        public final Rect f93775d;

        /* JADX INFO: renamed from: e */
        public final boolean f93776e;

        /* JADX INFO: renamed from: f */
        public final int f93777f;

        /* JADX INFO: renamed from: g */
        public final int f93778g;

        /* JADX INFO: renamed from: h */
        public final int f93779h;

        /* JADX INFO: renamed from: i */
        public final int f93780i;

        /* JADX INFO: renamed from: j */
        public final int f93781j;

        /* JADX INFO: renamed from: k */
        public final int f93782k;

        /* JADX INFO: renamed from: l */
        public final int f93783l;

        /* JADX INFO: renamed from: m */
        public final int f93784m;

        /* JADX INFO: renamed from: n */
        public boolean f93785n;

        public g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f93772a = view;
            this.f93773b = rect;
            this.f93774c = z10;
            this.f93775d = rect2;
            this.f93776e = z11;
            this.f93777f = i10;
            this.f93778g = i11;
            this.f93779h = i12;
            this.f93780i = i13;
            this.f93781j = i14;
            this.f93782k = i15;
            this.f93783l = i16;
            this.f93784m = i17;
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: a */
        public void mo89175a(AbstractC18382j abstractC18382j) {
            this.f93772a.setTag(R$id.transition_clip, this.f93772a.getClipBounds());
            this.f93772a.setClipBounds(this.f93776e ? null : this.f93775d);
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: b */
        public void mo89176b(AbstractC18382j abstractC18382j) {
            this.f93785n = true;
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: f */
        public void mo89177f(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: l */
        public void mo89179l(AbstractC18382j abstractC18382j) {
            Rect rect = (Rect) this.f93772a.getTag(R$id.transition_clip);
            this.f93772a.setTag(R$id.transition_clip, null);
            this.f93772a.setClipBounds(rect);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f93785n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f93774c) {
                    rect = this.f93773b;
                }
            } else if (!this.f93776e) {
                rect = this.f93775d;
            }
            this.f93772a.setClipBounds(rect);
            View view = this.f93772a;
            if (z10) {
                C18365a0.m89153d(view, this.f93777f, this.f93778g, this.f93779h, this.f93780i);
            } else {
                C18365a0.m89153d(view, this.f93781j, this.f93782k, this.f93783l, this.f93784m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f93779h - this.f93777f, this.f93783l - this.f93781j);
            int iMax2 = Math.max(this.f93780i - this.f93778g, this.f93784m - this.f93782k);
            int i10 = z10 ? this.f93781j : this.f93777f;
            int i11 = z10 ? this.f93782k : this.f93778g;
            C18365a0.m89153d(this.f93772a, i10, i11, iMax + i10, iMax2 + i11);
            this.f93772a.setClipBounds(z10 ? this.f93775d : this.f93773b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }
    }
}
