package p340g;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import p402j1.C14715a;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20793l0;
import p765yn.C20795m0;
import p765yn.C20796n;
import to.C18912h;

/* JADX INFO: renamed from: g.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13803e extends AbstractC13799a<String[], Map<String, Boolean>> {

    /* JADX INFO: renamed from: a */
    public static final a f76757a = new a(null);

    @Override // p340g.AbstractC13799a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo4918a(Context context, String[] strArr) {
        context.getClass();
        strArr.getClass();
        return f76757a.m73260a(strArr);
    }

    @Override // p340g.AbstractC13799a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC13799a.a<Map<String, Boolean>> mo73245b(Context context, String[] strArr) {
        context.getClass();
        strArr.getClass();
        if (strArr.length == 0) {
            return new AbstractC13799a.a<>(C20795m0.m97642h());
        }
        for (String str : strArr) {
            if (C14715a.m76420a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C18912h.m91892d(C20793l0.m97638d(strArr.length), 16));
        for (String str2 : strArr) {
            C20232n c20232nM95628a = C20238t.m95628a(str2, Boolean.TRUE);
            linkedHashMap.put(c20232nM95628a.m95608c(), c20232nM95628a.m95609d());
        }
        return new AbstractC13799a.a<>(linkedHashMap);
    }

    @Override // p340g.AbstractC13799a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map<String, Boolean> mo4919c(int i10, Intent intent) {
        if (i10 == -1 && intent != null) {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra == null || stringArrayExtra == null) {
                return C20795m0.m97642h();
            }
            ArrayList arrayList = new ArrayList(intArrayExtra.length);
            for (int i11 : intArrayExtra) {
                arrayList.add(Boolean.valueOf(i11 == 0));
            }
            return C20795m0.m97653s(C20771a0.m97522K0(C20796n.m97663E(stringArrayExtra), arrayList));
        }
        return C20795m0.m97642h();
    }

    /* JADX INFO: renamed from: g.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Intent m73260a(String[] strArr) {
            strArr.getClass();
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            intentPutExtra.getClass();
            return intentPutExtra;
        }

        public a() {
        }
    }
}
