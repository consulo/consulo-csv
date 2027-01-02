package net.seesharpsoft.intellij.plugins.csv.intention;

import consulo.annotation.access.RequiredReadAction;
import consulo.annotation.access.RequiredWriteAction;
import consulo.annotation.component.ExtensionImpl;
import consulo.codeEditor.Editor;
import consulo.csv.localize.CsvLocalize;
import consulo.language.Language;
import consulo.language.editor.intention.IntentionContext;
import consulo.language.editor.intention.IntentionExample;
import consulo.language.psi.PsiElement;
import consulo.localize.LocalizeValue;
import consulo.project.Project;
import jakarta.annotation.Nullable;
import net.seesharpsoft.intellij.plugins.csv.CsvFileType;
import net.seesharpsoft.intellij.plugins.csv.CsvHelper;
import net.seesharpsoft.intellij.plugins.csv.CsvLanguage;
import net.seesharpsoft.intellij.plugins.csv.psi.CsvField;
import net.seesharpsoft.intellij.plugins.csv.psi.CsvTypes;

import java.util.List;

@ExtensionImpl
public class CsvUnquoteValueIntentionAction extends CsvIntentionAction {
    @Override
    public String getId() {
        return "csv.CsvUnquoteValueIntentionAction";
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
        return CsvLocalize.intentionCsvUnquoteValueDescription();
    }

    @Override
    public List<IntentionExample> getExamples() {
        return List.of(new IntentionExample(
            CsvFileType.INSTANCE,
            CsvLocalize.intentionCsvUnquoteValueBefore(),
            CsvLocalize.intentionCsvUnquoteValueAfter()
        ));
    }

    public CsvUnquoteValueIntentionAction() {
        super(LocalizeValue.localizeTODO("Unquote"));
    }

    @Override
    @RequiredReadAction
    protected @Nullable LocalizeValue getFixName(IntentionContext context, PsiElement psiElement) {
        Project project = context.project();
        Editor editor = context.editor();
        if (super.getFixName(context, psiElement) == null) {
            return null;
        }

        PsiElement element = psiElement == null ? null : CsvHelper.getParentFieldElement(psiElement);
        return element instanceof CsvField field
            && field.getFirstChild() != null
            && (CsvHelper.getElementType(field.getFirstChild()) == CsvTypes.QUOTE
            || CsvHelper.getElementType(field.getLastChild()) == CsvTypes.QUOTE)
            && CsvIntentionHelper.getChildren(field)
                .stream()
                .allMatch(childElement -> CsvHelper.getElementType(childElement) != CsvTypes.ESCAPED_TEXT) ? getName() : null;
    }

    @Override
    @RequiredWriteAction
    protected void applyFix(IntentionContext context, PsiElement element) {
        Project project = context.project();
        CsvIntentionHelper.unquoteValue(project, CsvHelper.getParentFieldElement(element));
    }
}