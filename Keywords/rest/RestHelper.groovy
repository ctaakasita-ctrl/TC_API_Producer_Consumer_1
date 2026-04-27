package rest

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.util.KeywordUtil
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import internal.GlobalVariable as GV

class RestHelper {

    @Keyword
    static ResponseObject get(String url, Map<String, String> extraHeaders = [:]) {
        RequestObject req = buildRequest(url, 'GET', extraHeaders)
        return WS.sendRequest(req)
    }

    @Keyword
    static ResponseObject post(String url, Map body, Map<String, String> extraHeaders = [:]) {
        RequestObject req = buildRequest(url, 'POST', extraHeaders)
        req.setBodyContent(new HttpTextBodyContent(JsonOutput.toJson(body)))
        return WS.sendRequest(req)
    }

    @Keyword
    static ResponseObject put(String url, Map body, Map<String, String> extraHeaders = [:]) {
        RequestObject req = buildRequest(url, 'PUT', extraHeaders)
        req.setBodyContent(new HttpTextBodyContent(JsonOutput.toJson(body)))
        return WS.sendRequest(req)
    }

    @Keyword
    static ResponseObject delete(String url, Map<String, String> extraHeaders = [:]) {
        RequestObject req = buildRequest(url, 'DELETE', extraHeaders)
        return WS.sendRequest(req)
    }

    @Keyword
    static def parseJson(ResponseObject response) {
        return new JsonSlurper().parseText(response.getResponseText())
    }

    private static RequestObject buildRequest(
        String url,
        String method,
        Map<String, String> extraHeaders
    ) {
        RequestObject req = new RequestObject("${method}_${url}")
        req.setRestUrl(url)
        req.setRestRequestMethod(method)
        req.setHttpHeaderProperties(resolveHeaders(extraHeaders))
        return req
    }

	private static List<TestObjectProperty> resolveHeaders(Map<String, String> extraHeaders) {
		Map<String, String> headers = [
			'Content-Type': 'application/json',
			'Accept'      : 'application/json'
		]
	
		if (GV.API_KEY != null && !GV.API_KEY.toString().trim().isEmpty()) {
			headers['x-api-key'] = GV.API_KEY
			KeywordUtil.logInfo("🔑 API Key injected into request headers")
		}
	
		headers.putAll(extraHeaders)
	
		return headers.collect { k, v ->
			new TestObjectProperty(k, com.kms.katalon.core.testobject.ConditionType.EQUALS, v)
		}
	}
	
	@Keyword
	static Map loadTestData(String filePath = 'Test Data/users.json') {
		String projectDir = RunConfiguration.getProjectDir()
		File file = new File("${projectDir}/${filePath}")
		if (!file.exists()) {
			KeywordUtil.markFailed("Test data file not found: ${filePath}")
			return [:]
		}
		return new JsonSlurper().parse(file) as Map
	}
}