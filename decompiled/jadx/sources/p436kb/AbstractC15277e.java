package p436kb;

import android.graphics.drawable.Drawable;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: kb.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15277e {
    private Object mData;
    private Drawable mIcon;

    /* JADX INFO: renamed from: y */
    private float f82640y;

    public AbstractC15277e() {
        this.f82640y = LlmConfig.TEMPERATURE_MIN;
        this.mData = null;
        this.mIcon = null;
    }

    public Object getData() {
        return this.mData;
    }

    public Drawable getIcon() {
        return this.mIcon;
    }

    public float getY() {
        return this.f82640y;
    }

    public void setData(Object obj) {
        this.mData = obj;
    }

    public void setIcon(Drawable drawable) {
        this.mIcon = drawable;
    }

    public void setY(float f10) {
        this.f82640y = f10;
    }

    public AbstractC15277e(float f10) {
        this.mData = null;
        this.mIcon = null;
        this.f82640y = f10;
    }

    public AbstractC15277e(float f10, Object obj) {
        this(f10);
        this.mData = obj;
    }

    public AbstractC15277e(float f10, Drawable drawable) {
        this(f10);
        this.mIcon = drawable;
    }

    public AbstractC15277e(float f10, Drawable drawable, Object obj) {
        this(f10);
        this.mIcon = drawable;
        this.mData = obj;
    }
}
