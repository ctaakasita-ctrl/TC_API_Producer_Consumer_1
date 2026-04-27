import internal.GlobalVariable as GV
import rest.RestHelper
import common.AssertionHelper

def response = RestHelper.get("${GV.BASE_URL}/users?page=1")
def json     = RestHelper.parseJson(response)

AssertionHelper.verifyStatusCode(response, 200)
AssertionHelper.verifyNotNull(json.data, 'data')
AssertionHelper.verifyListNotEmpty(json.data as List, 'users')
AssertionHelper.verifyEquals(json.page, 1, 'page')