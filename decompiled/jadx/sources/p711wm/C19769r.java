package p711wm;

import com.zijun.zrun.model.SedentaryModel;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: wm.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C19769r {

    /* JADX INFO: renamed from: c */
    public static final a f98509c = new a(null);

    /* JADX INFO: renamed from: a */
    public SedentaryModel f98510a;

    /* JADX INFO: renamed from: b */
    public boolean f98511b;

    public C19769r(SedentaryModel sedentaryModel) {
        sedentaryModel.getClass();
        this.f98510a = SedentaryModel.copy$default(sedentaryModel, false, 0, 0, 0, 0, 0, 0, 127, null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m94294a(SedentaryModel sedentaryModel) {
        sedentaryModel.getClass();
        if (this.f98511b) {
            return false;
        }
        this.f98510a = SedentaryModel.copy$default(sedentaryModel, false, 0, 0, 0, 0, 0, 0, 127, null);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final int m94295b() {
        return this.f98510a.getRepeat();
    }

    /* JADX INFO: renamed from: c */
    public final SedentaryModel m94296c() {
        return this.f98510a;
    }

    /* JADX INFO: renamed from: d */
    public final void m94297d(int i10, int i11) {
        this.f98510a.setEndHour(i10);
        this.f98510a.setEndMinute(i11);
        this.f98511b = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m94298e(int i10) {
        this.f98510a.setInterval(i10);
        this.f98511b = true;
    }

    /* JADX INFO: renamed from: f */
    public final void m94299f(boolean z10) {
        this.f98510a.setOpen(z10);
        this.f98511b = true;
    }

    /* JADX INFO: renamed from: g */
    public final void m94300g(int i10) {
        this.f98510a.setRepeat(i10);
        this.f98511b = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m94301h(int i10, int i11) {
        this.f98510a.setStartHour(i10);
        this.f98510a.setStartMinute(i11);
        this.f98511b = true;
    }

    /* JADX INFO: renamed from: wm.r$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SedentaryModel m94302a() {
            return new SedentaryModel(false, 9, 0, 18, 0, 60, 0, 1, null);
        }

        public a() {
        }
    }

    public /* synthetic */ C19769r(SedentaryModel sedentaryModel, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? f98509c.m94302a() : sedentaryModel);
    }
}
