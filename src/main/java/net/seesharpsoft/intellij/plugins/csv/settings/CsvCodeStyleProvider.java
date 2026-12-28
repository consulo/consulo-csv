/*
 * Copyright 2013-2026 consulo.io
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.seesharpsoft.intellij.plugins.csv.settings;

import consulo.annotation.component.ExtensionImpl;
import consulo.csv.localize.CsvLocalize;
import consulo.language.Language;
import consulo.language.codeStyle.CodeStyleConstraints;
import consulo.language.codeStyle.property.CodeStyleDescription;
import consulo.language.codeStyle.property.CodeStylePage;
import consulo.language.codeStyle.property.LanguageCodeStyleProvider;
import consulo.language.codeStyle.property.StandardCodeStyle;
import consulo.language.codeStyle.property.StandardCodeStylePages;
import consulo.language.codeStyle.property.StandardIndents;
import net.seesharpsoft.intellij.plugins.csv.CsvFileType;
import net.seesharpsoft.intellij.plugins.csv.CsvLanguage;

/**
 * Also the code style of TSV and PSV, they are based on CSV.
 */
@ExtensionImpl
public class CsvCodeStyleProvider implements LanguageCodeStyleProvider {
    @Override
    public Language getLanguage() {
        return CsvLanguage.INSTANCE;
    }

    @Override
    public void describe(CodeStyleDescription description) {
        description.group(CsvCodeStyle.GROUP);

        // a tab may be the separator, so it is never replaced with spaces and takes one column. A record can't be broken
        // into lines, so there is as good as no right margin
        description.defaults()
            .set(StandardCodeStyle.USE_TAB_CHARACTER, true)
            .set(StandardCodeStyle.TAB_SIZE, 1)
            .set(StandardCodeStyle.INDENT_SIZE, 1)
            .set(StandardCodeStyle.KEEP_INDENTS_ON_EMPTY_LINES, true)
            .set(StandardCodeStyle.WRAP_ON_TYPING, false)
            .set(StandardCodeStyle.RIGHT_MARGIN, CodeStyleConstraints.MAX_RIGHT_MARGIN);

        description.page(StandardCodeStylePages.SPACES)
            .add(
                CsvCodeStyle.SPACE_BEFORE_SEPARATOR,
                CsvCodeStyle.SPACE_AFTER_SEPARATOR,
                CsvCodeStyle.TRIM_LEADING_WHITE_SPACES,
                CsvCodeStyle.TRIM_TRAILING_WHITE_SPACES,
                CsvCodeStyle.TABULARIZE,
                CsvCodeStyle.WHITE_SPACES_OUTSIDE_QUOTES,
                CsvCodeStyle.LEADING_WHITE_SPACES,
                CsvCodeStyle.ENABLE_WIDE_CHARACTER_DETECTION,
                CsvCodeStyle.TREAT_AMBIGUOUS_CHARACTERS_AS_WIDE
            );

        description.page(StandardCodeStylePages.WRAPPING)
            .add(StandardCodeStyle.RIGHT_MARGIN, StandardCodeStyle.WRAP_LONG_LINES, StandardCodeStyle.WRAP_ON_TYPING);

        for (CodeStylePage page : description.getPages()) {
            page.sample(CsvLocalize.codestyleSample(), CsvFileType.INSTANCE);
        }

        // only the editor uses them, the formatter does not indent
        description.indents(StandardIndents.BASIC);
    }
}
