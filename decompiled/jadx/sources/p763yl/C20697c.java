package p763yl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import p765yn.AbstractC20787i0;
import p765yn.C20803r;
import to.C18910f;
import to.C18912h;

/* JADX INFO: renamed from: yl.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C20697c {

    /* JADX INFO: renamed from: a */
    public static final C20697c f101610a = new C20697c();

    /* JADX INFO: renamed from: a */
    public final List<C20698d> m97311a(String str) {
        str.getClass();
        try {
            JSONArray jSONArray = new JSONArray(str);
            C18910f c18910fM91904p = C18912h.m91904p(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = c18910fM91904p.iterator();
            while (it.hasNext()) {
                JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(((AbstractC20787i0) it).nextInt());
                C20698d c20698d = null;
                if (jSONArrayOptJSONArray != null) {
                    double dOptDouble = jSONArrayOptJSONArray.optDouble(0, Double.NaN);
                    double dOptDouble2 = jSONArrayOptJSONArray.optDouble(1, Double.NaN);
                    if (!Double.isNaN(dOptDouble) && !Double.isNaN(dOptDouble2)) {
                        c20698d = new C20698d(dOptDouble, dOptDouble2, null, 4, null);
                    }
                }
                if (c20698d != null) {
                    arrayList.add(c20698d);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return C20803r.m97725l();
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m97312b(List<C20698d> list) {
        list.getClass();
        JSONArray jSONArray = new JSONArray();
        for (C20698d c20698d : list) {
            jSONArray.put(new JSONArray().put(c20698d.m97313a()).put(c20698d.m97314b()));
        }
        String string = jSONArray.toString();
        string.getClass();
        return string;
    }
}
