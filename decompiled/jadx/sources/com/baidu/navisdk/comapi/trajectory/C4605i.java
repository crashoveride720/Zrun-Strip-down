package com.baidu.navisdk.comapi.trajectory;

import android.content.SharedPreferences;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16567l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4605i {

    /* JADX INFO: renamed from: a */
    public static final C4605i f22024a = new C4605i();

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.i$a */
    public static final class a extends AbstractC15528u implements InterfaceC16567l<List<? extends C4610n>, List<? extends C4610n>> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22025a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f22025a = str;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<C4610n> invoke(List<C4610n> list) {
            List<C4610n> listM97517F0 = C20771a0.m97517F0(list);
            C4610n c4610n = new C4610n(this.f22025a, System.currentTimeMillis());
            EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("PendingSyncTrajectoryMg", "[saveTrajectory] " + c4610n);
            }
            listM97517F0.add(c4610n);
            return listM97517F0;
        }
    }

    private C4605i() {
    }

    /* JADX INFO: renamed from: a */
    private final List<C4610n> m20678a() {
        Object objM95611b;
        String string = m20680b().getString("records", "");
        if (string != null) {
            try {
                C20233o.a aVar = C20233o.f100018b;
                objM95611b = C20233o.m95611b(new JSONObject(string));
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            if (C20233o.m95614e(objM95611b) != null) {
                return C20803r.m97725l();
            }
            if (C20233o.m95617h(objM95611b)) {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = ((JSONObject) objM95611b).optJSONArray("trajectory_records");
                if (jSONArrayOptJSONArray == null) {
                    return C20803r.m97725l();
                }
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new C4610n(jSONObjectOptJSONObject.optString("uuid", ""), jSONObjectOptJSONObject.optLong("time_ms", 0L)));
                    }
                }
                return arrayList;
            }
            C20233o.m95610a(objM95611b);
        }
        return C20803r.m97725l();
    }

    /* JADX INFO: renamed from: b */
    private final SharedPreferences m20680b() {
        return C4665a.m20958c().m20959a().getSharedPreferences("pending_sync_trajectory", 0);
    }

    /* JADX INFO: renamed from: a */
    private final void m20679a(InterfaceC16567l<? super List<C4610n>, ? extends List<C4610n>> interfaceC16567l) {
        m20680b().edit().putString("records", m20677a(interfaceC16567l.invoke(m20678a()))).apply();
    }

    /* JADX INFO: renamed from: a */
    public final void m20681a(String str) {
        m20679a(new a(str));
    }

    /* JADX INFO: renamed from: a */
    private final String m20677a(List<C4610n> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONObject.put("trajectory_records", jSONArray);
        for (C4610n c4610n : list) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("uuid", c4610n.m20691b());
            jSONObject2.put("time_ms", c4610n.m20690a());
            jSONArray.put(jSONObject2);
        }
        return jSONObject.toString();
    }
}
