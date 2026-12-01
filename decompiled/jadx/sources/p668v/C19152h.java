package p668v;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p022b0.C1374h2;
import p590r.InterfaceC17858i4;

/* JADX INFO: renamed from: v.h */
/* JADX INFO: loaded from: classes.dex */
public class C19152h {

    /* JADX INFO: renamed from: a */
    public final CaptureSessionOnClosedNotCalledQuirk f96950a;

    /* JADX INFO: renamed from: v.h$a */
    @FunctionalInterface
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo87422a(InterfaceC17858i4 interfaceC17858i4);
    }

    public C19152h(C1374h2 c1374h2) {
        this.f96950a = (CaptureSessionOnClosedNotCalledQuirk) c1374h2.m7334b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public final void m92634a(Set<InterfaceC17858i4> set) {
        for (InterfaceC17858i4 interfaceC17858i4 : set) {
            interfaceC17858i4.mo87286d().mo87301q(interfaceC17858i4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m92635b(Set<InterfaceC17858i4> set) {
        for (InterfaceC17858i4 interfaceC17858i4 : set) {
            interfaceC17858i4.mo87286d().mo87109r(interfaceC17858i4);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m92636c(InterfaceC17858i4 interfaceC17858i4, List<InterfaceC17858i4> list, List<InterfaceC17858i4> list2, a aVar) {
        InterfaceC17858i4 next;
        InterfaceC17858i4 next2;
        if (m92637d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<InterfaceC17858i4> it = list.iterator();
            while (it.hasNext() && (next2 = it.next()) != interfaceC17858i4) {
                linkedHashSet.add(next2);
            }
            m92635b(linkedHashSet);
        }
        aVar.mo87422a(interfaceC17858i4);
        if (m92637d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<InterfaceC17858i4> it2 = list2.iterator();
            while (it2.hasNext() && (next = it2.next()) != interfaceC17858i4) {
                linkedHashSet2.add(next);
            }
            m92634a(linkedHashSet2);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m92637d() {
        return this.f96950a != null;
    }
}
