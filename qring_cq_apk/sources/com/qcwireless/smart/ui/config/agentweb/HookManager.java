package com.qcwireless.smart.ui.config.agentweb;

import com.qcwireless.smart.ui.config.agentweb.AgentWeb;

/* JADX INFO: loaded from: classes4.dex */
public class HookManager {
    public static AgentWeb hookAgentWeb(AgentWeb agentWeb, AgentWeb.AgentBuilder agentBuilder) {
        return agentWeb;
    }

    public static boolean permissionHook(String str, String[] strArr) {
        return true;
    }
}
