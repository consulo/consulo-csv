package net.seesharpsoft.intellij.plugins.csv.intention;

import consulo.annotation.access.RequiredReadAction;
import consulo.annotation.access.RequiredWriteAction;
import consulo.annotation.component.ExtensionImpl;
import consulo.codeEditor.Editor;
import consulo.csv.localize.CsvLocalize;
import consulo.language.Language;
import consulo.language.ast.TokenType;
import consulo.language.editor.intention.IntentionContext;
import consulo.language.editor.intention.IntentionExample;
import consulo.language.psi.PsiElement;
import consulo.localize.LocalizeValue;
import consulo.project.Project;
import jakarta.annotation.Nullable;
import net.seesharpsoft.intellij.plugins.csv.CsvFileType;
import net.seesharpsoft.intellij.plugins.csv.CsvHelper;
import net.seesharpsoft.intellij.plugins.csv.CsvLanguage;

import java.util.List;

@ExtensionImpl
public class CsvUnquoteAllIntentionAction extends CsvIntentionAction {
    @Override
    public String getId() {
        return "csv.CsvUnquoteAllIntentionAction";
    }

    @Override
    public Language getLanguage() {
        return CsvLanguage.INSTANCE;
    }

    @Override
    public LocalizeValue[] getGroupPath() {
        return new LocalizeValue[0];
    }

    @Override
    public LocalizeValue getDescription() {
        return CsvLocalize.intentionCsvUnquoteAllDescription();
    }

    @Override
    public List<IntentionExample> getExamples() {
        return List.of(new IntentionExample(
            CsvFileType.INSTANCE,
            CsvLocalize.intentionCsvUnquoteAllBefore(),
            CsvLocalize.intentionCsvUnquoteAllAfter()
        ));
    }

    public CsvUnquoteAllIntentionAction() {
        super(LocalizeValue.localizeTODO("Unquote All"));
    }

    @Override
    @RequiredReadAction
    protected @Nullable LocalizeValue getFixName(IntentionContext context, PsiElement element) {
        Project project = context.project();
        Editor editor = context.editor();
        if (super.getFixName(context, element) == null) {
            return null;
        }

        return !CsvIntentionHelper.getAllElements(element.getContainingFile()).stream()
            .anyMatch(psiElement -> CsvHelper.getElementType(psiElement) == TokenType.ERROR_ELEMENT) ? getName() : null;
    }

    @Override
    @RequiredWriteAction
    protected void applyFix(IntentionContext context, PsiElement element) {
        Project project = context.project();
        CsvIntentionHelper.unquoteAll(project, element.getContainingFile());
    }
}