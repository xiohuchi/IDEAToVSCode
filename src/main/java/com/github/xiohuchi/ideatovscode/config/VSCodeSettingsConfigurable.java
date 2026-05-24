package com.github.xiohuchi.ideatovscode.config;

import com.intellij.openapi.fileChooser.FileChooserDescriptorFactory;
import com.intellij.openapi.options.Configurable;
import com.intellij.openapi.ui.TextFieldWithBrowseButton;
import com.intellij.util.ui.FormBuilder;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.Objects;

public class VSCodeSettingsConfigurable implements Configurable {

    private TextFieldWithBrowseButton executablePathField;
    private JCheckBox defaultToProjectCheckBox;
    private JPanel mainPanel;

    @Override
    public @Nls String getDisplayName() {
        return "IDEA to VS Code";
    }

    @Override
    public @Nullable JComponent createComponent() {
        executablePathField = new TextFieldWithBrowseButton();
        executablePathField.addBrowseFolderListener(
                "Select VS Code Executable",
                "Choose the VS Code (or compatible) executable file",
                null,
                FileChooserDescriptorFactory.createSingleFileNoJarsDescriptor()
        );
        executablePathField.setTextFieldPreferredWidth(50);

        defaultToProjectCheckBox = new JCheckBox("Open project directory by default (instead of current file)");

        mainPanel = FormBuilder.createFormBuilder()
                .addLabeledComponent("VS Code Executable Path:", executablePathField)
                .addComponentToRightColumn(
                        new JLabel("<html><small>Hint: e.g., \"code\", \"cursor\", \"qoder\", or a full path like C:\\Users\\...\\code.cmd</small></html>")
                )
                .addSeparator()
                .addComponent(defaultToProjectCheckBox)
                .addComponentFillVertically(new JPanel(), 0)
                .getPanel();

        reset();
        return mainPanel;
    }

    @Override
    public boolean isModified() {
        VSCodeSettings settings = VSCodeSettings.getInstance();
        boolean pathModified = !Objects.equals(executablePathField.getText().trim(), settings.vsCodeExecutablePath);
        boolean defaultModified = defaultToProjectCheckBox.isSelected() != settings.defaultToProject;
        return pathModified || defaultModified;
    }

    @Override
    public void apply() {
        VSCodeSettings settings = VSCodeSettings.getInstance();
        settings.vsCodeExecutablePath = executablePathField.getText().trim();
        settings.defaultToProject = defaultToProjectCheckBox.isSelected();
    }

    @Override
    public void reset() {
        VSCodeSettings settings = VSCodeSettings.getInstance();
        executablePathField.setText(settings.vsCodeExecutablePath);
        defaultToProjectCheckBox.setSelected(settings.defaultToProject);
    }

    @Override
    public void disposeUIResources() {
        mainPanel = null;
        executablePathField = null;
        defaultToProjectCheckBox = null;
    }
}
