package com.baidu.platform.comapi.wnplatform.p216j;

import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.p055ar.marker.model.Existance;
import com.baidu.p055ar.marker.model.Segments;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.location.CoordinateUtil;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.ArEngineHelper;
import com.baidu.platform.comapi.wnplatform.p223p.C7858i;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7825i {

    /* JADX INFO: renamed from: a */
    private static C7825i f38133a;

    /* JADX INFO: renamed from: b */
    private int f38134b = 0;

    /* JADX INFO: renamed from: c */
    private int f38135c = 0;

    /* JADX INFO: renamed from: d */
    private final Object f38136d = new Object();

    /* JADX INFO: renamed from: e */
    private boolean f38137e = false;

    /* JADX INFO: renamed from: f */
    private List<C7817a> f38138f;

    /* JADX INFO: renamed from: g */
    private Point f38139g;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.i$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f38140a;

        public a(int i10) {
            this.f38140a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C7825i.this.f38136d) {
                C7825i.this.f38135c = this.f38140a;
                C7825i.this.f38136d.notifyAll();
            }
            if (C7825i.this.f38138f == null || C7825i.this.f38138f.isEmpty()) {
                return;
            }
            synchronized (C7825i.this.f38136d) {
                try {
                    List<Segments> listM42144a = C7825i.this.m42144a(this.f38140a);
                    if (listM42144a != null) {
                        ArEngineHelper.m41871a().m41876a(listM42144a, "normal");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private C7825i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized List<Segments> m42144a(int i10) {
        try {
            int size = this.f38138f.size();
            int i11 = 0;
            if (this.f38137e) {
                this.f38137e = false;
                int i12 = 0;
                for (int i13 = size - 1; i13 >= 0; i13--) {
                    C7817a c7817a = this.f38138f.get(i13);
                    i12 += c7817a.f38101a;
                    c7817a.f38102b = i12;
                }
            }
            for (int i14 = 0; i14 < size; i14++) {
                if (i10 - this.f38138f.get(i14).f38102b >= 0) {
                    int i15 = i14 - 6;
                    int i16 = i14 + 4;
                    int i17 = this.f38134b;
                    if (i16 != i17 && i17 != size) {
                        if (i15 >= 0) {
                            i11 = i15;
                        }
                        if (i16 <= size) {
                            size = i16;
                        }
                        this.f38134b = size;
                        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                        while (i11 < size) {
                            copyOnWriteArrayList.add(this.f38138f.get(i11));
                            i11++;
                        }
                        return copyOnWriteArrayList;
                    }
                    return null;
                }
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m42149b(ArrayList<C7858i.b> arrayList) {
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C7858i.b bVar = arrayList.get(i10);
            if (bVar.f38272e.size() > 0) {
                ArrayList<double[]> arrayListM42143a = m42143a(bVar.f38272e);
                if (arrayListM42143a.size() > 0) {
                    C7817a c7817a = new C7817a();
                    Existance existance = new Existance();
                    existance.setType(bVar.f38269b);
                    existance.setLatlng(arrayListM42143a.get(arrayListM42143a.size() - 1));
                    existance.setStreetName(bVar.f38268a);
                    existance.setDirectionType(bVar.f38271d);
                    c7817a.setExistance(existance);
                    c7817a.f38101a = bVar.f38270c;
                    c7817a.setPoints(arrayListM42143a);
                    c7817a.setPointsCount(arrayListM42143a.size());
                    this.f38138f.add(c7817a);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", arrayListM42143a.get(arrayListM42143a.size() - 1)[0]);
                        jSONObject.put("y", arrayListM42143a.get(arrayListM42143a.size() - 1)[1]);
                        jSONObject.put("type", bVar.f38269b);
                        jSONArray.put(jSONObject);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public Point m42153c() {
        return this.f38139g;
    }

    /* JADX INFO: renamed from: d */
    public void m42154d() {
        synchronized (this.f38136d) {
            this.f38137e = true;
            this.f38134b = 0;
            this.f38135c = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<double[]> m42143a(ArrayList<Point> arrayList) {
        ArrayList<double[]> arrayList2 = new ArrayList<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Point point = arrayList.get(i10);
            Point pointBd09mcTogcj02ll = CoordinateUtil.bd09mcTogcj02ll(point.getIntX(), point.getIntY());
            arrayList2.add(new double[]{pointBd09mcTogcj02ll.getDoubleX(), pointBd09mcTogcj02ll.getDoubleY()});
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public Point m42150a() {
        Point point = new Point(0, 0);
        List<C7817a> list = this.f38138f;
        if (list != null && list.size() > 0 && this.f38138f.get(0).getPoints().size() > 0) {
            double[] dArr = (double[]) ((ArrayList) this.f38138f.get(0).getPoints()).get(0);
            point.setDoubleX(dArr[0]);
            point.setDoubleY(dArr[1]);
        }
        return point;
    }

    /* JADX INFO: renamed from: a */
    private void m42145a(WalkPlan walkPlan, int i10) {
        if (i10 < walkPlan.getRoutesCount()) {
            WalkPlan.Routes.Legs legs = walkPlan.getRoutes(i10).getLegs(0);
            for (int i11 = 0; i11 < legs.getStepsCount(); i11++) {
                WalkPlan.Routes.Legs.Steps steps = legs.getSteps(i11);
                if (steps.getWalkType() == 2) {
                    List<Integer> strafficmarkLocList = steps.getStrafficmarkLocList();
                    this.f38139g = new Point(strafficmarkLocList.get(0).intValue(), strafficmarkLocList.get(1).intValue());
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42151a(WalkPlan walkPlan, int i10, MapLanguage mapLanguage) {
        if (walkPlan == null) {
            return;
        }
        this.f38138f = new CopyOnWriteArrayList();
        this.f38139g = null;
        int iM41124z = i10 == 0 ? C7699b.m41013m().m41124z() : 0;
        m42149b(C7858i.m42341a(walkPlan, iM41124z, mapLanguage));
        m42145a(walkPlan, iM41124z);
        m42154d();
        try {
            List<C7817a> list = this.f38138f;
            if (list == null || list.isEmpty()) {
                return;
            }
            synchronized (this.f38136d) {
                try {
                    if (this.f38135c == 0) {
                        this.f38136d.wait();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            ArEngineHelper.m41871a().m41876a(m42144a(this.f38135c), "normal");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C7825i m42146b() {
        try {
            if (f38133a == null) {
                f38133a = new C7825i();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38133a;
    }

    /* JADX INFO: renamed from: b */
    public void m42152b(int i10) {
        MapTaskManager.getFixedThreadPool().execute(new a(i10));
    }
}
