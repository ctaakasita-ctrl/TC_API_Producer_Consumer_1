import internal.GlobalVariable as GV
import rest.RestHelper
import common.AssertionHelper

def data     = RestHelper.loadTestData()
def response = RestHelper.post("${GV.BASE_URL}/users", data.create as Map)
def json     = RestHelper.parseJson(response)

AssertionHelper.verifyStatusCode(response, 201)
AssertionHelper.verifyNotNull(json.id, 'id')
AssertionHelper.verifyEquals(json.name, data.create.name, 'name')
AssertionHelper.verifyEquals(json.job, data.create.job, 'job')
AssertionHelper.verifyNotNull(json.createdAt, 'createdAt')

GV.CREATED_USER_ID = json.id