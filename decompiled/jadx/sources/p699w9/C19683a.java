package p699w9;

import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: w9.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C19683a implements InterfaceC19684b {

    /* JADX INFO: renamed from: b */
    public static final a f98342b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final float f98343c = 0.0f;

    /* JADX INFO: renamed from: a */
    public final float f98344a;

    public /* synthetic */ C19683a(float f10, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? f98343c : f10);
    }

    @Override // p699w9.InterfaceC19684b
    /* JADX INFO: renamed from: a */
    public void mo94161a(View view) {
        view.getClass();
        ObjectAnimator.ofFloat(view, "alpha", this.f98344a, 1.0f).setDuration(300L).start();
    }

    /* JADX INFO: renamed from: w9.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public C19683a(float f10) {
        this.f98344a = f10;
    }
}
