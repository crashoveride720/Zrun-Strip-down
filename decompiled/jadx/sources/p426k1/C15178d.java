package p426k1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: k1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C15178d {

    /* JADX INFO: renamed from: a */
    public final Shader f81964a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f81965b;

    /* JADX INFO: renamed from: c */
    public int f81966c;

    public C15178d(Shader shader, ColorStateList colorStateList, int i10) {
        this.f81964a = shader;
        this.f81965b = colorStateList;
        this.f81966c = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C15178d m78356a(Resources resources, int i10, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i10);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return m78359d(C15180f.m78390b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return m78358c(C15177c.m78349b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    /* JADX INFO: renamed from: b */
    public static C15178d m78357b(int i10) {
        return new C15178d(null, null, i10);
    }

    /* JADX INFO: renamed from: c */
    public static C15178d m78358c(ColorStateList colorStateList) {
        return new C15178d(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* JADX INFO: renamed from: d */
    public static C15178d m78359d(Shader shader) {
        return new C15178d(shader, null, 0);
    }

    /* JADX INFO: renamed from: g */
    public static C15178d m78360g(Resources resources, int i10, Resources.Theme theme) {
        try {
            return m78356a(resources, i10, theme);
        } catch (Exception e10) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m78361e() {
        return this.f81966c;
    }

    /* JADX INFO: renamed from: f */
    public Shader m78362f() {
        return this.f81964a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m78363h() {
        return this.f81964a != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m78364i() {
        ColorStateList colorStateList;
        return this.f81964a == null && (colorStateList = this.f81965b) != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: j */
    public boolean m78365j(int[] iArr) {
        if (!m78364i()) {
            return false;
        }
        ColorStateList colorStateList = this.f81965b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f81966c) {
            return false;
        }
        this.f81966c = colorForState;
        return true;
    }

    /* JADX INFO: renamed from: k */
    public void m78366k(int i10) {
        this.f81966c = i10;
    }

    /* JADX INFO: renamed from: l */
    public boolean m78367l() {
        return m78363h() || this.f81966c != 0;
    }
}
