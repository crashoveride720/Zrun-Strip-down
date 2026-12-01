package com.baidu.p055ar;

import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.ec */
/* JADX INFO: loaded from: classes.dex */
public class C3094ec {

    /* JADX INFO: renamed from: qu */
    protected String f14761qu = "animation_operation";

    /* JADX INFO: renamed from: qv */
    protected a f14762qv = new a();

    /* JADX INFO: renamed from: com.baidu.ar.ec$a */
    public static class a {

        /* JADX INFO: renamed from: qx */
        private String f14764qx;

        /* JADX INFO: renamed from: qw */
        private String f14763qw = "avatar";
        private int repeatCount = 0;

        /* JADX INFO: renamed from: qy */
        private String f14765qy = "play";

        /* JADX INFO: renamed from: qz */
        private int f14766qz = 1;

        /* JADX INFO: renamed from: as */
        public void m13627as(String str) {
            this.f14764qx = str;
        }

        /* JADX INFO: renamed from: at */
        public void m13628at(String str) {
            this.f14765qy = str;
        }

        /* JADX INFO: renamed from: dv */
        public String m13629dv() {
            return this.f14763qw;
        }

        /* JADX INFO: renamed from: dw */
        public String m13630dw() {
            return this.f14764qx;
        }

        /* JADX INFO: renamed from: dx */
        public String m13631dx() {
            return this.f14765qy;
        }

        /* JADX INFO: renamed from: dy */
        public int m13632dy() {
            return this.f14766qz;
        }

        public int getRepeatCount() {
            return this.repeatCount;
        }

        public void setRepeatCount(int i10) {
            this.repeatCount = i10;
        }

        /* JADX INFO: renamed from: x */
        public void m13633x(int i10) {
            this.f14766qz = i10;
        }
    }

    /* JADX INFO: renamed from: aq */
    public C3094ec m13622aq(String str) {
        this.f14762qv.m13627as(str);
        return this;
    }

    /* JADX INFO: renamed from: ar */
    public C3094ec m13623ar(String str) {
        this.f14762qv.m13628at(str);
        return this;
    }

    /* JADX INFO: renamed from: du */
    public HashMap<String, Object> m13624du() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", this.f14761qu);
        HashMap map2 = new HashMap();
        map2.put("node", this.f14762qv.m13629dv());
        map2.put("repeat_count", Integer.valueOf(this.f14762qv.getRepeatCount()));
        map2.put("chip", this.f14762qv.m13630dw());
        map2.put("operation", this.f14762qv.m13631dx());
        map2.put("anim_or_emotion", Integer.valueOf(this.f14762qv.m13632dy()));
        map.put("event_data", map2);
        return map;
    }

    /* JADX INFO: renamed from: v */
    public C3094ec m13625v(int i10) {
        this.f14762qv.setRepeatCount(i10);
        return this;
    }

    /* JADX INFO: renamed from: w */
    public C3094ec m13626w(int i10) {
        this.f14762qv.m13633x(i10);
        return this;
    }
}
