import internal.GlobalVariable as GV
import rest.RestHelper
import common.AssertionHelper

def response = RestHelper.delete("${GV.BASE_URL}/users/${GV.TARGET_USER_ID}")

AssertionHelper.verifyStatusCode(response, 204)