package org.mycompany;

import com.google.cloud.translate.Translate;
import com.google.cloud.translate.Translation;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class MyTranslationServiceTest_TODO {

    @Mock
    private Translate translate;

    @Mock
    private Translation translation;

    /**
     * 1. Happy case test.
     * <p>
     * When `MyTranslationService::translateWithGoogle` method is called with any sentence and target language is equal to "ru",
     * `googleTranslate` dependency should be called and `translation.getTranslatedText()` returned.
     * No other interactions with `googleTranslate` dependency should be invoked apart from a single call to `googleTranslate.translate()`.
     */
    @Test
    @Tag("Smoke")
    @DisplayName("Проверка работы модуля с мокированием Google API")
    void translateWithGoogle_anySentenceAndTargetLanguageIsRu_success() {
        MyTranslationService myTranslationService = new MyTranslationService(translate);
        String sentence = "Hello World";
        String targetLanguage = "ru";
        String expectadResult = "Привет, Мир";
        Mockito.when(translate.translate(eq(sentence),any())).thenReturn(translation);
        Mockito.when(translation.getTranslatedText()).thenReturn(expectadResult);

        String actualResult = myTranslationService.translateWithGoogle(sentence, targetLanguage);

        assertEquals(expectadResult,actualResult);

        Mockito.verify(translate, times(1)).translate(eq(sentence),any());
        Mockito.verifyNoMoreInteractions(translate);

        Mockito.verify(translation, times(1)).getTranslatedText();
        Mockito.verifyNoMoreInteractions(translation);
    }

    /**
     * 2. Unhappy case test when target language is not supported.
     * <p>
     * When `MyTranslationService::translateWithGoogle` method is called with any sentence and target language is not equal to "ru",
     * `IllegalArgumentException` should be thrown. `googleTranslate` dependency should not be called at all.
     */
    @Test
    @Tag("Negative")
    @DisplayName("Проверка работы модуля если целевой язык не поддерживается (не ru)")
    void translateWithGoogle_anySentenceAndTargetLanguageIsNotRu_failure() {
        MyTranslationService myTranslationService = new MyTranslationService(translate);
        String sentence = "Hello World";
        String targetLanguage = "sq";
        assertThrows(IllegalArgumentException.class,
                () -> myTranslationService.translateWithGoogle(sentence, targetLanguage) );
        Mockito.verifyNoMoreInteractions(translate);
        Mockito.verifyNoMoreInteractions(translation);
    }

    /**
     * 3. Unhappy case test when Google Translate call throws exception.
     * <p>
     * When `MyTranslationService::translateWithGoogle` method is called with any sentence and target language is equal to "ru",
     * `googleTranslate` dependency should be called. When `googleTranslate` dependency throws exception, it should be
     * wrapped into `MyTranslationServiceException` and the latter should be thrown from our method.
     */
    @Test
    @Tag("Negative")
    @DisplayName("Проверка работы модуля при исключении при обращении к Google API")
    void translateWithGoogle_googleTranslateThrowsException_failure() {
        MyTranslationService myTranslationService = new MyTranslationService(translate);
        String sentence = "Hello World";
        String targetLanguage = "ru";
        Mockito.when(translate.translate(eq(sentence),any())).thenThrow(new RuntimeException()); // для определённости, а не закладываться под null
        assertThrows(MyTranslationServiceException.class,
                () -> myTranslationService.translateWithGoogle(sentence, targetLanguage) );
        Mockito.verify(translate, times(1)).translate(eq(sentence),any());
        Mockito.verifyNoMoreInteractions(translate);
        Mockito.verifyNoMoreInteractions(translation);

        // Дополнительно - проверка текста сообщения
        MyTranslationServiceException myTranslationServiceException = assertThrows(MyTranslationServiceException.class,
                () -> myTranslationService.translateWithGoogle(sentence, targetLanguage) );
        String expectedMessage = "Exception while calling Google Translate API";
        String actualMessage = myTranslationServiceException.getMessage();
        assertEquals(expectedMessage, actualMessage);
    }
}