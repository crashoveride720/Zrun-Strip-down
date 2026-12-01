package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.C0762c1;
import androidx.core.view.C0780g1;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0807n0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p269d.C12910b;
import p382i1.AbstractC14459y;
import p566q1.C17536f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20238t;
import p743y0.C20363a;
import p765yn.C20771a0;
import p765yn.C20804s;
import p765yn.C20808w;

/* JADX INFO: renamed from: androidx.fragment.app.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0969e extends AbstractC1012z0 {

    /* JADX INFO: renamed from: androidx.fragment.app.e$a */
    public static final class a extends AbstractC1012z0.b {

        /* JADX INFO: renamed from: d */
        public final b f4257d;

        /* JADX INFO: renamed from: androidx.fragment.app.e$a$a, reason: collision with other inner class name */
        public static final class AnimationAnimationListenerC21415a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC1012z0.d f4258a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ViewGroup f4259b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ View f4260c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a f4261d;

            public AnimationAnimationListenerC21415a(AbstractC1012z0.d dVar, ViewGroup viewGroup, View view, a aVar) {
                this.f4258a = dVar;
                this.f4259b = viewGroup;
                this.f4260c = view;
                this.f4261d = aVar;
            }

            /* JADX INFO: renamed from: a */
            public static void m5005a(ViewGroup viewGroup, View view, a aVar) {
                viewGroup.getClass();
                aVar.getClass();
                viewGroup.endViewTransition(view);
                aVar.m5004h().m5014a().m5227e(aVar);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                animation.getClass();
                final ViewGroup viewGroup = this.f4259b;
                final View view = this.f4260c;
                final a aVar = this.f4261d;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0969e.a.AnimationAnimationListenerC21415a.m5005a(viewGroup, view, aVar);
                    }
                });
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f4258a + " has ended.");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                animation.getClass();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                animation.getClass();
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f4258a + " has reached onAnimationStart.");
                }
            }
        }

        public a(b bVar) {
            bVar.getClass();
            this.f4257d = bVar;
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: c */
        public void mo5002c(ViewGroup viewGroup) {
            viewGroup.getClass();
            AbstractC1012z0.d dVarM5014a = this.f4257d.m5014a();
            View view = dVarM5014a.m5230h().mView;
            view.clearAnimation();
            viewGroup.endViewTransition(view);
            this.f4257d.m5014a().m5227e(this);
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Animation from operation " + dVarM5014a + " has been cancelled.");
            }
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: d */
        public void mo5003d(ViewGroup viewGroup) {
            viewGroup.getClass();
            if (this.f4257d.m5015b()) {
                this.f4257d.m5014a().m5227e(this);
                return;
            }
            Context context = viewGroup.getContext();
            AbstractC1012z0.d dVarM5014a = this.f4257d.m5014a();
            View view = dVarM5014a.m5230h().mView;
            b bVar = this.f4257d;
            context.getClass();
            C1005w.a aVarM5006c = bVar.m5006c(context);
            if (aVarM5006c == null) {
                C18248r0.m88772a("Required value was null.");
                return;
            }
            Animation animation = aVarM5006c.f4415a;
            if (animation == null) {
                C18248r0.m88772a("Required value was null.");
                return;
            }
            if (dVarM5014a.m5229g() != AbstractC1012z0.d.b.REMOVED) {
                view.startAnimation(animation);
                this.f4257d.m5014a().m5227e(this);
                return;
            }
            viewGroup.startViewTransition(view);
            C1005w.b bVar2 = new C1005w.b(animation, viewGroup, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC21415a(dVarM5014a, viewGroup, view, this));
            view.startAnimation(bVar2);
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Animation from operation " + dVarM5014a + " has started.");
            }
        }

        /* JADX INFO: renamed from: h */
        public final b m5004h() {
            return this.f4257d;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.e$b */
    public static final class b extends f {

        /* JADX INFO: renamed from: b */
        public final boolean f4262b;

        /* JADX INFO: renamed from: c */
        public boolean f4263c;

        /* JADX INFO: renamed from: d */
        public C1005w.a f4264d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC1012z0.d dVar, boolean z10) {
            super(dVar);
            dVar.getClass();
            this.f4262b = z10;
        }

        /* JADX INFO: renamed from: c */
        public final C1005w.a m5006c(Context context) {
            context.getClass();
            if (this.f4263c) {
                return this.f4264d;
            }
            C1005w.a aVarM5169b = C1005w.m5169b(context, m5014a().m5230h(), m5014a().m5229g() == AbstractC1012z0.d.b.VISIBLE, this.f4262b);
            this.f4264d = aVarM5169b;
            this.f4263c = true;
            return aVarM5169b;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.e$c */
    public static final class c extends AbstractC1012z0.b {

        /* JADX INFO: renamed from: d */
        public final b f4265d;

        /* JADX INFO: renamed from: e */
        public AnimatorSet f4266e;

        /* JADX INFO: renamed from: androidx.fragment.app.e$c$a */
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ViewGroup f4267a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f4268b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ boolean f4269c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AbstractC1012z0.d f4270d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ c f4271e;

            public a(ViewGroup viewGroup, View view, boolean z10, AbstractC1012z0.d dVar, c cVar) {
                this.f4267a = viewGroup;
                this.f4268b = view;
                this.f4269c = z10;
                this.f4270d = dVar;
                this.f4271e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animator.getClass();
                this.f4267a.endViewTransition(this.f4268b);
                if (this.f4269c) {
                    AbstractC1012z0.d.b bVarM5229g = this.f4270d.m5229g();
                    View view = this.f4268b;
                    view.getClass();
                    bVarM5229g.m5243b(view, this.f4267a);
                }
                this.f4271e.m5010h().m5014a().m5227e(this.f4271e);
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "Animator from operation " + this.f4270d + " has ended.");
                }
            }
        }

        public c(b bVar) {
            bVar.getClass();
            this.f4265d = bVar;
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: b */
        public boolean mo5007b() {
            return true;
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: c */
        public void mo5002c(ViewGroup viewGroup) {
            viewGroup.getClass();
            AnimatorSet animatorSet = this.f4266e;
            b bVar = this.f4265d;
            if (animatorSet == null) {
                bVar.m5014a().m5227e(this);
                return;
            }
            AbstractC1012z0.d dVarM5014a = bVar.m5014a();
            if (dVarM5014a.m5235m()) {
                e.f4273a.m5012a(animatorSet);
            } else {
                animatorSet.end();
            }
            if (FragmentManager.m4776L0(2)) {
                StringBuilder sb2 = new StringBuilder("Animator from operation ");
                sb2.append(dVarM5014a);
                sb2.append(" has been canceled");
                sb2.append(dVarM5014a.m5235m() ? " with seeking." : ".");
                sb2.append(' ');
                Log.v("FragmentManager", sb2.toString());
            }
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: d */
        public void mo5003d(ViewGroup viewGroup) {
            viewGroup.getClass();
            AbstractC1012z0.d dVarM5014a = this.f4265d.m5014a();
            AnimatorSet animatorSet = this.f4266e;
            if (animatorSet == null) {
                this.f4265d.m5014a().m5227e(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Animator from operation " + dVarM5014a + " has started.");
            }
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: e */
        public void mo5008e(C12910b c12910b, ViewGroup viewGroup) {
            c12910b.getClass();
            viewGroup.getClass();
            AbstractC1012z0.d dVarM5014a = this.f4265d.m5014a();
            AnimatorSet animatorSet = this.f4266e;
            if (animatorSet == null) {
                this.f4265d.m5014a().m5227e(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !dVarM5014a.m5230h().mTransitioning) {
                return;
            }
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + dVarM5014a);
            }
            long jM5011a = d.f4272a.m5011a(animatorSet);
            long jM69753a = (long) (c12910b.m69753a() * jM5011a);
            if (jM69753a == 0) {
                jM69753a = 1;
            }
            if (jM69753a == jM5011a) {
                jM69753a = jM5011a - 1;
            }
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + jM69753a + " for Animator " + animatorSet + " on operation " + dVarM5014a);
            }
            e.f4273a.m5013b(animatorSet, jM69753a);
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: f */
        public void mo5009f(ViewGroup viewGroup) {
            c cVar;
            viewGroup.getClass();
            if (this.f4265d.m5015b()) {
                return;
            }
            Context context = viewGroup.getContext();
            b bVar = this.f4265d;
            context.getClass();
            C1005w.a aVarM5006c = bVar.m5006c(context);
            this.f4266e = aVarM5006c != null ? aVarM5006c.f4416b : null;
            AbstractC1012z0.d dVarM5014a = this.f4265d.m5014a();
            Fragment fragmentM5230h = dVarM5014a.m5230h();
            boolean z10 = dVarM5014a.m5229g() == AbstractC1012z0.d.b.GONE;
            View view = fragmentM5230h.mView;
            viewGroup.startViewTransition(view);
            AnimatorSet animatorSet = this.f4266e;
            if (animatorSet != null) {
                cVar = this;
                animatorSet.addListener(new a(viewGroup, view, z10, dVarM5014a, cVar));
            } else {
                cVar = this;
            }
            AnimatorSet animatorSet2 = cVar.f4266e;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        /* JADX INFO: renamed from: h */
        public final b m5010h() {
            return this.f4265d;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.e$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final d f4272a = new d();

        /* JADX INFO: renamed from: a */
        public final long m5011a(AnimatorSet animatorSet) {
            animatorSet.getClass();
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.e$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public static final e f4273a = new e();

        /* JADX INFO: renamed from: a */
        public final void m5012a(AnimatorSet animatorSet) {
            animatorSet.getClass();
            animatorSet.reverse();
        }

        /* JADX INFO: renamed from: b */
        public final void m5013b(AnimatorSet animatorSet, long j10) {
            animatorSet.getClass();
            animatorSet.setCurrentPlayTime(j10);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.e$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public final AbstractC1012z0.d f4274a;

        public f(AbstractC1012z0.d dVar) {
            dVar.getClass();
            this.f4274a = dVar;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1012z0.d m5014a() {
            return this.f4274a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m5015b() {
            View view = this.f4274a.m5230h().mView;
            AbstractC1012z0.d.b bVarM5244a = view != null ? AbstractC1012z0.d.b.f4456a.m5244a(view) : null;
            AbstractC1012z0.d.b bVarM5229g = this.f4274a.m5229g();
            if (bVarM5244a == bVarM5229g) {
                return true;
            }
            AbstractC1012z0.d.b bVar = AbstractC1012z0.d.b.VISIBLE;
            return (bVarM5244a == bVar || bVarM5229g == bVar) ? false : true;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.e$g */
    public static final class g extends AbstractC1012z0.b {

        /* JADX INFO: renamed from: d */
        public final List<h> f4275d;

        /* JADX INFO: renamed from: e */
        public final AbstractC1012z0.d f4276e;

        /* JADX INFO: renamed from: f */
        public final AbstractC1012z0.d f4277f;

        /* JADX INFO: renamed from: g */
        public final AbstractC1000t0 f4278g;

        /* JADX INFO: renamed from: h */
        public final Object f4279h;

        /* JADX INFO: renamed from: i */
        public final ArrayList<View> f4280i;

        /* JADX INFO: renamed from: j */
        public final ArrayList<View> f4281j;

        /* JADX INFO: renamed from: k */
        public final C20363a<String, String> f4282k;

        /* JADX INFO: renamed from: l */
        public final ArrayList<String> f4283l;

        /* JADX INFO: renamed from: m */
        public final ArrayList<String> f4284m;

        /* JADX INFO: renamed from: n */
        public final C20363a<String, View> f4285n;

        /* JADX INFO: renamed from: o */
        public final C20363a<String, View> f4286o;

        /* JADX INFO: renamed from: p */
        public final boolean f4287p;

        /* JADX INFO: renamed from: q */
        public final C17536f f4288q;

        /* JADX INFO: renamed from: r */
        public Object f4289r;

        /* JADX INFO: renamed from: androidx.fragment.app.e$g$a */
        public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ ViewGroup f4291g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ Object f4292h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f4291g = viewGroup;
                this.f4292h = obj;
            }

            /* JADX INFO: renamed from: b */
            public final void m5032b() {
                g.this.m5027s().mo5135e(this.f4291g, this.f4292h);
            }

            @Override // no.InterfaceC16556a
            public /* bridge */ /* synthetic */ C20221e0 invoke() {
                m5032b();
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.e$g$b */
        public static final class b extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ ViewGroup f4294g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ Object f4295h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C15510j0<InterfaceC16556a<C20221e0>> f4296i;

            /* JADX INFO: renamed from: androidx.fragment.app.e$g$b$a */
            public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ g f4297f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ Object f4298g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ ViewGroup f4299h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(g gVar, Object obj, ViewGroup viewGroup) {
                    super(0);
                    this.f4297f = gVar;
                    this.f4298g = obj;
                    this.f4299h = viewGroup;
                }

                /* JADX INFO: renamed from: b */
                public static void m5034b(g gVar, ViewGroup viewGroup) {
                    gVar.getClass();
                    viewGroup.getClass();
                    Iterator<T> it = gVar.m5028t().iterator();
                    while (it.hasNext()) {
                        AbstractC1012z0.d dVarM5014a = ((h) it.next()).m5014a();
                        View view = dVarM5014a.m5230h().getView();
                        if (view != null) {
                            dVarM5014a.m5229g().m5243b(view, viewGroup);
                        }
                    }
                }

                /* JADX INFO: renamed from: d */
                public static void m5035d(g gVar) {
                    gVar.getClass();
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "Transition for all operations has completed");
                    }
                    Iterator<T> it = gVar.m5028t().iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).m5014a().m5227e(gVar);
                    }
                }

                /* JADX INFO: renamed from: e */
                public final void m5036e() {
                    List<h> listM5028t = this.f4297f.m5028t();
                    if (!(listM5028t instanceof Collection) || !listM5028t.isEmpty()) {
                        Iterator<T> it = listM5028t.iterator();
                        while (it.hasNext()) {
                            if (!((h) it.next()).m5014a().m5235m()) {
                                if (FragmentManager.m4776L0(2)) {
                                    Log.v("FragmentManager", "Completing animating immediately");
                                }
                                C17536f c17536f = new C17536f();
                                AbstractC1000t0 abstractC1000t0M5027s = this.f4297f.m5027s();
                                Fragment fragmentM5230h = this.f4297f.m5028t().get(0).m5014a().m5230h();
                                Object obj = this.f4298g;
                                final g gVar = this.f4297f;
                                abstractC1000t0M5027s.mo5146w(fragmentM5230h, obj, c17536f, new Runnable() { // from class: androidx.fragment.app.m
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C0969e.g.b.a.m5035d(gVar);
                                    }
                                });
                                c17536f.m85573a();
                                return;
                            }
                        }
                    }
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    AbstractC1000t0 abstractC1000t0M5027s2 = this.f4297f.m5027s();
                    Object objM5024p = this.f4297f.m5024p();
                    objM5024p.getClass();
                    final g gVar2 = this.f4297f;
                    final ViewGroup viewGroup = this.f4299h;
                    abstractC1000t0M5027s2.mo5152d(objM5024p, new Runnable() { // from class: androidx.fragment.app.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0969e.g.b.a.m5034b(gVar2, viewGroup);
                        }
                    });
                }

                @Override // no.InterfaceC16556a
                public /* bridge */ /* synthetic */ C20221e0 invoke() {
                    m5036e();
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ViewGroup viewGroup, Object obj, C15510j0<InterfaceC16556a<C20221e0>> c15510j0) {
                super(0);
                this.f4294g = viewGroup;
                this.f4295h = obj;
                this.f4296i = c15510j0;
            }

            /* JADX WARN: Type inference failed for: r3v2, types: [T, androidx.fragment.app.e$g$b$a] */
            /* JADX INFO: renamed from: b */
            public final void m5033b() {
                g gVar = g.this;
                gVar.m5031w(gVar.m5027s().mo5153j(this.f4294g, this.f4295h));
                boolean z10 = g.this.m5024p() != null;
                Object obj = this.f4295h;
                ViewGroup viewGroup = this.f4294g;
                if (!z10) {
                    throw new IllegalStateException(("Unable to start transition " + obj + " for container " + viewGroup + '.').toString());
                }
                this.f4296i.f83335a = new a(g.this, obj, viewGroup);
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "Started executing operations from " + g.this.m5025q() + " to " + g.this.m5026r());
                }
            }

            @Override // no.InterfaceC16556a
            public /* bridge */ /* synthetic */ C20221e0 invoke() {
                m5033b();
                return C20221e0.f100007a;
            }
        }

        public g(List<h> list, AbstractC1012z0.d dVar, AbstractC1012z0.d dVar2, AbstractC1000t0 abstractC1000t0, Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2, C20363a<String, String> c20363a, ArrayList<String> arrayList3, ArrayList<String> arrayList4, C20363a<String, View> c20363a2, C20363a<String, View> c20363a3, boolean z10) {
            list.getClass();
            abstractC1000t0.getClass();
            arrayList.getClass();
            arrayList2.getClass();
            c20363a.getClass();
            arrayList3.getClass();
            arrayList4.getClass();
            c20363a2.getClass();
            c20363a3.getClass();
            this.f4275d = list;
            this.f4276e = dVar;
            this.f4277f = dVar2;
            this.f4278g = abstractC1000t0;
            this.f4279h = obj;
            this.f4280i = arrayList;
            this.f4281j = arrayList2;
            this.f4282k = c20363a;
            this.f4283l = arrayList3;
            this.f4284m = arrayList4;
            this.f4285n = c20363a2;
            this.f4286o = c20363a3;
            this.f4287p = z10;
            this.f4288q = new C17536f();
        }

        /* JADX INFO: renamed from: h */
        public static void m5016h(AbstractC1012z0.d dVar, AbstractC1012z0.d dVar2, g gVar) {
            gVar.getClass();
            C0996r0.m5124a(dVar.m5230h(), dVar2.m5230h(), gVar.f4287p, gVar.f4286o, false);
        }

        /* JADX INFO: renamed from: i */
        public static void m5017i(AbstractC1000t0 abstractC1000t0, View view, Rect rect) {
            abstractC1000t0.getClass();
            rect.getClass();
            abstractC1000t0.m5154k(view, rect);
        }

        /* JADX INFO: renamed from: j */
        public static void m5018j(ArrayList arrayList) {
            arrayList.getClass();
            C0996r0.m5127e(arrayList, 4);
        }

        /* JADX INFO: renamed from: k */
        public static void m5019k(C15510j0 c15510j0) {
            c15510j0.getClass();
            InterfaceC16556a interfaceC16556a = (InterfaceC16556a) c15510j0.f83335a;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }

        /* JADX INFO: renamed from: l */
        public static void m5020l(AbstractC1012z0.d dVar, g gVar) {
            dVar.getClass();
            gVar.getClass();
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Transition for operation " + dVar + " has completed");
            }
            dVar.m5227e(gVar);
        }

        /* JADX INFO: renamed from: m */
        public static void m5021m(AbstractC1012z0.d dVar, g gVar) {
            dVar.getClass();
            gVar.getClass();
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Transition for operation " + dVar + " has completed");
            }
            dVar.m5227e(gVar);
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: b */
        public boolean mo5007b() {
            if (!this.f4278g.mo5138m()) {
                return false;
            }
            List<h> list = this.f4275d;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (h hVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || hVar.m5040f() == null || !this.f4278g.mo5139n(hVar.m5040f())) {
                        return false;
                    }
                }
            }
            Object obj = this.f4279h;
            return obj == null || this.f4278g.mo5139n(obj);
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: c */
        public void mo5002c(ViewGroup viewGroup) {
            viewGroup.getClass();
            this.f4288q.m85573a();
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: d */
        public void mo5003d(ViewGroup viewGroup) {
            viewGroup.getClass();
            if (!viewGroup.isLaidOut()) {
                for (h hVar : this.f4275d) {
                    AbstractC1012z0.d dVarM5014a = hVar.m5014a();
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + dVarM5014a);
                    }
                    hVar.m5014a().m5227e(this);
                }
                return;
            }
            Object obj = this.f4289r;
            if (obj != null) {
                AbstractC1000t0 abstractC1000t0 = this.f4278g;
                obj.getClass();
                abstractC1000t0.mo5151c(obj);
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "Ending execution of operations from " + this.f4276e + " to " + this.f4277f);
                    return;
                }
                return;
            }
            C20232n<ArrayList<View>, Object> c20232nM5023o = m5023o(viewGroup, this.f4277f, this.f4276e);
            ArrayList<View> arrayListM95606a = c20232nM5023o.m95606a();
            Object objM95607b = c20232nM5023o.m95607b();
            List<h> list = this.f4275d;
            ArrayList<AbstractC1012z0.d> arrayList = new ArrayList(C20804s.m97735v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h) it.next()).m5014a());
            }
            for (final AbstractC1012z0.d dVar : arrayList) {
                this.f4278g.mo5146w(dVar.m5230h(), objM95607b, this.f4288q, new Runnable() { // from class: androidx.fragment.app.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0969e.g.m5020l(dVar, this);
                    }
                });
            }
            m5030v(arrayListM95606a, viewGroup, new a(viewGroup, objM95607b));
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Completed executing operations from " + this.f4276e + " to " + this.f4277f);
            }
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: e */
        public void mo5008e(C12910b c12910b, ViewGroup viewGroup) {
            c12910b.getClass();
            viewGroup.getClass();
            Object obj = this.f4289r;
            if (obj != null) {
                this.f4278g.mo5156t(obj, c12910b.m69753a());
            }
        }

        @Override // androidx.fragment.app.AbstractC1012z0.b
        /* JADX INFO: renamed from: f */
        public void mo5009f(ViewGroup viewGroup) {
            viewGroup.getClass();
            if (!viewGroup.isLaidOut()) {
                Iterator<T> it = this.f4275d.iterator();
                while (it.hasNext()) {
                    AbstractC1012z0.d dVarM5014a = ((h) it.next()).m5014a();
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Skipping onStart for operation " + dVarM5014a);
                    }
                }
                return;
            }
            if (m5029u() && this.f4279h != null && !mo5007b()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + this.f4279h + " between " + this.f4276e + " and " + this.f4277f + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (mo5007b() && m5029u()) {
                final C15510j0 c15510j0 = new C15510j0();
                C20232n<ArrayList<View>, Object> c20232nM5023o = m5023o(viewGroup, this.f4277f, this.f4276e);
                ArrayList<View> arrayListM95606a = c20232nM5023o.m95606a();
                Object objM95607b = c20232nM5023o.m95607b();
                List<h> list = this.f4275d;
                ArrayList<AbstractC1012z0.d> arrayList = new ArrayList(C20804s.m97735v(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((h) it2.next()).m5014a());
                }
                for (final AbstractC1012z0.d dVar : arrayList) {
                    this.f4278g.mo5157x(dVar.m5230h(), objM95607b, this.f4288q, new Runnable() { // from class: androidx.fragment.app.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0969e.g.m5019k(c15510j0);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0969e.g.m5021m(dVar, this);
                        }
                    });
                }
                m5030v(arrayListM95606a, viewGroup, new b(viewGroup, objM95607b, c15510j0));
            }
        }

        /* JADX INFO: renamed from: n */
        public final void m5022n(ArrayList<View> arrayList, View view) {
            if (!(view instanceof ViewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (C0780g1.m4172a(viewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    m5022n(arrayList, childAt);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        public final C20232n<ArrayList<View>, Object> m5023o(ViewGroup viewGroup, final AbstractC1012z0.d dVar, final AbstractC1012z0.d dVar2) {
            Object obj;
            final ArrayList<View> arrayList;
            dVar = dVar;
            dVar2 = dVar2;
            View view = new View(viewGroup.getContext());
            final Rect rect = new Rect();
            Iterator<h> it = this.f4275d.iterator();
            boolean z10 = false;
            View view2 = null;
            while (it.hasNext()) {
                if (it.next().m5041g() && dVar2 != null && dVar != null && !this.f4282k.isEmpty() && this.f4279h != null) {
                    C0996r0.m5124a(dVar.m5230h(), dVar2.m5230h(), this.f4287p, this.f4285n, true);
                    ViewTreeObserverOnPreDrawListenerC0807n0.m4220a(viewGroup, new Runnable() { // from class: androidx.fragment.app.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0969e.g.m5016h(dVar, dVar2, this);
                        }
                    });
                    this.f4280i.addAll(this.f4285n.values());
                    if (!this.f4284m.isEmpty()) {
                        String str = this.f4284m.get(0);
                        str.getClass();
                        view2 = this.f4285n.get(str);
                        this.f4278g.mo5145v(this.f4279h, view2);
                    }
                    this.f4281j.addAll(this.f4286o.values());
                    if (!this.f4283l.isEmpty()) {
                        String str2 = this.f4283l.get(0);
                        str2.getClass();
                        final View view3 = this.f4286o.get(str2);
                        if (view3 != null) {
                            final AbstractC1000t0 abstractC1000t0 = this.f4278g;
                            ViewTreeObserverOnPreDrawListenerC0807n0.m4220a(viewGroup, new Runnable() { // from class: androidx.fragment.app.j
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0969e.g.m5017i(abstractC1000t0, view3, rect);
                                }
                            });
                            z10 = true;
                        }
                    }
                    this.f4278g.mo5147z(this.f4279h, view, this.f4280i);
                    AbstractC1000t0 abstractC1000t1 = this.f4278g;
                    Object obj2 = this.f4279h;
                    abstractC1000t1.mo5143s(obj2, null, null, null, null, obj2, this.f4281j);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<h> it2 = this.f4275d.iterator();
            Object objMo5141p = null;
            Object objMo5141p2 = null;
            while (it2.hasNext()) {
                h next = it2.next();
                AbstractC1012z0.d dVarM5014a = next.m5014a();
                z10 = z10;
                Object objMo5137h = this.f4278g.mo5137h(next.m5040f());
                if (objMo5137h != null) {
                    ArrayList<View> arrayList3 = new ArrayList<>();
                    Iterator<h> it3 = it2;
                    View view4 = dVarM5014a.m5230h().mView;
                    view4.getClass();
                    m5022n(arrayList3, view4);
                    if (this.f4279h != null && (dVarM5014a == dVar2 || dVarM5014a == dVar)) {
                        if (dVarM5014a == dVar2) {
                            arrayList3.removeAll(C20771a0.m97519H0(this.f4280i));
                        } else {
                            arrayList3.removeAll(C20771a0.m97519H0(this.f4281j));
                        }
                    }
                    boolean zIsEmpty = arrayList3.isEmpty();
                    AbstractC1000t0 abstractC1000t2 = this.f4278g;
                    if (zIsEmpty) {
                        abstractC1000t2.mo5133a(objMo5137h, view);
                        obj = objMo5137h;
                        arrayList = arrayList3;
                    } else {
                        abstractC1000t2.mo5134b(objMo5137h, arrayList3);
                        this.f4278g.mo5143s(objMo5137h, objMo5137h, arrayList3, null, null, null, null);
                        obj = objMo5137h;
                        arrayList = arrayList3;
                        if (dVarM5014a.m5229g() == AbstractC1012z0.d.b.GONE) {
                            dVarM5014a.m5238q(false);
                            ArrayList<View> arrayList4 = new ArrayList<>(arrayList);
                            arrayList4.remove(dVarM5014a.m5230h().mView);
                            this.f4278g.mo5142r(obj, dVarM5014a.m5230h().mView, arrayList4);
                            ViewTreeObserverOnPreDrawListenerC0807n0.m4220a(viewGroup, new Runnable() { // from class: androidx.fragment.app.k
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0969e.g.m5018j(arrayList);
                                }
                            });
                        }
                    }
                    if (dVarM5014a.m5229g() == AbstractC1012z0.d.b.VISIBLE) {
                        arrayList2.addAll(arrayList);
                        if (z10) {
                            this.f4278g.mo5144u(obj, rect);
                        }
                        if (FragmentManager.m4776L0(2)) {
                            Log.v("FragmentManager", "Entering Transition: " + obj);
                            Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                            for (View view5 : arrayList) {
                                view5.getClass();
                                Log.v("FragmentManager", "View: " + view5);
                            }
                        }
                    } else {
                        this.f4278g.mo5145v(obj, view2);
                        if (FragmentManager.m4776L0(2)) {
                            Log.v("FragmentManager", "Exiting Transition: " + obj);
                            Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                            for (View view6 : arrayList) {
                                view6.getClass();
                                Log.v("FragmentManager", "View: " + view6);
                            }
                        }
                    }
                    boolean zM5042h = next.m5042h();
                    AbstractC1000t0 abstractC1000t3 = this.f4278g;
                    if (zM5042h) {
                        objMo5141p = abstractC1000t3.mo5141p(objMo5141p, obj, null);
                    } else {
                        objMo5141p2 = abstractC1000t3.mo5141p(objMo5141p2, obj, null);
                    }
                    it2 = it3;
                }
            }
            Object objMo5140o = this.f4278g.mo5140o(objMo5141p, objMo5141p2, this.f4279h);
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Final merged transition: " + objMo5140o);
            }
            return new C20232n<>(arrayList2, objMo5140o);
        }

        /* JADX INFO: renamed from: p */
        public final Object m5024p() {
            return this.f4289r;
        }

        /* JADX INFO: renamed from: q */
        public final AbstractC1012z0.d m5025q() {
            return this.f4276e;
        }

        /* JADX INFO: renamed from: r */
        public final AbstractC1012z0.d m5026r() {
            return this.f4277f;
        }

        /* JADX INFO: renamed from: s */
        public final AbstractC1000t0 m5027s() {
            return this.f4278g;
        }

        /* JADX INFO: renamed from: t */
        public final List<h> m5028t() {
            return this.f4275d;
        }

        /* JADX INFO: renamed from: u */
        public final boolean m5029u() {
            List<h> list = this.f4275d;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((h) it.next()).m5014a().m5230h().mTransitioning) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: v */
        public final void m5030v(ArrayList<View> arrayList, ViewGroup viewGroup, InterfaceC16556a<C20221e0> interfaceC16556a) {
            C0996r0.m5127e(arrayList, 4);
            ArrayList<String> arrayListM5155q = this.f4278g.m5155q(this.f4281j);
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
                Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
                for (View view : this.f4280i) {
                    view.getClass();
                    View view2 = view;
                    Log.v("FragmentManager", "View: " + view2 + " Name: " + C0762c1.m3970J(view2));
                }
                Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
                for (View view3 : this.f4281j) {
                    view3.getClass();
                    View view4 = view3;
                    Log.v("FragmentManager", "View: " + view4 + " Name: " + C0762c1.m3970J(view4));
                }
            }
            interfaceC16556a.invoke();
            this.f4278g.m5158y(viewGroup, this.f4280i, this.f4281j, arrayListM5155q, this.f4282k);
            C0996r0.m5127e(arrayList, 0);
            this.f4278g.mo5130A(this.f4279h, this.f4280i, this.f4281j);
        }

        /* JADX INFO: renamed from: w */
        public final void m5031w(Object obj) {
            this.f4289r = obj;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.e$h */
    public static final class h extends f {

        /* JADX INFO: renamed from: b */
        public final Object f4300b;

        /* JADX INFO: renamed from: c */
        public final boolean f4301c;

        /* JADX INFO: renamed from: d */
        public final Object f4302d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC1012z0.d dVar, boolean z10, boolean z11) {
            Object returnTransition;
            super(dVar);
            dVar.getClass();
            AbstractC1012z0.d.b bVarM5229g = dVar.m5229g();
            AbstractC1012z0.d.b bVar = AbstractC1012z0.d.b.VISIBLE;
            if (bVarM5229g == bVar) {
                Fragment fragmentM5230h = dVar.m5230h();
                returnTransition = z10 ? fragmentM5230h.getReenterTransition() : fragmentM5230h.getEnterTransition();
            } else {
                Fragment fragmentM5230h2 = dVar.m5230h();
                returnTransition = z10 ? fragmentM5230h2.getReturnTransition() : fragmentM5230h2.getExitTransition();
            }
            this.f4300b = returnTransition;
            this.f4301c = dVar.m5229g() == bVar ? z10 ? dVar.m5230h().getAllowReturnTransitionOverlap() : dVar.m5230h().getAllowEnterTransitionOverlap() : true;
            this.f4302d = z11 ? z10 ? dVar.m5230h().getSharedElementReturnTransition() : dVar.m5230h().getSharedElementEnterTransition() : null;
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC1000t0 m5037c() {
            AbstractC1000t0 abstractC1000t0M5038d = m5038d(this.f4300b);
            AbstractC1000t0 abstractC1000t0M5038d2 = m5038d(this.f4302d);
            if (abstractC1000t0M5038d == null || abstractC1000t0M5038d2 == null || abstractC1000t0M5038d == abstractC1000t0M5038d2) {
                return abstractC1000t0M5038d == null ? abstractC1000t0M5038d2 : abstractC1000t0M5038d;
            }
            StringBuilder sb2 = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
            sb2.append(m5014a().m5230h());
            sb2.append(" returned Transition ");
            sb2.append(this.f4300b);
            Object obj = this.f4302d;
            sb2.append(" which uses a different Transition  type than its shared element transition ");
            sb2.append(obj);
            throw new IllegalArgumentException(sb2.toString().toString());
        }

        /* JADX INFO: renamed from: d */
        public final AbstractC1000t0 m5038d(Object obj) {
            if (obj == null) {
                return null;
            }
            AbstractC1000t0 abstractC1000t0 = C0996r0.f4380b;
            if (abstractC1000t0 != null && abstractC1000t0.mo5136g(obj)) {
                return abstractC1000t0;
            }
            AbstractC1000t0 abstractC1000t1 = C0996r0.f4381c;
            if (abstractC1000t1 != null && abstractC1000t1.mo5136g(obj)) {
                return abstractC1000t1;
            }
            StringBuilder sb2 = new StringBuilder("Transition ");
            sb2.append(obj);
            Fragment fragmentM5230h = m5014a().m5230h();
            sb2.append(" for fragment ");
            sb2.append(fragmentM5230h);
            sb2.append(" is not a valid framework Transition or AndroidX Transition");
            throw new IllegalArgumentException(sb2.toString());
        }

        /* JADX INFO: renamed from: e */
        public final Object m5039e() {
            return this.f4302d;
        }

        /* JADX INFO: renamed from: f */
        public final Object m5040f() {
            return this.f4300b;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m5041g() {
            return this.f4302d != null;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m5042h() {
            return this.f4301c;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.e$i */
    public static final class i extends AbstractC15528u implements InterfaceC16567l<Map.Entry<String, View>, Boolean> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Collection<String> f4303f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Collection<String> collection) {
            super(1);
            this.f4303f = collection;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Map.Entry<String, View> entry) {
            entry.getClass();
            return Boolean.valueOf(C20771a0.m97525Q(this.f4303f, C0762c1.m3970J(entry.getValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0969e(ViewGroup viewGroup) {
        super(viewGroup);
        viewGroup.getClass();
    }

    /* JADX INFO: renamed from: C */
    public static void m4995C(C0969e c0969e, AbstractC1012z0.d dVar) {
        c0969e.getClass();
        dVar.getClass();
        c0969e.m5197c(dVar);
    }

    @SuppressLint({"NewApi", "PrereleaseSdkCoreDependency"})
    /* JADX INFO: renamed from: D */
    public final void m4996D(List<b> list) {
        ArrayList<b> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C20808w.m97740A(arrayList2, ((b) it.next()).m5014a().m5228f());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        boolean z10 = false;
        for (b bVar : list) {
            Context context = m5211r().getContext();
            AbstractC1012z0.d dVarM5014a = bVar.m5014a();
            context.getClass();
            C1005w.a aVarM5006c = bVar.m5006c(context);
            if (aVarM5006c != null) {
                if (aVarM5006c.f4416b == null) {
                    arrayList.add(bVar);
                } else {
                    Fragment fragmentM5230h = dVarM5014a.m5230h();
                    if (dVarM5014a.m5228f().isEmpty()) {
                        if (dVarM5014a.m5229g() == AbstractC1012z0.d.b.GONE) {
                            dVarM5014a.m5238q(false);
                        }
                        dVarM5014a.m5225b(new c(bVar));
                        z10 = true;
                    } else if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragmentM5230h + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        for (b bVar2 : arrayList) {
            AbstractC1012z0.d dVarM5014a2 = bVar2.m5014a();
            Fragment fragmentM5230h2 = dVarM5014a2.m5230h();
            if (zIsEmpty) {
                if (!z10) {
                    dVarM5014a2.m5225b(new a(bVar2));
                } else if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentM5230h2 + " as Animations cannot run alongside Animators.");
                }
            } else if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + fragmentM5230h2 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m4997E(List<h> list, boolean z10, AbstractC1012z0.d dVar, AbstractC1012z0.d dVar2) {
        ArrayList arrayList;
        Iterator it;
        AbstractC1000t0 abstractC1000t0;
        ArrayList arrayList2;
        byte b10;
        int i10;
        String strM5125b;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            if (!((h) obj).m5015b()) {
                arrayList3.add(obj);
            }
        }
        ArrayList<h> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (((h) obj2).m5037c() != null) {
                arrayList4.add(obj2);
            }
        }
        AbstractC1000t0 abstractC1000t1 = null;
        Object objMo5131B = null;
        for (h hVar : arrayList4) {
            AbstractC1000t0 abstractC1000t0M5037c = hVar.m5037c();
            if (abstractC1000t1 != null && abstractC1000t0M5037c != abstractC1000t1) {
                StringBuilder sb2 = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb2.append(hVar.m5014a().m5230h());
                Object objM5040f = hVar.m5040f();
                sb2.append(" returned Transition ");
                sb2.append(objM5040f);
                sb2.append(" which uses a different Transition type than other Fragments.");
                throw new IllegalArgumentException(sb2.toString().toString());
            }
            abstractC1000t1 = abstractC1000t0M5037c;
        }
        if (abstractC1000t1 == null) {
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        C20363a c20363a = new C20363a();
        ArrayList<String> arrayList7 = new ArrayList<>();
        ArrayList<String> arrayList8 = new ArrayList<>();
        C20363a<String, View> c20363a2 = new C20363a<>();
        C20363a<String, View> c20363a3 = new C20363a<>();
        ArrayList<String> sharedElementTargetNames = arrayList7;
        Iterator it2 = arrayList4.iterator();
        ArrayList<String> sharedElementSourceNames = arrayList8;
        while (it2.hasNext()) {
            h hVar2 = (h) it2.next();
            if (!hVar2.m5041g() || dVar == null || dVar2 == null) {
                arrayList = arrayList4;
                it = it2;
                abstractC1000t0 = abstractC1000t1;
                arrayList2 = arrayList5;
            } else {
                objMo5131B = abstractC1000t1.mo5131B(abstractC1000t1.mo5137h(hVar2.m5039e()));
                sharedElementSourceNames = dVar2.m5230h().getSharedElementSourceNames();
                sharedElementSourceNames.getClass();
                ArrayList<String> sharedElementSourceNames2 = dVar.m5230h().getSharedElementSourceNames();
                sharedElementSourceNames2.getClass();
                ArrayList<String> sharedElementTargetNames2 = dVar.m5230h().getSharedElementTargetNames();
                sharedElementTargetNames2.getClass();
                int size = sharedElementTargetNames2.size();
                arrayList = arrayList4;
                it = it2;
                int i11 = 0;
                while (true) {
                    b10 = -1;
                    if (i11 >= size) {
                        break;
                    }
                    AbstractC1000t0 abstractC1000t2 = abstractC1000t1;
                    int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames2.get(i11));
                    if (iIndexOf != -1) {
                        sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i11));
                    }
                    i11++;
                    abstractC1000t1 = abstractC1000t2;
                }
                abstractC1000t0 = abstractC1000t1;
                sharedElementTargetNames = dVar2.m5230h().getSharedElementTargetNames();
                sharedElementTargetNames.getClass();
                C20232n c20232nM95628a = !z10 ? C20238t.m95628a(dVar.m5230h().getExitTransitionCallback(), dVar2.m5230h().getEnterTransitionCallback()) : C20238t.m95628a(dVar.m5230h().getEnterTransitionCallback(), dVar2.m5230h().getExitTransitionCallback());
                AbstractC14459y abstractC14459y = (AbstractC14459y) c20232nM95628a.m95606a();
                AbstractC14459y abstractC14459y2 = (AbstractC14459y) c20232nM95628a.m95607b();
                int size2 = sharedElementSourceNames.size();
                int i12 = 0;
                while (i12 < size2) {
                    String str = sharedElementSourceNames.get(i12);
                    str.getClass();
                    byte b11 = b10;
                    String str2 = str;
                    String str3 = sharedElementTargetNames.get(i12);
                    str3.getClass();
                    c20363a.put(str2, str3);
                    i12++;
                    b10 = b11;
                    arrayList5 = arrayList5;
                }
                arrayList2 = arrayList5;
                int i13 = 2;
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    Iterator<String> it3 = sharedElementTargetNames.iterator();
                    while (true) {
                        i10 = i13;
                        if (!it3.hasNext()) {
                            break;
                        }
                        Log.v("FragmentManager", "Name: " + it3.next());
                        i13 = i10;
                        it3 = it3;
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator<String> it4 = sharedElementSourceNames.iterator(); it4.hasNext(); it4 = it4) {
                        Log.v("FragmentManager", "Name: " + it4.next());
                    }
                } else {
                    i10 = 2;
                }
                View view = dVar.m5230h().mView;
                view.getClass();
                m4998F(c20363a2, view);
                c20363a2.m95996q(sharedElementSourceNames);
                if (abstractC14459y != null) {
                    if (FragmentManager.m4776L0(i10)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + dVar);
                    }
                    abstractC14459y.m75578d(sharedElementSourceNames, c20363a2);
                    int size3 = sharedElementSourceNames.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i14 = size3 - 1;
                            String str4 = sharedElementSourceNames.get(size3);
                            str4.getClass();
                            String str5 = str4;
                            View view2 = c20363a2.get(str5);
                            if (view2 == null) {
                                c20363a.remove(str5);
                            } else if (!C15526s.m79938b(str5, C0762c1.m3970J(view2))) {
                                c20363a.put(C0762c1.m3970J(view2), (String) c20363a.remove(str5));
                            }
                            if (i14 < 0) {
                                break;
                            } else {
                                size3 = i14;
                            }
                        }
                    }
                } else {
                    c20363a.m95996q(c20363a2.keySet());
                }
                View view3 = dVar2.m5230h().mView;
                view3.getClass();
                m4998F(c20363a3, view3);
                c20363a3.m95996q(sharedElementTargetNames);
                c20363a3.m95996q(c20363a.values());
                if (abstractC14459y2 != null) {
                    if (FragmentManager.m4776L0(i10)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + dVar2);
                    }
                    abstractC14459y2.m75578d(sharedElementTargetNames, c20363a3);
                    int size4 = sharedElementTargetNames.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i15 = size4 - 1;
                            String str6 = sharedElementTargetNames.get(size4);
                            str6.getClass();
                            String str7 = str6;
                            View view4 = c20363a3.get(str7);
                            if (view4 == null) {
                                String strM5125b2 = C0996r0.m5125b(c20363a, str7);
                                if (strM5125b2 != null) {
                                    c20363a.remove(strM5125b2);
                                }
                            } else if (!C15526s.m79938b(str7, C0762c1.m3970J(view4)) && (strM5125b = C0996r0.m5125b(c20363a, str7)) != null) {
                                c20363a.put(strM5125b, C0762c1.m3970J(view4));
                            }
                            if (i15 < 0) {
                                break;
                            } else {
                                size4 = i15;
                            }
                        }
                    }
                } else {
                    C0996r0.m5126d(c20363a, c20363a3);
                }
                Collection<String> collectionKeySet = c20363a.keySet();
                collectionKeySet.getClass();
                m4999G(c20363a2, collectionKeySet);
                Collection<String> collectionValues = c20363a.values();
                collectionValues.getClass();
                m4999G(c20363a3, collectionValues);
                if (c20363a.isEmpty()) {
                    Log.i("FragmentManager", "Ignoring shared elements transition " + objMo5131B + " between " + dVar + " and " + dVar2 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                    arrayList2.clear();
                    arrayList6.clear();
                    arrayList4 = arrayList;
                    it2 = it;
                    abstractC1000t1 = abstractC1000t0;
                    arrayList5 = arrayList2;
                    objMo5131B = null;
                }
            }
            arrayList4 = arrayList;
            it2 = it;
            abstractC1000t1 = abstractC1000t0;
            arrayList5 = arrayList2;
        }
        ArrayList arrayList9 = arrayList4;
        AbstractC1000t0 abstractC1000t3 = abstractC1000t1;
        ArrayList arrayList10 = arrayList5;
        if (objMo5131B == null) {
            if (arrayList9.isEmpty()) {
                return;
            }
            Iterator it5 = arrayList9.iterator();
            while (it5.hasNext()) {
                if (((h) it5.next()).m5040f() == null) {
                }
            }
            return;
        }
        g gVar = new g(arrayList9, dVar, dVar2, abstractC1000t3, objMo5131B, arrayList10, arrayList6, c20363a, sharedElementTargetNames, sharedElementSourceNames, c20363a2, c20363a3, z10);
        Iterator it6 = arrayList9.iterator();
        while (it6.hasNext()) {
            ((h) it6.next()).m5014a().m5225b(gVar);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m4998F(Map<String, View> map, View view) {
        String strM3970J = C0762c1.m3970J(view);
        if (strM3970J != null) {
            map.put(strM3970J, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    m4998F(map, childAt);
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m4999G(C20363a<String, View> c20363a, Collection<String> collection) {
        Set<Map.Entry<String, View>> setEntrySet = c20363a.entrySet();
        setEntrySet.getClass();
        C20808w.m97750K(setEntrySet, new i(collection));
    }

    /* JADX INFO: renamed from: H */
    public final void m5000H(List<? extends AbstractC1012z0.d> list) {
        Fragment fragmentM5230h = ((AbstractC1012z0.d) C20771a0.m97544j0(list)).m5230h();
        for (AbstractC1012z0.d dVar : list) {
            dVar.m5230h().mAnimationInfo.f4120c = fragmentM5230h.mAnimationInfo.f4120c;
            dVar.m5230h().mAnimationInfo.f4121d = fragmentM5230h.mAnimationInfo.f4121d;
            dVar.m5230h().mAnimationInfo.f4122e = fragmentM5230h.mAnimationInfo.f4122e;
            dVar.m5230h().mAnimationInfo.f4123f = fragmentM5230h.mAnimationInfo.f4123f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    @Override // androidx.fragment.app.AbstractC1012z0
    /* JADX INFO: renamed from: d */
    public void mo5001d(List<? extends AbstractC1012z0.d> list, boolean z10) {
        AbstractC1012z0.d dVar;
        Object next;
        list.getClass();
        Iterator<T> it = list.iterator();
        while (true) {
            dVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AbstractC1012z0.d dVar2 = (AbstractC1012z0.d) next;
            AbstractC1012z0.d.b.a aVar = AbstractC1012z0.d.b.f4456a;
            View view = dVar2.m5230h().mView;
            view.getClass();
            AbstractC1012z0.d.b bVarM5244a = aVar.m5244a(view);
            AbstractC1012z0.d.b bVar = AbstractC1012z0.d.b.VISIBLE;
            if (bVarM5244a == bVar && dVar2.m5229g() != bVar) {
                break;
            }
        }
        AbstractC1012z0.d dVar3 = (AbstractC1012z0.d) next;
        ListIterator<? extends AbstractC1012z0.d> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            AbstractC1012z0.d dVarPrevious = listIterator.previous();
            AbstractC1012z0.d dVar4 = dVarPrevious;
            AbstractC1012z0.d.b.a aVar2 = AbstractC1012z0.d.b.f4456a;
            View view2 = dVar4.m5230h().mView;
            view2.getClass();
            AbstractC1012z0.d.b bVarM5244a2 = aVar2.m5244a(view2);
            AbstractC1012z0.d.b bVar2 = AbstractC1012z0.d.b.VISIBLE;
            if (bVarM5244a2 != bVar2 && dVar4.m5229g() == bVar2) {
                dVar = dVarPrevious;
                break;
            }
        }
        AbstractC1012z0.d dVar5 = dVar;
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "Executing operations from " + dVar3 + " to " + dVar5);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m5000H(list);
        for (final AbstractC1012z0.d dVar6 : list) {
            arrayList.add(new b(dVar6, z10));
            boolean z11 = false;
            if (z10) {
                if (dVar6 == dVar3) {
                    z11 = true;
                }
            } else if (dVar6 == dVar5) {
                z11 = true;
            }
            arrayList2.add(new h(dVar6, z10, z11));
            dVar6.m5224a(new Runnable() { // from class: androidx.fragment.app.c
                @Override // java.lang.Runnable
                public final void run() {
                    C0969e.m4995C(this.f4247a, dVar6);
                }
            });
        }
        m4997E(arrayList2, z10, dVar3, dVar5);
        m4996D(arrayList);
    }
}
