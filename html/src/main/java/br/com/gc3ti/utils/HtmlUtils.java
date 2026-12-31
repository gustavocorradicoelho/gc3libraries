package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.owasp.html.PolicyFactory;
import org.owasp.html.Sanitizers;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class HtmlUtils {

    private static final PolicyFactory POLICY =
            Sanitizers.FORMATTING
                    .and(Sanitizers.LINKS);

    public static String sanitizeHtml(String html) {
        return html == null ? null : POLICY.sanitize(html);
    }
}