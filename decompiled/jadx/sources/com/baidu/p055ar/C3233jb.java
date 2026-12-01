package com.baidu.p055ar;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.jb */
/* JADX INFO: loaded from: classes.dex */
public class C3233jb {

    /* JADX INFO: renamed from: zG */
    public String f15309zG;

    /* JADX INFO: renamed from: zH */
    public double f15310zH;

    /* JADX INFO: renamed from: zI */
    public long f15311zI;

    /* JADX INFO: renamed from: zJ */
    public long f15312zJ;

    /* JADX INFO: renamed from: zK */
    public long f15313zK;

    /* JADX INFO: renamed from: zL */
    public BlockingQueue<a> f15314zL = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: com.baidu.ar.jb$a */
    public static class a {

        /* JADX INFO: renamed from: zM */
        public int f15315zM;

        /* JADX INFO: renamed from: zN */
        public long f15316zN;

        /* JADX INFO: renamed from: zO */
        public long f15317zO;

        /* JADX INFO: renamed from: zP */
        public BlockingQueue<C21506a> f15318zP = new LinkedBlockingQueue();

        /* JADX INFO: renamed from: com.baidu.ar.jb$a$a, reason: collision with other inner class name */
        public static class C21506a {
            public int count;
            public String name;

            /* JADX INFO: renamed from: zQ */
            public String f15319zQ;

            /* JADX INFO: renamed from: zR */
            public long f15320zR;
        }
    }

    /* JADX INFO: renamed from: gf */
    public JSONObject m14234gf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("case_id", this.f15309zG);
            jSONObject.put("cpu_rate", String.valueOf(this.f15310zH));
            jSONObject.put("cpu_tc", String.valueOf(this.f15311zI));
            jSONObject.put("mem_total", String.valueOf(this.f15312zJ));
            jSONObject.put("mem_used", String.valueOf(this.f15313zK));
            JSONArray jSONArray = new JSONArray();
            for (a aVar : this.f15314zL) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("frame_index", aVar.f15315zM);
                    jSONObject2.put("frame_in", aVar.f15316zN);
                    jSONObject2.put("frame_out", aVar.f15317zO);
                    JSONArray jSONArray2 = new JSONArray();
                    for (a.C21506a c21506a : aVar.f15318zP) {
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("name", c21506a.name);
                            jSONObject3.put("func", c21506a.f15319zQ);
                            jSONObject3.put("time_cost", c21506a.f15320zR);
                            jSONObject3.put("count", c21506a.count);
                            jSONArray2.put(jSONObject3);
                        } catch (JSONException e10) {
                            e10.printStackTrace();
                        }
                    }
                    jSONObject2.put("algo_data", jSONArray2);
                    jSONArray.put(jSONObject2);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            jSONObject.put("frame_data", jSONArray);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: gg */
    public void m14235gg() {
        this.f15309zG = null;
        this.f15310zH = 0.0d;
        this.f15311zI = 0L;
        this.f15312zJ = 0L;
        this.f15313zK = 0L;
        this.f15314zL = new LinkedBlockingQueue();
    }
}
