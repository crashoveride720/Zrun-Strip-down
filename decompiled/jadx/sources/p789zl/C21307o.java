package p789zl;

import android.content.res.Resources;
import android.util.TypedValue;
import p687vo.C19618i0;

/* JADX INFO: renamed from: zl.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C21307o {
    /* JADX INFO: renamed from: a */
    public static final boolean m99310a(String str) {
        Character chM93939r1;
        if (str == null || (chM93939r1 = C19618i0.m93939r1(str, 0)) == null) {
            return false;
        }
        return Character.isDigit(chM93939r1.charValue());
    }

    /* JADX INFO: renamed from: b */
    public static final float m99311b(float f10) {
        return TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: c */
    public static final float m99312c(float f10) {
        return TypedValue.applyDimension(2, f10, Resources.getSystem().getDisplayMetrics());
    }
}
