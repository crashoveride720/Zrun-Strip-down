package sb;

import android.os.Parcel;
import android.os.Parcelable;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: sb.e */
/* JADX INFO: loaded from: classes3.dex */
public class C18449e extends C18450f.a {

    /* JADX INFO: renamed from: e */
    public static C18450f<C18449e> f94076e;

    /* JADX INFO: renamed from: f */
    public static final Parcelable.Creator<C18449e> f94077f;

    /* JADX INFO: renamed from: c */
    public float f94078c;

    /* JADX INFO: renamed from: d */
    public float f94079d;

    /* JADX INFO: renamed from: sb.e$a */
    public static class a implements Parcelable.Creator<C18449e> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C18449e createFromParcel(Parcel parcel) {
            C18449e c18449e = new C18449e(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            c18449e.m89493e(parcel);
            return c18449e;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C18449e[] newArray(int i10) {
            return new C18449e[i10];
        }
    }

    static {
        C18450f<C18449e> c18450fM89496a = C18450f.m89496a(32, new C18449e(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN));
        f94076e = c18450fM89496a;
        c18450fM89496a.m89502g(0.5f);
        f94077f = new a();
    }

    public C18449e(float f10, float f11) {
        this.f94078c = f10;
        this.f94079d = f11;
    }

    /* JADX INFO: renamed from: b */
    public static C18449e m89489b() {
        return (C18449e) f94076e.m89497b();
    }

    /* JADX INFO: renamed from: c */
    public static C18449e m89490c(float f10, float f11) {
        C18449e c18449e = (C18449e) f94076e.m89497b();
        c18449e.f94078c = f10;
        c18449e.f94079d = f11;
        return c18449e;
    }

    /* JADX INFO: renamed from: d */
    public static C18449e m89491d(C18449e c18449e) {
        C18449e c18449e2 = (C18449e) f94076e.m89497b();
        c18449e2.f94078c = c18449e.f94078c;
        c18449e2.f94079d = c18449e.f94079d;
        return c18449e2;
    }

    /* JADX INFO: renamed from: f */
    public static void m89492f(C18449e c18449e) {
        f94076e.m89498c(c18449e);
    }

    @Override // sb.C18450f.a
    /* JADX INFO: renamed from: a */
    public C18450f.a mo89486a() {
        return new C18449e(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: e */
    public void m89493e(Parcel parcel) {
        this.f94078c = parcel.readFloat();
        this.f94079d = parcel.readFloat();
    }

    public C18449e() {
    }
}
