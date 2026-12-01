package p287di;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: renamed from: di.s */
/* JADX INFO: loaded from: classes4.dex */
public class C13111s {

    /* JADX INFO: renamed from: a */
    public int f73799a;

    /* JADX INFO: renamed from: b */
    public WindowManager f73800b;

    /* JADX INFO: renamed from: c */
    public OrientationEventListener f73801c;

    /* JADX INFO: renamed from: d */
    public InterfaceC13110r f73802d;

    /* JADX INFO: renamed from: di.s$a */
    public class a extends OrientationEventListener {
        public a(Context context, int i10) {
            super(context, i10);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i10) {
            int rotation;
            WindowManager windowManager = C13111s.this.f73800b;
            InterfaceC13110r interfaceC13110r = C13111s.this.f73802d;
            if (C13111s.this.f73800b == null || interfaceC13110r == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == C13111s.this.f73799a) {
                return;
            }
            C13111s.this.f73799a = rotation;
            interfaceC13110r.mo63240a(rotation);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m70472e(Context context, InterfaceC13110r interfaceC13110r) {
        m70473f();
        Context applicationContext = context.getApplicationContext();
        this.f73802d = interfaceC13110r;
        this.f73800b = (WindowManager) applicationContext.getSystemService("window");
        a aVar = new a(applicationContext, 3);
        this.f73801c = aVar;
        aVar.enable();
        this.f73799a = this.f73800b.getDefaultDisplay().getRotation();
    }

    /* JADX INFO: renamed from: f */
    public void m70473f() {
        OrientationEventListener orientationEventListener = this.f73801c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.f73801c = null;
        this.f73800b = null;
        this.f73802d = null;
    }
}
