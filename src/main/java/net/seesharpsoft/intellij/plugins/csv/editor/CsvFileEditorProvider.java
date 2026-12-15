package net.seesharpsoft.intellij.plugins.csv.editor;

import consulo.fileEditor.TextEditor;
import consulo.fileEditor.FileEditorProvider;
import consulo.fileEditor.FileEditorRequest;
import consulo.ui.annotation.RequiredUIAccess;
import org.jspecify.annotations.Nullable;
import consulo.application.concurrent.coroutine.ReadLock;
import consulo.util.concurrent.coroutine.Coroutine;
import consulo.fileEditor.text.TextEditorRequest;
import consulo.annotation.component.ExtensionImpl;
import consulo.fileEditor.*;
import consulo.language.impl.file.SingleRootFileViewProvider;
import consulo.virtualFileSystem.VirtualFile;
import consulo.application.dumb.DumbAware;
import consulo.codeEditor.EditorSettings;
import consulo.fileEditor.text.TextEditorProvider;
import consulo.project.Project;
import net.seesharpsoft.intellij.plugins.csv.CsvHelper;
import net.seesharpsoft.intellij.plugins.csv.settings.CsvEditorSettings;
import org.jdom.Element;
import org.jetbrains.annotations.NotNull;

@ExtensionImpl
public class CsvFileEditorProvider implements FileEditorProvider<TextEditorRequest>, DumbAware {

    public static final String EDITOR_TYPE_ID = "csv-text-editor";

    @Override
    public String getEditorTypeId() {
        return EDITOR_TYPE_ID;
    }

    @Override
    public FileEditorPolicy getPolicy() {
        switch (CsvEditorSettings.getInstance().getEditorPrio()) {
            case TEXT_FIRST:
            case TEXT_ONLY:
                return FileEditorPolicy.HIDE_DEFAULT_EDITOR;
            case TABLE_FIRST:
                return FileEditorPolicy.PLACE_AFTER_DEFAULT_EDITOR;
            default:
                throw new IllegalArgumentException("unhandled EditorPrio: " + CsvEditorSettings.getInstance().getEditorPrio());
        }
    }

    @Override
    @SuppressWarnings("NullAway")
    public Coroutine<FileEditorRequest<VirtualFile>, @Nullable TextEditorRequest> acceptAsync() {
        // the cheap check goes first and needs no lock, the document is loaded under read lock
        return FileEditorProvider.<FileEditorRequest<VirtualFile>>acceptIf(request -> accept(request.project(), request.file()) ? request : null)
            .then(ReadLock.apply(TextEditorProvider::loadDocument));
    }

    private static boolean accept(@NotNull Project project, @NotNull VirtualFile file) {
        return CsvHelper.isCsvFile(project, file) && !SingleRootFileViewProvider.isTooLargeForContentLoading(file);
    }

    protected void applySettings(EditorSettings editorSettings, CsvEditorSettings csvEditorSettings) {
        if (editorSettings == null || csvEditorSettings == null) {
            return;
        }
        editorSettings.setCaretRowShown(csvEditorSettings.isCaretRowShown());
        editorSettings.setUseSoftWraps(csvEditorSettings.isUseSoftWraps());
    }

    @NotNull
    @Override
    @RequiredUIAccess
    public FileEditor create(@NotNull TextEditorRequest request) {
        TextEditor textEditor = (TextEditor) TextEditorProvider.getInstance().create(request);
        applySettings(textEditor.getEditor().getSettings(), CsvEditorSettings.getInstance());
        return textEditor;
    }

    @Override
    public FileEditorState readState(@NotNull Element sourceElement, @NotNull Project project, @NotNull VirtualFile file) {
        return TextEditorProvider.getInstance().readState(sourceElement, project, file);
    }

    @Override
    public void writeState(@NotNull FileEditorState state, @NotNull Project project, @NotNull Element targetElement) {
        TextEditorProvider.getInstance().writeState(state, project, targetElement);
    }

    @Override
    public void disposeEditor(@NotNull FileEditor editor) {
        TextEditorProvider.getInstance().disposeEditor(editor);
    }
}
