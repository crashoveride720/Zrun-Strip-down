package p789zl;

import android.hardware.SensorEventListener;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: zl.r0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21314r0 implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public static final a f103241a = new a(null);

    /* JADX INFO: renamed from: zl.r0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ float m99325b(a aVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                f11 = 1013.25f;
            }
            return aVar.m99326a(f10, f11);
        }

        /* JADX INFO: renamed from: a */
        public final float m99326a(float f10, float f11) {
            return f11 * ((float) Math.pow(1.0f - (f10 / 44330.0f), 5.255d));
        }

        public a() {
        }
    }
}
