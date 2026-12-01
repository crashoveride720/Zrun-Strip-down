package com.baidu.platform.comapi.map.p178c0.p180f;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.p178c0.C7649a;
import com.baidu.platform.comapi.map.p178c0.C7652d;
import com.baidu.platform.comapi.map.p178c0.p179e.C7654b;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.f.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7656b implements C7654b.a {

    /* JADX INFO: renamed from: a */
    private LinkedList<C7649a.a> f37055a = new LinkedList<>();

    /* JADX INFO: renamed from: b */
    private C7652d f37056b;

    /* JADX INFO: renamed from: c */
    private MapController f37057c;

    /* JADX INFO: renamed from: d */
    private boolean f37058d;

    /* JADX INFO: renamed from: e */
    private AbstractC7655a f37059e;

    /* JADX INFO: renamed from: f */
    private int f37060f;

    public C7656b(MapController mapController) {
        C7652d c7652d = new C7652d();
        this.f37056b = c7652d;
        this.f37058d = false;
        this.f37057c = mapController;
        this.f37060f = c7652d.f37041c / 3;
    }

    /* JADX INFO: renamed from: a */
    private boolean m40824a() {
        int iM40789a;
        double dM40789a;
        this.f37058d = true;
        Iterator<C7649a.a> it = this.f37055a.iterator();
        while (it.hasNext()) {
            double dM40789a2 = C7649a.d.m40789a(C7649a.f37008a.m40788c(), it.next().m40788c());
            if (Math.abs(dM40789a2) > 45.0d && Math.abs(dM40789a2) < 135.0d) {
                return false;
            }
        }
        Pair<C7649a.d, C7649a.d> pairM40808c = this.f37056b.m40808c();
        C7649a.d dVar = (C7649a.d) pairM40808c.first;
        C7649a.d dVar2 = (C7649a.d) pairM40808c.second;
        boolean z10 = Math.abs(dVar.f37019b) > ((double) this.f37060f) && Math.abs(dVar2.f37019b) > ((double) this.f37060f);
        C7649a.a first = this.f37055a.getFirst();
        C7649a.a last = this.f37055a.getLast();
        C7649a.a aVar = new C7649a.a(last.f37011a, first.f37011a);
        C7649a.a aVar2 = new C7649a.a(last.f37012b, first.f37012b);
        if (dVar.f37019b <= 0.0d || dVar2.f37019b <= 0.0d) {
            C7649a.d dVarM40788c = aVar.m40788c();
            C7649a.a aVar3 = C7649a.f37009b;
            iM40789a = (int) C7649a.d.m40789a(dVarM40788c, aVar3.m40788c());
            dM40789a = C7649a.d.m40789a(aVar2.m40788c(), aVar3.m40788c());
        } else {
            C7649a.d dVarM40788c2 = aVar.m40788c();
            C7649a.a aVar4 = C7649a.f37010c;
            iM40789a = (int) C7649a.d.m40789a(dVarM40788c2, aVar4.m40788c());
            dM40789a = C7649a.d.m40789a(aVar2.m40788c(), aVar4.m40788c());
        }
        return z10 && (Math.abs(iM40789a) < 40 && Math.abs((int) dM40789a) < 40);
    }

    /* JADX INFO: renamed from: c */
    private void m40825c(C7654b c7654b) {
        if (this.f37057c.isOverlookGestureEnable()) {
            this.f37059e.mo40822a(c7654b, (Pair<C7649a.d, C7649a.d>) null);
            C7657c c7657c = new C7657c(this.f37057c);
            this.f37059e = c7657c;
            c7657c.mo40821a(c7654b);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m40826d(C7654b c7654b) {
        if (this.f37055a.size() < 5) {
            this.f37055a.addLast(c7654b.f37049c);
            this.f37056b.m40806a(c7654b.f37050d);
        } else if (!this.f37058d && this.f37055a.size() == 5 && m40824a()) {
            m40825c(c7654b);
        }
    }

    @Override // com.baidu.platform.comapi.map.p178c0.p179e.C7654b.a
    /* JADX INFO: renamed from: b */
    public boolean mo40820b(C7654b c7654b) {
        this.f37055a.clear();
        this.f37056b.m40807b();
        this.f37059e = new C7658d(this.f37057c);
        this.f37058d = false;
        return true;
    }

    @Override // com.baidu.platform.comapi.map.p178c0.p179e.C7654b.a
    /* JADX INFO: renamed from: a */
    public boolean mo40818a(C7654b c7654b) {
        Pair<C7649a.d, C7649a.d> pairM40808c = this.f37056b.m40808c();
        this.f37056b.m40805a();
        this.f37059e.mo40822a(c7654b, pairM40808c);
        return true;
    }

    @Override // com.baidu.platform.comapi.map.p178c0.p179e.C7654b.a
    /* JADX INFO: renamed from: a */
    public boolean mo40819a(C7654b c7654b, MotionEvent motionEvent) {
        m40826d(c7654b);
        if (this.f37055a.size() == 1) {
            this.f37059e.mo40821a(c7654b);
        }
        this.f37059e.mo40823a(c7654b, motionEvent);
        return true;
    }
}
