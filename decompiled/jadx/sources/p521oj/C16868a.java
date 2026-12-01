package p521oj;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.core.view.InterfaceC0771e0;
import androidx.core.view.InterfaceC0787i0;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.kernel.R$id;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.LinkedList;
import p419jj.InterfaceC14921b;
import p419jj.InterfaceC14924e;
import p461lj.InterfaceC15742a;
import p461lj.InterfaceC15748g;
import p482mj.C16005a;
import p497nj.C16492a;
import p497nj.InterpolatorC16493b;

/* JADX INFO: renamed from: oj.a */
/* JADX INFO: loaded from: classes3.dex */
public class C16868a implements InterfaceC14921b, InterfaceC15742a, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public View f87293a;

    /* JADX INFO: renamed from: b */
    public View f87294b;

    /* JADX INFO: renamed from: c */
    public View f87295c;

    /* JADX INFO: renamed from: d */
    public View f87296d;

    /* JADX INFO: renamed from: e */
    public View f87297e;

    /* JADX INFO: renamed from: f */
    public int f87298f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f87299g = true;

    /* JADX INFO: renamed from: h */
    public boolean f87300h = true;

    /* JADX INFO: renamed from: i */
    public C16005a f87301i = new C16005a();

    public C16868a(View view) {
        this.f87295c = view;
        this.f87294b = view;
        this.f87293a = view;
    }

    @Override // p419jj.InterfaceC14921b
    /* JADX INFO: renamed from: a */
    public void mo77383a(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f87293a.getLeft(), -this.f87293a.getTop());
        View view = this.f87295c;
        View view2 = this.f87293a;
        if (view != view2) {
            this.f87295c = m84279l(view2, pointF, view);
        }
        View view3 = this.f87295c;
        View view4 = this.f87293a;
        C16005a c16005a = this.f87301i;
        if (view3 == view4) {
            c16005a.f84736a = null;
        } else {
            c16005a.f84736a = pointF;
        }
    }

    @Override // p419jj.InterfaceC14921b
    /* JADX INFO: renamed from: b */
    public void mo77384b(boolean z10) {
        this.f87301i.f84738c = z10;
    }

    @Override // p419jj.InterfaceC14921b
    /* JADX INFO: renamed from: c */
    public ValueAnimator.AnimatorUpdateListener mo77385c(int i10) {
        View view = this.f87295c;
        if (view == null || i10 == 0) {
            return null;
        }
        if ((i10 >= 0 || !view.canScrollVertically(1)) && (i10 <= 0 || !this.f87295c.canScrollVertically(-1))) {
            return null;
        }
        this.f87298f = i10;
        return this;
    }

    @Override // p419jj.InterfaceC14921b
    /* JADX INFO: renamed from: d */
    public void mo77386d(InterfaceC15748g interfaceC15748g) {
        if (interfaceC15748g instanceof C16005a) {
            this.f87301i = (C16005a) interfaceC15748g;
        } else {
            this.f87301i.f84737b = interfaceC15748g;
        }
    }

    @Override // p419jj.InterfaceC14921b
    /* JADX INFO: renamed from: e */
    public View mo77387e() {
        return this.f87295c;
    }

    @Override // p419jj.InterfaceC14921b
    /* JADX INFO: renamed from: f */
    public boolean mo77388f() {
        return this.f87299g && this.f87301i.mo80876a(this.f87293a);
    }

    @Override // p419jj.InterfaceC14921b
    /* JADX INFO: renamed from: g */
    public void mo77389g(int i10, int i11, int i12) {
        boolean z10;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z11 = true;
        if (i11 == -1 || (viewFindViewById2 = this.f87294b.findViewById(i11)) == null) {
            z10 = false;
        } else if (i10 > 0) {
            viewFindViewById2.setTranslationY(i10);
            z10 = true;
        } else {
            if (viewFindViewById2.getTranslationY() > LlmConfig.TEMPERATURE_MIN) {
                viewFindViewById2.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            }
            z10 = false;
        }
        if (i12 == -1 || (viewFindViewById = this.f87294b.findViewById(i12)) == null) {
            z11 = z10;
        } else if (i10 < 0) {
            viewFindViewById.setTranslationY(i10);
        } else {
            if (viewFindViewById.getTranslationY() < LlmConfig.TEMPERATURE_MIN) {
                viewFindViewById.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            }
            z11 = z10;
        }
        View view = this.f87294b;
        if (z11) {
            view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
        } else {
            view.setTranslationY(i10);
        }
        View view2 = this.f87296d;
        if (view2 != null) {
            view2.setTranslationY(Math.max(0, i10));
        }
        View view3 = this.f87297e;
        if (view3 != null) {
            view3.setTranslationY(Math.min(0, i10));
        }
    }

    @Override // p419jj.InterfaceC14921b
    public View getView() {
        return this.f87293a;
    }

    @Override // p419jj.InterfaceC14921b
    /* JADX INFO: renamed from: h */
    public boolean mo77390h() {
        return this.f87300h && this.f87301i.mo80877b(this.f87293a);
    }

    @Override // p419jj.InterfaceC14921b
    /* JADX INFO: renamed from: i */
    public void mo77391i(InterfaceC14924e interfaceC14924e, View view, View view2) {
        m84278k(this.f87293a, interfaceC14924e);
        if (view == null && view2 == null) {
            return;
        }
        this.f87296d = view;
        this.f87297e = view2;
        FrameLayout frameLayout = new FrameLayout(this.f87293a.getContext());
        int iIndexOfChild = interfaceC14924e.mo63889e().getLayout().indexOfChild(this.f87293a);
        interfaceC14924e.mo63889e().getLayout().removeView(this.f87293a);
        frameLayout.addView(this.f87293a, 0, new ViewGroup.LayoutParams(-1, -1));
        interfaceC14924e.mo63889e().getLayout().addView(frameLayout, iIndexOfChild, this.f87293a.getLayoutParams());
        this.f87293a = frameLayout;
        if (view != null) {
            view.setTag(R$id.srl_tag, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int iIndexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = InterpolatorC16493b.m82872h(view);
            viewGroup.addView(new Space(this.f87293a.getContext()), iIndexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 != null) {
            view2.setTag(R$id.srl_tag, "fixed-bottom");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
            int iIndexOfChild3 = viewGroup2.indexOfChild(view2);
            viewGroup2.removeView(view2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
            layoutParams2.height = InterpolatorC16493b.m82872h(view2);
            viewGroup2.addView(new Space(this.f87293a.getContext()), iIndexOfChild3, layoutParams2);
            layoutParams3.gravity = 80;
            frameLayout.addView(view2, 1, layoutParams3);
        }
    }

    @Override // p461lj.InterfaceC15742a
    /* JADX INFO: renamed from: j */
    public void mo80875j(boolean z10, boolean z11) {
        this.f87299g = z10;
        this.f87300h = z11;
    }

    /* JADX INFO: renamed from: k */
    public void m84278k(View view, InterfaceC14924e interfaceC14924e) {
        boolean zIsInEditMode = this.f87293a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof InterfaceC0787i0) || (view2 instanceof InterfaceC0771e0))) {
                break;
            }
            view = m84280m(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!zIsInEditMode) {
                C16492a.m82864a(view, interfaceC14924e, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f87295c = view2;
        }
    }

    /* JADX INFO: renamed from: l */
    public View m84279l(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (InterpolatorC16493b.m82871g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && InterpolatorC16493b.m82869e(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewM84279l = m84279l(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewM84279l;
                }
            }
        }
        return view2;
    }

    /* JADX INFO: renamed from: m */
    public View m84280m(View view, boolean z10) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z10 || view3 != view) && InterpolatorC16493b.m82869e(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                        linkedList.add(viewGroup.getChildAt(i10));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f87298f) * this.f87295c.getScaleY();
            View view = this.f87295c;
            if (view instanceof AbsListView) {
                InterpolatorC16493b.m82874j((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f87298f = iIntValue;
    }
}
