package p573q8;

import com.baidu.p057b.p065d.C3573d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p365h9.C14193h;
import p365h9.C14196k;
import p365h9.C14197l;
import p390i9.AbstractC14575c;
import p390i9.C14573a;
import p477m8.InterfaceC15924f;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: q8.j */
/* JADX INFO: loaded from: classes3.dex */
public class C17646j {

    /* JADX INFO: renamed from: a */
    public final C14193h<InterfaceC15924f, String> f90193a = new C14193h<>(1000);

    /* JADX INFO: renamed from: b */
    public final InterfaceC18591e<b> f90194b = C14573a.m75872d(10, new a());

    /* JADX INFO: renamed from: q8.j$a */
    public class a implements C14573a.d<b> {
        public a() {
        }

        @Override // p390i9.C14573a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                C3573d.m15456a(e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: q8.j$b */
    public static final class b implements C14573a.f {

        /* JADX INFO: renamed from: a */
        public final MessageDigest f90196a;

        /* JADX INFO: renamed from: b */
        public final AbstractC14575c f90197b = AbstractC14575c.m75887a();

        public b(MessageDigest messageDigest) {
            this.f90196a = messageDigest;
        }

        @Override // p390i9.C14573a.f
        /* JADX INFO: renamed from: d */
        public AbstractC14575c mo75880d() {
            return this.f90197b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m86162a(InterfaceC15924f interfaceC15924f) {
        b bVar = (b) C14196k.m74656d(this.f90194b.mo75879b());
        try {
            interfaceC15924f.updateDiskCacheKey(bVar.f90196a);
            return C14197l.m74682y(bVar.f90196a.digest());
        } finally {
            this.f90194b.mo75878a(bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m86163b(InterfaceC15924f interfaceC15924f) {
        String strM74643g;
        synchronized (this.f90193a) {
            strM74643g = this.f90193a.m74643g(interfaceC15924f);
        }
        if (strM74643g == null) {
            strM74643g = m86162a(interfaceC15924f);
        }
        synchronized (this.f90193a) {
            this.f90193a.m74647k(interfaceC15924f, strM74643g);
        }
        return strM74643g;
    }
}
