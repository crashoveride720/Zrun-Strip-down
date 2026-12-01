package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import p518og.InterfaceFutureC16850n;
import p742y.C20308i2;

/* JADX INFO: renamed from: androidx.camera.view.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0695c {

    /* JADX INFO: renamed from: a */
    public Size f2997a;

    /* JADX INFO: renamed from: b */
    public FrameLayout f2998b;

    /* JADX INFO: renamed from: c */
    public final C0694b f2999c;

    /* JADX INFO: renamed from: d */
    public boolean f3000d = false;

    /* JADX INFO: renamed from: androidx.camera.view.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3233a();
    }

    public AbstractC0695c(FrameLayout frameLayout, C0694b c0694b) {
        this.f2998b = frameLayout;
        this.f2999c = c0694b;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m3224a() {
        Bitmap bitmapMo3226c = mo3226c();
        if (bitmapMo3226c == null) {
            return null;
        }
        return this.f2999c.m3207a(bitmapMo3226c, new Size(this.f2998b.getWidth(), this.f2998b.getHeight()), this.f2998b.getLayoutDirection());
    }

    /* JADX INFO: renamed from: b */
    public abstract View mo3225b();

    /* JADX INFO: renamed from: c */
    public abstract Bitmap mo3226c();

    /* JADX INFO: renamed from: d */
    public abstract void mo3227d();

    /* JADX INFO: renamed from: e */
    public abstract void mo3228e();

    /* JADX INFO: renamed from: f */
    public void m3229f() {
        this.f3000d = true;
        m3231h();
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo3230g(C20308i2 c20308i2, a aVar);

    /* JADX INFO: renamed from: h */
    public void m3231h() {
        View viewMo3225b = mo3225b();
        if (viewMo3225b == null || !this.f3000d) {
            return;
        }
        this.f2999c.m3223s(new Size(this.f2998b.getWidth(), this.f2998b.getHeight()), this.f2998b.getLayoutDirection(), viewMo3225b);
    }

    /* JADX INFO: renamed from: i */
    public abstract InterfaceFutureC16850n<Void> mo3232i();
}
