package p781zd;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.android.gms.internal.ads.b40;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: zd.a1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21135a1 {

    /* JADX INFO: renamed from: a */
    public final Map f102764a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final List f102765b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final Context f102766c;

    public C21135a1(Context context) {
        this.f102766c = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m98776a() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43949ic)).booleanValue()) {
            C19070s.m92441g();
            final Map mapM98829i0 = C21148d2.m98829i0((String) C19327a0.m93451c().m58502d(b40.f44038nc));
            Iterator it = mapM98829i0.keySet().iterator();
            while (it.hasNext()) {
                m98778c((String) it.next());
            }
            m98777b(new InterfaceC21219y0() { // from class: zd.z0
                @Override // p781zd.InterfaceC21219y0
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo99027a(SharedPreferences sharedPreferences, String str, String str2) {
                    Map map = mapM98829i0;
                    if (map.containsKey(str) && ((Set) map.get(str)).contains(str2)) {
                        C19070s.m92446l().m57519t().mo98936m0(false);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m98777b(InterfaceC21219y0 interfaceC21219y0) {
        this.f102765b.add(interfaceC21219y0);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m98778c(String str) {
        try {
            Map map = this.f102764a;
            if (map.containsKey(str)) {
                return;
            }
            boolean zEquals = Objects.equals(str, "__default__");
            Context context = this.f102766c;
            SharedPreferences defaultSharedPreferences = zEquals ? PreferenceManager.getDefaultSharedPreferences(context) : context.getSharedPreferences(str, 0);
            SharedPreferencesOnSharedPreferenceChangeListenerC21216x0 sharedPreferencesOnSharedPreferenceChangeListenerC21216x0 = new SharedPreferencesOnSharedPreferenceChangeListenerC21216x0(this, str);
            map.put(str, sharedPreferencesOnSharedPreferenceChangeListenerC21216x0);
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC21216x0);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List m98779d() {
        return this.f102765b;
    }
}
