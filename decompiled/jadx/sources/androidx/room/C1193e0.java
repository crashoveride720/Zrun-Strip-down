package androidx.room;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.InterfaceC15538d;
import okhttp3.C16879c;
import org.bouncycastle.math.C17283a;
import p361h5.AbstractC14154a;
import p490n6.C16412h0;
import p614rp.C18211b1;

/* JADX INFO: renamed from: androidx.room.e0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1193e0 {
    /* JADX INFO: renamed from: a */
    public static final void m6488a(AbstractC1189c0 abstractC1189c0, C1188c c1188c) {
        abstractC1189c0.getClass();
        c1188c.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<InterfaceC15538d<Object>> requiredAutoMigrationSpecClasses = abstractC1189c0.getRequiredAutoMigrationSpecClasses();
        int size = c1188c.f5518r.size();
        boolean[] zArr = new boolean[size];
        Iterator<InterfaceC15538d<Object>> it = requiredAutoMigrationSpecClasses.iterator();
        while (true) {
            int i10 = -1;
            if (!it.hasNext()) {
                int size2 = c1188c.f5518r.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i11 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            C16412h0.m82600a("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                            return;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size2 = i11;
                        }
                    }
                }
                for (AbstractC14154a abstractC14154a : abstractC1189c0.createAutoMigrations(linkedHashMap)) {
                    if (!c1188c.f5504d.m6468c(abstractC14154a.startVersion, abstractC14154a.endVersion)) {
                        c1188c.f5504d.m6466a(abstractC14154a);
                    }
                }
                return;
            }
            InterfaceC15538d<Object> next = it.next();
            int size3 = c1188c.f5518r.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i12 = size3 - 1;
                    if (next.mo79882f(c1188c.f5518r.get(size3))) {
                        zArr[size3] = true;
                        i10 = size3;
                        break;
                    } else if (i12 < 0) {
                        break;
                    } else {
                        size3 = i12;
                    }
                }
            }
            if (i10 < 0) {
                C16879c.m84289a("A required auto migration spec (", next.mo79883g(), ") is missing in the database configuration.");
                return;
            }
            linkedHashMap.put(next, c1188c.f5518r.get(i10));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6489b(Set<Integer> set, Set<Integer> set2) {
        set.getClass();
        set2.getClass();
        if (set.isEmpty()) {
            return;
        }
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (set2.contains(Integer.valueOf(iIntValue))) {
                C18211b1.m88531a("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ", iIntValue);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6490c(AbstractC1189c0 abstractC1189c0, C1188c c1188c) {
        abstractC1189c0.getClass();
        c1188c.getClass();
        Map<InterfaceC15538d<?>, List<InterfaceC15538d<?>>> requiredTypeConverterClassesMap$room_runtime = abstractC1189c0.getRequiredTypeConverterClassesMap$room_runtime();
        boolean[] zArr = new boolean[c1188c.f5517q.size()];
        for (Map.Entry<InterfaceC15538d<?>, List<InterfaceC15538d<?>>> entry : requiredTypeConverterClassesMap$room_runtime.entrySet()) {
            InterfaceC15538d<?> key = entry.getKey();
            for (InterfaceC15538d<?> interfaceC15538d : entry.getValue()) {
                int size = c1188c.f5517q.size() - 1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                while (true) {
                    int i10 = size - 1;
                    if (interfaceC15538d.mo79882f(c1188c.f5517q.get(size))) {
                        zArr[size] = true;
                        break;
                    } else {
                        if (i10 < 0) {
                            size = -1;
                            break;
                        }
                        size = i10;
                    }
                }
                if (size < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + interfaceC15538d.mo79883g() + ") for " + key.mo79883g() + " is missing in the database configuration.").toString());
                }
                abstractC1189c0.addTypeConverter$room_runtime(interfaceC15538d, c1188c.f5517q.get(size));
            }
        }
        int size2 = c1188c.f5517q.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i11 = size2 - 1;
            if (!zArr[size2]) {
                C17283a.m84787a("Unexpected type converter ", c1188c.f5517q.get(size2), ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                return;
            } else if (i11 < 0) {
                return;
            } else {
                size2 = i11;
            }
        }
    }
}
