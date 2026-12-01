package com.baidu.navisdk.comapi.tts;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4619a {

    /* JADX INFO: renamed from: d */
    public static final b f22059d = new b(null);

    /* JADX INFO: renamed from: e */
    private static final C4619a f22060e = c.f22066a.m20703a();

    /* JADX INFO: renamed from: b */
    private d f22062b;

    /* JADX INFO: renamed from: a */
    private final Map<String, a> f22061a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private TTSPlayerControl.InterfaceC4617f f22063c = new e();

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f22064a;

        /* JADX INFO: renamed from: b */
        private String f22065b;

        public a(String str, String str2, int i10, String str3) {
            this.f22064a = str2;
            this.f22065b = str3;
        }

        /* JADX INFO: renamed from: a */
        public final String m20700a() {
            if (this.f22064a != null) {
                try {
                    return new JSONObject(this.f22064a).optString("nActionMode", null);
                } catch (Exception e10) {
                    EnumC7268i.TTS.m38115c("getAction err: " + e10.getLocalizedMessage());
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final String m20701b() {
            return this.f22065b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C15526s.m79938b(a.class, obj.getClass())) {
                String str = this.f22065b;
                String str2 = ((a) obj).f22065b;
                if (str != null) {
                    return C15526s.m79938b(str, str2);
                }
                if (str2 == null) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            String str = this.f22065b;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f22066a = new c();

        /* JADX INFO: renamed from: b */
        private static final C4619a f22067b = new C4619a();

        private c() {
        }

        /* JADX INFO: renamed from: a */
        public final C4619a m20703a() {
            return f22067b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.a$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo20704a(a aVar);

        /* JADX INFO: renamed from: b */
        void mo20705b(a aVar);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.a$e */
    public static final class e implements TTSPlayerControl.InterfaceC4617f {
        public e() {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
            str.getClass();
            for (Map.Entry entry : C4619a.this.f22061a.entrySet()) {
                String str2 = (String) entry.getKey();
                a aVar = (a) entry.getValue();
                if (TextUtils.equals(str, str2)) {
                    d dVar = C4619a.this.f22062b;
                    if (dVar != null) {
                        dVar.mo20704a(aVar);
                        return;
                    }
                    return;
                }
            }
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            str.getClass();
            for (Map.Entry entry : C4619a.this.f22061a.entrySet()) {
                String str2 = (String) entry.getKey();
                a aVar = (a) entry.getValue();
                if (TextUtils.equals(str, str2)) {
                    d dVar = C4619a.this.f22062b;
                    if (dVar != null) {
                        dVar.mo20705b(aVar);
                    }
                    C4619a.this.f22061a.remove(str2);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m20698a(a aVar) {
        if (aVar == null) {
            return;
        }
        this.f22061a.put(aVar.m20701b(), aVar);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4619a m20702a() {
            return C4619a.f22060e;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m20697a() {
        TTSPlayerControl.addTTSPlayStateListener(this.f22063c);
    }

    /* JADX INFO: renamed from: a */
    public final void m20699a(d dVar) {
        this.f22062b = dVar;
    }
}
