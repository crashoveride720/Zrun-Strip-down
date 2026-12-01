package p308ei;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: renamed from: ei.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C13370a {

    /* JADX INFO: renamed from: i */
    public static final String f75197i = "a";

    /* JADX INFO: renamed from: j */
    public static final Collection<String> f75198j;

    /* JADX INFO: renamed from: a */
    public boolean f75199a;

    /* JADX INFO: renamed from: b */
    public boolean f75200b;

    /* JADX INFO: renamed from: c */
    public final boolean f75201c;

    /* JADX INFO: renamed from: d */
    public final Camera f75202d;

    /* JADX INFO: renamed from: e */
    public Handler f75203e;

    /* JADX INFO: renamed from: f */
    public int f75204f = 1;

    /* JADX INFO: renamed from: g */
    public final Handler.Callback f75205g;

    /* JADX INFO: renamed from: h */
    public final Camera.AutoFocusCallback f75206h;

    /* JADX INFO: renamed from: ei.a$a */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != C13370a.this.f75204f) {
                return false;
            }
            C13370a.this.m71810h();
            return true;
        }
    }

    /* JADX INFO: renamed from: ei.a$b */
    public class b implements Camera.AutoFocusCallback {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m71813a(b bVar) {
            C13370a.this.f75200b = false;
            C13370a.this.m71808f();
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z10, Camera camera) {
            C13370a.this.f75203e.post(new Runnable() { // from class: ei.b
                @Override // java.lang.Runnable
                public final void run() {
                    C13370a.b.m71813a(this.f75209a);
                }
            });
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        f75198j = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public C13370a(Camera camera, C13378i c13378i) {
        a aVar = new a();
        this.f75205g = aVar;
        this.f75206h = new b();
        this.f75203e = new Handler(aVar);
        this.f75202d = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z10 = c13378i.m71880c() && f75198j.contains(focusMode);
        this.f75201c = z10;
        Log.i(f75197i, "Current focus mode '" + focusMode + "'; use auto focus? " + z10);
        m71811i();
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m71808f() {
        if (!this.f75199a && !this.f75203e.hasMessages(this.f75204f)) {
            Handler handler = this.f75203e;
            handler.sendMessageDelayed(handler.obtainMessage(this.f75204f), 2000L);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m71809g() {
        this.f75203e.removeMessages(this.f75204f);
    }

    /* JADX INFO: renamed from: h */
    public final void m71810h() {
        if (!this.f75201c || this.f75199a || this.f75200b) {
            return;
        }
        try {
            this.f75202d.autoFocus(this.f75206h);
            this.f75200b = true;
        } catch (RuntimeException e10) {
            Log.w(f75197i, "Unexpected exception while focusing", e10);
            m71808f();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m71811i() {
        this.f75199a = false;
        m71810h();
    }

    /* JADX INFO: renamed from: j */
    public void m71812j() {
        this.f75199a = true;
        this.f75200b = false;
        m71809g();
        if (this.f75201c) {
            try {
                this.f75202d.cancelAutoFocus();
            } catch (RuntimeException e10) {
                Log.w(f75197i, "Unexpected exception while cancelling focusing", e10);
            }
        }
    }
}
