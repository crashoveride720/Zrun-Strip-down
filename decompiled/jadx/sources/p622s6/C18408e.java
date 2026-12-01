package p622s6;

import android.graphics.Canvas;
import android.graphics.PostProcessor;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.AbstractC1238b;
import java.io.IOException;
import java.nio.ByteBuffer;
import no.InterfaceC16556a;
import p508o6.C16666h;
import p597r6.EnumC18012o;
import p597r6.InterfaceC18006i;
import p614rp.InterfaceC18235l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: s6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C18408e {

    /* JADX INFO: renamed from: s6.e$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f93943a;

        static {
            int[] iArr = new int[EnumC18012o.values().length];
            try {
                iArr[EnumC18012o.UNCHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC18012o.TRANSLUCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC18012o.OPAQUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f93943a = iArr;
        }
    }

    /* JADX INFO: renamed from: s6.e$b */
    public static final class b extends Animatable2.AnimationCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f93944a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f93945b;

        public b(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
            this.f93944a = interfaceC16556a;
            this.f93945b = interfaceC16556a2;
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            InterfaceC16556a<C20221e0> interfaceC16556a = this.f93945b;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            InterfaceC16556a<C20221e0> interfaceC16556a = this.f93944a;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: s6.e$c */
    public static final class c extends AbstractC1238b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f93946a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f93947b;

        public c(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
            this.f93946a = interfaceC16556a;
            this.f93947b = interfaceC16556a2;
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC1238b
        public void onAnimationEnd(Drawable drawable) {
            InterfaceC16556a<C20221e0> interfaceC16556a = this.f93947b;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC1238b
        public void onAnimationStart(Drawable drawable) {
            InterfaceC16556a<C20221e0> interfaceC16556a = this.f93946a;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m89339a(InterfaceC18006i interfaceC18006i, Canvas canvas) {
        return m89343e(interfaceC18006i.m87776a(canvas));
    }

    /* JADX INFO: renamed from: b */
    public static final Animatable2.AnimationCallback m89340b(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        return new b(interfaceC16556a, interfaceC16556a2);
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC1238b m89341c(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        return new c(interfaceC16556a, interfaceC16556a2);
    }

    /* JADX INFO: renamed from: d */
    public static final PostProcessor m89342d(final InterfaceC18006i interfaceC18006i) {
        return new PostProcessor() { // from class: s6.d
            @Override // android.graphics.PostProcessor
            public final int onPostProcess(Canvas canvas) {
                return C18408e.m89339a(interfaceC18006i, canvas);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public static final int m89343e(EnumC18012o enumC18012o) {
        int i10 = a.f93943a[enumC18012o.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return -3;
        }
        if (i10 == 3) {
            return -1;
        }
        C16666h.m83504a();
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static final ByteBuffer m89344f(InterfaceC18235l interfaceC18235l) throws IOException {
        interfaceC18235l.mo88625X(Long.MAX_VALUE);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) interfaceC18235l.mo88656q().size());
        while (!interfaceC18235l.mo88656q().mo88618M0()) {
            interfaceC18235l.mo88656q().read(byteBufferAllocateDirect);
        }
        byteBufferAllocateDirect.flip();
        return byteBufferAllocateDirect;
    }
}
