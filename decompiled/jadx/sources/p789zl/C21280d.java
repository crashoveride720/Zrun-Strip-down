package p789zl;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C15518n0;
import lb.AbstractC15676e;

/* JADX INFO: renamed from: zl.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C21280d extends AbstractC15676e {
    @Override // lb.AbstractC15676e
    /* JADX INFO: renamed from: d */
    public String mo80378d(float f10) {
        if (((int) (f10 % 21600)) != 0) {
            return "";
        }
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format(Locale.getDefault(), "%02d:00", Arrays.copyOf(new Object[]{Integer.valueOf(((int) f10) / 3600)}, 1));
    }
}
