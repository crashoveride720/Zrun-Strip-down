package p333ff;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import com.baidu.p055ar.C2968b0;
import java.util.ArrayList;
import java.util.List;
import p614rp.C18246q0;
import p743y0.C20374l;

/* JADX INFO: renamed from: ff.h */
/* JADX INFO: loaded from: classes4.dex */
public class C13677h {

    /* JADX INFO: renamed from: a */
    public final C20374l<String, C13678i> f76486a = new C20374l<>();

    /* JADX INFO: renamed from: b */
    public final C20374l<String, PropertyValuesHolder[]> f76487b = new C20374l<>();

    /* JADX INFO: renamed from: a */
    public static void m72998a(C13677h c13677h, Animator animator) {
        if (!(animator instanceof ObjectAnimator)) {
            C2968b0.m13077a("Animator must be an ObjectAnimator: ", animator);
            return;
        }
        ObjectAnimator objectAnimator = (ObjectAnimator) animator;
        c13677h.m73005h(objectAnimator.getPropertyName(), objectAnimator.getValues());
        c13677h.m73006i(objectAnimator.getPropertyName(), C13678i.m73007b(objectAnimator));
    }

    /* JADX INFO: renamed from: b */
    public static C13677h m72999b(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return m73000c(context, resourceId);
    }

    /* JADX INFO: renamed from: c */
    public static C13677h m73000c(Context context, int i10) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i10);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m73001d(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m73001d(arrayList);
        } catch (Exception e10) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i10), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C13677h m73001d(List<Animator> list) {
        C13677h c13677h = new C13677h();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            m72998a(c13677h, list.get(i10));
        }
        return c13677h;
    }

    /* JADX INFO: renamed from: e */
    public C13678i m73002e(String str) {
        if (m73004g(str)) {
            return this.f76486a.get(str);
        }
        C18246q0.m88765a();
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13677h) {
            return this.f76486a.equals(((C13677h) obj).f76486a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public long m73003f() {
        int size = this.f76486a.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            C13678i c13678iM96047l = this.f76486a.m96047l(i10);
            jMax = Math.max(jMax, c13678iM96047l.m73010c() + c13678iM96047l.m73011d());
        }
        return jMax;
    }

    /* JADX INFO: renamed from: g */
    public boolean m73004g(String str) {
        return this.f76486a.get(str) != null;
    }

    /* JADX INFO: renamed from: h */
    public void m73005h(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f76487b.put(str, propertyValuesHolderArr);
    }

    public int hashCode() {
        return this.f76486a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public void m73006i(String str, C13678i c13678i) {
        this.f76486a.put(str, c13678i);
    }

    public String toString() {
        return "\n" + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f76486a + "}\n";
    }
}
