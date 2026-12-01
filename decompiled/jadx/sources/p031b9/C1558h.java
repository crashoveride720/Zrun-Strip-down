package p031b9;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import p365h9.C14197l;
import p677v8.C19264t;

/* JADX INFO: renamed from: b9.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C1558h implements InterfaceC1559i {

    /* JADX INFO: renamed from: a */
    public final Set<Activity> f7165a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    public volatile boolean f7166b;

    /* JADX INFO: renamed from: b9.h$a */
    public class a implements ViewTreeObserver.OnDrawListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f7167a;

        /* JADX INFO: renamed from: b9.h$a$a, reason: collision with other inner class name */
        public class RunnableC21438a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ViewTreeObserver.OnDrawListener f7169a;

            public RunnableC21438a(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.f7169a = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                C19264t.m92998b().m93005h();
                C1558h.this.f7166b = true;
                C1558h.m8178b(a.this.f7167a, this.f7169a);
                C1558h.this.f7165a.clear();
            }
        }

        public a(View view) {
            this.f7167a = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            C14197l.m74680w(new RunnableC21438a(this));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m8178b(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }

    @Override // p031b9.InterfaceC1559i
    /* JADX INFO: renamed from: a */
    public void mo8176a(Activity activity) {
        if (!this.f7166b && this.f7165a.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new a(decorView));
        }
    }
}
