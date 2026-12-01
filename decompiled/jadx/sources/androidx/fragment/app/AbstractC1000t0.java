package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0762c1;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0807n0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p566q1.C17536f;

/* JADX INFO: renamed from: androidx.fragment.app.t0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public abstract class AbstractC1000t0 {

    /* JADX INFO: renamed from: androidx.fragment.app.t0$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f4400a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f4401b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ArrayList f4402c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ArrayList f4403d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayList f4404e;

        public a(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f4400a = i10;
            this.f4401b = arrayList;
            this.f4402c = arrayList2;
            this.f4403d = arrayList3;
            this.f4404e = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i10 = 0; i10 < this.f4400a; i10++) {
                C0762c1.m3965G0((View) this.f4401b.get(i10), (String) this.f4402c.get(i10));
                C0762c1.m3965G0((View) this.f4403d.get(i10), (String) this.f4404e.get(i10));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m5148f(List<View> list, View view) {
        int size = list.size();
        if (m5149i(list, view, size)) {
            return;
        }
        if (C0762c1.m3970J(view) != null) {
            list.add(view);
        }
        for (int i10 = size; i10 < list.size(); i10++) {
            View view2 = list.get(i10);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    if (!m5149i(list, childAt, size) && C0762c1.m3970J(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5149i(List<View> list, View view, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (list.get(i11) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m5150l(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo5130A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* JADX INFO: renamed from: B */
    public abstract Object mo5131B(Object obj);

    /* JADX INFO: renamed from: a */
    public abstract void mo5133a(Object obj, View view);

    /* JADX INFO: renamed from: b */
    public abstract void mo5134b(Object obj, ArrayList<View> arrayList);

    /* JADX INFO: renamed from: c */
    public void mo5151c(Object obj) {
    }

    /* JADX INFO: renamed from: d */
    public void mo5152d(Object obj, Runnable runnable) {
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo5135e(ViewGroup viewGroup, Object obj);

    /* JADX INFO: renamed from: g */
    public abstract boolean mo5136g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract Object mo5137h(Object obj);

    /* JADX INFO: renamed from: j */
    public Object mo5153j(ViewGroup viewGroup, Object obj) {
        return null;
    }

    /* JADX INFO: renamed from: k */
    public void m5154k(View view, Rect rect) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean mo5138m() {
        if (!FragmentManager.m4776L0(4)) {
            return false;
        }
        Log.i("FragmentManager", "Older versions of AndroidX Transition do not support seeking. Add dependency on AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo5139n(Object obj) {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public abstract Object mo5140o(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: p */
    public abstract Object mo5141p(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: q */
    public ArrayList<String> m5155q(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = arrayList.get(i10);
            arrayList2.add(C0762c1.m3970J(view));
            C0762c1.m3965G0(view, null);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo5142r(Object obj, View view, ArrayList<View> arrayList);

    /* JADX INFO: renamed from: s */
    public abstract void mo5143s(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* JADX INFO: renamed from: t */
    public void mo5156t(Object obj, float f10) {
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo5144u(Object obj, Rect rect);

    /* JADX INFO: renamed from: v */
    public abstract void mo5145v(Object obj, View view);

    /* JADX INFO: renamed from: w */
    public void mo5146w(Fragment fragment, Object obj, C17536f c17536f, Runnable runnable) {
        mo5157x(fragment, obj, c17536f, null, runnable);
    }

    /* JADX INFO: renamed from: x */
    public void mo5157x(Fragment fragment, Object obj, C17536f c17536f, Runnable runnable, Runnable runnable2) {
        runnable2.run();
    }

    /* JADX INFO: renamed from: y */
    public void m5158y(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = arrayList.get(i10);
            String strM3970J = C0762c1.m3970J(view2);
            arrayList4.add(strM3970J);
            if (strM3970J != null) {
                C0762c1.m3965G0(view2, null);
                String str = map.get(strM3970J);
                for (int i11 = 0; i11 < size; i11++) {
                    if (str.equals(arrayList3.get(i11))) {
                        C0762c1.m3965G0(arrayList2.get(i11), strM3970J);
                        break;
                    }
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC0807n0.m4220a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* JADX INFO: renamed from: z */
    public abstract void mo5147z(Object obj, View view, ArrayList<View> arrayList);
}
