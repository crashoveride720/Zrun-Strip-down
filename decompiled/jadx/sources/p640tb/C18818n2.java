package p640tb;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: renamed from: tb.n2 */
/* JADX INFO: loaded from: classes3.dex */
public class C18818n2 extends Exception implements InterfaceC18790i {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC18790i.a<C18818n2> f95590c = new InterfaceC18790i.a() { // from class: tb.m2
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return new C18818n2(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f95591a;

    /* JADX INFO: renamed from: b */
    public final long f95592b;

    public C18818n2(Bundle bundle) {
        this(bundle.getString(m91408d(2)), m91407c(bundle), bundle.getInt(m91408d(0), 1000), bundle.getLong(m91408d(1), SystemClock.elapsedRealtime()));
    }

    /* JADX INFO: renamed from: a */
    public static RemoteException m91405a(String str) {
        return new RemoteException(str);
    }

    /* JADX INFO: renamed from: b */
    public static Throwable m91406b(Class<?> cls, String str) throws Exception {
        return (Throwable) cls.getConstructor(String.class).newInstance(str);
    }

    /* JADX INFO: renamed from: c */
    public static Throwable m91407c(Bundle bundle) {
        String string = bundle.getString(m91408d(3));
        String string2 = bundle.getString(m91408d(4));
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, C18818n2.class.getClassLoader());
            Throwable thM91406b = Throwable.class.isAssignableFrom(cls) ? m91406b(cls, string2) : null;
            return thM91406b == null ? m91405a(string2) : thM91406b;
        } catch (Throwable unused) {
            return m91405a(string2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m91408d(int i10) {
        return Integer.toString(i10, 36);
    }

    public C18818n2(String str, Throwable th2, int i10, long j10) {
        super(str, th2);
        this.f95591a = i10;
        this.f95592b = j10;
    }
}
