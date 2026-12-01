package androidx.lifecycle;

import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.lifecycle.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1025e implements InterfaceC1043n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1022d f4475a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1043n f4476b;

    /* JADX INFO: renamed from: androidx.lifecycle.e$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4477a;

        static {
            int[] iArr = new int[AbstractC1035j.a.values().length];
            try {
                iArr[AbstractC1035j.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC1035j.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC1035j.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC1035j.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC1035j.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC1035j.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC1035j.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f4477a = iArr;
        }
    }

    public C1025e(InterfaceC1022d interfaceC1022d, InterfaceC1043n interfaceC1043n) {
        interfaceC1022d.getClass();
        this.f4475a = interfaceC1022d;
        this.f4476b = interfaceC1043n;
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        switch (a.f4477a[aVar.ordinal()]) {
            case 1:
                this.f4475a.m5261c(lifecycleOwner);
                break;
            case 2:
                this.f4475a.onStart(lifecycleOwner);
                break;
            case 3:
                this.f4475a.onResume(lifecycleOwner);
                break;
            case 4:
                this.f4475a.onPause(lifecycleOwner);
                break;
            case 5:
                this.f4475a.onStop(lifecycleOwner);
                break;
            case 6:
                this.f4475a.onDestroy(lifecycleOwner);
                break;
            case 7:
                C16412h0.m82600a("ON_ANY must not been send by anybody");
                return;
        }
        InterfaceC1043n interfaceC1043n = this.f4476b;
        if (interfaceC1043n != null) {
            interfaceC1043n.onStateChanged(lifecycleOwner, aVar);
        }
    }
}
