package com.github.xiohuchi.ideatovscode.action;

import com.github.xiohuchi.ideatovscode.util.VSCodeLauncher;
import com.intellij.openapi.actionSystem.ActionUpdateThread;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.editor.LogicalPosition;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

public class OpenFileInVSCodeAction extends AnAction {

    @Override
    public void actionPerformed(@NotNull AnActionEvent event) {
        Editor editor = event.getData(CommonDataKeys.EDITOR);
        VirtualFile file = event.getData(CommonDataKeys.VIRTUAL_FILE);
        Project project = event.getData(CommonDataKeys.PROJECT);

        if (editor == null || file == null || project == null) {
            return;
        }

        LogicalPosition caretPosition = editor.getCaretModel().getLogicalPosition();
        int line = caretPosition.line + 1;
        int column = caretPosition.column + 1;

        VSCodeLauncher.launchFile(project, file.getPath(), line, column);
    }

    @Override
    public void update(@NotNull AnActionEvent event) {
        Editor editor = event.getData(CommonDataKeys.EDITOR);
        VirtualFile file = event.getData(CommonDataKeys.VIRTUAL_FILE);
        Project project = event.getData(CommonDataKeys.PROJECT);
        event.getPresentation().setEnabledAndVisible(editor != null && file != null && project != null);
    }

    @Override
    public @NotNull ActionUpdateThread getActionUpdateThread() {
        return ActionUpdateThread.BGT;
    }
}
