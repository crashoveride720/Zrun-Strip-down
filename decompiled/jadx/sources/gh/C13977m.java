package gh;

import com.baidu.location.BDLocation;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.platform.comapi.UIMsg;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: gh.m */
/* JADX INFO: loaded from: classes4.dex */
public final class C13977m {

    /* JADX INFO: renamed from: a */
    public final List<int[]> f77424a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List<String> f77425b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m73826a(int[] iArr, String str) {
        this.f77424a.add(iArr);
        this.f77425b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m73827b() {
        if (this.f77424a.isEmpty()) {
            m73826a(new int[]{0, 19}, "US/CA");
            m73826a(new int[]{30, 39}, "US");
            m73826a(new int[]{60, 139}, "US/CA");
            m73826a(new int[]{300, 379}, "FR");
            m73826a(new int[]{380}, "BG");
            m73826a(new int[]{383}, "SI");
            m73826a(new int[]{385}, "HR");
            m73826a(new int[]{387}, "BA");
            m73826a(new int[]{UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, 440}, "DE");
            m73826a(new int[]{450, 459}, "JP");
            m73826a(new int[]{460, 469}, "RU");
            m73826a(new int[]{471}, "TW");
            m73826a(new int[]{474}, "EE");
            m73826a(new int[]{475}, "LV");
            m73826a(new int[]{476}, "AZ");
            m73826a(new int[]{477}, "LT");
            m73826a(new int[]{478}, "UZ");
            m73826a(new int[]{479}, "LK");
            m73826a(new int[]{480}, "PH");
            m73826a(new int[]{481}, "BY");
            m73826a(new int[]{482}, "UA");
            m73826a(new int[]{484}, "MD");
            m73826a(new int[]{485}, "AM");
            m73826a(new int[]{486}, "GE");
            m73826a(new int[]{487}, "KZ");
            m73826a(new int[]{489}, "HK");
            m73826a(new int[]{490, 499}, "JP");
            m73826a(new int[]{500, 509}, "GB");
            m73826a(new int[]{520}, "GR");
            m73826a(new int[]{BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_PAN_ITEM}, "LB");
            m73826a(new int[]{BNMapObserver.EventMapView.EVENT_CLICKED_DEST_NODE_BUBBLE}, "CY");
            m73826a(new int[]{BNMapObserver.EventMapView.EVENT_CLICKED_DYNAMIC_LAYER_ITEM}, "MK");
            m73826a(new int[]{535}, "MT");
            m73826a(new int[]{UIMsg.MsgDefine.MSG_USERINFO_SECURE}, "IE");
            m73826a(new int[]{UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 549}, "BE/LU");
            m73826a(new int[]{560}, "PT");
            m73826a(new int[]{569}, "IS");
            m73826a(new int[]{570, 579}, "DK");
            m73826a(new int[]{590}, "PL");
            m73826a(new int[]{594}, "RO");
            m73826a(new int[]{599}, "HU");
            m73826a(new int[]{UIMsg.MSG_MAP_PANO_DATA, 601}, "ZA");
            m73826a(new int[]{BDLocation.TYPE_LANE_HD_LOCATION}, "GH");
            m73826a(new int[]{608}, "BH");
            m73826a(new int[]{609}, "MU");
            m73826a(new int[]{611}, "MA");
            m73826a(new int[]{613}, "DZ");
            m73826a(new int[]{616}, "KE");
            m73826a(new int[]{618}, "CI");
            m73826a(new int[]{619}, "TN");
            m73826a(new int[]{621}, "SY");
            m73826a(new int[]{622}, "EG");
            m73826a(new int[]{624}, "LY");
            m73826a(new int[]{625}, "JO");
            m73826a(new int[]{626}, "IR");
            m73826a(new int[]{627}, "KW");
            m73826a(new int[]{628}, "SA");
            m73826a(new int[]{629}, "AE");
            m73826a(new int[]{ScreenUtil.SCREEN_SIZE_Y_LARGE, 649}, "FI");
            m73826a(new int[]{690, 695}, "CN");
            m73826a(new int[]{700, 709}, "NO");
            m73826a(new int[]{729}, "IL");
            m73826a(new int[]{730, 739}, "SE");
            m73826a(new int[]{740}, "GT");
            m73826a(new int[]{741}, "SV");
            m73826a(new int[]{742}, "HN");
            m73826a(new int[]{743}, "NI");
            m73826a(new int[]{744}, "CR");
            m73826a(new int[]{745}, "PA");
            m73826a(new int[]{746}, "DO");
            m73826a(new int[]{750}, "MX");
            m73826a(new int[]{754, 755}, "CA");
            m73826a(new int[]{759}, "VE");
            m73826a(new int[]{760, 769}, "CH");
            m73826a(new int[]{770}, "CO");
            m73826a(new int[]{773}, "UY");
            m73826a(new int[]{775}, "PE");
            m73826a(new int[]{777}, "BO");
            m73826a(new int[]{779}, "AR");
            m73826a(new int[]{780}, "CL");
            m73826a(new int[]{784}, "PY");
            m73826a(new int[]{785}, "PE");
            m73826a(new int[]{786}, "EC");
            m73826a(new int[]{789, 790}, "BR");
            m73826a(new int[]{800, 839}, "IT");
            m73826a(new int[]{840, 849}, "ES");
            m73826a(new int[]{850}, "CU");
            m73826a(new int[]{858}, "SK");
            m73826a(new int[]{859}, "CZ");
            m73826a(new int[]{860}, "YU");
            m73826a(new int[]{865}, "MN");
            m73826a(new int[]{867}, "KP");
            m73826a(new int[]{868, 869}, "TR");
            m73826a(new int[]{870, 879}, "NL");
            m73826a(new int[]{880}, "KR");
            m73826a(new int[]{885}, "TH");
            m73826a(new int[]{888}, "SG");
            m73826a(new int[]{890}, "IN");
            m73826a(new int[]{893}, "VN");
            m73826a(new int[]{896}, "PK");
            m73826a(new int[]{899}, "ID");
            m73826a(new int[]{BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE, 919}, "AT");
            m73826a(new int[]{930, 939}, "AU");
            m73826a(new int[]{940, 949}, "AZ");
            m73826a(new int[]{955}, "MY");
            m73826a(new int[]{958}, "MO");
        }
    }

    /* JADX INFO: renamed from: c */
    public String m73828c(String str) {
        int[] iArr;
        int i10;
        m73827b();
        int i11 = Integer.parseInt(str.substring(0, 3));
        int size = this.f77424a.size();
        for (int i12 = 0; i12 < size && i11 >= (i10 = (iArr = this.f77424a.get(i12))[0]); i12++) {
            if (iArr.length != 1) {
                i10 = iArr[1];
            }
            if (i11 <= i10) {
                return this.f77425b.get(i12);
            }
        }
        return null;
    }
}
