package net.seesharpsoft.intellij.plugins.csv.formatter;

import consulo.language.ast.ASTNode;
import consulo.language.codeStyle.SpacingBuilder;
import consulo.language.codeStyle.property.CodeStyleValues;
import net.seesharpsoft.intellij.plugins.csv.CsvColumnInfo;
import net.seesharpsoft.intellij.plugins.csv.CsvColumnInfoMap;

import java.util.Map;

public class CsvFormattingInfo extends CsvColumnInfoMap<ASTNode> {

    private SpacingBuilder mySpacingBuilder;
    private CodeStyleValues myCodeStyle;

    public SpacingBuilder getSpacingBuilder() {
        return mySpacingBuilder;
    }

    public CodeStyleValues getCodeStyle() {
        return myCodeStyle;
    }

    public CsvFormattingInfo(CodeStyleValues codeStyle, SpacingBuilder spacingBuilder, Map<Integer, CsvColumnInfo<ASTNode>> infoColumnMap) {
        super(infoColumnMap);
        this.mySpacingBuilder = spacingBuilder;
        this.myCodeStyle = codeStyle;
    }
}
