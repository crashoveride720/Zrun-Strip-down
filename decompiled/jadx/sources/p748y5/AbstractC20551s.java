package p748y5;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.C1284a;
import java.util.Collections;
import java.util.List;
import p774z5.C21081i;

/* JADX INFO: renamed from: y5.s */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AddedAbstractMethod"})
public abstract class AbstractC20551s {
    /* JADX INFO: renamed from: d */
    public static AbstractC20551s m96953d(Context context) {
        return C21081i.m98462k(context);
    }

    /* JADX INFO: renamed from: e */
    public static void m96954e(Context context, C1284a c1284a) {
        C21081i.m98460e(context, c1284a);
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC20545m mo96955a(String str);

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC20545m mo96956b(List<? extends AbstractC20552t> list);

    /* JADX INFO: renamed from: c */
    public final InterfaceC20545m m96957c(AbstractC20552t abstractC20552t) {
        return mo96956b(Collections.singletonList(abstractC20552t));
    }
}
