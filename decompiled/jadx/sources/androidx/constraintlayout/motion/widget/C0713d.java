package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.C0728h;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.d */
/* JADX INFO: loaded from: classes.dex */
public class C0713d {

    /* JADX INFO: renamed from: a */
    public final MotionLayout f3285a;

    /* JADX INFO: renamed from: c */
    public HashSet<View> f3287c;

    /* JADX INFO: renamed from: e */
    public ArrayList<C0712c.b> f3289e;

    /* JADX INFO: renamed from: b */
    public ArrayList<C0712c> f3286b = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public String f3288d = "ViewTransitionController";

    /* JADX INFO: renamed from: f */
    public ArrayList<C0712c.b> f3290f = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.d$a */
    public class a implements C0728h.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0712c f3291a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f3292b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f3293c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f3294d;

        public a(C0712c c0712c, int i10, boolean z10, int i11) {
            this.f3291a = c0712c;
            this.f3292b = i10;
            this.f3293c = z10;
            this.f3294d = i11;
        }
    }

    public C0713d(MotionLayout motionLayout) {
        this.f3285a = motionLayout;
    }

    /* JADX INFO: renamed from: a */
    public void m3510a(C0712c c0712c) {
        this.f3286b.add(c0712c);
        this.f3287c = null;
        if (c0712c.m3500i() == 4) {
            m3514e(c0712c, true);
        } else if (c0712c.m3500i() == 5) {
            m3514e(c0712c, false);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m3511b(C0712c.b bVar) {
        if (this.f3289e == null) {
            this.f3289e = new ArrayList<>();
        }
        this.f3289e.add(bVar);
    }

    /* JADX INFO: renamed from: c */
    public void m3512c() {
        ArrayList<C0712c.b> arrayList = this.f3289e;
        if (arrayList == null) {
            return;
        }
        Iterator<C0712c.b> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m3505a();
        }
        this.f3289e.removeAll(this.f3290f);
        this.f3290f.clear();
        if (this.f3289e.isEmpty()) {
            this.f3289e = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m3513d() {
        this.f3285a.invalidate();
    }

    /* JADX INFO: renamed from: e */
    public final void m3514e(C0712c c0712c, boolean z10) {
        ConstraintLayout.getSharedValues().m3647a(c0712c.m3499h(), new a(c0712c, c0712c.m3499h(), z10, c0712c.m3498g()));
    }

    /* JADX INFO: renamed from: f */
    public void m3515f(C0712c.b bVar) {
        this.f3290f.add(bVar);
    }

    /* JADX INFO: renamed from: g */
    public void m3516g(MotionEvent motionEvent) {
        int currentState = this.f3285a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.f3287c == null) {
            this.f3287c = new HashSet<>();
            for (C0712c c0712c : this.f3286b) {
                int childCount = this.f3285a.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = this.f3285a.getChildAt(i10);
                    if (c0712c.m3501j(childAt)) {
                        childAt.getId();
                        this.f3287c.add(childAt);
                    }
                }
            }
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList<C0712c.b> arrayList = this.f3289e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<C0712c.b> it = this.f3289e.iterator();
            while (it.hasNext()) {
                it.next().m3508d(action, x10, y10);
            }
        }
        if (action == 0 || action == 1) {
            C0724d constraintSet = this.f3285a.getConstraintSet(currentState);
            for (C0712c c0712c2 : this.f3286b) {
                if (c0712c2.m3503l(action)) {
                    for (View view : this.f3287c) {
                        if (c0712c2.m3501j(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x10, (int) y10)) {
                                c0712c2.m3494c(this, this.f3285a, currentState, constraintSet, view);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m3517h(int i10, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        C0712c c0712c = null;
        for (C0712c c0712c2 : this.f3286b) {
            if (c0712c2.m3496e() == i10) {
                for (View view : viewArr) {
                    if (c0712c2.m3495d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    m3518i(c0712c2, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                c0712c = c0712c2;
            }
        }
        if (c0712c == null) {
            Log.e(this.f3288d, " Could not find ViewTransition");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3518i(C0712c c0712c, View... viewArr) {
        int currentState = this.f3285a.getCurrentState();
        if (c0712c.f3250e == 2) {
            c0712c.m3494c(this, this.f3285a, currentState, null, viewArr);
            return;
        }
        if (currentState == -1) {
            Log.w(this.f3288d, "No support for ViewTransition within transition yet. Currently: " + this.f3285a.toString());
            return;
        }
        C0724d constraintSet = this.f3285a.getConstraintSet(currentState);
        if (constraintSet == null) {
            return;
        }
        c0712c.m3494c(this, this.f3285a, currentState, constraintSet, viewArr);
    }
}
