package com.baidu.platform.comapi.walknavi.p186g;

import com.baidu.mapapi.walknavi.model.RouteGuideKind;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7715g {

    /* JADX INFO: renamed from: a */
    private static boolean f37435a = false;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.g$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        static final InterfaceC7712d f37436a = new c();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m41271b() {
        return f37435a;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7712d m41268a() {
        return b.f37436a;
    }

    /* JADX INFO: renamed from: b */
    public static void m41270b(boolean z10) {
        f37435a = z10;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.g$c */
    public static class c implements InterfaceC7712d {
        private c() {
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7712d
        /* JADX INFO: renamed from: a */
        public boolean mo41194a(RouteGuideKind routeGuideKind) {
            return routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Left_Back || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Left || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Left_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Left_Front_Straight || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Left_PassRoad_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Left_PassRoad_UTurn || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Right || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Right_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Left_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Left || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_LeftDiagonal_PassRoad_Left_Back || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_PassRoad_Left || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Goto_Left_Road || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Goto_Left_Road_UTurn;
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7712d
        /* JADX INFO: renamed from: b */
        public boolean mo41196b(RouteGuideKind routeGuideKind) {
            return routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Right_Back || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Right || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Right_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Right_Front_Straight || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Right_PassRoad_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Right_PassRoad_UTurn || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Left || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Left_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Right_Front || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Right || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_RightDiagonal_PassRoad_Right_Back || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_PassRoad_Right || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Goto_Right_Road || routeGuideKind == RouteGuideKind.NE_Maneuver_Kind_Goto_Right_Road_UTurn;
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7712d
        /* JADX INFO: renamed from: c */
        public void mo41197c() {
            if (C7713e.m41203d().m41211a("helpless")) {
                C7713e.m41203d().m41233o();
                C7713e.m41203d().m41209a("\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"helpless\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 0\ncurrent_scene:set_event_handler(0, 0)\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\nparam._repeat_count = -1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onHelplessPlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onHelplessPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"action_name\", \"helpless\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "helpless");
                boolean unused = C7715g.f37435a = true;
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7712d
        /* JADX INFO: renamed from: d */
        public void mo41198d() {
            if (C7713e.m41203d().m41211a("turnAndCry")) {
                C7713e.m41203d().m41233o();
                C7713e.m41203d().m41209a("\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"turnAndCry\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 1\ncurrent_scene:set_event_handler(0, 0)\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\nparam._repeat_count = 1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onTurnAndCryPlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onTurnAndCryPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"action_name\", \"turnAndCry\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "turnAndCry");
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7712d
        /* JADX INFO: renamed from: e */
        public void mo41199e() {
            if (C7713e.m41203d().m41211a("turnRight")) {
                C7713e.m41203d().m41233o();
                C7713e.m41203d().m41210a(false);
                C7713e.m41203d().m41215b("\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"turnLeft\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 1\ncurrent_scene:set_event_handler(0, 0)\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\nparam._repeat_count = 1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onTurnLeftPlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onTurnLeftPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"action_name\", \"turnLeft\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "turnRight");
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7712d
        /* JADX INFO: renamed from: f */
        public void mo41200f() {
            if (C7713e.m41203d().m41225g()) {
                C7713e.m41203d().m41216b(true);
                C7713e.m41203d().m41215b("\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"stopBreath\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 0\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\nparam._repeat_count = -1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onStopBreathPlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onStopBreathPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n \nlocal onClickHandler = lua_handler:register_handle(\"onStopBreathClick\")\ncurrent_scene:set_event_handler(0, onClickHandler)\nfunction onStopBreathClick()\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_type\", \"click\")\n    mapData:put_string(\"name\", pod_name)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "stopBreath");
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7712d
        /* JADX INFO: renamed from: g */
        public void mo41201g() {
            C7713e.m41203d().m41233o();
            C7713e.m41203d().m41210a(false);
            C7713e.m41203d().m41216b(false);
            C7713e.m41203d().m41209a("\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"achieveGoal\"\n\npod_node:stop_action(id_play_music)\nid_play_music = pod_node:play_audio(\"res/media/stop.mp3\", -1, 0)\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncurrent_scene:set_event_handler(0, 0)\ncfg.forward_logic = 1\ncfg.backward_logic = 1\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\nparam._repeat_count = -1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onAchieveGoalPlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onAchieveGoalPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"action_name\", \"achieveGoal\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "achieveGoal");
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7712d
        /* JADX INFO: renamed from: a */
        public void mo41193a() {
            if (C7713e.m41203d().m41225g()) {
                C7713e.m41203d().m41216b(true);
                C7713e.m41203d().m41215b("\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"walk\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 0\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\nparam._repeat_count = -1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onWalkPlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onWalkPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n \nlocal onClickHandler = lua_handler:register_handle(\"onWalkClick\")\ncurrent_scene:set_event_handler(0, onClickHandler)\nfunction onWalkClick()\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_type\", \"click\")\n    mapData:put_string(\"name\", pod_name)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "walk");
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7712d
        /* JADX INFO: renamed from: b */
        public void mo41195b() {
            if (C7713e.m41203d().m41211a("turnLeft")) {
                C7713e.m41203d().m41233o();
                C7713e.m41203d().m41210a(false);
                C7713e.m41203d().m41215b("\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"turnRight\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 1\ncurrent_scene:set_event_handler(0, 0)\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\nparam._repeat_count = 1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onTurnRightPlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onTurnRightPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"action_name\", \"turnRight\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "turnLeft");
            }
        }
    }
}
