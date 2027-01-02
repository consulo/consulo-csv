package net.seesharpsoft.intellij.plugins.csv.intention;

import consulo.annotation.access.RequiredReadAction;
import consulo.language.editor.intention.ElementIntentionTool;
import consulo.language.editor.intention.IntentionContext;
import consulo.language.psi.PsiElement;
import consulo.localize.LocalizeValue;
import jakarta.annotation.Nullable;
import net.seesharpsoft.intellij.plugins.csv.CsvLanguage;

public abstract class CsvIntentionAction extends ElementIntentionTool {
    private final LocalizeValue myName;

    protected CsvIntentionAction(LocalizeValue name) {
        myName = name;
    }

    @Override
    public LocalizeValue getName() {
        return myName;
    }

    @Override
    @RequiredReadAction
    protected @Nullable LocalizeValue getFixName(IntentionContext context, PsiElement element) {
        return element != null && element.getContainingFile().getLanguage().isKindOf(CsvLanguage.INSTANCE) ? getName() : null;
    }
}
