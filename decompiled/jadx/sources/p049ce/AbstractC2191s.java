package p049ce;

import android.os.Bundle;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import java.util.Map;
import p515od.C16768u;
import p604rd.AbstractC18094c;

/* JADX INFO: renamed from: ce.s */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2191s {

    /* JADX INFO: renamed from: a */
    public String f9860a;

    /* JADX INFO: renamed from: b */
    public List f9861b;

    /* JADX INFO: renamed from: c */
    public String f9862c;

    /* JADX INFO: renamed from: d */
    public AbstractC18094c f9863d;

    /* JADX INFO: renamed from: e */
    public String f9864e;

    /* JADX INFO: renamed from: f */
    public String f9865f;

    /* JADX INFO: renamed from: g */
    public Double f9866g;

    /* JADX INFO: renamed from: h */
    public String f9867h;

    /* JADX INFO: renamed from: i */
    public String f9868i;

    /* JADX INFO: renamed from: j */
    public C16768u f9869j;

    /* JADX INFO: renamed from: k */
    public boolean f9870k;

    /* JADX INFO: renamed from: l */
    public View f9871l;

    /* JADX INFO: renamed from: m */
    public View f9872m;

    /* JADX INFO: renamed from: n */
    public Object f9873n;

    /* JADX INFO: renamed from: o */
    public Bundle f9874o = new Bundle();

    /* JADX INFO: renamed from: p */
    public boolean f9875p;

    /* JADX INFO: renamed from: q */
    public boolean f9876q;

    /* JADX INFO: renamed from: r */
    public float f9877r;

    /* JADX INFO: renamed from: A */
    public final void m9257A(boolean z10) {
        this.f9876q = z10;
    }

    /* JADX INFO: renamed from: B */
    public final void m9258B(boolean z10) {
        this.f9875p = z10;
    }

    /* JADX INFO: renamed from: C */
    public final void m9259C(String str) {
        this.f9868i = str;
    }

    /* JADX INFO: renamed from: D */
    public final void m9260D(Double d10) {
        this.f9866g = d10;
    }

    /* JADX INFO: renamed from: E */
    public final void m9261E(String str) {
        this.f9867h = str;
    }

    /* JADX INFO: renamed from: F */
    public abstract void mo9262F(View view, Map<String, View> map, Map<String, View> map2);

    /* JADX INFO: renamed from: G */
    public void m9263G(View view) {
    }

    /* JADX INFO: renamed from: H */
    public final void m9264H(C16768u c16768u) {
        this.f9869j = c16768u;
    }

    /* JADX INFO: renamed from: I */
    public final void m9265I(Object obj) {
        this.f9873n = obj;
    }

    /* JADX INFO: renamed from: J */
    public final C16768u m9266J() {
        return this.f9869j;
    }

    /* JADX INFO: renamed from: K */
    public final View m9267K() {
        return this.f9872m;
    }

    /* JADX INFO: renamed from: L */
    public final Object m9268L() {
        return this.f9873n;
    }

    /* JADX INFO: renamed from: a */
    public void m9269a() {
    }

    /* JADX INFO: renamed from: b */
    public View m9270b() {
        return this.f9871l;
    }

    /* JADX INFO: renamed from: c */
    public final String m9271c() {
        return this.f9865f;
    }

    /* JADX INFO: renamed from: d */
    public final String m9272d() {
        return this.f9862c;
    }

    /* JADX INFO: renamed from: e */
    public final String m9273e() {
        return this.f9864e;
    }

    /* JADX INFO: renamed from: f */
    public float m9274f() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: g */
    public float m9275g() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: h */
    public final Bundle m9276h() {
        return this.f9874o;
    }

    /* JADX INFO: renamed from: i */
    public final String m9277i() {
        return this.f9860a;
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC18094c m9278j() {
        return this.f9863d;
    }

    /* JADX INFO: renamed from: k */
    public final List<AbstractC18094c> m9279k() {
        return this.f9861b;
    }

    /* JADX INFO: renamed from: l */
    public float m9280l() {
        return this.f9877r;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m9281m() {
        return this.f9876q;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m9282n() {
        return this.f9875p;
    }

    /* JADX INFO: renamed from: o */
    public final String m9283o() {
        return this.f9868i;
    }

    /* JADX INFO: renamed from: p */
    public final Double m9284p() {
        return this.f9866g;
    }

    /* JADX INFO: renamed from: q */
    public final String m9285q() {
        return this.f9867h;
    }

    /* JADX INFO: renamed from: r */
    public void m9286r(View view) {
    }

    /* JADX INFO: renamed from: s */
    public boolean m9287s() {
        return this.f9870k;
    }

    /* JADX INFO: renamed from: t */
    public void m9288t() {
    }

    /* JADX INFO: renamed from: u */
    public final void m9289u(String str) {
        this.f9865f = str;
    }

    /* JADX INFO: renamed from: v */
    public final void m9290v(String str) {
        this.f9862c = str;
    }

    /* JADX INFO: renamed from: w */
    public final void m9291w(String str) {
        this.f9864e = str;
    }

    /* JADX INFO: renamed from: x */
    public final void m9292x(String str) {
        this.f9860a = str;
    }

    /* JADX INFO: renamed from: y */
    public final void m9293y(AbstractC18094c abstractC18094c) {
        this.f9863d = abstractC18094c;
    }

    /* JADX INFO: renamed from: z */
    public final void m9294z(List<AbstractC18094c> list) {
        this.f9861b = list;
    }
}
