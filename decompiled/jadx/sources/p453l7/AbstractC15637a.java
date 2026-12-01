package p453l7;

import android.annotation.SuppressLint;
import android.view.animation.Interpolator;
import com.airbnb.lottie.C2537e;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p697w7.C19677a;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC15637a<K, A> {

    /* JADX INFO: renamed from: c */
    public final d<K> f83647c;

    /* JADX INFO: renamed from: e */
    public C19679c<A> f83649e;

    /* JADX INFO: renamed from: a */
    public final List<b> f83645a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    public boolean f83646b = false;

    /* JADX INFO: renamed from: d */
    public float f83648d = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: f */
    public A f83650f = null;

    /* JADX INFO: renamed from: g */
    public float f83651g = -1.0f;

    /* JADX INFO: renamed from: h */
    public float f83652h = -1.0f;

    /* JADX INFO: renamed from: l7.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo78893a();
    }

    /* JADX INFO: renamed from: l7.a$c */
    public static final class c<T> implements d<T> {
        public c() {
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: a */
        public boolean mo80266a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: b */
        public C19677a<T> mo80267b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: c */
        public boolean mo80268c(float f10) {
            return false;
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: d */
        public float mo80269d() {
            return LlmConfig.TEMPERATURE_MIN;
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: e */
        public float mo80270e() {
            return 1.0f;
        }

        @Override // p453l7.AbstractC15637a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: renamed from: l7.a$d */
    public interface d<T> {
        /* JADX INFO: renamed from: a */
        boolean mo80266a(float f10);

        /* JADX INFO: renamed from: b */
        C19677a<T> mo80267b();

        /* JADX INFO: renamed from: c */
        boolean mo80268c(float f10);

        /* JADX INFO: renamed from: d */
        float mo80269d();

        /* JADX INFO: renamed from: e */
        float mo80270e();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: l7.a$e */
    public static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a */
        public final List<? extends C19677a<T>> f83653a;

        /* JADX INFO: renamed from: c */
        public C19677a<T> f83655c = null;

        /* JADX INFO: renamed from: d */
        public float f83656d = -1.0f;

        /* JADX INFO: renamed from: b */
        public C19677a<T> f83654b = m80271f(LlmConfig.TEMPERATURE_MIN);

        public e(List<? extends C19677a<T>> list) {
            this.f83653a = list;
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: a */
        public boolean mo80266a(float f10) {
            C19677a<T> c19677a = this.f83655c;
            C19677a<T> c19677a2 = this.f83654b;
            if (c19677a == c19677a2 && this.f83656d == f10) {
                return true;
            }
            this.f83655c = c19677a2;
            this.f83656d = f10;
            return false;
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: b */
        public C19677a<T> mo80267b() {
            return this.f83654b;
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: c */
        public boolean mo80268c(float f10) {
            if (this.f83654b.m94135a(f10)) {
                return !this.f83654b.m94143i();
            }
            this.f83654b = m80271f(f10);
            return true;
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: d */
        public float mo80269d() {
            return this.f83653a.get(0).m94140f();
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: e */
        public float mo80270e() {
            List<? extends C19677a<T>> list = this.f83653a;
            return list.get(list.size() - 1).m94137c();
        }

        /* JADX INFO: renamed from: f */
        public final C19677a<T> m80271f(float f10) {
            List<? extends C19677a<T>> list = this.f83653a;
            C19677a<T> c19677a = list.get(list.size() - 1);
            if (f10 >= c19677a.m94140f()) {
                return c19677a;
            }
            int size = this.f83653a.size() - 2;
            while (true) {
                List<? extends C19677a<T>> list2 = this.f83653a;
                if (size < 1) {
                    return list2.get(0);
                }
                C19677a<T> c19677a2 = list2.get(size);
                if (this.f83654b != c19677a2 && c19677a2.m94135a(f10)) {
                    return c19677a2;
                }
                size--;
            }
        }

        @Override // p453l7.AbstractC15637a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: renamed from: l7.a$f */
    public static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a */
        public final C19677a<T> f83657a;

        /* JADX INFO: renamed from: b */
        public float f83658b = -1.0f;

        public f(List<? extends C19677a<T>> list) {
            this.f83657a = list.get(0);
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: a */
        public boolean mo80266a(float f10) {
            if (this.f83658b == f10) {
                return true;
            }
            this.f83658b = f10;
            return false;
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: b */
        public C19677a<T> mo80267b() {
            return this.f83657a;
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: c */
        public boolean mo80268c(float f10) {
            return !this.f83657a.m94143i();
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: d */
        public float mo80269d() {
            return this.f83657a.m94140f();
        }

        @Override // p453l7.AbstractC15637a.d
        /* JADX INFO: renamed from: e */
        public float mo80270e() {
            return this.f83657a.m94137c();
        }

        @Override // p453l7.AbstractC15637a.d
        public boolean isEmpty() {
            return false;
        }
    }

    public AbstractC15637a(List<? extends C19677a<K>> list) {
        this.f83647c = m80249q(list);
    }

    /* JADX INFO: renamed from: q */
    public static <T> d<T> m80249q(List<? extends C19677a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    /* JADX INFO: renamed from: a */
    public void m80250a(b bVar) {
        this.f83645a.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public C19677a<K> m80251b() {
        if (C2537e.m10728h()) {
            C2537e.m10722b("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        C19677a<K> c19677aMo80267b = this.f83647c.mo80267b();
        if (C2537e.m10728h()) {
            C2537e.m10723c("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return c19677aMo80267b;
    }

    @SuppressLint({JNISearchConst.JNI_RANGE})
    /* JADX INFO: renamed from: c */
    public float mo80252c() {
        if (this.f83652h == -1.0f) {
            this.f83652h = this.f83647c.mo80270e();
        }
        return this.f83652h;
    }

    /* JADX INFO: renamed from: d */
    public float m80253d() {
        Interpolator interpolator;
        C19677a<K> c19677aM80251b = m80251b();
        return (c19677aM80251b == null || c19677aM80251b.m94143i() || (interpolator = c19677aM80251b.f98315d) == null) ? LlmConfig.TEMPERATURE_MIN : interpolator.getInterpolation(m80254e());
    }

    /* JADX INFO: renamed from: e */
    public float m80254e() {
        if (this.f83646b) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        C19677a<K> c19677aM80251b = m80251b();
        return c19677aM80251b.m94143i() ? LlmConfig.TEMPERATURE_MIN : (this.f83648d - c19677aM80251b.m94140f()) / (c19677aM80251b.m94137c() - c19677aM80251b.m94140f());
    }

    /* JADX INFO: renamed from: f */
    public float m80255f() {
        return this.f83648d;
    }

    @SuppressLint({JNISearchConst.JNI_RANGE})
    /* JADX INFO: renamed from: g */
    public final float m80256g() {
        if (this.f83651g == -1.0f) {
            this.f83651g = this.f83647c.mo80269d();
        }
        return this.f83651g;
    }

    /* JADX INFO: renamed from: h */
    public A mo80257h() {
        float fM80254e = m80254e();
        if (this.f83649e == null && this.f83647c.mo80266a(fM80254e) && !mo80265p()) {
            return this.f83650f;
        }
        C19677a<K> c19677aM80251b = m80251b();
        Interpolator interpolator = c19677aM80251b.f98316e;
        A aMo80258i = (interpolator == null || c19677aM80251b.f98317f == null) ? mo80258i(c19677aM80251b, m80253d()) : mo80259j(c19677aM80251b, fM80254e, interpolator.getInterpolation(fM80254e), c19677aM80251b.f98317f.getInterpolation(fM80254e));
        this.f83650f = aMo80258i;
        return aMo80258i;
    }

    /* JADX INFO: renamed from: i */
    public abstract A mo80258i(C19677a<K> c19677a, float f10);

    /* JADX INFO: renamed from: j */
    public A mo80259j(C19677a<K> c19677a, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* JADX INFO: renamed from: k */
    public boolean m80260k() {
        return this.f83649e != null;
    }

    /* JADX INFO: renamed from: l */
    public void mo80261l() {
        if (C2537e.m10728h()) {
            C2537e.m10722b("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i10 = 0; i10 < this.f83645a.size(); i10++) {
            this.f83645a.get(i10).mo78893a();
        }
        if (C2537e.m10728h()) {
            C2537e.m10723c("BaseKeyframeAnimation#notifyListeners");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m80262m() {
        this.f83646b = true;
    }

    /* JADX INFO: renamed from: n */
    public void mo80263n(float f10) {
        if (C2537e.m10728h()) {
            C2537e.m10722b("BaseKeyframeAnimation#setProgress");
        }
        if (this.f83647c.isEmpty()) {
            if (C2537e.m10728h()) {
                C2537e.m10723c("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f10 < m80256g()) {
            f10 = m80256g();
        } else if (f10 > mo80252c()) {
            f10 = mo80252c();
        }
        if (f10 == this.f83648d) {
            if (C2537e.m10728h()) {
                C2537e.m10723c("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.f83648d = f10;
            if (this.f83647c.mo80268c(f10)) {
                mo80261l();
            }
            if (C2537e.m10728h()) {
                C2537e.m10723c("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m80264o(C19679c<A> c19679c) {
        C19679c<A> c19679c2 = this.f83649e;
        if (c19679c2 != null) {
            c19679c2.m94153c(null);
        }
        this.f83649e = c19679c;
        if (c19679c != null) {
            c19679c.m94153c(this);
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean mo80265p() {
        return false;
    }
}
