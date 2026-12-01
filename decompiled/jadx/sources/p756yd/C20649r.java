package p756yd;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import p781zd.C21206u;

/* JADX INFO: renamed from: yd.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C20649r extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public final C21206u f101494a;

    /* JADX INFO: renamed from: b */
    public boolean f101495b;

    public C20649r(Context context, String str, String str2, String str3) {
        super(context);
        C21206u c21206u = new C21206u(context, str);
        this.f101494a = c21206u;
        c21206u.m98990d(str2);
        c21206u.m98989c(str3);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f101495b) {
            return false;
        }
        this.f101494a.m98987a(motionEvent);
        return false;
    }
}
