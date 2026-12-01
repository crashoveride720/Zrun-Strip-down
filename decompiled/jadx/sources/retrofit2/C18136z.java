package retrofit2;

import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: retrofit2.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C18136z implements InterfaceC18135y {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC18135y f93211a = new C18136z();

    /* JADX INFO: renamed from: a */
    public static Annotation[] m88408a(Annotation[] annotationArr) {
        if (Utils.m88283l(annotationArr, InterfaceC18135y.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f93211a;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return InterfaceC18135y.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof InterfaceC18135y;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + InterfaceC18135y.class.getName() + "()";
    }
}
