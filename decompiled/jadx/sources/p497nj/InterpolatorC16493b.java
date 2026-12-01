package p497nj;

import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.InterfaceC0771e0;
import androidx.core.view.InterfaceC0787i0;
import androidx.core.view.InterfaceC0815p0;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.artillery.ctc.uitls.MemoryConstants;
import com.scwang.smart.refresh.layout.kernel.R$id;
import com.zijun.voicelib.llm.LlmConfig;
import p419jj.InterfaceC14920a;

/* JADX INFO: renamed from: nj.b */
/* JADX INFO: loaded from: classes3.dex */
public class InterpolatorC16493b implements Interpolator {

    /* JADX INFO: renamed from: b */
    public static int f86000b = 0;

    /* JADX INFO: renamed from: c */
    public static int f86001c = 1;

    /* JADX INFO: renamed from: d */
    public static float f86002d = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: e */
    public static final float f86003e;

    /* JADX INFO: renamed from: f */
    public static final float f86004f;

    /* JADX INFO: renamed from: a */
    public int f86005a;

    static {
        float fM82875k = 1.0f / m82875k(1.0f);
        f86003e = fM82875k;
        f86004f = 1.0f - (fM82875k * m82875k(1.0f));
    }

    public InterpolatorC16493b(int i10) {
        this.f86005a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m82865a(View view, PointF pointF, boolean z10) {
        if (view.canScrollVertically(1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !m82870f(view)) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (m82871g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    Object tag = childAt.getTag(R$id.srl_tag);
                    if ("fixed".equals(tag) || "fixed-top".equals(tag)) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean zM82865a = m82865a(childAt, pointF, z10);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return zM82865a;
                }
            }
        }
        return z10 || view.canScrollVertically(-1);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m82866b(View view, PointF pointF) {
        if (view.canScrollVertically(-1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(view instanceof ViewGroup) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        PointF pointF2 = new PointF();
        for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            if (m82871g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                Object tag = childAt.getTag(R$id.srl_tag);
                if ("fixed".equals(tag) || "fixed-bottom".equals(tag)) {
                    return false;
                }
                pointF.offset(pointF2.x, pointF2.y);
                boolean zM82866b = m82866b(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return zM82866b;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static int m82867c(float f10) {
        return (int) ((f10 * f86002d) + 0.5f);
    }

    /* JADX INFO: renamed from: d */
    public static void m82868d(View view, int i10) {
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i10);
            return;
        }
        if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i10);
            return;
        }
        if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i10);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).fling(i10);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m82869e(View view) {
        if (view instanceof InterfaceC14920a) {
            return false;
        }
        return m82870f(view) || (view instanceof ViewPager) || (view instanceof InterfaceC0787i0);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m82870f(View view) {
        if (view instanceof InterfaceC14920a) {
            return false;
        }
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof InterfaceC0815p0) || (view instanceof WebView) || (view instanceof InterfaceC0771e0);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m82871g(View view, View view2, float f10, float f11, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f10, f11};
        fArr[0] = (view.getScrollX() - view2.getLeft()) + f10;
        float scrollY = fArr[1] + (view.getScrollY() - view2.getTop());
        fArr[1] = scrollY;
        float f12 = fArr[0];
        boolean z10 = f12 >= LlmConfig.TEMPERATURE_MIN && scrollY >= LlmConfig.TEMPERATURE_MIN && f12 < ((float) view2.getWidth()) && fArr[1] < ((float) view2.getHeight());
        if (z10 && pointF != null) {
            pointF.set(fArr[0] - f10, fArr[1] - f11);
        }
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public static int m82872h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i10 = layoutParams.height;
        view.measure(childMeasureSpec, i10 > 0 ? View.MeasureSpec.makeMeasureSpec(i10, MemoryConstants.f12967GB) : View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: i */
    public static float m82873i(int i10) {
        return i10 / f86002d;
    }

    /* JADX INFO: renamed from: j */
    public static void m82874j(AbsListView absListView, int i10) {
        absListView.scrollListBy(i10);
    }

    /* JADX INFO: renamed from: k */
    public static float m82875k(float f10) {
        float f11 = f10 * 8.0f;
        return f11 < 1.0f ? f11 - (1.0f - ((float) Math.exp(-f11))) : ((1.0f - ((float) Math.exp(1.0f - f11))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        if (this.f86005a == f86001c) {
            float f11 = 1.0f - f10;
            return 1.0f - (f11 * f11);
        }
        float fM82875k = f86003e * m82875k(f10);
        return fM82875k > LlmConfig.TEMPERATURE_MIN ? fM82875k + f86004f : fM82875k;
    }
}
