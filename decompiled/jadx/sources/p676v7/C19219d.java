package p676v7;

import android.util.Log;
import com.airbnb.lottie.C2537e;
import com.airbnb.lottie.InterfaceC2556n0;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: v7.d */
/* JADX INFO: loaded from: classes.dex */
public class C19219d implements InterfaceC2556n0 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f97148a = new HashSet();

    @Override // com.airbnb.lottie.InterfaceC2556n0
    /* JADX INFO: renamed from: a */
    public void mo10865a(String str) {
        mo10868d(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC2556n0
    /* JADX INFO: renamed from: b */
    public void mo10866b(String str, Throwable th2) {
        if (C2537e.f11932a) {
            Log.d("LOTTIE", str, th2);
        }
    }

    @Override // com.airbnb.lottie.InterfaceC2556n0
    /* JADX INFO: renamed from: c */
    public void mo10867c(String str) {
        m92795e(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC2556n0
    /* JADX INFO: renamed from: d */
    public void mo10868d(String str, Throwable th2) {
        Set<String> set = f97148a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th2);
        set.add(str);
    }

    /* JADX INFO: renamed from: e */
    public void m92795e(String str, Throwable th2) {
        if (C2537e.f11932a) {
            Log.d("LOTTIE", str, th2);
        }
    }
}
