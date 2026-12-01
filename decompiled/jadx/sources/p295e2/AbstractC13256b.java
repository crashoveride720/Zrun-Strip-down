package p295e2;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.C0762c1;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import p295e2.AbstractC13256b;
import p490n6.C16412h0;
import p614rp.C18237m;

/* JADX INFO: renamed from: e2.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13256b<T extends AbstractC13256b<T>> implements C13255a.b {

    /* JADX INFO: renamed from: m */
    public static final s f74666m = new g("translationX");

    /* JADX INFO: renamed from: n */
    public static final s f74667n = new h("translationY");

    /* JADX INFO: renamed from: o */
    public static final s f74668o = new i("translationZ");

    /* JADX INFO: renamed from: p */
    public static final s f74669p = new j("scaleX");

    /* JADX INFO: renamed from: q */
    public static final s f74670q = new k("scaleY");

    /* JADX INFO: renamed from: r */
    public static final s f74671r = new l(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);

    /* JADX INFO: renamed from: s */
    public static final s f74672s = new m("rotationX");

    /* JADX INFO: renamed from: t */
    public static final s f74673t = new n("rotationY");

    /* JADX INFO: renamed from: u */
    public static final s f74674u = new o("x");

    /* JADX INFO: renamed from: v */
    public static final s f74675v = new a("y");

    /* JADX INFO: renamed from: w */
    public static final s f74676w = new b("z");

    /* JADX INFO: renamed from: x */
    public static final s f74677x = new c("alpha");

    /* JADX INFO: renamed from: y */
    public static final s f74678y = new d("scrollX");

    /* JADX INFO: renamed from: z */
    public static final s f74679z = new e("scrollY");

    /* JADX INFO: renamed from: e */
    public final AbstractC13257c f74684e;

    /* JADX INFO: renamed from: a */
    public float f74680a = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: b */
    public float f74681b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    public boolean f74682c = false;

    /* JADX INFO: renamed from: f */
    public boolean f74685f = false;

    /* JADX INFO: renamed from: g */
    public float f74686g = Float.MAX_VALUE;

    /* JADX INFO: renamed from: h */
    public float f74687h = -Float.MAX_VALUE;

    /* JADX INFO: renamed from: i */
    public long f74688i = 0;

    /* JADX INFO: renamed from: k */
    public final ArrayList<q> f74690k = new ArrayList<>();

    /* JADX INFO: renamed from: l */
    public final ArrayList<r> f74691l = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public final Object f74683d = null;

    /* JADX INFO: renamed from: j */
    public float f74689j = 1.0f;

    /* JADX INFO: renamed from: e2.b$a */
    public static class a extends s {
        public a(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getY();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setY(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$b */
    public static class b extends s {
        public b(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return C0762c1.m3977N(view);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            C0762c1.m3971J0(view, f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$c */
    public static class c extends s {
        public c(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getAlpha();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$d */
    public static class d extends s {
        public d(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getScrollX();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$e */
    public static class e extends s {
        public e(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getScrollY();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$f */
    public class f extends AbstractC13257c {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13258d f74692b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, C13258d c13258d) {
            super(str);
            this.f74692b = c13258d;
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: a */
        public float mo71347a(Object obj) {
            return this.f74692b.m71379a();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: b */
        public void mo71348b(Object obj, float f10) {
            this.f74692b.m71380b(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$g */
    public static class g extends s {
        public g(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getTranslationX();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$h */
    public static class h extends s {
        public h(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getTranslationY();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$i */
    public static class i extends s {
        public i(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return C0762c1.m3972K(view);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            C0762c1.m3967H0(view, f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$j */
    public static class j extends s {
        public j(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getScaleX();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$k */
    public static class k extends s {
        public k(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getScaleY();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$l */
    public static class l extends s {
        public l(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getRotation();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setRotation(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$m */
    public static class m extends s {
        public m(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getRotationX();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$n */
    public static class n extends s {
        public n(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getRotationY();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$o */
    public static class o extends s {
        public o(String str) {
            super(str, null);
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo71347a(View view) {
            return view.getX();
        }

        @Override // p295e2.AbstractC13257c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo71348b(View view, float f10) {
            view.setX(f10);
        }
    }

    /* JADX INFO: renamed from: e2.b$p */
    public static class p {

        /* JADX INFO: renamed from: a */
        public float f74694a;

        /* JADX INFO: renamed from: b */
        public float f74695b;
    }

    /* JADX INFO: renamed from: e2.b$q */
    public interface q {
        /* JADX INFO: renamed from: a */
        void mo71377a(AbstractC13256b abstractC13256b, boolean z10, float f10, float f11);
    }

    /* JADX INFO: renamed from: e2.b$r */
    public interface r {
        /* JADX INFO: renamed from: g */
        void mo71378g(AbstractC13256b abstractC13256b, float f10, float f11);
    }

    public AbstractC13256b(C13258d c13258d) {
        this.f74684e = new f("FloatValueHolder", c13258d);
    }

    /* JADX INFO: renamed from: h */
    public static <T> void m71330h(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // p295e2.C13255a.b
    /* JADX INFO: renamed from: a */
    public boolean mo71328a(long j10) {
        long j11 = this.f74688i;
        if (j11 == 0) {
            this.f74688i = j10;
            m71340l(this.f74681b);
            return false;
        }
        this.f74688i = j10;
        boolean zMo71346r = mo71346r(j10 - j11);
        float fMin = Math.min(this.f74681b, this.f74686g);
        this.f74681b = fMin;
        float fMax = Math.max(fMin, this.f74687h);
        this.f74681b = fMax;
        m71340l(fMax);
        if (zMo71346r) {
            m71333d(false);
        }
        return zMo71346r;
    }

    /* JADX INFO: renamed from: b */
    public T m71331b(q qVar) {
        if (!this.f74690k.contains(qVar)) {
            this.f74690k.add(qVar);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public T m71332c(r rVar) {
        if (m71336g()) {
            C18237m.m88688a("Error: Update listeners must be added beforethe animation.");
            return null;
        }
        if (!this.f74691l.contains(rVar)) {
            this.f74691l.add(rVar);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final void m71333d(boolean z10) {
        int i10 = 0;
        this.f74685f = false;
        C13255a.m71320d().m71326g(this);
        this.f74688i = 0L;
        this.f74682c = false;
        while (true) {
            int size = this.f74690k.size();
            ArrayList<q> arrayList = this.f74690k;
            if (i10 >= size) {
                m71330h(arrayList);
                return;
            } else {
                if (arrayList.get(i10) != null) {
                    this.f74690k.get(i10).mo71377a(this, z10, this.f74681b, this.f74680a);
                }
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final float m71334e() {
        return this.f74684e.mo71347a(this.f74683d);
    }

    /* JADX INFO: renamed from: f */
    public float m71335f() {
        return this.f74689j * 0.75f;
    }

    /* JADX INFO: renamed from: g */
    public boolean m71336g() {
        return this.f74685f;
    }

    /* JADX INFO: renamed from: i */
    public T m71337i(float f10) {
        this.f74686g = f10;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public T m71338j(float f10) {
        this.f74687h = f10;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public T m71339k(float f10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            C16412h0.m82600a("Minimum visible change must be positive.");
            return null;
        }
        this.f74689j = f10;
        mo71343o(f10 * 0.75f);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public void m71340l(float f10) {
        this.f74684e.mo71348b(this.f74683d, f10);
        int i10 = 0;
        while (true) {
            int size = this.f74691l.size();
            ArrayList<r> arrayList = this.f74691l;
            if (i10 >= size) {
                m71330h(arrayList);
                return;
            } else {
                if (arrayList.get(i10) != null) {
                    this.f74691l.get(i10).mo71378g(this, this.f74681b, this.f74680a);
                }
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public T m71341m(float f10) {
        this.f74681b = f10;
        this.f74682c = true;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public T m71342n(float f10) {
        this.f74680a = f10;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo71343o(float f10);

    /* JADX INFO: renamed from: p */
    public void mo71344p() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f74685f) {
            return;
        }
        m71345q();
    }

    /* JADX INFO: renamed from: q */
    public final void m71345q() {
        if (this.f74685f) {
            return;
        }
        this.f74685f = true;
        if (!this.f74682c) {
            this.f74681b = m71334e();
        }
        float f10 = this.f74681b;
        if (f10 > this.f74686g || f10 < this.f74687h) {
            C16412h0.m82600a("Starting value need to be in between min value and max value");
        } else {
            C13255a.m71320d().m71321a(this, 0L);
        }
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo71346r(long j10);

    /* JADX INFO: renamed from: e2.b$s */
    public static abstract class s extends AbstractC13257c<View> {
        public /* synthetic */ s(String str, g gVar) {
            this(str);
        }

        public s(String str) {
            super(str);
        }
    }
}
