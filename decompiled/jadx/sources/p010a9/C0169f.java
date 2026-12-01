package p010a9;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: a9.f */
/* JADX INFO: loaded from: classes3.dex */
public class C0169f {

    /* JADX INFO: renamed from: a */
    public final List<a<?, ?>> f671a = new ArrayList();

    /* JADX INFO: renamed from: a9.f$a */
    public static final class a<Z, R> {

        /* JADX INFO: renamed from: a */
        public final Class<Z> f672a;

        /* JADX INFO: renamed from: b */
        public final Class<R> f673b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC0168e<Z, R> f674c;

        public a(Class<Z> cls, Class<R> cls2, InterfaceC0168e<Z, R> interfaceC0168e) {
            this.f672a = cls;
            this.f673b = cls2;
            this.f674c = interfaceC0168e;
        }

        /* JADX INFO: renamed from: a */
        public boolean m792a(Class<?> cls, Class<?> cls2) {
            return this.f672a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f673b);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized <Z, R> InterfaceC0168e<Z, R> m789a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C0170g.m793b();
        }
        for (a<?, ?> aVar : this.f671a) {
            if (aVar.m792a(cls, cls2)) {
                return (InterfaceC0168e<Z, R>) aVar.f674c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* JADX INFO: renamed from: b */
    public synchronized <Z, R> List<Class<R>> m790b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a<?, ?> aVar : this.f671a) {
            if (aVar.m792a(cls, cls2) && !arrayList.contains(aVar.f673b)) {
                arrayList.add(aVar.f673b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public synchronized <Z, R> void m791c(Class<Z> cls, Class<R> cls2, InterfaceC0168e<Z, R> interfaceC0168e) {
        this.f671a.add(new a<>(cls, cls2, interfaceC0168e));
    }
}
