package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.C1105c;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p570q5.InterfaceC17597b;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC17597b<C1102b> {

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$a */
    public static class C1101a {
        /* JADX INFO: renamed from: a */
        public static Handler m5792a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$b */
    public static class C1102b {
    }

    /* JADX INFO: renamed from: h */
    public static void m5789h(final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: e5.h
            @Override // java.lang.Runnable
            public final void run() {
                C1105c.m5817h(context);
            }
        });
    }

    @Override // p570q5.InterfaceC17597b
    /* JADX INFO: renamed from: a */
    public List<Class<? extends InterfaceC17597b<?>>> mo4647a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p570q5.InterfaceC17597b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C1102b mo4648b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: e5.f
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                this.f74878a.m5791g(applicationContext);
            }
        });
        return new C1102b();
    }

    /* JADX INFO: renamed from: g */
    public void m5791g(final Context context) {
        (Build.VERSION.SDK_INT >= 28 ? C1101a.m5792a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new Runnable() { // from class: e5.g
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.m5789h(context);
            }
        }, new Random().nextInt(Math.max(1000, 1)) + 5000);
    }
}
