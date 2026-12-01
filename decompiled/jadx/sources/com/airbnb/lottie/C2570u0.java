package com.airbnb.lottie;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p630t1.C18590d;
import p676v7.C19225j;
import p743y0.C20365c;

/* JADX INFO: renamed from: com.airbnb.lottie.u0 */
/* JADX INFO: loaded from: classes.dex */
public class C2570u0 {

    /* JADX INFO: renamed from: a */
    public boolean f12112a = false;

    /* JADX INFO: renamed from: b */
    public final Set<b> f12113b = new C20365c();

    /* JADX INFO: renamed from: c */
    public final Map<String, C19225j> f12114c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Comparator<C18590d<String, Float>> f12115d = new a();

    /* JADX INFO: renamed from: com.airbnb.lottie.u0$a */
    public class a implements Comparator<C18590d<String, Float>> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C18590d<String, Float> c18590d, C18590d<String, Float> c18590d2) {
            float fFloatValue = c18590d.f94414b.floatValue();
            float fFloatValue2 = c18590d2.f94414b.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.u0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m10926a(float f10);
    }

    /* JADX INFO: renamed from: a */
    public void m10923a(String str, float f10) {
        if (this.f12112a) {
            C19225j c19225j = this.f12114c.get(str);
            if (c19225j == null) {
                c19225j = new C19225j();
                this.f12114c.put(str, c19225j);
            }
            c19225j.m92828a(f10);
            if (str.equals("__container")) {
                Iterator<b> it = this.f12113b.iterator();
                while (it.hasNext()) {
                    it.next().m10926a(f10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m10924b(boolean z10) {
        this.f12112a = z10;
    }
}
