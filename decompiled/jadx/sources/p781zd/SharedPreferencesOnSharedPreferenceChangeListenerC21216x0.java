package p781zd;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: zd.x0 */
/* JADX INFO: loaded from: classes3.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC21216x0 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    public final String f102941a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21135a1 f102942b;

    public SharedPreferencesOnSharedPreferenceChangeListenerC21216x0(C21135a1 c21135a1, String str) {
        Objects.requireNonNull(c21135a1);
        this.f102942b = c21135a1;
        this.f102941a = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        C21135a1 c21135a1 = this.f102942b;
        synchronized (c21135a1) {
            try {
                Iterator it = c21135a1.m98779d().iterator();
                while (it.hasNext()) {
                    ((InterfaceC21219y0) it.next()).mo99027a(sharedPreferences, this.f102941a, str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
