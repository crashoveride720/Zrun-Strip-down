package com.baidu.navisdk.p159ui.routeguide.control;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.j */
/* JADX INFO: loaded from: classes3.dex */
public class C6814j implements InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, b> f32325a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final Handler f32326b = new HandlerC7426a("rg_barrage");

    /* JADX INFO: renamed from: c */
    private final Runnable f32327c = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public HashMap<String, String> m34653a(String str, long j10) {
        HashMap<String, String> map = new HashMap<>();
        map.put("event_id", str);
        map.put("room_id", j10 + "");
        map.put(MapItem.KEY_ITEM_SID, "1");
        map.put(C11807bt.f67116x, "0");
        C7325a.m38525a(map);
        map.put(HttpConstants.SIGN, C7302z.m38345b(C11791bd.f66937j + C7329c.m38541a(map) + "a7b5688d605948697e5dcbe9a37ec223").toLowerCase());
        return map;
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
        this.f32325a.clear();
        this.f32326b.removeCallbacks(this.f32327c);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.j$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        String[] f32331a;

        /* JADX INFO: renamed from: b */
        String[] f32332b;

        /* JADX INFO: renamed from: c */
        long[] f32333c;

        private b() {
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34658a(int i10) {
        Handler handler = this.f32326b;
        if (i10 == 1) {
            handler.removeCallbacks(this.f32327c);
        } else {
            handler.removeCallbacks(this.f32327c);
            this.f32327c.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m34655a(String str, b bVar) {
        b bVar2 = this.f32325a.get(str);
        if (bVar2 == null) {
            return true;
        }
        return m34650a(bVar) > m34650a(bVar2);
    }

    /* JADX INFO: renamed from: a */
    private long m34650a(b bVar) {
        long[] jArr = bVar.f32333c;
        long j10 = 0;
        if (jArr == null) {
            return 0L;
        }
        for (long j11 : jArr) {
            if (j11 > j10) {
                j10 = j11;
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.j$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = C5044f.m23195c().f24097I.f24374d * 1000;
            C6814j.this.f32326b.removeCallbacks(C6814j.this.f32327c);
            C6814j.this.f32326b.postDelayed(C6814j.this.f32327c, i10);
            Bundle bundle = new Bundle();
            BNRouteGuider.getInstance().getRouteInfoInUniform(42, bundle);
            String string = bundle.getString("eventId");
            long j10 = bundle.getLong("roomId");
            EnumC7268i enumC7268i = EnumC7268i.IMLog;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("show barrage, event:" + string + " room:" + j10);
            }
            if (TextUtils.isEmpty(string) || j10 == 0) {
                return;
            }
            C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("chatList"), C6814j.this.m34653a(string, j10), new C21536a(string), new C7331e());
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.j$a$a, reason: collision with other inner class name */
        public class C21536a extends AbstractC7333g {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f32329a;

            public C21536a(String str) {
                this.f32329a = str;
            }

            @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
            /* JADX INFO: renamed from: a */
            public void mo18937a(int i10, String str) {
                EnumC7268i enumC7268i = EnumC7268i.IMLog;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38121e("chat list, status:" + i10 + " response:" + str);
                }
                if (i10 != 200) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.getInt("errno") != 0) {
                        return;
                    }
                    JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("chatlist");
                    if (jSONArray.length() == 0) {
                        return;
                    }
                    b bVar = new b(null);
                    bVar.f32331a = new String[jSONArray.length()];
                    bVar.f32332b = new String[jSONArray.length()];
                    bVar.f32333c = new long[jSONArray.length()];
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        String strOptString = jSONObject2.optString("portrait");
                        String string = jSONObject2.getString("message");
                        long jOptLong = jSONObject2.optLong("timestamp");
                        bVar.f32331a[i11] = strOptString;
                        bVar.f32332b[i11] = string;
                        bVar.f32333c[i11] = jOptLong;
                    }
                    if (C6814j.this.m34655a(this.f32329a, bVar)) {
                        BNMapController.getInstance().setBarrageInfo(this.f32329a, bVar.f32331a, bVar.f32332b);
                        C6814j.this.f32325a.put(this.f32329a, bVar);
                    } else {
                        EnumC7268i enumC7268i2 = EnumC7268i.IMLog;
                        if (enumC7268i2.m38120d()) {
                            enumC7268i2.m38121e("has now new message");
                        }
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }

            @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
            /* JADX INFO: renamed from: a */
            public void mo18938a(int i10, String str, Throwable th2) {
            }
        }
    }
}
