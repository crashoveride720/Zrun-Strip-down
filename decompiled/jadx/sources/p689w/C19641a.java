package p689w;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p590r.C17893o2;
import p615s.C18277g;
import p615s.C18294o0;
import p715x.C19814h;
import p742y.C20295f1;
import p742y.C20303h1;
import p742y.InterfaceC20336r;
import p768z.InterfaceC20931a;

/* JADX INFO: renamed from: w.a */
/* JADX INFO: loaded from: classes.dex */
public class C19641a implements InterfaceC20931a {

    /* JADX INFO: renamed from: a */
    public final C18294o0 f98217a;

    /* JADX INFO: renamed from: f */
    public int f98222f = 0;

    /* JADX INFO: renamed from: c */
    public final Map<String, List<String>> f98219c = new HashMap();

    /* JADX INFO: renamed from: e */
    public Set<Set<String>> f98221e = new HashSet();

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC20931a.a> f98218b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public List<InterfaceC20336r> f98220d = new ArrayList();

    public C19641a(C18294o0 c18294o0) {
        this.f98217a = c18294o0;
        m94017e();
    }

    @Override // p768z.InterfaceC20931a
    /* JADX INFO: renamed from: a */
    public String mo94013a(String str) {
        if (!this.f98219c.containsKey(str)) {
            return null;
        }
        for (String str2 : this.f98219c.get(str)) {
            Iterator<InterfaceC20336r> it = this.f98220d.iterator();
            while (it.hasNext()) {
                if (str2.equals(C19814h.m94457a(it.next()).m94458b())) {
                    return str2;
                }
            }
        }
        return null;
    }

    @Override // p768z.InterfaceC20931a
    /* JADX INFO: renamed from: b */
    public int mo94014b() {
        return this.f98222f;
    }

    @Override // p768z.InterfaceC20931a
    /* JADX INFO: renamed from: c */
    public void mo94015c(InterfaceC20931a.a aVar) {
        this.f98218b.add(aVar);
    }

    @Override // p768z.InterfaceC20931a
    /* JADX INFO: renamed from: d */
    public void mo94016d(int i10) {
        if (i10 != this.f98222f) {
            Iterator<InterfaceC20931a.a> it = this.f98218b.iterator();
            while (it.hasNext()) {
                it.next().mo7413a(this.f98222f, i10);
            }
        }
        if (this.f98222f == 2 && i10 != 2) {
            this.f98220d.clear();
        }
        this.f98222f = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m94017e() {
        Set<Set<String>> hashSet = new HashSet<>();
        try {
            hashSet = this.f98217a.m88861e();
        } catch (C18277g unused) {
            C20303h1.m95786c("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        Iterator<Set<String>> it = hashSet.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList(it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                try {
                    if (C17893o2.m87409a(this.f98217a, str) && C17893o2.m87409a(this.f98217a, str2)) {
                        this.f98221e.add(new HashSet(Arrays.asList(str, str2)));
                        if (!this.f98219c.containsKey(str)) {
                            this.f98219c.put(str, new ArrayList());
                        }
                        if (!this.f98219c.containsKey(str2)) {
                            this.f98219c.put(str2, new ArrayList());
                        }
                        this.f98219c.get(str).add((String) arrayList.get(1));
                        this.f98219c.get(str2).add((String) arrayList.get(0));
                    }
                } catch (C20295f1 unused2) {
                    C20303h1.m95784a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str2 + ") is not backward compatible");
                }
            }
        }
    }
}
