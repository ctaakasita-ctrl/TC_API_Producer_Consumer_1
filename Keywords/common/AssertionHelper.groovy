package common

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.ResponseObject

class AssertionHelper {

    @Keyword
    static void verifyStatusCode(ResponseObject response, int expected) {
        int actual = response.getStatusCode()
        if (actual != expected) {
            KeywordUtil.markFailed("Status code mismatch — Expected: ${expected}, Actual: ${actual}")
        } else {
            KeywordUtil.logInfo("Status code OK: ${actual}")
        }
    }

    @Keyword
    static void verifyNotNull(def value, String fieldName) {
        if (value == null) {
            KeywordUtil.markFailed("Field [${fieldName}] must not be null")
        } else {
            KeywordUtil.logInfo("Field [${fieldName}] = ${value}")
        }
    }

    @Keyword
    static void verifyEquals(def actual, def expected, String label) {
        if (actual != expected) {
            KeywordUtil.markFailed("${label} mismatch — Expected: [${expected}], Actual: [${actual}]")
        } else {
            KeywordUtil.logInfo("${label} match: ${actual}")
        }
    }

    @Keyword
    static void verifyListNotEmpty(List list, String label) {
        if (list == null || list.size() == 0) {
            KeywordUtil.markFailed("${label} must not be empty")
        } else {
            KeywordUtil.logInfo("${label} has ${list.size()} item(s)")
        }
    }

    @Keyword
    static void verifyResponseTime(ResponseObject response, long maxMs) {
        long elapsed = response.getLoadTime()
        if (elapsed > maxMs) {
            KeywordUtil.markWarning("Slow response: ${elapsed}ms (max: ${maxMs}ms)")
        } else {
            KeywordUtil.logInfo("Response time OK: ${elapsed}ms")
        }
    }
}