import internal.GlobalVariable as GV
import rest.RestHelper
import common.AssertionHelper

def userId   = GV.TARGET_USER_ID
def response = RestHelper.get("${GV.BASE_URL}/users/${userId}")
def json     = RestHelper.parseJson(response)

AssertionHelper.verifyStatusCode(response, 200)
AssertionHelper.verifyEquals(json.data.id.toString(), userId.toString(), 'user.id')
AssertionHelper.verifyNotNull(json.data.email, 'user.email')
AssertionHelper.verifyNotNull(json.data.first_name, 'user.first_name')