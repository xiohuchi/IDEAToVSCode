package com.github.xiohuchi.ideatovscode.config;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.components.PersistentStateComponent;
import com.intellij.openapi.components.State;
import com.intellij.openapi.components.Storage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@State(name = "VSCodeSettings", storages = @Storage("ideaToVSCodeSettings.xml"))
public class VSCodeSettings implements PersistentStateComponent<VSCodeSettings> {

    public String vsCodeExecutablePath = "code";
    public boolean defaultToProject = false;

    public static VSCodeSettings getInstance() {
        return ApplicationManager.getApplication().getService(VSCodeSettings.class);
    }

    @Override
    public @Nullable VSCodeSettings getState() {
        return this;
    }

    @Override
    public void loadState(@NotNull VSCodeSettings state) {
        this.vsCodeExecutablePath = state.vsCodeExecutablePath;
        this.defaultToProject = state.defaultToProject;
    }
}
