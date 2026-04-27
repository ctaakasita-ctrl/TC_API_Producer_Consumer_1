import internal.GlobalVariable as GV
import rest.RestHelper
import common.AssertionHelper

import internal.GlobalVariable as GV
import rest.RestHelper
import common.AssertionHelper

def data     = RestHelper.loadTestData()
def response = RestHelper.put("${GV.BASE_URL}/users/${GV.TARGET_USER_ID}", data.update as Map)
def json     = RestHelper.parseJson(response)

AssertionHelper.verifyStatusCode(response, 200)
AssertionHelper.verifyEquals(json.name, data.update.name, 'name')
AssertionHelper.verifyEquals(json.job, data.update.job, 'job')
AssertionHelper.verifyNotNull(json.updatedAt, 'updatedAt')