package p590r;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Pair;
import android.util.Size;
import com.baidu.p055ar.C2968b0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p022b0.AbstractC1338a;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1426u2;
import p022b0.InterfaceC1354d0;
import p022b0.InterfaceC1357d3;
import p615s.C18294o0;
import p630t1.C18595i;
import p742y.C20351w;

/* JADX INFO: renamed from: r.f2 */
/* JADX INFO: loaded from: classes.dex */
public final class C17835f2 implements InterfaceC1354d0 {

    /* JADX INFO: renamed from: a */
    public final Map<String, C17851h4> f91731a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17832f f91732b;

    /* JADX INFO: renamed from: r.f2$a */
    public class a implements InterfaceC17832f {
        @Override // p590r.InterfaceC17832f
        /* JADX INFO: renamed from: a */
        public CamcorderProfile mo87174a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // p590r.InterfaceC17832f
        /* JADX INFO: renamed from: b */
        public boolean mo87175b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    public C17835f2(Context context, InterfaceC17832f interfaceC17832f, Object obj, Set<String> set) throws C20351w {
        this.f91731a = new HashMap();
        C18595i.m90007g(interfaceC17832f);
        this.f91732b = interfaceC17832f;
        m87176c(context, obj instanceof C18294o0 ? (C18294o0) obj : C18294o0.m88857a(context), set);
    }

    @Override // p022b0.InterfaceC1354d0
    /* JADX INFO: renamed from: a */
    public Pair<Map<InterfaceC1357d3<?>, AbstractC1418s2>, Map<AbstractC1338a, AbstractC1418s2>> mo7245a(int i10, String str, List<AbstractC1338a> list, Map<InterfaceC1357d3<?>, List<Size>> map, boolean z10, boolean z11) {
        C18595i.m90002b(!map.isEmpty(), "No new use cases to be bound.");
        C17851h4 c17851h4 = this.f91731a.get(str);
        if (c17851h4 != null) {
            return c17851h4.m87225A(i10, list, map, z10, z11);
        }
        C2968b0.m13077a("No such camera id in supported combination list: ", str);
        return null;
    }

    @Override // p022b0.InterfaceC1354d0
    /* JADX INFO: renamed from: b */
    public AbstractC1426u2 mo7246b(int i10, String str, int i11, Size size) {
        C17851h4 c17851h4 = this.f91731a.get(str);
        if (c17851h4 != null) {
            return c17851h4.m87235M(i10, i11, size);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m87176c(Context context, C18294o0 c18294o0, Set<String> set) throws C20351w {
        C18595i.m90007g(context);
        for (String str : set) {
            this.f91731a.put(str, new C17851h4(context, str, c18294o0, this.f91732b));
        }
    }

    public C17835f2(Context context, Object obj, Set<String> set) throws C20351w {
        this(context, new a(), obj, set);
    }
}
