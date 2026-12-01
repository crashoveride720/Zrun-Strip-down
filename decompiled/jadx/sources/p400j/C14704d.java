package p400j;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import androidx.appcompat.R$style;
import com.zijun.voicelib.llm.LlmConfig;
import p614rp.C18248r0;

/* JADX INFO: renamed from: j.d */
/* JADX INFO: loaded from: classes.dex */
public class C14704d extends ContextWrapper {

    /* JADX INFO: renamed from: f */
    public static Configuration f80237f;

    /* JADX INFO: renamed from: a */
    public int f80238a;

    /* JADX INFO: renamed from: b */
    public Resources.Theme f80239b;

    /* JADX INFO: renamed from: c */
    public LayoutInflater f80240c;

    /* JADX INFO: renamed from: d */
    public Configuration f80241d;

    /* JADX INFO: renamed from: e */
    public Resources f80242e;

    public C14704d(Context context, int i10) {
        super(context);
        this.f80238a = i10;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m76362e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f80237f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = LlmConfig.TEMPERATURE_MIN;
            f80237f = configuration2;
        }
        return configuration.equals(f80237f);
    }

    /* JADX INFO: renamed from: a */
    public void m76363a(Configuration configuration) {
        if (this.f80242e != null) {
            C18248r0.m88772a("getResources() or getAssets() has already been called");
        } else if (this.f80241d == null) {
            this.f80241d = new Configuration(configuration);
        } else {
            C18248r0.m88772a("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX INFO: renamed from: b */
    public final Resources m76364b() {
        if (this.f80242e == null) {
            Configuration configuration = this.f80241d;
            if (configuration == null || m76362e(configuration)) {
                this.f80242e = super.getResources();
            } else {
                this.f80242e = createConfigurationContext(this.f80241d).getResources();
            }
        }
        return this.f80242e;
    }

    /* JADX INFO: renamed from: c */
    public int m76365c() {
        return this.f80238a;
    }

    /* JADX INFO: renamed from: d */
    public final void m76366d() {
        boolean z10 = this.f80239b == null;
        if (z10) {
            this.f80239b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f80239b.setTo(theme);
            }
        }
        m76367f(this.f80239b, this.f80238a, z10);
    }

    /* JADX INFO: renamed from: f */
    public void m76367f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m76364b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f80240c == null) {
            this.f80240c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f80240c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f80239b;
        if (theme != null) {
            return theme;
        }
        if (this.f80238a == 0) {
            this.f80238a = R$style.Theme_AppCompat_Light;
        }
        m76366d();
        return this.f80239b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f80238a != i10) {
            this.f80238a = i10;
            m76366d();
        }
    }

    public C14704d() {
        super(null);
    }

    public C14704d(Context context, Resources.Theme theme) {
        super(context);
        this.f80239b = theme;
    }
}
