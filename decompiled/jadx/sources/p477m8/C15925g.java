package p477m8;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p490n6.C16412h0;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: m8.g */
/* JADX INFO: loaded from: classes3.dex */
public class C15925g<T> implements InterfaceC15931m<T> {

    /* JADX INFO: renamed from: b */
    public final Collection<? extends InterfaceC15931m<T>> f84421b;

    @SafeVarargs
    public C15925g(InterfaceC15931m<T>... interfaceC15931mArr) {
        if (interfaceC15931mArr.length != 0) {
            this.f84421b = Arrays.asList(interfaceC15931mArr);
        } else {
            C16412h0.m82600a("MultiTransformation must contain at least one Transformation");
            throw null;
        }
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C15925g) {
            return this.f84421b.equals(((C15925g) obj).f84421b);
        }
        return false;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return this.f84421b.hashCode();
    }

    @Override // p477m8.InterfaceC15931m
    public InterfaceC16723v<T> transform(Context context, InterfaceC16723v<T> interfaceC16723v, int i10, int i11) {
        Iterator<? extends InterfaceC15931m<T>> it = this.f84421b.iterator();
        InterfaceC16723v<T> interfaceC16723v2 = interfaceC16723v;
        while (it.hasNext()) {
            InterfaceC16723v<T> interfaceC16723vTransform = it.next().transform(context, interfaceC16723v2, i10, i11);
            if (interfaceC16723v2 != null && !interfaceC16723v2.equals(interfaceC16723v) && !interfaceC16723v2.equals(interfaceC16723vTransform)) {
                interfaceC16723v2.mo83702a();
            }
            interfaceC16723v2 = interfaceC16723vTransform;
        }
        return interfaceC16723v2;
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        Iterator<? extends InterfaceC15931m<T>> it = this.f84421b.iterator();
        while (it.hasNext()) {
            it.next().updateDiskCacheKey(messageDigest);
        }
    }
}
