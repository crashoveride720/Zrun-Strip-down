package p714wp;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C18133w;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: wp.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C19806k extends InterfaceC18116f.a {
    /* JADX INFO: renamed from: f */
    public static C19806k m94438f() {
        return new C19806k();
    }

    @Override // retrofit2.InterfaceC18116f.a
    /* JADX INFO: renamed from: c */
    public InterfaceC18116f<?, RequestBody> mo88292c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C18133w c18133w) {
        if (type == String.class || type == Boolean.TYPE || type == Boolean.class || type == Byte.TYPE || type == Byte.class || type == Character.TYPE || type == Character.class || type == Double.TYPE || type == Double.class || type == Float.TYPE || type == Float.class || type == Integer.TYPE || type == Integer.class || type == Long.TYPE || type == Long.class || type == Short.TYPE || type == Short.class) {
            return C19796a.f98581a;
        }
        return null;
    }

    @Override // retrofit2.InterfaceC18116f.a
    /* JADX INFO: renamed from: d */
    public InterfaceC18116f<ResponseBody, ?> mo88293d(Type type, Annotation[] annotationArr, C18133w c18133w) {
        if (type == String.class) {
            return C19805j.f98591a;
        }
        if (type == Boolean.class || type == Boolean.TYPE) {
            return C19797b.f98583a;
        }
        if (type == Byte.class || type == Byte.TYPE) {
            return C19798c.f98584a;
        }
        if (type == Character.class || type == Character.TYPE) {
            return C19799d.f98585a;
        }
        if (type == Double.class || type == Double.TYPE) {
            return C19800e.f98586a;
        }
        if (type == Float.class || type == Float.TYPE) {
            return C19801f.f98587a;
        }
        if (type == Integer.class || type == Integer.TYPE) {
            return C19802g.f98588a;
        }
        if (type == Long.class || type == Long.TYPE) {
            return C19803h.f98589a;
        }
        if (type == Short.class || type == Short.TYPE) {
            return C19804i.f98590a;
        }
        return null;
    }
}
