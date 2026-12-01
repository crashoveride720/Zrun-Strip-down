package p621s5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.R$id;
import p490n6.C16412h0;

/* JADX INFO: renamed from: s5.n0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18391n0 extends AbstractC18382j {

    /* JADX INFO: renamed from: Q */
    public static final String[] f93892Q = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: P */
    public int f93893P = 3;

    /* JADX INFO: renamed from: s5.n0$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public boolean f93905a;

        /* JADX INFO: renamed from: b */
        public boolean f93906b;

        /* JADX INFO: renamed from: c */
        public int f93907c;

        /* JADX INFO: renamed from: d */
        public int f93908d;

        /* JADX INFO: renamed from: e */
        public ViewGroup f93909e;

        /* JADX INFO: renamed from: f */
        public ViewGroup f93910f;
    }

    /* JADX INFO: renamed from: o0 */
    private void m89296o0(C18400w c18400w) {
        c18400w.f93928a.put("android:visibility:visibility", Integer.valueOf(c18400w.f93929b.getVisibility()));
        c18400w.f93928a.put("android:visibility:parent", c18400w.f93929b.getParent());
        int[] iArr = new int[2];
        c18400w.f93929b.getLocationOnScreen(iArr);
        c18400w.f93928a.put("android:visibility:screenLocation", iArr);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: I */
    public String[] mo89162I() {
        return f93892Q;
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: M */
    public boolean mo89231M(C18400w c18400w, C18400w c18400w2) {
        if (c18400w == null && c18400w2 == null) {
            return false;
        }
        if (c18400w != null && c18400w2 != null && c18400w2.f93928a.containsKey("android:visibility:visibility") != c18400w.f93928a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM89297p0 = m89297p0(c18400w, c18400w2);
        return cVarM89297p0.f93905a && (cVarM89297p0.f93907c == 0 || cVarM89297p0.f93908d == 0);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: i */
    public void mo60761i(C18400w c18400w) {
        m89296o0(c18400w);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: l */
    public void mo60762l(C18400w c18400w) {
        m89296o0(c18400w);
    }

    @Override // p621s5.AbstractC18382j
    /* JADX INFO: renamed from: p */
    public Animator mo60763p(ViewGroup viewGroup, C18400w c18400w, C18400w c18400w2) {
        c cVarM89297p0 = m89297p0(c18400w, c18400w2);
        if (!cVarM89297p0.f93905a) {
            return null;
        }
        if (cVarM89297p0.f93909e == null && cVarM89297p0.f93910f == null) {
            return null;
        }
        boolean z10 = cVarM89297p0.f93906b;
        int i10 = cVarM89297p0.f93907c;
        return z10 ? m89298r0(viewGroup, c18400w, i10, c18400w2, cVarM89297p0.f93908d) : m89299t0(viewGroup, c18400w, i10, c18400w2, cVarM89297p0.f93908d);
    }

    /* JADX INFO: renamed from: p0 */
    public final c m89297p0(C18400w c18400w, C18400w c18400w2) {
        c cVar = new c();
        cVar.f93905a = false;
        cVar.f93906b = false;
        if (c18400w == null || !c18400w.f93928a.containsKey("android:visibility:visibility")) {
            cVar.f93907c = -1;
            cVar.f93909e = null;
        } else {
            cVar.f93907c = ((Integer) c18400w.f93928a.get("android:visibility:visibility")).intValue();
            cVar.f93909e = (ViewGroup) c18400w.f93928a.get("android:visibility:parent");
        }
        if (c18400w2 == null || !c18400w2.f93928a.containsKey("android:visibility:visibility")) {
            cVar.f93908d = -1;
            cVar.f93910f = null;
        } else {
            cVar.f93908d = ((Integer) c18400w2.f93928a.get("android:visibility:visibility")).intValue();
            cVar.f93910f = (ViewGroup) c18400w2.f93928a.get("android:visibility:parent");
        }
        if (c18400w != null && c18400w2 != null) {
            int i10 = cVar.f93907c;
            int i11 = cVar.f93908d;
            if (i10 != i11 || cVar.f93909e != cVar.f93910f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f93906b = false;
                        cVar.f93905a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f93906b = true;
                        cVar.f93905a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f93910f == null) {
                        cVar.f93906b = false;
                        cVar.f93905a = true;
                        return cVar;
                    }
                    if (cVar.f93909e == null) {
                        cVar.f93906b = true;
                        cVar.f93905a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (c18400w == null && cVar.f93908d == 0) {
                cVar.f93906b = true;
                cVar.f93905a = true;
                return cVar;
            }
            if (c18400w2 == null && cVar.f93907c == 0) {
                cVar.f93906b = false;
                cVar.f93905a = true;
            }
        }
        return cVar;
    }

    /* JADX INFO: renamed from: q0 */
    public abstract Animator mo89185q0(ViewGroup viewGroup, View view, C18400w c18400w, C18400w c18400w2);

    /* JADX INFO: renamed from: r0 */
    public Animator m89298r0(ViewGroup viewGroup, C18400w c18400w, int i10, C18400w c18400w2, int i11) {
        if ((this.f93893P & 1) != 1 || c18400w2 == null) {
            return null;
        }
        if (c18400w == null) {
            View view = (View) c18400w2.f93929b.getParent();
            if (m89297p0(m89272w(view, false), m89229J(view, false)).f93905a) {
                return null;
            }
        }
        return mo89185q0(viewGroup, c18400w2.f93929b, c18400w, c18400w2);
    }

    /* JADX INFO: renamed from: s0 */
    public abstract Animator mo89186s0(ViewGroup viewGroup, View view, C18400w c18400w, C18400w c18400w2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX INFO: renamed from: t0 */
    public Animator m89299t0(ViewGroup viewGroup, C18400w c18400w, int i10, C18400w c18400w2, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.f93893P & 2) != 2 || c18400w == null) {
            return null;
        }
        View view3 = c18400w.f93929b;
        View viewM89324a = c18400w2 != null ? c18400w2.f93929b : null;
        View view4 = (View) view3.getTag(R$id.save_overlay_view);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewM89324a == null || viewM89324a.getParent() == null) {
                if (viewM89324a != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewM89324a = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewM89324a) {
                view = viewM89324a;
                z10 = false;
                viewM89324a = null;
            } else {
                viewM89324a = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (m89297p0(m89229J(view5, true), m89272w(view5, true)).f93905a) {
                            int id2 = view5.getId();
                            if (view5.getParent() != null || id2 == -1 || viewGroup.findViewById(id2) == null || !this.f93861w) {
                            }
                        } else {
                            viewM89324a = C18399v.m89324a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewM89324a;
                    view2 = view6;
                    z11 = false;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewM89324a;
                view2 = view7;
                z11 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            C18365a0.m89155f(view2, 0);
            Animator animatorMo89186s0 = mo89186s0(viewGroup, view2, c18400w, c18400w2);
            if (animatorMo89186s0 == null) {
                C18365a0.m89155f(view2, visibility);
                return animatorMo89186s0;
            }
            a aVar = new a(view2, i11, true);
            animatorMo89186s0.addListener(aVar);
            m89222A().mo89245c(aVar);
            return animatorMo89186s0;
        }
        if (!z11) {
            int[] iArr = (int[]) c18400w.f93928a.get("android:visibility:screenLocation");
            int i12 = iArr[0];
            int i13 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i12 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i13 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorMo89186s1 = mo89186s0(viewGroup, view4, c18400w, c18400w2);
        if (!z11) {
            if (animatorMo89186s1 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorMo89186s1;
            }
            view3.setTag(R$id.save_overlay_view, view4);
            b bVar = new b(viewGroup, view4, view3);
            animatorMo89186s1.addListener(bVar);
            animatorMo89186s1.addPauseListener(bVar);
            m89222A().mo89245c(bVar);
        }
        return animatorMo89186s1;
    }

    /* JADX INFO: renamed from: u0 */
    public void m89300u0(int i10) {
        if ((i10 & (-4)) == 0) {
            this.f93893P = i10;
        } else {
            C16412h0.m82600a("Only MODE_IN and MODE_OUT flags are allowed");
        }
    }

    /* JADX INFO: renamed from: s5.n0$a */
    public static class a extends AnimatorListenerAdapter implements AbstractC18382j.h {

        /* JADX INFO: renamed from: a */
        public final View f93894a;

        /* JADX INFO: renamed from: b */
        public final int f93895b;

        /* JADX INFO: renamed from: c */
        public final ViewGroup f93896c;

        /* JADX INFO: renamed from: d */
        public final boolean f93897d;

        /* JADX INFO: renamed from: e */
        public boolean f93898e;

        /* JADX INFO: renamed from: f */
        public boolean f93899f = false;

        public a(View view, int i10, boolean z10) {
            this.f93894a = view;
            this.f93895b = i10;
            this.f93896c = (ViewGroup) view.getParent();
            this.f93897d = z10;
            m89302d(true);
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: a */
        public void mo89175a(AbstractC18382j abstractC18382j) {
            m89302d(false);
            if (this.f93899f) {
                return;
            }
            C18365a0.m89155f(this.f93894a, this.f93895b);
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: b */
        public void mo89176b(AbstractC18382j abstractC18382j) {
        }

        /* JADX INFO: renamed from: c */
        public final void m89301c() {
            if (!this.f93899f) {
                C18365a0.m89155f(this.f93894a, this.f93895b);
                ViewGroup viewGroup = this.f93896c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m89302d(false);
        }

        /* JADX INFO: renamed from: d */
        public final void m89302d(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f93897d || this.f93898e == z10 || (viewGroup = this.f93896c) == null) {
                return;
            }
            this.f93898e = z10;
            C18403z.m89332b(viewGroup, z10);
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: f */
        public void mo89177f(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
            abstractC18382j.mo89243a0(this);
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: l */
        public void mo89179l(AbstractC18382j abstractC18382j) {
            m89302d(true);
            if (this.f93899f) {
                return;
            }
            C18365a0.m89155f(this.f93894a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f93899f = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            m89301c();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                C18365a0.m89155f(this.f93894a, 0);
                ViewGroup viewGroup = this.f93896c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m89301c();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: s5.n0$b */
    public class b extends AnimatorListenerAdapter implements AbstractC18382j.h {

        /* JADX INFO: renamed from: a */
        public final ViewGroup f93900a;

        /* JADX INFO: renamed from: b */
        public final View f93901b;

        /* JADX INFO: renamed from: c */
        public final View f93902c;

        /* JADX INFO: renamed from: d */
        public boolean f93903d = true;

        public b(ViewGroup viewGroup, View view, View view2) {
            this.f93900a = viewGroup;
            this.f93901b = view;
            this.f93902c = view2;
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: a */
        public void mo89175a(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: b */
        public void mo89176b(AbstractC18382j abstractC18382j) {
            if (this.f93903d) {
                m89303c();
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m89303c() {
            this.f93902c.setTag(R$id.save_overlay_view, null);
            this.f93900a.getOverlay().remove(this.f93901b);
            this.f93903d = false;
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: f */
        public void mo89177f(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
            abstractC18382j.mo89243a0(this);
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: l */
        public void mo89179l(AbstractC18382j abstractC18382j) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            m89303c();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f93900a.getOverlay().remove(this.f93901b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f93901b.getParent() == null) {
                this.f93900a.getOverlay().add(this.f93901b);
            } else {
                AbstractC18391n0.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                this.f93902c.setTag(R$id.save_overlay_view, this.f93901b);
                this.f93900a.getOverlay().add(this.f93901b);
                this.f93903d = true;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m89303c();
        }
    }
}
