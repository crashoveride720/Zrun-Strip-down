package p041c3;

import android.content.Context;
import android.graphics.Point;
import androidx.media3.common.C1072a;
import java.io.IOException;
import java.nio.ByteBuffer;
import p567q2.C17549a0;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18643w0;
import p671v2.C19179c;
import p692w2.AbstractC19654h;
import p692w2.C19652f;
import p745y2.InterfaceC20518x3;

/* JADX INFO: renamed from: c3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2101a extends AbstractC19654h<C19652f, AbstractC2105e, C2103c> implements InterfaceC2102b {

    /* JADX INFO: renamed from: o */
    public final Context f9684o;

    /* JADX INFO: renamed from: p */
    public final int f9685p;

    /* JADX INFO: renamed from: c3.a$a */
    public class a extends AbstractC2105e {
        public a() {
        }

        @Override // p692w2.AbstractC19653g
        /* JADX INFO: renamed from: s */
        public void mo9040s() {
            C2101a.this.m94071t(this);
        }
    }

    /* JADX INFO: renamed from: c3.a$b */
    @Deprecated
    public interface b {
    }

    public C2101a(Context context, b bVar, int i10) {
        super(new C19652f[1], new AbstractC2105e[1]);
        this.f9684o = context;
        this.f9685p = i10;
    }

    @Override // p692w2.AbstractC19654h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C2103c mo9037l(C19652f c19652f, AbstractC2105e abstractC2105e, boolean z10) {
        ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(c19652f.f98245d);
        C18598a.m90018g(byteBuffer.hasArray());
        C18598a.m90012a(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.f9685p;
            if (iMax == -1) {
                Context context = this.f9684o;
                if (context != null) {
                    Point pointM90382Q = C18643w0.m90382Q(context);
                    int i10 = pointM90382Q.x;
                    int i11 = pointM90382Q.y;
                    C1072a c1072a = c19652f.f98243b;
                    if (c1072a != null) {
                        int i12 = c1072a.f4686N;
                        if (i12 != -1) {
                            i10 *= i12;
                        }
                        int i13 = c1072a.f4687O;
                        if (i13 != -1) {
                            i11 *= i13;
                        }
                    }
                    iMax = (Math.max(i10, i11) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            abstractC2105e.f9690e = C19179c.m92678a(byteBuffer.array(), byteBuffer.remaining(), null, iMax);
            abstractC2105e.f98253b = c19652f.f98247f;
            return null;
        } catch (C17555d0 e10) {
            return new C2103c("Could not decode image data with BitmapFactory.", e10);
        } catch (IOException e11) {
            return new C2103c(e11);
        }
    }

    @Override // p692w2.AbstractC19654h, p692w2.InterfaceC19650d, p041c3.InterfaceC2102b
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC2105e mo9033a() throws C2103c {
        return (AbstractC2105e) super.mo9033a();
    }

    @Override // p692w2.AbstractC19654h
    /* JADX INFO: renamed from: i */
    public C19652f mo9034i() {
        return new C19652f(1);
    }

    @Override // p692w2.AbstractC19654h
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public AbstractC2105e mo9035j() {
        return new a();
    }

    @Override // p692w2.AbstractC19654h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C2103c mo9036k(Throwable th2) {
        return new C2103c("Unexpected decode error", th2);
    }

    /* JADX INFO: renamed from: c3.a$c */
    public static final class c implements InterfaceC2102b.a {

        /* JADX INFO: renamed from: a */
        public final Context f9687a;

        /* JADX INFO: renamed from: b */
        public int f9688b;

        public c(Context context, b bVar) {
            this.f9687a = context;
            this.f9688b = -1;
        }

        @Override // p041c3.InterfaceC2102b.a
        /* JADX INFO: renamed from: b */
        public int mo9042b(C1072a c1072a) {
            String str = c1072a.f4704o;
            if (str == null || !C17549a0.m85624m(str)) {
                return InterfaceC20518x3.m96837o(0);
            }
            return C18643w0.m90453v0(c1072a.f4704o) ? InterfaceC20518x3.m96837o(4) : InterfaceC20518x3.m96837o(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p041c3.InterfaceC2102b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C2101a mo9041a() {
            return new C2101a(this.f9687a, null, this.f9688b, 0 == true ? 1 : 0);
        }

        public c(Context context) {
            this(context, null);
        }
    }

    public /* synthetic */ C2101a(Context context, b bVar, int i10, a aVar) {
        this(context, bVar, i10);
    }
}
