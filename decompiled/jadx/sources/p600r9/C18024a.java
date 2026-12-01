package p600r9;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: r9.a */
/* JADX INFO: loaded from: classes3.dex */
public class C18024a {

    /* JADX INFO: renamed from: a */
    public int f92601a;

    /* JADX INFO: renamed from: b */
    public int f92602b;

    /* JADX INFO: renamed from: c */
    public float f92603c;

    /* JADX INFO: renamed from: d */
    public float f92604d;

    /* JADX INFO: renamed from: e */
    public int f92605e;

    /* JADX INFO: renamed from: f */
    public b f92606f;

    /* JADX INFO: renamed from: g */
    public Drawable f92607g;

    /* JADX INFO: renamed from: r9.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C18024a f92608a;

        public a() {
            this.f92608a = null;
            this.f92608a = new C18024a();
        }

        /* JADX INFO: renamed from: a */
        public C18024a m87894a() {
            return this.f92608a;
        }
    }

    /* JADX INFO: renamed from: r9.a$b */
    public enum b {
        CENTRE,
        BOTTOM
    }

    public C18024a() {
        this.f92601a = Color.parseColor("#FFFFFFFF");
        this.f92602b = Color.parseColor("#b2000000");
        this.f92603c = 6.0f;
        this.f92604d = LlmConfig.TEMPERATURE_MIN;
        this.f92605e = Color.parseColor("#00000000");
        this.f92606f = b.BOTTOM;
        this.f92607g = null;
    }
}
