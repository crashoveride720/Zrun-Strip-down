package p754yb;

import ac.C0177d;
import android.net.Uri;
import cc.C2162a;
import com.baidu.p055ar.C3119f0;
import ec.C13330f;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p032bc.C1580c;
import p282dc.C13057e;
import p330fc.C13644g;
import p330fc.C13648k;
import p351gc.C13934d;
import p368hc.C14205a0;
import p368hc.C14206b;
import p368hc.C14212e;
import p368hc.C14218h;
import p368hc.C14219h0;
import p393ic.C14581b;
import p456ld.C15700l;
import p779zb.C21126b;

/* JADX INFO: renamed from: yb.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C20587f implements InterfaceC20594m {

    /* JADX INFO: renamed from: n */
    public static final int[] f101323n = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* JADX INFO: renamed from: o */
    public static final a f101324o = new a();

    /* JADX INFO: renamed from: b */
    public boolean f101325b;

    /* JADX INFO: renamed from: c */
    public boolean f101326c;

    /* JADX INFO: renamed from: d */
    public int f101327d;

    /* JADX INFO: renamed from: e */
    public int f101328e;

    /* JADX INFO: renamed from: f */
    public int f101329f;

    /* JADX INFO: renamed from: g */
    public int f101330g;

    /* JADX INFO: renamed from: h */
    public int f101331h;

    /* JADX INFO: renamed from: i */
    public int f101332i;

    /* JADX INFO: renamed from: j */
    public int f101333j;

    /* JADX INFO: renamed from: l */
    public int f101335l;

    /* JADX INFO: renamed from: k */
    public int f101334k = 1;

    /* JADX INFO: renamed from: m */
    public int f101336m = 112800;

    /* JADX INFO: renamed from: yb.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AtomicBoolean f101337a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b */
        public Constructor<? extends InterfaceC20589h> f101338b;

        /* JADX INFO: renamed from: a */
        public InterfaceC20589h m97106a(int i10) {
            Constructor<? extends InterfaceC20589h> constructorM97107b = m97107b();
            if (constructorM97107b == null) {
                return null;
            }
            try {
                return constructorM97107b.newInstance(Integer.valueOf(i10));
            } catch (Exception e10) {
                C3119f0.m13693a("Unexpected error creating FLAC extractor", e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final Constructor<? extends InterfaceC20589h> m97107b() {
            synchronized (this.f101337a) {
                if (this.f101337a.get()) {
                    return this.f101338b;
                }
                try {
                    if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                        this.f101338b = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(InterfaceC20589h.class).getConstructor(Integer.TYPE);
                    }
                } catch (ClassNotFoundException unused) {
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating FLAC extension", e10);
                }
                this.f101337a.set(true);
                return this.f101338b;
            }
        }
    }

    @Override // p754yb.InterfaceC20594m
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC20589h[] mo97104a(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(14);
            int iM80564b = C15700l.m80564b(map);
            if (iM80564b != -1) {
                m97105d(iM80564b, arrayList);
            }
            int iM80565c = C15700l.m80565c(uri);
            if (iM80565c != -1 && iM80565c != iM80564b) {
                m97105d(iM80565c, arrayList);
            }
            for (int i10 : f101323n) {
                if (i10 != iM80564b && i10 != iM80565c) {
                    m97105d(i10, arrayList);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (InterfaceC20589h[]) arrayList.toArray(new InterfaceC20589h[arrayList.size()]);
    }

    @Override // p754yb.InterfaceC20594m
    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC20589h[] mo805b() {
        return mo97104a(Uri.EMPTY, new HashMap());
    }

    /* JADX INFO: renamed from: d */
    public final void m97105d(int i10, List<InterfaceC20589h> list) {
        switch (i10) {
            case 0:
                list.add(new C14206b());
                break;
            case 1:
                list.add(new C14212e());
                break;
            case 2:
                list.add(new C14218h((this.f101326c ? 2 : 0) | ((this.f101327d | (this.f101325b ? 1 : 0)) == true ? 1 : 0)));
                break;
            case 3:
                list.add(new C21126b((this.f101326c ? 2 : 0) | this.f101328e | (this.f101325b ? 1 : 0)));
                break;
            case 4:
                InterfaceC20589h interfaceC20589hM97106a = f101324o.m97106a(this.f101329f);
                if (interfaceC20589hM97106a == null) {
                    list.add(new C0177d(this.f101329f));
                } else {
                    list.add(interfaceC20589hM97106a);
                }
                break;
            case 5:
                list.add(new C1580c());
                break;
            case 6:
                list.add(new C13057e(this.f101330g));
                break;
            case 7:
                list.add(new C13330f((this.f101326c ? 2 : 0) | this.f101333j | (this.f101325b ? 1 : 0)));
                break;
            case 8:
                list.add(new C13644g(this.f101332i));
                list.add(new C13648k(this.f101331h));
                break;
            case 9:
                list.add(new C13934d());
                break;
            case 10:
                list.add(new C14205a0());
                break;
            case 11:
                list.add(new C14219h0(this.f101334k, this.f101335l, this.f101336m));
                break;
            case 12:
                list.add(new C14581b());
                break;
            case 14:
                list.add(new C2162a());
                break;
        }
    }
}
