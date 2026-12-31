package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.text.Normalizer;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class InputUtils {

    /**
     *
     * @param input
     * @return
     */
    public static String normalize(String input) {
        return input == null ? null : Normalizer.normalize(
                input.strip(),
                Normalizer.Form.NFC
        );
    }
}