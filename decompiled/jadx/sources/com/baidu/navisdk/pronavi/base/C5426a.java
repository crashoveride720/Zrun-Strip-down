package com.baidu.navisdk.pronavi.base;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0762c1;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.style.BNInflaterFactory;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import com.baidu.navisdk.util.jar.style.DimenCommonView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.base.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5426a extends BNInflaterFactory {

    /* JADX INFO: renamed from: a */
    private C5978b f26465a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6637a f26466b;

    /* JADX INFO: renamed from: c */
    private boolean f26467c;

    /* JADX INFO: renamed from: d */
    private final ConcurrentHashMap<Integer, DimenCommonView> f26468d;

    /* JADX INFO: renamed from: e */
    private boolean f26469e;

    static {
        new a(null);
    }

    public C5426a(C5978b c5978b, InterfaceC6637a interfaceC6637a, boolean z10) {
        c5978b.getClass();
        interfaceC6637a.getClass();
        this.f26465a = c5978b;
        this.f26466b = interfaceC6637a;
        this.f26467c = z10;
        this.f26468d = new ConcurrentHashMap<>();
        this.f26469e = C7080b.m37800b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x0187  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092 A[PHI: r6 r7 r8 r9
      0x0092: PHI (r6v2 com.baidu.navisdk.util.jar.style.DimenAttr) = 
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v5 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v8 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r6v1 com.baidu.navisdk.util.jar.style.DimenAttr)
     binds: [B:11:0x002f, B:13:0x0037, B:110:0x0183, B:107:0x0179, B:104:0x016f, B:101:0x0165, B:97:0x0153, B:99:0x0157, B:94:0x0149, B:90:0x0136, B:87:0x012c, B:84:0x0122, B:81:0x0118, B:78:0x010f, B:75:0x0106, B:63:0x00df, B:59:0x00cf, B:61:0x00d2, B:56:0x00c6, B:53:0x00bd, B:50:0x00b4, B:46:0x00a4, B:48:0x00a7, B:43:0x009b, B:38:0x0089, B:40:0x008c, B:73:0x00fe, B:72:0x00fc, B:35:0x0080, B:32:0x0079, B:29:0x0070, B:26:0x0066, B:22:0x0053, B:19:0x004a, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r7v2 com.baidu.navisdk.util.jar.style.DimenAttr) = 
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v5 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r7v1 com.baidu.navisdk.util.jar.style.DimenAttr)
     binds: [B:11:0x002f, B:13:0x0037, B:110:0x0183, B:107:0x0179, B:104:0x016f, B:101:0x0165, B:97:0x0153, B:99:0x0157, B:94:0x0149, B:90:0x0136, B:87:0x012c, B:84:0x0122, B:81:0x0118, B:78:0x010f, B:75:0x0106, B:63:0x00df, B:59:0x00cf, B:61:0x00d2, B:56:0x00c6, B:53:0x00bd, B:50:0x00b4, B:46:0x00a4, B:48:0x00a7, B:43:0x009b, B:38:0x0089, B:40:0x008c, B:73:0x00fe, B:72:0x00fc, B:35:0x0080, B:32:0x0079, B:29:0x0070, B:26:0x0066, B:22:0x0053, B:19:0x004a, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r8v2 com.baidu.navisdk.util.jar.style.DimenAttr) = 
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v6 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v7 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r8v1 com.baidu.navisdk.util.jar.style.DimenAttr)
     binds: [B:11:0x002f, B:13:0x0037, B:110:0x0183, B:107:0x0179, B:104:0x016f, B:101:0x0165, B:97:0x0153, B:99:0x0157, B:94:0x0149, B:90:0x0136, B:87:0x012c, B:84:0x0122, B:81:0x0118, B:78:0x010f, B:75:0x0106, B:63:0x00df, B:59:0x00cf, B:61:0x00d2, B:56:0x00c6, B:53:0x00bd, B:50:0x00b4, B:46:0x00a4, B:48:0x00a7, B:43:0x009b, B:38:0x0089, B:40:0x008c, B:73:0x00fe, B:72:0x00fc, B:35:0x0080, B:32:0x0079, B:29:0x0070, B:26:0x0066, B:22:0x0053, B:19:0x004a, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r9v2 com.baidu.navisdk.util.jar.style.DimenAttr) = 
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v5 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
      (r9v1 com.baidu.navisdk.util.jar.style.DimenAttr)
     binds: [B:11:0x002f, B:13:0x0037, B:110:0x0183, B:107:0x0179, B:104:0x016f, B:101:0x0165, B:97:0x0153, B:99:0x0157, B:94:0x0149, B:90:0x0136, B:87:0x012c, B:84:0x0122, B:81:0x0118, B:78:0x010f, B:75:0x0106, B:63:0x00df, B:59:0x00cf, B:61:0x00d2, B:56:0x00c6, B:53:0x00bd, B:50:0x00b4, B:46:0x00a4, B:48:0x00a7, B:43:0x009b, B:38:0x0089, B:40:0x008c, B:73:0x00fe, B:72:0x00fc, B:35:0x0080, B:32:0x0079, B:29:0x0070, B:26:0x0066, B:22:0x0053, B:19:0x004a, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
    /* JADX INFO: renamed from: a */
    private final void m26147a(View view, Context context, AttributeSet attributeSet, View view2) {
        DimenAttr dimenAttrCreateDimenAttr;
        if (view2 == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("BNInflaterFactoryForSize", "parseSizeAttrs fail view is null");
                return;
            }
            return;
        }
        Resources resources = context.getResources();
        int attributeCount = attributeSet.getAttributeCount();
        DimenAttr dimenAttrCreateDimenAttr2 = null;
        DimenAttr dimenAttrCreateDimenAttr3 = null;
        DimenAttr dimenAttrCreateDimenAttr4 = null;
        DimenAttr dimenAttrCreateDimenAttr5 = null;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = attributeSet.getAttributeName(i10);
            String attributeValue = attributeSet.getAttributeValue(i10);
            if (attributeName != null) {
                switch (attributeName) {
                    case "layout_goneMarginBottom":
                    case "layout_goneMarginRight":
                    case "layout_goneMarginStart":
                    case "layout_width":
                        dimenAttrCreateDimenAttr = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        break;
                    case "paddingLeft":
                        dimenAttrCreateDimenAttr2 = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                    case "minWidth":
                        dimenAttrCreateDimenAttr = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        break;
                    case "paddingHorizon":
                        dimenAttrCreateDimenAttr2 = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        dimenAttrCreateDimenAttr = null;
                        dimenAttrCreateDimenAttr4 = dimenAttrCreateDimenAttr2;
                        break;
                    case "textSize":
                    case "layout_marginEnd":
                    case "layout_marginTop":
                    case "minHeight":
                    case "layout_height":
                        dimenAttrCreateDimenAttr = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        break;
                    case "paddingEnd":
                        DimenAttr dimenAttrCreateDimenAttr6 = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        if (C0762c1.m3952A(view2) == 1 ? C15526s.m79938b(attributeName, DimenAttr.DIMEN_PADDING_START) : !C15526s.m79938b(attributeName, DimenAttr.DIMEN_PADDING_START)) {
                            dimenAttrCreateDimenAttr2 = dimenAttrCreateDimenAttr6;
                        }
                    case "paddingTop":
                        dimenAttrCreateDimenAttr3 = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                    case "layout_marginBottom":
                    case "layout_goneMarginEnd":
                    case "layout_goneMarginTop":
                        dimenAttrCreateDimenAttr = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        break;
                    case "paddingBottom":
                        dimenAttrCreateDimenAttr5 = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                    case "layout_marginLeft":
                        dimenAttrCreateDimenAttr = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        break;
                    case "paddingRight":
                        dimenAttrCreateDimenAttr4 = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                    case "paddingStart":
                        DimenAttr dimenAttrCreateDimenAttr7 = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        if (C0762c1.m3952A(view2) == 1 ? C15526s.m79938b(attributeName, DimenAttr.DIMEN_PADDING_START) : !C15526s.m79938b(attributeName, DimenAttr.DIMEN_PADDING_START)) {
                            dimenAttrCreateDimenAttr2 = dimenAttrCreateDimenAttr7;
                        }
                    case "layout_goneMarginLeft":
                    case "layout_marginVertical":
                    case "layout_marginHorizon":
                        dimenAttrCreateDimenAttr = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        break;
                    case "paddingVertical":
                        dimenAttrCreateDimenAttr3 = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        dimenAttrCreateDimenAttr = null;
                        dimenAttrCreateDimenAttr5 = dimenAttrCreateDimenAttr3;
                        break;
                    case "layout_marginRight":
                    case "layout_marginStart":
                        dimenAttrCreateDimenAttr = DimenAttr.Companion.createDimenAttr(attributeName, attributeValue, resources);
                        break;
                    default:
                        dimenAttrCreateDimenAttr = null;
                        break;
                }
            } else {
                dimenAttrCreateDimenAttr = null;
            }
            if (dimenAttrCreateDimenAttr != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(dimenAttrCreateDimenAttr);
            }
        }
        if (dimenAttrCreateDimenAttr2 == null && dimenAttrCreateDimenAttr3 == null && dimenAttrCreateDimenAttr4 == null && dimenAttrCreateDimenAttr5 == null && (arrayList == null || arrayList.size() <= 0)) {
            return;
        }
        DimenCommonView dimenCommonView = new DimenCommonView(view2, arrayList);
        dimenCommonView.setPaddingAttr(dimenAttrCreateDimenAttr2, dimenAttrCreateDimenAttr3, dimenAttrCreateDimenAttr4, dimenAttrCreateDimenAttr5);
        m26149a(dimenCommonView);
    }

    /* JADX INFO: renamed from: b */
    public final void m26152b() {
        WeakReference<View> mView;
        if (this.f26468d.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<Integer, DimenCommonView>> it = this.f26468d.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, DimenCommonView> next = it.next();
            next.getClass();
            DimenCommonView value = next.getValue();
            View view = (value == null || (mView = value.getMView()) == null) ? null : mView.get();
            if (view == null) {
                if (value != null) {
                    value.clear();
                }
                it.remove();
            } else {
                m26148a(this, view, null, 2, null);
            }
        }
    }

    @Override // com.baidu.navisdk.util.jar.style.BNInflaterFactory
    public View createView(Constructor<? extends View> constructor, AttributeSet attributeSet, Context context) throws Exception {
        if (constructor == null) {
            return null;
        }
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        parameterTypes.getClass();
        return ((parameterTypes.length == 0) || !C15526s.m79938b(parameterTypes[0], C5978b.class)) ? super.createView(constructor, attributeSet, context) : constructor.newInstance(this.f26465a, attributeSet);
    }

    @Override // com.baidu.navisdk.util.jar.style.BNInflaterFactory
    public Constructor<? extends View> getConstructor(Class<? extends View> cls) throws NoSuchMethodException {
        cls.getClass();
        try {
            Constructor<? extends View> constructor = cls.getConstructor(C5978b.class, AttributeSet.class);
            constructor.getClass();
            return constructor;
        } catch (NoSuchMethodException unused) {
            Constructor<? extends View> constructor2 = super.getConstructor(cls);
            constructor2.getClass();
            return constructor2;
        }
    }

    @Override // com.baidu.navisdk.util.jar.style.BNInflaterFactory
    public BNInflaterFactory getFactory2() {
        return this;
    }

    @Override // com.baidu.navisdk.util.jar.style.BNInflaterFactory, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        str.getClass();
        context.getClass();
        attributeSet.getClass();
        View viewHandleCreateView = handleCreateView(str, context, attributeSet);
        if (viewHandleCreateView == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("BNInflaterFactoryForSize", "view is null name:" + str);
                return viewHandleCreateView;
            }
        } else {
            if (!C5044f.m23195c().f24119c.f24255C) {
                parseAttrs(context, attributeSet, viewHandleCreateView);
            }
            if (!this.f26467c) {
                m26147a(null, context, attributeSet, viewHandleCreateView);
            }
        }
        return viewHandleCreateView;
    }

    @Override // com.baidu.navisdk.util.jar.style.BNInflaterFactory
    public void releaseNullStyle() {
        super.releaseNullStyle();
    }

    @Override // com.baidu.navisdk.util.jar.style.BNInflaterFactory
    public void updateStyle(boolean z10) {
        if (z10 == this.f26469e) {
            return;
        }
        this.f26469e = z10;
        handleUpdateStyle();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.base.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.util.jar.style.BNInflaterFactory, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        str.getClass();
        context.getClass();
        attributeSet.getClass();
        View viewHandleCreateView = handleCreateView(str, context, attributeSet);
        if (viewHandleCreateView == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("BNInflaterFactoryForSize", "view is null name:" + str);
                return viewHandleCreateView;
            }
        } else {
            if (!C5044f.m23195c().f24119c.f24255C) {
                parseAttrs(context, attributeSet, viewHandleCreateView);
            }
            if (!this.f26467c) {
                m26147a(view, context, attributeSet, viewHandleCreateView);
            }
        }
        return viewHandleCreateView;
    }

    /* JADX INFO: renamed from: b */
    public final void m26153b(View view, String str) {
        if (this.f26468d.isEmpty()) {
            return;
        }
        m26151a(view, str);
        if ((view instanceof ViewGroup ? (ViewGroup) view : null) != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                m26153b(viewGroup.getChildAt(i10), str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final synchronized void m26149a(DimenCommonView dimenCommonView) {
        this.f26468d.put(Integer.valueOf(dimenCommonView.getMKey()), dimenCommonView);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m26148a(C5426a c5426a, View view, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        c5426a.m26151a(view, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m26151a(View view, String str) {
        if (view != null) {
            DimenCommonView dimenCommonView = this.f26468d.get(Integer.valueOf(view.hashCode()));
            if (str != null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38117c()) {
                    if (!C15526s.m79938b(dimenCommonView != null ? dimenCommonView.getMWidgetTag() : null, str)) {
                        StringBuilder sb2 = new StringBuilder("updateViewDimen tag diff:");
                        sb2.append(dimenCommonView != null ? dimenCommonView.getMWidgetTag() : null);
                        sb2.append(" -> ");
                        sb2.append(str);
                        enumC7268i.m38116c("BNInflaterFactoryForSize", sb2.toString());
                    }
                }
                if (dimenCommonView != null) {
                    dimenCommonView.setMWidgetTag(str);
                }
            }
            if (dimenCommonView != null) {
                dimenCommonView.updateDimen(this.f26466b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26150a() {
        WeakReference<View> mView;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<Integer, DimenCommonView>> it = this.f26468d.entrySet().iterator();
        while (it.hasNext()) {
            DimenCommonView value = it.next().getValue();
            if (((value == null || (mView = value.getMView()) == null) ? null : mView.get()) == null) {
                if (value != null) {
                    value.clear();
                }
                it.remove();
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38122e("BNInflaterFactoryForSize", "releaseDimenNullStyle cost time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }
}
