package tests;

import static org.junit.Assert.assertTrue;

import java.util.Collections;
import java.util.Optional;

import org.junit.Test;

import views.TableRow;

public class TableRowLinksTest {

	@Test
	public void preservesExternalFullTextPath() {
		assertHref("https://example.org/resources/guide/?lang=fr#lesson",
				"https://example.org/resources/guide/?lang=fr#lesson");
	}

	@Test
	public void preservesExternalQuery() {
		assertHref("https://example.org/read?next=/resources/123",
				"https://example.org/read?next=/resources/123");
	}

	@Test
	public void keepsInternalResourceLinksRelative() {
		assertHref("https://lobid.org/resources/HT000000001#!",
				"/resources/HT000000001#!");
		assertHref("http://lobid.org/resources/HT000000001?format=html",
				"/resources/HT000000001?format=html");
	}

	@Test
	public void preservesOtherPathsOnLobid() {
		assertHref("https://lobid.org/resources-example/guide",
				"https://lobid.org/resources-example/guide");
		assertHref("https://lobid.org/Resources/guide",
				"https://lobid.org/Resources/guide");
	}

	private static void assertHref(String source, String expected) {
		String row = TableRow.LINKS.process(null, "fulltextOnline", "", "Link",
				Collections.singletonList(source),
				Optional.of(Collections.singletonList("Online-Ressource")));
		assertTrue(row, row.contains("href='" + expected + "'"));
	}
}
