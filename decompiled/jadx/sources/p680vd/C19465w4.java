package p680vd;

import ae.C0186f;
import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import p515od.C16765r;

/* JADX INFO: renamed from: vd.w4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19465w4 {

    /* JADX INFO: renamed from: a */
    public static final C19465w4 f97903a = new C19465w4();

    /* JADX INFO: renamed from: a */
    public final zzm m93621a(Context context, C19356e3 c19356e3) {
        String strM847B;
        String strM93508a = c19356e3.m93508a();
        Set setM93510c = c19356e3.m93510c();
        List listUnmodifiableList = !setM93510c.isEmpty() ? Collections.unmodifiableList(new ArrayList(setM93510c)) : null;
        boolean zM93514g = c19356e3.m93514g(context);
        Bundle bundleM93511d = c19356e3.m93511d(AdMobAdapter.class);
        String strM93512e = c19356e3.m93512e();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            C19466x.m93622a();
            strM847B = C0186f.m847B(Thread.currentThread().getStackTrace(), packageName);
        } else {
            strM847B = null;
        }
        boolean zM93519l = c19356e3.m93519l();
        C16765r c16765rM93571i = C19416o3.m93563e().m93571i();
        return new zzm(8, -1L, bundleM93511d, -1, listUnmodifiableList, zM93514g, Math.max(c19356e3.m93516i(), c16765rM93571i.m83922c()), false, strM93512e, null, null, strM93508a, c19356e3.m93515h(), c19356e3.m93517j(), Collections.unmodifiableList(new ArrayList(c19356e3.m93518k())), c19356e3.m93513f(), strM847B, zM93519l, null, c16765rM93571i.m83923d(), (String) Collections.max(Arrays.asList(null, c16765rM93571i.m83920a()), new Comparator() { // from class: vd.v4
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                List list = C16765r.f87036g;
                return list.indexOf((String) obj) - list.indexOf((String) obj2);
            }
        }), c19356e3.m93509b(), c19356e3.m93521n(), c19356e3.m93520m(), c16765rM93571i.m83921b().m83927a(), c19356e3.m93523p(), c19356e3.m93524q(), c16765rM93571i.m83925f() != null ? c16765rM93571i.m83925f().m83909a() : -1);
    }
}
