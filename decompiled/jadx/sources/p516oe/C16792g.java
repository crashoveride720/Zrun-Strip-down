package p516oe;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.internal.C8690k;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p490n6.C16412h0;

/* JADX INFO: renamed from: oe.g */
/* JADX INFO: loaded from: classes3.dex */
public class C16792g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16795h f87135a;

    public C16792g(InterfaceC16795h interfaceC16795h) {
        this.f87135a = interfaceC16795h;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC16795h m84071c(Activity activity) {
        return m84072d(new C16789f(activity));
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC16795h m84072d(C16789f c16789f) {
        if (c16789f.m84067a()) {
            return C16803j1.m84100k(c16789f.m84070d());
        }
        if (c16789f.m84068b()) {
            return FragmentC16794g1.m84077a(c16789f.m84069c());
        }
        C16412h0.m82600a("Can't get fragment for unexpected activity.");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m84073a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* JADX INFO: renamed from: b */
    public Activity m84074b() {
        Activity activityMo84080i = this.f87135a.mo84080i();
        C8690k.m45797i(activityMo84080i);
        return activityMo84080i;
    }

    /* JADX INFO: renamed from: e */
    public void mo84018e(int i10, int i11, Intent intent) {
    }

    /* JADX INFO: renamed from: f */
    public void mo84019f(Bundle bundle) {
    }

    /* JADX INFO: renamed from: g */
    public void m84075g() {
    }

    /* JADX INFO: renamed from: h */
    public void mo84076h() {
    }

    /* JADX INFO: renamed from: i */
    public void mo84020i(Bundle bundle) {
    }

    /* JADX INFO: renamed from: j */
    public void mo84021j() {
    }

    /* JADX INFO: renamed from: k */
    public void mo84022k() {
    }
}
