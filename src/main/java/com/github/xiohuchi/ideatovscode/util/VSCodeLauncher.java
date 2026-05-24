package com.github.xiohuchi.ideatovscode.util;

import com.github.xiohuchi.ideatovscode.config.VSCodeSettings;
import com.intellij.notification.NotificationGroupManager;
import com.intellij.notification.NotificationType;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class VSCodeLauncher {

    private VSCodeLauncher() {
    }

    public static void launchFile(@NotNull Project project, @NotNull String filePath, int line, int column) {
        launch(project, "-g", filePath + ":" + line + ":" + column);
    }

    public static void launchProject(@NotNull Project project, @NotNull String projectPath) {
        launch(project, projectPath);
    }

    public static void launch(@NotNull Project project, @NotNull String... arguments) {
        VSCodeSettings settings = VSCodeSettings.getInstance();
        String executablePath = settings.vsCodeExecutablePath;

        if (executablePath == null || executablePath.trim().isEmpty()) {
            showErrorNotification(project,
                    "VS Code executable path is not configured. Please set it in Settings -> Tools -> IDEA to VS Code.");
            return;
        }

        List<String> command = new ArrayList<>();
        command.add(executablePath.trim());
        for (String arg : arguments) {
            command.add(arg);
        }

        try {
            new ProcessBuilder(command).start();
        } catch (IOException e) {
            showErrorNotification(project,
                    "Failed to launch VS Code: " + e.getMessage() + ". Check your executable path in settings.");
        }
    }

    private static void showErrorNotification(@NotNull Project project, @NotNull String message) {
        NotificationGroupManager.getInstance()
                .getNotificationGroup("VS Code Launcher")
                .createNotification(message, NotificationType.ERROR)
                .notify(project);
    }
}
