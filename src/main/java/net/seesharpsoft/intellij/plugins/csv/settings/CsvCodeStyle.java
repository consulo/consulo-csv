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

import consulo.csv.localize.CsvLocalize;
import consulo.language.codeStyle.property.CodeStyleProperty;
import consulo.language.codeStyle.property.CodeStylePropertyGroup;

public final class CsvCodeStyle {
    public static final CodeStylePropertyGroup GROUP = CodeStylePropertyGroup.create("CsvCodeStyleSettings");

    public static final CodeStyleProperty<Boolean> SPACE_BEFORE_SEPARATOR = GROUP.bool("SPACE_BEFORE_SEPARATOR")
        .title(CsvLocalize.optionSpaceBeforeSeparator())
        .section(CsvLocalize.sectionSeparator())
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_AFTER_SEPARATOR = GROUP.bool("SPACE_AFTER_SEPARATOR")
        .title(CsvLocalize.optionSpaceAfterSeparator())
        .section(CsvLocalize.sectionSeparator())
        .build();

    public static final CodeStyleProperty<Boolean> TRIM_LEADING_WHITE_SPACES = GROUP.bool("TRIM_LEADING_WHITE_SPACES")
        .title(CsvLocalize.optionTrimLeadingWhiteSpaces())
        .section(CsvLocalize.sectionTrimming())
        .build();

    public static final CodeStyleProperty<Boolean> TRIM_TRAILING_WHITE_SPACES = GROUP.bool("TRIM_TRAILING_WHITE_SPACES")
        .title(CsvLocalize.optionTrimTrailingWhiteSpaces())
        .section(CsvLocalize.sectionTrimming())
        .build();

    public static final CodeStyleProperty<Boolean> TABULARIZE = GROUP.bool("TABULARIZE")
        .title(CsvLocalize.optionTabularize())
        .section(CsvLocalize.sectionTabularize())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> WHITE_SPACES_OUTSIDE_QUOTES = GROUP.bool("WHITE_SPACES_OUTSIDE_QUOTES")
        .title(CsvLocalize.optionWhiteSpacesOutsideQuotes())
        .section(CsvLocalize.sectionTabularize())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> LEADING_WHITE_SPACES = GROUP.bool("LEADING_WHITE_SPACES")
        .title(CsvLocalize.optionLeadingWhiteSpaces())
        .section(CsvLocalize.sectionTabularize())
        .build();

    public static final CodeStyleProperty<Boolean> ENABLE_WIDE_CHARACTER_DETECTION = GROUP.bool("ENABLE_WIDE_CHARACTER_DETECTION")
        .title(CsvLocalize.optionEnableWideCharacterDetection())
        .section(CsvLocalize.sectionTabularize())
        .build();

    public static final CodeStyleProperty<Boolean> TREAT_AMBIGUOUS_CHARACTERS_AS_WIDE = GROUP.bool("TREAT_AMBIGUOUS_CHARACTERS_AS_WIDE")
        .title(CsvLocalize.optionTreatAmbiguousCharactersAsWide())
        .section(CsvLocalize.sectionTabularize())
        .build();

    private CsvCodeStyle() {
    }
}
